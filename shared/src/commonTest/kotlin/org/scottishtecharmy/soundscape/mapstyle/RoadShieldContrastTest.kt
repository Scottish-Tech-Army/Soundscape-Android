package org.scottishtecharmy.soundscape.mapstyle

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlin.math.pow
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** The road numbers on the map have to be readable on their shields, whatever the theme. */
class RoadShieldContrastTest {

    private val white = "rgba(255, 255, 255, 1.00)"
    private val black = "rgba(0, 0, 0, 1.00)"

    /** The text color of [layer] in the map style for a theme with these colors. */
    private fun textColor(layer: String, foreground: String, background: String): String {
        val style = buildMapStyle(
            theme = AccessibleTheme,
            spritePath = "",
            glyphsPath = "",
            tileSourceUrl = "",
            overrides = accessibleLayerOverrides(foreground, background),
            symbolForegroundColor = foreground,
            symbolBackgroundColor = background,
        )
        return Json.parseToJsonElement(style.json).jsonObject["layers"]!!.jsonArray
            .map { it.jsonObject }
            .single { it["id"]!!.jsonPrimitive.content == layer }["paint"]!!
            .jsonObject["text-color"]!!.jsonPrimitive.content
    }

    /** Contrast ratio of an opaque color to white, as WCAG 2 defines it. */
    private fun contrastWithWhite(rgba: String): Double {
        val (r, g, b) = rgba.removePrefix("rgba(").split(",").take(3).map {
            val channel = it.trim().toDouble() / 255
            if (channel <= 0.04045) channel / 12.92 else ((channel + 0.055) / 1.055).pow(2.4)
        }
        return 1.05 / (0.2126 * r + 0.7152 * g + 0.0722 * b + 0.05)
    }

    @Test
    fun roadNumbersAreReadableOnTheirWhiteShields() {
        for ((foreground, background) in listOf(black to white, white to black)) {
            val ratio = contrastWithWhite(textColor("road_shield", foreground, background))
            // 7:1 is WCAG's enhanced contrast (AAA)
            assertTrue(ratio >= 7.0, "Contrast is only $ratio with foreground $foreground")
        }
    }

    @Test
    fun otherLabelsStillFollowTheTheme() {
        assertEquals(white, textColor("road_label", foreground = white, background = black))
        assertEquals(black, textColor("road_label", foreground = black, background = white))
    }
}
