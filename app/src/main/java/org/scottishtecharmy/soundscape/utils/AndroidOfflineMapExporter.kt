package org.scottishtecharmy.soundscape.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.DocumentsContract
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.network.LocalExtractFile
import org.scottishtecharmy.soundscape.network.OfflineMapManager
import java.io.File
import java.io.FileInputStream
import java.io.IOException

/**
 * Passes a downloaded offline map on to someone else, who installs it with
 * [AndroidOfflineMapImporter]: either through the share sheet ([share]) or by saving a copy where
 * the user chooses ([saveCopy]), as Android's share sheet often has no way to save a file.
 */
class AndroidOfflineMapExporter(
    private val appContext: Context,
    private val offlineMaps: OfflineMapManager,
) {
    private var createDocument: ActivityResultLauncher<String>? = null

    /** The extract to copy once the user has chosen where to. */
    private var pendingCopy: LocalExtractFile? = null

    /** Register the "save to" screen with the activity, as [AndroidOfflineMapImporter.attach]. */
    fun attach(activity: ComponentActivity) {
        createDocument?.unregister()
        createDocument = activity.activityResultRegistry.register(
            "soundscape-offline-map-save",
            activity,
            ActivityResultContracts.CreateDocument(MIME_TYPE),
        ) { uri ->
            val file = pendingCopy
            pendingCopy = null
            if (uri != null) {
                // The system has already created the document. If it can't be filled, because the
                // app was restarted meanwhile or is busy, don't leave an empty one behind.
                if (file == null || !copyTo(file, uri)) deleteDocument(uri)
            }
        }
        activity.lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onDestroy(owner: LifecycleOwner) {
                createDocument = null
                owner.lifecycle.removeObserver(this)
            }
        })
    }

    /** Open the share sheet for [extract]. The app that is chosen reads the extract in place. */
    fun share(context: Context, extract: Feature) {
        val file = offlineMaps.localExtractFile(extract) ?: return
        try {
            val uri = shareUri(context, file)
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = MIME_TYPE
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_TITLE, file.shareName)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(sendIntent, null))
            offlineMaps.logShared(file)
        } catch (e: Exception) {
            logger.e(e) { "Couldn't share an offline map" }
        }
    }

    /** Ask where to save a copy of [extract], then copy it there. */
    fun saveCopy(extract: Feature) {
        val file = offlineMaps.localExtractFile(extract) ?: return
        val launcher = createDocument ?: return
        pendingCopy = file
        try {
            launcher.launch(file.shareName)
        } catch (e: Exception) {
            // No files app to choose a place with.
            pendingCopy = null
            logger.e(e) { "Couldn't ask where to save an offline map" }
        }
    }

    private fun copyTo(file: LocalExtractFile, uri: Uri): Boolean =
        offlineMaps.exportExtract(file) { sourcePath, onBytesCopied ->
            withContext(Dispatchers.IO) {
                try {
                    val output = appContext.contentResolver.openOutputStream(uri)
                        ?: throw IOException("Can't open the chosen document")
                    output.use { dest ->
                        FileInputStream(sourcePath).use { source ->
                            val buffer = ByteArray(256 * 1024)
                            var copied = 0L
                            while (true) {
                                ensureActive()
                                val read = source.read(buffer)
                                if (read < 0) break
                                dest.write(buffer, 0, read)
                                copied += read
                                onBytesCopied(copied)
                            }
                        }
                    }
                } catch (e: Exception) {
                    deleteDocument(uri)
                    throw e
                }
            }
        }

    private fun deleteDocument(uri: Uri) {
        try {
            DocumentsContract.deleteDocument(appContext.contentResolver, uri)
        } catch (e: Exception) {
            logger.w(e) { "Couldn't delete an unfinished copy" }
        }
    }

    companion object {
        private val logger = AppLog.tag("AndroidOfflineMapExporter")

        /** PMTiles has no registered type. This one is what Soundscape's "Open with" accepts. */
        private const val MIME_TYPE = "application/octet-stream"

        /** A URI for [file] itself, not a copy, which gives its name without the timestamp. */
        internal fun shareUri(context: Context, file: LocalExtractFile): Uri =
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.provider",
                File(file.path),
                file.shareName,
            )
    }
}
