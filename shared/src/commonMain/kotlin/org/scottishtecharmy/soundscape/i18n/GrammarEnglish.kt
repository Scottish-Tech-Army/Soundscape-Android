package org.scottishtecharmy.soundscape.i18n

// ---------------------------------------------------------------------------------------------
// UK English: «On {en:%1$s}» adds the article that a name needs.
// ---------------------------------------------------------------------------------------------

// Only the UK strings use this. US English says "along I-80" but UK English "along the M80", and the
// app's own words need an article as well: «On a path», «On the path to Lennox Park».
// «{en-over:%1$s}» is for what is being crossed. That can be a river, whose name («Allander Water»,
// «Auldhouse Burn») would look like a street's anywhere else, but it can also be a road.
private val englishMarker = Regex("\\{(en|en-over):([^{}]+)\\}")

/**
 * The app's own names for ways, and for what they most often pass or lead to, in values-en-rGB.
 * GrammarMarkerStringsTest checks the ways.
 */
private val englishWays = listOf("Road", "Path", "Track", "Steps", "Motorway", "Trunk Road", "Cycle Path",
    "Pedestrian Street", "Busway", "Bus Guideway", "Racing Circuit", "Crossing", "Platform", "Pier", "Pavement",
    "Tunnel", "Bridge", "Car Park")
    .sortedByDescending { it.length }

/** The words that the confect_name_* templates put after a way */
private val englishConnectors = setOf("to", "via", "that", "next")

private val englishRoadNumber = Regex("^[A-Z]{1,3}(?:[- ]?\\d{1,4}[A-Za-z]{0,2})(?:\\([A-Z]\\))?(?=$|,| [(a-z])")

// Names that take the article wherever they are. Not "Way", "Bridge" or "River", which are as often
// part of a street name.
private val englishDefinite = Regex(
    "^(?:.+ (?:Line|Railway|Chord|Tramway|Canal|Towpath|Tunnel|Bypass|Motorway))(?=$|,| (?:to|via|that joins|next to) )")

private val englishWaterway = Regex("^(?:River .+|.+ (?:River|Water|Burn|Brook|Beck|Stream|Navigation|Cut|Drain|Dyke))$")

internal fun resolveEnglishArticles(text: String): String {
    if ('{' !in text) return text
    return englishMarker.replace(text) { match ->
        val (kind, name) = match.destructured
        if (name.startsWith("the ", ignoreCase = true)) return@replace name

        val way = englishWays.firstOrNull {
            name.startsWith(it) && isDescription(name.substring(it.length), englishConnectors)
        }
        if (way != null) {
            val rest = name.substring(way.length)
            return@replace when {
                rest.isNotEmpty() -> "the "
                way == "Steps" -> ""
                else -> "a "
            } + way.lowercase() + rest
        }
        val definite = (kind == "en-over" && englishWaterway.matches(name)) || englishRoadNumber.containsMatchIn(name) ||
            englishDefinite.containsMatchIn(name)
        if (definite) "the $name" else name
    }
}
