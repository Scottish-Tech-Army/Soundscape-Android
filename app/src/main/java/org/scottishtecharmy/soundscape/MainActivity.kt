package org.scottishtecharmy.soundscape

import android.Manifest
import android.accessibilityservice.AccessibilityServiceInfo
import android.app.ForegroundServiceStartNotAllowedException
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.media.AudioManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.os.StrictMode
import android.provider.Settings
import android.view.View
import android.view.accessibility.AccessibilityManager
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.content.ContextCompat
import androidx.core.os.LocaleListCompat
import androidx.core.content.FileProvider
import androidx.core.content.edit
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.net.toUri
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import androidx.preference.PreferenceManager
import com.google.android.play.core.review.ReviewManagerFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.koin.android.ext.android.inject
import org.scottishtecharmy.soundscape.actions.ActionResult
import org.scottishtecharmy.soundscape.actions.SoundscapeAction
import org.scottishtecharmy.soundscape.actions.executeForDeepLink
import org.scottishtecharmy.soundscape.audio.AudioTour
import org.scottishtecharmy.soundscape.audio.deviceTypeName
import org.scottishtecharmy.soundscape.audio.mediaVolumeDescription
import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.geoengine.utils.ResourceMapper
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.AndroidGeocoder
import org.scottishtecharmy.soundscape.locationprovider.AndroidStepProvider
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.navigation.SharedRoutes
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_physical_activity
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_physical_activity_disclosure
import org.scottishtecharmy.soundscape.resources.general_alert_cancel
import org.scottishtecharmy.soundscape.resources.permissions_required
import org.scottishtecharmy.soundscape.resources.ui_continue
import org.scottishtecharmy.soundscape.screens.home.HomeScreen
import org.scottishtecharmy.soundscape.screens.home.Navigator
import org.scottishtecharmy.soundscape.screens.onboarding.battery.requestBatteryOptimizationExemption
import org.scottishtecharmy.soundscape.utils.AndroidSystemState
import org.scottishtecharmy.soundscape.utils.goToAppSettings
import org.scottishtecharmy.soundscape.utils.isPermissionGranted
import org.scottishtecharmy.soundscape.services.SoundscapeService
import org.scottishtecharmy.soundscape.ui.theme.SoundscapeTheme
import org.scottishtecharmy.soundscape.utils.AnalyticsProvider
import org.scottishtecharmy.soundscape.utils.AndroidMarkersAndRoutesIo
import org.scottishtecharmy.soundscape.utils.AndroidOfflineMapExporter
import org.scottishtecharmy.soundscape.utils.AndroidOfflineMapImporter
import org.scottishtecharmy.soundscape.utils.LogcatHelper
import org.scottishtecharmy.soundscape.utils.ProcessExitLogger
import org.scottishtecharmy.soundscape.utils.findExtracts
import org.scottishtecharmy.soundscape.utils.getOfflineMapStorage
import java.io.File
import java.util.Locale

data class ThemeState(
    val hintsEnabled: Boolean = false,
    val themeIsLight: Boolean = true,
    val themeContrast: String = "High"
)

fun hasPlayServices(context: Context): Boolean {
    return try {
        val availability = com.google.android.gms.common.GoogleApiAvailability.getInstance()
            .isGooglePlayServicesAvailable(context)
        availability == com.google.android.gms.common.ConnectionResult.SUCCESS
    } catch (e: Exception) {
        // GMS classes not available at all (e.g., device without Play Services)
        false
    }
}

class MainActivity : AppCompatActivity() {
    internal val soundscapeServiceConnection: SoundscapeServiceConnection by inject()
    internal val navigator: Navigator by inject()
    private val soundscapeIntents: SoundscapeIntents by inject()
    private val audioTour: AudioTour by inject()
    private val markersAndRoutesIo: AndroidMarkersAndRoutesIo by inject()
    private val offlineMapImporter: AndroidOfflineMapImporter by inject()
    private val offlineMapExporter: AndroidOfflineMapExporter by inject()

    // we need notification permission to be able to display a notification for the foreground service
    private val notificationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) {
            // Next, get the location permissions
            checkAndRequestLocationPermissions()
        }

    // Bluetooth scan + connect for the external BLE head-tracker. Re-applies the
    // HEAD_TRACKING_ENABLED preference once the user has decided, so the service
    // picks up newly-granted permissions without a toggle.
    private val bluetoothPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            soundscapeServiceConnection.soundscapeService?.applyHeadTrackingEnabled()
        }

    // The step sensors. Onboarding requires this on any phone with step hardware, so this is for
    // users who onboarded before it was on that list. AndroidStepProvider checks the permission
    // again on every recorded fix, so the answer needs no handling here.
    private val activityRecognitionPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {}

    // we need location permission to be able to start the service
    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        when {
            permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false) -> {
                // Precise location access granted, service can run
                startSoundscapeService()
                requestActivityRecognitionOnce()
            }

            else -> {
                // No location access granted, service can't be started as it will crash
                Toast.makeText(
                    this,
                    kotlinx.coroutines.runBlocking { getString(Res.string.permissions_required) },
                    Toast.LENGTH_SHORT
                )
                    .show()
            }
        }
    }

    // Whether Android would have had the app explain itself before the request below: true once the
    // user has refused, but can still be asked. Null when there is no request to compare with.
    private var couldExplainLocation: Boolean? = null

    private val troubleshootingLocationRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val before = couldExplainLocation
        couldExplainLocation = null
        val granted = permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false)
        // Refusing a prompt changes the answer, or it was true already. False both times means
        // that Android showed nothing, having been told no for good. onResume starts the service
        // if it was granted.
        if (!granted && before == false && !canExplainLocation()) goToAppSettings(this)
    }

    private fun canExplainLocation() =
        shouldShowRequestPermissionRationale(Manifest.permission.ACCESS_FINE_LOCATION)

    /**
     * For the Troubleshooting screen: Android's own prompt where it will still show one, which is
     * a tap rather than a search through the settings, and otherwise the app's settings.
     *
     * It has to be tried to find out. Never having asked, having taken the permission back from an
     * unused app and having been refused for good all look the same, and only the last has no prompt.
     */
    fun requestLocationOrOpenSettings() {
        couldExplainLocation = canExplainLocation()
        troubleshootingLocationRequest.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            )
        )
    }

    inner class AppLifecycleObserver : LifecycleEventObserver {
        override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
            when (event) {
                Lifecycle.Event.ON_START -> {
                    soundscapeServiceConnection.soundscapeService?.appInForeground(true)
                }

                Lifecycle.Event.ON_STOP -> {
                    soundscapeServiceConnection.soundscapeService?.appInForeground(false)
                }

                else -> {
                }
            }
        }
    }

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var sharedPreferencesListener: SharedPreferences.OnSharedPreferenceChangeListener

    // Strong reference to the splash sound player. MediaPlayer delivers its completion callback
    // through a WeakReference to this object, so a local-only reference can be garbage collected
    // mid-playback (the splash sound is ~5s long and onCreate has returned by then). If that
    // happens the OnCompletionListener never fires, the splash gate below never opens and the
    // splash screen hangs forever. Holding the reference here keeps it alive until playback ends.
    private var splashPlayer: android.media.MediaPlayer? = null

    private val _themeStateFlow = MutableStateFlow(ThemeState())
    private var themeStateFlow: StateFlow<ThemeState> = _themeStateFlow

    private fun handlePreferenceChange(key: String?, preferences: SharedPreferences) {
        when (key) {
            THEME_LIGHTNESS_KEY -> {
                val themeLightness = preferences.getString(
                    THEME_LIGHTNESS_KEY,
                    THEME_LIGHTNESS_DEFAULT
                )
                var themeIsLight = (themeLightness == "Light")
                if (themeLightness == "Auto") {
                    themeIsLight =
                        (resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK) == android.content.res.Configuration.UI_MODE_NIGHT_NO
                }

                // The state of the theme light/dark setting has changed, so update the UI
                _themeStateFlow.value = themeStateFlow.value.copy(themeIsLight = themeIsLight)

                logger.e { "themeIsLight $themeIsLight" }
            }

            THEME_CONTRAST_KEY -> {
                val contrast = preferences.getString(THEME_CONTRAST_KEY, "High") ?: "High"
                _themeStateFlow.value = themeStateFlow.value.copy(themeContrast = contrast)
                logger.e { "themeContrast $contrast" }
            }

            HINTS_KEY -> {
                _themeStateFlow.value = themeStateFlow.value.copy(
                    hintsEnabled = preferences.getBoolean(HINTS_KEY, HINTS_DEFAULT)
                )
            }

            PreferenceKeys.MEDIA_CONTROLS_MODE -> {
                val mode = preferences.getString(
                    PreferenceKeys.MEDIA_CONTROLS_MODE,
                    PreferenceDefaults.MEDIA_CONTROLS_MODE
                ) ?: PreferenceDefaults.MEDIA_CONTROLS_MODE
                logger.e { "mediaControlsMode $mode" }
                soundscapeServiceConnection.soundscapeService?.updateMediaControls(mode)
            }

            PreferenceKeys.HEAD_TRACKING_ENABLED, PreferenceKeys.ALPHA_FEATURES -> {
                val enabled = preferences.getBoolean(
                    PreferenceKeys.ALPHA_FEATURES,
                    PreferenceDefaults.ALPHA_FEATURES,
                ) && preferences.getBoolean(
                    PreferenceKeys.HEAD_TRACKING_ENABLED,
                    PreferenceDefaults.HEAD_TRACKING_ENABLED,
                )
                if (enabled) requestBluetoothPermissionsIfNeeded()
            }
        }
    }

    private fun requestBluetoothPermissionsIfNeeded() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
        val needed = listOf(
            Manifest.permission.BLUETOOTH_SCAN,
            Manifest.permission.BLUETOOTH_CONNECT,
        ).filter {
            ContextCompat.checkSelfPermission(this, it) !=
                PackageManager.PERMISSION_GRANTED
        }
        if (needed.isNotEmpty()) bluetoothPermissionLauncher.launch(needed.toTypedArray())
    }

    private var locationPermissionGranted = -1
    private var notificationPermissionGranted = -1

    /**
     * Moves anyone still set to Egyptian Arabic onto Arabic, on the first launch after upgrading.
     *
     * We dropped arz because Compose Resources has no plural rules for it: an unknown locale gets
     * an empty rule list, whose getCategory() throws rather than falling back to `other`, so every
     * distance callout threw.
     *
     * Removing the language is not enough by itself. arz is its own ISO 639-3 language and CLDR's
     * parent for it is `root` rather than `ar`, so with values-arz gone a stored arz locale
     * resolves to the base English strings, not to Arabic. Without this rewrite those users would
     * silently find themselves in English.
     *
     * It has to run from the activity rather than Application.onCreate. Both AppCompat locale
     * calls reach the platform via getLocaleManagerForApplication(), which looks for a context by
     * walking the set of live activity delegates, and a delegate only joins that set inside
     * super.onCreate(). Called any earlier the getter returns an empty list and the setter is a
     * silent no-op, so the migration appears to run while changing nothing.
     *
     * It writes "ar-001" rather than a bare "ar" because that is exactly what the language picker
     * stores for Arabic, so the picker finds an exact language+region match and shows العربية as
     * selected.
     *
     * Once that is written the app locale is no longer arz, so the check below stops matching and
     * the migration never runs again.
     */
    private fun migrateEgyptianArabicToArabic() {
        if (AppCompatDelegate.getApplicationLocales()[0]?.language == "arz") {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("ar-001"))
        }
    }

    override fun onResume() {
        super.onResume()
        logger.d { "onResume" }

        // If a foreground service start was deferred because the app wasn't yet in the foreground
        // (e.g. a permission result delivered before onResume), retry it now that we're resumed.
        if (pendingServiceStart) {
            pendingServiceStart = false
            startSoundscapeService()
        }

        val locationPermission = when (ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
        ) {
            PackageManager.PERMISSION_GRANTED -> 1
            else -> 0
        }

        val notificationPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            )
            ) {
                PackageManager.PERMISSION_GRANTED -> 1
                else -> 0
            }
        } else
            1

        var change = false
        if (locationPermissionGranted == -1)
            locationPermissionGranted = locationPermission
        else {
            change = (locationPermissionGranted != locationPermission)
            locationPermissionGranted = locationPermission
        }
        if (notificationPermissionGranted == -1)
            notificationPermissionGranted = notificationPermission
        else {
            change = change || (notificationPermissionGranted != notificationPermission)
            notificationPermissionGranted = notificationPermission
        }

        if (change) {
            logger.d {
                "Permissions have changed $locationPermission -> $locationPermissionGranted and $notificationPermission -> $notificationPermissionGranted"
            }
            when (locationPermissionGranted) {
                0 -> setServiceState(false, stopReason = "location permission removed")
                1 -> setServiceState(true)
            }
        } else {
            if (soundscapeServiceConnection.soundscapeService?.running == false) {
                // This can happen if the service failed to move to the foreground.
                // Simply start the service now
                AnalyticsProvider.getInstance()
                    .crashLogNotes("Attempt to start non-running service from onResume")
                setServiceState(true)
            }
        }
    }

    private fun continueLaunch(isFirstLaunch: Boolean) {
        if (isFirstLaunch) {
            // On the first launch, we want to take the user through the OnboardingActivity so
            // switch to it immediately.
            val intent = Intent(applicationContext, OnboardingActivity::class.java)
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        } else
            onSplashComplete()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        // Still asleep if this is the same session recreated, e.g. by a dark mode, language or
        // font size change, or a fold or rotation on a large screen, where screenOrientation is
        // ignored. Without this the launch below would start the service behind the sleep screen.
        serviceSleeping = savedInstanceState?.getBoolean(SERVICE_SLEEPING_KEY, false) ?: false

//      Enable the following code to generate stack traces when tracking down "A resource failed to
//      call close messages in the log.
//
//        StrictMode.setVmPolicy(
//            StrictMode.VmPolicy.Builder()
//                     .detectLeakedClosableObjects()
//                     .penaltyListener(ContextCompat.getMainExecutor(this)) { violation ->
//                         logger.e(violation) { "StrictMode VmPolicy violation" }
//                     }
//                     .build()
//        )

        // Use dummy analytics if any of the following is true:
        //
        //  1. DUMMY_ANALYTICS is set meaning that we're not a release build
        //  2. We don't have Google Play Services
        //  3. We're running in Test Lab which is what happens when Google tests app releases. The
        //    test for this is mentioned here:
        //    https://firebase.google.com/docs/test-lab/android/android-studio#modify_instrumented_test_behavior_for
        //
        val testLabSetting: String? =
            Settings.System.getString(contentResolver, "firebase.test.lab")
        AnalyticsProvider.getInstance(
            BuildConfig.DUMMY_ANALYTICS ||
                    !hasPlayServices(this) ||
                    "true" == testLabSetting,
            context = applicationContext
        )


        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this)
        val isFirstLaunch = sharedPreferences.getBoolean(FIRST_LAUNCH_KEY, true)

        // The splash sound is quite invasive. As a result, we want to limit how often we play it.
        // This code means that it will be played the first time any new release is installed.
        val splashPlayed =
            (sharedPreferences.getString(LAST_SPLASH_RELEASE_KEY, LAST_SPLASH_RELEASE_DEFAULT)
                    == BuildConfig.VERSION_NAME.substringBeforeLast("."))

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val timeNow = System.currentTimeMillis()
            val splashScreen = installSplashScreen()

            // Keep the splash screen visible until the sound has finished playing, with a minimum
            // delay for attribution acknowledgements and a hard upper bound so that it can never
            // hang if the sound never reports completion. maxSplashDelay must stay comfortably
            // under Android's 5s "Input dispatching timed out (No focused window)" ANR timeout -
            // holding the splash open (and so the real window un-drawn/unfocused) for longer than
            // that risks that exact ANR if the user taps the screen during the hold.
            val attributionDelay = 1500L
            val maxSplashDelay = 3500L
            val content: View = findViewById(android.R.id.content)

            var splashSoundFinished = false
            var contentLaunched = false
            // Set the real content as soon as the hold condition is met, rather than waiting for
            // the splash exit animation - setOnExitAnimationListener only fires once the DecorView
            // has already drawn a frame, and at that point nothing would be composed yet if we
            // waited until then to call continueLaunch(), leaving a black screen once the splash
            // view is removed.
            val tryLaunchContent = {
                val minDelayPassed = (System.currentTimeMillis() - timeNow) > attributionDelay
                if (!contentLaunched && minDelayPassed && splashSoundFinished) {
                    contentLaunched = true
                    // This runs off a Handler.postDelayed() callback, which can fire after the
                    // activity has been destroyed (e.g. the !isTaskRoot branch below calls
                    // finish() from onCreate, after these callbacks are already scheduled).
                    // continueLaunch() can reach ActivityResultLauncher.launch() further down the
                    // chain, which throws if the launcher was unregistered on ON_DESTROY.
                    if (!isFinishing && !isDestroyed) {
                        continueLaunch(isFirstLaunch)
                    }
                }
            }
            // Open the splash gate and nudge a redraw so setKeepOnScreenCondition below
            // re-evaluates its condition. Deliberately doesn't touch splashPlayer - the gate can
            // open (via the maxSplashDelay safety net) before the sound has actually finished, and
            // we want playback to carry on uninterrupted in the background rather than being cut
            // off, so the player is only ever released once it reports real completion/error.
            val openSplashGate = {
                if (!splashSoundFinished) {
                    splashSoundFinished = true
                    content.invalidate()
                    tryLaunchContent()
                }
            }

            // The sound has actually finished (or errored) - release the player and open the gate.
            val finishSplashSound = {
                splashPlayer?.release()
                splashPlayer = null
                openSplashGate()
            }

            if (splashPlayed) {
                splashSoundFinished = true
            } else {
                // We have a splash sound, so play it and keep the splash screen visible until the
                // playback has finished.
                try {
                    val player = android.media.MediaPlayer()
                    splashPlayer = player
                    val afd = assets.openFd("DoubleTap/dt_soundscape.mp3")
                    player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                    afd.close()
                    player.prepare()
                    player.setVolume(0.7f, 0.7f)
                    // Posted rather than called inline - MediaPlayer.release() called
                    // synchronously from within its own completion/error callback (still
                    // dispatching on this same EventHandler) can hang the main thread waiting on
                    // native teardown, causing an ANR. Posting breaks that reentrancy by letting
                    // the callback dispatch return first. Uses a plain main-looper Handler rather
                    // than content.post {} - the sound is allowed to keep playing after MainActivity
                    // hands off to OnboardingActivity on first launch, and by then content's window
                    // is gone, so a post to it would silently never run.
                    val mainHandler = Handler(Looper.getMainLooper())
                    player.setOnCompletionListener { mainHandler.post { finishSplashSound() } }
                    player.setOnErrorListener { _, _, _ -> mainHandler.post { finishSplashSound() }; true }
                    player.start()
                } catch (e: Exception) {
                    logger.e { "Failed to play splash sound: $e" }
                    finishSplashSound()
                }
                sharedPreferences.edit(commit = true) {
                    putString(
                        LAST_SPLASH_RELEASE_KEY,
                        BuildConfig.VERSION_NAME.substringBeforeLast(".")
                    )
                }
            }

            // Safety net: never let the splash hang. If the sound hasn't reported completion by
            // maxSplashDelay (e.g. the MediaPlayer was reclaimed before its callback could fire)
            // open the gate anyway - the sound (if still playing) carries on regardless.
            content.postDelayed({ openSplashGate() }, maxSplashDelay)

            // Covers the case where the sound finishes (or was never played) before
            // attributionDelay has elapsed - tryLaunchContent() re-checks the delay itself.
            content.postDelayed({ tryLaunchContent() }, attributionDelay)

            // Uses the platform's own splash/focus handshake (androidx.core.splashscreen) rather
            // than a hand-rolled ViewTreeObserver.OnPreDrawListener that suppresses the content
            // view's first draw directly - the latter isn't coordinated with WindowManagerService's
            // bookkeeping for when the window becomes focusable, which risks the same "No focused
            // window" ANR mentioned above.
            splashScreen.setKeepOnScreenCondition {
                val minDelayPassed = (System.currentTimeMillis() - timeNow) > attributionDelay
                !(minDelayPassed && splashSoundFinished)
            }
            splashScreen.setOnExitAnimationListener { splashScreenView ->
                splashScreenView.remove()
            }
        }

        // The remaining code in this function can be run whilst the splash screen is visible.
        // We delay starting the service until the splash screen is gone so that we don't have a
        // clash of audio with the splash screen sound.
        super.onCreate(savedInstanceState)

        migrateEgyptianArabicToArabic()

        // Hook the file picker for the advanced markers/routes import flow into
        // the activity result registry now that super.onCreate has run.
        markersAndRoutesIo.attach(this)
        offlineMapImporter.attach(this)
        offlineMapExporter.attach(this)

        println("${Build.FINGERPRINT}")
        println("${Build.MODEL}")
        println("${Build.BRAND}")
        println("${Build.PRODUCT}")

        // Delete contents of export directory. This is used for exporting routes and markers, and
        // log data when using Contact Support. We don't want these accumulating over separate runs
        // of the app. They do have to be left around at least until they have been used by the
        // email client/WhatsApp etc.
        val directory = File("$filesDir/export/")
        if (directory.exists()) {
            directory.deleteRecursively()
        }

        // Debug - dump preferences
        // We've deprecated "Online" as a mode. The only options are "Auto" and "Offline". Online
        // and Auto worked the same anyway...
        if (sharedPreferences.getString(GEOCODER_MODE_KEY, GEOCODER_MODE_DEFAULT) == "Online") {
            sharedPreferences.edit { putString(GEOCODER_MODE_KEY, GEOCODER_MODE_DEFAULT) }
        }
        // We've removed voice command mode for now as it was unreliable, reset to default mode
        if (sharedPreferences.getString(PreferenceKeys.MEDIA_CONTROLS_MODE, PreferenceDefaults.MEDIA_CONTROLS_MODE) == "VoiceControl") {
            sharedPreferences.edit { putString(PreferenceKeys.MEDIA_CONTROLS_MODE, PreferenceDefaults.MEDIA_CONTROLS_MODE) }
        }

        for (pref in sharedPreferences.all) {
            logger.d { "Preference: " + pref.key + " = " + pref.value }
        }
        sharedPreferencesListener =
            SharedPreferences.OnSharedPreferenceChangeListener { preferences, key ->
                handlePreferenceChange(key, preferences)
            }
        sharedPreferences.registerOnSharedPreferenceChangeListener(sharedPreferencesListener)
        // Get starting values
        handlePreferenceChange(THEME_LIGHTNESS_KEY, sharedPreferences)
        handlePreferenceChange(THEME_CONTRAST_KEY, sharedPreferences)

        // Validate offline map directory
        getOfflineMapStorage(this)

        // When opening a JSON file containing a route from Android File we can end up with two
        // instances of the app running. This check ensures that we have only one instance.
        if (!isTaskRoot) {
            val newIntent = Intent(intent)
            newIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(newIntent)
            finish()
        }

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S)
            continueLaunch(isFirstLaunch)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(SERVICE_SLEEPING_KEY, serviceSleeping)
    }

    private fun onSplashComplete() {
        // Asleep, the service stays stopped (or snoozing) until the user wakes it, which goes
        // through setServiceState and starts it then.
        if (!serviceSleeping) {
            checkAndRequestNotificationPermissions()
        } else {
            // The recreated activity starts on the home screen, as its back stack isn't restored
            // through the splash, so return the user to the sleep screen they were on
            navigator.navigate(SharedRoutes.SLEEP)
        }
        soundscapeServiceConnection.tryToBindToServiceIfRunning(applicationContext)

        val db =
            org.scottishtecharmy.soundscape.database.local.MarkersAndRoutesDatabaseProvider.getInstance(
                applicationContext
            )
        lifecycleScope.launch {
            db.routeDao().getAllRoutesFlow().collect { routes ->
                updateRouteShortcuts(routes)
            }
        }

        lifecycleScope.launch {
            soundscapeServiceConnection.serviceBoundState.collect {
                logger.d { "serviceBoundState $it" }
                if (it) {
                    // The service has started

                    // Update the app state in the service
                    this@MainActivity.lifecycle.addObserver(AppLifecycleObserver())

                    // Parse any Intent
                    if (intent != null) {
                        if (intent.action != "") {
                            soundscapeIntents.parse(intent, this@MainActivity)
                            // Clear the action so that it doesn't happen on every screen rotate etc.
                            intent.action = ""
                        }
                    }
                }
            }
        }

        setContent {
            SoundscapeTheme(themeStateFlow = themeStateFlow) {
                val navController = rememberNavController()
                val destination by navigator.destination.collectAsState()
                LaunchedEffect(destination) {
                    if (destination != "") {
                        if (destination == SharedRoutes.HOME) {
                            // Pop back to home, or rebuild it if the back stack has lost it
                            if (navController.currentDestination?.route != SharedRoutes.HOME &&
                                !navController.popBackStack(SharedRoutes.HOME, inclusive = false)) {
                                navController.navigate(SharedRoutes.HOME)
                            }
                        } else if (navController.currentDestination?.route != destination) {
                            navController.navigate(destination)
                        }
                        // Reset the destination state ready for another, even when nothing
                        // moved, as the StateFlow would otherwise ignore the same request again
                        navigator.destination.value = ""
                    }
                }
                HomeScreen(
                    navController = navController,
                    preferences = sharedPreferences,
                    audioTour = audioTour,
                    rateSoundscape = {
                        this.rateSoundscape()
                    },
                    contactSupport = { includeRecording ->
                        val thisActivity = this
                        lifecycleScope.launch {
                            thisActivity.contactSupport(includeRecording)
                        }
                    },
                )
            }
        }
    }

    override fun onDestroy() {
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(sharedPreferencesListener)
        // Deliberately don't release a still-playing splashPlayer here: on first launch,
        // continueLaunch() finishes this activity to hand off to OnboardingActivity while the
        // splash sound may still be playing, and we want that playback to carry on rather than
        // being cut short. It self-releases via its own completion/error listener (posted through
        // a main-looper Handler, so it still fires after this activity is gone). LAST_SPLASH_RELEASE_KEY
        // is committed before playback starts, so a recreated MainActivity won't start a second player.
        super.onDestroy()
    }

    private fun updateRouteShortcuts(routes: List<RouteEntity>) {
        val currentIds = routes.map { "route_${it.routeId}" }.toSet()

        // Remove shortcuts for deleted routes
        val toRemove = ShortcutManagerCompat.getDynamicShortcuts(applicationContext)
            .map { it.id }
            .filter { it.startsWith("route_") && it !in currentIds }
        if (toRemove.isNotEmpty()) {
            ShortcutManagerCompat.removeDynamicShortcuts(applicationContext, toRemove)
        }

        // Add/update shortcuts for current routes
        val seenNames = mutableSetOf<String>()
        for (route in routes) {
            // You can't have shortcuts without a name
            if (route.name.isEmpty())
                continue

            // Skip routes with duplicate names
            if (!seenNames.add(route.name))
                continue

            val intent = Intent(this, MainActivity::class.java)
            intent.action = Intent.ACTION_VIEW
            intent.data = "soundscape://route/${route.name}".toUri()

            val shortcut = ShortcutInfoCompat.Builder(applicationContext, "route_${route.routeId}")
                .setShortLabel(route.name)
                .setLongLabel(route.name)
                .addCapabilityBinding(
                    "actions.intent.START_EXERCISE",
                    "exercise.name",
                    listOf(route.name)
                )
                .setIntent(intent)
                .build()

            ShortcutManagerCompat.pushDynamicShortcut(applicationContext, shortcut)
        }
    }

    private fun rateSoundscape() {
        if (!hasPlayServices(this)) {
            // No Play Services - open Play Store directly as fallback
            openPlayStoreListing()
            return
        }

        try {
            val reviewManager = ReviewManagerFactory.create(this)
            val request = reviewManager.requestReviewFlow()
            request.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    // We got the ReviewInfo object
                    val reviewInfo = task.result

                    val flow = reviewManager.launchReviewFlow(this, reviewInfo)
                    flow.addOnCompleteListener { _ ->
                        // The flow has finished. The API does not indicate whether the user
                        // reviewed or not, or even whether the review dialog was shown. Thus, no
                        // matter the result, we continue our app flow.
                    }
                }
            }
        } catch (e: Exception) {
            logger.e(e) { "Error with in-app review, falling back to Play Store" }
            openPlayStoreListing()
        }
    }

    private fun openPlayStoreListing() {
        try {
            // Try to open in Play Store app
            startActivity(Intent(Intent.ACTION_VIEW, "market://details?id=$packageName".toUri()))
        } catch (e: Exception) {
            // Fall back to browser
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    "https://play.google.com/store/apps/details?id=$packageName".toUri()
                )
            )
        }
    }

    fun reportLine(key: String, value: String): String {
        return "$key: $value\n"
    }

    fun talkBackDescription(builder: StringBuilder, context: Context) {
        val am = context.getSystemService(ACCESSIBILITY_SERVICE) as AccessibilityManager
        if (!am.isEnabled) {
            builder.append(reportLine("Talkback", "Off"))
            return
        }

        builder.append(
            reportLine(
                "TouchExploration Enabled",
                am.isTouchExplorationEnabled.toString()
            )
        )

        val enabledServices =
            am.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_SPOKEN)
        for (serviceInfo in enabledServices) {
            builder.append(reportLine("AccessibilityService", serviceInfo.id))
        }
    }

    /**
     * What the user has actually granted, for the Contact Support email and log. Soundscape runs
     * from a location foreground service and never asks for ACCESS_BACKGROUND_LOCATION, so on
     * Android there is no "Allow all the time" to look for: what matters is whether location is
     * granted at all and whether it's precise, plus the things that stop the foreground service
     * running with the screen off (notifications, battery optimisation, background restriction).
     * "Only this time" reads back as granted and can't be told apart from "While using the app".
     */
    fun permissionsDescription(context: Context): List<Pair<String, String>> {
        fun grantedText(granted: Boolean) = if (granted) "Granted" else "Not granted"
        fun grantedText(permission: String) = grantedText(isPermissionGranted(context, permission))

        val state = AndroidSystemState(context)
        val result = mutableListOf<Pair<String, String>>()
        val location = when {
            state.fineLocation -> "Precise (while using the app)"
            state.coarseLocation -> "Approximate only (while using the app)"
            else -> "Not granted"
        }
        result += "Permission: Location" to location
        result += "Location services" to if (state.locationServicesOn) "On" else "Off"
        val notifications =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
                grantedText(state.notificationPermission)
            else
                "Not needed (Android < 13)"
        result += "Permission: Notifications" to
            "$notifications, ${if (state.notificationsEnabled) "enabled" else "disabled"} in settings"
        result += "Permission: Physical activity" to grantedText(state.physicalActivity)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            result += "Permission: Nearby devices" to
                "scan ${grantedText(Manifest.permission.BLUETOOTH_SCAN)}, " +
                "connect ${grantedText(Manifest.permission.BLUETOOTH_CONNECT)}"
        }
        result += "Battery optimisation" to if (state.batteryExempt) "Exempt" else "Optimised"
        result += "Background restricted" to state.backgroundRestricted.toString()
        result += "Battery saver" to state.batterySaver.toString()
        return result
    }

    fun audioDeviceDescription(builder: StringBuilder, context: Context) {
        val audioManager = context.getSystemService(AUDIO_SERVICE) as AudioManager
        val outputs = audioManager.getDevices(AudioManager.GET_DEVICES_OUTPUTS)
        for (device in outputs) {
            val name = device.productName
            val type = deviceTypeName(device.type)
            builder.append(reportLine("Audio Output", "$name ($type)"))
        }

        val inputs = audioManager.getDevices(AudioManager.GET_DEVICES_INPUTS)
        for (device in inputs) {
            val name = device.productName
            val type = deviceTypeName(device.type)
            builder.append(reportLine("Audio Input", "$name ($type)"))
        }
    }

    /**
     * Opens the user's email app with a support email. The log is always attached; the travel
     * recording too when [includeRecording], which the user is asked about first (see
     * ContactSupportRecordingDialog) because it holds their recent locations.
     */
    suspend fun contactSupport(includeRecording: Boolean = false) {
        // Get information from the phone that we'd like to pass on to support
        val appVersion = BuildConfig.VERSION_NAME
        val androidVersion = Build.VERSION.RELEASE
        val model = Build.MODEL
        val brand = Build.BRAND
        val product = Build.PRODUCT
        val manufacturer = Build.MANUFACTURER
        val language = Locale.getDefault().language + "-" + Locale.getDefault().country
        val subjectText =
            "Soundscape Feedback (Android $androidVersion, $brand $model, $language, $appVersion)"
        val preferences = sharedPreferences.all

        val report = StringBuilder()

        report.append("Contact Support report\n")
        report.append(reportLine("Summary", subjectText))
        report.append(reportLine("Product", product))
        report.append(reportLine("Manufacturer", manufacturer))
        talkBackDescription(report, applicationContext)
        audioDeviceDescription(report, applicationContext)
        report.append(reportLine("Media volume", mediaVolumeDescription(applicationContext)))
        val permissions = permissionsDescription(applicationContext)
        permissions.forEach { (key, value) -> report.append(reportLine(key, value)) }

        report.append(reportLine("AndroidGeocoder", AndroidGeocoder.enabled.toString()))

        // Things otherwise only logged when they happen, which a long session can scroll out of
        // the log buffer before the user gets here
        val audioRows = soundscapeServiceConnection.soundscapeService?.audioEngine
            ?.describeForSupport()
            ?: listOf("Audio stream" to "service not running")
        audioRows.forEach { (key, value) -> report.append(reportLine(key, value)) }
        ProcessExitLogger.describePreviousExits(applicationContext)?.forEach {
            report.append(reportLine("Previous exit", it))
        }

        val extractPath =
            sharedPreferences.getString(SELECTED_STORAGE_KEY, SELECTED_STORAGE_DEFAULT)
                ?: SELECTED_STORAGE_DEFAULT
        val extractCollection =
            findExtracts(File(extractPath, Environment.DIRECTORY_DOWNLOADS).path)
        if (extractCollection != null) {
            for (extract in extractCollection.features) {
                report.append(
                    reportLine
                        (
                        "Offline extract",
                        "${extract.properties?.get("name")}, ${extract.properties?.get("filename")}"
                    )
                )
            }
        }
        preferences.forEach { pref -> report.append(reportLine(pref.key, pref.value.toString())) }
        val unknownOsmKeys = ResourceMapper.getUnfoundKeys()
        unknownOsmKeys.forEach { report.append(reportLine("Untranslated OSM key", it)) }

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "message/rfc822"
            putExtra(Intent.EXTRA_EMAIL, arrayOf(SUPPORT_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, subjectText)
        }

        // The device details go only in the attached log, not the email body, where they
        // confused users. Logged a row at a time (logcat truncates long entries) and before
        // the log is saved so that they're in it.
        report.lines().filter { it.isNotBlank() }.forEach { line ->
            logger.i { line }
        }

        val attachments = ArrayList<Uri>()
        // Attach the log file if it was created successfully
        val logPath = LogcatHelper.saveLogcatToFile(this)

        if (logPath != null) {
            val logFile = File(logPath)
            if (logFile.exists()) {
                logger.d { "Attach log file from $logPath with authority ${packageName}.provider" }
                // Get a content URI for the file using FileProvider
                attachments.add(
                    FileProvider.getUriForFile(
                        this@MainActivity,
                        "${packageName}.provider",
                        logFile
                    )
                )
            }
        }
        if (includeRecording) {
            val recordingUri =
                soundscapeServiceConnection.soundscapeService?.getRecordingShareUri(applicationContext)
            if (recordingUri != null) {
                logger.d { "Attach travel recording" }
                attachments.add(recordingUri)
            } else {
                logger.w { "Travel recording asked for, but there is no recorder" }
            }
        }
        if (attachments.size > 1) {
            // Several files need SEND_MULTIPLE. The ClipData is what the read grant below covers
            // for every one of them - EXTRA_STREAM alone only reliably carries the first.
            intent.action = Intent.ACTION_SEND_MULTIPLE
            intent.putParcelableArrayListExtra(Intent.EXTRA_STREAM, attachments)
            intent.clipData = ClipData.newRawUri(null, attachments[0]).apply {
                attachments.drop(1).forEach { addItem(ClipData.Item(it)) }
            }
        } else if (attachments.isNotEmpty()) {
            intent.putExtra(Intent.EXTRA_STREAM, attachments[0])
        }
        if (attachments.isNotEmpty()) {
            // Grant read permission to the receiving app
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        // Send straight to the user's email app (no chooser) with the recipient,
        // subject, body and log attachment all pre-filled. A selector or a plain
        // ACTION_SEND chooser proved unreliable here: ACTION_SEND/message-rfc822
        // also matches non-email share targets, and an ACTION_SENDTO selector
        // fails to resolve under package-visibility filtering. We instead resolve
        // the activity that handles mailto: (declared in <queries> in the manifest)
        // and target the ACTION_SEND intent at that exact component. Targeting the
        // package alone is not enough: the Gmail package also contains a Google
        // Chat (Dynamite) ACTION_SEND handler, so setPackage() still shows a chooser.
        val mailtoProbe = Intent(Intent.ACTION_SENDTO, "mailto:".toUri())
        val emailActivity = packageManager.resolveActivity(mailtoProbe, 0)?.activityInfo
        // resolveActivity returns the system "resolver/chooser" component when there
        // are multiple email apps with no default - in that case leave it unset so the
        // user picks among email apps rather than targeting the resolver itself.
        val emailPackage = emailActivity?.packageName
        val isSystemResolver = emailPackage == "android" || emailPackage == "com.android.intentresolver"
        if (emailActivity != null && emailPackage != null && !isSystemResolver) {
            logger.d { "Sending support email via $emailPackage/${emailActivity.name}" }
            intent.component = ComponentName(emailPackage, emailActivity.name)
        } else {
            logger.d { "No single email app resolved (got $emailPackage), using chooser" }
        }
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            logger.w(e) { "Targeted email launch failed, falling back to chooser" }
            intent.component = null
            try {
                startActivity(Intent.createChooser(intent, null))
            } catch (e: ActivityNotFoundException) {
                logger.e(e) { "No app available to contact support" }
            }
        }
    }

    fun exitApp() {
        soundscapeServiceConnection.stopService(reason = "user exited the app")
        finishAndRemoveTask()
    }

    /**
     * Starts a saved route by fuzzily-matched name. Both the matching and the start
     * happen in SoundscapeActionExecutor, shared with iOS, rather than against the DAO
     * here. Used by the IncomingIntent.StartRouteByName dispatch path.
     */
    fun startRouteByName(name: String) {
        val actions = soundscapeServiceConnection.soundscapeService?.actions
        if (actions == null) {
            logger.w { "Service not running, can't start route by name: $name" }
            return
        }
        lifecycleScope.launch {
            val result = actions.execute(SoundscapeAction.StartRouteNamed(name))
            if (result !is ActionResult.Ok) {
                logger.w { "Couldn't start route \"$name\": $result" }
            }
        }
    }

    /**
     * Runs an audio menu action asked for by a soundscape:// link, through the same
     * SoundscapeActionExecutor as the assistants. Used by the IncomingIntent.PerformAction
     * dispatch path.
     */
    fun performAction(action: SoundscapeAction) {
        val service = soundscapeServiceConnection.soundscapeService
        val actions = service?.actions
        if (actions == null) {
            logger.w { "Service not running, can't perform $action" }
            return
        }
        lifecycleScope.launch {
            actions.executeForDeepLink(action, service)
        }
    }

    fun shareRoute(shareUri: Uri?) {
        if (shareUri != null) {
            val sendIntent: Intent =
                Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TITLE, "Shared route")
                    putExtra(Intent.EXTRA_STREAM, shareUri)
                    type = "text/plain"
                    flags += Intent.FLAG_GRANT_READ_URI_PERMISSION
                }

            val shareIntent = Intent.createChooser(sendIntent, null)
            startActivity(shareIntent)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        logger.d { "onNewIntent" }
        // Pop up to home page
        navigator.navigate(SharedRoutes.HOME)
        // And then parse the new intent which may take us to the LocationDetails screen
        soundscapeIntents.parse(intent, this@MainActivity)
    }

    /**
     * Check for notification permission before starting the service so that the notification is visible
     */
    private fun checkAndRequestNotificationPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            )) {
                PackageManager.PERMISSION_GRANTED -> {
                    checkAndRequestLocationPermissions()
                }

                else -> {
                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    return
                }
            }
        } else {
            checkAndRequestLocationPermissions()
        }

    }

    /**
     * Asks for ACTIVITY_RECOGNITION once, after location has been dealt with, so the two system
     * dialogs aren't stacked. Only once: somebody who says no isn't asked again on every launch.
     *
     * Google Play requires an in-app disclosure of what the data is and how it's used immediately
     * before the system prompt, with the user accepting it, so the prompt only follows Continue.
     * Onboarding shows the same text on the permission's row, which has to be tapped.
     */
    private fun requestActivityRecognitionOnce() {
        if (sharedPreferences.getBoolean(ACTIVITY_RECOGNITION_ASKED_KEY, false)) return
        if (!AndroidStepProvider.hasStepSensor(this)) return
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION) ==
            PackageManager.PERMISSION_GRANTED
        ) return
        sharedPreferences.edit { putBoolean(ACTIVITY_RECOGNITION_ASKED_KEY, true) }
        val (title, message, accept, decline) = kotlinx.coroutines.runBlocking {
            listOf(
                getString(Res.string.first_launch_permissions_physical_activity),
                getString(Res.string.first_launch_permissions_physical_activity_disclosure),
                getString(Res.string.ui_continue),
                getString(Res.string.general_alert_cancel),
            )
        }
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton(accept) { _, _ ->
                activityRecognitionPermissionLauncher.launch(Manifest.permission.ACTIVITY_RECOGNITION)
            }
            .setNegativeButton(decline, null)
            .show()
    }

    private fun checkAndRequestLocationPermissions() {
        when (ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        )) {
            PackageManager.PERMISSION_GRANTED -> {
                // permission already granted
                startSoundscapeService()
                requestActivityRecognitionOnce()
            }

            else -> {
                locationPermissionRequest.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }
    }

    // Set when startForegroundService() was blocked because the app wasn't yet in the foreground.
    // onResume() retries the start once the activity is genuinely resumed.
    private var pendingServiceStart = false

    var serviceSleeping = false

    // Set on waking from sleep until the service start that the wake leads to has happened,
    // which may be deferred behind a permission request or to onResume
    private var resumeSleepPlaybackOnStart = false
    /** @param stopReason why the service is being turned off, for the support log */
    fun setServiceState(
        newServiceState: Boolean,
        sleeping: Boolean? = null,
        stopReason: String = "service turned off",
    ) {
        logger.d {
            "setServiceState $newServiceState, sleeping = $sleeping, serviceSleeping = $serviceSleeping"
        }
        // Bail out if we're a destroyed activity instance still being held by some caller —
        // ActivityResultLaunchers are unregistered on destroy and launch() would throw.
        if (isFinishing || isDestroyed) {
            logger.w { "setServiceState called on finishing/destroyed activity; ignoring" }
            return
        }
        if (!serviceSleeping || (sleeping == false)) {
            if (!newServiceState) {
                if (sleeping == true) {
                    AnalyticsProvider.getInstance().logEvent("sleepEnter", null)
                }
                soundscapeServiceConnection.stopService(
                    forSleep = sleeping == true,
                    reason = if (sleeping == true) "user put the app to sleep" else stopReason
                )
            } else {
                val snoozingService = SoundscapeService.runningInstance?.takeIf { it.snoozing }
                if (snoozingService != null) {
                    // Wake on leave kept the service running: wake it in place, which works
                    // with the phone locked, where a foreground service start would be refused.
                    snoozingService.wakeFromSnooze()
                } else {
                    if (serviceSleeping) {
                        // The service start this leads to is the wake, so it resumes what
                        // sleep saved
                        resumeSleepPlaybackOnStart = true
                    }
                    checkAndRequestNotificationPermissions()
                }
                soundscapeServiceConnection.tryToBindToServiceIfRunning(applicationContext)
            }
        }
        if (sleeping != null) {
            serviceSleeping = sleeping
        }
    }

    /**
     * Turns sleep mode's wake on leave on or off. On, the service is started snoozed, from the
     * user's tap while the app is in the foreground - the only time Android allows it - so that
     * locations keep arriving once the phone is locked, and setServiceState can wake it in place.
     */
    fun setSnoozing(on: Boolean) {
        logger.d { "setSnoozing $on" }
        if (isFinishing || isDestroyed) return
        if (on) {
            try {
                startForegroundService(
                    Intent(this, SoundscapeService::class.java)
                        .setAction(SoundscapeService.ACTION_SNOOZE)
                )
            } catch (e: Exception) {
                // Wake on leave then only works while the app stays in the foreground, as before
                logger.w(e) { "Couldn't start the service for wake on leave" }
                AnalyticsProvider.getInstance().crashLogNotes("Wake on leave service start failed: $e")
                return
            }
            soundscapeServiceConnection.tryToBindToServiceIfRunning(applicationContext)
        } else {
            SoundscapeService.runningInstance?.stopSnooze()
        }
    }

    /**
     * Creates and starts the Soundscape foreground service.
     *
     * It also tries to bind to the service to update the UI with location updates.
     */
    private fun startSoundscapeService() {
        logger.e { "startSoundscapeService" }
        val serviceIntent = Intent(this, SoundscapeService::class.java)
            .putExtra(SoundscapeService.EXTRA_RESUME_SLEEP_PLAYBACK, resumeSleepPlaybackOnStart)
        try {
            startForegroundService(serviceIntent)
            pendingServiceStart = false
            resumeSleepPlaybackOnStart = false
        } catch (e: Exception) {
            // On Android 12+ startForegroundService() throws ForegroundServiceStartNotAllowedException
            // when the app isn't considered to be in the foreground. This happens when a permission
            // result is delivered during performResumeActivity() *before* onResume() runs, so the
            // FGS-while-in-use allowance isn't active yet. Defer the start and retry from onResume(),
            // by which point the activity is genuinely resumed and the start is permitted.
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
                e is ForegroundServiceStartNotAllowedException
            ) {
                logger.w { "startForegroundService not allowed yet; deferring to onResume" }
                AnalyticsProvider.getInstance().crashLogNotes("startForegroundService not allowed; deferring to onResume")
                pendingServiceStart = true
                return
            }
            throw e
        }
        // Prompt for battery optimization exemption if not already granted.
        // This catches upgrading users who didn't go through the updated onboarding.
        requestBatteryOptimizationExemption(this)
    }

    companion object {
        private const val TAG = "MainActivity"
        private val logger = AppLog.tag(TAG)
        private const val SERVICE_SLEEPING_KEY = "service_sleeping"

        // SharedPreference keys and default values
        const val ALLOW_CALLOUTS_DEFAULT = true
        const val ALLOW_CALLOUTS_KEY = "AllowCallouts"
        const val PLACES_AND_LANDMARKS_DEFAULT = true
        const val PLACES_AND_LANDMARKS_KEY =
            org.scottishtecharmy.soundscape.geoengine.PLACES_AND_LANDMARKS_KEY
        const val MOBILITY_DEFAULT = true
        const val MOBILITY_KEY = org.scottishtecharmy.soundscape.geoengine.MOBILITY_KEY
        const val DISTANCE_TO_BEACON_DEFAULT = true
        const val DISTANCE_TO_BEACON_KEY = "DistanceToBeacon"
        const val UNNAMED_ROADS_DEFAULT = false
        const val UNNAMED_ROADS_KEY = "UnnamedRoads"
        const val BEACON_TYPE_DEFAULT = "Classic"
        const val BEACON_TYPE_KEY = "BeaconType"
        const val SPEECH_ENGINE_DEFAULT = ""
        const val SPEECH_ENGINE_KEY = "SpeechEngine"
        const val VOICE_TYPE_DEFAULT = "Default"
        const val VOICE_TYPE_KEY = "VoiceType"
        const val SPEECH_RATE_DEFAULT = 1.0f
        const val SPEECH_RATE_KEY = "SpeechRate"
        const val HINTS_DEFAULT = true
        const val HINTS_KEY = "Hints"
        const val THEME_LIGHTNESS_DEFAULT = "Auto"
        const val THEME_LIGHTNESS_KEY = "ThemeLightness"
        const val THEME_CONTRAST_DEFAULT = "High"
        const val THEME_CONTRAST_KEY = "ThemeContrast"
        const val RECORD_TRAVEL_DEFAULT = false
        const val RECORD_TRAVEL_KEY = "RecordTravel"
        const val SHOW_MAP_DEFAULT = true
        const val SHOW_MAP_KEY = "ShowMap"
        const val MEASUREMENT_UNITS_DEFAULT = "Auto"
        const val MEASUREMENT_UNITS_KEY = "MeasurementUnits"
        const val SEARCH_LANGUAGE_DEFAULT = "auto"
        const val SEARCH_LANGUAGE_KEY = "SearchLanguage"
        const val SELECTED_STORAGE_DEFAULT = ""
        const val SELECTED_STORAGE_KEY = "SelectedStorage"
        const val LAST_NEW_RELEASE_DEFAULT = ""
        const val LAST_NEW_RELEASE_KEY = "LastNewRelease"
        const val LANGUAGE_SUPPORTED_PROMPTED_DEFAULT = false
        const val LANGUAGE_SUPPORTED_PROMPTED_KEY = "LanguageSupported"
        const val GEOCODER_MODE_DEFAULT = "Auto"
        const val GEOCODER_MODE_KEY = "GeocoderMode"
        const val LAST_SPLASH_RELEASE_DEFAULT = ""
        const val LAST_SPLASH_RELEASE_KEY = "LastNewRelease"
        const val POSITION_INCLUDES_HEADING_AND_DISTANCE_DEFAULT = false
        const val POSITION_INCLUDES_HEADING_AND_DISTANCE_KEY = "PositionTextDescription"

        const val FIRST_LAUNCH_KEY = "FirstLaunch"
        const val ACTIVITY_RECOGNITION_ASKED_KEY = "ActivityRecognitionAsked"
        const val AUDIO_TOUR_SHOWN_KEY = "AudioTourShown"
    }
}