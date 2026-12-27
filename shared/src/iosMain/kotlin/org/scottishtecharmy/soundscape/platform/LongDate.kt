package org.scottishtecharmy.soundscape.platform

import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSDateFormatterLongStyle
import platform.Foundation.NSDateFormatterNoStyle
import platform.Foundation.NSLocale
import platform.Foundation.NSTimeZone
import platform.Foundation.dateWithTimeIntervalSince1970
import platform.Foundation.timeZoneForSecondsFromGMT

actual fun formatLongDate(epochMillis: Long, languageTag: String): String =
    NSDateFormatter().apply {
        locale = NSLocale(localeIdentifier = languageTag)
        timeZone = NSTimeZone.timeZoneForSecondsFromGMT(0)
        dateStyle = NSDateFormatterLongStyle
        timeStyle = NSDateFormatterNoStyle
    }.stringFromDate(NSDate.dateWithTimeIntervalSince1970(epochMillis / 1000.0))
