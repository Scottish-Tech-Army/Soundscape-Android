package org.scottishtecharmy.soundscape

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.i18n.protectName
import org.scottishtecharmy.soundscape.i18n.resolveGrammarMarkers
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

/**
 * The article rules in GrammarMarkers.kt recognise the app's own names for ways, and the words its
 * templates put after them. Nothing else would notice if a translation changed one of those and the
 * article quietly disappeared, so this checks every combination in the real strings. The same goes
 * for the words GrammarCases.kt declines.
 */
class GrammarMarkerStringsTest {

    private val ways = listOf(
        "osm_road", "osm_path", "osm_track", "osm_steps", "osm_motorway", "osm_trunk",
        "osm_bicycle_path", "osm_pedestrian_street", "osm_busway", "osm_bus_guideway", "osm_raceway",
        "osm_crossing", "osm_platform", "osm_pier", "confect_name_pavement",
    )

    private val descriptions = listOf(
        "confect_name_to", "confect_name_via", "confect_name_to_via", "confect_name_joins",
        "confect_name_next_to", "confect_name_to_dead_end", "confect_name_to_dead_end_via",
        "confect_name_to_locked_gate", "confect_name_to_locked_gate_via",
        "confect_name_to_no_access_gate", "confect_name_to_no_access_gate_via",
    ) + listOf(
        "confect_name_via", "confect_name_to_via", "confect_name_to_dead_end_via",
        "confect_name_to_locked_gate_via", "confect_name_to_no_access_gate_via",
    ).flatMap { via -> listOf("steps", "tunnel", "bridge").map { "${via}_$it" } }

    private val articles = mapOf(
        "sv" to listOf("På en ", "På ett "),
        "da" to listOf("På en ", "På et "),
        "nb" to listOf("På en ", "På et "),
        "nl" to listOf("Op een "),
        "el" to listOf("Στον ", "Στο ", "Στα ", "Στη ", "Στην "),
    )

    private fun strings(language: String): Map<String, String> {
        val file = File("../shared/src/commonMain/composeResources/values-$language/strings.xml")
        val nodes = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
            .getElementsByTagName("string")
        return (0 until nodes.length).associate {
            val node = nodes.item(it)
            node.attributes.getNamedItem("name").nodeValue to node.textContent
        }
    }

    private fun fill(template: String, vararg values: String) =
        values.foldIndexed(template) { i, text, value -> text.replace("%${i + 1}\$s", value) }

    @Test
    fun everyUnnamedWayGetsItsArticle() {
        for ((language, expected) in articles) {
            val strings = strings(language)
            val onRoad = strings.getValue("directions_on_road")
            for (way in ways) {
                val name = strings.getValue(way)
                val names = listOf(name) + descriptions.map {
                    resolveGrammarMarkers(fill(strings.getValue(it), name, "Aa", "Bb"))
                }
                for (described in names) {
                    val spoken = resolveGrammarMarkers(fill(onRoad, described))
                    assertTrue("$language $way: $spoken", expected.any { spoken.startsWith(it) })
                    // The way type itself goes small after the article
                    assertTrue("$language $way: $spoken", spoken.substringAfter(' ').first().isLowerCase())
                    if (language == "el") assertTrue(spoken, spoken.split(' ')[1].first().isLowerCase())
                }
            }
        }
    }

    // Places without a name that a way can lead to, beside the way types themselves
    private val places = listOf(
        "osm_main_entrance", "osm_entrance", "osm_bus_stop", "osm_tram_stop", "osm_train_station",
        "osm_subway", "osm_ferry_terminal", "osm_parking_lot", "osm_playground", "osm_recycling_bin",
        "osm_post_box", "osm_park", "osm_garden", "osm_school", "osm_cafe", "osm_gate", "osm_bridge",
        "osm_tunnel", "osm_elevator", "osm_bench", "osm_shelter", "osm_viewpoint", "osm_picnic_table",
        "osm_fountain", "osm_place_of_worship", "osm_church", "osm_grave_yard", "osm_convenience_store",
        "osm_supermarket", "osm_restaurant", "osm_pub", "osm_townhall", "osm_gallery", "osm_university",
        "osm_sports_field", "osm_pitch_soccer", "osm_swimming_pool", "osm_sports_centre", "osm_library",
        "osm_atm", "osm_waste_basket", "osm_pharmacy", "osm_hospital", "osm_hotel", "osm_fuel",
        "osm_police",
    )

    @Test
    fun everyUnnamedWayIsDeclined() {
        for (language in listOf("et", "fi", "sl", "sr", "ta")) {
            val strings = strings(language)
            val templates = listOf("directions_on_road", "stationary_on_way")
            for (way in ways) {
                val name = strings.getValue(way)
                val names = listOf(name) + descriptions.map {
                    resolveGrammarMarkers(fill(strings.getValue(it), name, "Aa", "Bb"))
                }
                for (template in templates) {
                    val bare = resolveGrammarMarkers(fill(strings.getValue(template), name))
                    for (described in names) {
                        val spoken = resolveGrammarMarkers(fill(strings.getValue(template), described))
                        // Neither the undeclined word nor a label in front of it is left
                        val wrong = when (language) {
                            "sl" -> "a $name"
                            "sr" -> "а $name"
                            "ta" -> "$name இல்"
                            "fi" -> "llä $name"
                            else -> "eel $name"
                        }
                        assertEquals("$language $way: $spoken", false, spoken.contains(wrong))
                        // The description doesn't change how the way itself is said
                        if (language == "ta") assertTrue(spoken, spoken.endsWith(bare))
                        else assertTrue("$language $way: $spoken / $bare", spoken.startsWith(bare))
                    }
                }
            }
        }
    }

    @Test
    fun everyUnnamedPlaceIsDeclinedAsADestination() {
        for (language in listOf("et", "sl", "sr")) {
            val strings = strings(language)
            for (place in places + ways) {
                val name = strings.getValue(place)
                // Not things that a way leads to
                if (language == "et" && place in ways && resolveGrammarMarkers("{kuni $name}").startsWith("kuni")) continue
                val spoken = resolveGrammarMarkers(fill(strings.getValue("confect_name_to"), "X", name))
                // Undeclined words keep their capital; a declined one is written small
                assertTrue("$language $place: $spoken", spoken.substringAfterLast("X ").none { it.isUpperCase() })
            }
        }
    }

    /** «वाटेवर, डेड एंडपर्यंत»: the postposition is on the way itself, wherever that is in the description */
    @Test
    fun everyUnnamedWayTakesItsPostposition() {
        for (language in listOf("mr", "pa")) {
            val strings = strings(language)
            val onRoad = strings.getValue("directions_on_road")
            for (way in ways) {
                val name = strings.getValue(way)
                val bare = resolveGrammarMarkers(fill(onRoad, name))
                assertTrue("$language $way: $bare", language == "pa" || !bare.contains(' ') || !bare.endsWith(" वर"))
                for (description in descriptions) {
                    val described = resolveGrammarMarkers(fill(strings.getValue(description), name, "Aa", "Bb"))
                    val spoken = resolveGrammarMarkers(fill(onRoad, described))
                    assertTrue("$language $way $description: $spoken", spoken.startsWith("$bare, ") || spoken.endsWith(bare))
                }
            }
        }
    }

    @Test
    fun everyUnnamedPlaceJoinsItsMarathiPostposition() {
        val strings = strings("mr")
        for (place in places + ways) {
            val spoken = resolveGrammarMarkers(fill(strings.getValue("directions_near_name"), strings.getValue(place)))
            assertEquals("$place: $spoken", false, spoken.endsWith(" जवळ"))
        }
    }

    @Test
    fun everyUnnamedWayGetsItsEnglishArticle() {
        val strings = strings("en-rGB")
        val onRoad = strings.getValue("directions_on_road")
        for (way in ways) {
            val name = strings.getValue(way)
            val bare = resolveGrammarMarkers(fill(onRoad, name))
            assertEquals(if (way == "osm_steps") "On steps" else "On a ${name.lowercase()}", bare)
            for (description in descriptions) {
                val described = resolveGrammarMarkers(fill(strings.getValue(description), name, "Aa", "Bb"))
                val spoken = resolveGrammarMarkers(fill(onRoad, described))
                assertTrue("$way $description: $spoken", spoken.startsWith("On the ${name.lowercase()} "))
            }
        }
    }

    @Test
    fun noMarkerIsLeftToBeReadAloud() {
        for (language in articles.keys + listOf("ca", "fr", "fr-rCA", "es", "it", "pt", "pt-rBR", "et", "fi", "sl", "sr", "ta", "mr", "pa", "en-rGB",
            "pl", "ru", "cs", "sk", "uk", "hr", "is", "ro", "ur", "bn")) {
            for ((key, template) in strings(language)) {
                if (!template.contains(Regex("\\{((fr|es|it|pt|ca|sv|da|nb|nl|el|ta|mr|pa|en|en-over):|(sl|sr|pl|ru|cs|sk|uk|hr|is|ro|el)-|(ur|bn):|kuni |[Tt]eel |[Tt]änaval |[Tt]iellä |[Kk]adulla )"))) continue
                val spoken = resolveGrammarMarkers(fill(template, "Aa", "Bb", "Cc", "Dd"))
                assertEquals("$language $key: $spoken", false, spoken.contains('{') || spoken.contains('}'))
            }
        }
    }

    @Test
    fun namesWithMarkerCharactersDoNotLeaveAMarker() {
        val names = listOf("Craobh {Kroov}", "BMW | Kymco", "}", "{")
        val folders = File("../shared/src/commonMain/composeResources").listFiles { file ->
            file.name.startsWith("values-") && File(file, "strings.xml").exists()
        }!!
        assertTrue(folders.size > 40)
        for (folder in folders) {
            for ((key, template) in strings(folder.name.removePrefix("values-"))) {
                if (!template.contains('{') || !template.contains("\$s")) continue
                for (name in names) {
                    val protected = protectName(name)
                    val spoken = resolveGrammarMarkers(fill(template, protected, protected, protected, protected))
                    val rest = spoken.replace(name, "")
                    assertEquals("${folder.name} $key: $spoken", false, rest.contains(Regex("[{}|\uE000-\uE002]")))
                }
            }
        }
    }

    /** GrammarTables.kt has every word that these languages put after a preposition */
    @Test
    fun everyUnnamedWayAndPlaceIsInItsWordTable() {
        val cases = mapOf(
            "pl" to "gen ins loc acc", "ru" to "gen ins loc acc dat", "cs" to "gen ins loc acc",
            "sk" to "gen ins loc acc", "uk" to "gen ins loc acc", "hr" to "gen ins loc", "is" to "acc dat gen",
            "ro" to "def", "el" to "gen acc",
        )
        for ((language, names) in cases) {
            val strings = strings(language)
            for (key in ways + places) {
                val name = strings.getValue(key)
                if (name == "ATM") continue
                for (case in names.split(' ')) {
                    val spoken = resolveGrammarMarkers("{$language-$case:$name}")
                    // A word that isn't in the table keeps its capital, or its marker
                    val same = spoken == name && name.first().isUpperCase()
                    assertEquals("$language $case $key: $spoken", false, same || spoken.contains('{') || spoken.first().isUpperCase())
                }
            }
        }
    }

    @Test
    fun everyUnnamedWayIsDeclinedInItsDescriptions() {
        for (language in listOf("pl", "ru", "cs", "sk", "uk", "hr", "is", "ro", "it", "es", "ur", "bn")) {
            val strings = strings(language)
            val onRoad = strings.getValue("directions_on_road")
            for (way in ways) {
                val name = strings.getValue(way)
                val bare = resolveGrammarMarkers(fill(onRoad, name))
                val preposition = onRoad.substringBefore('{')
                for (description in descriptions) {
                    val described = resolveGrammarMarkers(fill(strings.getValue(description), name, "Aa", "Bb"))
                    val spoken = resolveGrammarMarkers(fill(onRoad, described))
                    val label = "$language $way $description: $spoken / $bare"
                    when (language) {
                        // The way comes last here, unless something follows it after a comma
                        "ur" -> assertTrue(label, spoken.contains(bare))
                        "bn" -> assertTrue(label, spoken.substringBefore(',').endsWith(bare))
                        // The article depends on the description
                        "ro" -> assertTrue(label, spoken.removePrefix(preposition).first().isLowerCase())
                        else -> assertTrue(label, spoken.startsWith(bare) && bare != preposition + name)
                    }
                }
            }
        }
    }

    @Test
    fun everyUnnamedPlaceTakesItsItalianAndSpanishArticle() {
        val articles = mapOf(
            "it" to listOf("al ", "allo ", "alla ", "all’", "ai ", "agli ", "alle "),
            "es" to listOf("hacia el ", "hacia la ", "hacia las "),
        )
        for ((language, expected) in articles) {
            val strings = strings(language)
            for (key in ways + places) {
                val spoken = resolveGrammarMarkers(fill(strings.getValue("confect_name_to"), "X", strings.getValue(key)))
                    .removePrefix("X ").removePrefix("fino ")
                assertTrue("$language $key: $spoken", expected.any { spoken.startsWith(it) })
            }
        }
    }
}
