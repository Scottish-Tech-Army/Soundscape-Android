package org.scottishtecharmy.soundscape.screens.home.troubleshooting

import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.first_launch_permissions_denied
import org.scottishtecharmy.soundscape.resources.troubleshooting_battery_problem
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_always_advice
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_not_allowed
import org.scottishtecharmy.soundscape.resources.troubleshooting_location_services_off
import org.scottishtecharmy.soundscape.resources.troubleshooting_ok
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SystemCheckTest {

    @Test
    fun androidLocation() {
        assertEquals(SystemCheckStatus.OK, androidLocationStatus(fine = true, coarse = true))
        assertEquals(
            SystemCheckStatus.APPROXIMATE_ONLY,
            androidLocationStatus(fine = false, coarse = true),
        )
        assertEquals(
            SystemCheckStatus.NOT_ALLOWED,
            androidLocationStatus(fine = false, coarse = false),
        )
    }

    @Test
    fun iosLocation() {
        fun status(authorization: IosLocationAuthorization, precise: Boolean = true) =
            iosLocationStatus(authorization, precise)

        assertEquals(
            SystemCheckStatus.NOT_ASKED,
            status(IosLocationAuthorization.NOT_DETERMINED),
        )
        assertEquals(SystemCheckStatus.NOT_ALLOWED, status(IosLocationAuthorization.DENIED))
        assertEquals(SystemCheckStatus.NOT_ALWAYS, status(IosLocationAuthorization.WHEN_IN_USE))
        assertEquals(
            SystemCheckStatus.NOT_ALWAYS,
            status(IosLocationAuthorization.WHEN_IN_USE, precise = false),
        )
        assertEquals(
            SystemCheckStatus.APPROXIMATE_ONLY,
            status(IosLocationAuthorization.ALWAYS, precise = false),
        )
    }

    @Test
    fun iosAlwaysIsNotAProblemButCarriesAdvice() {
        val status = iosLocationStatus(IosLocationAuthorization.ALWAYS, precise = true)
        assertFalse(status.isProblem)
        assertEquals(
            Res.string.troubleshooting_ok,
            systemCheckDetail(SystemCheckKind.LOCATION, status),
        )
        assertEquals(Res.string.troubleshooting_location_always_advice, systemCheckAdvice(status))
        assertNull(systemCheckAdvice(SystemCheckStatus.OK))
    }

    @Test
    fun notAllowedSaysWhatToDoForEachKind() {
        val status = allowedStatus(false)
        assertTrue(status.isProblem)
        val expected = mapOf(
            SystemCheckKind.LOCATION to Res.string.troubleshooting_location_not_allowed,
            SystemCheckKind.LOCATION_SERVICES to Res.string.troubleshooting_location_services_off,
            SystemCheckKind.NOTIFICATIONS to Res.string.first_launch_permissions_denied,
            SystemCheckKind.PHYSICAL_ACTIVITY to Res.string.first_launch_permissions_denied,
            SystemCheckKind.MOTION to Res.string.first_launch_permissions_denied,
            SystemCheckKind.BATTERY to Res.string.troubleshooting_battery_problem,
        )
        assertEquals(expected, SystemCheckKind.entries.associateWith { systemCheckDetail(it, status) })
    }
}
