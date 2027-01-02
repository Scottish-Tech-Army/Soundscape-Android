package org.scottishtecharmy.soundscape.i18n

// Case endings for the app's own words. A map name reads acceptably undeclined after a preposition
// («Na Main Street», «Main Street இல்»), but the app also puts its own words there when a way or a
// place has no name, and those sound broken: «Na Pešpot» is "onto the footpath", not "on" it.
// Called from [resolveGrammarMarkers].

// ---------------------------------------------------------------------------------------------
// Slovenian and Serbian: «Na {sl-loc:%1$s}» puts the app's own word into the named case.
// ---------------------------------------------------------------------------------------------

// The template names the case its preposition takes: loc, gen, ins or acc. A word in the tables
// below is declined and written small («Na pešpoti do Lennox Park»); everything else, map names
// included, stays as it is.
private val slavicMarker = Regex("\\{(sl|sr)-(loc|gen|ins|acc):([^{}]+)\\}")

/** The forms of a word. Serbian templates never need the instrumental, so it is null there. */
private class Declined(val loc: String, val gen: String, val acc: String, val ins: String? = null) {
    fun form(case: String): String? = when (case) {
        "loc" -> loc
        "gen" -> gen
        "acc" -> acc
        else -> ins
    }
}

/**
 * Declined words by their lowercase name, and the words the confect_name_* templates put straight
 * after a way type. Only those show that a longer text is a description: «Cesta do Moor Road» is
 * one, «Park Tivoli» is a name. GrammarMarkerStringsTest checks both against the translations.
 */
// Only a way has a description, so in Slovenian «Hotel do Chiado» is a name although «do» is a connector.
// Serbian needs no [ways], because its connectors are in Cyrillic.
private class SlavicWords(
    val words: Map<String, Declined>,
    val connectors: Set<String>,
    val ways: Set<String>? = null,
) {
    val longestFirst = words.keys.sortedByDescending { it.length }
}

private val slovenianWords = SlavicWords(
    connectors = setOf("do", "ki", "ob", "brez"),
    ways = setOf(
        "cesta", "pešpot", "steza", "stopnice", "avtocesta", "hitra cesta", "kolesarska pot",
        "ulica za pešce", "avtobusna cesta", "vodena avtobusna proga", "dirkališče", "prehod za pešce",
        "peron", "pomol", "pločnik",
    ),
    words = buildMap {
        // Each helper takes the stem, then any adjective stems, then words that never change
        fun name(adjectives: List<String>, ending: String, noun: String, tail: String) =
            (adjectives.map { it + ending } + noun).joinToString(" ") + tail

        fun feminine(stem: String, vararg adjectives: String, tail: String = "") {
            val adj = adjectives.toList()
            put(name(adj, "a", stem + "a", tail), Declined(
                loc = name(adj, "i", stem + "i", tail),
                gen = name(adj, "e", stem + "e", tail),
                acc = name(adj, "o", stem + "o", tail),
                ins = name(adj, "o", stem + "o", tail)))
        }
        fun masculine(word: String, adjective: String? = null, tail: String = "", stem: String = word, ins: String = "om") {
            val adj = listOfNotNull(adjective)
            put(name(adj, "i", word, tail), Declined(
                loc = name(adj, "em", stem + "u", tail),
                gen = name(adj, "ega", stem + "a", tail),
                acc = name(adj, "i", word, tail),
                ins = name(adj, "im", stem + ins, tail)))
        }
        fun neuter(word: String, adjective: String? = null) {
            val adj = listOfNotNull(adjective)
            val stem = word.dropLast(1)
            put(name(adj, "o", word, ""), Declined(
                loc = name(adj, "em", stem + "u", ""),
                gen = name(adj, "ega", stem + "a", ""),
                acc = name(adj, "o", word, ""),
                ins = name(adj, "im", word + "m", "")))
        }

        // Ways
        put("pešpot", Declined("pešpoti", "pešpoti", "pešpot", "pešpotjo"))
        put("kolesarska pot", Declined("kolesarski poti", "kolesarske poti", "kolesarsko pot", "kolesarsko potjo"))
        put("stopnice", Declined("stopnicah", "stopnic", "stopnice", "stopnicami"))
        listOf("cest", "stez", "avtocest").forEach { feminine(it) }
        feminine("cest", "hitr")
        feminine("cest", "avtobusn")
        feminine("prog", "voden", "avtobusn")
        feminine("ulic", tail = " za pešce")
        feminine("ulic", "stanovanjsk")
        feminine("linij", "trajektn")
        neuter("dirkališče")
        neuter("gradbišče")
        neuter("območje", "stanovanjsk")
        listOf("pločnik", "peron", "pomol").forEach { masculine(it) }
        masculine("prehod", tail = " za pešce")

        // What a way leads to, or passes
        put("most", Declined("mostu", "mostu", "most", "mostom"))
        put("vrata", Declined("vratih", "vrat", "vrata", "vrati"))
        put("klop", Declined("klopi", "klopi", "klop", "klopjo"))
        put("cerkev", Declined("cerkvi", "cerkve", "cerkev", "cerkvijo"))
        put("postaja podzemne železnice", Declined("postaji podzemne železnice", "postaje podzemne železnice",
            "postajo podzemne železnice", "postajo podzemne železnice"))
        listOf("predor", "vhod", "park", "vrt", "supermarket", "bazen", "bankomat", "hotel").forEach { masculine(it) }
        masculine("vhod", "glavn")
        masculine("nabiralnik", "poštn")
        masculine("objekt", "versk")
        masculine("terminal", "trajektn")
        masculine("center", "športn", stem = "centr")
        masculine("zabojnik", tail = " za recikliranje")
        masculine("koš", tail = " za smeti", ins = "em")
        listOf("parkirišče", "pokopališče").forEach { neuter(it) }
        put("zavetje pred dežjem", Declined("zavetju pred dežjem", "zavetja pred dežjem", "zavetje pred dežjem",
            "zavetjem pred dežjem"))
        put("dvigalo", Declined("dvigalu", "dvigala", "dvigalo", "dvigalom"))
        neuter("igrišče", "otrošk")
        neuter("igrišče", "športn")
        neuter("igrišče", "nogometn")
        neuter("postajališče", "avtobusn")
        neuter("postajališče", "tramvajsk")
        listOf("šol", "kavarn", "fontan", "restavracij", "pivnic", "galerij", "univerz", "knjižnic",
            "lekarn", "bolnišnic").forEach { feminine(it) }
        feminine("hiš", "mestn")
        feminine("točk", "razgledn")
        feminine("črpalk", "bencinsk")
        feminine("postaj", "policijsk")
        feminine("postaj", "železnišk")
        feminine("miz", tail = " za piknik")
        feminine("trgovin", tail = " z mešanim blagom")
    },
)

private val serbianWords = SlavicWords(
    connectors = setOf("до", "што", "поред"),
    words = buildMap {
        fun feminine(stem: String, adjective: String? = null, tail: String = "", locStem: String = stem) {
            fun adj(ending: String) = adjective?.let { "$it$ending " }.orEmpty()
            put(adj("а") + stem + "а" + tail, Declined(
                loc = adj("ој") + locStem + "и" + tail,
                gen = adj("е") + stem + "е" + tail,
                acc = adj("у") + stem + "у" + tail))
        }
        fun masculine(word: String, adjective: String? = null, tail: String = "", stem: String = word) {
            fun adj(ending: String) = adjective?.let { "$it$ending " }.orEmpty()
            put(adj("и") + word + tail, Declined(
                loc = adj("ом") + stem + "у" + tail,
                gen = adj("ог") + stem + "а" + tail,
                acc = adj("и") + word + tail))
        }
        fun neuter(word: String, adjective: String? = null, stem: String = word.dropLast(1)) {
            fun adj(ending: String) = adjective?.let { "$it$ending " }.orEmpty()
            put(adj("о") + word, Declined(
                loc = adj("ом") + stem + "у",
                gen = adj("ог") + stem + "а",
                acc = adj("о") + word))
        }

        // Ways
        put("степенице", Declined("степеницама", "степеница", "степенице"))
        listOf("пут", "аутопут", "тротоар", "перон", "пристан").forEach { masculine(it) }
        masculine("пут", "магистралн")
        masculine("пут", tail = " само за аутобусе")
        masculine("прелаз", "пешачк")
        feminine("стаз")
        feminine("стаз", "бициклистичк")
        feminine("стаз", tail = " за ауто-мото трке")
        feminine("зон", "пешачк")
        feminine("улиц", "стамбен")
        feminine("линиј", "трајектн")
        put("вођена аутобуска трака",
            Declined("вођеној аутобуској траци", "вођене аутобуске траке", "вођену аутобуску траку"))
        feminine("пруг", "трамвајск", locStem = "пруз")
        feminine("пруг", "железничк", locStem = "пруз")
        neuter("градилиште")
        neuter("подручје", "стамбен")

        // What a way leads to, or passes
        listOf("тунел", "мост", "улаз", "парк", "врт", "паркинг", "кафић", "лифт", "супермаркет", "мини маркет",
            "ресторан", "паб", "универзитет", "базен", "банкомат", "хотел").forEach { masculine(it) }
        masculine("улаз", "главн")
        masculine("терен", "спортск")
        masculine("терен", "фудбалск")
        masculine("терминал", "трајектн")
        masculine("објекат", "верск", stem = "објект")
        masculine("центар", "спортск", stem = "центр")
        masculine("видиковац", stem = "видиковц")
        masculine("сто", tail = " за пикник", stem = "стол")
        masculine("контејнер", tail = " за рециклажу")
        listOf("игралиште", "гробље").forEach { neuter(it) }
        neuter("сандуче", "поштанск", stem = "сандучет")
        neuter("стајалиште", "аутобуск")
        neuter("стајалиште", "трамвајск")
        listOf("школ", "капиј", "клуп", "надстрешниц", "фонтан", "цркв", "галериј", "болниц")
            .forEach { feminine(it) }
        feminine("библиотек", locStem = "библиотец")
        feminine("апотек", locStem = "апотец")
        feminine("већниц", "градск")
        feminine("пумп", "бензинск")
        feminine("станиц", "железничк")
        feminine("станиц", "полицијск")
        feminine("станиц", tail = " метроа")
        feminine("кант", tail = " за отпатке")
    },
)

internal fun resolveSlavicCases(text: String): String {
    if ('{' !in text) return text
    return slavicMarker.replace(text) { match ->
        val (language, case, name) = match.destructured
        val table = if (language == "sl") slovenianWords else serbianWords
        val lower = name.lowercase()
        val word = table.longestFirst.firstOrNull {
            val connectors = if (table.ways == null || it in table.ways) table.connectors else emptySet()
            lower.startsWith(it) && isDescription(name.substring(it.length), connectors)
        }
        if (word != null) {
            val form = table.words.getValue(word).form(case) ?: return@replace name
            return@replace form + name.substring(word.length)
        }
        // A label in front of a name: «tik za železniško postajo Ashfield»
        for (label in table.longestFirst) {
            if (!lower.startsWith(label)) continue
            val rest = nameAfterLabel(label, name.substring(label.length)) ?: continue
            val form = table.words.getValue(label).form(case) ?: return@replace name
            return@replace form + rest
        }
        name
    }
}

// ---------------------------------------------------------------------------------------------
// Tamil: «{ta:%1$s இல்}» joins the ending to a word written in Tamil.
// ---------------------------------------------------------------------------------------------

// An ending is written apart after a Latin name («Main Street இல்»), but it is part of a Tamil word:
// «சாலை» → «சாலையில்», «தெரு» → «தெருவில்», «பாலம்» → «பாலத்தில்». Only the last word of the name
// takes it, so Tamil street names work as well as the app's own words.
private val tamilMarker = Regex("\\{ta:([^{}]+?)(?: (இலிருந்து|இல்)|-(க்கு|ஐ))\\}")

private const val PULLI = '\u0BCD'
private const val TAMIL_U = '\u0BC1'
private const val TAMIL_CONSONANTS = "கஙசஞடணதநபமயரலவழளறனஜஷஸஹ"
private const val TAMIL_SHORT_SIGNS = "ிுெொ"

// Front vowels (i, ī, e, ē, ai), as signs and as letters: these join with «ய», the others with «வ»
private const val TAMIL_FRONT_VOWELS = "ிீெேைஇஈஎஏஐ"

internal fun resolveTamilCases(text: String): String {
    if ('{' !in text) return text
    return tamilMarker.replace(text) { match ->
        val (name, spaced, hyphenated) = match.destructured
        val asWritten = if (spaced.isNotEmpty()) "$name $spaced" else "$name-$hyphenated"
        val lastWord = name.substringAfterLast(' ')
        val stem = tamilStem(lastWord) ?: return@replace asWritten
        val head = name.dropLast(lastWord.length)
        head + when {
            spaced == "இல்" -> stem + "ில்"
            spaced == "இலிருந்து" -> stem + "ிலிருந்து"
            hyphenated == "ஐ" -> stem + "ை"
            lastWord.last() in TAMIL_FRONT_VOWELS -> lastWord + "க்கு"
            else -> stem + "ுக்கு"
        }
    }
}

/** The form that endings attach to, up to its last consonant, or null if [word] isn't Tamil. */
private fun tamilStem(word: String): String? {
    if (word.length < 2) return null
    val last = word.last()
    val before = word[word.length - 2]
    return when {
        last == PULLI -> {
            val beforeThat = word.getOrNull(word.length - 3)
            when {
                // «பாலம்» → «பாலத்த-», but a borrowed «டிராம்» → «டிராம-»
                before == 'ம' && beforeThat != null && beforeThat in TAMIL_CONSONANTS ->
                    word.dropLast(2) + "த்த"
                // One short syllable doubles its consonant: «கல்» → «கல்ல-»
                isShortSyllable(word.dropLast(2)) -> word + before
                else -> word.dropLast(1)
            }
        }
        last == TAMIL_U -> {
            val start = word.dropLast(2)
            when {
                // «தெரு» keeps its vowel, and so does any word this short
                isShortSyllable(start) || word.endsWith("தெரு") -> word + "வ"
                // «ரோடு» → «ரோட்ட-», «ஆறு» → «ஆற்ற-», but «வண்டு» → «வண்ட-»
                (before == 'ட' || before == 'ற') && start.lastOrNull() != PULLI ->
                    start + before + PULLI + before
                else -> word.dropLast(1)
            }
        }
        last in TAMIL_FRONT_VOWELS -> word + "ய"
        last in TAMIL_CONSONANTS || last in '\u0BBE'..'\u0BCC' -> word + "வ"
        else -> null
    }
}

private fun isShortSyllable(text: String): Boolean =
    (text.length == 1 && (text[0] in TAMIL_CONSONANTS || text[0] in "அஇஉஎஒ")) ||
        (text.length == 2 && text[0] in TAMIL_CONSONANTS && text[1] in TAMIL_SHORT_SIGNS)

// ---------------------------------------------------------------------------------------------
// Marathi, Punjabi and Urdu: «{mr:%1$s|वर}», «{pa:%1$s|'ਤੇ}», «{ur:%1$s|پر}» put a word into the oblique
// before a postposition.
// ---------------------------------------------------------------------------------------------

// The text after the bar is the postposition, with anything that belongs to it («च्या शेजारील»).
// It changes the app's own words: «रस्ता» → «रस्त्यावर», «ਰਸਤਾ» → «ਰਸਤੇ 'ਤੇ». Only the last word of a
// name is looked up, so «गांधी मार्ग» works too, and any other name stays as it is: «Main Street वर».
//
// Some descriptions start with the way («वाट, डेड एंडपर्यंत»). The postposition belongs to the way, not
// to the end of the description, so it goes there: «वाटेवर, डेड एंडपर्यंत».
private val postpositionMarker = Regex("\\{(mr|pa|ur):([^{}|]+)\\|([^{}]+)\\}")

private class PostpositionRules(
    /** The names of ways, which can start a description. GrammarMarkerStringsTest checks them. */
    val ways: Set<String>,
    /** The oblique of the last word of a name, or null if it isn't one we know */
    val oblique: (String) -> String?,
    /** Puts the words that agree with it into the oblique */
    val agree: (String) -> String,
    /** Whether a postposition is written onto a word that [oblique] knows */
    val joined: Boolean,
)

private val marathiOblique: Map<String, String> = buildMap {
    // Unchanged: loanwords, and words in -ी and -ू
    listOf("ट्रॅक", "क्रॉसिंग", "जेट्टी", "लाईन", "स्टेशन", "टर्मिनल", "पेटी", "कचरापेटी", "कॅफे", "गेट", "लिफ्ट",
        "दृश्यबिंदू", "बिंदू", "चर्च", "दफनभूमी", "स्टोअर", "सुपरमार्केट", "रेस्टॉरंट", "पब", "एटीएम", "फार्मसी",
        "हॉटेल", "लॉन्ड्री", "वॉश", "मार्कर", "टाकी", "चौकी", "पार्क", "प्लॅटफॉर्म", "बँक", "रोड").forEach { put(it, it) }
    // Masculine and neuter words in a consonant
    listOf("मार्ग", "महामार्ग", "फलाट", "पदपथ", "प्रवेशद्वार", "स्थानक", "वाहनतळ", "मैदान", "उद्यान", "पूल", "बाक",
        "टेबल", "प्रार्थनास्थळ", "स्थळ", "भवन", "कलादालन", "विद्यापीठ", "क्रीडांगण", "तलाव", "केंद्र", "ग्रंथालय", "रुग्णालय",
        "पंप", "स्मारक", "फलक", "घड्याळ", "कार्यालय", "महाविद्यालय", "न्यायालय", "प्राणिसंग्रहालय", "संग्रहालय", "वकील",
        "स्वच्छतागृह", "स्नानगृह", "सभागृह", "नाट्यगृह", "चित्रपटगृह", "वसतिगृह", "दुकान", "मंदिर", "चौक", "विमानतळ",
        "ठिकाण", "क्षेत्र").forEach { put(it, it + "ा") }
    put("पूल", "पुला")
    // Feminine words in a consonant
    listOf("वाट", "पायवाट", "बाग").forEach { put(it, it + "े") }
    put("इमारत", "इमारती")
    // Words in a vowel
    put("शाळा", "शाळे")
    put("पायऱ्या", "पायऱ्यां")
    put("निवारा", "निवाऱ्या")
    listOf("रस्ता", "बोगदा", "थांबा", "दवाखाना", "पुतळा", "किल्ला", "कारखाना", "दरवाजा", "कारंजे", "ठाणे")
        .forEach { put(it, it.dropLast(1) + "्या") }
}

// Words that agree with the noun: «मुलांचे मैदान» → «मुलांच्या मैदाना-», «असलेले», «रोखणारा»
private val marathiAgreeing = Regex("(?:(च)[ाेी]|(ले)ल[ाे]|(णा)र[ाे])(?= )")

private val punjabiAgreeing = Regex("(?<= |^)(ਦ|ਵਾਲ|ਕੱਚ|ਉੱਚ|ਛੋਟ|ਵੱਖਰ|ਦੋਹਰ)ਾ(?= )")

// Masculine nouns in -ਾ, the only ones that change
private val punjabiOblique = setOf("ਅਦਾਰਾ", "ਅੱਡਾ", "ਆਸਰਾ", "ਕਸਬਾ", "ਕਾਰਖਾਨਾ", "ਕਿਲ੍ਹਾ", "ਕੈਮਰਾ", "ਕੋਠਾ", "ਕੰਢਾ",
    "ਖੋਖਾ", "ਖੰਭਾ", "ਚਸ਼ਮਾ", "ਝਰਨਾ", "ਡਾਕਖਾਨਾ", "ਡੱਬਾ", "ਤਖ਼ਤਾ", "ਤਬੇਲਾ", "ਦਰਵਾਜ਼ਾ", "ਨਕਸ਼ਾ", "ਪਖਾਨਾ", "ਫੁਹਾਰਾ",
    "ਭੱਠਾ", "ਮਕਬਰਾ", "ਮਲਬਾ", "ਮੁਹੱਲਾ", "ਰਸਤਾ", "ਲਾਂਘਾ", "ਵਾੜਾ")

private val marathiPostpositions = PostpositionRules(
    ways = setOf("रस्ता", "वाट", "ट्रॅक", "पायऱ्या", "द्रुतगती मार्ग", "मुख्य महामार्ग", "सायकल मार्ग", "पादचारी रस्ता",
        "बस रस्ता", "मार्गदर्शित बस मार्ग", "शर्यतीचा मार्ग", "पादचारी क्रॉसिंग", "फलाट", "जेट्टी", "पदपथ"),
    oblique = { marathiOblique[it] },
    agree = { text ->
        marathiAgreeing.replace(text) { match ->
            val (genitive, participle, agent) = match.destructured
            when {
                genitive.isNotEmpty() -> "च्या"
                participle.isNotEmpty() -> "लेल्या"
                else -> agent + "ऱ्या"
            }
        }
    },
    joined = true,
)

private val punjabiPostpositions = PostpositionRules(
    ways = setOf("ਸੜਕ", "ਪੈਦਲ ਰਸਤਾ", "ਕੱਚਾ ਰਸਤਾ", "ਪੌੜੀਆਂ", "ਮੋਟਰਵੇ", "ਮੁੱਖ ਸੜਕ", "ਸਾਈਕਲ ਰਸਤਾ", "ਪੈਦਲ ਗਲੀ",
        "ਬੱਸ ਮਾਰਗ", "ਬੱਸ ਗਾਈਡਵੇ", "ਰੇਸ ਟਰੈਕ", "ਪੈਦਲ ਲਾਂਘਾ", "ਪਲੇਟਫ਼ਾਰਮ", "ਜੈੱਟੀ", "ਫੁੱਟਪਾਥ"),
    oblique = { word ->
        when {
            word in punjabiOblique -> word.dropLast(1) + "ੇ"
            word.isNotEmpty() && word.last() in '\u0A00'..'\u0A7F' -> word
            else -> null
        }
    },
    agree = { text -> punjabiAgreeing.replace(text) { it.groupValues[1] + "ੇ" } },
    joined = false,
)

// Nouns in -ہ or -اں change. The others are here because a «کا» before them does: «بچوں کے پارک تک».
private val urduOblique = mapOf("راستہ" to "راستے", "فوارہ" to "فوارے", "سیڑھیاں" to "سیڑھیوں",
    "پارک" to "پارک", "میدان" to "میدان", "مرکز" to "مرکز")

private val urduPostpositions = PostpositionRules(
    ways = setOf("سڑک", "راستہ", "ٹریک", "سیڑھیاں", "موٹروے", "مرکزی شاہراہ", "سائیکل کا راستہ", "پیدل سڑک",
        "بس وے", "بس گائیڈ وے", "ریس ٹریک", "پیدل کراسنگ", "پلیٹ فارم", "جیٹی", "فٹ پاتھ"),
    oblique = { urduOblique[it] },
    agree = { text ->
        val head = text.substringBeforeLast(' ', "")
        // Only the «کا» that belongs to this noun, which is the last one
        val at = head.lastIndexOf(" کا")
        if (at >= 0 && head.getOrElse(at + 3) { ' ' } == ' ') text.replaceRange(at, at + 3, " کے") else text
    },
    joined = false,
)

internal fun resolvePostpositions(text: String): String {
    if ('{' !in text) return text
    return postpositionMarker.replace(text) { match ->
        val (language, name, postposition) = match.destructured
        val rules = when (language) {
            "mr" -> marathiPostpositions
            "pa" -> punjabiPostpositions
            else -> urduPostpositions
        }
        val separator = if (language == "ur") "، " else ", "

        val way = name.substringBefore(separator)
        // In Urdu the way can come after what it leads to: «Lennox Park تک راستہ، بذریعہ پل»
        val isWay = way in rules.ways || (language == "ur" && rules.ways.any { way.endsWith(" $it") })
        if (way.length < name.length && isWay) {
            val next = text.getOrNull(match.range.last + 1)
            // The rest of the description now ends the phrase, so it needs a comma after it
            val comma = if (next == ' ') separator.trim() else ""
            rules.attach(way, postposition) + name.substring(way.length) + comma
        } else {
            rules.attach(name, postposition)
        }
    }
}

private fun PostpositionRules.attach(name: String, postposition: String): String {
    val lastWord = name.substringAfterLast(' ')
    val declined = oblique(lastWord) ?: return "$name $postposition"
    return agree(name.dropLast(lastWord.length) + declined) + (if (joined) "" else " ") + postposition
}
