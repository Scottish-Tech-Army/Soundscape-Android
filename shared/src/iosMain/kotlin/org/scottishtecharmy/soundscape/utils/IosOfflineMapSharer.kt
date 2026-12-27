package org.scottishtecharmy.soundscape.utils

import kotlinx.cinterop.ExperimentalForeignApi
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.network.OfflineMapManager
import org.scottishtecharmy.soundscape.presentTopViewController
import platform.Foundation.NSFileManager
import platform.Foundation.NSTemporaryDirectory
import platform.Foundation.NSURL
import platform.UIKit.UIActivityViewController

private val logger = AppLog.tag("IosOfflineMapSharer")

/**
 * Opens the share sheet for a downloaded offline map, so that someone else can install it with
 * [IosOfflineMapImporter] or on Android.
 *
 * The receiver sees the name of the file that is shared, and the app's own copy has a timestamp in
 * it. So a hard link with a plain name is shared: a second name for the same file, which takes no
 * space. While the link exists, deleting the map wouldn't free its space, so it is deleted when
 * the share sheet finishes, and any left by an app that was closed first go at the next launch.
 */
@OptIn(ExperimentalForeignApi::class)
class IosOfflineMapSharer(private val offlineMaps: () -> OfflineMapManager) {
    private val linkDir = NSTemporaryDirectory().trimEnd('/') + "/shared-offline-map"

    init {
        deleteLinks()
    }

    fun share(extract: Feature) {
        val file = offlineMaps().localExtractFile(extract) ?: return
        val fileManager = NSFileManager.defaultManager
        deleteLinks()
        fileManager.createDirectoryAtPath(
            linkDir,
            withIntermediateDirectories = true,
            attributes = null,
            error = null,
        )
        val link = "$linkDir/${file.shareName}"
        val linked = fileManager.linkItemAtPath(file.path, toPath = link, error = null)
        if (!linked) logger.w { "Couldn't link the offline map, sharing it under its own name" }

        val controller = UIActivityViewController(
            activityItems = listOf(NSURL.fileURLWithPath(if (linked) link else file.path)),
            applicationActivities = null,
        )
        controller.completionWithItemsHandler = { _, _, _, _ -> deleteLinks() }
        presentTopViewController(controller)
        offlineMaps().logShared(file)
    }

    /** Deletes only the links: the map itself is still there under the app's own name. */
    private fun deleteLinks() {
        NSFileManager.defaultManager.removeItemAtPath(linkDir, error = null)
    }
}
