package org.scottishtecharmy.soundscape.navigation

import org.scottishtecharmy.soundscape.components.LocationListActions
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.savedstate.read
import kotlinx.coroutines.flow.receiveAsFlow
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.AppCallbacks
import org.scottishtecharmy.soundscape.AppFlows
import org.scottishtecharmy.soundscape.audio.AudioEngine
import org.scottishtecharmy.soundscape.audio.AudioTour
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.intents.IncomingIntent
import org.scottishtecharmy.soundscape.locationprovider.StaticLocationProvider
import org.scottishtecharmy.soundscape.network.DownloadStateCommon
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.general_error_add_marker_error
import org.scottishtecharmy.soundscape.resources.markers_marker_created
import org.scottishtecharmy.soundscape.resources.universal_links_marker_share_message
import org.scottishtecharmy.soundscape.screens.home.HomeState
import org.scottishtecharmy.soundscape.screens.home.OngoingActivity
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.home.AudioTourInstructionDialog
import org.scottishtecharmy.soundscape.screens.home.home.OpenSourceLicensesViewModel
import org.scottishtecharmy.soundscape.screens.home.home.SharedAdvancedMarkersAndRoutesSettingsScreen
import org.scottishtecharmy.soundscape.screens.home.home.SharedHelpScreen
import org.scottishtecharmy.soundscape.screens.home.home.SharedHomeScreen
import org.scottishtecharmy.soundscape.screens.home.home.SharedOpenSourceLicensesScreen
import org.scottishtecharmy.soundscape.screens.home.home.SharedSleepScreen
import org.scottishtecharmy.soundscape.screens.home.home.SleepScreenEffect
import org.scottishtecharmy.soundscape.screens.home.home.SleepScreenViewModel
import org.scottishtecharmy.soundscape.screens.home.locationDetails.MapApp
import org.scottishtecharmy.soundscape.screens.home.locationDetails.SharedLocationDetailsScreen
import org.scottishtecharmy.soundscape.screens.home.locationDetails.SharedSaveAndEditMarkerScreen
import org.scottishtecharmy.soundscape.screens.home.offlinemaps.NearbyExtractsState
import org.scottishtecharmy.soundscape.screens.home.offlinemaps.OfflineMapsUiState
import org.scottishtecharmy.soundscape.screens.home.offlinemaps.SharedOfflineMapsScreen
import org.scottishtecharmy.soundscape.screens.home.ongoingActivity
import org.scottishtecharmy.soundscape.screens.home.placesnearby.PlacesNearbyScreen
import org.scottishtecharmy.soundscape.screens.home.placesnearby.PlacesNearbyUiState
import org.scottishtecharmy.soundscape.screens.home.settings.SharedSettingsScreen
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.LocationWarningDialog
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SharedTroubleshootingScreen
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.rememberLocationWarningState
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.MarkersAndRoutesUiState
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.addandeditroutescreen.SharedAddAndEditRouteScreen
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.markersscreen.SharedAddMarkerScreen
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.markersscreen.MarkersScreen
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.routedetailsscreen.SharedRouteDetailsScreen
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.routesscreen.RoutesScreen
import org.scottishtecharmy.soundscape.screens.migration.LegacyMigrationScreen
import org.scottishtecharmy.soundscape.utils.SharedAnalytics
import org.scottishtecharmy.soundscape.screens.onboarding.SharedOnboardingNavHost
import org.scottishtecharmy.soundscape.screens.onboarding.welcome.Welcome

@Composable
fun SharedNavHost(
    navController: NavHostController,
    navStateHolder: NavigationStateHolder,
    flows: AppFlows,
    callbacks: AppCallbacks,
    startDestination: String = SharedRoutes.WELCOME,
    audioEngine: AudioEngine? = null,
    audioTour: AudioTour? = null,
    preferencesProvider: PreferencesProvider? = null,
    homeContent: (@Composable (NavHostController, NavigationStateHolder) -> Unit)? = null,
    settingsContent: (@Composable (NavHostController) -> Unit)? = null,
    settingsPlatformAudioContent: (LazyListScope.() -> Unit)? = null,
    platformNavBuilder: (NavGraphBuilder.() -> Unit)? = null,
) {
    val pendingIntent by flows.pendingIntent?.collectAsState()
        ?: remember { mutableStateOf<IncomingIntent?>(null) }
    LaunchedEffect(pendingIntent) {
        val intent = pendingIntent ?: return@LaunchedEffect
        when (intent) {
            is IncomingIntent.OpenLocation -> {
                navStateHolder.navigateWithLocation(
                    navController, SharedRoutes.LOCATION_DETAILS, intent.locationDescription,
                )
            }

            is IncomingIntent.OpenLatLon -> {
                val displayName = intent.displayName ?: "${intent.latitude},${intent.longitude}"
                navStateHolder.navigateWithLocation(
                    navController,
                    SharedRoutes.LOCATION_DETAILS,
                    LocationDescription(
                        name = displayName,
                        location = LngLatAlt(intent.longitude, intent.latitude),
                    ),
                )
            }

            is IncomingIntent.StartRoute -> callbacks.onStartRoute(intent.routeId)
            IncomingIntent.StopRoute -> callbacks.onRouteStop()
            is IncomingIntent.OpenFeature -> {
                navController.navigate(
                    if (intent.tab == "markers") SharedRoutes.MARKERS else SharedRoutes.ROUTES
                )
            }

            is IncomingIntent.ImportRoute -> {
                navStateHolder.setPendingImportRoute(intent.route)
                navController.navigate(SharedRoutes.ADD_ROUTE)
            }

            is IncomingIntent.StartRouteByName -> callbacks.onStartRouteByName(intent.name)
            IncomingIntent.OpenOfflineMaps ->
                navController.navigate(SharedRoutes.OFFLINE_MAPS) { launchSingleTop = true }
            is IncomingIntent.PerformAction -> callbacks.onPerformAction(intent.action)
        }
        flows.onPendingIntentHandled?.invoke()
    }

    // Prune navStateHolder's per-entry maps as entries leave the back stack so
    // it doesn't grow unbounded as the user navigates around the app.
    LaunchedEffect(navController) {
        navController.currentBackStack.collect { entries ->
            navStateHolder.prune(entries.map { it.id }.toSet())
        }
    }

    val locationWarning = rememberLocationWarningState(callbacks.getSystemChecks)

    NavHost(navController = navController, startDestination = startDestination) {

        composable(SharedRoutes.WELCOME) {
            Welcome(onNavigate = {
                navController.navigate(SharedRoutes.HOME) {
                    popUpTo(SharedRoutes.WELCOME) { inclusive = true }
                }
            })
        }

        composable(SharedRoutes.ONBOARDING) {
            if (audioEngine != null && preferencesProvider != null) {
                SharedOnboardingNavHost(
                    audioEngine = audioEngine,
                    preferencesProvider = preferencesProvider,
                    beaconTypes = flows.beaconTypes,
                    onFinish = {
                        preferencesProvider.putBoolean(PreferenceKeys.FIRST_LAUNCH, false)
                        navController.navigate(SharedRoutes.HOME) {
                            popUpTo(SharedRoutes.ONBOARDING) { inclusive = true }
                        }
                    },
                    onSetApplicationLocale = callbacks.onSetApplicationLocale,
                )
            }
        }

        composable(SharedRoutes.LEGACY_MIGRATION) {
            val runImport = callbacks.onRunLegacyMigration
            if (runImport != null) {
                LegacyMigrationScreen(
                    runImport = runImport,
                    onContinue = {
                        navController.navigate(SharedRoutes.HOME) {
                            popUpTo(SharedRoutes.LEGACY_MIGRATION) { inclusive = true }
                        }
                    },
                )
            }
        }

        composable(SharedRoutes.HOME) {
            if (homeContent != null) {
                homeContent(navController, navStateHolder)
            } else {
                val homeState by flows.homeState?.collectAsState()
                    ?: remember { mutableStateOf(HomeState()) }
                val recordingEnabled by flows.recordingEnabled?.collectAsState()
                    ?: remember { mutableStateOf(false) }
                val audioTourRunning by flows.audioTourRunning?.collectAsState()
                    ?: remember { mutableStateOf(false) }

                SharedHomeScreen(
                    state = homeState,
                    onNavigate = { dest -> navController.navigate(dest) },
                    onSelectLocation = { desc ->
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.LOCATION_DETAILS, desc,
                        )
                    },
                    onShowRouteDetails = { desc ->
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.ROUTE_DETAILS, desc,
                        )
                    },
                    onSaveMarker = { desc ->
                        audioTour?.onMarkerCreateStarted()
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.EDIT_MARKER, desc,
                        )
                    },
                    preferencesProvider = preferencesProvider,
                    bottomButtonFunctions = org.scottishtecharmy.soundscape.screens.home.home.BottomButtonFunctions(
                        myLocation = callbacks.onMyLocation,
                        aroundMe = callbacks.onWhatsAroundMe,
                        aheadOfMe = callbacks.onAheadOfMe,
                        nearbyMarkers = callbacks.onNearbyMarkers,
                    ),
                    routeFunctions = org.scottishtecharmy.soundscape.screens.home.home.RouteFunctions(
                        skipPrevious = callbacks.onRouteSkipPrevious,
                        skipNext = callbacks.onRouteSkipNext,
                        mute = callbacks.onRouteMute,
                        stop = callbacks.onRouteStop,
                        calloutBeacon = callbacks.onCalloutBeacon,
                        beaconMoreInfo = callbacks.onBeaconMoreInfo,
                    ),
                    streetPreviewFunctions = org.scottishtecharmy.soundscape.screens.home.home.StreetPreviewFunctions(
                        go = callbacks.onStreetPreviewGo,
                        exit = {
                            SharedAnalytics.logEvent("streetPreview", mapOf("op" to "exit"))
                            callbacks.onStreetPreviewExit()
                        },
                    ),
                    searchFunctions = org.scottishtecharmy.soundscape.screens.home.home.SearchFunctions(
                        onTriggerSearch = callbacks.onSearch,
                    ),
                    getCurrentLocationDescription = callbacks.onGetCurrentLocationDescription,
                    rateSoundscape = callbacks.onRateApp,
                    contactSupport = callbacks.onContactSupport,
                    exitApp = callbacks.onExitApp,
                    toggleTutorial = callbacks.onToggleAudioTour,
                    tutorialRunning = audioTourRunning,
                    recordingEnabled = recordingEnabled,
                    locationProblem = locationWarning.problem,
                    onSleep = {
                        callbacks.onSleep()
                        navController.navigate(SharedRoutes.SLEEP)
                    },
                )
                locationWarning.problem?.takeIf { locationWarning.shouldInterrupt }?.let { problem ->
                    LocationWarningDialog(
                        problem = problem,
                        speak = callbacks.onSpeakWarning,
                        onTroubleshoot = {
                            locationWarning.answer()
                            navController.navigate(SharedRoutes.TROUBLESHOOTING) {
                                launchSingleTop = true
                            }
                        },
                        onDismiss = { locationWarning.answer() },
                    )
                }
            }
        }

        composable(SharedRoutes.PLACES_NEARBY) {
            val placesFactory = callbacks.createPlacesNearbyViewModel
            if (placesFactory != null) {
                val holder = viewModel { placesFactory() }
                val uiState by holder.uiState.collectAsState()
                PlacesNearbyScreen(
                    uiState = uiState,
                    onSelectItem = { desc ->
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.LOCATION_DETAILS, desc,
                        )
                    },
                    onClickFolder = { filter, title -> holder.onClickFolder(filter, title) },
                    onClickBack = {
                        if (uiState.level == 0) navController.navigateBack()
                        else holder.onClickBack()
                    },
                    onStartBeacon = { desc ->
                        holder.startBeacon(desc.location, desc.name)
                    },
                    itemActions = rememberLocationListActions(flows, callbacks, preferencesProvider),
                )
            } else {
                // Fallback path: external state holder publishes via flows.
                LaunchedEffect(Unit) { audioTour?.onNavigatedToPlacesNearby() }
                val uiState by flows.placesNearbyUiState?.collectAsState()
                    ?: remember { mutableStateOf(PlacesNearbyUiState()) }
                PlacesNearbyScreen(
                    uiState = uiState,
                    onSelectItem = { desc ->
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.LOCATION_DETAILS, desc,
                        )
                    },
                    onClickFolder = { filter, title ->
                        callbacks.onPlacesNearbyClickFolder(filter, title)
                    },
                    onClickBack = {
                        if (uiState.level == 0) navController.navigateBack()
                        else callbacks.onPlacesNearbyClickBack()
                    },
                    onStartBeacon = { desc ->
                        callbacks.onStartBeacon(
                            desc.location.latitude,
                            desc.location.longitude,
                            desc.name
                        )
                    },
                    itemActions = rememberLocationListActions(flows, callbacks, preferencesProvider),
                )
            }
        }

        composable(SharedRoutes.MARKERS) {
            MarkersContainer(
                flows = flows,
                callbacks = callbacks,
                audioTour = audioTour,
                itemActions = rememberLocationListActions(flows, callbacks, preferencesProvider),
                onBack = { navController.navigateBack() },
                onAddMarker = { navController.navigate(SharedRoutes.ADD_MARKER) },
                onSelectMarker = { desc ->
                    navStateHolder.navigateWithLocation(
                        navController, SharedRoutes.LOCATION_DETAILS, desc,
                    )
                },
            )
        }

        composable(SharedRoutes.ROUTES) {
            RoutesContainer(
                flows = flows,
                callbacks = callbacks,
                onBack = { navController.navigateBack() },
                onAddRoute = { navController.navigate(SharedRoutes.ADD_ROUTE) },
                onSelectRoute = { desc ->
                    navStateHolder.navigateWithLocation(
                        navController, SharedRoutes.ROUTE_DETAILS, desc,
                    )
                },
            )
        }

        composable(SharedRoutes.LOCATION_DETAILS) { entry ->
            LaunchedEffect(Unit) { audioTour?.onPlaceSelected() }
            val homeState by flows.homeState?.collectAsState()
                ?: remember { mutableStateOf(HomeState()) }
            // Capture the seed once for this back-stack entry so the screen
            // keeps rendering during the pop animation even after pruning.
            val desc = remember(entry.id) { navStateHolder.selectedLocationFor(entry.id) }
            val shareMessage = stringResource(Res.string.universal_links_marker_share_message)
            if (desc != null) {
                SharedLocationDetailsScreen(
                    locationDescription = desc,
                    userLocation = homeState.location,
                    heading = homeState.heading,
                    preferencesProvider = preferencesProvider,
                    resolveAddress = callbacks.onGetOfflineAddress,
                    onNavigateUp = { navController.navigateBack() },
                    onStartBeacon = { loc, name ->
                        callbacks.onStartBeacon(loc.latitude, loc.longitude, name)
                        navController.popBackStack(SharedRoutes.HOME, inclusive = false)
                    },
                    onSaveMarker = { updatedDesc ->
                        audioTour?.onMarkerCreateStarted()
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.EDIT_MARKER, updatedDesc,
                        )
                    },
                    onEditMarker = { updatedDesc ->
                        audioTour?.onMarkerCreateStarted()
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.EDIT_MARKER, updatedDesc,
                        )
                    },
                    onEnableStreetPreview = { loc ->
                        SharedAnalytics.logEvent("streetPreview", mapOf("op" to "enter"))
                        callbacks.onEnableStreetPreview(loc)
                        navController.popBackStack(SharedRoutes.HOME, inclusive = false)
                    },
                    onShareLocation = { sharedDesc ->
                        SharedAnalytics.logEvent("shareLocation")
                        callbacks.onShareLocation(sharedDesc, shareMessage)
                    },
                    // Queried each time the screen is entered so newly installed apps show up.
                    mapApps = remember { callbacks.onGetMapApps?.invoke() ?: emptyList() },
                    onOpenInMapApp = loggedOpenInMapApp(callbacks),
                    onOfflineMaps = { locationDesc ->
                        navStateHolder.navigateWithOfflineMapsTarget(
                            navController, SharedRoutes.OFFLINE_MAPS, locationDesc.location,
                        )
                    },
                    ongoingActivity = ongoingActivity(flows),
                )
            }
        }

        composable(SharedRoutes.OFFLINE_MAPS) { entry ->
            val location by flows.locationFlow?.collectAsState()
                ?: remember { mutableStateOf(null) }
            val homeState by flows.homeState?.collectAsState()
                ?: remember { mutableStateOf(HomeState()) }
            val targetLocation = remember(entry.id) {
                navStateHolder.offlineMapsTargetFor(entry.id)
            }
            val nearbyState by flows.offlineMapsNearbyExtractsState?.collectAsState()
                ?: remember { mutableStateOf<NearbyExtractsState>(NearbyExtractsState.Loading) }
            val downloadedFc by flows.offlineMapsDownloadedFc?.collectAsState()
                ?: remember {
                    mutableStateOf(org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection())
                }

            val fileResult by flows.offlineMapsFileResult?.collectAsState()
                ?: remember {
                    mutableStateOf<org.scottishtecharmy.soundscape.network.ExtractFileResult?>(null)
                }

            // Refresh the manifest on every entry so the nearby list is
            // populated regardless of how the user reached this screen.
            LaunchedEffect(Unit) { callbacks.onOfflineMapsRefresh() }
            // The outcome of an import or saved copy is for the visit it happened in, not for the
            // next one. But opening a map file from another app while this screen is showing
            // replaces it with a new one, and the outcome is then for that one to show.
            DisposableEffect(Unit) {
                onDispose {
                    if (navController.currentDestination?.route != SharedRoutes.OFFLINE_MAPS) {
                        callbacks.onOfflineMapsFileResultShown()
                    }
                }
            }

            // Prefer the location the user navigated from (e.g. a place from
            // location details) so "Nearby offline maps" reflects that place
            // rather than the device's current location.
            val nearbyLngLat = targetLocation
                ?: location?.let { LngLatAlt(it.longitude, it.latitude) }
            // Translate the manager's manifest state into the UI state. For
            // Loaded, optionally narrow the manifest to the target location.
            val uiNearbyState: NearbyExtractsState =
                remember(nearbyState, nearbyLngLat) {
                    when (val s = nearbyState) {
                        is NearbyExtractsState.Loading -> NearbyExtractsState.Loading
                        is NearbyExtractsState.Error -> NearbyExtractsState.Error
                        is NearbyExtractsState.Loaded -> {
                            val filtered = if (nearbyLngLat != null) {
                                callbacks.onOfflineMapsGetExtracts(nearbyLngLat)
                            } else {
                                s.nearbyExtracts.features
                            }
                            val fc =
                                org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection()
                                    .apply { filtered.forEach { addFeature(it) } }
                            NearbyExtractsState.Loaded(fc)
                        }
                    }
                }

            val uiState = OfflineMapsUiState(
                nearbyExtractsState = uiNearbyState,
                downloadedExtracts = downloadedFc,
                userLocation = location?.let { LngLatAlt(it.longitude, it.latitude) },
                userHeading = homeState.heading,
                markerLocation = targetLocation,
            )

            SharedOfflineMapsScreen(
                uiState = uiState,
                downloadState = flows.offlineMapsDownloadState
                    ?: kotlinx.coroutines.flow.MutableStateFlow(DownloadStateCommon.Idle),
                onBack = { navController.navigateBack() },
                onDownload = { name, feature ->
                    callbacks.onOfflineMapsDownload(
                        name,
                        feature
                    )
                },
                onDelete = { feature -> callbacks.onOfflineMapsDelete(feature) },
                onCancelDownload = { callbacks.onOfflineMapsCancelDownload() },
                preferencesProvider = preferencesProvider,
                fileResult = fileResult,
                onImport = callbacks.onOfflineMapsImport,
                onShare = callbacks.onOfflineMapsShare,
                onSaveCopy = callbacks.onOfflineMapsSaveCopy,
            )
        }

        composable(SharedRoutes.ADD_ROUTE) {
            val factory = callbacks.createAddAndEditRouteViewModel
            if (factory != null) {
                val homeState by flows.homeState?.collectAsState()
                    ?: remember { mutableStateOf(HomeState()) }
                val holder = viewModel { factory() }
                LaunchedEffect(holder) {
                    holder.loadMarkers()
                    val pendingImport = navStateHolder.pendingImportRoute.value
                    if (pendingImport != null) {
                        holder.initializeFromImport(pendingImport)
                        navStateHolder.setPendingImportRoute(null)
                    }
                }
                fun navOnFinish(navController: NavController) {
                    if (!navController.popBackStack(SharedRoutes.ROUTES, inclusive = false)) {
                        // If the list wasn't in the stack, navigate to it and remove the current "Add Route" screen
                        navController.navigate(SharedRoutes.ROUTES) {
                            popUpTo(SharedRoutes.ADD_ROUTE) { inclusive = true }
                        }
                    }
                }
                SharedAddAndEditRouteScreen(
                    holder = holder,
                    isEditing = false,
                    userLocation = homeState.location,
                    heading = homeState.heading,
                    getCurrentLocationDescription = callbacks.onGetCurrentLocationDescription,
                    onNavigateUp = { navController.navigateBack() },
                    onShowSuccess = callbacks.onSpeak,
                    onShowError = callbacks.onSpeak,
                    onSaveComplete = { navOnFinish(navController) },
                    onDeleteComplete = { navOnFinish(navController) },
                )
            }
        }

        composable(SharedRoutes.EDIT_ROUTE) { entry ->
            val factory = callbacks.createAddAndEditRouteViewModel
            val routeDesc = remember(entry.id) { navStateHolder.selectedLocationFor(entry.id) }
            if (factory != null && routeDesc != null) {
                val homeState by flows.homeState?.collectAsState()
                    ?: remember { mutableStateOf(HomeState()) }
                val holder = viewModel(key = "edit-route-${routeDesc.databaseId}") { factory() }
                LaunchedEffect(holder) {
                    holder.loadMarkers()
                    holder.initializeRouteFromDatabase(routeDesc.databaseId)
                }
                SharedAddAndEditRouteScreen(
                    holder = holder,
                    isEditing = true,
                    userLocation = homeState.location,
                    heading = homeState.heading,
                    getCurrentLocationDescription = callbacks.onGetCurrentLocationDescription,
                    onNavigateUp = { navController.navigateBack() },
                    onShowSuccess = callbacks.onSpeak,
                    onShowError = callbacks.onSpeak,
                    onSaveComplete = {
                        navController.popBackStack(
                            SharedRoutes.ROUTES,
                            inclusive = false
                        )
                    },
                    onDeleteComplete = {
                        navController.popBackStack(
                            SharedRoutes.ROUTES,
                            inclusive = false
                        )
                    },
                )
            }
        }

        composable(SharedRoutes.ROUTE_DETAILS) { entry ->
            val homeState by flows.homeState?.collectAsState()
                ?: remember { mutableStateOf(HomeState()) }
            val routeDesc = remember(entry.id) { navStateHolder.selectedLocationFor(entry.id) }
            if (routeDesc != null) {
                val routeWaypoints = remember(routeDesc.databaseId) {
                    callbacks.onLoadRoute(routeDesc.databaseId) ?: emptyList()
                }
                val isRoutePlaying =
                    homeState.currentRouteData.routeData?.route?.routeId == routeDesc.databaseId
                SharedRouteDetailsScreen(
                    routeName = routeDesc.name,
                    routeDescription = routeDesc.description ?: "",
                    waypoints = routeWaypoints,
                    isRoutePlaying = isRoutePlaying,
                    userLocation = homeState.location,
                    heading = homeState.heading,
                    preferencesProvider = preferencesProvider,
                    onNavigateUp = { navController.navigateBack() },
                    onStartRoute = {
                        callbacks.onStartRoute(routeDesc.databaseId)
                        navController.popBackStack(SharedRoutes.HOME, inclusive = false)
                    },
                    onStartRouteInReverse = {
                        callbacks.onStartRouteInReverse(routeDesc.databaseId)
                        navController.popBackStack(SharedRoutes.HOME, inclusive = false)
                    },
                    onStopRoute = { callbacks.onRouteStop() },
                    onEditRoute = {
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.EDIT_ROUTE, routeDesc,
                        )
                    },
                    onShareRoute = {
                        SharedAnalytics.logEvent("route", mapOf("op" to "share"))
                        callbacks.onShareRoute(routeDesc.databaseId)
                    },
                    onSelectWaypoint = { waypoint ->
                        navStateHolder.navigateWithLocation(
                            navController, SharedRoutes.LOCATION_DETAILS, waypoint,
                        )
                    },
                    ongoingActivity = ongoingActivity(flows),
                )
            }
        }

        composable(SharedRoutes.ADD_MARKER) {
            val placesFactory = callbacks.createPlacesNearbyViewModel
            if (placesFactory != null) {
                val homeState by flows.homeState?.collectAsState()
                    ?: remember { mutableStateOf(HomeState()) }
                val holder = viewModel { placesFactory() }
                val uiState by holder.uiState.collectAsState()
                val createdMessage = stringResource(Res.string.markers_marker_created)
                val failedMessage = stringResource(Res.string.general_error_add_marker_error)
                SharedAddMarkerScreen(
                    placesNearbyUiState = uiState,
                    userLocation = homeState.location,
                    heading = homeState.heading,
                    preferencesProvider = preferencesProvider,
                    getCurrentLocationDescription = callbacks.onGetCurrentLocationDescription,
                    onClickFolder = { filter, title -> holder.onClickFolder(filter, title) },
                    onClickBack = { holder.onClickBack() },
                    onCancel = { navController.navigateBack() },
                    onSave = { desc ->
                        callbacks.onSaveMarker(desc) { saved ->
                            callbacks.onSpeak(if (saved) createdMessage else failedMessage)
                        }
                        navController.navigateBack()
                    },
                )
            }
        }

        composable(SharedRoutes.EDIT_MARKER) { entry ->
            val homeState by flows.homeState?.collectAsState()
                ?: remember { mutableStateOf(HomeState()) }
            val desc = remember(entry.id) { navStateHolder.selectedLocationFor(entry.id) }
            val createdMessage = stringResource(Res.string.markers_marker_created)
            val failedMessage = stringResource(Res.string.general_error_add_marker_error)
            if (desc != null) {
                SharedSaveAndEditMarkerScreen(
                    locationDescription = desc,
                    userLocation = homeState.location,
                    heading = homeState.heading,
                    preferencesProvider = preferencesProvider,
                    onCancel = { navController.navigateBack() },
                    onSave = { updated ->
                        // Like the original iOS app, only a new marker says "Marker created"; an
                        // edit is silent unless it fails.
                        val isNew = updated.databaseId == 0L
                        callbacks.onSaveMarker(updated) { saved ->
                            if (!saved) {
                                callbacks.onSpeak(failedMessage)
                            } else if (isNew) {
                                callbacks.onSpeak(createdMessage)
                            }
                        }
                        navController.popBackStack(SharedRoutes.HOME, inclusive = false)
                    },
                    onDelete = { markerId ->
                        SharedAnalytics.logEvent("marker", mapOf("op" to "delete"))
                        callbacks.onDeleteMarker(markerId)
                        navController.popBackStack(SharedRoutes.HOME, inclusive = false)
                    },
                )
            }
        }

        composable(SharedRoutes.HELP + "/{topic}") { backStackEntry ->
            val topic = backStackEntry.arguments?.read { getString("topic") } ?: ""
            LaunchedEffect(topic) { SharedAnalytics.logEvent("helpPage", mapOf("topic" to topic)) }
            val helpHomeState by flows.homeState?.collectAsState()
                ?: remember { mutableStateOf(HomeState()) }
            SharedHelpScreen(
                topic = topic,
                locationAccuracy = helpHomeState.locationAccuracy,
                onNavigate = { dest -> navController.navigate(dest) },
                onNavigateUp = { navController.navigateBack() },
                onOpenSourceLicenses = if (callbacks.getOpenSourceLicensesJson != null) {
                    { navController.navigate(SharedRoutes.OPEN_SOURCE_LICENSES) }
                } else {
                    null
                },
            )
        }

        composable(SharedRoutes.TROUBLESHOOTING) {
            val homeState by flows.homeState?.collectAsState()
                ?: remember { mutableStateOf(HomeState()) }
            val recordingEnabled by flows.recordingEnabled?.collectAsState()
                ?: remember { mutableStateOf(false) }
            SharedTroubleshootingScreen(
                onNavigateUp = { navController.navigateBack() },
                getSystemChecks = callbacks.getSystemChecks,
                locationAccuracy = homeState.locationAccuracy,
                getMediaVolumePercent = callbacks.getMediaVolumePercent,
                getVoiceName = callbacks.getVoiceName,
                onCheckAudio = callbacks.onCheckAudio,
                recordingEnabled = recordingEnabled,
                contactSupport = callbacks.onContactSupport,
                onResetSettings = if (preferencesProvider != null) {
                    {
                        preferencesProvider.clearAll()
                        // Hand off to the platform first. Android kills its own process here, so
                        // this call never returns and the navigation below is unreachable. iOS
                        // leaves it null and falls through, landing the user on the first
                        // onboarding screen of a freshly-defaulted app.
                        callbacks.onResetSettings?.invoke()
                        navController.navigate(SharedRoutes.ONBOARDING) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                } else {
                    null
                },
            )
        }

        composable(SharedRoutes.OPEN_SOURCE_LICENSES) {
            val getJson = callbacks.getOpenSourceLicensesJson
            if (getJson != null) {
                // Nav-scoped: parsing happens once per visit, expand-state survives
                // configuration changes, and the VM is cleared when the user pops back.
                val vm = viewModel { OpenSourceLicensesViewModel(getJson()) }
                val uiState by vm.uiState.collectAsState()
                SharedOpenSourceLicensesScreen(
                    licenses = uiState.licenses,
                    onNavigateUp = { navController.navigateBack() },
                    onLicenseClick = vm::toggleLicense,
                )
            }
        }

        composable(SharedRoutes.SLEEP) {
            // The provider is made with the view model, and lives as long as it does: remembered
            // in the composition instead, every activity re-creation would make another one
            val viewModel = viewModel {
                SleepScreenViewModel(
                    locationProvider = callbacks.provideLocationProvider?.invoke()
                        ?: StaticLocationProvider(LngLatAlt()),
                    onSnooze = callbacks.onSnooze,
                    alreadySnoozing = callbacks.isSnoozing(),
                    onWakeUp = callbacks.onWakeUp,
                )
            }
            viewModel.updateCallbacks(callbacks.onSnooze, callbacks.onWakeUp)

            val state = viewModel.state.collectAsState()

            LaunchedEffect(viewModel) {
                viewModel.effects.receiveAsFlow().collect {
                    when (it) {
                        SleepScreenEffect.WakeUpNow -> {
                            navController.popBackStack(SharedRoutes.HOME, inclusive = false)
                        }
                    }
                }
            }

            SharedSleepScreen(
                onWakeUpNowClicked = { viewModel.onWakeUpNowClicked() },
                onWakeOnLeaveClicked = { viewModel.onWakeOnLeaveClicked() },
                state = state.value,
            )
        }

        composable(SharedRoutes.SETTINGS) {
            if (settingsContent != null) {
                settingsContent(navController)
            } else {
                SharedSettingsScreen(
                    onNavigateUp = { navController.navigateBack() },
                    beaconTypes = flows.beaconTypes,
                    preferencesProvider = preferencesProvider,
                    platformAudioContent = settingsPlatformAudioContent,
                    onNavigateToAdvancedMarkersAndRoutes = if (callbacks.createAdvancedMarkersAndRoutesSettingsViewModel != null) {
                        { navController.navigate(SharedRoutes.ADVANCED_MARKERS_AND_ROUTES_SETTINGS) }
                    } else {
                        null
                    },
                    onSetApplicationLocale = callbacks.onSetApplicationLocale,
                    onBeaconPreviewStart = callbacks.onBeaconPreviewStart,
                    onBeaconPreviewUpdate = callbacks.onBeaconPreviewUpdate,
                    onBeaconPreviewStop = callbacks.onBeaconPreviewStop,
                )
            }
        }

        composable(SharedRoutes.ADVANCED_MARKERS_AND_ROUTES_SETTINGS) {
            val factory = callbacks.createAdvancedMarkersAndRoutesSettingsViewModel
            if (factory != null) {
                val holder = viewModel { factory() }
                SharedAdvancedMarkersAndRoutesSettingsScreen(
                    holder = holder,
                    onNavigateUp = { navController.navigateBack() },
                )
            }
        }

        platformNavBuilder?.invoke(this)
    }

    val audioTourInstruction by flows.audioTourInstruction?.collectAsState()
        ?: remember {
            mutableStateOf<org.scottishtecharmy.soundscape.audio.AudioTourInstruction?>(
                null
            )
        }
    audioTourInstruction?.let { instruction ->
        AudioTourInstructionDialog(
            instruction = instruction,
            onContinue = { audioTour?.onInstructionAcknowledged() },
        )
    }
}

/**
 * Open in map app and Share, offered as screen reader actions on Places Nearby and Markers items.
 * The map apps are queried each time a list is entered so newly installed apps show up.
 */
@Composable
private fun rememberLocationListActions(
    flows: AppFlows,
    callbacks: AppCallbacks,
    preferencesProvider: PreferencesProvider?,
): LocationListActions {
    val shareMessage = stringResource(Res.string.universal_links_marker_share_message)
    val mapApps = remember { callbacks.onGetMapApps?.invoke() ?: emptyList() }
    return LocationListActions(
        mapApps = mapApps,
        preferencesProvider = preferencesProvider,
        onOpenInMapApp = loggedOpenInMapApp(callbacks),
        onShare = { desc ->
            SharedAnalytics.logEvent("shareLocation")
            callbacks.onShareLocation(desc, shareMessage)
        },
        canStartBeacon = ongoingActivity(flows).startBeaconBlockedBy == null,
    )
}

/**
 * What the user is in the middle of, which decides what the screens offer. The home state changes
 * with every heading, so this is derived from it to recompose the screens only when it matters.
 */
@Composable
private fun ongoingActivity(flows: AppFlows): OngoingActivity {
    val homeState = flows.homeState?.collectAsState() ?: remember { mutableStateOf(HomeState()) }
    val tutorialRunning = flows.audioTourRunning?.collectAsState()
        ?: remember { mutableStateOf(false) }
    val ongoingActivity by remember(homeState, tutorialRunning) {
        derivedStateOf { homeState.value.ongoingActivity(tutorialRunning.value) }
    }
    return ongoingActivity
}

/** The platform's open-in-map-app callback, logging which app; null when there are no map apps. */
private fun loggedOpenInMapApp(callbacks: AppCallbacks): ((MapApp, LocationDescription) -> Unit)? =
    if (callbacks.onGetMapApps == null) null
    else { app, desc ->
        SharedAnalytics.logEvent("openInMapApp", mapOf("app" to app.id))
        callbacks.onOpenInMapApp(app, desc)
    }

@Composable
private fun MarkersContainer(
    flows: AppFlows,
    callbacks: AppCallbacks,
    audioTour: AudioTour? = null,
    itemActions: LocationListActions = LocationListActions(),
    onBack: () -> Unit,
    onAddMarker: () -> Unit,
    onSelectMarker: (LocationDescription) -> Unit,
) {
    LaunchedEffect(Unit) { audioTour?.onMarkers() }
    val location by flows.locationFlow?.collectAsState() ?: remember { mutableStateOf(null) }
    val userLocation = location?.let { LngLatAlt(it.longitude, it.latitude) }

    val markersFactory = callbacks.createMarkersViewModel
    if (markersFactory != null) {
        val holder = viewModel { markersFactory() }
        val uiState by holder.uiState.collectAsState()
        LaunchedEffect(holder, userLocation) {
            holder.updateUserLocation(userLocation)
        }
        MarkersScreen(
            uiState = uiState,
            clearErrorMessage = { holder.clearErrorMessage() },
            onCycleSort = { holder.cycleSort() },
            userLocation = userLocation,
            onSelectItem = onSelectMarker,
            onStartBeacon = { loc, name -> holder.startBeacon(loc, name) },
            itemActions = itemActions,
            onNavigateUp = onBack,
            onAddMarker = onAddMarker,
        )
    } else {
        val uiState by flows.markersUiState?.collectAsState()
            ?: remember { mutableStateOf(MarkersAndRoutesUiState()) }
        MarkersScreen(
            uiState = uiState,
            clearErrorMessage = {},
            onCycleSort = {},
            userLocation = userLocation,
            onSelectItem = onSelectMarker,
            onStartBeacon = { loc, name ->
                callbacks.onStartBeacon(loc.latitude, loc.longitude, name)
            },
            itemActions = itemActions,
            onNavigateUp = onBack,
            onAddMarker = onAddMarker,
        )
    }
}

@Composable
private fun RoutesContainer(
    flows: AppFlows,
    callbacks: AppCallbacks,
    onBack: () -> Unit,
    onAddRoute: () -> Unit,
    onSelectRoute: (LocationDescription) -> Unit,
) {
    val location by flows.locationFlow?.collectAsState() ?: remember { mutableStateOf(null) }
    val userLocation = location?.let { LngLatAlt(it.longitude, it.latitude) }
    val canStartRoute = ongoingActivity(flows).startRouteBlockedBy == null

    val routesFactory = callbacks.createRoutesViewModel
    if (routesFactory != null) {
        val holder = viewModel { routesFactory() }
        val uiState by holder.uiState.collectAsState()
        LaunchedEffect(holder, userLocation) {
            holder.updateUserLocation(userLocation)
        }
        RoutesScreen(
            uiState = uiState,
            userLocation = userLocation,
            clearErrorMessage = { holder.clearErrorMessage() },
            onCycleSort = { holder.cycleSort() },
            onSelectItem = onSelectRoute,
            onStartPlayback = { holder.startRoute(it) },
            onNavigateUp = onBack,
            onAddRoute = onAddRoute,
            canStartRoute = canStartRoute,
        )
    } else {
        val uiState by flows.routesUiState?.collectAsState()
            ?: remember { mutableStateOf(MarkersAndRoutesUiState()) }
        RoutesScreen(
            uiState = uiState,
            userLocation = userLocation,
            clearErrorMessage = {},
            onCycleSort = {},
            onSelectItem = onSelectRoute,
            onStartPlayback = { callbacks.onStartRoute(it) },
            onNavigateUp = onBack,
            onAddRoute = onAddRoute,
            canStartRoute = canStartRoute,
        )
    }
}
