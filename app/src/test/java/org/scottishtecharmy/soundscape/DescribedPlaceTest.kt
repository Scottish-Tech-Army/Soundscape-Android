package org.scottishtecharmy.soundscape

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.i18n.isDescribedPlace
import org.scottishtecharmy.soundscape.screens.onboarding.language.installLocaleContext
import java.util.Locale

/**
 * A place with no name is named by where it is, and "Beacon set on" can't be said before that.
 * Each language's own templates have to be recognised, whatever its grammar markers write.
 */
@RunWith(RobolectricTestRunner::class) // The real strings are read through Android's resources
@Config(sdk = [35], application = Application::class)
class DescribedPlaceTest {

    @Test
    fun everyLanguageRecognisesItsOwnDescriptions() {
        val originalLocale = Locale.getDefault()
        installLocaleContext(RuntimeEnvironment.getApplication()) { Locale.getDefault() }
        val problems = mutableListOf<String>()
        try {
            for (qualifier in languages) {
                RuntimeEnvironment.setQualifiers("+$qualifier")
                Locale.setDefault(Locale.forLanguageTag(qualifier.replace("-r", "-")))
                val strings = ComposeLocalizedStrings()
                // The app's own words take articles and endings that a map name doesn't
                val path = strings.resolveFeatureClass("path")!!
                val steps = strings.resolveFeatureClass("steps")!!
                val distance = "125 m"
                val described = listOf("Dundas Street" to "Buchanan Galleries", path to steps, steps to path)
                    .flatMap { (road, place) ->
                        listOf(
                            strings.get(StringKey.StreetDescriptionRelativeBefore, road, place),
                            strings.get(StringKey.StreetDescriptionRelativeAfter, road, place),
                            strings.get(StringKey.StreetDescriptionRelativeNear, road, place),
                            strings.get(StringKey.StreetDescriptionBetween, road, place, "Hope Street"),
                            strings.get(StringKey.StreetDescriptionUntil, road, distance, place),
                            strings.get(StringKey.StreetDescriptionSince, road, distance, place),
                        )
                    }
                for ((index, text) in described.withIndex()) {
                    // Estonian and Hungarian write "125 m before" with no fixed word, only markers,
                    // so that one is said as a name
                    if (qualifier in listOf("et", "hu") && index % 6 == 4) continue
                    if (!isDescribedPlace(text, strings)) problems += "$qualifier missed: $text"
                }
                for (name in listOf("Tesco", "Milngavie Library", "Main Street", "Costa Coffee", path)) {
                    if (isDescribedPlace(name, strings)) problems += "$qualifier took a name for one: $name"
                }
            }
        } finally {
            Locale.setDefault(originalLocale)
        }
        assertEquals("", problems.joinToString("\n"))
    }

    private companion object {
        val languages = listOf(
            "en", "ar", "bg", "bn", "ca", "cs", "da", "de", "el", "en-rGB", "es", "et", "fa",
            "fi", "fr", "fr-rCA", "ha", "hi", "hr", "hu", "id", "is", "it", "ja", "ko", "lt", "mr",
            "nb", "nl", "pa", "pl", "pt", "pt-rBR", "ro", "ru", "sk", "sl", "sr", "sv", "sw",
            "ta", "te", "th", "tr", "uk", "ur", "vi", "zh-rCN",
        )
    }
}
