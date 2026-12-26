package org.scottishtecharmy.soundscape.utils

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.network.OfflineMapManager
import java.io.FileOutputStream

/**
 * Installs an offline map from a .pmtiles file rather than downloading it, for anyone who can't
 * reach the extract server: someone who can downloads the file and passes it on. The file arrives
 * either from the picker on the Offline maps screen ([pick]) or from another app's "Open with"
 * ([importUri], via SoundscapeIntents).
 */
class AndroidOfflineMapImporter(
    private val appContext: Context,
    private val offlineMaps: OfflineMapManager,
) {
    private var picker: ActivityResultLauncher<Array<String>>? = null

    /** Register the picker with the activity, as [AndroidMarkersAndRoutesIo.attach] does. */
    fun attach(activity: ComponentActivity) {
        picker?.unregister()
        picker = activity.activityResultRegistry.register(
            "soundscape-offline-map-pick",
            activity,
            ActivityResultContracts.OpenDocument(),
        ) { uri ->
            if (uri != null) importUri(uri)
        }
        activity.lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onDestroy(owner: LifecycleOwner) {
                picker = null
                owner.lifecycle.removeObserver(this)
            }
        })
    }

    /** Open the system file picker. PMTiles has no registered MIME type, so any file is offered. */
    fun pick() {
        picker?.launch(arrayOf("*/*"))
    }

    /** Copy the file at [uri] in and install it, reporting through the [OfflineMapManager]. */
    fun importUri(uri: Uri) {
        val (name, size) = displayNameAndSize(uri)
        offlineMaps.importExtract(name, size) { destPath, onBytesCopied ->
            withContext(Dispatchers.IO) {
                val input = appContext.contentResolver.openInputStream(uri)
                    ?: throw java.io.IOException("Can't open $uri")
                input.use { source ->
                    FileOutputStream(destPath).use { dest ->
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
            }
        }
    }

    private fun displayNameAndSize(uri: Uri): Pair<String?, Long?> {
        return try {
            appContext.contentResolver.query(
                uri,
                arrayOf(OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE),
                null, null, null,
            )?.use { cursor ->
                if (!cursor.moveToFirst()) return null to null
                val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
                val name = if (nameIndex >= 0) cursor.getString(nameIndex) else null
                val size =
                    if (sizeIndex >= 0 && !cursor.isNull(sizeIndex)) cursor.getLong(sizeIndex) else null
                name to size
            } ?: (uri.lastPathSegment to null)
        } catch (e: Exception) {
            logger.w(e) { "Can't query the picked file" }
            uri.lastPathSegment to null
        }
    }

    companion object {
        private val logger = AppLog.tag("AndroidOfflineMapImporter")

        /** The first bytes of every PMTiles v3 archive. */
        private val PMTILES_MAGIC = "PMTiles".toByteArray(Charsets.US_ASCII)

        /** Whether the content at [uri] starts like a PMTiles archive. */
        fun isPmtiles(context: Context, uri: Uri): Boolean {
            return try {
                context.contentResolver.openInputStream(uri)?.use { input ->
                    val head = ByteArray(PMTILES_MAGIC.size)
                    var read = 0
                    while (read < head.size) {
                        val n = input.read(head, read, head.size - read)
                        if (n < 0) break
                        read += n
                    }
                    read == head.size && head.contentEquals(PMTILES_MAGIC)
                } ?: false
            } catch (_: Exception) {
                false
            }
        }
    }
}
