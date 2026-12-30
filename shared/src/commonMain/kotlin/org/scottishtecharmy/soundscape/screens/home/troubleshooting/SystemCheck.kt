package org.scottishtecharmy.soundscape.screens.home.troubleshooting

import org.jetbrains.compose.resources.StringResource
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_denied
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_location_always
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_location_denied
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_motion
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_notification
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_physical_activity
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_required
import org.scottishtecharmy.soundscape.resources.troubleshooting_battery
import org.scottishtecharmy.soundscape.resources.troubleshooting_battery_problem
import org.scottishtecharmy.soundscape.resources.troubleshooting_location
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_always_advice
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_approximate
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_not_allowed
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_services
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_services_off
import org.scottishtecharmy.soundscape.resources.troubleshooting_ok

/** A permission or phone setting that Soundscape needs, as listed on the Troubleshooting screen. */
enum class SystemCheckKind(val title: StringResource) {
    LOCATION(Res.string.troubleshooting_location),
    LOCATION_SERVICES(Res.string.troubleshooting_location_services),
    NOTIFICATIONS(Res.string.first_launch_permissions_notification),
    PHYSICAL_ACTIVITY(Res.string.first_launch_permissions_physical_activity),
    MOTION(Res.string.first_launch_permissions_motion),
    BATTERY(Res.string.troubleshooting_battery),
}

enum class SystemCheckStatus(val isProblem: Boolean) {
    OK(false),

    /**
     * iOS says Always, which may only be provisional: iOS doesn't tell the app which, and holds
     * back locations while the phone is locked if it is. See ios-location.md.
     */
    ALWAYS_MAYBE_PROVISIONAL(false),

    /** iOS hasn't asked the user yet, so the system prompt can still be shown. */
    NOT_ASKED(true),
    NOT_ALLOWED(true),
    APPROXIMATE_ONLY(true),

    /** iOS only: While Using the App, which stops callouts when the phone locks. */
    NOT_ALWAYS(true),
}

/** One row of the Troubleshooting screen. [fix] takes the user to where a problem can be put right. */
data class SystemCheck(
    val kind: SystemCheckKind,
    val status: SystemCheckStatus,
    val fix: () -> Unit,
)

/** Whether [check] means that the phone isn't giving Soundscape any locations at all. */
fun stopsFixes(check: SystemCheck): Boolean =
    (check.kind == SystemCheckKind.LOCATION || check.kind == SystemCheckKind.LOCATION_SERVICES) &&
        (check.status == SystemCheckStatus.NOT_ALLOWED || check.status == SystemCheckStatus.NOT_ASKED)

/** What the row says under its title: OK, or what is wrong and what to do about it. */
fun systemCheckDetail(kind: SystemCheckKind, status: SystemCheckStatus): StringResource =
    when (status) {
        SystemCheckStatus.OK, SystemCheckStatus.ALWAYS_MAYBE_PROVISIONAL ->
            Res.string.troubleshooting_ok
        SystemCheckStatus.NOT_ASKED -> when (kind) {
            SystemCheckKind.LOCATION -> Res.string.first_launch_permissions_location_always
            else -> Res.string.first_launch_permissions_required
        }
        SystemCheckStatus.APPROXIMATE_ONLY -> Res.string.troubleshooting_location_approximate
        SystemCheckStatus.NOT_ALWAYS -> Res.string.first_launch_permissions_location_denied
        SystemCheckStatus.NOT_ALLOWED -> when (kind) {
            SystemCheckKind.LOCATION -> Res.string.troubleshooting_location_not_allowed
            SystemCheckKind.LOCATION_SERVICES -> Res.string.troubleshooting_location_services_off
            SystemCheckKind.BATTERY -> Res.string.troubleshooting_battery_problem
            else -> Res.string.first_launch_permissions_denied
        }
    }

/** Advice shown as well as OK, for a status that can't rule out a problem. */
fun systemCheckAdvice(status: SystemCheckStatus): StringResource? =
    if (status == SystemCheckStatus.ALWAYS_MAYBE_PROVISIONAL) {
        Res.string.troubleshooting_location_always_advice
    } else {
        null
    }

fun allowedStatus(allowed: Boolean): SystemCheckStatus =
    if (allowed) SystemCheckStatus.OK else SystemCheckStatus.NOT_ALLOWED

/** Android has no "Allow all the time" to look for: see MainActivity.permissionsDescription. */
fun androidLocationStatus(fine: Boolean, coarse: Boolean): SystemCheckStatus = when {
    fine -> SystemCheckStatus.OK
    coarse -> SystemCheckStatus.APPROXIMATE_ONLY
    else -> SystemCheckStatus.NOT_ALLOWED
}

enum class IosLocationAuthorization { NOT_DETERMINED, DENIED, WHEN_IN_USE, ALWAYS }

fun iosLocationStatus(
    authorization: IosLocationAuthorization,
    precise: Boolean,
): SystemCheckStatus = when (authorization) {
    IosLocationAuthorization.NOT_DETERMINED -> SystemCheckStatus.NOT_ASKED
    IosLocationAuthorization.DENIED -> SystemCheckStatus.NOT_ALLOWED
    // Its text covers Precise Location too
    IosLocationAuthorization.WHEN_IN_USE -> SystemCheckStatus.NOT_ALWAYS
    IosLocationAuthorization.ALWAYS ->
        if (precise) SystemCheckStatus.ALWAYS_MAYBE_PROVISIONAL
        else SystemCheckStatus.APPROXIMATE_ONLY
}
