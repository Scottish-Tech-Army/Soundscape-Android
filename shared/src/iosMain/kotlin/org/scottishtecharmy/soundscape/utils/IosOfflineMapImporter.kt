package org.scottishtecharmy.soundscape.utils

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okio.Buffer
import okio.FileSystem
import okio.IOException
import okio.Path.Companion.toPath
import okio.buffer
import okio.use
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.network.OfflineMapManager
import org.scottishtecharmy.soundscape.presentTopViewController
import platform.Foundation.NSFileCoordinator
import platform.Foundation.NSFileManager
import platform.Foundation.NSHomeDirectory
import platform.Foundation.NSURL
import platform.UIKit.UIDocumentPickerDelegateProtocol
import platform.UIKit.UIDocumentPickerMode
import platform.UIKit.UIDocumentPickerViewController
import platform.darwin.NSObject

private val logger = AppLog.tag("IosOfflineMapImporter")

/**
 * Installs an offline map from a .pmtiles file, rather than downloading it, for anyone who can't
 * reach the extract server. The file is either one the user picks ([pick]) or one opened from
 * another app ([importOpened]). The picker runs in Import mode, so iOS hands over a temporary copy
 * of the file that stays readable after the picker closes; that copy is moved into the extracts
 * directory.
 */
class IosOfflineMapImporter(
    private val offlineMaps: OfflineMapManager,
    private val scope: CoroutineScope,
) {
    // Strong reference to the picker's delegate, which UIKit only holds weakly.
    private var pickerDelegate: PickerDelegate? = null

    fun pick() {
        scope.launch(Dispatchers.Main) {
            val url = presentPicker() ?: return@launch
            val path = url.path ?: return@launch
            importFile(path, url.lastPathComponent)
        }
    }

    /**
     * Import a file that another app opened Soundscape with. AirDrop and "Copy to Soundscape" put
     * a copy in this app's Inbox, which nothing else will ever use or delete, so that is moved
     * like the picker's. The Files app opens the user's own file where it is
     * (LSSupportsOpeningDocumentsInPlace), so that must be copied, never moved.
     */
    fun importOpened(url: NSURL) {
        val path = url.path ?: return
        if (isOwnCopy(path)) {
            importFile(path, url.lastPathComponent)
        } else {
            offlineMaps.importExtract(url.lastPathComponent, null) { destPath, _ ->
                withContext(Dispatchers.Default) { copyInPlaceFile(url, destPath) }
            }
        }
    }

    private fun isOwnCopy(path: String): Boolean {
        // The same directory can be given with and without the /private that /var links to.
        val home = NSHomeDirectory().removePrefix("/private")
        val file = path.removePrefix("/private")
        return file.startsWith("$home/Documents/Inbox/") || file.startsWith("$home/tmp/")
    }

    /**
     * Copy a file belonging to another app. The coordinator downloads it first if it is only in
     * iCloud. NSFileManager clones the file when it is on the phone's own storage, so the copy
     * is immediate and takes no more space.
     */
    @OptIn(ExperimentalForeignApi::class)
    private fun copyInPlaceFile(url: NSURL, destPath: String) {
        val accessed = url.startAccessingSecurityScopedResource()
        try {
            var copied = false
            NSFileCoordinator(filePresenter = null).coordinateReadingItemAtURL(
                url = url,
                options = 0uL,
                error = null,
            ) { readableUrl ->
                if (readableUrl != null) {
                    copied = NSFileManager.defaultManager.copyItemAtURL(
                        srcURL = readableUrl,
                        toURL = NSURL.fileURLWithPath(destPath),
                        error = null,
                    )
                }
            }
            if (!copied) throw IOException("Couldn't copy the opened file")
        } finally {
            if (accessed) url.stopAccessingSecurityScopedResource()
        }
    }

    /** Import a file that is this app's own copy, and so is used up by importing it. */
    private fun importFile(path: String, displayName: String?) {
        val source = path.toPath()
        val size = try {
            FileSystem.SYSTEM.metadata(source).size
        } catch (_: Exception) {
            null
        }
        val started = offlineMaps.importExtract(displayName, size) { destPath, onBytesCopied ->
            withContext(Dispatchers.Default) {
                // The picker's copy is already in the app's own container, on the same volume
                // as Documents, so a move is a rename: no second copy of a file that can be
                // hundreds of megabytes. Copy only if the move fails.
                try {
                    FileSystem.SYSTEM.atomicMove(source, destPath.toPath())
                    size?.let(onBytesCopied)
                    return@withContext
                } catch (e: Exception) {
                    logger.w(e) { "Couldn't move the picker's copy, copying it instead" }
                }
                try {
                    FileSystem.SYSTEM.source(source).buffer().use { input ->
                        FileSystem.SYSTEM.sink(destPath.toPath()).buffer().use { output ->
                            val buffer = Buffer()
                            var copied = 0L
                            while (true) {
                                ensureActive()
                                val read = input.read(buffer, CHUNK_BYTES)
                                if (read < 0) break
                                output.write(buffer, read)
                                copied += read
                                onBytesCopied(copied)
                            }
                        }
                    }
                } finally {
                    try {
                        FileSystem.SYSTEM.delete(source)
                    } catch (e: Exception) {
                        logger.w(e) { "Couldn't delete the picker's copy" }
                    }
                }
            }
        }
        if (!started) {
            // Another map is being downloaded, imported or saved. Nobody can reach this copy, so
            // it would only take up space.
            try {
                FileSystem.SYSTEM.delete(source)
            } catch (e: Exception) {
                logger.w(e) { "Couldn't delete a copy that wasn't imported" }
            }
        }
    }

    private suspend fun presentPicker(): NSURL? {
        val deferred = CompletableDeferred<NSURL?>()
        val delegate = PickerDelegate(deferred)
        // PMTiles has no system type, so any data file is offered; the import checks the file.
        val controller = UIDocumentPickerViewController(
            documentTypes = listOf("public.data"),
            inMode = UIDocumentPickerMode.UIDocumentPickerModeImport,
        )
        controller.delegate = delegate
        pickerDelegate = delegate
        presentTopViewController(controller)
        return try {
            deferred.await()
        } finally {
            if (pickerDelegate === delegate) pickerDelegate = null
        }
    }

    private class PickerDelegate(
        private val deferred: CompletableDeferred<NSURL?>,
    ) : NSObject(), UIDocumentPickerDelegateProtocol {
        override fun documentPicker(
            controller: UIDocumentPickerViewController,
            didPickDocumentsAtURLs: List<*>,
        ) {
            deferred.complete(didPickDocumentsAtURLs.firstOrNull() as? NSURL)
        }

        override fun documentPickerWasCancelled(controller: UIDocumentPickerViewController) {
            deferred.complete(null)
        }
    }

    private companion object {
        const val CHUNK_BYTES = 256L * 1024
    }
}
