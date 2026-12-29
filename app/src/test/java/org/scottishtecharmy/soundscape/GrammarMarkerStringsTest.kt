package org.scottishtecharmy.soundscape

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.i18n.resolveGrammarMarkers
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

/**
 * The article rules in GrammarMarkers.kt recognise the app's own names for ways, and the words its
 * templates put after them. Nothing else would notice if a translation changed one of those and the
 * article quietly disappeared, so this checks every combination in the real strings.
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
    )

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

    @Test
    fun noMarkerIsLeftToBeReadAloud() {
        for (language in articles.keys + listOf("ca", "fr", "fr-rCA", "es", "it", "pt", "pt-rBR")) {
            for ((key, template) in strings(language)) {
                if (!template.contains(Regex("\\{(fr|es|it|pt|ca|sv|da|nb|nl|el):"))) continue
                val spoken = resolveGrammarMarkers(fill(template, "Aa", "Bb", "Cc", "Dd"))
                assertEquals("$language $key: $spoken", false, spoken.contains('{') || spoken.contains('}'))
            }
        }
    }
}
