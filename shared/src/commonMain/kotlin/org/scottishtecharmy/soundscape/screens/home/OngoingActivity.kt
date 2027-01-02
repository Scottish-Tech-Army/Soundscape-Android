package org.scottishtecharmy.soundscape.screens.home

import org.jetbrains.compose.resources.StringResource
import org.scottishtecharmy.soundscape.geoengine.StreetPreviewEnabled
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.unavailable_location_simulated
import org.scottishtecharmy.soundscape.resources.unavailable_route_playing
import org.scottishtecharmy.soundscape.resources.unavailable_tutorial_running

/**
 * What the user is in the middle of. Some actions would end it, or spoil it, without saying so:
 * starting a beacon replaces the route being followed, and simulating a location moves the user
 * away from it. As in the original iOS app, those actions are unavailable until it's finished.
 *
 * Each `...BlockedBy` is the reason that the action is unavailable, or null when it's available.
 */
data class OngoingActivity(
    val routePlaying: Boolean = false,
    val simulatingLocation: Boolean = false,
    val tutorialRunning: Boolean = false,
) {
    private val route get() = Res.string.unavailable_route_playing.takeIf { routePlaying }
    private val simulation
        get() = Res.string.unavailable_location_simulated.takeIf { simulatingLocation }
    private val tutorial get() = Res.string.unavailable_tutorial_running.takeIf { tutorialRunning }

    val startBeaconBlockedBy: StringResource? get() = route

    /** The marker could be one of the route's waypoints. */
    val editMarkerBlockedBy: StringResource? get() = route

    /** Not blocked by a simulation which is already running: that can be moved, once confirmed. */
    val simulateLocationBlockedBy: StringResource? get() = route ?: tutorial

    val startRouteBlockedBy: StringResource? get() = route ?: simulation ?: tutorial

    /** Only for starting the tutorial. One that is running can always be cancelled. */
    val startTutorialBlockedBy: StringResource? get() = route ?: simulation
}

fun HomeState.ongoingActivity(tutorialRunning: Boolean) = OngoingActivity(
    // A beacon is played as a route with one waypoint, but replacing it loses nothing
    routePlaying = (currentRouteData.routeData != null) && !currentRouteData.beaconOnly,
    simulatingLocation = streetPreviewState.enabled != StreetPreviewEnabled.OFF,
    tutorialRunning = tutorialRunning,
)
