package org.scottishtecharmy.soundscape.screens.home.locationDetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.EditLocation
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.ShareLocation
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.geoengine.formatDistanceAndDirection
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.createCheapRuler
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.preferences.rememberBooleanPreference
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.location_detail_action_beacon
import org.scottishtecharmy.soundscape.resources.location_detail_action_beacon_hint
import org.scottishtecharmy.soundscape.resources.location_detail_action_edit_hint
import org.scottishtecharmy.soundscape.resources.location_detail_action_preview_hint
import org.scottishtecharmy.soundscape.resources.location_detail_action_save_hint
import org.scottishtecharmy.soundscape.resources.location_detail_action_share_hint
import org.scottishtecharmy.soundscape.resources.location_detail_title_default
import org.scottishtecharmy.soundscape.resources.markers_edit_screen_title_edit
import org.scottishtecharmy.soundscape.resources.offline_maps_nearby
import org.scottishtecharmy.soundscape.resources.preview_title
import org.scottishtecharmy.soundscape.resources.share_title
import org.scottishtecharmy.soundscape.resources.universal_links_alert_action_marker
import org.scottishtecharmy.soundscape.screens.home.OngoingActivity
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.home.FullScreenMapFab
import org.scottishtecharmy.soundscape.screens.home.home.rememberFullScreenableMap
import org.scottishtecharmy.soundscape.screens.markers_routes.components.CustomAppBar
import org.scottishtecharmy.soundscape.screens.markers_routes.components.IconWithTextButton
import org.scottishtecharmy.soundscape.ui.theme.spacing

/**
 * Shared LocationDetails screen matching the Android layout:
 * location info, action buttons, and a map showing the location.
 */
@Composable
fun SharedLocationDetailsScreen(
    locationDescription: LocationDescription,
    userLocation: LngLatAlt?,
    heading: Float = 0f,
    preferencesProvider: PreferencesProvider? = null,
    onNavigateUp: () -> Unit,
    onStartBeacon: (LngLatAlt, String) -> Unit,
    onSaveMarker: ((LocationDescription) -> Unit)? = null,
    onEditMarker: ((LocationDescription) -> Unit)? = null,
    onDeleteMarker: ((Long) -> Unit)? = null,
    onEnableStreetPreview: ((LngLatAlt) -> Unit)? = null,
    onShareLocation: ((LocationDescription) -> Unit)? = null,
    /** Installed apps the location can be opened in; the button is hidden when empty. */
    mapApps: List<MapApp> = emptyList(),
    onOpenInMapApp: ((MapApp, LocationDescription) -> Unit)? = null,
    onOfflineMaps: ((LocationDescription) -> Unit)? = null,
    /**
     * Offline-geocodes the location to a full address, used to fill in an address for a place
     * which arrived here without one (e.g. an un-named POI picked from Places Nearby). Null
     * disables the lookup and leaves whatever the caller supplied.
     */
    resolveAddress: (suspend (LngLatAlt) -> LocationDescription?)? = null,
    ongoingActivity: OngoingActivity = OngoingActivity(),
) {
    val showMap by rememberBooleanPreference(
        preferencesProvider,
        PreferenceKeys.SHOW_MAP,
        PreferenceDefaults.SHOW_MAP,
    )
    val map = rememberFullScreenableMap(
        mapCenter = locationDescription.location,
        userLocation = userLocation,
        userSymbolRotation = heading,
        beaconLocation = locationDescription.location,
        routeData = null,
    )
    val fullscreenMap = map.fullscreen
    var mapInteracting by remember { mutableStateOf(false) }
    val contentScrollState = rememberScrollState()

    Scaffold(
        topBar = {
            CustomAppBar(
                title = stringResource(Res.string.location_detail_title_default),
                onNavigateUp = onNavigateUp,
            )
        },
        floatingActionButton = {
            if (showMap) FullScreenMapFab(
                fullscreenMap,
                modifier = Modifier.testTag("locationDetailsFullScreenMapFab"),
            )
        },
    ) { padding ->
        // Full screen is the same content with everything but the map left out - see
        // FullScreenableMap for why the map has to stay where it is.
        val fullscreen = fullscreenMap.value && showMap
        Column(
            modifier = if (fullscreen) {
                // Nothing to scroll, and the map needs the height to be bounded to fill it
                Modifier.padding(padding).fillMaxSize()
            } else {
                Modifier
                    .padding(padding)
                    .verticalScroll(contentScrollState, enabled = !mapInteracting)
                    .background(MaterialTheme.colorScheme.surface)
            },
            verticalArrangement = Arrangement.spacedBy(spacing.small),
        ) {
            if (!fullscreen) {
                // Location info section
                LocationDescriptionTextsSection(
                    locationDescription = locationDescription,
                    userLocation = userLocation,
                    resolveAddress = resolveAddress,
                )

                HorizontalDivider()

                // Action buttons
                LocationDescriptionButtonsSection(
                    locationDescription = locationDescription,
                    onStartBeacon = onStartBeacon,
                    onSaveMarker = onSaveMarker,
                    onEditMarker = onEditMarker,
                    onEnableStreetPreview = onEnableStreetPreview,
                    onShareLocation = onShareLocation,
                    mapApps = mapApps,
                    preferencesProvider = preferencesProvider,
                    onOpenInMapApp = onOpenInMapApp,
                    onOfflineMaps = onOfflineMaps,
                    ongoingActivity = ongoingActivity,
                )
            }

            // Map showing the location
            if (showMap) {
                map.Content(
                    modifier = if (fullscreen) {
                        Modifier.fillMaxSize()
                    } else {
                        Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.0f)
                    },
                    onInteractionChanged = { mapInteracting = it },
                )
            }
        }
    }
}

@Composable
private fun LocationDescriptionTextsSection(
    locationDescription: LocationDescription,
    userLocation: LngLatAlt?,
    resolveAddress: (suspend (LngLatAlt) -> LocationDescription?)? = null,
) {
    // Places which already carry an address show it straight away. For everything else we start
    // with the street the POI was associated with at tile load (so the row never flashes empty)
    // and then upgrade to the geocoder's full address - house number and all - once it arrives.
    var address by remember(locationDescription.location) {
        mutableStateOf(locationDescription.description ?: locationDescription.street)
    }
    if (locationDescription.description.isNullOrEmpty() && (resolveAddress != null)) {
        LaunchedEffect(locationDescription.location) {
            resolveAddress(locationDescription.location)
                ?.let { it.description?.takeIf(String::isNotEmpty) ?: it.name.takeIf(String::isNotEmpty) }
                ?.let { address = it }
        }
    }
    Column(
        verticalArrangement = Arrangement.spacedBy(spacing.small),
        modifier = Modifier.padding(horizontal = spacing.medium, vertical = spacing.small),
    ) {
        Text(
            text = locationDescription.name,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth()
        )

        locationDescription.typeDescription?.let {
            val additional = it.additionalText
            if (!additional.isNullOrEmpty()) {
                Text(
                    text = additional,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        val distanceStrings = remember(userLocation) {
            if (userLocation == null) return@remember "" to ""
            val ruler = userLocation.createCheapRuler()
            val distance = ruler.distance(userLocation, locationDescription.location)
            val bearing = ruler.bearing(userLocation, locationDescription.location)
            val localized = ComposeLocalizedStrings()
            formatDistanceAndDirection(distance, bearing, localized, abbreviatedUnit = true) to
                    formatDistanceAndDirection(
                        distance,
                        bearing,
                        localized,
                        forAccessibility = true
                    )
        }
        val (distanceString, distanceStringA11y) = distanceStrings
        if (distanceString.isNotEmpty()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.small),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Filled.Map,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = distanceString,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.semantics { contentDescription = distanceStringA11y },
                )
            }
        }

        address?.takeIf { it.isNotEmpty() }?.let { desc ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.small),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun LocationDescriptionButtonsSection(
    locationDescription: LocationDescription,
    onStartBeacon: (LngLatAlt, String) -> Unit,
    onSaveMarker: ((LocationDescription) -> Unit)?,
    onEditMarker: ((LocationDescription) -> Unit)?,
    onEnableStreetPreview: ((LngLatAlt) -> Unit)?,
    onShareLocation: ((LocationDescription) -> Unit)?,
    mapApps: List<MapApp>,
    preferencesProvider: PreferencesProvider?,
    onOpenInMapApp: ((MapApp, LocationDescription) -> Unit)?,
    onOfflineMaps: ((LocationDescription) -> Unit)?,
    ongoingActivity: OngoingActivity,
) {
    var askToRestartSimulation by remember { mutableStateOf(false) }
    if (askToRestartSimulation && onEnableStreetPreview != null) {
        RestartSimulationDialog(
            onRestart = {
                askToRestartSimulation = false
                onEnableStreetPreview(locationDescription.location)
            },
            onDismiss = { askToRestartSimulation = false },
        )
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(spacing.none),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = spacing.medium),
    ) {
        // Start beacon
        IconWithTextButton(
            icon = Icons.Filled.LocationOn,
            text = stringResource(Res.string.location_detail_action_beacon),
            talkbackHint = stringResource(Res.string.location_detail_action_beacon_hint),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .defaultMinSize(minHeight = spacing.targetSize)
                .fillMaxWidth(),
            buttonTestTag = "locationDetailsStartBeacon",
            // Speaks "Beacon set on <name>, <distance>" and starts the beacon tone.
            startsSpeech = true,
            disabledReason = ongoingActivity.startBeaconBlockedBy?.let { stringResource(it) },
        ) {
            onStartBeacon(locationDescription.location, locationDescription.name)
        }

        // Edit or save marker
        if (locationDescription.databaseId != 0L && onEditMarker != null) {
            IconWithTextButton(
                icon = Icons.Filled.EditLocation,
                text = stringResource(Res.string.markers_edit_screen_title_edit),
                talkbackHint = stringResource(Res.string.location_detail_action_edit_hint),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .defaultMinSize(minHeight = spacing.targetSize)
                    .fillMaxWidth()
                    .testTag("locationDetailsEditMarker"),
                disabledReason = ongoingActivity.editMarkerBlockedBy?.let { stringResource(it) },
            ) {
                onEditMarker(locationDescription)
            }
        } else if (onSaveMarker != null && locationDescription.databaseId == 0L) {
            IconWithTextButton(
                icon = Icons.Filled.AddLocation,
                text = stringResource(Res.string.universal_links_alert_action_marker),
                talkbackHint = stringResource(Res.string.location_detail_action_save_hint),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .defaultMinSize(minHeight = spacing.targetSize)
                    .fillMaxWidth()
                    .testTag("locationDetailsSaveAsMarker")
            ) {
                onSaveMarker(locationDescription)
            }
        }

        // Street preview
        if (onEnableStreetPreview != null) {
            IconWithTextButton(
                icon = Icons.Filled.Navigation,
                text = stringResource(Res.string.preview_title),
                talkbackHint = stringResource(Res.string.location_detail_action_preview_hint),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .defaultMinSize(minHeight = spacing.targetSize)
                    .fillMaxWidth(),
                buttonTestTag = "locationDetailsStreetPreview",
                // Entering street preview starts road and intersection callouts, but asking
                // whether to restart it only opens a dialog.
                startsSpeech = !ongoingActivity.simulatingLocation,
                disabledReason = ongoingActivity.simulateLocationBlockedBy
                    ?.let { stringResource(it) },
            ) {
                if (ongoingActivity.simulatingLocation) {
                    askToRestartSimulation = true
                } else {
                    onEnableStreetPreview(locationDescription.location)
                }
            }
        }

        // Share
        if (onShareLocation != null) {
            IconWithTextButton(
                icon = Icons.Filled.ShareLocation,
                text = stringResource(Res.string.share_title),
                talkbackHint = stringResource(Res.string.location_detail_action_share_hint),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .defaultMinSize(minHeight = spacing.targetSize)
                    .fillMaxWidth()
                    .testTag("locationDetailsShare")
            ) {
                onShareLocation(locationDescription)
            }
        }

        // Open in another map app
        rememberMapAppLauncher(mapApps, preferencesProvider, onOpenInMapApp)?.let { launcher ->
            OpenInMapAppButton(locationDescription = locationDescription, launcher = launcher)
        }

        // Offline maps
        if (onOfflineMaps != null) {
            IconWithTextButton(
                icon = Icons.Rounded.Download,
                text = stringResource(Res.string.offline_maps_nearby),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .defaultMinSize(minHeight = spacing.targetSize)
                    .fillMaxWidth()
                    .testTag("locationDetailsOfflineMaps")
            ) {
                onOfflineMaps(locationDescription)
            }
        }
    }
}
