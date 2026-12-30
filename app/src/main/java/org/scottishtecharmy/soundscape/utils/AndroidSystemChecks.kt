package org.scottishtecharmy.soundscape.utils

import android.Manifest
import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import org.scottishtecharmy.soundscape.locationprovider.AndroidStepProvider
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheck
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheckKind
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.allowedStatus
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.androidLocationStatus
import org.scottishtecharmy.soundscape.screens.onboarding.battery.requestBatteryOptimizationExemption

fun isPermissionGranted(context: Context, permission: String): Boolean =
    ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

/**
 * The permissions and phone settings Soundscape depends on, read once for both the Contact Support
 * log and the Troubleshooting screen so that the two can't disagree.
 */
class AndroidSystemState(context: Context) {
    val fineLocation = isPermissionGranted(context, Manifest.permission.ACCESS_FINE_LOCATION)
    val coarseLocation = isPermissionGranted(context, Manifest.permission.ACCESS_COARSE_LOCATION)
    val locationServicesOn =
        (context.getSystemService(Context.LOCATION_SERVICE) as LocationManager).isLocationEnabled

    /** Always true before Android 13, which has no such permission. */
    val notificationPermission = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
        isPermissionGranted(context, Manifest.permission.POST_NOTIFICATIONS)
    val notificationsEnabled = NotificationManagerCompat.from(context).areNotificationsEnabled()
    val physicalActivity = isPermissionGranted(context, Manifest.permission.ACTIVITY_RECOGNITION)

    private val powerManager = context.getSystemService(Context.POWER_SERVICE) as PowerManager
    val batteryExempt = powerManager.isIgnoringBatteryOptimizations(context.packageName)
    val batterySaver = powerManager.isPowerSaveMode
    val backgroundRestricted =
        (context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager)
            .isBackgroundRestricted
}

/**
 * The Troubleshooting screen's rows. A problem leads as near as Android allows to where it can be put
 * right: only system apps may open an app's page for a single permission.
 */
fun androidSystemChecks(context: Context, requestLocation: () -> Unit): List<SystemCheck> {
    val state = AndroidSystemState(context)
    return buildList {
        add(
            SystemCheck(
                SystemCheckKind.LOCATION,
                androidLocationStatus(state.fineLocation, state.coarseLocation),
                requestLocation,
            )
        )
        add(
            SystemCheck(SystemCheckKind.LOCATION_SERVICES, allowedStatus(state.locationServicesOn)) {
                context.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
            }
        )
        add(
            SystemCheck(
                SystemCheckKind.NOTIFICATIONS,
                allowedStatus(state.notificationPermission && state.notificationsEnabled),
            ) { goToNotificationSettings(context) }
        )
        // Without a step sensor there is nothing for the permission to grant
        if (AndroidStepProvider.hasStepSensor(context)) {
            add(
                SystemCheck(
                    SystemCheckKind.PHYSICAL_ACTIVITY,
                    allowedStatus(state.physicalActivity),
                ) {
                    // Not the prompt: Google Play wants our disclosure shown just before it
                    goToAppSettings(context)
                }
            )
        }
        add(
            SystemCheck(
                SystemCheckKind.BATTERY,
                allowedStatus(state.batteryExempt && !state.backgroundRestricted),
            ) {
                // The exemption doesn't lift a restriction the user has set
                if (state.backgroundRestricted) goToAppSettings(context)
                else requestBatteryOptimizationExemption(context)
            }
        )
    }
}
