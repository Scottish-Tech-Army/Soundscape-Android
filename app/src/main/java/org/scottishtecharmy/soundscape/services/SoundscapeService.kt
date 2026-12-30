package org.scottishtecharmy.soundscape.services

import android.Manifest
import android.annotation.SuppressLint
import android.app.ForegroundServiceStartNotAllowedException
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.content.res.Configuration
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.net.Uri
import android.os.Binder
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import android.os.SystemClock
import android.widget.Toast
import androidx.annotation.OptIn
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider.getUriForFile
import androidx.core.content.edit
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import androidx.preference.PreferenceManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.getString
import org.scottishtecharmy.soundscape.BuildConfig
import org.scottishtecharmy.soundscape.MainActivity
import org.scottishtecharmy.soundscape.R
import org.scottishtecharmy.soundscape.actions.SoundscapeActionExecutor
import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.audio.EARCON_APP_LAUNCH
import org.scottishtecharmy.soundscape.audio.EARCON_HUSH
import org.scottishtecharmy.soundscape.audio.BeaconPreviewController
import org.scottishtecharmy.soundscape.audio.CalloutController
import org.scottishtecharmy.soundscape.audio.NativeAudioEngine
import org.scottishtecharmy.soundscape.audio.TourButton
import org.scottishtecharmy.soundscape.bluetooth.AudioHeadsetBatteryMonitor
import org.scottishtecharmy.soundscape.database.local.MarkersAndRoutesDatabaseProvider
import org.scottishtecharmy.soundscape.database.local.model.MarkerEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.geoengine.GeoEngine
import org.scottishtecharmy.soundscape.geoengine.GeoEngineListener
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.StreetPreviewChoice
import org.scottishtecharmy.soundscape.geoengine.StreetPreviewEnabled
import org.scottishtecharmy.soundscape.geoengine.StreetPreviewState
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.callouts.CalloutVerbosity
import org.scottishtecharmy.soundscape.geoengine.callouts.cycleCalloutVerbosity
import org.scottishtecharmy.soundscape.geoengine.filters.TrackedCallout
import org.scottishtecharmy.soundscape.geoengine.headtracking.HeadTrackerAnnouncer
import org.scottishtecharmy.soundscape.geoengine.headtracking.text
import org.scottishtecharmy.soundscape.geoengine.utils.GpxRecorder
import org.scottishtecharmy.soundscape.locationprovider.AndroidStepProvider
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.AndroidGeocoder
import org.scottishtecharmy.soundscape.geoengine.utils.getCompassLabel
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.hasPlayServices
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.locationprovider.AndroidDirectionProvider
import org.scottishtecharmy.soundscape.locationprovider.AndroidLocationProvider
import org.scottishtecharmy.soundscape.locationprovider.DirectionProvider
import org.scottishtecharmy.soundscape.locationprovider.GooglePlayDirectionProvider
import org.scottishtecharmy.soundscape.locationprovider.GooglePlayLocationProvider
import org.scottishtecharmy.soundscape.locationprovider.GpxDrivenProvider
import org.scottishtecharmy.soundscape.locationprovider.LocationProvider
import org.scottishtecharmy.soundscape.locationprovider.SoundscapeLocation
import org.scottishtecharmy.soundscape.locationprovider.CompositeHeadTrackingProvider
import org.scottishtecharmy.soundscape.locationprovider.HeadHeading
import org.scottishtecharmy.soundscape.locationprovider.HeadTrackingProvider
import org.scottishtecharmy.soundscape.locationprovider.HeadTrackerState
import org.scottishtecharmy.soundscape.locationprovider.StaticLocationProvider
import org.scottishtecharmy.soundscape.locationprovider.bleimu.BleImuClient
import org.scottishtecharmy.soundscape.locationprovider.bleimu.BleImuHeadTrackingProvider
import org.scottishtecharmy.soundscape.locationprovider.bose.BoseFramesHeadTrackingProvider
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.network.PhotonSearchProvider
import org.scottishtecharmy.soundscape.network.UserAgentInterceptor
import org.scottishtecharmy.soundscape.network.createAndroidVectorTileClient
import org.scottishtecharmy.soundscape.preferences.AndroidPreferencesProvider
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.app_name
import org.scottishtecharmy.soundscape.resources.notification_text
import org.scottishtecharmy.soundscape.resources.preview_go_title
import org.scottishtecharmy.soundscape.resources.service_still_running
import org.scottishtecharmy.soundscape.resources.voice_cmd_markers_list
import org.scottishtecharmy.soundscape.resources.voice_cmd_routes_list
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.services.SoundscapeService.Companion.TICKER_PERIOD_SECONDS
import org.scottishtecharmy.soundscape.services.mediacontrol.AudioMenu
import org.scottishtecharmy.soundscape.services.mediacontrol.AudioMenuMediaControls
import org.scottishtecharmy.soundscape.services.mediacontrol.MediaControlTarget
import org.scottishtecharmy.soundscape.services.mediacontrol.MediaControllableService
import org.scottishtecharmy.soundscape.services.mediacontrol.OriginalMediaControls
import org.scottishtecharmy.soundscape.services.mediacontrol.SoundscapeDummyMediaPlayer
import org.scottishtecharmy.soundscape.services.mediacontrol.SoundscapeMediaSessionCallback
import org.scottishtecharmy.soundscape.utils.AnalyticsProvider
import org.scottishtecharmy.soundscape.utils.SharedAnalytics
import org.scottishtecharmy.soundscape.utils.NetworkUtils
import org.scottishtecharmy.soundscape.utils.getCurrentLocale
import java.io.File
import java.io.FileOutputStream
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

/**
 * Foreground service that provides location updates, device orientation updates, requests tiles,
 * data persistence with realmDB. It inherits from MediaSessionService so that we can receive
 * Media Transport button presses to act as a remote control whilst the phone is locked.
 */
class SoundscapeService : MediaSessionService(), GeoEngineListener, MediaControllableService {

    private val coroutineScope = CoroutineScope(Job())

    lateinit var locationProvider: LocationProvider
    lateinit var directionProvider: DirectionProvider
    lateinit var routePlayer: RoutePlayer

    // External head-tracker — currently a composite of WitMotion (WT9011DCL)
    // and Bose Frames AR. Null until providers are built.
    private var headTrackingProvider: HeadTrackingProvider? = null

    // Stable flow that mirrors the current provider's headHeadingFlow. Kept
    // separate so subscribers (HomeViewModel) survive provider rebuilds.
    private val _headHeadingFlow = MutableStateFlow<HeadHeading?>(null)
    override val headHeadingFlow: StateFlow<HeadHeading?> = _headHeadingFlow
    private var headHeadingForwarderJob: Job? = null

    // The same for the head tracker's status, device and battery. HeadTrackerAnnouncer speaks
    // its changes and Settings shows them.
    private val _headTrackerStateFlow = MutableStateFlow<HeadTrackerState?>(null)
    override val headTrackerStateFlow: StateFlow<HeadTrackerState?> = _headTrackerStateFlow

    // System broadcast-based battery monitor for paired Bluetooth headphones.
    private val headsetBatteryMonitor by lazy { AudioHeadsetBatteryMonitor(this) }
    override val headsetBatteryPercentFlow: StateFlow<Int?>
        get() = headsetBatteryMonitor.batteryPercentFlow

    // Listener instance is field-level so it can be unregistered cleanly in onDestroy.
    private val headTrackingPrefListener =
        SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == PreferenceKeys.HEAD_TRACKING_ENABLED || key == PreferenceKeys.ALPHA_FEATURES) {
                applyHeadTrackingEnabled()
            }
        }

    override val filteredLocationFlow: StateFlow<SoundscapeLocation?>
        get() = locationProvider.filteredLocationFlow

    override val locationFlow: StateFlow<SoundscapeLocation?>
        get() = locationProvider.locationFlow

    override val orientationFlow: StateFlow<org.scottishtecharmy.soundscape.locationprovider.DeviceDirection?>
        get() = directionProvider.orientationFlow

    override val currentRouteFlow: StateFlow<org.scottishtecharmy.soundscape.services.RoutePlayerState>
        get() = routePlayer.currentRouteFlow

    // secondary service
    private var timerJob: Job? = null

    // Wake lock — keeps CPU running while screen is off so audio callbacks continue
    private var wakeLock: PowerManager.WakeLock? = null

    // For the support log: when this instance was created, and why it was asked to stop - see
    // stopForegroundService and onDestroy. A destroy with no reason is one we didn't ask for.
    private val createdAtMillis = SystemClock.elapsedRealtime()
    private var stopReason: String? = null

    // Audio engine
    var audioEngine = NativeAudioEngine(this)
    private var audioBeacon: Long = 0
    // Guards audioBeacon, so that two beacon swaps on different threads (e.g. quick
    // next/previous presses) can't both destroy the same beacon, or both create one and leak it.
    private val beaconLock = Any()

    // Audio menu (navigated via media buttons when no route is active)
    var audioMenu: AudioMenu? = null

    /**
     * Entry point for assistant commands, shared with iOS's Siri App Intents. Nullable
     * like [audioMenu] because both are built when the service starts, and a command
     * can arrive before that.
     */
    var actions: SoundscapeActionExecutor? = null

    /** True while the user is actively navigating the audio menu. Suppresses auto callouts. */
    override var menuActive: Boolean = false

    override fun getStreetPreviewChoices(): List<StreetPreviewChoice> =
        streetPreviewFlow.value.choices

    override fun getStreetPreviewBestChoice(): StreetPreviewChoice? =
        streetPreviewFlow.value.bestChoice

    // Audio focus
    private lateinit var audioManager: AudioManager
    private var audioFocusRequest: AudioFocusRequest? = null

    var audioFocusGained: Boolean = false
    var duckingAllowed: Boolean = false

    private val focusChangeListener = AudioManager.OnAudioFocusChangeListener { focusChange ->
        when (focusChange) {
            AudioManager.AUDIOFOCUS_GAIN -> {
                logger.d { "AUDIOFOCUS_GAIN: Focus gained." }
                audioFocusGained = true
                duckingAllowed = false
            }

            AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK -> {
                logger.d { "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK: Focus gained." }
                audioFocusGained = true
                duckingAllowed = false
            }

            AudioManager.AUDIOFOCUS_LOSS -> {
                logger.d { "AUDIOFOCUS_LOSS: Focus lost permanently" }
                abandonAudioFocus()
            }

            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> {
                // Temporarily lost focus. Pause playback.
                logger.d { "AUDIOFOCUS_LOSS_TRANSIENT: Focus lost temporarily" }
                audioFocusGained = false
                duckingAllowed = false
            }

            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> {
                // Temporarily lost focus, but you can duck (lower volume).
                logger.d { "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK: Ducking allowed" }

                audioFocusGained = false
                duckingAllowed = true
            }
        }
    }

    // Geo engine
    private var geoEngine = GeoEngine()
    lateinit var localizedContext: Context
    private var gpxRecorder: GpxRecorder? = null
    private val stepProvider by lazy { AndroidStepProvider(application) }
    private lateinit var networkUtils: NetworkUtils

    private fun startGeoEngine(streetPreviewEnabled: Boolean) {
        val preferencesProvider = AndroidPreferencesProvider(sharedPreferences)

        val extractPath = sharedPreferences.getString(
            MainActivity.SELECTED_STORAGE_KEY,
            MainActivity.SELECTED_STORAGE_DEFAULT
        ) ?: MainActivity.SELECTED_STORAGE_DEFAULT
        val offlineExtractPath = extractPath + "/" + android.os.Environment.DIRECTORY_DOWNLOADS

        networkUtils = NetworkUtils(application)

        val tileClient = createAndroidVectorTileClient(
            baseUrl = BuildConfig.TILE_PROVIDER_URL,
            cacheDir = application.cacheDir,
            userAgent = UserAgentInterceptor.USER_AGENT,
            hasNetwork = { networkUtils.hasNetwork() },
        )

        val platformGeocoder = if (AndroidGeocoder.enabled) AndroidGeocoder(application) else null
        val routeDao = MarkersAndRoutesDatabaseProvider.getInstance(applicationContext).routeDao()

        gpxRecorder = GpxRecorder().apply {
            headTracking = {
                // Only read once a second, with each recorded fix
                val includeInput = PreferenceManager.getDefaultSharedPreferences(this@SoundscapeService)
                    .getBoolean(
                        PreferenceKeys.RECORD_HEAD_TRACKER_INPUT,
                        PreferenceDefaults.RECORD_HEAD_TRACKER_INPUT,
                    )
                headTrackingProvider?.takeDebugSnapshot(includeInput)
            }
            steps = { stepProvider.snapshot() }
        }
        geoEngine.locationRecorder = gpxRecorder
        geoEngine.stepProvider = stepProvider

        geoEngine.start(
            newLocationProvider = locationProvider,
            newDirectionProvider = directionProvider,
            listener = this,
            localizedStrings = ComposeLocalizedStrings(),
            preferencesProvider = preferencesProvider,
            analytics = AnalyticsProvider.getInstance(),
            tileClient = tileClient,
            routeDao = routeDao,
            offlineExtractPath = offlineExtractPath,
            // Validated rather than just connected: this only chooses between Photon and the
            // offline geocoder, and on a network that can't reach the internet Photon would
            // just wait for its timeout. The tile client above keeps the plain check.
            hasNetwork = { networkUtils.hasValidatedInternet() },
            photonSearch = PhotonSearchProvider,
            platformGeocoder = platformGeocoder,
            streetPreviewEnabled = streetPreviewEnabled,
        )

        rebuildHeadTrackingProvider()
    }

    /**
     * Replace [headTrackingProvider] with a fresh instance bound to the current
     * location/direction providers. Called whenever those providers are rebuilt
     * (initial start or street-preview toggle). Honours the HEAD_TRACKING_ENABLED
     * preference — only starts streaming if the user has it on.
     */
    private fun rebuildHeadTrackingProvider() {
        headTrackingProvider?.destroy()
        headHeadingForwarderJob?.cancel()
        val provider = CompositeHeadTrackingProvider(
            listOf(
                BleImuHeadTrackingProvider(
                    directionProvider,
                    locationProvider,
                    // Remembers the sensor so it can be found again with the screen off
                    BleImuClient(
                        knownAddress = {
                            PreferenceManager.getDefaultSharedPreferences(this)
                                .getString(PreferenceKeys.WITMOTION_ADDRESS, "")
                                ?.takeIf { it.isNotEmpty() }
                        },
                        onConnectedAddress = { address ->
                            PreferenceManager.getDefaultSharedPreferences(this)
                                .edit { putString(PreferenceKeys.WITMOTION_ADDRESS, address) }
                        },
                    ),
                ),
                BoseFramesHeadTrackingProvider(directionProvider, locationProvider),
            ),
        )
        headTrackingProvider = provider
        geoEngine.setHeadTrackingProvider(provider)
        headHeadingForwarderJob = coroutineScope.launch {
            launch { provider.headHeadingFlow.collect { _headHeadingFlow.value = it } }
            provider.stateFlow.collect { _headTrackerStateFlow.value = it }
        }
        applyHeadTrackingEnabled()
    }

    /**
     * Head tracking is an alpha feature on Android: turning the alpha features off hides its
     * switch, so it must stop it too rather than leave it running with no way to turn it off.
     *
     * Reads the preferences directly rather than through [sharedPreferences], because
     * [startAsForegroundService] needs it at the top of onCreate(), before that is set.
     */
    private fun headTrackingEnabled(): Boolean {
        val preferences = PreferenceManager.getDefaultSharedPreferences(this)
        return preferences.getBoolean(
            PreferenceKeys.ALPHA_FEATURES,
            PreferenceDefaults.ALPHA_FEATURES,
        ) && preferences.getBoolean(
            PreferenceKeys.HEAD_TRACKING_ENABLED,
            PreferenceDefaults.HEAD_TRACKING_ENABLED,
        )
    }

    /**
     * The foreground service types to start with. connectedDevice covers the head tracker's BLE
     * connection, but from Android 14 startForeground() throws a SecurityException for it unless
     * BLUETOOTH_CONNECT is granted, so it is only asked for once head tracking can actually run.
     * Everyone else starts with exactly location|mediaPlayback.
     */
    private fun wantedForegroundServiceType(): Int {
        var serviceType = ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION or
            ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
        if (headTrackingEnabled() && hasBluetoothPermissions()) {
            serviceType = serviceType or ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE
        }
        return serviceType
    }

    /**
     * Calls startForeground() again if head tracking has changed whether connectedDevice is
     * wanted. Only once in the foreground: before that, onCreate()'s own startForeground()
     * picks the right types.
     */
    private fun updateForegroundServiceType() {
        if (running && wantedForegroundServiceType() != foregroundServiceType) {
            startAsForegroundService()
        }
    }

    fun applyHeadTrackingEnabled() {
        val enabled = headTrackingEnabled()
        val provider = headTrackingProvider ?: return
        if (enabled) {
            // Add connectedDevice before connecting, so the connection is covered from the start
            updateForegroundServiceType()
            // If permissions are missing the start is deferred — MainActivity
            // requests them and re-applies the preference once granted.
            if (hasBluetoothPermissions()) provider.start()
        } else {
            provider.stop()
            updateForegroundServiceType()
        }
    }

    private fun hasBluetoothPermissions(): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return true
        val scan = ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_SCAN)
        val connect = ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT)
        return scan == PackageManager.PERMISSION_GRANTED &&
            connect == PackageManager.PERMISSION_GRANTED
    }

    // Flow to return beacon location
    private val _beaconFlow = MutableStateFlow(BeaconState())
    override val beaconFlow: StateFlow<BeaconState> = _beaconFlow

    // Flow to return street preview mode
    private val _streetPreviewFlow = MutableStateFlow(StreetPreviewState(StreetPreviewEnabled.OFF))
    override val streetPreviewFlow: StateFlow<StreetPreviewState> = _streetPreviewFlow

    // Flow to return nearby places
    private val _gridStateFlow = MutableStateFlow<GridState?>(null)
    override val gridStateFlow: StateFlow<GridState?> = _gridStateFlow

    // Media control button code
    private var mediaSession: MediaSession? = null

    private var mediaControlsTarget: MediaControlTarget = OriginalMediaControls(this)
    private val mediaPlayer = SoundscapeDummyMediaPlayer { activeMediaControlsTarget() }

    var running: Boolean = false

    // The types the service is in the foreground with, see updateForegroundServiceType()
    private var foregroundServiceType = 0
    var started: Boolean = false

    /**
     * True while sleep mode's wake on leave is waiting for the user to move off. The service runs
     * in the foreground only so that the app keeps receiving locations with the phone locked,
     * and so that waking is a call into it rather than a foreground service start from the
     * background, which Android 12+ refuses. The geo engine isn't started until [wakeFromSnooze].
     */
    var snoozing: Boolean = false
        private set

    private var binder: SoundscapeBinder? = null

    @SuppressLint("MissingSuperCall")
    override fun onBind(intent: Intent?): IBinder {
        // Create binder if we don't have one already
        return binder ?: SoundscapeBinder(this@SoundscapeService).also { binder = it }
    }

    override fun setStreetPreviewMode(on: Boolean, location: LngLatAlt?) {
        directionProvider.destroy()
        locationProvider.destroy()
        geoEngine.stop()
        if (on) {
            // Use static location, but phone's direction
            if (location != null) {
                locationProvider = StaticLocationProvider(location)
                directionProvider = if (hasPlayServices(this))
                    GooglePlayDirectionProvider(this)
                else
                    AndroidDirectionProvider(this)
            }
        } else {
            // Switch back to phone's location and direction
            if (hasPlayServices(this)) {
                locationProvider = GooglePlayLocationProvider(this)
                directionProvider = GooglePlayDirectionProvider(this)
            } else {
                locationProvider = AndroidLocationProvider(this)
                directionProvider = AndroidDirectionProvider(this)
            }
        }

        // Set the StreetPreview state prior to starting the location provider. Otherwise there's a
        // race in the tileGridUpdated callback.
        _streetPreviewFlow.value =
            StreetPreviewState(if (on) StreetPreviewEnabled.INITIALIZING else StreetPreviewEnabled.OFF)

        startProviders()
        startGeoEngine(on)
    }

    private fun startProviders() {
        when (val lp = locationProvider) {
            is GooglePlayLocationProvider -> lp.start()
            is AndroidLocationProvider -> lp.start()
            is StaticLocationProvider -> lp.start()
        }
        when (val dp = directionProvider) {
            is GooglePlayDirectionProvider -> dp.start()
            is AndroidDirectionProvider -> dp.start()
        }
    }

    override fun tileGridUpdated() {
        if (_streetPreviewFlow.value.enabled == StreetPreviewEnabled.INITIALIZING) {
            val choices = geoEngine.streetPreviewGo()
            _streetPreviewFlow.value = StreetPreviewState(
                StreetPreviewEnabled.ON,
                choices
            )
            geoEngine.recomputeStreetPreviewBestChoice()
        }
        _gridStateFlow.value = geoEngine.gridState
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? =
        mediaSession

    /**
     * Media3's default implementation posts its own media notification and, every time the
     * notification is refreshed, calls Context.startForegroundService() on this service followed
     * by startForeground() with only the mediaPlayback type (or stopForeground() when it decides
     * playback has stopped). Those calls are posted asynchronously, so one that lands after
     * stopSelf() re-creates the service record with a pending "must call startForeground()", and
     * the system then kills the app with a RemoteServiceException as soon as that record is
     * stopped again (e.g. stopWithTask on exit). We own the foreground state and the notification
     * ourselves, so Media3 must not touch either.
     */
    override fun onUpdateNotification(session: MediaSession, startInForegroundRequired: Boolean) {
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Every Context.startForegroundService() has to be answered with startForeground(), not
        // just the one that created the service: if a later one arrives while we aren't in the
        // foreground and goes unanswered, the system ANRs us after the grace period, or crashes
        // us if the service is stopped first. Normally this was already done at the top of
        // onCreate(), in which case this simply re-asserts it.
        if (startAsForegroundService() && !running) {
            // Reminds the user every hour that the Soundscape service is still running in the background
            startServiceStillRunningTicker()
            running = true
        }

        if (intent?.action == ACTION_SNOOZE && !started) {
            snoozing = true
        }
        if (intent?.getBooleanExtra(EXTRA_RESUME_SLEEP_PLAYBACK, false) == true) {
            resumeSleepPlayback = true
        }
        if (!started && !snoozing) {
            startEngine()
        }

        return super.onStartCommand(intent, flags, startId)
    }

    private fun startEngine() {
        AnalyticsProvider.getInstance().crashLogNotes("Start geo-engine")
        startProviders()
        val configLocale = getCurrentLocale()
        val configuration = Configuration(applicationContext.resources.configuration)
        configuration.setLocale(configLocale)
        localizedContext = applicationContext.createConfigurationContext(configuration)
        // The original app's launch earcon, on every start and every wake from sleep. Played
        // before the geo engine starts so that it comes ahead of the first callout.
        if (requestAudioFocus()) audioEngine.createEarcon(EARCON_APP_LAUNCH, AudioType.STANDARD)
        startGeoEngine(false)
        started = true

        // Resume whatever route/beacon was playing when sleep mode last stopped this service -
        // but only when this start is the user waking it. Any other start, such as launching
        // the app after it was killed while asleep, forgets it instead: resuming a beacon from
        // a sleep long past would guide the user towards somewhere they may have left days ago.
        if (resumeSleepPlayback) {
            restoreSleepPlaybackState()
        } else {
            sharedPreferences.edit { putBoolean(SLEEP_RESUME_ACTIVE_KEY, false) }
        }
    }

    // Set when the service is started, or woken from snoozing, to wake from sleep mode
    private var resumeSleepPlayback = false

    /** Ends wake on leave's snooze, starting the geo engine as a fresh service start would. */
    fun wakeFromSnooze() {
        logger.d { "wakeFromSnooze" }
        snoozing = false
        resumeSleepPlayback = true
        if (!started) startEngine()
    }

    /**
     * Stops a snoozing service when the user turns wake on leave off, going back to plain sleep.
     * Unlike [stopForegroundService] this doesn't save the playback state: sleep already did,
     * and nothing has played since, so saving again would forget what to resume.
     */
    fun stopSnooze() {
        logger.d { "stopSnooze" }
        if (!snoozing) return
        if (stopReason == null) stopReason = "wake on leave turned off while snoozing"
        abandonAudioFocus()
        stopSelf()
    }

    // Media buttons do nothing while snoozing, as they did when sleep stopped the service
    // outright: the targets act on the geo engine, which isn't running.
    private fun activeMediaControlsTarget(): MediaControlTarget =
        if (snoozing) SnoozingMediaControls else mediaControlsTarget

    private object SnoozingMediaControls : MediaControlTarget {
        override fun onPlayPause() = false
        override fun onNext() = false
        override fun onPrevious() = false
    }

    lateinit var sharedPreferences: SharedPreferences

    @OptIn(UnstableApi::class)
    // WakelockTimeout: the lock is held for the service's whole session lifetime (a walking
    // session can run for hours) and is released in onDestroy(); a timeout would need renewal
    // logic that risks an audio dropout if it's ever missed.
    @Suppress("WakelockTimeout")
    override fun onCreate() {
        super.onCreate()
        logger.d { "onCreate $running" }
        runningInstance = this

        if (!running) {

            // Promote to a foreground service as the very first thing we do, before any of the
            // slower initialization below (native audio engine, Realm DB, MediaSession). The
            // system starts its "must call startForeground() in time" timer from the client's
            // Context.startForegroundService() call, and onCreate() always runs before
            // onStartCommand() - so if startForeground() is deferred until onStartCommand(), any
            // slowness here can eat the whole grace period and trigger a
            // ForegroundServiceDidNotStartInTimeException.
            if (startAsForegroundService()) {
                // Reminds the user every hour that the Soundscape service is still running in the background
                startServiceStillRunningTicker()
                running = true
            }

            // Hold a partial wake lock for the service lifetime so the CPU stays awake when the
            // screen is off and the Oboe audio callback keeps firing.
            wakeLock = (getSystemService(POWER_SERVICE) as PowerManager)
                .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "Soundscape::AudioWakeLock")
                .also { it.acquire() }

            // Initialize the audio engine
            audioEngine.initialize(applicationContext)

            audioManager = getSystemService(AUDIO_SERVICE) as AudioManager
            audioMenu = AudioMenu(
                this,
                MarkersAndRoutesDatabaseProvider.getInstance(applicationContext).routeDao(),
                AnalyticsProvider.getInstance()
            )
            routePlayer = RoutePlayer(
                this,
                MarkersAndRoutesDatabaseProvider.getInstance(applicationContext).routeDao(),
                AnalyticsProvider.getInstance()
            )
            actions = SoundscapeActionExecutor(
                this,
                MarkersAndRoutesDatabaseProvider.getInstance(applicationContext).routeDao()
            )

            if (true) {
                // Normal app behaviour using the phone location and direction providers
                if (hasPlayServices(this)) {
                    locationProvider = GooglePlayLocationProvider(this)
                    directionProvider = GooglePlayDirectionProvider(this)
                } else {
                    locationProvider = AndroidLocationProvider(this)
                    directionProvider = AndroidDirectionProvider(this)
                }
            } else {
                // This is used to replay a recorded GPX file to see how the complete app behaves.
                // Enabled by developers only and currently hard coded to a specific asset.
                val gpxProvider = GpxDrivenProvider()
                gpxProvider.start(this)
                locationProvider = gpxProvider.locationProvider
                directionProvider = gpxProvider.directionProvider
            }
            // create new RealmDB or open existing
            startRealms(applicationContext)

            headsetBatteryMonitor.start()

            // Speak head tracker connections, calibration, disconnections and low battery
            HeadTrackerAnnouncer(_headTrackerStateFlow, { announcement ->
                speak2dText(announcement.text())
            }).launchIn(coroutineScope)

            // Update the media controls mode
            sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this)
            sharedPreferences.registerOnSharedPreferenceChangeListener(headTrackingPrefListener)
            val mode = sharedPreferences.getString(
                PreferenceKeys.MEDIA_CONTROLS_MODE,
                PreferenceDefaults.MEDIA_CONTROLS_MODE
            ) ?: PreferenceDefaults.MEDIA_CONTROLS_MODE
            updateMediaControls(mode)

            mediaSession = MediaSession.Builder(this, mediaPlayer)
                .setId("org.scottishtecharmy.soundscape")
                .setCallback(SoundscapeMediaSessionCallback { activeMediaControlsTarget() })
                .build()
        }
    }

    fun updateMediaControls(target: String) {
        mediaControlsTarget = when (target) {
            "AudioMenu" -> AudioMenuMediaControls(audioMenu)
            "Original" -> OriginalMediaControls(this)
            else -> OriginalMediaControls(this)
        }
    }

    /**
     * The user swiped Soundscape away from recents, or something removed the task for them (a
     * task cleaner, an OEM battery manager). The service stops with the app, as it always has,
     * but here rather than through android:stopWithTask, which stops it without calling this -
     * leaving a support log that can't tell a removed task from the system killing the service.
     */
    override fun onTaskRemoved(rootIntent: Intent?) {
        logger.i { "onTaskRemoved: the app's task was removed (swiped from recents or a task cleaner)" }
        stopForegroundService(reason = "task removed")
    }

    override fun onDestroy() {
        val ranForSeconds = (SystemClock.elapsedRealtime() - createdAtMillis) / 1000
        logger.i {
            "onDestroy after ${ranForSeconds / 60}m ${ranForSeconds % 60}s: " +
                (stopReason ?: "no stop was requested, so the system stopped the service")
        }
        // Guarded in case a replacement instance has already registered itself.
        if (runningInstance === this) runningInstance = null
        suppressionJob?.cancel()

        // If _mediaSession is not null, run the following block
        mediaSession?.run {
            // Release the player
            player.release()
            // Release the MediaSession instance
            release()
            // Set _mediaSession to null
            mediaSession = null
        }
        super.onDestroy()

        audioMenu?.destroy()
        synchronized(beaconLock) {
            audioEngine.destroyBeacon(audioBeacon)
            audioBeacon = 0
        }
        audioEngine.destroy()

        headsetBatteryMonitor.stop()
        stepProvider.stop()
        headHeadingForwarderJob?.cancel()
        headHeadingForwarderJob = null
        headTrackingProvider?.destroy()
        headTrackingProvider = null
        _headHeadingFlow.value = null
        _headTrackerStateFlow.value = null
        if (::sharedPreferences.isInitialized) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(headTrackingPrefListener)
        }
        locationProvider.destroy()
        directionProvider.destroy()
        started = false

        abandonAudioFocus()

        timerJob?.cancel()
        geoEngine.stop()

        coroutineScope.coroutineContext.cancelChildren()

        wakeLock?.let { if (it.isHeld) it.release() }
        wakeLock = null

        // Clear service reference in binder so that it can be garbage collected
        binder?.reset()
    }

    /**
     * Promotes the service to a foreground service, showing a notification to the user.
     *
     * This needs to be called within 10 seconds of starting the service or the system will throw an exception.
     */
    private fun startAsForegroundService(): Boolean {

        val analytics = AnalyticsProvider.getInstance()
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                // Code to simulate startForeground failing
                if (startForegroundShouldFail) {
                    startForegroundShouldFail = false
                    throw ForegroundServiceStartNotAllowedException("Simulated startForeground failure")
                }
            }

            val serviceType = wantedForegroundServiceType()
            ServiceCompat.startForeground(
                this,
                NOTIFICATION_ID,
                getNotification(),
                serviceType
            )
            foregroundServiceType = serviceType
        } catch (e: Exception) {
            if (running) {
                // We were only re-asserting a foreground state we already hold (see
                // onStartCommand()), e.g. from the background where the system refuses it. The
                // service is still running in the foreground, so don't report a failed start.
                logger.w(e) { "startForeground re-assert refused" }
                analytics.crashLogNotes("startForeground re-assert refused: $e")
                return false
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                && e is ForegroundServiceStartNotAllowedException
            ) {
                analytics.crashLogNotes("ForegroundServiceStartNotAllowedException caught")
                analytics.logEvent("startAsForegroundServiceError", null)
                AnalyticsProvider.getInstance().crashSetCustomKey("Service start success", "false")
                return false
            }
            // Any other failure (e.g. building or posting the notification) means the service did
            // not actually reach the foreground. Previously this was swallowed and the method went
            // on to report success, leaving `running = true` for a service that never started.
            logger.e(e) { "startAsForegroundService failed" }
            analytics.crashLogNotes("startAsForegroundService failed: $e")
            analytics.logEvent("startAsForegroundServiceError", null)
            analytics.crashSetCustomKey("Service start success", "false")
            return false
        }
        analytics.crashSetCustomKey("Service start success", "true")
        return true
    }

    /**
     * Stops the foreground service and removes the notification.
     * Can be called from inside or outside the service.
     * @param forSleep If true, the current route/beacon playback state is persisted so it can be
     * automatically resumed when the service is next started (used by sleep mode).
     */
    fun stopForegroundService(forSleep: Boolean = false, reason: String = "stop requested") {
        logger.i { "stopForegroundService: $reason" }
        // The first reason given is the real one: exiting the app removes its task as well
        if (stopReason == null) stopReason = reason
        if (forSleep) {
            saveSleepPlaybackState()
        }
        destroyBeacon()
        abandonAudioFocus()
        stopSelf()
    }

    /**
     * Persists whatever route/beacon RoutePlayer is currently playing so that
     * [restoreSleepPlaybackState] can restart it after the service is recreated on waking from
     * sleep mode.
     */
    private fun saveSleepPlaybackState() {
        val state = routePlayer.currentRouteFlow.value
        val routeData = state.routeData
        sharedPreferences.edit {
            if (routeData == null) {
                putBoolean(SLEEP_RESUME_ACTIVE_KEY, false)
            } else if (routeData.route.routeId != 0L) {
                // A route from the markers/routes database.
                putBoolean(SLEEP_RESUME_ACTIVE_KEY, true)
                putLong(SLEEP_RESUME_ROUTE_ID_KEY, routeData.route.routeId)
                putBoolean(SLEEP_RESUME_REVERSE_KEY, state.reverse)
                putInt(SLEEP_RESUME_WAYPOINT_KEY, state.currentWaypoint)
            } else {
                // An ad-hoc beacon (RoutePlayer.startBeacon), identified by routeId 0.
                val marker = routeData.markers.firstOrNull()
                if (marker == null) {
                    putBoolean(SLEEP_RESUME_ACTIVE_KEY, false)
                } else {
                    putBoolean(SLEEP_RESUME_ACTIVE_KEY, true)
                    putLong(SLEEP_RESUME_ROUTE_ID_KEY, 0L)
                    putString(SLEEP_RESUME_BEACON_NAME_KEY, marker.name)
                    putString(SLEEP_RESUME_BEACON_LAT_KEY, marker.latitude.toString())
                    putString(SLEEP_RESUME_BEACON_LON_KEY, marker.longitude.toString())
                }
            }
        }
    }

    /**
     * Restarts route/beacon playback saved by [saveSleepPlaybackState], if any. Called once when
     * a fresh service instance woken from sleep mode starts its geo engine - so not while it is
     * snoozing for wake on leave, nor on a start that isn't a wake (see [startEngine]). The saved
     * state is consumed (cleared) so it's only ever applied once.
     */
    private fun restoreSleepPlaybackState() {
        if (!sharedPreferences.getBoolean(SLEEP_RESUME_ACTIVE_KEY, false)) return
        sharedPreferences.edit { putBoolean(SLEEP_RESUME_ACTIVE_KEY, false) }

        val routeId = sharedPreferences.getLong(SLEEP_RESUME_ROUTE_ID_KEY, 0L)
        if (routeId != 0L) {
            val reverse = sharedPreferences.getBoolean(SLEEP_RESUME_REVERSE_KEY, false)
            val waypoint = sharedPreferences.getInt(SLEEP_RESUME_WAYPOINT_KEY, 0)
            routePlayer.startRoute(routeId, reverse, waypoint)
        } else {
            val name = sharedPreferences.getString(SLEEP_RESUME_BEACON_NAME_KEY, null)
            val lat = sharedPreferences.getString(SLEEP_RESUME_BEACON_LAT_KEY, null)?.toDoubleOrNull()
            val lon = sharedPreferences.getString(SLEEP_RESUME_BEACON_LON_KEY, null)?.toDoubleOrNull()
            if (name != null && lat != null && lon != null) {
                routePlayer.startBeacon(LngLatAlt(lon, lat), name)
            }
        }
    }

    /**
     * Starts a ticker that shows a toast every [TICKER_PERIOD_SECONDS] seconds to indicate that the service is still running.
     */
    private fun startServiceStillRunningTicker() {
        timerJob?.cancel()
        timerJob = coroutineScope.launch {
            tickerFlow()
                .collectLatest {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@SoundscapeService,
                            getString(Res.string.service_still_running),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
    }

    private fun tickerFlow(
        period: Duration = TICKER_PERIOD_SECONDS,
        initialDelay: Duration = TICKER_PERIOD_SECONDS
    ) = flow {
        while (true) {
            delay(initialDelay)
            emit(Unit)
            delay(period)
        }
    }

    private fun getNotification(): Notification {
        createServiceNotificationChannel()

        val notifyIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val notifyPendingIntent = PendingIntent.getActivity(
            this, 0, notifyIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(kotlinx.coroutines.runBlocking { getString(Res.string.app_name) })
            .setContentText(kotlinx.coroutines.runBlocking { getString(Res.string.notification_text) })
            // Use a rasterized (PNG) small icon rather than the vector drawable: some OEM System
            // UIs (e.g. Kapsys SmartVision3) fail to inflate vector notification icons, which makes
            // the system reject the foreground-service notification and kill us with a
            // RemoteServiceException.
            .setSmallIcon(R.drawable.ic_notification)
            .setOngoing(true)
            // startForeground() is re-asserted on every onStartCommand(); don't re-alert each time
            .setOnlyAlertOnce(true)
            .setContentIntent(notifyPendingIntent)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // Without this, the notification doesn't appear for 10 seconds, we want it to appear
            // immediately.
            builder.setForegroundServiceBehavior(Notification.FOREGROUND_SERVICE_IMMEDIATE)
        }

        return builder.build()
    }

    private fun createServiceNotificationChannel() {
        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel(
            CHANNEL_ID,
            NOTIFICATION_CHANNEL_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        )
        notificationManager.createNotificationChannel(channel)
    }

    private fun startRealms(context: Context) {
        MarkersAndRoutesDatabaseProvider.getInstance(context)
    }

    /*    fun deleteRealm(){
            // need this to clean up my mess while I work on the db schema, etc.
            val config = io.realm.kotlin.RealmConfiguration.create(setOf(TileData::class))
            // Delete the realm
            Realm.deleteRealm(config)
        }*/

    override fun createBeacon(location: LngLatAlt?, headingOnly: Boolean) {
        if (location == null) return

        requestAudioFocus()
        synchronized(beaconLock) {
            val oldBeacon = audioBeacon
            audioBeacon = audioEngine.createBeacon(location, headingOnly)
            if (oldBeacon != 0L) {
                audioEngine.destroyBeacon(oldBeacon)
            }
        }
        // Report any change in beacon back to application
        _beaconFlow.value = _beaconFlow.value.copy(location = location)
        geoEngine.updateBeaconLocation(location)
    }

    override fun destroyBeacon() {
        synchronized(beaconLock) {
            if (audioBeacon != 0L) {
                audioEngine.destroyBeacon(audioBeacon)
                audioBeacon = 0L
            }
        }
        // Report any change in beacon back to application
        _beaconFlow.value = _beaconFlow.value.copy(location = null)
        geoEngine.updateBeaconLocation(null)
    }

    // Beacon style preview — implementation lives in shared
    // BeaconPreviewController so iOS and Android stay in lockstep.
    private val beaconPreviewController by lazy {
        BeaconPreviewController(audioEngine, this, AndroidPreferencesProvider(sharedPreferences))
    }

    fun startBeaconPreview(beaconType: String) =
        beaconPreviewController.start(beaconType)

    fun updateBeaconPreviewType(beaconType: String) =
        beaconPreviewController.update(beaconType)

    fun stopBeaconPreview(commit: Boolean, chosenBeaconType: String?) =
        beaconPreviewController.stop(commit, chosenBeaconType)

    // Callout buttons and user-initiated-TTS-interrupt behaviour — implementation
    // lives in shared CalloutController so iOS and Android stay in lockstep.
    private val calloutController by lazy {
        CalloutController(audioEngine, geoEngine, this, coroutineScope)
    }

    override val activeCalloutFlow: StateFlow<TourButton?>
        get() = calloutController.activeCalloutFlow

    override fun myLocation() = calloutController.myLocation()

    override fun whatsAroundMe() = calloutController.whatsAroundMe()

    override fun aheadOfMe() = calloutController.aheadOfMe()

    override fun nearbyMarkers() = calloutController.nearbyMarkers()

    override fun calloutBeacon() = calloutController.calloutBeacon()

    override fun beaconMoreInfo() =
        calloutController.beaconMoreInfo(routePlayer.currentWaypointName())

    override fun cancelCallout() = calloutController.cancel()

    override suspend fun searchResult(query: String): List<LocationDescription>? {
        return geoEngine.searchResult(query)
    }

    override fun searchIsOfflineWithoutMaps(): Boolean = geoEngine.searchIsOfflineWithoutMaps()

    override fun getLocationDescription(location: LngLatAlt): LocationDescription {
        return geoEngine.getLocationDescription(location)
    }

    override suspend fun getOfflineAddress(location: LngLatAlt): LocationDescription? {
        return geoEngine.getOfflineAddress(location)
    }

    override fun startBeacon(location: LngLatAlt, name: String) {
        // RoutePlayer.startBeacon() makes blocking audio engine calls (WAV decode, native
        // lock), so it's dispatched off the caller's thread to avoid blocking the main thread
        // when called directly from a UI click handler.
        coroutineScope.launch {
            routePlayer.startBeacon(location, name)
        }
    }

    override fun routeStartById(routeId: Long) {
        routePlayer.startRoute(routeId)
    }

    override fun routeStartReverse(routeId: Long) {
        routePlayer.startRoute(routeId, reverse = true)
    }

    override fun routeStop() {
        routePlayer.stopRoute()
    }

    override fun routeSkipPrevious(): Boolean {
        return routePlayer.moveToPrevious(true)
    }

    override fun routeSkipNext(): Boolean {
        return routePlayer.moveToNext(true)
    }

    override fun routeMute(): Boolean {
        // Both calls below can block on the audio engine's native lock, so run them off the
        // caller's thread. No caller uses the return value for anything beyond an immediate,
        // best-effort indication of whether a mute toggle was triggered.
        val wasPlaying = routePlayer.isPlaying()
        coroutineScope.launch {
            if (wasPlaying) {
                // Silence any current text-to-speech output
                audioEngine.clearTextToSpeechQueue()

                // Toggle the beacon mute
                val muteState = audioEngine.toggleBeaconMute()
                SharedAnalytics.logEvent(
                    "routePlayback",
                    mapOf("action" to if (muteState) "mute" else "unmute")
                )
                // Update the beacon flow with the new mute state
                _beaconFlow.update { it.copy(muteState = muteState) }
                if (muteState) {
                    audioEngine.createEarcon(EARCON_HUSH, AudioType.STANDARD)
                } else {
                    // Without audio focus the engine plays the beacon at volume 0, and after a
                    // permanent focus loss nothing asks for it again until something speaks or a
                    // beacon is created. Unmuting is the user asking to hear the beacon, so ask.
                    requestAudioFocus()
                }
            }
        }
        return wasPlaying
    }

    override fun unmuteBeacon() {
        audioEngine.setBeaconMute(false)
        _beaconFlow.update { it.copy(muteState = false) }
    }

    /**
     * isAudioEngineBusy returns true if there is more than one entry in the
     * audio engine queue. The queue consists of earcons and text-to-speech.
     */
    override fun isAudioEngineBusy(): Boolean {
        val depth = audioEngine.getQueueDepth()
        //logger.d { "Queue depth: $depth" }
        return (depth > 0)
    }

    override fun speakText(
        text: String,
        type: AudioType,
        latitude: Double,
        longitude: Double,
        heading: Double
    ) {

        if (!requestAudioFocus()) {
            logger.w { "speakText: Could not get audio focus." }
            return
        }
        logger.d { "speakText $text" }
        audioEngine.createTextToSpeech(text, type, latitude, longitude, heading)
    }

    override fun clearTextToSpeechQueue() {
        audioEngine.clearTextToSpeechQueue()
    }

    override fun speak2dText(text: String, clearQueue: Boolean, earcon: String?) {
        if (!requestAudioFocus()) {
            logger.w { "speak2dText: Could not get audio focus." }
            return
        }
        logger.d { "speak2dText $text" }
        if (clearQueue)
            audioEngine.clearTextToSpeechQueue()
        if (earcon != null) {
            audioEngine.createEarcon(earcon, AudioType.STANDARD)
        }
        if (text.isNotEmpty())
            audioEngine.createTextToSpeech(text, AudioType.STANDARD)
    }

    /**
     * Speaks [text] to show that the audio works, or returns false if it can't: during a phone call,
     * or without a working speech engine. Blocks for up to two seconds while the engine starts.
     */
    fun speakTestMessage(text: String): Boolean {
        if (!requestAudioFocus()) return false
        audioEngine.clearTextToSpeechQueue()
        return audioEngine.createTextToSpeech(text, AudioType.STANDARD) != 0L
    }

    override fun updateAudioEngineGeometry(
        userGeometry: UserGeometry
    ) {
        // Send the update to the audio engine. This affects the direction and sound
        // of the audio beacon.
        calloutController.updateGeometry(userGeometry)
        audioEngine.updateGeometry(
            userGeometry.location.latitude,
            userGeometry.location.longitude,
            userGeometry.presentationHeading(),
            audioFocusGained,
            duckingAllowed,
            15.0
        )
    }

    override fun speakCallout(callout: TrackedCallout?, addModeEarcon: Boolean): Long =
        calloutController.speakCallout(callout, addModeEarcon)

    override fun setCalloutVerbosity(verbosity: CalloutVerbosity) {
        AndroidPreferencesProvider(sharedPreferences)
            .putString(PreferenceKeys.CALLOUT_VERBOSITY, verbosity.preferenceValue)
    }

    override fun cycleCalloutDetail() =
        cycleCalloutVerbosity(AndroidPreferencesProvider(sharedPreferences))

    fun refreshOfflineMaps() {
        geoEngine.refreshOfflineMaps()
    }

    /**
     * streetPreviewGo is called when the 'GO' button is pressed when in StreetPreview mode.
     * It indicates that the user has selected the direction of travel in which they which to move.
     */

    override fun streetPreviewGo() {
        val choices = geoEngine.streetPreviewGo()
        _streetPreviewFlow.value =
            _streetPreviewFlow.value.copy(choices = choices, bestChoice = null)
        geoEngine.recomputeStreetPreviewBestChoice()
    }

    override fun updateStreetPreviewBestChoice(bestChoice: StreetPreviewChoice) {
        _streetPreviewFlow.value = _streetPreviewFlow.value.copy(bestChoice = bestChoice)
    }

    override fun announceStreetPreviewBestChoice(bestChoice: StreetPreviewChoice) {
        val compassLabel =
            ComposeLocalizedStrings().get(getCompassLabel(bestChoice.heading.toInt()))
        val go = kotlinx.coroutines.runBlocking { getString(Res.string.preview_go_title) }
        speakText("$go ${bestChoice.name} $compassLabel", AudioType.STANDARD)
    }

    fun appInForeground(foreground: Boolean) {
//  When running in the emulator it's useful to pretend that the phone is locked as that then uses
//  the GPS heading rather than the non-existent phone heading. Uncomment the check below to enable
//  that behaviour.
//        if(Build.DEVICE.contains("generic")) {
        // Set flag in GeoEngine so that it can adjust it's behaviour
        geoEngine.appInForeground = foreground
//        }
        if (foreground) {
            // If the app has switched to the foreground and we've got an active audio beacon, then
            // we should request audio focus
            if (audioBeacon != 0L)
                requestAudioFocus()
        }
    }

    fun getRecordingShareUri(context: Context): Uri? {
        val recorder = gpxRecorder ?: return null
        val recordingsStorageDir = File("${context.filesDir}/recordings/")
        if (!recordingsStorageDir.exists()) {
            recordingsStorageDir.mkdirs()
        }
        val outputFile = File(recordingsStorageDir, "travel.gpx")
        val gpx = runBlocking { recorder.generateGpx() }
        FileOutputStream(outputFile, false).use { it.write(gpx.toByteArray()) }
        return getUriForFile(context, "${context.packageName}.provider", outputFile)
    }

    override fun requestAudioFocus(): Boolean {
        if (!audioFocusGained) {
            if (audioFocusRequest == null) {
                // Build our audio focus request
                val audioAttributes = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_NAVIGATION_GUIDANCE)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()

                // We prefer playback over ducked audio, so if music were playing then that will be
                // reduced in volume for our callouts to be heard.
                audioFocusRequest =
                    AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                        .setAudioAttributes(audioAttributes)
                        .setAcceptsDelayedFocusGain(true) // If you can wait for focus
                        .setOnAudioFocusChangeListener(focusChangeListener)
                        .build()
            }
            audioFocusRequest?.let { request ->
                val result = audioManager.requestAudioFocus(request)

                return if (result == AudioManager.AUDIOFOCUS_REQUEST_GRANTED) {
                    audioFocusGained = true
                    logger.d { "Audio focus request granted." }
                    true
                } else {
                    // Assume loss if not granted (AUDIOFOCUS_REQUEST_DELAYED is 2, e.g. during a call)
                    logger.e { "Audio focus request failed, result $result." }
                    audioFocusGained = false
                    false
                }
            }
        }

        // We failed to create an audio focus request - return as if it was all successful
        return true
    }

    fun abandonAudioFocus() {
        logger.d { "Abandoning audio focus." }
        audioFocusRequest?.let {
            audioManager.abandonAudioFocusRequest(it)
        }
        audioFocusGained = false
    }

    /**
     * Called on every menu interaction. Marks the menu as active (suppressing auto callouts)
     * and resets the 10-second countdown after which auto callouts are re-enabled.
     */
    /** Cancels pending re-enable of auto callouts and restarts the 10-second countdown. */
    private var suppressionJob: Job? = null
    private val scope = CoroutineScope(Dispatchers.Default)
    override fun callbackHoldOff() {
        menuActive = true
        suppressionJob?.cancel()
        suppressionJob = scope.launch {
            delay(CALLOUT_SUPPRESS_TIMEOUT_MS)
            menuActive = false
        }
    }

    companion object {
        private const val TAG = "SoundscapeService"
        private val logger = AppLog.tag(TAG)

        /** Intent action starting the service snoozed for wake on leave; see [snoozing]. */
        const val ACTION_SNOOZE = "org.scottishtecharmy.soundscape.SNOOZE"

        /** Boolean extra marking a start as waking from sleep, so the saved playback resumes. */
        const val EXTRA_RESUME_SLEEP_PLAYBACK = "org.scottishtecharmy.soundscape.RESUME_SLEEP_PLAYBACK"

        /**
         * The running service, or null when it isn't up.
         *
         * Exists for AppFunctions, which are invoked into this process by the system with
         * no guarantee the service is running - and no way to start it, since a
         * location-type foreground service can't be launched from the background. Binding
         * would be the usual answer, but a bind is asynchronous and an AppFunction needs
         * to know *now* whether it can act. Same process, so a plain reference is enough.
         *
         * Deliberately not a way to obtain the service: callers get null and must cope.
         */
        @Volatile
        var runningInstance: SoundscapeService? = null
            private set

        // Secondary "service" every n seconds
        private val TICKER_PERIOD_SECONDS = 3600.seconds

        private const val CALLOUT_SUPPRESS_TIMEOUT_MS = 8_000L

        private const val CHANNEL_ID = "SoundscapeService_channel_01"
        private const val NOTIFICATION_CHANNEL_NAME = "Soundscape_SoundscapeService"
        private const val NOTIFICATION_ID = 100000

        // Keys used to persist route/beacon playback across a sleep mode stop/restart.
        private const val SLEEP_RESUME_ACTIVE_KEY = "sleep_resume_active"
        private const val SLEEP_RESUME_ROUTE_ID_KEY = "sleep_resume_route_id"
        private const val SLEEP_RESUME_REVERSE_KEY = "sleep_resume_reverse"
        private const val SLEEP_RESUME_WAYPOINT_KEY = "sleep_resume_waypoint"
        private const val SLEEP_RESUME_BEACON_NAME_KEY = "sleep_resume_beacon_name"
        private const val SLEEP_RESUME_BEACON_LAT_KEY = "sleep_resume_beacon_lat"
        private const val SLEEP_RESUME_BEACON_LON_KEY = "sleep_resume_beacon_lon"

        //      Variable used when simulating startForeground failure - only for debug usage
        private var startForegroundShouldFail = false
    }
}

// Binder to allow local clients to Bind to our service
class SoundscapeBinder(newService: SoundscapeService?) : Binder() {
    var service: SoundscapeService? = newService
    fun getSoundscapeService(): SoundscapeService? {
        return service
    }

    fun reset() {
        service = null
    }
}
