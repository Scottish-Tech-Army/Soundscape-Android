package org.scottishtecharmy.soundscape

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.window.ComposeUIViewController
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import kotlinx.coroutines.flow.MutableStateFlow
import me.zhanghai.compose.preference.switchPreference
import org.scottishtecharmy.soundscape.actions.SoundscapeAction
import org.scottishtecharmy.soundscape.audio.TourButton
import org.scottishtecharmy.soundscape.audio.availableTtsVoices
import org.scottishtecharmy.soundscape.audio.toVoiceOption
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.migration.hasPendingLegacyMigration
import org.scottishtecharmy.soundscape.migration.runPendingLegacyMigration
import org.scottishtecharmy.soundscape.navigation.SharedRoutes
import org.scottishtecharmy.soundscape.platform.readResourceText
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesListener
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.settings_head_tracking
import org.scottishtecharmy.soundscape.resources.settings_head_tracking_description
import org.scottishtecharmy.soundscape.resources.settings_mix_audio
import org.scottishtecharmy.soundscape.resources.settings_mix_audio_description
import org.scottishtecharmy.soundscape.resources.voice_other_voices
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.home.AdvancedMarkersAndRoutesSettingsViewModel
import org.scottishtecharmy.soundscape.screens.home.placesnearby.PlacesNearbyViewModel
import org.scottishtecharmy.soundscape.screens.home.settings.VoicesPreference
import org.scottishtecharmy.soundscape.screens.home.settings.SettingDetails
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.addandeditroutescreen.AddAndEditRouteViewModel
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.markersscreen.MarkersViewModel
import org.scottishtecharmy.soundscape.screens.markers_routes.screens.routesscreen.RoutesViewModel
import platform.CoreLocation.CLLocationManager
import platform.Foundation.NSNotificationCenter
import platform.UIKit.UIApplicationDidBecomeActiveNotification
import platform.CoreGraphics.CGRectMake
import platform.Foundation.NSURL
import platform.StoreKit.SKStoreReviewController
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import platform.UIKit.UIViewController
import platform.UIKit.UIWindow
import platform.UIKit.popoverPresentationController

fun MainViewController() = ComposeUIViewController {
    val service = remember { IosSoundscapeService.getInstance() }
    val mgr = service.offlineMapManager
    val prefs = service.preferencesProvider
    val audioTour = service.audioTour
    val homeViewModel = service.homeViewModel

    val textColor = MaterialTheme.colorScheme.onBackground
    val expandedSectionModifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)

    val isFirstLaunch = remember {
        prefs.getBoolean(PreferenceKeys.FIRST_LAUNCH, PreferenceDefaults.FIRST_LAUNCH)
    }
    // An upgrade from the legacy app takes precedence over both: the user has markers and routes
    // waiting to be imported, and importing them needs the network, so it gets a screen of its own
    // rather than blocking launch. They aren't a first-launch user - onboarding was completed in
    // the old app - so this is the only extra screen they ever see. See LegacyMigration.kt.
    val hasLegacyImport = remember { hasPendingLegacyMigration() }
    val startDestination = when {
        hasLegacyImport -> SharedRoutes.LEGACY_MIGRATION
        isFirstLaunch -> SharedRoutes.ONBOARDING
        else -> SharedRoutes.HOME
    }

    // First-launch users grant location permission from the onboarding permissions screen.
    // For returning users, ask now so the location provider can resume — iOS no-ops if the
    // status is already determined.
    if (!isFirstLaunch) {
        remember { service.iosLocationProvider.requestPermission() }
    }

    val audioTourRunning = remember { MutableStateFlow(false) }
    androidx.compose.runtime.LaunchedEffect(audioTour) {
        audioTour.currentInstruction.collect {
            audioTourRunning.value = audioTour.isRunning()
        }
    }

    val recordingEnabled = remember {
        MutableStateFlow(
            prefs.getBoolean(
                PreferenceKeys.RECORD_TRAVEL,
                PreferenceDefaults.RECORD_TRAVEL
            )
        )
    }
    DisposableEffect(prefs) {
        val listener = PreferencesListener { key ->
            if (key == PreferenceKeys.RECORD_TRAVEL) {
                recordingEnabled.value = prefs.getBoolean(
                    PreferenceKeys.RECORD_TRAVEL,
                    PreferenceDefaults.RECORD_TRAVEL,
                )
            }
        }
        prefs.addListener(listener)
        onDispose { prefs.removeListener(listener) }
    }

    // The home screen's warning about location, which leads to the Troubleshooting screen. Shown
    // for denied and for While Using, both of which leave a locked phone silent, but not for
    // provisional Always, which can't be told from the real thing: iOS's own "Change to Always
    // Allow?" deals with that. Every prompt and every trip to Settings ends with the app becoming
    // active again, so that is when to look.
    val permissionsRequired = remember {
        MutableStateFlow(service.iosLocationProvider.isPermissionDenied())
    }
    DisposableEffect(service) {
        val center = NSNotificationCenter.defaultCenter
        val observer = center.addObserverForName(
            UIApplicationDidBecomeActiveNotification,
            `object` = null,
            queue = null,
        ) { _ ->
            permissionsRequired.value = service.iosLocationProvider.isPermissionDenied()
        }
        onDispose { center.removeObserver(observer) }
    }
    val checksLocationManager = remember { CLLocationManager() }

    // TTS voice picker contents for the Audio section of the iOS settings
    // screen. Voices are enumerated once per launch — adding/removing voices
    // requires re-launching the app, which matches the legacy iOS behaviour.
    val ttsVoices = remember { availableTtsVoices() }
    val settingsPlatformAudioContent: androidx.compose.foundation.lazy.LazyListScope.() -> Unit = {
        item(key = PreferenceKeys.SELECTED_TTS_VOICE_ID) {
            val otherProviderLabel = stringResource(Res.string.voice_other_voices)
            val voiceOptions = remember(ttsVoices, otherProviderLabel) {
                ttsVoices.map { it.toVoiceOption(otherProviderLabel) }
            }
            VoicesPreference(
                voices = voiceOptions,
                preferenceKey = PreferenceKeys.SELECTED_TTS_VOICE_ID,
                autoValue = PreferenceDefaults.SELECTED_TTS_VOICE_ID,
                onPreviewVoice = { voiceId -> service.previewTtsVoice(voiceId) },
                onCancelPreviews = { service.restoreSelectedTtsVoice() },
                textColor = textColor,
                modifier = expandedSectionModifier,
            )
        }
        switchPreference(
            key = PreferenceKeys.MIX_AUDIO,
            defaultValue = PreferenceDefaults.MIX_AUDIO,
            modifier = expandedSectionModifier.testTag("settingsMixAudio"),
            title = {
                SettingDetails(
                    Res.string.settings_mix_audio,
                    Res.string.settings_mix_audio_description,
                    textColor,
                )
            },
        )
        switchPreference(
            key = PreferenceKeys.HEAD_TRACKING_ENABLED,
            defaultValue = PreferenceDefaults.HEAD_TRACKING_ENABLED,
            modifier = expandedSectionModifier.testTag("settingsHeadTracking"),
            title = {
                SettingDetails(
                    Res.string.settings_head_tracking,
                    Res.string.settings_head_tracking_description,
                    textColor,
                )
            },
        )
    }

    // Bumped when the user picks a new language, which redraws every screen in it.
    var languageGeneration by remember { mutableIntStateOf(0) }

    ProvideAppLanguage(languageGeneration) {
        App(
            flows = AppFlows(
                locationFlow = service.locationFlow,
                directionFlow = service.orientationFlow,
                homeState = homeViewModel.state,
                offlineMapsNearbyExtractsState = mgr.nearbyExtractsState,
                offlineMapsDownloaded = mgr.downloadedExtracts,
                offlineMapsDownloadedFc = mgr.downloadedExtractsFc,
                offlineMapsDownloadState = mgr.downloadState,
                offlineMapsFileResult = mgr.fileResult,
                beaconTypes = service.audioEngine.getListOfBeaconTypes().toList(),
                audioTourRunning = audioTourRunning,
                audioTourInstruction = audioTour.currentInstruction,
                recordingEnabled = recordingEnabled,
                permissionsRequired = permissionsRequired,
                pendingIntent = service.pendingIntent,
                onPendingIntentHandled = { service.pendingIntentHandled() },
            ),
            callbacks = AppCallbacks(
                onStartBeacon = { lat, lng, name ->
                    service.startBeacon(LngLatAlt(lng, lat), name)
                    audioTour.onBeaconStarted()
                },
                onStopBeacon = {
                    service.destroyBeacon()
                    audioTour.onBeaconStopped()
                },
                onSpeak = { text -> service.speakCallout(text) },
                onStartRoute = { routeId -> service.routeStartById(routeId) },
                onStartRouteInReverse = { routeId -> service.routeStartReverse(routeId) },
                onStartRouteByName = { name ->
                    service.performAction(SoundscapeAction.StartRouteNamed(name))
                },
                onPerformAction = { action -> service.performDeepLinkAction(action) },
                onRouteStop = {
                    service.routeStop()
                    audioTour.onBeaconStopped()
                },
                onRouteSkipNext = { service.routeSkipNext() },
                onRouteSkipPrevious = { service.routeSkipPrevious() },
                onRouteMute = { service.routeMute() },
                onCalloutBeacon = { service.calloutBeacon() },
                onBeaconMoreInfo = { service.beaconMoreInfo() },
                onSearch = { query -> homeViewModel.onTriggerSearch(query) },
                onSaveMarker = { desc, onResult ->
                    service.saveMarker(desc) { saved ->
                        if (saved) audioTour.onMarkerCreateDone()
                        onResult(saved)
                    }
                },
                onDeleteMarker = { markerId -> service.deleteMarker(markerId) },
                onSaveRoute = { name, desc, waypoints -> service.saveRoute(name, desc, waypoints) },
                onDeleteRoute = { routeId -> service.deleteRoute(routeId) },
                onLoadRoute = { routeId -> service.loadRouteWaypoints(routeId) },
                createAddAndEditRouteViewModel = {
                    AddAndEditRouteViewModel(service.routeDao, service)
                },
                createMarkersViewModel = {
                    MarkersViewModel(service.routeDao, service.preferencesProvider, service)
                },
                createRoutesViewModel = {
                    RoutesViewModel(service.routeDao, service.preferencesProvider, service)
                },
                createPlacesNearbyViewModel = {
                    PlacesNearbyViewModel(service, audioTour)
                },
                createAdvancedMarkersAndRoutesSettingsViewModel = {
                    AdvancedMarkersAndRoutesSettingsViewModel(
                        service.routeDao, service.markersAndRoutesIo,
                    )
                },
                onMyLocation = {
                    homeViewModel.myLocation()
                    audioTour.onButtonPressed(TourButton.MY_LOCATION)
                },
                onWhatsAroundMe = {
                    homeViewModel.whatsAroundMe()
                    audioTour.onButtonPressed(TourButton.AROUND_ME)
                },
                onAheadOfMe = {
                    homeViewModel.aheadOfMe()
                    audioTour.onButtonPressed(TourButton.AHEAD_OF_ME)
                },
                onNearbyMarkers = {
                    homeViewModel.nearbyMarkers()
                    audioTour.onButtonPressed(TourButton.NEARBY_MARKERS)
                },
                // No-op: PlacesNearbyViewModel is now nav-scoped and handles these
                // events itself via createPlacesNearbyViewModel.
                onPlacesNearbyClickFolder = { _, _ -> },
                onPlacesNearbyClickBack = {},
                onOfflineMapsRefresh = { mgr.refresh() },
                onOfflineMapsGetExtracts = { location -> mgr.getExtractsContaining(location) },
                onOfflineMapsDownload = { _, feature -> mgr.startDownload(feature) },
                onOfflineMapsDelete = { feature -> mgr.deleteExtractByFeature(feature) },
                onOfflineMapsCancelDownload = { mgr.cancelDownload() },
                onOfflineMapsImport = { service.offlineMapImporter.pick() },
                // No onOfflineMapsSaveCopy: the share sheet has "Save to Files".
                onOfflineMapsShare = { extract -> service.offlineMapSharer.share(extract) },
                onOfflineMapsFileResultShown = { mgr.clearFileResult() },
                // iOS hooks for the previously Android-only home features. Stubs for now —
                // a future change can wire these to native iOS subsystems.
                onSleep = { service.setSleeping(true) },
                onWakeUp = { service.setSleeping(false) },
                onStreetPreviewGo = { homeViewModel.streetPreviewGo() },
                onStreetPreviewExit = { homeViewModel.streetPreviewExit() },
                onEnableStreetPreview = { loc -> homeViewModel.enableStreetPreview(loc) },
                onShareRoute = { routeId ->
                    val fileUrl = service.writeRouteFile(routeId)
                    if (fileUrl != null) presentShareSheet(fileUrl)
                },
                onShareLocation = { desc, message ->
                    presentShareText(
                        org.scottishtecharmy.soundscape.utils.buildShareLocationText(
                            desc = desc,
                            messageTemplate = message,
                            mapsName = "Apple Maps",
                            mapsUrlBuilder = { lat, lon, encodedName ->
                                "https://maps.apple.com/?q=$encodedName&ll=$lat,$lon"
                            },
                        ),
                    )
                },
                onGetMapApps = { getIosMapApps() },
                onOpenInMapApp = { app, desc -> openInIosMapApp(app, desc) },
                onRateApp = {
                    val url =
                        NSURL.URLWithString("https://apps.apple.com/app/id6459021379?action=write-review")
                    if (url != null) openExternalUrl(url)
                },
                onContactSupport = { includeRecording ->
                    presentContactSupport(service, includeRecording)
                },
                onToggleAudioTour = { audioTour.toggleState() },
                onAudioTourInstructionAcknowledged = { audioTour.onInstructionAcknowledged() },
                getSystemChecks = { iosSystemChecks(checksLocationManager) },
                getMediaVolumePercent = { mediaVolumePercent() },
                onCheckAudio = { text ->
                    service.speak2dText(text, clearQueue = true)
                    true
                },
                onGetCurrentLocationDescription = {
                    val location = homeViewModel.state.value.location
                    if (location != null) {
                        service.getLocationDescription(location)
                    } else {
                        LocationDescription("", LngLatAlt())
                    }
                },
                onGetOfflineAddress = { location -> service.getOfflineAddress(location) },
                onSetApplicationLocale = { tag ->
                    // Switched live, without a relaunch - see IosAppLanguage.kt. The UI redraws
                    // through the generation bump, and the service restarts what it set up in the
                    // old language.
                    writeAppLanguageOverride(tag)
                    languageGeneration++
                    service.onAppLanguageChanged()
                },
                onGetLanguageMismatch = {
                    org.scottishtecharmy.soundscape.screens.onboarding.language.getLanguageMismatch()
                },
                provideLocationProvider = { service.iosLocationProvider },
                getOpenSourceLicensesJson = { readResourceText("open_source_licenses.json") },
                // No onResetSettings hook — SharedNavGraph clears the
                // PreferencesProvider and navigates to the onboarding flow when
                // the platform leaves this null.
                onBeaconPreviewStart = { type -> service.startBeaconPreview(type) },
                onBeaconPreviewUpdate = { type -> service.updateBeaconPreviewType(type) },
                onBeaconPreviewStop = { commit, chosen ->
                    service.stopBeaconPreview(commit, chosen)
                },
                onRunLegacyMigration = { onProgress -> runPendingLegacyMigration(onProgress) },
            ),
            startDestination = startDestination,
            audioEngine = service.audioEngine,
            audioTour = audioTour,
            preferencesProvider = prefs,
            settingsPlatformAudioContent = settingsPlatformAudioContent,
        )
    }
}

private fun presentShareSheet(fileUrl: NSURL) {
    presentActivityViewController(listOf(fileUrl))
}

private fun presentShareText(text: String) {
    presentActivityViewController(listOf(text))
}

private fun presentActivityViewController(items: List<Any>) {
    presentTopViewController(
        UIActivityViewController(
            activityItems = items,
            applicationActivities = null,
        ),
    )
}

private fun keyWindow(): UIWindow? =
    UIApplication.sharedApplication.windows
        .mapNotNull { it as? UIWindow }
        .firstOrNull { it.isKeyWindow() }
        ?: UIApplication.sharedApplication.windows.firstOrNull() as? UIWindow

/**
 * Present [viewController] from the topmost view controller.
 *
 * On iPad UIKit adapts share sheets and action sheets to a popover, and throws
 * NSGenericException during the presentation transition if that popover has no
 * anchor. These presentations are driven from Compose rather than from a UIKit
 * control, so there is no natural anchor view: anchor to the centre of the
 * presenter with no arrow, which is how UIKit lays out a sourceless popover.
 */
@OptIn(ExperimentalForeignApi::class)
internal fun presentTopViewController(viewController: UIViewController) {
    val keyWindow = keyWindow() ?: return
    var top: UIViewController? = keyWindow.rootViewController
    while (top?.presentedViewController != null) top = top.presentedViewController
    val presenter = top ?: return

    // Non-null only when UIKit has adapted the presentation to a popover.
    viewController.popoverPresentationController?.apply {
        sourceView = presenter.view
        sourceRect = presenter.view.bounds.useContents {
            CGRectMake(size.width / 2.0, size.height / 2.0, 0.0, 0.0)
        }
        permittedArrowDirections = 0uL
    }

    presenter.presentViewController(viewController, animated = true, completion = null)
}

internal fun openExternalUrl(url: NSURL) {
    UIApplication.sharedApplication.openURL(
        url,
        options = emptyMap<Any?, Any?>(),
        completionHandler = null,
    )
}

/**
 * Ask the system to show its in-app rating prompt.
 *
 * Not wired up yet - the drawer's "Rate Soundscape" item deep links to the App Store
 * review page instead, because iOS decides for itself whether this prompt appears (it is
 * throttled to a handful per user per year, and never appears in a debug build launched
 * from Xcode) and gives no callback either way, so a user who tapped a button would have
 * no idea whether anything happened. This is here for a future organic prompt - after a
 * completed route, say - where a silent no-op is the right outcome.
 *
 * StoreKit 2's AppStore.requestReview(in:) is Swift-only and so invisible to
 * Kotlin/Native. SKStoreReviewController is the Objective-C entry point; deprecated in
 * iOS 18 but still the only one we can reach from here.
 */
@Suppress("DEPRECATION")
internal fun requestAppStoreReview() {
    val scene = keyWindow()?.windowScene ?: return
    SKStoreReviewController.requestReviewInScene(scene)
}

