package org.scottishtecharmy.soundscape.screens.markers_routes.screens.routedetailsscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.components.EnabledFunction
import org.scottishtecharmy.soundscape.components.LocationItem
import org.scottishtecharmy.soundscape.components.LocationItemDecoration
import org.scottishtecharmy.soundscape.database.local.model.MarkerEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteWithMarkers
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.preferences.rememberBooleanPreference
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.behavior_experiences_route_nav_title
import org.scottishtecharmy.soundscape.resources.route_detail_action_edit
import org.scottishtecharmy.soundscape.resources.route_detail_action_edit_hint
import org.scottishtecharmy.soundscape.resources.route_detail_action_share_hint
import org.scottishtecharmy.soundscape.resources.route_detail_action_start_route
import org.scottishtecharmy.soundscape.resources.route_detail_action_start_route_hint
import org.scottishtecharmy.soundscape.resources.route_detail_action_start_route_reverse
import org.scottishtecharmy.soundscape.resources.route_detail_action_start_route_reverse_hint
import org.scottishtecharmy.soundscape.resources.route_detail_action_stop_route
import org.scottishtecharmy.soundscape.resources.route_detail_action_stop_route_hint
import org.scottishtecharmy.soundscape.resources.route_not_found
import org.scottishtecharmy.soundscape.resources.share_title
import org.scottishtecharmy.soundscape.resources.unavailable_route_playing
import org.scottishtecharmy.soundscape.resources.waypoint_title
import org.scottishtecharmy.soundscape.screens.home.OngoingActivity
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.home.FullScreenMapFab
import org.scottishtecharmy.soundscape.screens.home.home.rememberFullScreenableMap
import org.scottishtecharmy.soundscape.screens.markers_routes.components.CustomAppBar
import org.scottishtecharmy.soundscape.screens.markers_routes.components.IconWithTextButton
import org.scottishtecharmy.soundscape.ui.theme.smallPadding
import org.scottishtecharmy.soundscape.ui.theme.spacing

@Composable
fun SharedRouteDetailsScreen(
    routeName: String,
    routeDescription: String,
    waypoints: List<LocationDescription>,
    isRoutePlaying: Boolean,
    userLocation: LngLatAlt?,
    heading: Float,
    preferencesProvider: PreferencesProvider? = null,
    onNavigateUp: () -> Unit,
    onStartRoute: () -> Unit,
    onStartRouteInReverse: () -> Unit,
    onStopRoute: () -> Unit,
    onEditRoute: () -> Unit,
    onShareRoute: (() -> Unit)? = null,
    /**
     * Opens the location details for a waypoint. The original iOS app allowed this too, and
     * greyed out most of the actions there; a waypoint here is an ordinary marker, so only the
     * actions that would disturb a route being played are. Null leaves the rows unclickable.
     */
    onSelectWaypoint: ((LocationDescription) -> Unit)? = null,
    ongoingActivity: OngoingActivity = OngoingActivity(routePlaying = isRoutePlaying),
) {
    val startBlockedBy = ongoingActivity.startRouteBlockedBy?.let { stringResource(it) }
    val showMap by rememberBooleanPreference(
        preferencesProvider,
        PreferenceKeys.SHOW_MAP,
        PreferenceDefaults.SHOW_MAP,
    )
    val routeWithMarkers = remember(waypoints, routeName, routeDescription) {
        RouteWithMarkers(
            route = RouteEntity(name = routeName, description = routeDescription),
            markers = waypoints.map { wp ->
                MarkerEntity(
                    name = wp.name,
                    longitude = wp.location.longitude,
                    latitude = wp.location.latitude,
                )
            }
        )
    }

    // Centre on the route's start, falling back to where we are if the route has no waypoints -
    // an empty LngLatAlt() would put the map out in the Atlantic at 0,0.
    val firstWaypoint = waypoints.firstOrNull()?.location ?: userLocation ?: LngLatAlt()
    val map = rememberFullScreenableMap(
        mapCenter = firstWaypoint,
        userLocation = userLocation,
        userSymbolRotation = heading,
        beaconLocation = null,
        routeData = routeWithMarkers,
    )
    val fullscreenMap = map.fullscreen
    var mapInteracting by remember { mutableStateOf(false) }
    val contentScrollState = rememberScrollState()

    Scaffold(
        topBar = {
            CustomAppBar(
                title = stringResource(Res.string.behavior_experiences_route_nav_title),
                onNavigateUp = onNavigateUp,
            )
        },
        floatingActionButton = {
            if (showMap) FullScreenMapFab(
                fullscreenMap,
                modifier = Modifier.testTag("routeDetailsFullScreenMapFab"),
            )
        }
    ) { innerPadding ->
        // Full screen is the same content with everything but the map left out - see
        // FullScreenableMap for why the map has to stay where it is.
        val fullscreen = fullscreenMap.value && showMap
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (waypoints.isEmpty() && routeName.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(Res.string.route_not_found))
                }
            } else {
                Column(
                    modifier = if (fullscreen) {
                        Modifier.fillMaxSize()
                    } else {
                        Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.surface)
                            .smallPadding()
                            .verticalScroll(contentScrollState, enabled = !mapInteracting)
                    }
                ) {
                    if (!fullscreen) Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .smallPadding(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = routeName,
                                style = MaterialTheme.typography.headlineMedium,
                                modifier = Modifier.padding(bottom = spacing.extraSmall),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (routeDescription.isNotEmpty()) {
                                Text(
                                    text = routeDescription,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                    if (!fullscreen) Column(modifier = Modifier.smallPadding()) {
                        if (isRoutePlaying) {
                            IconWithTextButton(
                                modifier = Modifier.fillMaxWidth().testTag("routeDetailsStopButton"),
                                icon = Icons.Default.Stop,
                                textModifier = Modifier.padding(horizontal = spacing.extraSmall),
                                text = stringResource(Res.string.route_detail_action_stop_route),
                                talkbackHint = stringResource(Res.string.route_detail_action_stop_route_hint),
                                color = MaterialTheme.colorScheme.onSurface
                            ) {
                                onStopRoute()
                            }
                        } else {
                            IconWithTextButton(
                                modifier = Modifier.fillMaxWidth(),
                                buttonTestTag = "routeDetailsStartButton",
                                icon = Icons.Default.PlayArrow,
                                textModifier = Modifier.padding(horizontal = spacing.extraSmall),
                                talkbackHint = stringResource(Res.string.route_detail_action_start_route_hint),
                                text = stringResource(Res.string.route_detail_action_start_route),
                                color = MaterialTheme.colorScheme.onSurface,
                                // Speaks the first waypoint's beacon-set text and starts its beacon.
                                startsSpeech = true,
                                disabledReason = startBlockedBy,
                            ) {
                                onStartRoute()
                            }
                            IconWithTextButton(
                                modifier = Modifier.fillMaxWidth(),
                                buttonTestTag = "routeDetailsStartReverseButton",
                                icon = Icons.Default.SwapVert,
                                textModifier = Modifier.padding(horizontal = spacing.extraSmall),
                                talkbackHint = stringResource(Res.string.route_detail_action_start_route_reverse_hint),
                                text = stringResource(Res.string.route_detail_action_start_route_reverse),
                                color = MaterialTheme.colorScheme.onSurface,
                                // Same, walking the waypoints in reverse.
                                startsSpeech = true,
                                disabledReason = startBlockedBy,
                            ) {
                                onStartRouteInReverse()
                            }
                        }
                        IconWithTextButton(
                            modifier = Modifier.fillMaxWidth()
                                .defaultMinSize(minHeight = spacing.targetSize)
                                .testTag("routeDetailsEditButton"),
                            icon = Icons.Default.Edit,
                            textModifier = Modifier.padding(horizontal = spacing.extraSmall),
                            text = stringResource(Res.string.route_detail_action_edit),
                            talkbackHint = stringResource(Res.string.route_detail_action_edit_hint),
                            color = MaterialTheme.colorScheme.onSurface,
                            disabledReason = if (isRoutePlaying) {
                                stringResource(Res.string.unavailable_route_playing)
                            } else {
                                null
                            },
                        ) {
                            onEditRoute()
                        }
                        if (onShareRoute != null) {
                            IconWithTextButton(
                                modifier = Modifier.fillMaxWidth().testTag("routeDetailsShareButton"),
                                icon = Icons.Default.Share,
                                textModifier = Modifier.padding(horizontal = spacing.extraSmall),
                                text = stringResource(Res.string.share_title),
                                talkbackHint = stringResource(Res.string.route_detail_action_share_hint),
                                color = MaterialTheme.colorScheme.onSurface
                            ) {
                                onShareRoute()
                            }
                        }
                    }
                    if (showMap) {
                        map.Content(
                            modifier = if (fullscreen) Modifier.fillMaxSize()
                            else Modifier.fillMaxWidth().weight(1f).smallPadding(),
                            onInteractionChanged = { mapInteracting = it },
                        )
                    }
                    if (!fullscreen) Spacer(modifier = Modifier.size(spacing.medium))

                    if (!fullscreen) LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(spacing.tiny),
                        modifier = Modifier.weight(2f)
                    ) {
                        itemsIndexed(waypoints) { index, waypoint ->
                            // Pass the waypoint itself rather than a copy: it carries the
                            // marker's databaseId, which the details screen needs to offer
                            // "Edit marker" rather than "Save as marker".
                            LocationItem(
                                item = waypoint,
                                decoration = LocationItemDecoration(
                                    location = false,
                                    index = index,
                                    indexDescription = stringResource(Res.string.waypoint_title),
                                    details = EnabledFunction(
                                        enabled = onSelectWaypoint != null,
                                        functionLocation = { onSelectWaypoint?.invoke(it) },
                                    ),
                                ),
                                userLocation = userLocation
                            )
                        }
                    }
                }
            }
        }
    }
}
