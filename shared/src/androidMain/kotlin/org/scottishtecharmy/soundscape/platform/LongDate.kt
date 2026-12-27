package org.scottishtecharmy.soundscape.platform

import android.icu.text.DateFormat
import android.icu.util.TimeZone
import android.icu.util.ULocale
import java.util.Date

actual fun formatLongDate(epochMillis: Long, languageTag: String): String =
    DateFormat.getDateInstance(DateFormat.LONG, ULocale.forLanguageTag(languageTag))
        .apply { timeZone = TimeZone.GMT_ZONE }
        .format(Date(epochMillis))
