package org.scottishtecharmy.soundscape.i18n

// The offline geocoder names a place that has no name of its own by where it is: «On Dundas Street
// near Buchanan Galleries». That text is a whole phrase, with its own preposition, and it becomes
// the name of a marker saved there. A template that puts a name after a preposition then says it
// twice: «Beacon set on On Dundas Street near…», «Sinalizador definido em Na Dundas Street».

/** The templates that the geocoder writes such a description with */
private val descriptionKeys = listOf(
    StringKey.StreetDescriptionRelativeBefore,
    StringKey.StreetDescriptionRelativeAfter,
    StringKey.StreetDescriptionRelativeNear,
    StringKey.StreetDescriptionBetween,
    StringKey.StreetDescriptionUntil,
    StringKey.StreetDescriptionSince,
)

private val templatePart = Regex(
    "%\\d+\\$[sd]" +              // a placeholder
        "|\\{[a-z]{2}(?:-[a-z]{3})?:[^{}]*\\}" + // a grammar marker that names its language
        "|\\S*\\{[^{}]*\\}\\S*" +    // a grammar marker, with what is written onto it: «'{A}»
        "|\\S*\\([^()\\s]*\\)\\S*" + // a choice the app makes: «a(z)», «을(를)»
        "|\\s+",
)

// «{fr:Sur %1$s}», «{pl-loc:%1$s}», «{mr:%1$s|वर}»: the language, what is inside, and a postposition
private val languageMarker = Regex("^\\{[a-z]{2}(?:-[a-z]{3})?:([^{}|]*)(?:\\|([^{}]*))?\\}$")
private val placeholder = Regex("%\\d+\\$[sd]")

/**
 * A pattern for the texts that [template] can turn into. The fixed words have to be there, and a
 * placeholder is anything. A grammar marker changes its words to suit the name: a short word can
 * become another («de» → «du», «Su» → «Sugli»), a longer one stays («entre»), and a marker that
 * names no language rewrites everything inside it («{Tiellä %1$s}» → «Polulla»).
 */
internal fun descriptionPattern(template: String): Regex? {
    val pattern = StringBuilder("^")
    var fixed = 0
    fun anything() {
        if (!pattern.endsWith(".*")) pattern.append(".*")
    }
    fun literal(text: String) {
        if (text.isEmpty()) return
        pattern.append(Regex.escape(text))
        fixed += text.count { it.isLetter() }
    }
    fun words(text: String, changeable: Boolean) {
        var at = 0
        var joined = false
        var afterName = false
        fun word(word: String, joinedAfter: Boolean) {
            when {
                word.isEmpty() -> Unit
                // An ending changes with the name it is written onto: «%1$s-এর» → «পথের»,
                // «%1$s இல்» → «நடைவழியில்»
                changeable && (joined || joinedAfter || afterName) -> pattern.append("\\S*")
                // So does a short word before it, and the Greek «Στην» → «Στο», «Στα»
                changeable && (word.length <= 2 || word.startsWith("Στ") || word.startsWith("στ")) ->
                    pattern.append("\\S+")
                else -> literal(word)
            }
        }
        for (match in Regex("%\\d+\\$[sd]|\\s+").findAll(text)) {
            val isSpace = match.value.isBlank()
            word(text.substring(at, match.range.first), joinedAfter = !isSpace)
            at = match.range.last + 1
            joined = !isSpace
            if (!isSpace) afterName = true
            if (isSpace) pattern.append("\\s*") else anything()
        }
        word(text.substring(at), joinedAfter = false)
    }
    var at = 0
    for (match in templatePart.findAll(template)) {
        literal(template.substring(at, match.range.first))
        at = match.range.last + 1
        val marker = languageMarker.find(match.value)
        when {
            match.value.isBlank() -> pattern.append("\\s+")
            marker != null && !placeholder.containsMatchIn(match.value) -> anything()
            marker != null -> {
                words(marker.groupValues[1], changeable = true)
                // A postposition may be written onto the word before it
                if (marker.groupValues[2].isNotEmpty()) {
                    pattern.append("\\s*")
                    words(marker.groupValues[2], changeable = false)
                }
            }
            else -> anything()
        }
    }
    literal(template.substring(at))
    // A template with no words of its own would match every name
    if (fixed < 2) return null
    return Regex(pattern.append('$').toString(), RegexOption.IGNORE_CASE)
}

/**
 * Whether [name] is a description that the geocoder wrote in the current language. One written in
 * another language, before the app's language was changed, isn't recognised, and is said as a name.
 */
fun isDescribedPlace(name: String, localized: LocalizedStrings): Boolean =
    descriptionKeys.any { key ->
        localized.template(key)?.let { descriptionPattern(it) }?.matches(name.trim()) == true
    }
