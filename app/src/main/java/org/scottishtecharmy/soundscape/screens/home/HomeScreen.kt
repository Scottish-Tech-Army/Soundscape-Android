package org.scottishtecharmy.soundscape.screens.home

import android.content.Intent
import android.content.SharedPreferences
import android.os.Process
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject
import org.scottishtecharmy.soundscape.AppCallbacks
import org.scottishtecharmy.soundscape.AppFlows
import org.scottishtecharmy.soundscape.MainActivity
import org.scottishtecharmy.soundscape.SoundscapeServiceConnection
import org.scottishtecharmy.soundscape.audio.AudioTour
import org.scottishtecharmy.soundscape.audio.TourButton
import org.scottishtecharmy.soundscape.audio.mediaVolumePercent
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.intents.IntentEventBus
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.navigation.NavigationStateHolder
import org.scottishtecharmy.soundscape.navigation.SharedNavHost
import org.scottishtecharmy.soundscape.navigation.SharedRoutes
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.settings.Settings
import org.scottishtecharmy.soundscape.screens.onboarding.language.getLanguageMismatch
import org.scottishtecharmy.soundscape.utils.androidSystemChecks
import org.scottishtecharmy.soundscape.viewmodels.SettingsViewModel
import kotlin.system.exitProcess

private val navigatorLogger = AppLog.tag("NavigationRoot")
private val homeScreenLogger = AppLog.tag("Home")

class Navigator {
    var destination = MutableStateFlow(SharedRoutes.HOME)

    fun navigate(newDestination: String) {
        navigatorLogger.d { "Navigate to $newDestination" }
        this.destination.value = newDestination
    }
}

@Composable
fun HomeScreen(
    navController: NavHostController,
    preferences: SharedPreferences,
    viewModel: HomeViewModel = koinViewModel(),
    audioTour: AudioTour,
    rateSoundscape: () -> Unit,
    contactSupport: (includeRecording: Boolean) -> Unit,
    permissionsRequired: Boolean,
) {
    val context = LocalContext.current
    val activity = LocalActivity.current as MainActivity
    val serviceConnection: SoundscapeServiceConnection = koinInject()
    val intentBus: IntentEventBus = koinInject()
    val routeDao: org.scottishtecharmy.soundscape.database.local.dao.RouteDao = koinInject()
    val markersAndRoutesIo: org.scottishtecharmy.soundscape.utils.MarkersAndRoutesIo = koinInject()
    val prefsProvider: PreferencesProvider = koinInject()
    val offlineMaps: org.scottishtecharmy.soundscape.network.OfflineMapManager = koinInject()
    val offlineMapImporter: org.scottishtecharmy.soundscape.utils.AndroidOfflineMapImporter =
        koinInject()
    val offlineMapExporter: org.scottishtecharmy.soundscape.utils.AndroidOfflineMapExporter =
        koinInject()

    val audioTourRunningFlow = remember(audioTour) { MutableStateFlow(audioTour.isRunning()) }
    LaunchedEffect(audioTour) {
        audioTour.currentInstruction.collect {
            audioTourRunningFlow.value = audioTour.isRunning()
        }
    }

    val recordingEnabledFlow = remember(preferences) {
        val initial = preferences.getBoolean(
            MainActivity.RECORD_TRAVEL_KEY,
            MainActivity.RECORD_TRAVEL_DEFAULT
        )
        MutableStateFlow(initial)
    }
    val recordingEnabledListener = remember(preferences, recordingEnabledFlow) {
        SharedPreferences.OnSharedPreferenceChangeListener { sp, key ->
            if (key == MainActivity.RECORD_TRAVEL_KEY) {
                recordingEnabledFlow.value = sp.getBoolean(
                    MainActivity.RECORD_TRAVEL_KEY,
                    MainActivity.RECORD_TRAVEL_DEFAULT
                )
                homeScreenLogger.d { "value change: $key -> ${recordingEnabledFlow.value}" }
            }
        }
    }
    DisposableEffect(preferences, recordingEnabledListener) {
        preferences.registerOnSharedPreferenceChangeListener(recordingEnabledListener)
        onDispose {
            preferences.unregisterOnSharedPreferenceChangeListener(recordingEnabledListener)
        }
    }

    // One flow for the screen's lifetime, updated in place: keying it on the value would rebuild
    // AppFlows whenever the permission changed.
    val permissionsRequiredFlow = remember { MutableStateFlow(permissionsRequired) }
    LaunchedEffect(permissionsRequired) { permissionsRequiredFlow.value = permissionsRequired }
    val locationFlow: StateFlow<org.scottishtecharmy.soundscape.locationprovider.SoundscapeLocation?> =
        remember(viewModel) {
            viewModel.state
                .map { state ->
                    state.location?.let {
                        org.scottishtecharmy.soundscape.locationprovider.SoundscapeLocation(
                            latitude = it.latitude,
                            longitude = it.longitude,
                        )
                    }
                }
                .stateIn(
                    scope = kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main.immediate),
                    started = SharingStarted.Eagerly,
                    initialValue = null,
                )
        }

    val navStateHolder = remember { NavigationStateHolder() }
    val callbackScope = androidx.compose.runtime.rememberCoroutineScope()

    val flows = remember(
        audioTour,
        audioTourRunningFlow,
        recordingEnabledFlow,
        permissionsRequiredFlow,
        intentBus,
        offlineMaps,
        locationFlow
    ) {
        AppFlows(
            locationFlow = locationFlow,
            homeState = viewModel.state,
            audioTourRunning = audioTourRunningFlow.asStateFlow(),
            audioTourInstruction = audioTour.currentInstruction,
            recordingEnabled = recordingEnabledFlow.asStateFlow(),
            permissionsRequired = permissionsRequiredFlow.asStateFlow(),
            pendingIntent = intentBus.pendingIntent,
            onPendingIntentHandled = { intentBus.handled() },
            offlineMapsNearbyExtractsState = offlineMaps.nearbyExtractsState,
            offlineMapsDownloadedFc = offlineMaps.downloadedExtractsFc,
            offlineMapsDownloadState = offlineMaps.downloadState,
            offlineMapsFileResult = offlineMaps.fileResult,
        )
    }

    val callbacks = remember(
        viewModel, audioTour, activity, rateSoundscape, contactSupport,
        serviceConnection, routeDao, markersAndRoutesIo,
        prefsProvider, callbackScope, offlineMaps, offlineMapImporter,
        offlineMapExporter,
    ) {
        AppCallbacks(
            onStartBeacon = { lat, lng, name ->
                // Route through SoundscapeService.startBeacon so RoutePlayer
                // wraps the beacon in a single-waypoint route. That's what
                // populates currentRouteFlow and lets SharedHomeContent render
                // the playback card with stop/mute controls.
                serviceConnection.soundscapeService?.startBeacon(LngLatAlt(lng, lat), name)
                // Moves the guided tutorial on from "start the beacon", as on iOS
                audioTour.onBeaconStarted()
            },
            onStopBeacon = {
                serviceConnection.soundscapeService?.destroyBeacon()
                audioTour.onBeaconStopped()
            },
            onStartRoute = { routeId -> serviceConnection.routeStart(routeId) },
            onStartRouteInReverse = { routeId ->
                serviceConnection.soundscapeService?.routeStartReverse(routeId)
            },
            onStartRouteByName = { name -> activity.startRouteByName(name) },
            onPerformAction = { action -> activity.performAction(action) },
            onMyLocation = { viewModel.myLocation(); audioTour.onButtonPressed(TourButton.MY_LOCATION) },
            onWhatsAroundMe = { viewModel.whatsAroundMe(); audioTour.onButtonPressed(TourButton.AROUND_ME) },
            onAheadOfMe = { viewModel.aheadOfMe(); audioTour.onButtonPressed(TourButton.AHEAD_OF_ME) },
            onNearbyMarkers = { viewModel.nearbyMarkers(); audioTour.onButtonPressed(TourButton.NEARBY_MARKERS) },
            onRouteSkipPrevious = { viewModel.routeSkipPrevious() },
            onRouteSkipNext = { viewModel.routeSkipNext() },
            onRouteMute = { viewModel.routeMute() },
            onCalloutBeacon = { viewModel.calloutBeacon() },
            onBeaconMoreInfo = { viewModel.beaconMoreInfo() },
            onRouteStop = { viewModel.routeStop() },
            onSearch = { viewModel.onTriggerSearch(it) },
            onStreetPreviewGo = { viewModel.streetPreviewGo() },
            onStreetPreviewExit = { viewModel.streetPreviewExit() },
            onEnableStreetPreview = { loc -> viewModel.enableStreetPreview(loc) },
            onSleep = { activity.setServiceState(newServiceState = false, sleeping = true) },
            onWakeUp = { activity.setServiceState(newServiceState = true, sleeping = false) },
            onSnooze = { activity.setSnoozing(it) },
            isSnoozing = {
                org.scottishtecharmy.soundscape.services.SoundscapeService.runningInstance
                    ?.snoozing == true
            },
            onRateApp = rateSoundscape,
            onContactSupport = contactSupport,
            onToggleAudioTour = { audioTour.toggleState() },
            onAudioTourInstructionAcknowledged = { audioTour.onInstructionAcknowledged() },
            getSystemChecks = { androidSystemChecks(context) },
            getMediaVolumePercent = { mediaVolumePercent(context) },
            onCheckAudio = { text ->
                // Stopped without location permission, and refused the audio during a phone call
                val service = serviceConnection.soundscapeService
                if (service?.running == true && service.requestAudioFocus()) {
                    service.speak2dText(text, clearQueue = true)
                    true
                } else {
                    false
                }
            },
            onGetCurrentLocationDescription = {
                val location = viewModel.state.value.location
                if (location != null) {
                    viewModel.getLocationDescription(location) ?: LocationDescription("", location)
                } else {
                    LocationDescription("", LngLatAlt())
                }
            },
            onGetOfflineAddress = { location -> viewModel.getOfflineAddress(location) },
            onSpeak = { text ->
                serviceConnection.soundscapeService?.speakCallout(
                    org.scottishtecharmy.soundscape.geoengine.filters.TrackedCallout(
                        positionedStrings = listOf(
                            org.scottishtecharmy.soundscape.geoengine.PositionedString(
                                text = text,
                                type = org.scottishtecharmy.soundscape.audio.AudioType.STANDARD,
                            )
                        ),
                        filter = false,
                    ),
                    false,
                )
            },
            onSetApplicationLocale = { tag ->
                if (tag != null) {
                    androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(
                        androidx.core.os.LocaleListCompat.forLanguageTags(tag),
                    )
                }
                // Stop the service so it picks up the new locale on next start. The activity
                // will be recreated by setApplicationLocales(...); its onResume() will detect
                // the stopped service and restart it from a freshly-registered
                // ActivityResultLauncher. Holding a MainActivity reference across recreate
                // would crash when launch() is invoked on the destroyed activity's launcher.
                activity.setServiceState(false, stopReason = "app language changed")
            },
            onGetLanguageMismatch = { getLanguageMismatch() },
            // Not started: the sleep screen starts it only for wake on leave, so that plain sleep
            // doesn't keep GPS running. The application context, as the sleep screen's view
            // model - and so this provider - outlives the activity when it is recreated.
            provideLocationProvider = {
                val appContext = context.applicationContext
                if (org.scottishtecharmy.soundscape.hasPlayServices(appContext)) {
                    org.scottishtecharmy.soundscape.locationprovider.GooglePlayLocationProvider(
                        appContext
                    )
                } else {
                    org.scottishtecharmy.soundscape.locationprovider.AndroidLocationProvider(
                        appContext
                    )
                }
            },
            getOpenSourceLicensesJson = {
                context.assets.open("open_source_licenses.json")
                    .bufferedReader()
                    .use { it.readText() }
            },
            // Markers / Routes / Places-nearby / AddRoute factories: the shared
            // NavGraph instantiates these via `viewModel { factory() }` so they
            // are scoped to the destination's NavBackStackEntry. Captured deps
            // come from Koin in the enclosing composable.
            createPlacesNearbyViewModel = {
                org.scottishtecharmy.soundscape.screens.home.placesnearby.PlacesNearbyViewModel(
                    serviceConnection, audioTour,
                )
            },
            createMarkersViewModel = {
                org.scottishtecharmy.soundscape.screens.markers_routes.screens.markersscreen.MarkersViewModel(
                    routeDao, prefsProvider, serviceConnection,
                )
            },
            createRoutesViewModel = {
                org.scottishtecharmy.soundscape.screens.markers_routes.screens.routesscreen.RoutesViewModel(
                    routeDao, prefsProvider, serviceConnection,
                )
            },
            createAddAndEditRouteViewModel = {
                org.scottishtecharmy.soundscape.screens.markers_routes.screens.addandeditroutescreen.AddAndEditRouteViewModel(
                    routeDao, serviceConnection,
                )
            },
            createAdvancedMarkersAndRoutesSettingsViewModel = {
                org.scottishtecharmy.soundscape.screens.home.home.AdvancedMarkersAndRoutesSettingsViewModel(
                    routeDao, markersAndRoutesIo,
                )
            },
            // Marker / route persistence callbacks used by EDIT_MARKER and
            // ROUTE_DETAILS in the shared graph.
            onSaveMarker = { desc, onResult ->
                callbackScope.launch {
                    val saved = runCatching {
                        org.scottishtecharmy.soundscape.database.saveMarker(desc, routeDao)
                    }.isSuccess
                    if (saved) audioTour.onMarkerCreateDone()
                    onResult(saved)
                }
            },
            onDeleteMarker = { markerId ->
                callbackScope.launch { runCatching { routeDao.removeMarker(markerId) } }
            },
            onLoadRoute = { routeId ->
                kotlinx.coroutines.runBlocking {
                    val routeWithMarkers =
                        runCatching { routeDao.getRouteWithMarkers(routeId) }.getOrNull()
                    routeWithMarkers?.markers?.map { marker ->
                        LocationDescription(
                            name = marker.name,
                            description = marker.fullAddress,
                            location = LngLatAlt(marker.longitude, marker.latitude),
                            databaseId = marker.markerId,
                        )
                    } ?: emptyList()
                }
            },
            onShareLocation = { desc, shareMessage ->
                org.scottishtecharmy.soundscape.utils.shareLocation(context, shareMessage, desc)
            },
            onGetMapApps = { org.scottishtecharmy.soundscape.utils.getMapApps(context) },
            onOpenInMapApp = { app, desc ->
                org.scottishtecharmy.soundscape.utils.openInMapApp(context, app, desc)
            },
            onShareRoute = { routeId ->
                callbackScope.launch {
                    val route = runCatching { routeDao.getRouteWithMarkers(routeId) }.getOrNull()
                        ?: return@launch
                    org.scottishtecharmy.soundscape.utils.shareRoute(context, route)
                }
            },
            // Offline maps: the same shared OfflineMapManager as iOS.
            onOfflineMapsRefresh = { offlineMaps.refresh() },
            onOfflineMapsGetExtracts = { location -> offlineMaps.getExtractsContaining(location) },
            onOfflineMapsDownload = { _, feature -> offlineMaps.startDownload(feature) },
            onOfflineMapsDelete = { feature -> offlineMaps.deleteExtractByFeature(feature) },
            onOfflineMapsCancelDownload = { offlineMaps.cancelDownload() },
            onOfflineMapsImport = { offlineMapImporter.pick() },
            onOfflineMapsShare = { extract -> offlineMapExporter.share(activity, extract) },
            onOfflineMapsSaveCopy = { extract -> offlineMapExporter.saveCopy(extract) },
            onOfflineMapsFileResultShown = { offlineMaps.clearFileResult() },
            onResetSettings = {
                // SharedNavGraph has cleared the preferences. Relaunch MainActivity in a fresh
                // task and kill the current process so the rebuilt app sees the cleared state
                // from a clean slate.
                // Explicitly stop the foreground service first. SoundscapeService is a
                // MediaSessionService (effectively START_STICKY); killing the process
                // without stopping it first leaves Android's restart bookkeeping intact,
                // so it auto-restarts the old service instance - with its already-running
                // GeoEngine/AutoCallout speaking a stale location callout - independent of
                // the freshly relaunched activity. Same fix as onSetApplicationLocale above.
                activity.setServiceState(false, stopReason = "settings reset")
                val launch = activity.packageManager.getLaunchIntentForPackage(activity.packageName)
                if (launch != null) {
                    launch.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    activity.startActivity(launch)
                }
                Process.killProcess(Process.myPid())
                exitProcess(0)
            },
            onExitApp = { activity.exitApp() },
        )
    }

    SharedNavHost(
        navController = navController,
        navStateHolder = navStateHolder,
        flows = flows,
        callbacks = callbacks,
        startDestination = SharedRoutes.HOME,
        audioTour = audioTour,
        preferencesProvider = prefsProvider,
        settingsContent = { navCtrl ->
            val settingsViewModel: SettingsViewModel = koinViewModel()
            val uiState by settingsViewModel.state.collectAsStateWithLifecycle()
            val headTrackerState by settingsViewModel.headTrackerState.collectAsStateWithLifecycle()

            Settings(
                navController = navCtrl,
                uiState = uiState,
                storages = uiState.storages,
                onStorageSelected = { path -> settingsViewModel.selectStorage(path) },
                selectedStorageIndex = uiState.selectedStorageIndex,
                headTrackerState = headTrackerState,
                onSetApplicationLocale = callbacks.onSetApplicationLocale,
                onVoicePreview = { name -> settingsViewModel.previewVoice(name) },
                onVoicePreviewCancel = { settingsViewModel.restoreVoice() },
                onBeaconPreviewStart = { type -> settingsViewModel.startBeaconPreview(type) },
                onBeaconPreviewUpdate = { type -> settingsViewModel.updateBeaconPreviewType(type) },
                onBeaconPreviewStop = { commit, chosen ->
                    settingsViewModel.stopBeaconPreview(commit, chosen)
                },
            )
        },
    )
}

