package org.scottishtecharmy.soundscape.utils

import android.app.Application
import android.content.Context
import android.provider.OpenableColumns
import androidx.test.core.app.ApplicationProvider
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.scottishtecharmy.soundscape.network.LocalExtractFile
import java.io.File

/** What another app gets from the URI that an offline map is shared with. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class AndroidOfflineMapExporterTest {
    private val context: Context = ApplicationProvider.getApplicationContext()
    private val content = "PMTiles".toByteArray()

    private fun extractIn(directory: String) = LocalExtractFile(
        path = "$directory/glasgow-gb.v1766000000000.pmtiles",
        shareName = "glasgow-gb.pmtiles",
        name = "Glasgow",
    )

    /** file_paths.xml must cover SD cards too, and getUriForFile throws where it doesn't. */
    @Test
    fun mapsOnEveryVolumeCanBeShared() {
        for (volume in listOf("/storage/emulated/0", "/storage/1A2B-3C4D")) {
            val uri = AndroidOfflineMapExporter.shareUri(
                context,
                extractIn("$volume/Android/data/${context.packageName}/files"),
            )
            assertEquals("${context.packageName}.provider", uri.authority)
        }
    }

    @Test
    fun aSharedMapIsNamedWithoutItsTimestamp() {
        val uri = AndroidOfflineMapExporter.shareUri(context, extractIn("/storage/emulated/0"))

        assertEquals("glasgow-gb.pmtiles", uri.getQueryParameter("displayName"))
    }
}
