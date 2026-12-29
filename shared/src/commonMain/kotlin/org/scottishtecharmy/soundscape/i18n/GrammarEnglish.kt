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

// Only the letters that road and cycle route numbers use, and only the words that can follow one:
// «A90 towards Forfar», but not the businesses «DJ55», «AB2T» and «G1 dental».
private val englishRoadNumber = Regex(
    "^(?:[A-FIK-NPR-V]|AP|BR|EN|IC|IP|NCN|RCN|SP|SS)[- ]?[1-9]\\d{0,3}[a-zM]?(?:\\([A-Z]\\))?" +
        "(?=$|,| \\(| (?:to|towards|via|that joins|next to|(?:north|south|east|west)[a-z]*)(?: |$))"
)

// Names that take the article wherever they are. Not "Way", "Bridge" or "River", which are as often
// part of a street name.
private val englishDefinite = Regex(
    "^(?:.+ (?:Line|Railway|Chord|Tramway|Canal|Towpath|Tunnel|Bypass|Motorway))(?=$|,| (?:to|via|that joins|next to) )")

private val englishWaterway = Regex("^.+ (?:River|Water|Burn|Brook|Beck|Stream|Navigation|Cut|Drain|Dyke)$")

/** «River Clyde», but not the streets «River Street» and «River Leven Drive» */
private fun isEnglishWaterway(name: String): Boolean =
    englishWaterway.matches(name) || (name.startsWith("River ") && !hasEnglishStreetWord(name))

private val englishStreetWords = setOf("Road", "Street", "Lane", "Drive", "Crescent", "Terrace", "Gardens",
    "Grove", "Mews", "Loan")
// These can also be something else, unless they come last
private val englishLastStreetWords = setOf("Avenue", "Place", "Court", "Square", "Way", "Close", "View", "Walk",
    "Path", "Row", "Hill", "Bridge")

/** Whether a word after the first shows that [name] is an English street's */
internal fun hasEnglishStreetWord(name: String): Boolean {
    val words = name.split(' ').drop(1).map { it.trimEnd(',') }
    return words.any { it in englishStreetWords } || words.lastOrNull() in englishLastStreetWords
}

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
        val definite = (kind == "en-over" && isEnglishWaterway(name)) || englishRoadNumber.containsMatchIn(name) ||
            englishDefinite.containsMatchIn(name)
        if (definite) "the $name" else name
    }
}
