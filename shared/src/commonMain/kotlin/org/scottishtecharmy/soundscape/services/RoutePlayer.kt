package org.scottishtecharmy.soundscape.services

import org.scottishtecharmy.soundscape.i18n.resolveGrammarMarkers
import org.scottishtecharmy.soundscape.i18n.protectName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.database.local.dao.RouteDao
import org.scottishtecharmy.soundscape.database.local.model.MarkerEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteWithMarkers
import org.scottishtecharmy.soundscape.geoengine.formatDistanceAndDirection
import org.scottishtecharmy.soundscape.geoengine.utils.distance
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.createCheapRuler
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.i18n.isDescribedPlace
import org.scottishtecharmy.soundscape.resources.beacon_set_described_place
import org.scottishtecharmy.soundscape.resources.beacon_set_described_place_short_route
import org.scottishtecharmy.soundscape.resources.behavior_scavenger_hunt_callout_next_flag
import org.scottishtecharmy.soundscape.resources.behavior_scavenger_hunt_callout_next_flag_short_route
import org.scottishtecharmy.soundscape.resources.route_end_completed_accessibility
import org.scottishtecharmy.soundscape.resources.route_reverse_name
import org.scottishtecharmy.soundscape.services.mediacontrol.MediaControllableService
import org.scottishtecharmy.soundscape.utils.Analytics

class RoutePlayer(
    val service: MediaControllableService,
    private val routeDao: RouteDao,
    private val analytics: Analytics? = null,
) {
    private var currentRouteData: RouteWithMarkers? = null
    private var currentMarker = -1
    private val coroutineScope = CoroutineScope(Job())
    private var locationMonitoringJob: Job? = null
    private var transitionJob: Job? = null
    // Transitions run one at a time, in the order they were asked for. A cancelled transition
    // that had already started runs to completion before the next, so the last waypoint chosen
    // is always the one whose beacon ends up playing.
    private val transitionDispatcher = Dispatchers.Default.limitedParallelism(1)

    // Flow to return current route data
    private val _currentRouteFlow = MutableStateFlow(RoutePlayerState())
    var currentRouteFlow: StateFlow<RoutePlayerState> = _currentRouteFlow

    /**
     * startBeacon creates a temporary route with a single waypoint and starts playing it. This
     * means that the same UI code can be used to control the beacon as for a real route.
     * @param beaconLocation The location to place the beacon at
     * @param beaconName The name of the beacon
     */
    fun startBeacon(beaconLocation: LngLatAlt, beaconName: String) {
        currentMarker = 0
        analytics?.logEvent("startBeacon", null)

        // If the beacon start point is more than 30m away, then we can have it as a destination
        // and track our distance to it. Note that this is separate from RoutePlayerState.beaconOnly
        // below, which says that this playback is a beacon rather than a route regardless of how
        // far away it is - the UI uses that to hide the route-only controls.
        val currentLocation = service.filteredLocationFlow.value
        var trackDistance = false
        if (currentLocation != null) {
            val distance =
                beaconLocation.createCheapRuler().distance(
                    LngLatAlt(currentLocation.longitude, currentLocation.latitude),
                    beaconLocation
                )
            if (distance > 30.0)
                trackDistance = true
        }

        val marker = MarkerEntity(
            name = beaconName,
            longitude = beaconLocation.longitude,
            latitude = beaconLocation.latitude,
        )
        val waypoints = listOf(marker)

        currentRouteData = RouteWithMarkers(
            RouteEntity(0, beaconName, ""),
            waypoints
        )
        _currentRouteFlow.update {
            it.copy(
                routeData = currentRouteData,
                currentWaypoint = currentMarker,
                beaconOnly = true
            )
        }
        // A mute only lasts for the playback it was made in: a new beacon always starts audible
        service.unmuteBeacon()
        play()

        if (trackDistance) {
            // We want to describe how far we are and a route completion
            startMonitoringLocation()
        }
    }

    /** startRoute starts playback of a route from the database.
     * @param routeId The id of the route to play
     * @param reverse If true, play the route in reverse order (from last waypoint to first)
     * @param startWaypoint The waypoint index to resume playback at, e.g. when restoring a route
     * that was in progress before sleep mode was entered
     */
    fun startRoute(routeId: Long, reverse: Boolean = false, startWaypoint: Int = 0) {
        analytics?.logEvent(if (reverse) "startRouteReverse" else "startRoute", null)
        coroutineScope.launch {
            val route = routeDao.getRouteWithMarkers(routeId) ?: return@launch
            // A route with no waypoints has nothing to play
            if (route.markers.isEmpty()) return@launch
            val routeData = if (reverse) {
                val reverseName = resolveGrammarMarkers(getString(Res.string.route_reverse_name, protectName(route.route.name)))
                RouteWithMarkers(
                    RouteEntity(route.route.routeId, reverseName, route.route.description),
                    route.markers.reversed()
                )
            } else {
                route
            }
            currentRouteData = routeData
            currentMarker = startWaypoint.coerceIn(0, routeData.markers.size - 1)
            _currentRouteFlow.update {
                it.copy(
                    routeData = currentRouteData,
                    currentWaypoint = currentMarker,
                    beaconOnly = false,
                    reverse = reverse
                )
            }
            // A mute only lasts for the playback it was made in: a new route always starts audible
            service.unmuteBeacon()
            play()
        }
        startMonitoringLocation()
    }

    fun stopMonitoringLocation() {
        locationMonitoringJob?.cancel()
    }

    fun startMonitoringLocation() {
        locationMonitoringJob?.cancel()
        locationMonitoringJob = coroutineScope.launch {
            // Observe location updates from the service
            service.filteredLocationFlow.collect { value ->
                if (value != null) {
                    currentRouteData?.let { route ->
                        if (currentMarker < route.markers.size) {
                            val location = route.markers[currentMarker].getLngLatAlt()
                            val distanceToWaypoint = distance(
                                location.latitude,
                                location.longitude,
                                value.latitude,
                                value.longitude
                            )
                            if (distanceToWaypoint < 12.0) {
                                if ((currentMarker + 1) < route.markers.size) {
                                    // We're within 12m of the marker, move on to the next one
                                    moveToNext(false)
                                } else {
                                    // We've reached the end of the route
                                    val endOfRouteText = resolveGrammarMarkers(getString(
                                        Res.string.route_end_completed_accessibility,
                                        protectName(route.route.name)))
                                    service.speakText(
                                        endOfRouteText,
                                        AudioType.STANDARD
                                    )

                                    // Stop the beacon
                                    logPlayback("complete")
                                    endPlayback()
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private fun createBeaconAtWaypoint(index: Int, userInitiated: Boolean) {
        currentRouteData?.let { route ->
            if (index < route.markers.size) {
                val location = route.markers[index].getLngLatAlt()

                val currentLocation = service.filteredLocationFlow.value
                if (currentLocation != null) {
                    val distance =
                        location.createCheapRuler().distance(
                            LngLatAlt(currentLocation.longitude, currentLocation.latitude),
                            location
                        )
                    val localized = ComposeLocalizedStrings()
                    val name = route.markers[index].name
                    // A place that is named by where it is («On Dundas Street near…») already
                    // has its preposition, so it can't follow "Beacon set on"
                    val described = isDescribedPlace(name, localized)
                    val distanceText = formatDistanceAndDirection(distance, null, localized)
                    val beaconSetText = kotlinx.coroutines.runBlocking {
                        resolveGrammarMarkers(
                            if (route.markers.size > 1) {
                                getString(
                                    if (described) Res.string.beacon_set_described_place
                                    else Res.string.behavior_scavenger_hunt_callout_next_flag,
                                    protectName(name),
                                    distanceText,
                                    (index + 1).toString(),
                                    (route.markers.size).toString()
                                )
                            } else {
                                getString(
                                    if (described) Res.string.beacon_set_described_place_short_route
                                    else Res.string.behavior_scavenger_hunt_callout_next_flag_short_route,
                                    protectName(name),
                                    distanceText
                                )
                            }
                        )
                    }
                    if (userInitiated) service.clearTextToSpeechQueue()
                    service.speakText(
                        beaconSetText,
                        AudioType.LOCALIZED, location.latitude, location.longitude, 0.0
                    )
                }

                service.createBeacon(location, false)
            }
        }
    }

    private fun logPlayback(action: String) {
        analytics?.logEvent("routePlayback", mapOf("action" to action))
    }

    /** Stops the route or beacon at the user's request. */
    fun stopRoute() {
        logPlayback("stop")
        endPlayback()
    }

    private fun endPlayback() {
        transitionJob?.cancel()
        service.destroyBeacon()
        _currentRouteFlow.update {
            it.copy(
                routeData = null,
                currentWaypoint = 0
            )
        }
        currentRouteData = null
        stopMonitoringLocation()
    }

    fun play() {
        createBeaconAtWaypoint(currentMarker, true)
    }

    fun moveToNext(userInitiated: Boolean): Boolean {
        currentRouteData?.let { route ->
            if (route.markers.size > 1) {
                if ((currentMarker + 1) < route.markers.size) {
                    currentMarker++
                    _currentRouteFlow.update { it.copy(currentWaypoint = currentMarker) }
                    if (userInitiated) logPlayback("skipNext")
                    transitionToWaypoint(currentMarker, userInitiated)
                    return true
                }
            }
        }
        return false
    }

    fun moveToPrevious(userInitiated: Boolean): Boolean {
        currentRouteData?.let { route ->
            if (route.markers.size > 1) {
                if (currentMarker > 0) {
                    currentMarker--
                    _currentRouteFlow.update { it.copy(currentWaypoint = currentMarker) }
                    if (userInitiated) logPlayback("skipPrevious")
                    transitionToWaypoint(currentMarker, userInitiated)
                    return true
                }
            }
        }
        return false
    }

    /**
     * Move the beacon to another waypoint. Creating the beacon audio can block on the audio
     * engine (WAV decode, native lock), so it's dispatched off the caller's thread - callers of
     * moveToNext()/moveToPrevious() rely on their Boolean return being available immediately.
     */
    private fun transitionToWaypoint(waypoint: Int, userInitiated: Boolean) {
        transitionJob?.cancel()
        transitionJob = coroutineScope.launch(transitionDispatcher) {
            createBeaconAtWaypoint(waypoint, userInitiated)
        }
    }

    fun isPlaying(): Boolean {
        return (currentRouteData != null)
    }

    /**
     * The name of the waypoint the beacon is currently on - for a beacon rather than a route,
     * the name it was started with. Null when nothing is playing.
     */
    fun currentWaypointName(): String? {
        val route = currentRouteData ?: return null
        return route.markers.getOrNull(currentMarker)?.name ?: route.route.name
    }

    override fun toString(): String {
        currentRouteData?.let { route ->
            var state = ""
            state += "Route : ${route.route.name}\n"
            for ((index, waypoint) in route.markers.withIndex()) {
                state += "  ${waypoint.name} at ${waypoint.latitude},${waypoint.longitude}"
                state += if (index == currentMarker) {
                    " <current>\n"
                } else {
                    "\n"
                }
            }

            return state
        }
        return "No current route set."
    }
}
