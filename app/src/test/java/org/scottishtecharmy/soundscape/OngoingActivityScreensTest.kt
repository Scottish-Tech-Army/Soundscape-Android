package org.scottishtecharmy.soundscape

import android.app.Application
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasStateDescription
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.scottishtecharmy.soundscape.components.LocationListActions
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.preferences.PreferencesListener
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.screens.home.OngoingActivity
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.home.SharedDrawerContent
import org.scottishtecharmy.soundscape.screens.home.locationDetails.SharedLocationDetailsScreen
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.MarkersAndRoutesList
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.MarkersAndRoutesUiState
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.routedetailsscreen.SharedRouteDetailsScreen
import org.scottishtecharmy.soundscape.ui.theme.SoundscapeTheme

/** The screens don't offer what would disturb a route, a location simulation or the tutorial. */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w360dp-h800dp-xhdpi", sdk = [35], application = Application::class)
class OngoingActivityScreensTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val calls = mutableListOf<String>()
    private val playing = OngoingActivity(routePlaying = true)
    private val simulating = OngoingActivity(simulatingLocation = true)
    private val place =
        LocationDescription(name = "Cafe", location = LngLatAlt(-4.3, 55.9), databaseId = 1L)

    private fun show(content: @Composable () -> Unit) =
        composeRule.setContent { SoundscapeTheme { content() } }

    private fun showLocation(ongoing: OngoingActivity) = show {
        SharedLocationDetailsScreen(
            locationDescription = place,
            userLocation = null,
            preferencesProvider = NoMap,
            onNavigateUp = {},
            onStartBeacon = { _, _ -> calls += "beacon" },
            onEditMarker = { calls += "edit" },
            onEnableStreetPreview = { calls += "simulate" },
            onShareLocation = { calls += "share" },
            ongoingActivity = ongoing,
        )
    }

    private fun showRoute(isRoutePlaying: Boolean, ongoing: OngoingActivity) = show {
        SharedRouteDetailsScreen(
            routeName = "Walk",
            routeDescription = "",
            waypoints = listOf(place),
            isRoutePlaying = isRoutePlaying,
            userLocation = null,
            heading = 0f,
            preferencesProvider = NoMap,
            onNavigateUp = {},
            onStartRoute = { calls += "start" },
            onStartRouteInReverse = { calls += "reverse" },
            onStopRoute = { calls += "stop" },
            onEditRoute = { calls += "edit" },
            ongoingActivity = ongoing,
        )
    }

    private fun showMenu(ongoing: OngoingActivity) = show {
        SharedDrawerContent(
            onClose = {},
            onNavigate = {},
            rateSoundscape = {},
            contactSupport = {},
            offlineMaps = {},
            toggleTutorial = { calls += "tutorial" },
            tutorialRunning = ongoing.tutorialRunning,
            recordingEnabled = false,
            ongoingActivity = ongoing,
        )
    }

    private fun press(tag: String) = composeRule.onNodeWithTag(tag).performScrollTo().performClick()

    /** Disabled, with the reason given, and nothing happens on a press. */
    private fun assertBlocked(tag: String, reason: String) {
        composeRule.onNodeWithTag(tag)
            .assertIsNotEnabled()
            .assert(hasStateDescription(reason))
        press(tag)
        assertEquals(emptyList<String>(), calls)
    }

    @Test
    fun locationActionsWorkWhenIdle() {
        showLocation(OngoingActivity())
        press("locationDetailsStartBeacon")
        press("locationDetailsEditMarker")
        press("locationDetailsStreetPreview")
        assertEquals(listOf("beacon", "edit", "simulate"), calls)
    }

    @Test
    fun locationActionsWhichDisturbRouteAreDisabled() {
        showLocation(playing)
        val reason = "Not available while a route is playing"
        assertBlocked("locationDetailsStartBeacon", reason)
        assertBlocked("locationDetailsEditMarker", reason)
        assertBlocked("locationDetailsStreetPreview", reason)
        press("locationDetailsShare")
        assertEquals(listOf("share"), calls)
    }

    @Test
    fun simulatingAnotherLocationAsksFirst() {
        showLocation(simulating)
        press("locationDetailsStreetPreview")
        assertEquals(emptyList<String>(), calls)
        composeRule.onNodeWithTag("restartSimulationCancel").performClick()
        composeRule.onNodeWithTag("restartSimulationConfirm").assertDoesNotExist()
        assertEquals(emptyList<String>(), calls)

        press("locationDetailsStreetPreview")
        composeRule.onNodeWithTag("restartSimulationConfirm").performClick()
        composeRule.onNodeWithTag("restartSimulationConfirm").assertDoesNotExist()
        assertEquals(listOf("simulate"), calls)
    }

    @Test
    fun routeCantStartWhileSimulating() {
        showRoute(isRoutePlaying = false, ongoing = simulating)
        val reason = "Not available while simulating a location"
        assertBlocked("routeDetailsStartButton", reason)
        assertBlocked("routeDetailsStartReverseButton", reason)
        composeRule.onNodeWithTag("routeDetailsEditButton").assertIsEnabled()
    }

    @Test
    fun routeCantBeEditedWhilePlaying() {
        showRoute(isRoutePlaying = true, ongoing = playing)
        assertBlocked("routeDetailsEditButton", "Not available while a route is playing")
        press("routeDetailsStopButton")
        assertEquals(listOf("stop"), calls)
    }

    @Test
    fun tutorialCantStartDuringRoute() {
        showMenu(playing)
        assertBlocked("menuAudioTutorial", "Not available while a route is playing")
        composeRule.onNodeWithTag("menuSettings").assertIsEnabled()
    }

    @Test
    fun runningTutorialCanAlwaysBeCancelled() {
        showMenu(OngoingActivity(simulatingLocation = true, tutorialRunning = true))
        composeRule.onNodeWithTag("menuAudioTutorialCancel").assertIsEnabled()
        press("menuAudioTutorialCancel")
        assertEquals(listOf("tutorial"), calls)
    }

    /** The lists offer starting as a screen reader action, which is left out while blocked. */
    @Test
    fun listsLeaveOutBlockedActions() {
        fun actions(markers: Boolean, allowed: Boolean) = @Composable {
            MarkersAndRoutesList(
                uiState = MarkersAndRoutesUiState(
                    entries = listOf(place.copy(name = "$markers $allowed")),
                    markers = markers,
                ),
                userLocation = null,
                onSelect = {},
                onStartPlayback = {},
                itemActions = LocationListActions(canStartBeacon = allowed),
                canStartRoute = allowed,
            )
        }
        show {
            Column {
                for (markers in listOf(true, false)) {
                    for (allowed in listOf(true, false)) {
                        Box(Modifier.weight(1f)) { actions(markers, allowed)() }
                    }
                }
            }
        }
        fun count(markers: Boolean, allowed: Boolean) =
            composeRule.onNode(hasContentDescription("$markers $allowed", substring = true))
                .fetchSemanticsNode().config
                .getOrNull(SemanticsActions.CustomActions).orEmpty().size
        for (markers in listOf(true, false)) {
            assertEquals(1, count(markers, true) - count(markers, false))
        }
    }

    private object NoMap : PreferencesProvider {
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
