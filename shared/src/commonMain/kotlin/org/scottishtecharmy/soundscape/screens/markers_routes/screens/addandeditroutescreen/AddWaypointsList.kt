package org.scottishtecharmy.soundscape.screens.markers_routes.screens.addandeditroutescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocationSearching
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.components.EnabledFunction
import org.scottishtecharmy.soundscape.components.FolderItem
import org.scottishtecharmy.soundscape.components.LocationItem
import org.scottishtecharmy.soundscape.components.LocationItemDecoration
import org.scottishtecharmy.soundscape.components.SlowLoadingIndicator
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.platform.ioDispatcher
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.location_detail_add_waypoint_existing_hint
import org.scottishtecharmy.soundscape.resources.location_detail_add_waypoint_new_hint
import org.scottishtecharmy.soundscape.resources.places_nearby_selection_description
import org.scottishtecharmy.soundscape.resources.search_nearby_screen_title
import org.scottishtecharmy.soundscape.resources.search_use_current_location
import org.scottishtecharmy.soundscape.screens.activationHint
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.placesnearby.Folder
import org.scottishtecharmy.soundscape.screens.home.placesnearby.PlacesNearbyUiState
import org.scottishtecharmy.soundscape.screens.home.placesnearby.filterLocations
import org.scottishtecharmy.soundscape.screens.home.placesnearby.placesNearbyFolders
import org.scottishtecharmy.soundscape.screens.talkbackHint
import org.scottishtecharmy.soundscape.ui.theme.spacing
import org.scottishtecharmy.soundscape.utils.process

private val logger = AppLog.tag("AddWaypointsList")

class AddWaypointsListViewModel : ViewModel() {
    private val _listState = LazyListState()
    val listState = _listState
}

@Composable
fun AddWaypointsList(
    uiState: AddAndEditRouteUiState,
    placesNearbyUiState: PlacesNearbyUiState,
    onClickFolder: (String, String) -> Unit,
    userLocation: LngLatAlt?,
    onSelectLocation: (LocationDescription) -> Unit,
    onToggleMember: (LocationDescription) -> Unit,
    getCurrentLocationDescription: () -> LocationDescription,
    addWaypointsListViewModel: AddWaypointsListViewModel = viewModel { AddWaypointsListViewModel() }
) {
    // Create our list of locations, with those already in the route first
    val locations = remember(uiState.routeMembers, uiState.markers) {
        mutableStateListOf<LocationDescription>()
            .apply {
                addAll(uiState.routeMembers)
                addAll(uiState.markers.filter { marker ->
                    uiState.routeMembers.none { routeMember ->
                        routeMember.databaseId == marker.databaseId
                    }
                }
                )
            }
    }
    // Set the switches for those in the route to true, keyed by databaseId
    val routeMemberState = remember(uiState.routeMembers, uiState.markers, uiState.toggledMembers) {
        mutableStateMapOf<Long?, Boolean>().apply {
            // Markers not in route: true if toggled in
            uiState.markers.forEach { marker ->
                put(
                    marker.databaseId,
                    uiState.toggledMembers.any { it.databaseId == marker.databaseId })
            }
            // Route members: true unless toggled out
            uiState.routeMembers.forEach { member ->
                put(
                    member.databaseId,
                    !uiState.toggledMembers.any { it.databaseId == member.databaseId })
            }
        }
    }
    val enabledCount = routeMemberState.count { it.value }
    logger.d { "${uiState.routeMembers.size} ${uiState.markers.size} ${uiState.toggledMembers.size} -> $enabledCount" }

    // Add PlacesNearby entries
    val levelZeroFolders = listOf(
        Folder(
            Res.string.search_nearby_screen_title,
            Icons.Rounded.LocationSearching,
            "",
            Res.string.places_nearby_selection_description
        ),
    )
    val levelOneFolders = placesNearbyFolders
    val localizedStrings = remember { ComposeLocalizedStrings() }
    val nearbyLocations = remember(placesNearbyUiState) {
        filterLocations(placesNearbyUiState, localizedStrings)
    }
    val coroutineScope = rememberCoroutineScope()
    var fetchingLocation by remember { mutableStateOf(false) }

    LazyColumn(
        state = addWaypointsListViewModel.listState,
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(spacing.tiny),
    ) {
        val folders = when (placesNearbyUiState.level) {
            0 -> levelZeroFolders
            1 -> levelOneFolders
            else -> emptyList()
        }
        if (placesNearbyUiState.level <= 1) {
            itemsIndexed(folders) { index, folderItem ->
                if (index == 0) {
                    HorizontalDivider(
                        thickness = spacing.tiny,
                        color = MaterialTheme.colorScheme.outlineVariant
                    )
                }
                val name = stringResource(folderItem.nameResource)
                FolderItem(
                    name = name,
                    icon = folderItem.icon,
                    onClick = {
                        onClickFolder(folderItem.filter, name)
                    },
                    modifier = Modifier
                        .talkbackHint(stringResource(folderItem.talkbackDescriptionResource))
                        .testTag("addWaypointsFolder-$index")
                )
            }
        } else {
            itemsIndexed(nearbyLocations) { index, locationDescription ->
                if (index == 0) {
                    HorizontalDivider(
                        thickness = spacing.tiny,
                        color = MaterialTheme.colorScheme.outlineVariant
                    )
                }
                locationDescription.process(localizedStrings, placesNearbyUiState.countryCode)
                LocationItem(
                    item = locationDescription,
                    modifier = Modifier.testTag("addWaypointsPlace-$index"),
                    decoration = LocationItemDecoration(
                        location = true,
                        details = EnabledFunction(
                            true,
                            {
                                onSelectLocation(locationDescription)
                            }
                        )
                    ),
                    userLocation = placesNearbyUiState.userLocation
                )
            }
        }

        if (placesNearbyUiState.level == 0) {
            userLocation?.let { currentLocation ->
                items(1) {
                    // The row stays in place while the address is looked up, so that TalkBack
                    // keeps its focus on it (see SlowLoadingIndicator). LocationItem emits its
                    // row and divider as siblings, so the Column keeps them stacked in the Box.
                    Box(contentAlignment = Alignment.CenterEnd) {
                        Column {
                            LocationItem(
                                item = LocationDescription(
                                    stringResource(Res.string.search_use_current_location),
                                    location = currentLocation
                                ),
                                modifier = Modifier.testTag("addWaypointsCurrentLocation"),
                                decoration = LocationItemDecoration(
                                    location = true,
                                    editRoute = EnabledFunction(false),
                                    details = EnabledFunction(
                                        true,
                                        {
                                            if (!fetchingLocation) {
                                                fetchingLocation = true
                                                coroutineScope.launch {
                                                    val ld = withContext(ioDispatcher) {
                                                        getCurrentLocationDescription()
                                                    }
                                                    fetchingLocation = false
                                                    onSelectLocation(ld)
                                                }
                                            }
                                        }
                                    ),
                                ),
                                userLocation = currentLocation
                            )
                        }
                        if (fetchingLocation) {
                            SlowLoadingIndicator(
                                modifier = Modifier
                                    .padding(end = spacing.targetSize)
                                    .testTag("addWaypointsCurrentLocationLoading"),
                            )
                        }
                    }
                }
            }
            items(locations) { locationDescription ->
                val currentState = routeMemberState[locationDescription.databaseId] == true
                LocationItem(
                    item = locationDescription,
                    decoration = LocationItemDecoration(
                        location = false,
                        editRoute = EnabledFunction(
                            enabled = true,
                            functionBoolean = {
                                onToggleMember(locationDescription)
                            },
                            value = currentState,
                            hintWhenOn = activationHint(stringResource(Res.string.location_detail_add_waypoint_existing_hint)),
                            hintWhenOff = activationHint(stringResource(Res.string.location_detail_add_waypoint_new_hint))
                        )
                    ),
                    userLocation = userLocation
                )
            }
        }
    }
}
