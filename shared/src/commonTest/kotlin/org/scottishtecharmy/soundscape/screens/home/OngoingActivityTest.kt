package org.scottishtecharmy.soundscape.screens.home

import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteWithMarkers
import org.scottishtecharmy.soundscape.geoengine.StreetPreviewEnabled
import org.scottishtecharmy.soundscape.geoengine.StreetPreviewState
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.unavailable_location_simulated
import org.scottishtecharmy.soundscape.resources.unavailable_route_playing
import org.scottishtecharmy.soundscape.resources.unavailable_tutorial_running
import org.scottishtecharmy.soundscape.services.RoutePlayerState
import kotlin.test.Test
import kotlin.test.assertEquals

/** The rules are those of the original iOS app: LocationAction, RouteAction and the main menu. */
class OngoingActivityTest {

    private val route = RouteWithMarkers(RouteEntity(name = "Walk", description = ""), emptyList())

    @Test
    fun nothingIsBlockedWhenIdle() {
        with(HomeState().ongoingActivity(tutorialRunning = false)) {
            assertEquals(OngoingActivity(), this)
            assertEquals(null, startBeaconBlockedBy)
            assertEquals(null, editMarkerBlockedBy)
            assertEquals(null, simulateLocationBlockedBy)
            assertEquals(null, startRouteBlockedBy)
            assertEquals(null, startTutorialBlockedBy)
        }
    }

    @Test
    fun routeBlocksEverythingThatWouldEndOrSpoilIt() {
        val state = HomeState(currentRouteData = RoutePlayerState(routeData = route))
        with(state.ongoingActivity(tutorialRunning = false)) {
            val reason = Res.string.unavailable_route_playing
            assertEquals(reason, startBeaconBlockedBy)
            assertEquals(reason, editMarkerBlockedBy)
            assertEquals(reason, simulateLocationBlockedBy)
            assertEquals(reason, startRouteBlockedBy)
            assertEquals(reason, startTutorialBlockedBy)
        }
    }

    /** A single beacon is played as a route too, but it can be replaced by another one. */
    @Test
    fun singleBeaconBlocksNothing() {
        val state =
            HomeState(currentRouteData = RoutePlayerState(routeData = route, beaconOnly = true))
        assertEquals(OngoingActivity(), state.ongoingActivity(tutorialRunning = false))
    }

    @Test
    fun simulatedLocationBlocksRoutesAndTutorial() {
        for (enabled in listOf(StreetPreviewEnabled.INITIALIZING, StreetPreviewEnabled.ON)) {
            val state = HomeState(streetPreviewState = StreetPreviewState(enabled))
            with(state.ongoingActivity(tutorialRunning = false)) {
                val reason = Res.string.unavailable_location_simulated
                assertEquals(reason, startRouteBlockedBy)
                assertEquals(reason, startTutorialBlockedBy)
                assertEquals(null, startBeaconBlockedBy)
                assertEquals(null, editMarkerBlockedBy)
                // It asks whether to restart instead
                assertEquals(null, simulateLocationBlockedBy)
            }
        }
    }

    /** The tutorial has the user start a beacon and save a marker, so those have to work. */
    @Test
    fun tutorialBlocksRoutesAndSimulation() {
        with(HomeState().ongoingActivity(tutorialRunning = true)) {
            val reason = Res.string.unavailable_tutorial_running
            assertEquals(reason, startRouteBlockedBy)
            assertEquals(reason, simulateLocationBlockedBy)
            assertEquals(null, startBeaconBlockedBy)
            assertEquals(null, editMarkerBlockedBy)
        }
    }
}
