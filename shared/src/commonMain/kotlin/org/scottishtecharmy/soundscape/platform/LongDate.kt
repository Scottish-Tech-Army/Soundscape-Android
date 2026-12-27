package org.scottishtecharmy.soundscape.platform

/**
 * The UTC date of [epochMillis] written out in [languageTag]'s own way, with the month as a word,
 * e.g. "30 November 2026". The calendar is the platform's choice for the language, and they can
 * differ: for Persian, Android uses the Gregorian calendar.
 */
expect fun formatLongDate(epochMillis: Long, languageTag: String): String
