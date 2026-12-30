package org.scottishtecharmy.soundscape.actions

import org.scottishtecharmy.soundscape.utils.SharedAnalytics
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.scottishtecharmy.soundscape.database.local.dao.RouteDao
import org.scottishtecharmy.soundscape.database.local.model.MarkerEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.geoengine.callouts.CalloutVerbosity
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.intents.bestMarkerMatch
import org.scottishtecharmy.soundscape.intents.bestRouteMatch
import org.scottishtecharmy.soundscape.services.mediacontrol.MediaControllableService

/**
 * Runs a [SoundscapeAction] against the platform's service and reports what
 * happened. The single place both platforms' assistant integrations go through,
 * so the iOS App Intents and any future Android equivalent can't drift into two
 * different command sets.
 *
 * Deliberately never speaks. Confirmations come back as [ActionResult] text for
 * the assistant to voice; the app's own callouts still come out of the geo engine
 * as usual. An executor that spoke for itself would talk over the assistant while
 * its audio session is still up.
 */
class SoundscapeActionExecutor(
    /**
     * Null when there is no running service to act on. That never happens on iOS, where
     * the process-wide singleton constructs itself on demand, but is routine on Android:
     * an AppFunction is invoked into a process where SoundscapeService may well not be
     * up, and a location-type foreground service cannot be started from the background.
     * The list actions read only [routeDao] and still answer; everything else reports
     * SERVICE_NOT_RUNNING.
     */
    private val service: MediaControllableService?,
    private val routeDao: RouteDao,
    private val strings: LocalizedStrings = ComposeLocalizedStrings(),
) {

    /**
     * [readyTimeoutMs] is how long a callout action may wait for the position fix and
     * map tiles it needs. Zero — the right value for a button press, where the app is
     * already up — fails immediately. An assistant passes a few seconds, because its
     * command can be what launches the app: the geo engine starts in
     * IosSoundscapeService's init, but a fix and tiles land a moment later, and
     * without the wait every cold "what's around me?" would report NotReady.
     */
    suspend fun execute(
        action: SoundscapeAction,
        readyTimeoutMs: Long = 0L,
    ): ActionResult {
        val result = when (action) {
            // Answered from the database, so they work with no service at all.
            SoundscapeAction.ListRoutes -> listRoutes()
            SoundscapeAction.ListMarkers -> listMarkers()

            else -> service?.let { withService(action, it, readyTimeoutMs) }
                ?: notReady(
                    ActionResult.Reason.SERVICE_NOT_RUNNING,
                    StringKey.ActionServiceNotRunning,
                )
        }
        // Only assistants (Siri, AppFunctions) wait for readiness; soundscape:// links and
        // other in-app callers run with no timeout.
        SharedAnalytics.logEvent(
            "soundscapeAction",
            mapOf(
                "action" to (action::class.simpleName ?: "unknown"),
                "source" to if (readyTimeoutMs > 0L) "assistant" else "link",
                "result" to (result::class.simpleName ?: "unknown"),
            )
        )
        return result
    }

    /**
     * The branches that need a running service. Kept exhaustive over the whole sealed
     * class rather than falling back on `else`, so adding an action still forces a
     * decision here instead of silently doing nothing.
     */
    private suspend fun withService(
        action: SoundscapeAction,
        service: MediaControllableService,
        readyTimeoutMs: Long,
    ): ActionResult = when (action) {

        SoundscapeAction.ListRoutes -> listRoutes()
        SoundscapeAction.ListMarkers -> listMarkers()

        SoundscapeAction.MyLocation -> callout(service, readyTimeoutMs) { service.myLocation() }
        SoundscapeAction.AroundMe -> callout(service, readyTimeoutMs) { service.whatsAroundMe() }
        SoundscapeAction.AheadOfMe -> callout(service, readyTimeoutMs) { service.aheadOfMe() }
        SoundscapeAction.NearbyMarkers ->
            callout(service, readyTimeoutMs) { service.nearbyMarkers() }
        SoundscapeAction.CalloutBeacon ->
            callout(service, readyTimeoutMs) { service.calloutBeacon() }
        SoundscapeAction.BeaconInfo ->
            callout(service, readyTimeoutMs) { service.beaconMoreInfo() }

        is SoundscapeAction.StartRouteById ->
            routeDao.getRouteById(action.routeId)
                ?.let { startRoute(service, it, action.reverse) }
                ?: itemNotFound()

        is SoundscapeAction.StartRouteNamed -> {
            val routes = routeDao.getAllRoutes()
            if (routes.isEmpty()) {
                notReady(ActionResult.Reason.NO_ROUTES_SAVED, StringKey.MenuNoRoutes)
            } else {
                routes.bestRouteMatch(action.name)
                    ?.let { startRoute(service, it, reverse = false) }
                    ?: notFound(action.name, StringKey.ActionNoSuchRoute)
            }
        }

        SoundscapeAction.StopRoute -> {
            service.routeStop()
            ActionResult.Ok(strings.get(StringKey.ActionRouteStopped))
        }

        SoundscapeAction.NextWaypoint ->
            if (service.routeSkipNext()) ActionResult.Ok()
            else skipRefused(service, ActionResult.Reason.AT_ROUTE_END, StringKey.ActionAtRouteEnd)

        SoundscapeAction.PreviousWaypoint ->
            if (service.routeSkipPrevious()) ActionResult.Ok()
            else skipRefused(
                service,
                ActionResult.Reason.AT_ROUTE_START,
                StringKey.ActionAtRouteStart,
            )

        // routeMute() is the one of the three whose false really does mean "nothing is
        // playing": Android returns routePlayer.isPlaying(), iOS whether a beacon handle
        // exists. Neither has a boundary to run into.
        SoundscapeAction.ToggleBeaconMute ->
            if (service.routeMute()) ActionResult.Ok() else noRouteActive()

        // Only toggles when the state differs. Already there still needs something
        // playing to have muted, or "mute the beacon" with no route would report success.
        is SoundscapeAction.SetBeaconMuted ->
            if (service.beaconFlow.value.muteState == action.muted) {
                if (service.currentRouteFlow.value.routeData != null) ActionResult.Ok()
                else noRouteActive()
            } else if (service.routeMute()) {
                ActionResult.Ok()
            } else {
                noRouteActive()
            }

        is SoundscapeAction.BeaconOnMarkerById ->
            routeDao.getMarkerById(action.markerId)
                ?.let { beaconOn(service, it) }
                ?: itemNotFound()

        is SoundscapeAction.BeaconOnMarkerNamed -> {
            val markers = routeDao.getAllMarkers()
            if (markers.isEmpty()) {
                notReady(ActionResult.Reason.NO_MARKERS_SAVED, StringKey.ActionNoMarkersSaved)
            } else {
                markers.bestMarkerMatch(action.name)
                    ?.let { beaconOn(service, it) }
                    ?: notFound(action.name, StringKey.ActionNoSuchMarker)
            }
        }

        // Every beacon plays through the RoutePlayer, as a one-waypoint route (see
        // beaconOn), so stopping one ends that playback, as the Stop button on Home's
        // beacon card does. destroyBeacon() alone silenced the beacon but left the
        // RoutePlayer's route behind it, and with it the card.
        SoundscapeAction.StopBeacon -> {
            service.routeStop()
            ActionResult.Ok(strings.get(StringKey.ActionBeaconStopped))
        }

        // Spoken back, unlike most: a setting has no audio of its own to confirm it.
        is SoundscapeAction.SetCalloutDetail -> setCalloutDetail(service, action.level)

        is SoundscapeAction.SetCalloutDetailNamed -> {
            val wanted = action.name.trim()
            CalloutVerbosity.entries.firstOrNull { level ->
                level.preferenceValue.equals(wanted, ignoreCase = true) ||
                        calloutDetailName(strings, level).equals(wanted, ignoreCase = true)
            }?.let { setCalloutDetail(service, it) }
                ?: notFound(action.name, StringKey.ActionNoSuchCalloutDetail)
        }

    }

    private fun setCalloutDetail(
        service: MediaControllableService,
        level: CalloutVerbosity,
    ): ActionResult {
        service.setCalloutVerbosity(level)
        return ActionResult.Ok(calloutDetailSetSpeech(strings, level))
    }

    private suspend fun listRoutes(): ActionResult {
        val routes = routeDao.getAllRoutes()
        return if (routes.isEmpty()) {
            notReady(ActionResult.Reason.NO_ROUTES_SAVED, StringKey.MenuNoRoutes)
        } else {
            ActionResult.Ok(spokenList(StringKey.VoiceCmdRoutesList, routes.map { it.name }))
        }
    }

    private suspend fun listMarkers(): ActionResult {
        val markers = routeDao.getAllMarkers()
        return if (markers.isEmpty()) {
            notReady(ActionResult.Reason.NO_MARKERS_SAVED, StringKey.ActionNoMarkersSaved)
        } else {
            ActionResult.Ok(spokenList(StringKey.VoiceCmdMarkersList, markers.map { it.name }))
        }
    }

    /**
     * Joins names onto a lead-in like "Available routes are,". The lead-in already ends in
     * a comma in every translation, so the names follow it directly.
     */
    private fun spokenList(leadIn: StringKey, names: List<String>): String =
        "${strings.get(leadIn)} ${names.joinToString(strings.listSeparator)}"

    /**
     * Issues a callout, first checking the two things it silently needs: a position
     * fix and loaded map tiles. Without either the geo engine produces nothing, and
     * an assistant reporting that as success leaves the user waiting for audio that
     * is never coming.
     */
    private suspend fun callout(
        service: MediaControllableService,
        readyTimeoutMs: Long,
        issue: () -> Unit,
    ): ActionResult {
        // One budget covers both waits, and a warm service never suspends at all.
        if (readyTimeoutMs > 0 &&
            (service.locationFlow.value == null || service.gridStateFlow.value == null)
        ) {
            withTimeoutOrNull(readyTimeoutMs) {
                service.locationFlow.filterNotNull().first()
                service.gridStateFlow.filterNotNull().first()
            }
        }

        service.locationFlow.value
            ?: return notReady(ActionResult.Reason.NO_LOCATION_FIX, StringKey.ActionNoLocation)
        service.gridStateFlow.value
            ?: return notReady(ActionResult.Reason.NO_MAP_DATA, StringKey.ActionNoMapData)

        // CalloutController treats a second request for an in-flight callout as a
        // cancel. That's right for a button — press again to shut it up — but wrong
        // here, where asking twice means "say it again". Clear first so the issue
        // below always starts a fresh callout.
        service.cancelCallout()
        issue()
        return ActionResult.Ok()
    }

    private fun startRoute(
        service: MediaControllableService,
        route: RouteEntity,
        reverse: Boolean,
    ): ActionResult {
        if (reverse) {
            service.routeStartReverse(route.routeId)
        } else {
            service.routeStartById(route.routeId)
        }
        return ActionResult.Ok(strings.get(StringKey.ActionRouteStarted, route.name))
    }

    private fun beaconOn(
        service: MediaControllableService,
        marker: MarkerEntity,
    ): ActionResult {
        service.startBeacon(marker.getLngLatAlt(), marker.name)
        return ActionResult.Ok(strings.get(StringKey.ActionBeaconStarted, marker.name))
    }

    /**
     * Explains a refused waypoint skip.
     *
     * RoutePlayer.moveToNext/moveToPrevious return a bare false for three different
     * situations: nothing is playing, what is playing has a single waypoint (an audio
     * beacon, or a route saved with one marker), or a real route is already at the end
     * it was asked to move past. OriginalMediaControls is entitled to treat all three
     * alike, because a media key falls back to "my location" in every one of them.
     *
     * An assistant speaks this result, so the distinction matters here: telling someone
     * mid-route that no route is playing implies their route has been lost. The home
     * screen already draws it, greying the skip buttons on currentWaypoint rather than
     * on anything the player returns, so this reads the same [MediaControllableService
     * .currentRouteFlow] it does instead of widening the interface.
     *
     * [atBoundary] is the answer for the direction that was actually asked for — the caller
     * knows which end it just failed to move past, and the state alone doesn't say.
     */
    private fun skipRefused(
        service: MediaControllableService,
        atBoundary: ActionResult.Reason,
        atBoundarySpeech: StringKey,
    ): ActionResult {
        val route = service.currentRouteFlow.value.routeData ?: return noRouteActive()
        return if (route.markers.size <= 1) {
            notReady(ActionResult.Reason.NO_OTHER_WAYPOINTS, StringKey.ActionNoOtherWaypoints)
        } else {
            notReady(atBoundary, atBoundarySpeech)
        }
    }

    private fun noRouteActive() =
        notReady(ActionResult.Reason.NO_ROUTE_ACTIVE, StringKey.ActionNoRouteActive)

    private fun notReady(reason: ActionResult.Reason, key: StringKey) =
        ActionResult.NotReady(reason, strings.get(key))

    private fun notFound(query: String, key: StringKey) =
        ActionResult.NotFound(query, strings.get(key, query))

    /** A saved id that no longer resolves — a stale assistant shortcut or entity. */
    private fun itemNotFound() =
        ActionResult.NotFound("", strings.get(StringKey.ActionItemNotFound))
}

/** The name of [level] as it is spoken and shown in the audio menu and to Siri. */
fun calloutDetailName(strings: LocalizedStrings, level: CalloutVerbosity): String =
    strings.get(
        when (level) {
            CalloutVerbosity.SILENT -> StringKey.CalloutDetailSilent
            CalloutVerbosity.QUIET -> StringKey.CalloutDetailQuiet
            CalloutVerbosity.BALANCED -> StringKey.CalloutDetailBalanced
            CalloutVerbosity.DETAILED -> StringKey.CalloutDetailDetailed
        }
    )

/** "Amount of detail: Quiet" - the confirmation for [SoundscapeAction.SetCalloutDetail]. */
fun calloutDetailSetSpeech(strings: LocalizedStrings, level: CalloutVerbosity): String =
    strings.get(StringKey.CalloutDetailSet, calloutDetailName(strings, level))
