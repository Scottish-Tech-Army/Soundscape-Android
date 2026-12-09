@file:OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)

package org.scottishtecharmy.soundscape.actions

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.database.local.dao.RouteDao
import org.scottishtecharmy.soundscape.database.local.model.MarkerEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteMarkerCrossRef
import org.scottishtecharmy.soundscape.database.local.model.RouteWithMarkers
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.filters.TrackedCallout
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.PluralKey
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.locationprovider.DeviceDirection
import org.scottishtecharmy.soundscape.locationprovider.SoundscapeLocation
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.services.BeaconState
import org.scottishtecharmy.soundscape.services.RoutePlayerState
import org.scottishtecharmy.soundscape.services.mediacontrol.MediaControllableService
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import org.scottishtecharmy.soundscape.geoengine.callouts.CalloutVerbosity
import kotlin.test.assertTrue

/**
 * Returns "KeyName(arg1,arg2)" for every key so assertions can pin down exactly which
 * StringKey the executor chose, without depending on real translated copy.
 */
private class FakeLocalizedStrings : LocalizedStrings {
    override fun get(key: StringKey, vararg args: Any?): String =
        "${key.name}(${args.joinToString(",")})"

    override fun getOrNull(key: StringKey, vararg args: Any?): String? = get(key, *args)

    override fun getPlural(key: PluralKey, quantity: Int, vararg args: Any?): String =
        "$key($quantity)"

    override fun resolveFeatureClass(key: String): String? = null
}

/** Only the lookups the executor makes are implemented. */
private class FakeRouteDao(
    private val routes: List<RouteEntity> = emptyList(),
    private val markers: List<MarkerEntity> = emptyList(),
) : RouteDao {
    override suspend fun getAllRoutes(): List<RouteEntity> = routes
    override suspend fun getAllMarkers(): List<MarkerEntity> = markers
    override suspend fun getRouteById(routeId: Long): RouteEntity? =
        routes.firstOrNull { it.routeId == routeId }

    override suspend fun getMarkerById(markerId: Long): MarkerEntity? =
        markers.firstOrNull { it.markerId == markerId }

    private fun unused(): Nothing = throw NotImplementedError("not used by the action executor")

    override suspend fun insertMarker(marker: MarkerEntity): Long = unused()
    override suspend fun updateMarker(marker: MarkerEntity): Unit = unused()
    override suspend fun getMarkerByLocation(longitude: Double, latitude: Double): MarkerEntity? =
        unused()

    override fun getAllMarkersFlow(): Flow<List<MarkerEntity>> = unused()
    override suspend fun insertRoute(route: RouteEntity): Long = unused()
    override suspend fun addMarkerToRoute(crossRef: RouteMarkerCrossRef): Unit = unused()
    override suspend fun removeMarkerFromRoute(routeId: Long, markerId: Long): Unit = unused()
    override suspend fun removeMarkersForRoute(routeId: Long): Unit = unused()
    override suspend fun getMarkerCrossReference(routeId: Long): List<RouteMarkerCrossRef> =
        unused()

    override fun getAllRoutesFlow(): Flow<List<RouteEntity>> = unused()
    override suspend fun removeRoute(routeId: Long): Unit = unused()
    override suspend fun removeMarker(markerId: Long): Unit = unused()
    override suspend fun deleteAllRouteMarkerCrossRefs(): Unit = unused()
    override suspend fun deleteAllMarkers(): Unit = unused()
    override suspend fun deleteAllRoutes(): Unit = unused()
}

/**
 * Records the service calls the executor makes, in order, so tests can assert both
 * *what* was invoked and that cancelCallout precedes the callout it clears for.
 */
private class FakeService : MediaControllableService {
    val calls = mutableListOf<String>()

    val locationFlowState = MutableStateFlow<SoundscapeLocation?>(SoundscapeLocation())
    override val locationFlow: StateFlow<SoundscapeLocation?> = locationFlowState

    val gridStateFlowState = MutableStateFlow<GridState?>(GridState())
    override val gridStateFlow: StateFlow<GridState?> = gridStateFlowState

    /** Each of these mirrors "a route is playing" for the media-key style calls. */
    var routeCommandsSucceed = true

    val startBeaconCalls = mutableListOf<Pair<LngLatAlt, String>>()
    val routeStartCalls = mutableListOf<Long>()
    val routeStartReverseCalls = mutableListOf<Long>()

    override fun myLocation() { calls.add("myLocation") }
    override fun whatsAroundMe() { calls.add("whatsAroundMe") }
    override fun aheadOfMe() { calls.add("aheadOfMe") }
    override fun nearbyMarkers() { calls.add("nearbyMarkers") }
    override fun calloutBeacon() { calls.add("calloutBeacon") }
    override fun beaconMoreInfo() { calls.add("beaconMoreInfo") }
    override fun cancelCallout() { calls.add("cancelCallout") }

    override fun routeMute(): Boolean {
        calls.add("routeMute")
        return routeCommandsSucceed
    }

    override fun unmuteBeacon() {}
    override fun routeSkipNext(): Boolean {
        calls.add("routeSkipNext")
        return routeCommandsSucceed
    }

    override fun routeSkipPrevious(): Boolean {
        calls.add("routeSkipPrevious")
        return routeCommandsSucceed
    }

    override fun routeStop() { calls.add("routeStop") }

    override fun routeStartById(routeId: Long) {
        calls.add("routeStartById")
        routeStartCalls.add(routeId)
    }

    override fun routeStartReverse(routeId: Long) {
        calls.add("routeStartReverse")
        routeStartReverseCalls.add(routeId)
    }

    override fun startBeacon(location: LngLatAlt, name: String) {
        calls.add("startBeacon")
        startBeaconCalls.add(location to name)
    }

    override fun destroyBeacon() { calls.add("destroyBeacon") }

    override fun setCalloutVerbosity(verbosity: CalloutVerbosity) {
        calls.add("setCalloutVerbosity($verbosity)")
    }

    /**
     * What the route player says is loaded. Separate from [routeCommandsSucceed], which is
     * only whether the skip call itself moved: the executor consults this to tell a refused
     * skip at the end of a route apart from one with nothing playing at all.
     */
    val currentRouteFlowState = MutableStateFlow(RoutePlayerState())
    override val currentRouteFlow: StateFlow<RoutePlayerState> = currentRouteFlowState

    // --- Unused by the executor ---
    override val filteredLocationFlow: StateFlow<SoundscapeLocation?> = MutableStateFlow(null)
    override val orientationFlow: StateFlow<DeviceDirection?> = MutableStateFlow(null)
    val beaconFlowState = MutableStateFlow(BeaconState())
    override val beaconFlow: StateFlow<BeaconState> = beaconFlowState
    override var menuActive: Boolean = false

    override fun speakText(
        text: String,
        type: AudioType,
        latitude: Double,
        longitude: Double,
        heading: Double,
    ) = unused()

    override fun clearTextToSpeechQueue() = unused()
    override fun createBeacon(location: LngLatAlt?, headingOnly: Boolean) = unused()
    override fun speak2dText(text: String, clearQueue: Boolean, earcon: String?) = unused()
    override fun callbackHoldOff() = unused()
    override fun requestAudioFocus(): Boolean = unused()
    override fun getLocationDescription(location: LngLatAlt): LocationDescription = unused()
    override suspend fun searchResult(query: String): List<LocationDescription>? = unused()
    override fun isAudioEngineBusy(): Boolean = unused()
    override fun speakCallout(callout: TrackedCallout?, addModeEarcon: Boolean): Long = unused()

    /** The executor must never speak for itself — the assistant owns that. */
    private fun unused(): Nothing =
        throw AssertionError("the action executor should not reach this service method")
}

private fun route(id: Long, name: String) = RouteEntity(routeId = id, name = name, description = "")

private fun marker(id: Long, name: String, lon: Double, lat: Double) =
    MarkerEntity(markerId = id, name = name, longitude = lon, latitude = lat)

/** A route player state with [waypointCount] markers loaded, sitting on [currentWaypoint]. */
private fun playing(waypointCount: Int, currentWaypoint: Int) = RoutePlayerState(
    routeData = RouteWithMarkers(
        route(1, "Commute"),
        (1..waypointCount).map { marker(it.toLong(), "Stop $it", lon = -4.3, lat = 55.9) },
    ),
    currentWaypoint = currentWaypoint,
)

private fun executor(
    service: FakeService? = FakeService(),
    dao: RouteDao = FakeRouteDao(),
) = SoundscapeActionExecutor(service, dao, FakeLocalizedStrings())

class SoundscapeActionExecutorTest {

    // ── Settings ──────────────────────────────────────────────────────────────

    /** A setting makes no sound of its own, so unlike a callout it is confirmed in words. */
    @Test
    fun settingTheAmountOfDetailSavesItAndSaysSo() = runTest {
        val service = FakeService()
        val result =
            executor(service).execute(SoundscapeAction.SetCalloutDetail(CalloutVerbosity.QUIET))
        assertIs<ActionResult.Ok>(result)
        assertEquals("CalloutDetailSet(CalloutDetailQuiet())", result.speech)
        assertContentEquals(listOf("setCalloutVerbosity(QUIET)"), service.calls)
    }

    /** Gemini passes a word, in whatever case: the stored value or the name as displayed. */
    @Test
    fun settingTheAmountOfDetailByName() = runTest {
        for (name in listOf("Quiet", "quiet", " QUIET ", "CalloutDetailQuiet()")) {
            val service = FakeService()
            val result = executor(service).execute(SoundscapeAction.SetCalloutDetailNamed(name))
            assertIs<ActionResult.Ok>(result, name)
            assertContentEquals(listOf("setCalloutVerbosity(QUIET)"), service.calls, name)
        }
    }

    @Test
    fun silentIsAnAmountOfDetailToo() = runTest {
        val service = FakeService()
        val result = executor(service).execute(SoundscapeAction.SetCalloutDetailNamed("silent"))
        assertIs<ActionResult.Ok>(result)
        assertEquals("CalloutDetailSet(CalloutDetailSilent())", result.speech)
        assertContentEquals(listOf("setCalloutVerbosity(SILENT)"), service.calls)
    }

    @Test
    fun anUnknownAmountOfDetailIsReportedAndChangesNothing() = runTest {
        val service = FakeService()
        val result = executor(service).execute(SoundscapeAction.SetCalloutDetailNamed("Loud"))
        assertIs<ActionResult.NotFound>(result)
        assertEquals("ActionNoSuchCalloutDetail(Loud)", result.speech)
        assertTrue(service.calls.isEmpty())
    }

    @Test
    fun settingTheAmountOfDetailNeedsTheService() = runTest {
        val result = executor(service = null)
            .execute(SoundscapeAction.SetCalloutDetail(CalloutVerbosity.BALANCED))
        assertIs<ActionResult.NotReady>(result)
    }

    // ── Callouts ──────────────────────────────────────────────────────────────

    @Test
    fun eachCalloutActionReachesItsServiceMethod() = runTest {
        val cases = listOf(
            SoundscapeAction.MyLocation to "myLocation",
            SoundscapeAction.AroundMe to "whatsAroundMe",
            SoundscapeAction.AheadOfMe to "aheadOfMe",
            SoundscapeAction.NearbyMarkers to "nearbyMarkers",
            SoundscapeAction.CalloutBeacon to "calloutBeacon",
            SoundscapeAction.BeaconInfo to "beaconMoreInfo",
        )
        for ((action, expected) in cases) {
            val service = FakeService()
            val result = executor(service).execute(action)
            assertIs<ActionResult.Ok>(result, "$action")
            // Success speaks nothing: the spatial callout is the response.
            assertNull(result.speech, "$action")
            assertContentEquals(listOf("cancelCallout", expected), service.calls, "$action")
        }
    }

    @Test
    fun calloutCancelsAnyInFlightOneFirstSoARepeatRepeats() = runTest {
        // CalloutController toggles a repeated callout off; the executor must clear
        // that state before issuing, or asking Siri twice would silence the app.
        val service = FakeService()
        executor(service).execute(SoundscapeAction.AroundMe)
        assertEquals(0, service.calls.indexOf("cancelCallout"))
        assertEquals(1, service.calls.indexOf("whatsAroundMe"))
    }

    @Test
    fun calloutWithoutLocationFix_isNotReadyAndIssuesNothing() = runTest {
        val service = FakeService().apply { locationFlowState.value = null }
        val result = executor(service).execute(SoundscapeAction.MyLocation)
        assertIs<ActionResult.NotReady>(result)
        assertEquals(ActionResult.Reason.NO_LOCATION_FIX, result.reason)
        assertEquals("ActionNoLocation()", result.speech)
        assertTrue(service.calls.isEmpty())
    }

    @Test
    fun calloutWithoutMapData_isNotReadyAndIssuesNothing() = runTest {
        val service = FakeService().apply { gridStateFlowState.value = null }
        val result = executor(service).execute(SoundscapeAction.AheadOfMe)
        assertIs<ActionResult.NotReady>(result)
        assertEquals(ActionResult.Reason.NO_MAP_DATA, result.reason)
        assertEquals("ActionNoMapData()", result.speech)
        assertTrue(service.calls.isEmpty())
    }

    @Test
    fun calloutWaitsForAColdServiceToBecomeReadyWithinTheTimeout() = runTest {
        // Mirrors an assistant cold start: the geo engine is coming up, and the fix and
        // tiles land after the intent has already been dispatched.
        val service = FakeService().apply {
            locationFlowState.value = null
            gridStateFlowState.value = null
        }
        val ready = launch {
            service.locationFlowState.value = SoundscapeLocation()
            service.gridStateFlowState.value = GridState()
        }
        val result = executor(service).execute(SoundscapeAction.AroundMe, readyTimeoutMs = 5_000)
        ready.join()
        assertIs<ActionResult.Ok>(result)
        assertContentEquals(listOf("cancelCallout", "whatsAroundMe"), service.calls)
    }

    @Test
    fun calloutGivesUpWhenTheServiceNeverBecomesReady() = runTest {
        val service = FakeService().apply { locationFlowState.value = null }
        val result = executor(service).execute(SoundscapeAction.AroundMe, readyTimeoutMs = 5_000)
        assertIs<ActionResult.NotReady>(result)
        assertEquals(ActionResult.Reason.NO_LOCATION_FIX, result.reason)
        assertTrue(service.calls.isEmpty())
    }

    @Test
    fun calloutWithZeroTimeoutDoesNotWait() = runTest {
        // The button path: the app is already up, so a missing fix is a real failure
        // rather than something to sit and wait for.
        val service = FakeService().apply { gridStateFlowState.value = null }
        val result = executor(service).execute(SoundscapeAction.AheadOfMe, readyTimeoutMs = 0)
        assertIs<ActionResult.NotReady>(result)
        assertEquals(ActionResult.Reason.NO_MAP_DATA, result.reason)
    }

    // ── Routes ────────────────────────────────────────────────────────────────

    @Test
    fun startRouteNamed_fuzzyMatchesAndConfirmsWithTheSavedName() = runTest {
        val service = FakeService()
        val dao = FakeRouteDao(routes = listOf(route(1, "Riverside Walk"), route(2, "Tesco Express")))
        val result = executor(service, dao).execute(SoundscapeAction.StartRouteNamed("Tesco"))
        assertIs<ActionResult.Ok>(result)
        // Confirms with the saved name, not the spoken one, so the user hears which
        // route the fuzzy match actually landed on.
        assertEquals("ActionRouteStarted(Tesco Express)", result.speech)
        assertContentEquals(listOf(2L), service.routeStartCalls)
    }

    @Test
    fun startRouteNamed_withNoRoutesSaved_isNotReadyRatherThanNotFound() = runTest {
        val result = executor(dao = FakeRouteDao()).execute(SoundscapeAction.StartRouteNamed("Tesco"))
        assertIs<ActionResult.NotReady>(result)
        assertEquals(ActionResult.Reason.NO_ROUTES_SAVED, result.reason)
        assertEquals("MenuNoRoutes()", result.speech)
    }

    @Test
    fun startRouteNamed_withNoMatch_reportsWhatWasAskedFor() = runTest {
        val service = FakeService()
        val dao = FakeRouteDao(routes = listOf(route(1, "Riverside Walk")))
        val result = executor(service, dao).execute(SoundscapeAction.StartRouteNamed("Zzyzx"))
        assertIs<ActionResult.NotFound>(result)
        assertEquals("Zzyzx", result.query)
        assertEquals("ActionNoSuchRoute(Zzyzx)", result.speech)
        assertTrue(service.routeStartCalls.isEmpty())
    }

    @Test
    fun startRouteById_honoursReverse() = runTest {
        val dao = FakeRouteDao(routes = listOf(route(5, "Commute")))

        val forward = FakeService()
        assertIs<ActionResult.Ok>(
            executor(forward, dao).execute(SoundscapeAction.StartRouteById(5, reverse = false)),
        )
        assertContentEquals(listOf(5L), forward.routeStartCalls)
        assertTrue(forward.routeStartReverseCalls.isEmpty())

        val backward = FakeService()
        assertIs<ActionResult.Ok>(
            executor(backward, dao).execute(SoundscapeAction.StartRouteById(5, reverse = true)),
        )
        assertContentEquals(listOf(5L), backward.routeStartReverseCalls)
        assertTrue(backward.routeStartCalls.isEmpty())
    }

    @Test
    fun startRouteById_withStaleId_reportsItemNotFound() = runTest {
        val service = FakeService()
        val result = executor(service, FakeRouteDao(routes = listOf(route(1, "Commute"))))
            .execute(SoundscapeAction.StartRouteById(99, reverse = false))
        assertIs<ActionResult.NotFound>(result)
        assertEquals("ActionItemNotFound()", result.speech)
        assertTrue(service.routeStartCalls.isEmpty())
    }

    @Test
    fun stopRoute_confirms() = runTest {
        val service = FakeService()
        val result = executor(service).execute(SoundscapeAction.StopRoute)
        assertIs<ActionResult.Ok>(result)
        assertEquals("ActionRouteStopped()", result.speech)
        assertContentEquals(listOf("routeStop"), service.calls)
    }

    @Test
    fun waypointAndMuteCommands_succeedSilentlyWhileARouteIsPlaying() = runTest {
        val cases = listOf(
            SoundscapeAction.NextWaypoint to "routeSkipNext",
            SoundscapeAction.PreviousWaypoint to "routeSkipPrevious",
            SoundscapeAction.ToggleBeaconMute to "routeMute",
        )
        for ((action, expected) in cases) {
            val service = FakeService()
            val result = executor(service).execute(action)
            assertIs<ActionResult.Ok>(result, "$action")
            assertNull(result.speech, "$action")
            assertContentEquals(listOf(expected), service.calls, "$action")
        }
    }

    @Test
    fun waypointAndMuteCommands_reportNoRouteWhenNothingIsPlaying() = runTest {
        for (action in listOf(
            SoundscapeAction.NextWaypoint,
            SoundscapeAction.PreviousWaypoint,
            SoundscapeAction.ToggleBeaconMute,
        )) {
            val service = FakeService().apply { routeCommandsSucceed = false }
            val result = executor(service).execute(action)
            assertIs<ActionResult.NotReady>(result, "$action")
            assertEquals(ActionResult.Reason.NO_ROUTE_ACTIVE, result.reason, "$action")
            assertEquals("ActionNoRouteActive()", result.speech, "$action")
        }
    }

    @Test
    fun waypointCommands_reportTheBoundaryWhenTheRouteIsStillPlaying() = runTest {
        // RoutePlayer.moveToNext/moveToPrevious return false both when nothing is playing
        // and when a route is playing but already at the end asked for. Reporting the
        // second as "No route is playing" tells a user mid-route their route is gone.
        val cases = listOf(
            SoundscapeAction.NextWaypoint to
                Triple(ActionResult.Reason.AT_ROUTE_END, "ActionAtRouteEnd()", 1),
            SoundscapeAction.PreviousWaypoint to
                Triple(ActionResult.Reason.AT_ROUTE_START, "ActionAtRouteStart()", 0),
        )
        for ((action, expected) in cases) {
            val (reason, speech, waypoint) = expected
            val service = FakeService().apply {
                routeCommandsSucceed = false
                currentRouteFlowState.value = playing(waypointCount = 2, currentWaypoint = waypoint)
            }
            val result = executor(service).execute(action)
            assertIs<ActionResult.NotReady>(result, "$action")
            assertEquals(reason, result.reason, "$action")
            assertEquals(speech, result.speech, "$action")
        }
    }

    @Test
    fun waypointCommands_reportASingleWaypointRatherThanABoundary() = runTest {
        // startBeacon() plays a one-marker route so the same UI can drive it, and a saved
        // route can have a single waypoint too. Neither has a first or last to be at.
        for (action in listOf(SoundscapeAction.NextWaypoint, SoundscapeAction.PreviousWaypoint)) {
            val service = FakeService().apply {
                routeCommandsSucceed = false
                currentRouteFlowState.value = playing(waypointCount = 1, currentWaypoint = 0)
            }
            val result = executor(service).execute(action)
            assertIs<ActionResult.NotReady>(result, "$action")
            assertEquals(ActionResult.Reason.NO_OTHER_WAYPOINTS, result.reason, "$action")
            assertEquals("ActionNoOtherWaypoints()", result.speech, "$action")
        }
    }

    @Test
    fun muteCommand_reportsNoRouteEvenMidRoute() = runTest {
        // routeMute()'s false is the one that really does mean nothing is playing, so it
        // keeps the plain message however far through a route the player happens to be.
        val service = FakeService().apply {
            routeCommandsSucceed = false
            currentRouteFlowState.value = playing(waypointCount = 3, currentWaypoint = 1)
        }
        val result = executor(service).execute(SoundscapeAction.ToggleBeaconMute)
        assertIs<ActionResult.NotReady>(result)
        assertEquals(ActionResult.Reason.NO_ROUTE_ACTIVE, result.reason)
        assertEquals("ActionNoRouteActive()", result.speech)
    }

    @Test
    fun setBeaconMuted_togglesOnlyWhenTheStateDiffers() = runTest {
        for (muted in listOf(true, false)) {
            val service = FakeService().apply {
                beaconFlowState.value = BeaconState(muteState = !muted)
            }
            val result = executor(service).execute(SoundscapeAction.SetBeaconMuted(muted))
            assertIs<ActionResult.Ok>(result, "muted=$muted")
            assertNull(result.speech, "muted=$muted")
            assertContentEquals(listOf("routeMute"), service.calls, "muted=$muted")
        }
    }

    @Test
    fun setBeaconMuted_leavesTheBeaconAloneWhenAlreadyInThatState() = runTest {
        // A toggle here would turn "mute the beacon" into unmuting an already muted one.
        for (muted in listOf(true, false)) {
            val service = FakeService().apply {
                beaconFlowState.value = BeaconState(muteState = muted)
                currentRouteFlowState.value = playing(waypointCount = 1, currentWaypoint = 0)
            }
            val result = executor(service).execute(SoundscapeAction.SetBeaconMuted(muted))
            assertIs<ActionResult.Ok>(result, "muted=$muted")
            assertContentEquals(emptyList(), service.calls, "muted=$muted")
        }
    }

    @Test
    fun setBeaconMuted_reportsNoRouteWhenNothingIsPlaying() = runTest {
        // Both branches: the state already matches (no route to check against), and it
        // differs but routeMute() finds nothing playing.
        for (muteState in listOf(true, false)) {
            val service = FakeService().apply {
                routeCommandsSucceed = false
                beaconFlowState.value = BeaconState(muteState = muteState)
            }
            val result = executor(service).execute(SoundscapeAction.SetBeaconMuted(true))
            assertIs<ActionResult.NotReady>(result, "muteState=$muteState")
            assertEquals(ActionResult.Reason.NO_ROUTE_ACTIVE, result.reason, "muteState=$muteState")
        }
    }

    // ── No running service ────────────────────────────────────────────────────

    @Test
    fun withoutAService_everythingNeedingOneReportsServiceNotRunning() = runTest {
        // The Android case: an AppFunction is invoked into a process where
        // SoundscapeService isn't up and can't be started from the background.
        val dao = FakeRouteDao(
            routes = listOf(route(1, "Commute")),
            markers = listOf(marker(1, "Tesco", lon = -4.3, lat = 55.9)),
        )
        val actions = listOf(
            SoundscapeAction.MyLocation,
            SoundscapeAction.AroundMe,
            SoundscapeAction.AheadOfMe,
            SoundscapeAction.NearbyMarkers,
            SoundscapeAction.CalloutBeacon,
            SoundscapeAction.BeaconInfo,
            SoundscapeAction.StartRouteById(1, reverse = false),
            SoundscapeAction.StartRouteNamed("Commute"),
            SoundscapeAction.StopRoute,
            SoundscapeAction.NextWaypoint,
            SoundscapeAction.PreviousWaypoint,
            SoundscapeAction.ToggleBeaconMute,
            SoundscapeAction.SetBeaconMuted(true),
            SoundscapeAction.BeaconOnMarkerById(1),
            SoundscapeAction.BeaconOnMarkerNamed("Tesco"),
            SoundscapeAction.StopBeacon,
        )
        for (action in actions) {
            val result = executor(service = null, dao = dao).execute(action)
            assertIs<ActionResult.NotReady>(result, "$action")
            assertEquals(ActionResult.Reason.SERVICE_NOT_RUNNING, result.reason, "$action")
            assertEquals("ActionServiceNotRunning()", result.speech, "$action")
        }
    }

    @Test
    fun withoutAService_theListActionsStillAnswer() = runTest {
        // They read only the database, which is what makes them worth exposing to an
        // assistant that may reach the app while it is not running.
        val dao = FakeRouteDao(
            routes = listOf(route(1, "Commute")),
            markers = listOf(marker(1, "Tesco", lon = -4.3, lat = 55.9)),
        )
        val routes = executor(service = null, dao = dao).execute(SoundscapeAction.ListRoutes)
        assertIs<ActionResult.Ok>(routes)
        assertEquals("VoiceCmdRoutesList() Commute", routes.speech)

        val markers = executor(service = null, dao = dao).execute(SoundscapeAction.ListMarkers)
        assertIs<ActionResult.Ok>(markers)
        assertEquals("VoiceCmdMarkersList() Tesco", markers.speech)
    }

    // ── Lists ─────────────────────────────────────────────────────────────────

    @Test
    fun listRoutes_readsBackEveryNameAfterTheLeadIn() = runTest {
        val dao = FakeRouteDao(routes = listOf(route(1, "Commute"), route(2, "Riverside Walk")))
        val result = executor(dao = dao).execute(SoundscapeAction.ListRoutes)
        assertIs<ActionResult.Ok>(result)
        assertEquals("VoiceCmdRoutesList() Commute, Riverside Walk", result.speech)
    }

    @Test
    fun listMarkers_readsBackEveryNameAfterTheLeadIn() = runTest {
        val dao = FakeRouteDao(
            markers = listOf(
                marker(1, "Post Office", lon = -4.3, lat = 55.9),
                marker(2, "Tesco", lon = -4.4, lat = 55.8),
            ),
        )
        val result = executor(dao = dao).execute(SoundscapeAction.ListMarkers)
        assertIs<ActionResult.Ok>(result)
        assertEquals("VoiceCmdMarkersList() Post Office, Tesco", result.speech)
    }

    @Test
    fun listsReportEmptinessRatherThanAnEmptySentence() = runTest {
        val routes = executor().execute(SoundscapeAction.ListRoutes)
        assertIs<ActionResult.NotReady>(routes)
        assertEquals(ActionResult.Reason.NO_ROUTES_SAVED, routes.reason)

        val markers = executor().execute(SoundscapeAction.ListMarkers)
        assertIs<ActionResult.NotReady>(markers)
        assertEquals(ActionResult.Reason.NO_MARKERS_SAVED, markers.reason)
    }

    // ── Beacons ───────────────────────────────────────────────────────────────

    @Test
    fun beaconOnMarkerNamed_startsTheBeaconAtTheMarkersCoordinates() = runTest {
        val service = FakeService()
        val dao = FakeRouteDao(markers = listOf(marker(3, "Post Office", lon = -4.3, lat = 55.9)))
        val result = executor(service, dao).execute(SoundscapeAction.BeaconOnMarkerNamed("Post Office"))
        assertIs<ActionResult.Ok>(result)
        assertEquals("ActionBeaconStarted(Post Office)", result.speech)
        assertContentEquals(listOf(LngLatAlt(-4.3, 55.9) to "Post Office"), service.startBeaconCalls)
    }

    @Test
    fun beaconOnMarkerById_startsTheBeacon() = runTest {
        val service = FakeService()
        val dao = FakeRouteDao(markers = listOf(marker(3, "Post Office", lon = -4.3, lat = 55.9)))
        val result = executor(service, dao).execute(SoundscapeAction.BeaconOnMarkerById(3))
        assertIs<ActionResult.Ok>(result)
        assertContentEquals(listOf(LngLatAlt(-4.3, 55.9) to "Post Office"), service.startBeaconCalls)
    }

    @Test
    fun beaconOnMarkerById_withStaleId_reportsItemNotFound() = runTest {
        val service = FakeService()
        val dao = FakeRouteDao(markers = listOf(marker(3, "Post Office", lon = -4.3, lat = 55.9)))
        val result = executor(service, dao).execute(SoundscapeAction.BeaconOnMarkerById(99))
        assertIs<ActionResult.NotFound>(result)
        assertEquals("ActionItemNotFound()", result.speech)
        assertTrue(service.startBeaconCalls.isEmpty())
    }

    @Test
    fun beaconOnMarkerNamed_withNoMarkersSaved_isNotReady() = runTest {
        val result = executor().execute(SoundscapeAction.BeaconOnMarkerNamed("Post Office"))
        assertIs<ActionResult.NotReady>(result)
        assertEquals(ActionResult.Reason.NO_MARKERS_SAVED, result.reason)
        assertEquals("ActionNoMarkersSaved()", result.speech)
    }

    @Test
    fun beaconOnMarkerNamed_withNoMatch_reportsWhatWasAskedFor() = runTest {
        val service = FakeService()
        val dao = FakeRouteDao(markers = listOf(marker(3, "Post Office", lon = -4.3, lat = 55.9)))
        val result = executor(service, dao).execute(SoundscapeAction.BeaconOnMarkerNamed("Zzyzx"))
        assertIs<ActionResult.NotFound>(result)
        assertEquals("Zzyzx", result.query)
        assertEquals("ActionNoSuchMarker(Zzyzx)", result.speech)
        assertTrue(service.startBeaconCalls.isEmpty())
    }

    @Test
    fun stopBeacon_confirms() = runTest {
        val service = FakeService()
        val result = executor(service).execute(SoundscapeAction.StopBeacon)
        assertIs<ActionResult.Ok>(result)
        assertEquals("ActionBeaconStopped()", result.speech)
        assertContentEquals(listOf("routeStop"), service.calls)
    }
}
