package org.scottishtecharmy.soundscape

import android.app.Application
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection
import org.scottishtecharmy.soundscape.network.DownloadStateCommon
import org.scottishtecharmy.soundscape.preferences.PreferencesListener
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.screens.home.offlinemaps.NearbyExtractsState
import org.scottishtecharmy.soundscape.screens.home.offlinemaps.OfflineMapsUiState
import org.scottishtecharmy.soundscape.screens.home.offlinemaps.SharedOfflineMapsScreen
import org.scottishtecharmy.soundscape.ui.theme.SoundscapeTheme

/** Maps of a city and of the state or country it's in can share a name: the type tells them apart. */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w360dp-h800dp-xhdpi", sdk = [35], application = Application::class)
class OfflineMapTypeTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun extract(vararg properties: Pair<String, Any?>) = Feature().apply {
        this.properties = hashMapOf(
            "extract-size-string" to "1 GB",
            "extract-size-a11y-string" to "1 gigabyte",
            *properties,
        )
    }

    private fun show(downloaded: List<Feature> = emptyList(), nearby: List<Feature> = emptyList()) {
        fun collection(extracts: List<Feature>) =
            FeatureCollection().apply { extracts.forEach { addFeature(it) } }
        composeRule.setContent {
            SoundscapeTheme {
                SharedOfflineMapsScreen(
                    uiState = OfflineMapsUiState(
                        nearbyExtractsState = NearbyExtractsState.Loaded(collection(nearby)),
                        downloadedExtracts = collection(downloaded),
                    ),
                    downloadState = MutableStateFlow(DownloadStateCommon.Idle),
                    onBack = {},
                    onDownload = { _, _ -> },
                    onDelete = {},
                    onCancelDownload = {},
                    preferencesProvider = NoMapPreferences,
                )
            }
        }
    }

    /** What a screen reader says for the row called [name], one entry for each text in it. */
    private fun spoken(name: String): List<String> {
        fun collect(node: SemanticsNode): List<String> {
            val own = node.config.getOrNull(SemanticsProperties.ContentDescription)
                ?: node.config.getOrNull(SemanticsProperties.Text)?.map { it.text }
            return listOfNotNull(own?.joinToString()) + node.children.flatMap { collect(it) }
        }
        val row = composeRule.onNode(hasText(name) and hasClickAction()).fetchSemanticsNode()
        return composeRule.onNode(
            SemanticsMatcher("row") { it.id == row.id },
            useUnmergedTree = true,
        ).fetchSemanticsNode().let { collect(it) }
    }

    @Test
    fun rowsSayWhatTheyCover() {
        show(
            nearby = listOf(
                extract("name" to "Quebec", "feature_type" to "admin1"),
                extract("name" to "Québec", "feature_type" to "city_cluster"),
                extract("name" to "Djibouti", "feature_type" to "country"),
                extract("name" to "Imported"),
            ),
        )
        assertEquals(listOf("Quebec", "Whole state or province", "1 gigabyte"), spoken("Quebec"))
        assertEquals(listOf("Québec", "City and surrounding area", "1 gigabyte"), spoken("Québec"))
        assertEquals(listOf("Djibouti", "Whole country", "1 gigabyte"), spoken("Djibouti"))
        assertEquals(listOf("Imported", "1 gigabyte"), spoken("Imported"))
    }

    /** On iOS, Compose stops after the fifth text of a row, so a sixth would never be spoken. */
    @Test
    fun fullestRowIsShortEnoughForVoiceOver() {
        show(
            downloaded = listOf(
                extract(
                    "name" to "Tehran", "name_local" to "تهران", "feature_type" to "city_cluster",
                    "usable" to true, "outdated" to true,
                ),
                extract(
                    "name" to "Osaka", "name_local" to "大阪", "feature_type" to "city_cluster",
                    "usable" to false, "outdated" to true,
                ),
            ),
        )
        for (name in listOf("Tehran", "Osaka")) {
            val texts = spoken(name)
            assertEquals(texts.toString(), 5, texts.size)
            assertEquals("City and surrounding area", texts[2])
            assertEquals("1 gigabyte", texts.last())
        }
    }

    @Test
    fun detailsSayWhatTheMapCovers() {
        show(nearby = listOf(extract("name" to "Quebec", "feature_type" to "admin1")))
        composeRule.onNode(hasText("Quebec") and hasClickAction()).performClick()
        composeRule.onNodeWithText("Map name: Quebec").assertIsDisplayed()
        // On its own, so that a screen reader stops on it.
        composeRule.onNodeWithText("Whole state or province").assertIsDisplayed()
    }

    private object NoMapPreferences : PreferencesProvider {
        override fun getBoolean(key: String, default: Boolean) = false
        override fun getString(key: String, default: String) = default
        override fun getFloat(key: String, default: Float) = default
        override fun putBoolean(key: String, value: Boolean) {}
        override fun putString(key: String, value: String) {}
        override fun clearAll() {}
        override fun addListener(listener: PreferencesListener) {}
        override fun removeListener(listener: PreferencesListener) {}
    }
}
