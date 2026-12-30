package org.scottishtecharmy.soundscape.locationprovider

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import org.scottishtecharmy.soundscape.geoengine.filters.KalmanLocationFilter
import org.scottishtecharmy.soundscape.logging.AppLog
import platform.CoreLocation.CLActivityTypeOther
import platform.CoreLocation.CLLocation
import platform.CoreLocation.CLLocationManager
import platform.CoreLocation.CLLocationManagerDelegateProtocol
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedAlways
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedWhenInUse
import platform.CoreLocation.kCLAuthorizationStatusDenied
import platform.CoreLocation.kCLAuthorizationStatusRestricted
import platform.CoreLocation.kCLDistanceFilterNone
import platform.CoreLocation.kCLLocationAccuracyBest
import platform.CoreLocation.kCLLocationAccuracyNearestTenMeters
import platform.Foundation.NSDate
import platform.Foundation.NSError
import platform.Foundation.NSUserDefaults
import platform.Foundation.timeIntervalSince1970
import platform.darwin.NSObject

/** How old CLLocationManager's cached fix may be before it is ignored on start. */
private const val MAX_CACHED_FIX_AGE_SECONDS = 60.0

/**
 * Tracks, in NSUserDefaults so it survives a relaunch, whether we've already made the
 * explicit second [CLLocationManager.requestAlwaysAuthorization] call that asks iOS to
 * upgrade a When-In-Use grant to Always. iOS shows that upgrade alert at most once in
 * response to an app-initiated ask; a further call when the user declined is a silent
 * no-op. Recording that we've already spent it is what lets [IosLocationProvider] tell a
 * genuinely-unanswered state apart from a dead end that only Settings can fix.
 */
private const val HAS_REQUESTED_ALWAYS_UPGRADE_KEY = "HasRequestedAlwaysLocationUpgrade"

private val logger = AppLog.tag("LocationDelegate")

/**
 * Converts CoreLocation's courseAccuracy onto Android's bearingAccuracyDegrees scale, which is
 * the one the geoengine's MAXIMUM_TRUSTED_COURSE_ACCURACY_DEGREES was set on.
 *
 * CoreLocation is far more pessimistic about its course than Android. Measured on a walk recorded
 * on an iPhone and a Pixel side by side (ToFabricBazaar-iOS/-pixel), comparing each iPhone course
 * with the Pixel's at the same moment:
 *
 *   reported courseAccuracy   fixes   actual error, 68th / 90th percentile
 *          45-60°               411            8.8° / 16.9°
 *          60-90°               350           10.5° / 17.8°
 *          90-180°               56           12.6° / 29.7°
 *
 * The iPhone reported a median of 57° against the Pixel's 7°, so taken at face value the 45° gate
 * threw away three quarters of the iPhone's walking courses, and with the phone locked in a pocket
 * that left no heading at all - intersections and field-of-view searches were then made facing
 * north. Halved, the figure still sits above the actual 90th-percentile error in every band, while
 * letting 93% of walking courses through.
 *
 * Standing still is unaffected: CoreLocation reports exactly 180° then, which halves to 90° and
 * stays well outside the gate.
 *
 * Changing this changes what a recording's bearingAccuracyDegrees means, so it needs a
 * GpxRecorder.RECORDER_VERSION bump.
 */
private const val COURSE_ACCURACY_SCALE = 0.5

/**
 * Converts a CoreLocation fix into the geoengine's SoundscapeLocation.
 *
 * CoreLocation reports an invalid course, speed, course accuracy or speed accuracy as a
 * negative sentinel rather than by a separate flag, so each one is turned into the
 * corresponding has* flag here. Without that the geoengine reads -1 as a real value: see
 * GeoEngine.createUserGeometry, where a bearing with no accuracy beside it is trusted
 * ungated, and GeoEngine.startMonitoringLocation, where the stationary detector's
 * "moving by bearing" input is false for every fix if hasBearingAccuracy never gets set.
 *
 * The course accuracy is also rescaled onto Android's scale - see COURSE_ACCURACY_SCALE.
 */
@OptIn(ExperimentalForeignApi::class)
internal fun CLLocation.toSoundscapeLocation(): SoundscapeLocation {
    val location = this
    return location.coordinate.useContents {
        SoundscapeLocation(
            latitude = latitude,
            longitude = longitude,
            accuracy = location.horizontalAccuracy.toFloat(),
            bearing = location.course.toFloat(),
            bearingAccuracyDegrees =
                (location.courseAccuracy * COURSE_ACCURACY_SCALE).toFloat(),
            speed = location.speed.toFloat(),
            speedAccuracyMetersPerSecond = location.speedAccuracy.toFloat(),
            hasAccuracy = location.horizontalAccuracy >= 0,
            hasBearing = location.course >= 0,
            hasBearingAccuracy = location.courseAccuracy >= 0,
            hasSpeed = location.speed >= 0,
            hasSpeedAccuracy = location.speedAccuracy >= 0,
            timestampMilliseconds = (location.timestamp.timeIntervalSince1970 * 1000).toLong(),
        )
    }
}

class IosLocationProvider : LocationProvider() {

    private val locationManager = CLLocationManager()
    private val delegate = LocationDelegate(this)

    private val filter = KalmanLocationFilter()

    init {
        locationManager.allowsBackgroundLocationUpdates = true
        start()
    }

    /**
     * Triggers iOS's system prompt. The first call (status notDetermined) asks for
     * When-In-Use; many configurations grant Always directly from that single ask
     * (confirmed on a real device: tapping "Allow While Using" produced
     * kCLAuthorizationStatusAuthorizedAlways immediately, not When-In-Use), but Apple's
     * documented fallback for when it doesn't is a second, explicit call once status is
     * already When-In-Use - that's what shows the "Keep Only While Using / Change to
     * Always Allow" upgrade alert. iOS shows that upgrade alert at most once, so the
     * second call is recorded - see [isPermissionDenied].
     */
    fun requestPermission() {
        if (locationManager.authorizationStatus == kCLAuthorizationStatusAuthorizedWhenInUse) {
            NSUserDefaults.standardUserDefaults.setBool(true, forKey = HAS_REQUESTED_ALWAYS_UPGRADE_KEY)
        }
        locationManager.requestAlwaysAuthorization()
    }

    /**
     * Only Always actually satisfies what Soundscape needs: [allowsBackgroundLocationUpdates]
     * does nothing under When-In-Use, which is why a user stuck there saw callouts stop the
     * moment the phone locked. When-In-Use is deliberately not treated as granted here, even
     * though it's a real, legitimate CoreLocation status, because this app's one and only use
     * of location is walking navigation with the phone screen off.
     *
     * Confirmed on a real device: granting "While Using" from a [requestAlwaysAuthorization]
     * ask can read back as this straight away - CoreLocation's "provisional Always", which
     * behaves exactly like a real grant (background updates, a beacon surviving the phone
     * locking) for as long as it holds. iOS later shows its own native "Change to Always
     * Allow?" reaffirmation - observed firing when the app is moved to the background, not
     * on an unlock - and only *that* answer is durable. Until then the app can't tell, so the
     * Troubleshooting screen says to check. "Keep Only While Using" reads back as When-In-Use,
     * and gets a warning when the app opens: see LocationWarning.kt.
     */
    fun isPermissionGranted(): Boolean =
        locationManager.authorizationStatus == kCLAuthorizationStatusAuthorizedAlways

    /**
     * True once the user has said no, or has exhausted the one upgrade alert iOS will show -
     * requestPermission() won't show a system prompt again; only Settings can fix it from here.
     */
    fun isPermissionDenied(): Boolean {
        val status = locationManager.authorizationStatus
        if (status == kCLAuthorizationStatusDenied || status == kCLAuthorizationStatusRestricted) {
            return true
        }
        return status == kCLAuthorizationStatusAuthorizedWhenInUse &&
            NSUserDefaults.standardUserDefaults.boolForKey(HAS_REQUESTED_ALWAYS_UPGRADE_KEY)
    }

    override fun start(accuracy: Accuracy) {
        locationManager.delegate = delegate

        // Best, not BestForNavigation. The legacy iOS app used BestForNavigation, and a separate
        // pass down a street (2026-10-02) showed no clear difference in position from Best - but
        // logging each fix's CoreLocation delivery delay on a walk (2026-11-05) showed delay
        // sitting at 1-2.2s, consistently, under BestForNavigation once fixes settled into real
        // GPS-grade readings; the same walk under Best stayed at 0.04-0.16s throughout.
        // BestForNavigation's sensor-fusion pipeline is tuned for smooth car navigation, not low
        // latency, and that latency was showing up as map-dot lag.
        locationManager.desiredAccuracy = when (accuracy) {
            Accuracy.High -> kCLLocationAccuracyBest
            Accuracy.Balanced -> kCLLocationAccuracyNearestTenMeters
        }

        // kCLDistanceFilterNone rather than 0 for High: it is Apple's documented way to be told of
        // every update (and CoreLocation's default), where 0 is undocumented.
        locationManager.distanceFilter = when (accuracy) {
            Accuracy.High -> kCLDistanceFilterNone
            Accuracy.Balanced -> accuracy.minimumDistanceM.toDouble()
        }

        // Never paused, as the legacy iOS app did. Balanced is what sleep mode's wake on leave
        // runs on, and a snoozing user is stationary by definition: CoreLocation would pause
        // the updates, and a paused session in the background doesn't resume until the app
        // returns to the foreground, so the user would walk away without it ever waking.
        locationManager.pausesLocationUpdatesAutomatically = false

        // Other, CoreLocation's default and what the legacy iOS app used: Soundscape is used on foot
        // and as a passenger alike, which Fitness (walking, running, cycling) and OtherNavigation
        // (boats, trains, planes) each describe only half of. Recording through four location
        // managers at once showed CoreLocation gives every client the same fixes whatever its
        // activity type (2026-10-02), so this only steers automatic pausing, which High accuracy
        // turns off anyway.
        locationManager.activityType = CLActivityTypeOther

        locationManager.startUpdatingLocation()
        seedFromCachedFix()
    }

    /**
     * Publishes CLLocationManager's cached fix straight away, if it is recent enough.
     *
     * Until the first delegate callback arrives, locationFlow stays null, and on a cold
     * start that can take longer than an assistant command is willing to wait — Siri
     * answering "Soundscape doesn't have your location yet" while a perfectly good
     * recent fix sat unread in the location manager.
     *
     * Bounded by age deliberately: for callouts a stale position is worse than none,
     * because describing surroundings the user has already walked away from misleads
     * rather than merely disappoints.
     */
    private fun seedFromCachedFix() {
        val cached = locationManager.location ?: return
        val ageSeconds = NSDate().timeIntervalSince1970 - cached.timestamp.timeIntervalSince1970
        if (ageSeconds in 0.0..MAX_CACHED_FIX_AGE_SECONDS) {
            onLocationUpdate(cached)
        }
    }

    fun pause() {
        locationManager.stopUpdatingLocation()
        locationManager.delegate = null
    }

    override fun destroy() {
        pause()
    }

    /** Publishes a fix on both flows, mirroring the Android providers. */
    internal fun onLocationUpdate(location: CLLocation) {
        val coordinate = location.toSoundscapeLocation()
        mutableLocationFlow.value = coordinate
        mutableFilteredLocationFlow.value = filter.filterPosition(coordinate)
    }
}

private class LocationDelegate(
    private val provider: IosLocationProvider
) : NSObject(), CLLocationManagerDelegateProtocol {

    override fun locationManager(manager: CLLocationManager, didUpdateLocations: List<*>) {
        val location = didUpdateLocations.lastOrNull() as? CLLocation ?: return
        provider.onLocationUpdate(location)
    }

    override fun locationManager(manager: CLLocationManager, didFailWithError: NSError) {
        // Location errors are logged but not fatal
        logger.d { "Location error: ${didFailWithError.localizedDescription}" }
    }
}
