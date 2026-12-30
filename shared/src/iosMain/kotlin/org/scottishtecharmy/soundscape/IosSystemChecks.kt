package org.scottishtecharmy.soundscape

import kotlin.math.roundToInt
import kotlinx.cinterop.ExperimentalForeignApi
import org.scottishtecharmy.soundscape.platform.isMotionPermissionAvailable
import org.scottishtecharmy.soundscape.platform.isMotionPermissionDenied
import org.scottishtecharmy.soundscape.platform.isMotionPermissionGranted
import org.scottishtecharmy.soundscape.platform.openPermissionSettings
import org.scottishtecharmy.soundscape.platform.requestLocationPermission
import org.scottishtecharmy.soundscape.platform.requestMotionPermission
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.IosLocationAuthorization
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheck
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheckKind
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheckStatus
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.iosLocationStatus
import platform.AVFAudio.AVAudioSession
import platform.AVFAudio.outputVolume
import platform.CoreLocation.CLAccuracyAuthorization
import platform.CoreLocation.CLLocationManager
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedAlways
import platform.CoreLocation.kCLAuthorizationStatusAuthorizedWhenInUse
import platform.CoreLocation.kCLAuthorizationStatusNotDetermined

internal fun CLLocationManager.isPrecise(): Boolean =
    accuracyAuthorization == CLAccuracyAuthorization.CLAccuracyAuthorizationFullAccuracy

/**
 * The system output volume for the current route (the hardware volume buttons), 0-100. iOS has no
 * separate media/ringer split for app audio, so this is the volume Soundscape plays at. Never 0
 * unless there is no sound.
 */
@OptIn(ExperimentalForeignApi::class)
internal fun mediaVolumePercent(): Int {
    val volume = AVAudioSession.sharedInstance().outputVolume
    return if (volume <= 0f) 0 else (volume * 100).roundToInt().coerceAtLeast(1)
}

/**
 * The Troubleshooting screen's rows. Location Services being off for the whole phone isn't one of
 * them, as iOS reports that as denied.
 */
@OptIn(ExperimentalForeignApi::class)
internal fun iosSystemChecks(locationManager: CLLocationManager): List<SystemCheck> = buildList {
    val authorization = when (locationManager.authorizationStatus) {
        kCLAuthorizationStatusNotDetermined -> IosLocationAuthorization.NOT_DETERMINED
        kCLAuthorizationStatusAuthorizedAlways -> IosLocationAuthorization.ALWAYS
        kCLAuthorizationStatusAuthorizedWhenInUse -> IosLocationAuthorization.WHEN_IN_USE
        else -> IosLocationAuthorization.DENIED
    }
    add(
        check(
            SystemCheckKind.LOCATION,
            iosLocationStatus(authorization, locationManager.isPrecise()),
            ::requestLocationPermission,
        )
    )
    if (isMotionPermissionAvailable()) {
        val status = when {
            isMotionPermissionGranted() -> SystemCheckStatus.OK
            isMotionPermissionDenied() -> SystemCheckStatus.NOT_ALLOWED
            else -> SystemCheckStatus.NOT_ASKED
        }
        add(check(SystemCheckKind.MOTION, status, ::requestMotionPermission))
    }
}

/** iOS shows its prompt only once, so after that the Settings app is the only way to fix it. */
private fun check(kind: SystemCheckKind, status: SystemCheckStatus, request: () -> Unit) =
    SystemCheck(kind, status) {
        if (status == SystemCheckStatus.NOT_ASKED) request() else openPermissionSettings()
    }
