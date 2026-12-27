package org.scottishtecharmy.soundscape.utils

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.scottishtecharmy.soundscape.platform.formatLongDate
import java.time.Instant
import java.util.TimeZone

/** The date in an offline map's details. Robolectric because android.icu is part of Android. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = Application::class)
class LongDateTest {
    private val date = Instant.parse("2026-11-30T00:59:59Z").toEpochMilli()

    @Test
    fun writtenInTheLanguage() {
        assertEquals("30 November 2026", formatLongDate(date, "en-GB"))
        assertEquals("30. November 2026", formatLongDate(date, "de"))
        assertEquals("2026年11月30日", formatLongDate(date, "ja"))
        assertEquals("۳۰ نوامبر ۲۰۲۶", formatLongDate(date, "fa"))
    }

    /** Just after midnight UTC is still the day before in America. */
    @Test
    fun doesNotDependOnThePhonesTimeZone() {
        val original = TimeZone.getDefault()
        try {
            TimeZone.setDefault(TimeZone.getTimeZone("America/Los_Angeles"))
            assertEquals("30 November 2026", formatLongDate(date, "en-GB"))
        } finally {
            TimeZone.setDefault(original)
        }
    }
}
