package org.scottishtecharmy.soundscape.i18n

/**
 * Resolves the "either form" markers that translators write when a word's form depends on the
 * text a placeholder is replaced with, e.g. Hungarian «a(z) %1$s», Korean «%1$s을(를)»,
 * Turkish «%1$s'{DA}», Finnish «{Tiellä %1$s}», Estonian «{Tänaval %1$s}», the Romance
 * «le long {fr:de %1$s}», the Germanic «{sv:På %1$s}», the Greek «{el:Στην %1$s}», the Slovenian
 * «Na {sl-loc:%1$s}», the Marathi «{mr:%1$s|वर}» or the UK English «On {en:%1$s}».
 *
 * A translation can't pick the right form because it doesn't know the street or place name that
 * will be filled in, so it writes both. On screen that's merely awkward, but a screen reader
 * reads the brackets out, so this runs on the formatted text, where the name is known, and keeps
 * only the form that fits.
 *
 * The markers only occur in the languages that use them, so this needs no language check and
 * leaves every other language untouched.
 */
fun resolveGrammarMarkers(text: String): String = resolveGrammarMarkersWithTowns(text, emptyList())

/**
 * [resolveGrammarMarkers] for text with the names of [towns] or districts filled in, which take
 * different articles from streets: «na Ponte Vasco da Gama», but «em Ponte de Lima».
 */
fun resolveGrammarMarkersWithTowns(text: String, towns: List<TownName>): String {
    if ('(' !in text && '{' !in text) return restoreNames(text)
    val hungarian = resolveHungarianArticles(resolveHungarianTerminative(resolveHungarianRoadCase(text)))
    val articles = resolveGreekArticles(resolveGermanicArticles(resolveRomanceArticles(hungarian, towns)))
    val finnic = resolveEstonianTerminative(resolveEstonianRoadCase(resolveFinnishRoadCase(articles)))
    val slavic = resolveWordTables(resolveSlavicCases(resolveEnglishArticles(finnic)))
    val cases = resolvePostpositions(resolveBengaliEndings(resolveTamilCases(slavic)))
    return restoreNames(resolveTurkishSuffixes(resolveKoreanParticles(cases)))
}

// Stand-ins, from the private use area, for the characters that the markers are written with
private const val NAME_OPEN = '\uE000'
private const val NAME_CLOSE = '\uE001'
private const val NAME_BAR = '\uE002'

/**
 * Hides the characters that markers are written with in a [name] that is about to fill a
 * placeholder. A restaurant called «Craobh {Kroov}» or a shop called «BMW | Kymco» would otherwise
 * stop the marker around it from being found, and it would be read aloud. [resolveGrammarMarkers]
 * puts them back.
 */
fun protectName(name: String): String =
    name.replace('{', NAME_OPEN).replace('}', NAME_CLOSE).replace('|', NAME_BAR)

/** [protectName] for everything that is filled into a string */
internal fun protectNames(args: Array<out Any?>): Array<Any> = Array(args.size) {
    when (val arg = args[it]) {
        null -> ""
        is String -> protectName(arg)
        is TownName -> arg.copy(name = protectName(arg.name))
        else -> arg
    }
}

private fun restoreNames(text: String): String =
    text.replace(NAME_OPEN, '{').replace(NAME_CLOSE, '}').replace(NAME_BAR, '|')

// ---------------------------------------------------------------------------------------------
// Hungarian: «a(z)» becomes «az» before a vowel sound and «a» otherwise.
// ---------------------------------------------------------------------------------------------

private val hungarianArticle = Regex("([Aa])\\(z\\)")
private const val HUNGARIAN_VOWELS = "aáeéiíoóöőuúüű"

// Letters whose Hungarian names start with a vowel sound (ef, el, em, en, er, es, iksz,
// ipszilon), which is how an abbreviation or road number such as «M7» is read.
private const val HUNGARIAN_VOWEL_LETTER_NAMES = "AÁEÉIÍOÓÖŐUÚÜŰFLMNRSXY"

// Punctuation that can sit between the article and the word it belongs to.
private const val OPENING_PUNCTUATION = "\"'„“”‚‘’«»([{$NAME_OPEN"

internal fun resolveHungarianArticles(text: String): String =
    hungarianArticle.replace(text) { match ->
        val start = match.range.first
        if (start > 0 && text[start - 1].isLetter()) return@replace match.value
        val article = match.groupValues[1]
        if (takesAz(text, match.range.last + 1)) article + "z" else article
    }

private fun takesAz(text: String, from: Int): Boolean {
    var i = from
    while (i < text.length && (text[i].isWhitespace() || text[i] in OPENING_PUNCTUATION)) i++
    if (i >= text.length) return false
    val first = text[i]
    return when {
        first.isDigit() -> hungarianNumberStartsWithVowel(text.drop(i).takeWhile { it.isDigit() })
        !first.isLetter() -> false
        // An abbreviation, a lone letter or a road number is read letter by letter.
        first.isUpperCase() && text.getOrNull(i + 1)?.isLowerCase() != true ->
            first in HUNGARIAN_VOWEL_LETTER_NAMES
        else -> first.lowercaseChar() in HUNGARIAN_VOWELS
    }
}

/**
 * Whether a number's spoken form starts with a vowel: egy (1), ezer (1000), egymillió, and
 * everything starting öt (5, 50-59, 500-599, 5000...). Ten to nineteen (tíz, tizen-) and the
 * hundreds (száz) don't, so only the leading group of three digits matters.
 */
private fun hungarianNumberStartsWithVowel(digits: String): Boolean {
    if (digits.isEmpty() || digits[0] == '0') return false
    val leadingGroup = digits.take((digits.length - 1) % 3 + 1)
    return leadingGroup == "1" || leadingGroup[0] == '5'
}

// Hungarian street names carry their street type («Andrássy út», «Váci utca», «Deák tér»), so a
// template can't add its own «úton» ("on the road") without saying it twice: «az Andrássy út úton».
// «%1$s{úton}» puts the name's own street word into the case the sentence needs instead
// («az Andrássy úton», «a Váci utcán», «a Deák téren»). A route number is named with the
// adjectival suffix, «az M7-es úton», «a 8-as úton» (see [hungarianNumberSuffix]). Any other name
// without a known street word (a foreign name) keeps the plain « úton», which is what the
// templates said before, so nothing reads worse than it did.
private val hungarianRoadCase = Regex("\\{úton\\}")

// Street words as they end a name, with the form "on/in it" takes. Matched against the end of the
// name's last word, longest first, so compounds work too («Nagykörút», «Kőhíd», «Pincesor») and
// «alagút» (a tunnel: in it, not on it) wins over «út». Measured against the Budapest extract
// (2026-09): these cover 95% of the 16,094 distinct street names, and most of the rest are Slovak
// names across the border. Unnamed ways get the class name («Ösvény», «Gyalogút», «Autópálya»,
// «Főútvonal», «Lakóterület»), which is covered too.
private val hungarianStreetWords = mapOf(
    "utca" to "utcán", "út" to "úton", "útja" to "útján", "körút" to "körúton",
    "sugárút" to "sugárúton", "alagút" to "alagútban", "tér" to "téren", "tere" to "terén",
    "köz" to "közön", "sor" to "soron", "fasor" to "fasoron", "sétány" to "sétányon",
    "dűlő" to "dűlőn", "lépcső" to "lépcsőn", "lejtő" to "lejtőn", "híd" to "hídon",
    "hídja" to "hídján", "rakpart" to "rakparton", "part" to "parton", "park" to "parkban",
    "lakópark" to "lakóparkban", "liget" to "ligetben", "kert" to "kertben", "udvar" to "udvarban",
    "telep" to "telepen", "negyed" to "negyedben", "terület" to "területen", "hely" to "helyen",
    "ösvény" to "ösvényen", "ösvénye" to "ösvényén", "járó" to "járón", "körönd" to "köröndön",
    "pálya" to "pályán", "vonal" to "vonalon", "korzó" to "korzón", "sziget" to "szigeten",
    "gát" to "gáton", "domb" to "dombon", "hegy" to "hegyen", "szél" to "szélen",
    "terasz" to "teraszon", "csapás" to "csapáson", "tanya" to "tanyán", "major" to "majorban",
    "völgy" to "völgyben", "rév" to "réven", "összekötő" to "összekötőn",
)
private val hungarianStreetWordsLongestFirst = hungarianStreetWords.keys.sortedByDescending { it.length }

internal fun resolveHungarianRoadCase(text: String): String {
    if ("{úton}" !in text) return text
    val out = StringBuilder()
    var last = 0
    for (match in hungarianRoadCase.findAll(text)) {
        val before = text.substring(last, match.range.first)
        val word = before.takeLastWhile { it.isLetter() }
        val lower = word.lowercase()
        val key = hungarianStreetWordsLongestFirst.firstOrNull { lower.endsWith(it) }
        if (key == null) {
            out.append(before)
            if (before.lastOrNull()?.isDigit() == true) {
                out.append(hungarianNumberSuffix(before.takeLastWhile { it.isDigit() }))
            }
            out.append(" úton")
        } else {
            val stem = before.dropLast(key.length)
            var form = hungarianStreetWords.getValue(key)
            // A whole-word match keeps the name's capital: an unnamed «Ösvény» becomes «Ösvényen».
            if (key.length == word.length && word[0].isUpperCase()) {
                form = form.replaceFirstChar { it.uppercaseChar() }
            }
            out.append(stem).append(form)
        }
        last = match.range.last + 1
    }
    return out.append(text.substring(last)).toString()
}

/**
 * The adjectival suffix a number takes when it names a road: «M7-es», «8-as», «M5-ös», «6-os»,
 * «M0-s». Vowel harmony follows the last word said, which is the last non-zero digit's word:
 * the units (egy, kettő, három…), else the tens (tíz, húsz, harminc…), else száz (-as) or
 * ezer (-es).
 */
internal fun hungarianNumberSuffix(digits: String): String {
    val number = digits.trimStart('0')
    if (number.isEmpty()) return "-s" // nulla
    val units = number.last()
    if (units != '0') return "-" + HUNGARIAN_UNITS_SUFFIX.getValue(units)
    val tens = number.getOrNull(number.length - 2) ?: '0'
    if (tens != '0') return "-" + HUNGARIAN_TENS_SUFFIX.getValue(tens)
    val hundreds = number.getOrNull(number.length - 3) ?: '0'
    return if (hundreds != '0') "-as" else "-es" // száz, ezer
}

// egy, kettő, három, négy, öt, hat, hét, nyolc, kilenc
private val HUNGARIAN_UNITS_SUFFIX = mapOf(
    '1' to "es", '2' to "es", '3' to "as", '4' to "es", '5' to "ös",
    '6' to "os", '7' to "es", '8' to "as", '9' to "es",
)

// tíz, húsz, harminc, negyven, ötven, hatvan, hetven, nyolcvan, kilencven
private val HUNGARIAN_TENS_SUFFIX = mapOf(
    '1' to "es", '2' to "as", '3' to "as", '4' to "es", '5' to "es",
    '6' to "as", '7' to "es", '8' to "as", '9' to "es",
)

// «%3$s{-ig}» is the terminative ("as far as X"), which Hungarian writes onto the name itself:
// a final a/e lengthens («Váci utcáig», «Hősök teréig», «Astoriáig»), any other letter just
// takes «ig» («Deák Ferenc térig»), and only a number or abbreviation keeps the hyphen («M7-ig»).
private val hungarianTerminative = Regex("\\{-ig\\}")

internal fun resolveHungarianTerminative(text: String): String {
    if ("{-ig}" !in text) return text
    val out = StringBuilder()
    var last = 0
    for (match in hungarianTerminative.findAll(text)) {
        val before = text.substring(last, match.range.first)
        val word = before.takeLastWhile { it.isLetterOrDigit() }
        val abbreviation = word.length >= 2 && word.all { it.isUpperCase() || it.isDigit() }
        when {
            word.isEmpty() || word.last().isDigit() || abbreviation -> out.append(before).append("-ig")
            word.last() == 'a' -> out.append(before.dropLast(1)).append("áig")
            word.last() == 'e' -> out.append(before.dropLast(1)).append("éig")
            else -> out.append(before).append("ig")
        }
        last = match.range.last + 1
    }
    return out.append(text.substring(last)).toString()
}

// ---------------------------------------------------------------------------------------------
// Korean: particles whose form depends on whether the preceding syllable ends in a consonant.
// ---------------------------------------------------------------------------------------------

/** One marker form and the particle it becomes after a consonant or a vowel. */
private class KoreanParticle(
    val afterConsonant: String,
    val afterVowel: String,
    val afterRieul: String = afterConsonant,
    val fallback: String,
)

// Each marker falls back to the form written outside the brackets when the preceding text gives
// no clue (a symbol, Hanja, or no text at all), which is the form the translator wrote first.
private val koreanParticles = mapOf(
    "을(를)" to KoreanParticle("을", "를", fallback = "을"),
    "를(을)" to KoreanParticle("을", "를", fallback = "를"),
    "이(가)" to KoreanParticle("이", "가", fallback = "이"),
    "가(이)" to KoreanParticle("이", "가", fallback = "가"),
    "은(는)" to KoreanParticle("은", "는", fallback = "은"),
    "는(은)" to KoreanParticle("은", "는", fallback = "는"),
    "과(와)" to KoreanParticle("과", "와", fallback = "과"),
    "와(과)" to KoreanParticle("과", "와", fallback = "와"),
    // 로 follows a vowel and also ㄹ: 서울로, not 서울으로.
    "(으)로" to KoreanParticle("으로", "로", afterRieul = "로", fallback = "로"),
    // The copula, as in (이)라는 / (이)나 / (이)며: 이 after a consonant, dropped after a vowel.
    "(이)" to KoreanParticle("이", "", fallback = ""),
)

private val koreanMarker = Regex(koreanParticles.keys.joinToString("|") { Regex.escape(it) })

private enum class FinalSound { Vowel, Consonant, Rieul }

internal fun resolveKoreanParticles(text: String): String =
    koreanMarker.replace(text) { match ->
        val particle = koreanParticles.getValue(match.value)
        when (finalSoundBefore(text, match.range.first)) {
            FinalSound.Vowel -> particle.afterVowel
            FinalSound.Consonant -> particle.afterConsonant
            FinalSound.Rieul -> particle.afterRieul
            null -> particle.fallback
        }
    }

private const val CLOSING_PUNCTUATION = "\"'”’»)]}」』〉》$NAME_CLOSE"

private fun finalSoundBefore(text: String, end: Int): FinalSound? {
    var i = end - 1
    while (i >= 0 && text[i] in CLOSING_PUNCTUATION) i--
    if (i < 0) return null
    val last = text[i]
    return when {
        last in '가'..'힣' -> when ((last - '가') % 28) {
            0 -> FinalSound.Vowel
            8 -> FinalSound.Rieul
            else -> FinalSound.Consonant
        }
        last.isDigit() -> koreanNumberFinalSound(text.substring(0, i + 1).takeLastWhile { it.isDigit() })
        last in 'A'..'Z' || last in 'a'..'z' ->
            latinFinalSound(text.substring(0, i + 1).takeLastWhile { it in 'A'..'Z' || it in 'a'..'z' })
        else -> null
    }
}

/**
 * Numbers are read in Sino-Korean: the last non-zero digit decides (일 칠 팔 end in ㄹ; 영 삼 육
 * in another consonant; 이 사 오 구 in a vowel), unless the number ends in zeros, in which case it
 * ends on 십, 백, 천 or 만, all consonants.
 */
private fun koreanNumberFinalSound(digits: String): FinalSound {
    if (digits.length > 1 && digits.last() == '0') return FinalSound.Consonant
    return when (digits.last()) {
        '1', '7', '8' -> FinalSound.Rieul
        '0', '3', '6' -> FinalSound.Consonant
        else -> FinalSound.Vowel
    }
}

/**
 * Latin text is read either as letter names (an abbreviation such as «KTX», or a single letter)
 * or as a loanword. Letter names ending in a consonant are 엘 and 알 (ㄹ), 엠 and 엔. Loanwords are
 * approximated by their spelling: -l is ㄹ (홀), -m, -n and -ng are consonants (메인, 링), and
 * almost everything else gains a final vowel in Korean (파크, 스트리트, 센터).
 */
private fun latinFinalSound(word: String): FinalSound {
    val last = word.last()
    if (word.length == 1 || word.all { it.isUpperCase() }) {
        return when (last.uppercaseChar()) {
            'L', 'R' -> FinalSound.Rieul
            'M', 'N' -> FinalSound.Consonant
            else -> FinalSound.Vowel
        }
    }
    return when (last.lowercaseChar()) {
        'l' -> FinalSound.Rieul
        'm', 'n' -> FinalSound.Consonant
        'g' -> if (word.lowercase().endsWith("ng")) FinalSound.Consonant else FinalSound.Vowel
        else -> FinalSound.Vowel
    }
}

// ---------------------------------------------------------------------------------------------
// Turkish: case suffixes follow the vowel harmony and final sound of the word they attach to.
// ---------------------------------------------------------------------------------------------

// Translators write the suffix in the archiphoneme notation Turkish grammars use, where the
// capitals are the letters that change: '{DA} (locative), '{DAn} (ablative), '{A} (dative),
// '{I} (accusative) and '{In} (genitive).
private val turkishSuffix = Regex("(['’])\\{(DAn|DA|A|In|I)\\}")

private const val TURKISH_VOWELS = "aeıioöuü"
private const val TURKISH_BACK_VOWELS = "aıou"
private const val TURKISH_VOICELESS = "fstkçşhp"

/** Lowercases with Turkish dotted and dotless i, which the default lowercase() gets wrong. */
private fun turkishLowercase(text: String): String =
    text.replace('I', 'ı').replace('İ', 'i').lowercase()

internal fun resolveTurkishSuffixes(text: String): String =
    turkishSuffix.replace(text) { match ->
        val apostrophe = match.groupValues[1]
        val stem = turkishStem(text, match.range.first)
        apostrophe + turkishSuffixFor(match.groupValues[2], stem)
    }

/**
 * What the suffix attaches to, as Turkish would say it: [spoken] is the word whose sounds decide
 * the suffix, and [possessive] is set for names like «Atatürk Caddesi», whose final possessive
 * ending takes an extra n («Caddesi'nde», not «Caddesi'de»).
 */
private class TurkishStem(val spoken: String, val possessive: Boolean)

private fun turkishStem(text: String, end: Int): TurkishStem? {
    var i = end
    while (i > 0 && text[i - 1] in CLOSING_PUNCTUATION) i--
    val before = text.substring(0, i)
    // A street-type abbreviation is read in full: «Bağdat Cd.» is «Bağdat Caddesi».
    if (before.endsWith('.')) {
        val abbreviation = before.dropLast(1).takeLastWhile { it.isLetter() }
        val full = turkishStreetAbbreviations[turkishLowercase(abbreviation)]
        if (full != null) return TurkishStem(full, possessive = true)
    }
    val digits = before.takeLastWhile { it.isDigit() }
    if (digits.isNotEmpty()) return TurkishStem(turkishNumberLastWord(digits), possessive = false)
    val word = before.takeLastWhile { it.isLetter() }
    if (word.isEmpty()) return null
    val lower = turkishLowercase(word)
    // An abbreviation is read letter by letter: TRT'ye (te), ABD'de (de).
    if (word.length == 1 || (word.length <= 4 && word.all { it.isUpperCase() })) {
        return TurkishStem(turkishLetterName(lower.last()), possessive = false)
    }
    // An English street word with a silent last letter takes the suffix by its sound
    englishStreetWordsInTurkish[lower]?.let { return TurkishStem(it, possessive = false) }
    return TurkishStem(lower, possessive = isTurkishPossessive(lower))
}

// How a Turkish speaker says the English street words whose spelling ends in a letter that isn't
// heard. By spelling, «Thornwood Drive'ye giden» and «Thornwood Place'ye» came out, for «Drive'a»
// and «Place'e». Words that end as they sound (Road, Street, Crescent) need nothing.
private val englishStreetWordsInTurkish = mapOf(
    "drive" to "drayv", "place" to "pleys", "avenue" to "avenyu", "lane" to "leyn",
    "square" to "skuer", "terrace" to "teris", "close" to "kloz", "gate" to "geyt", "grove" to "grov",
)

/**
 * The last word of a number as spoken: 3 üç, 40 kırk, 100 yüz, 2000 iki bin. Only that word
 * matters to the suffix («40'ta», «2000'de»).
 */
private fun turkishNumberLastWord(digits: String): String {
    val number = digits.trimStart('0')
    if (number.isEmpty()) return "sıfır"
    val units = listOf("bir", "iki", "üç", "dört", "beş", "altı", "yedi", "sekiz", "dokuz")
    val tens = listOf("on", "yirmi", "otuz", "kırk", "elli", "altmış", "yetmiş", "seksen", "doksan")
    val last = number.last() - '0'
    if (last != 0) return units[last - 1]
    if (number.length >= 2 && number[number.length - 2] != '0') {
        return tens[number[number.length - 2] - '1']
    }
    if (number.length >= 3 && number[number.length - 3] != '0') return "yüz"
    // Ends in 000: the last non-zero group of three names the power.
    val trailingZeros = number.length - number.trimEnd('0').length
    return when (trailingZeros / 3) {
        1 -> "bin"
        2 -> "milyon"
        3 -> "milyar"
        else -> "trilyon"
    }
}

/** Letter names: be, ce, de… end in e; vowels are their own name; X is iks. */
private fun turkishLetterName(letter: Char): String = when (letter) {
    in TURKISH_VOWELS -> letter.toString()
    'x' -> "iks"
    'q' -> "kü"
    else -> "${letter}e"
}

// Generic nouns that end a place name in their possessive form («Bağdat Caddesi», «Moda
// Parkı»). Matched as word endings, so compounds such as «Havalimanı» and «Otoyolu» count too.
private val turkishPossessiveEndings = listOf(
    "parkı", "yolu", "sokağı", "bulvarı", "meydanı", "durağı", "limanı", "alanı", "istasyonu",
    "okulu", "camii", "merkezi", "tüneli", "gölü", "garı", "ormanı", "sarayı", "oteli", "plajı",
    "kavşağı", "geçidi", "mezarlığı", "anıtı", "terminali", "otogarı", "stadı", "stadyumu",
    "kampüsü", "pazarı", "evleri", "konutları", "tesisleri", "köyü", "hanı", "hamamı",
)

private val turkishStreetAbbreviations = mapOf(
    "cd" to "caddesi", "cad" to "caddesi", "sk" to "sokağı", "sok" to "sokağı",
    "blv" to "bulvarı", "bul" to "bulvarı", "mah" to "mahallesi", "mh" to "mahallesi",
)

private fun isTurkishPossessive(word: String): Boolean {
    if (turkishPossessiveEndings.any { word.endsWith(it) }) return true
    // -sı/-si/-su/-sü after a vowel is the possessive of a vowel-final noun: Caddesi, Mahallesi,
    // Müzesi, Köprüsü, Çarşısı. Personal names rarely end this way.
    return word.length >= 4 &&
        word[word.length - 1] in "ıiuü" &&
        word[word.length - 2] == 's' &&
        word[word.length - 3] in TURKISH_VOWELS
}

private fun turkishSuffixFor(archiphoneme: String, stem: TurkishStem?): String {
    // Nothing to go on (a symbol, or no text at all): the plain front-vowel, consonant-final form.
    val spoken = stem?.spoken ?: "e"
    val lastVowel = spoken.lastOrNull { it in TURKISH_VOWELS } ?: 'e'
    val back = lastVowel in TURKISH_BACK_VOWELS
    val a = if (back) "a" else "e"
    val i = when (lastVowel) {
        'a', 'ı' -> "ı"
        'e', 'i' -> "i"
        'o', 'u' -> "u"
        else -> "ü"
    }
    val endsInVowel = stem != null && spoken.last() in TURKISH_VOWELS
    val voiceless = spoken.last() in TURKISH_VOICELESS
    val possessive = stem?.possessive == true
    val d = if (voiceless) "t" else "d"
    return when (archiphoneme) {
        "DA" -> if (possessive) "nd$a" else "$d$a"
        "DAn" -> if (possessive) "nd${a}n" else "$d${a}n"
        "A" -> when {
            possessive -> "n$a"
            endsInVowel -> "y$a"
            else -> a
        }
        "I" -> when {
            possessive -> "n$i"
            endsInVowel -> "y$i"
            else -> i
        }
        else -> if (possessive || endsInVowel) "n${i}n" else "${i}n" // In
    }
}

// ---------------------------------------------------------------------------------------------
// Finnish: "on the road X" is the road name itself in the adessive: «Mannerheimintiellä».
// ---------------------------------------------------------------------------------------------

// Finnish can't inflect a map name it doesn't know, so templates said «Tiellä %1$s» ("on the road
// Mannerheimintie"), which names the road type twice. «{Tiellä %1$s}» wraps the name instead: when
// its last word ends in a known street word, that ending takes the adessive («Mannerheimintiellä»,
// «Aleksanterinkadulla»); otherwise the label stays («Tiellä Almas väg»), as before. The label is
// matched case-insensitively and only «tiellä» / «kadulla» count, so no other brace is touched.
private val finnishRoadCase = Regex("\\{([Tt]iellä|[Kk]adulla) ([^{}]+)\\}")

// Street-word endings and their adessive, consonant gradation included (katu → kadulla,
// mäki → mäellä). Measured against the Helsinki extract (2026-09): these cover about 94% of the
// Finnish street names; most of the rest are Swedish names, which keep the label.
private val finnishStreetEndings = mapOf(
    "tie" to "tiellä", "katu" to "kadulla", "kuja" to "kujalla", "polku" to "polulla",
    "rinne" to "rinteellä", "raitti" to "raitilla", "mäki" to "mäellä", "kaari" to "kaarella",
    "ranta" to "rannalla", "silta" to "sillalla", "portti" to "portilla", "piha" to "pihalla",
    "aukio" to "aukiolla", "kallio" to "kalliolla", "kulma" to "kulmalla", "tori" to "torilla",
    "puistikko" to "puistikolla", "väylä" to "väylällä", "rata" to "radalla",
    "kaarre" to "kaarteella", "kierto" to "kierrolla", "penger" to "penkereellä",
    "laituri" to "laiturilla", "bulevardi" to "bulevardilla", "esplanadi" to "esplanadilla",
    "promenadi" to "promenadilla", "reitti" to "reitillä", "lenkki" to "lenkillä",
    "kenttä" to "kentällä", "puisto" to "puistossa", "niemi" to "niemellä", "linja" to "linjalla",
    "tanhua" to "tanhualla", "vainio" to "vainiolla", "portaat" to "portailla",
    "tunneli" to "tunnelissa", "niitty" to "niityllä", "käytävä" to "käytävällä",
    "taival" to "taipaleella", "mutka" to "mutkalla", "törmä" to "törmällä", "laita" to "laidalla",
    "reuna" to "reunalla", "pelto" to "pellolla", "suora" to "suoralla", "harju" to "harjulla",
    "haara" to "haaralla", "varsi" to "varrella", "koukku" to "koukulla",
    "kierros" to "kierroksella", "ympyrä" to "ympyrällä",
    // Only as the app's own words
    "asuinalue" to "asuinalueella", "työmaa" to "työmaalla",
)
private val finnishStreetEndingsLongestFirst = finnishStreetEndings.keys.sortedByDescending { it.length }

// A leading adjective or ordinal declines with the street word («Vanhalla Vihdintiellä», «Toisella
// linjalla»). Anything else before it is a genitive or a person's name, which stays as it is
// («Ali-Seppälän tiellä», «Toivo Kuulan polulla»).
private val finnishLeadingWords = mapOf(
    "vanha" to "vanhalla", "iso" to "isolla", "uusi" to "uudella", "pieni" to "pienellä",
    "itäinen" to "itäisellä", "läntinen" to "läntisellä", "pohjoinen" to "pohjoisella",
    "eteläinen" to "eteläisellä", "toinen" to "toisella", "kolmas" to "kolmannella",
    "neljäs" to "neljännellä", "viides" to "viidennellä", "kuudes" to "kuudennella",
    "seitsemäs" to "seitsemännellä", "kahdeksas" to "kahdeksannella",
    "yhdeksäs" to "yhdeksännellä", "kymmenes" to "kymmenennellä",
    "ohjattu" to "ohjatulla",
)

internal fun resolveFinnishRoadCase(text: String): String {
    if ('{' !in text) return text
    return finnishRoadCase.replace(text) { match ->
        val label = match.groupValues[1]
        val name = match.groupValues[2]
        // «Raitiotie» and «Polku» can open a sentence, so they follow the label's capital
        finnishAdessive(name)?.let { capitaliseLike(label, it) } ?: "$label $name"
    }
}

// What the confect_name_* templates put after a way: «Polku kohteeseen Moor Road», «Tie, umpikuja»,
// «Jalkakäytävä tien Mannerheimintie vieressä». The way takes the ending, not the last word of that.
private val finnishDescription = Regex(
    "^(.+?)( (?:kohteeseen|kohteiden|kohteen) .*|, umpikuja.*|, .* reitillä| tien .* vieressä" +
        "| lukitulle portille.*| portille, .*)$"
)

private fun finnishAdessive(name: String): String? {
    finnishDescription.find(name)?.let { match ->
        val (way, description) = match.destructured
        return finnishAdessive(way)?.plus(description)
    }
    val words = name.split(' ').toMutableList()
    val last = words.last()
    val lower = last.lowercase()
    val ending = finnishStreetEndingsLongestFirst.firstOrNull { lower.endsWith(it) } ?: return null
    words[words.lastIndex] = last.dropLast(ending.length) + finnishStreetEndings.getValue(ending)
    if (words.size > 1) {
        finnishLeadingWords[words[0].lowercase()]?.let { form ->
            words[0] = if (words[0][0].isUpperCase()) form.replaceFirstChar { it.uppercaseChar() } else form
        }
    }
    return words.joinToString(" ")
}

// ---------------------------------------------------------------------------------------------
// Estonian: the same construction as Finnish, «{Teel %1$s}» / «{Tänaval %1$s}».
// ---------------------------------------------------------------------------------------------

private val estonianRoadCase = Regex("\\{([Tt]eel|[Tt]änaval) ([^{}]+)\\}")

// Street words and their adessive («Pärnu maantee» → «Pärnu maanteel», «Kalda põik» → «Kalda
// põigul»), matched against the end of the last word, longest first. Measured against the Tallinn
// extract (2026-09): together with the single-word rule below these cover 93% of its 5,765 street
// names; the rest (village road names, route labels) keep the label.
private val estonianStreetWords = mapOf(
    "tee" to "teel", "maantee" to "maanteel", "puiestee" to "puiesteel", "tänav" to "tänaval",
    "põik" to "põigul", "sild" to "sillal", "rada" to "rajal", "tunnel" to "tunnelis",
    "ring" to "ringil", "allee" to "alleel", "plats" to "platsil", "väljak" to "väljakul",
    "käik" to "käigul", "promenaad" to "promenaadil", "trepp" to "trepil", "park" to "pargis",
    "turg" to "turul", "rand" to "rannal", "kallas" to "kaldal",
    // Only as the app's own way types
    "peron" to "peronil", "kai" to "kail", "praamiliin" to "praamiliinil", "ehitustööd" to "ehitustöödel",
)
private val estonianStreetWordsLongestFirst = estonianStreetWords.keys.sortedByDescending { it.length }

// Abbreviations used in names («Pärnu mnt», «Kadrioru pst»), read in full.
private val estonianStreetAbbreviations = mapOf("mnt" to "maanteel", "pst" to "puiesteel", "tn" to "tänaval")

internal fun resolveEstonianRoadCase(text: String): String {
    if ('{' !in text) return text
    return estonianRoadCase.replace(text) { match ->
        val label = match.groupValues[1]
        val name = match.groupValues[2]
        estonianAdessive(name) ?: "$label $name"
    }
}

// What the confect_name_* templates put after a way: «Rada, mis ühendab…», «Rada kuni Lennox Park»,
// «Tee lukustatud väravani», «Kõnnitee Main Street kõrval», and «Rada peronini» once
// [resolveEstonianTerminative] has run. The way takes the ending, not the last word of all that.
// A comma alone doesn't show a description: «Glasgow, Barrhead and Kilmarnock Line» is a name.
private val estonianDescription = Regex(
    "^(.+?)(, mis .*|, teel on .*| kuni .*| lukustatud väravani.*| läbipääsukeeluga väravani.*)$"
)

private val estonianWayTypes = listOf(
    "tee", "rada", "trepp", "kiirtee", "peamaantee", "jalgrattatee", "jalakäijate tänav", "bussitee",
    "juhtrööpaga bussitee", "võidusõidurada", "ülekäigurada", "peron", "kai", "praamiliin", "ehitustööd",
    "kõnnitee",
)

private fun estonianAdessive(name: String): String? {
    estonianDescription.find(name)?.let { match ->
        val (way, description) = match.destructured
        return estonianAdessive(way)?.plus(description)
    }
    val described = estonianWayTypes.firstOrNull {
        name.startsWith("$it ", ignoreCase = true) &&
            (name.endsWith(" kõrval") || name.substring(it.length + 1) in estonianTerminatives.values)
    }
    if (described != null) {
        return estonianAdessive(name.take(described.length))?.plus(name.drop(described.length))
    }
    val words = name.split(' ')
    val last = words.last()
    val lower = last.lowercase().trimEnd('.')
    val head = words.dropLast(1).joinToString(" ")
    fun join(tail: String) = if (head.isEmpty()) tail else "$head $tail"

    estonianStreetAbbreviations[lower]?.let { return join(it) }
    val key = estonianStreetWordsLongestFirst.firstOrNull { lower.endsWith(it) }
    if (key != null) {
        var form = last.dropLast(key.length) + estonianStreetWords.getValue(key)
        // A whole-word match keeps the name's capital: an unnamed «Rada» becomes «Rajal».
        if (key.length == last.length && last[0].isUpperCase()) {
            form = form.replaceFirstChar { it.uppercaseChar() }
        }
        return join(form)
    }
    // Estonian map data drops «tänav» from street names: «Metsa» is Metsa tänav, so it is
    // «Metsa tänaval». Only for a single capitalised word, which is how those names appear.
    if (words.size == 1 && last[0].isUpperCase() && last.all { it.isLetter() || it == '-' }) {
        return "$last tänaval"
    }
    return null
}

// «{kuni %2$s}» is "as far as X". A name keeps «kuni» («kuni Lennox Park»), but an ordinary word
// takes the ending -ni instead: «Rada peronini», «Rada mänguväljakuni». These are the app's own
// words for the places without a name that ways most often lead to.
private val estonianTerminativeMarker = Regex("\\{([Kk]uni) ([^{}]+)\\}")

private val estonianTerminatives = mapOf(
    "tee" to "teeni", "rada" to "rajani", "trepp" to "trepini", "peron" to "peronini", "kai" to "kaini",
    "kõnnitee" to "kõnniteeni", "ülekäigurada" to "ülekäigurajani", "sild" to "sillani",
    "tunnel" to "tunnelini", "värav" to "väravani", "sissepääs" to "sissepääsuni",
    "peasissepääs" to "peasissepääsuni", "bussipeatus" to "bussipeatuseni",
    "trammipeatus" to "trammipeatuseni", "raudteejaam" to "raudteejaamani", "metroojaam" to "metroojaamani",
    "praamiterminal" to "praamiterminalini", "parkla" to "parklani", "mänguväljak" to "mänguväljakuni",
    "taaskasutuskonteiner" to "taaskasutuskonteinerini", "postkast" to "postkastini",
    "prügikast" to "prügikastini", "park" to "pargini", "aed" to "aiani", "kool" to "koolini",
    "kohvik" to "kohvikuni", "lift" to "liftini", "pink" to "pingini", "varjualune" to "varjualuseni",
    "vaateplats" to "vaateplatsini", "piknikulaud" to "piknikulauani", "purskkaev" to "purskkaevuni",
    "pühakoda" to "pühakojani", "kirik" to "kirikuni", "kalmistu" to "kalmistuni",
    "lähipood" to "lähipoeni", "supermarket" to "supermarketini", "restoran" to "restoranini",
    "pubi" to "pubini", "raekoda" to "raekojani", "galerii" to "galeriini", "ülikool" to "ülikoolini",
    "spordiväljak" to "spordiväljakuni", "jalgpalliväljak" to "jalgpalliväljakuni",
    "ujumisbassein" to "ujumisbasseinini", "spordikeskus" to "spordikeskuseni",
    "raamatukogu" to "raamatukoguni", "sularahaautomaat" to "sularahaautomaadini",
    "apteek" to "apteegini", "haigla" to "haiglani", "hotell" to "hotellini", "tankla" to "tanklani",
    "politseijaoskond" to "politseijaoskonnani",
)

internal fun resolveEstonianTerminative(text: String): String {
    if ('{' !in text) return text
    return estonianTerminativeMarker.replace(text) { match ->
        val (kuni, name) = match.destructured
        estonianTerminatives[name.lowercase()] ?: "$kuni $name"
    }
}

// ---------------------------------------------------------------------------------------------
// French, Spanish, Italian, Portuguese, Catalan: articles and contractions around a map name.
// ---------------------------------------------------------------------------------------------

// A template can't know the map name it will get, so it can't pick the article or contract it
// with the preposition before it (French «du», Spanish «del», Italian «alla», Portuguese «no»).
// It wraps the preposition and the name instead, tagged with the language because «de» and
// «entre» exist in several of them: «le long {fr:de %1$s}», «{es:por %1$s}», «{it:a %1$s}»,
// «{pt:na %1$s}». Only a placeholder that holds a place or street name is wrapped, never a
// distance or a count.
private val romanceMarker = Regex("\\{(fr|es|it|pt|ca):(\\S+) ([^{}]+)\\}")

/**
 * The name of a town, village or district, to pass to [LocalizedStrings] in place of its text.
 * [isDistrict] is true for a part of a town. Brazil's «Vila Madalena» is a district and takes an
 * article, but the towns «Vila Real» and «Vila Velha» don't.
 */
data class TownName(val name: String, val isDistrict: Boolean) {
    override fun toString() = name
}

/** The words that open the name of a town or district and do take an article there */
private class TownWords(always: String, inDistricts: String = "") {
    private val always = always.split(' ').toSet()
    private val inDistricts = inDistricts.split(' ').toSet()

    fun takesArticle(town: TownName): Boolean {
        val first = town.name.substringBefore(' ').lowercase()
        // «Jardim» or «Colonia» alone is the name of a town
        return (first.length < town.name.length) &&
            ((first in always) || (town.isDistrict && (first in inDistricts)))
    }
}

private val townWords = mapOf(
    "fr" to TownWords("cité faubourg hameau domaine lotissement résidence quartier"),
    "es" to TownWords("barrio urbanización", inDistricts = "colonia"),
    "pt" to TownWords("bairro parque jardim quinta condomínio urbanização", inDistricts = "vila"),
    "ca" to TownWords("barri urbanització"),
)

internal fun resolveRomanceArticles(text: String, towns: List<TownName> = emptyList()): String {
    if ('{' !in text) return text
    return romanceMarker.replace(text) { match ->
        val (language, preposition, name) = match.destructured
        // A town's first word isn't a street or place type, unless it's one of townWords
        val town = towns.firstOrNull { it.name == name }
        val typed = if (town == null) !isEnglishStreetName(name) else (townWords[language]?.takesArticle(town) == true)
        when (language) {
            "fr" -> frenchPhrase(preposition, name, typed)
            "es" -> spanishPhrase(preposition, name, typed)
            "it" -> italianPhrase(preposition, name)
            "ca" -> catalanPhrase(preposition, name, typed)
            else -> portuguesePhrase(preposition, name, typed, isTown = town != null)
        }
    }
}

// Words that open a British street name and are also a type of street or place in these languages.
// «Station Road» isn't a station, so it takes no article: «sur Station Road».
private val englishStreetOpeners = setOf("station", "hospital", "hotel", "centre", "terminal", "bar", "club",
    "place", "avenue", "promenade", "esplanade", "boulevard", "villa", "plaza", "largo")

// «Avenue du Square» and «Centre Commercial Saint-Max Avenue» aren't English
private val notInEnglishStreets = setOf("de", "du", "des", "la", "le", "les", "da", "do", "das", "dos", "del",
    "commercial", "comercial")

private fun isEnglishStreetName(name: String): Boolean {
    val words = name.lowercase().split(' ')
    return words[0] in englishStreetOpeners && hasEnglishStreetWord(name) && words.none { it in notInEnglishStreets }
}

private enum class Gender { M, F }

/** A street or place word that opens a name, with the article it takes. */
private class NounType(
    val gender: Gender,
    val elides: Boolean = false,
    val lowercase: Boolean = false,
    val plural: Boolean = false,
)

private fun MutableMap<String, NounType>.words(type: NounType, vararg words: String) =
    words.forEach { put(it, type) }

private fun capitaliseLike(model: String, text: String) =
    if (model[0].isUpperCase()) text.replaceFirstChar { it.uppercaseChar() } else text

// A road known only by its number: «M80», «A-7», «BR-101», «EN 10», «N-II», on its own, with its name
// in brackets («B762 (Barrhead Road)») or described further («M80 sin salida»). A longer name that
// merely starts like one («M6 Boutique») is not a road number.
private val roadNumber = Regex("^([A-Z]{1,3})(?:[- ]?\\d{1,4}[A-Za-z]{0,2}|-[IVX]{1,5})(?=$|[,;]| [(a-z])")

/** The letters of the road number that [name] opens with («AP» for «AP-7»), or null if it doesn't. */
private fun roadNumberLetters(name: String): String? = roadNumber.find(name)?.groupValues?.get(1)

// --- French ------------------------------------------------------------------------------------

// Road words are written lowercase after the article («la rue de Rivoli»); place words keep the
// name's capital («le Centre Pompidou»). Measured against the Paris extract (2026-09), road words
// open 96% of its 73,000 street names. Quebec's rang, côte, montée and croissant are included.
private val frenchTypes: Map<String, NounType> = buildMap {
    words(NounType(Gender.F, lowercase = true), "rue", "route", "place", "sente", "villa", "ruelle",
        "résidence", "voie", "cour", "promenade", "cité", "passerelle", "venelle", "montée", "rampe",
        "traverse", "piste", "berge", "digue", "galerie", "côte", "terrasse", "boucle")
    words(NounType(Gender.F, elides = true, lowercase = true), "allée", "avenue", "impasse",
        "esplanade", "autoroute")
    // Not a street word: the app's own osm_entrance_* phrases open with it, in lowercase
    words(NounType(Gender.F, elides = true, lowercase = true), "entrée")
    // Nor are these: they open the app's own names for a post box, a recycling bin and a playground
    words(NounType(Gender.F, lowercase = true), "boîte", "poubelle")
    words(NounType(Gender.F, elides = true, lowercase = true), "aire")
    words(NounType(Gender.M, lowercase = true), "chemin", "square", "sentier", "passage", "boulevard",
        "rond-point", "clos", "quai", "mail", "pont", "hameau", "cours", "carrefour", "tunnel", "parvis",
        "faubourg", "quartier", "rang", "croissant", "lotissement", "domaine")
    words(NounType(Gender.F), "pharmacie", "maison", "mairie", "crèche", "boucherie", "gare", "salle",
        "boulangerie", "porte", "bibliothèque", "piscine", "station", "banque", "poste", "clinique")
    // The app's own labels for a bus or tram stop and a ferry terminal: «à l’Arrêt de bus : Walnut Road»
    words(NounType(Gender.M, elides = true), "arrêt")
    words(NounType(Gender.M), "terminal")
    words(NounType(Gender.F, elides = true), "école", "église")
    words(NounType(Gender.M), "centre", "collège", "gymnase", "lycée", "château", "stade", "café",
        "cimetière", "marché", "musée", "théâtre", "cinéma", "restaurant", "supermarché", "magasin",
        "parc", "jardin", "parking")
    words(NounType(Gender.M, elides = true), "hôtel", "espace", "institut", "atelier", "hôpital")
}

private const val FRENCH_VOWELS = "aeiouyàâéèêëîïôûüœAEIOUYÀÂÉÈÊËÎÏÔÛÜŒ"

private fun frenchPhrase(preposition: String, name: String, typed: Boolean): String {
    val first = name.substringBefore(' ')
    val rest = name.substring(first.length)
    val lower = preposition.lowercase()

    // «de» + le = du, les = des; «à» + le = au, les = aux. Anything else keeps the article whole.
    fun withArticle(article: String): String = when {
        lower == "de" && article == "le " -> capitaliseLike(preposition, "du ")
        lower == "de" && article == "les " -> capitaliseLike(preposition, "des ")
        lower == "à" && article == "le " -> capitaliseLike(preposition, "au ")
        lower == "à" && article == "les " -> capitaliseLike(preposition, "aux ")
        else -> "$preposition $article"
    }

    frenchTypes[first.lowercase()]?.takeIf { typed }?.let { type ->
        val article = when {
            type.elides -> "l’"
            type.gender == Gender.M -> "le "
            else -> "la "
        }
        return withArticle(article) + (if (type.lowercase) first.lowercase() else first) + rest
    }
    // «la M80», «la N7», but «l’A7» and «l’E40», for (auto)route
    roadNumberLetters(name)?.let { letters ->
        return withArticle(if (letters[0] in FRENCH_VOWELS) "l’" else "la ") + name
    }
    // A name that brings its own «Le» / «Les» contracts it («du Bon Marché», «aux Halles»); with
    // any other preposition the article stays as the name writes it («vers Le Havre»).
    if ((first == "Le" || first == "Les") && rest.isNotEmpty() && (lower == "de" || lower == "à")) {
        return withArticle(first.lowercase() + " ") + rest.trimStart()
    }
    if (lower == "de" && name.isNotEmpty() && name[0] in FRENCH_VOWELS) {
        return capitaliseLike(preposition, "d’") + name
    }
    return "$preposition $name"
}

// --- Spanish -----------------------------------------------------------------------------------

// Spanish contracts only «el»: de + el = del, a + el = al. Road words go lowercase after the
// article («por la avenida de Mayo»); place words keep their capital («cerca del Hospital
// Italiano»). Checked against the Buenos Aires and San Salvador test tiles (2026-09); many
// Argentine streets are a person's name alone («Juan B. Justo»), which takes no article and is
// left as it is.
private val spanishTypes: Map<String, NounType> = buildMap {
    words(NounType(Gender.F, lowercase = true), "calle", "avenida", "diagonal", "senda", "carretera",
        "colonia", "prolongación", "entrada", "plaza", "ronda", "travesía", "glorieta", "vía", "rambla",
        "cuesta", "carrera", "transversal", "autopista", "autovía", "costanera", "plazoleta", "alameda",
        "rotonda", "cerrada", "privada", "calzada", "ruta", "circunvalación", "bajada", "subida",
        "vereda", "peatonal", "urbanización", "av.", "avda.")
    words(NounType(Gender.M, lowercase = true), "pasaje", "camino", "acceso", "puente", "boulevard",
        "bulevar", "callejón", "redondel", "paseo", "jirón", "sendero", "malecón", "andador",
        "periférico", "viaducto", "pasadizo", "barrio", "pje.")
    words(NounType(Gender.F), "escuela", "farmacia", "iglesia", "comisaría", "estación", "casa",
        "clínica", "alcaldía", "tienda", "cancha", "universidad", "biblioteca", "catedral", "capilla",
        "terminal", "ferretería", "parada")
    words(NounType(Gender.M), "centro", "instituto", "club", "colegio", "supermercado", "hospital",
        "hotel", "parque", "jardín", "cementerio", "restaurante", "mercado", "museo", "teatro",
        "estadio", "banco", "aeropuerto", "gimnasio", "parqueo")
}

// The app's own words for places and ways that aren't in [spanishTypes]. Unlike those, they take an
// article only on their own or before a description: «hacia el andén», but «hacia Andén 2».
private val spanishOwnWords: Map<String, String> = buildMap {
    listOf("andén", "buzón de correos", "estacionamiento", "contenedor de reciclaje", "paso de peatones", "muelle",
        "túnel", "refugio contra la lluvia", "mirador", "lugar de culto", "minimercado", "ayuntamiento",
        "campo deportivo", "campo de fútbol", "cajero automático", "cubo de basura", "pub", "ascensor")
        .forEach { put(it, "el ") }
    listOf("acera", "pista", "pista de carreras", "puerta", "mesa de pícnic", "fuente", "galería de arte",
        "piscina", "cafetería").forEach { put(it, "la ") }
    put("escaleras", "las ")
}
private val spanishOwnWordsLongestFirst = spanishOwnWords.keys.sortedByDescending { it.length }
private val spanishConnectors = setOf("hacia", "entre", "vía", "junto", "por")

private val spanishFeminineOrdinal = Regex("^\\d+[aª]$")
private val spanishMasculineOrdinal = Regex("^\\d+[oº]$")

private fun spanishPhrase(preposition: String, name: String, typed: Boolean): String {
    val first = name.substringBefore(' ')
    val rest = name.substring(first.length)
    val lower = preposition.lowercase()

    fun withArticle(article: String): String = when {
        lower == "de" && article == "el " -> capitaliseLike(preposition, "del ")
        lower == "a" && article == "el " -> capitaliseLike(preposition, "al ")
        else -> "$preposition $article"
    }

    val type = spanishTypes[first.lowercase()]?.takeIf { typed }
    if (type != null) {
        val article = if (type.gender == Gender.M) "el " else "la "
        // An abbreviation («Av.», «Pje.») keeps the name's own spelling.
        val word = if (type.lowercase && !first.endsWith('.')) first.lowercase() else first
        return withArticle(article) + word + rest
    }
    spanishOwnWordsLongestFirst.firstOrNull {
        name.startsWith(it, ignoreCase = true) && isDescription(name.substring(it.length), spanishConnectors)
    }?.takeIf { typed }?.let {
        return withArticle(spanishOwnWords.getValue(it)) + it + name.substring(it.length)
    }
    // «la A-7», «la M-30», for autovía or carretera
    if (roadNumberLetters(name) != null) return withArticle("la ") + name
    // An ordinal such as «2a Calle Poniente» takes the article of the word it numbers.
    if (spanishFeminineOrdinal.matches(first)) return withArticle("la ") + name
    if (spanishMasculineOrdinal.matches(first)) return withArticle("el ") + name
    // A name's own «El» contracts («del Corte Inglés», «al Cairo»); La, Los and Las never do.
    if (first == "El" && rest.isNotEmpty() && (lower == "de" || lower == "a")) {
        return withArticle("el ") + rest.trimStart()
    }
    return "$preposition $name"
}

// --- Italian -----------------------------------------------------------------------------------

// Italian leaves the article out before via, piazza and corso («su via Roma»), so nothing is
// added there. What it can't do in a template is fuse a preposition with a name's own article:
// «a La Scala» is «alla Scala», «di Il Vittoriano» is «del Vittoriano». A road number is the
// exception, and does take the article: «sulla SS1», «lungo l’A1».
private val italianArticulated = mapOf(
    "a" to listOf("al", "allo", "alla", "all’", "ai", "agli", "alle"),
    "di" to listOf("del", "dello", "della", "dell’", "dei", "degli", "delle"),
    "da" to listOf("dal", "dallo", "dalla", "dall’", "dai", "dagli", "dalle"),
    "in" to listOf("nel", "nello", "nella", "nell’", "nei", "negli", "nelle"),
    "su" to listOf("sul", "sullo", "sulla", "sull’", "sui", "sugli", "sulle"),
)
private val italianPlainArticles = listOf("il", "lo", "la", "l’", "i", "gli", "le")
private val italianArticles = listOf("Il", "Lo", "La", "L’", "I", "Gli", "Le")

// The app's own words for places and ways do take the article: «sul sentiero», «alla banchina». They
// are only recognised on their own or before a description, so «Strada del Vino» stays as it is.
private val italianOwnWords: Map<String, Int> = buildMap {
    fun words(article: String, vararg words: String) = words.forEach { put(it, italianPlainArticles.indexOf(article)) }
    words("il", "sentiero", "marciapiede", "molo", "parco", "parco giochi", "giardino", "bar", "cancello", "ponte",
        "tunnel", "riparo", "punto panoramico", "tavolo per picnic", "luogo di culto", "cimitero", "minimarket",
        "supermercato", "ristorante", "pub", "municipio", "campo sportivo", "campo da calcio", "centro sportivo",
        "contenitore per la raccolta differenziata", "contenitore per rifiuti", "terminal dei traghetti")
    words("lo", "sportello bancomat")
    words("la", "strada", "pista", "strada principale", "pista ciclabile", "strada riservata agli autobus",
        "corsia per autobus a guida vincolata", "pista di gara", "banchina", "fermata dell'autobus", "fermata tram",
        "stazione ferroviaria", "stazione della metropolitana", "buca delle lettere", "scuola", "panchina", "fontana",
        "chiesa", "galleria d'arte", "piscina", "biblioteca", "farmacia", "stazione di servizio", "stazione di polizia")
    words("l’", "autostrada", "isola pedonale", "attraversamento pedonale", "area di parcheggio", "ingresso",
        "ingresso principale", "ascensore", "università", "ospedale", "hotel")
    words("gli", "scalini")
}
private val italianOwnWordsLongestFirst = italianOwnWords.keys.sortedByDescending { it.length }
private val italianConnectors = setOf("fino", "che", "passando", "accanto", "senza")

private fun italianPhrase(preposition: String, name: String): String {
    roadNumberLetters(name)?.let { letters ->
        val elides = letters[0] in "AEIOU"
        val fused = italianArticulated[preposition.lowercase()]?.get(if (elides) 3 else 2)
        val opening = if (fused != null) capitaliseLike(preposition, fused) else "$preposition ${if (elides) "l’" else "la"}"
        return opening + (if (elides) "" else " ") + name
    }
    val ownWord = italianOwnWordsLongestFirst.firstOrNull {
        name.startsWith(it, ignoreCase = true) && isDescription(name.substring(it.length), italianConnectors)
    }
    if (ownWord != null) {
        val index = italianOwnWords.getValue(ownWord)
        val opening = italianArticulated[preposition.lowercase()]?.let { capitaliseLike(preposition, it[index]) }
            ?: "$preposition ${italianPlainArticles[index]}"
        return opening + (if (index == 3) "" else " ") + ownWord + name.substring(ownWord.length)
    }
    // One of them as a label in front of a name: «alla stazione ferroviaria Maryhill», «dopo la fermata
    // dell'autobus Walnut Road». See [nameAfterLabel].
    for (label in italianOwnWordsLongestFirst) {
        if (!name.startsWith(label, ignoreCase = true)) continue
        val rest = nameAfterLabel(label, name.substring(label.length)) ?: continue
        val index = italianOwnWords.getValue(label)
        val opening = italianArticulated[preposition.lowercase()]?.let { capitaliseLike(preposition, it[index]) }
            ?: "$preposition ${italianPlainArticles[index]}"
        return opening + (if (index == 3) "" else " ") + label + rest
    }
    val forms = italianArticulated[preposition.lowercase()] ?: return "$preposition $name"
    val normalised = name.replace("L'", "L’")
    if (normalised.startsWith("L’") && normalised.length > 2) {
        return capitaliseLike(preposition, forms[3]) + normalised.substring(2)
    }
    val first = name.substringBefore(' ')
    val rest = name.substring(first.length).trimStart()
    // Not a street word: the app's own osm_entrance_* phrases open with it, and it needs its article
    if (first.lowercase() == "ingresso") return capitaliseLike(preposition, forms[3]) + first.lowercase() + name.substring(first.length)
    val index = italianArticles.indexOf(first)
    if (index >= 0 && rest.isNotEmpty()) return capitaliseLike(preposition, forms[index]) + " " + rest
    return "$preposition $name"
}

// --- Portuguese --------------------------------------------------------------------------------

// Portuguese uses the article before most street and place names and fuses it with em, de, a and
// por («na Rua Augusta», «no Largo do Carmo», «da Avenida da Liberdade», «ao Parque»). The
// templates had written a fixed feminine article («na %1$s»), wrong for every masculine type. The
// marker keeps whatever preposition the template wrote; this picks the article from the name's
// first word, and a name it doesn't recognise keeps the template's own wording.
// Measured (2026-09) against the Lisbon extract, where these open 98% of 27,946 street names,
// and Rio Grande do Sul (Brazil), 93% of Portuguese-language street names. Only about a third of
// place names open with a known word; the rest are business names, which keep the template's
// wording. Dotless abbreviations
// («R Castilho», «Av da Liberdade», «EN 10») are as common as dotted ones in place names.
private val portugueseTypes: Map<String, NounType> = buildMap {
    words(NounType(Gender.F), "rua", "avenida", "praça", "travessa", "estrada", "alameda", "calçada",
        "rodovia", "ponte", "praceta", "via", "ladeira", "rotunda", "quinta", "viela", "marginal",
        "autoestrada", "escadaria", "servidão", "vila", "azinhaga", "pista", "urbanização",
        "variante", "circular", "rampa", "linha", "passagem", "picada", "trilha", "ciclovia",
        "passarela", "entrada",
        "r.", "r", "av.", "av", "avda.", "tv.", "tv", "trav.", "pç.", "pça.", "estr.", "estr",
        "al.", "en", "rs", "sp", "br")
    words(NounType(Gender.F, plural = true), "escadinhas", "escadas")
    words(NounType(Gender.M), "largo", "beco", "viaduto", "túnel", "parque", "jardim", "caminho",
        "bairro", "pátio", "terreiro", "cais", "passeio", "trilho", "aceiro", "casal", "alto",
        "percurso", "canto", "acesso", "corredor", "condomínio", "impasse")
    // Places.
    words(NounType(Gender.F), "estação", "escola", "igreja", "universidade", "farmácia", "biblioteca",
        "capela", "clínica", "padaria", "loja", "faculdade", "casa", "prefeitura", "pousada",
        "associação", "parada", "mecânica", "comunidade", "unidade", "sociedade", "pastelaria",
        "junta", "churrasqueira", "fonte", "câmara", "emef", "emei", "ubs")
    words(NounType(Gender.M), "mercado", "hospital", "museu", "centro", "shopping", "teatro", "colégio",
        "supermercado", "estádio", "cemitério", "aeroporto", "terminal", "posto", "banco", "hotel",
        "restaurante", "café", "mosteiro", "palácio", "castelo", "convento", "instituto", "núcleo",
        "bar", "campo", "ginásio", "salão", "monumento", "camping", "clube", "estacionamento",
        "espaço", "externato", "talho", "forte", "caps", "ctg")
    // The app's own words for a place with no name of its own, which a path can lead to («Caminho
    // para a Plataforma», «para o Marco do correio»). European and Brazilian words are both here.
    // Sports, trades and other words that take no article as a label are left out.
    words(NounType(Gender.M), "abrigo", "acampamento", "aeródromo", "albergue", "alojamento", "apartamento", "armazém",
        "armário", "armarinho", "aspirador", "atelier", "ateliê", "atendimento", "autódromo",
        "açude", "açougue", "banheiro", "banho", "barracão", "bebedouro", "bicicletário", "bloco",
        "bolardo", "bosque", "bowling", "boliche", "bunker", "cacifo", "caixote", "campanário",
        "canhão", "canteiro", "cartório", "casino", "cassino", "celeiro", "chiqueiro", "chuveiro",
        "cibercafé", "cinema", "circuito", "comedouro", "complexo", "concessionário", "consultório",
        "contentor", "coreto", "crematório", "cruzamento", "curral", "depósito", "desfibrilhador",
        "desfibrilador", "dique", "edifício", "elevador", "escritório", "estaleiro", "estande",
        "estábulo", "estúdio", "extintor", "farol", "forno", "fórum", "gasómetro", "gasômetro",
        "gerador", "glaciar", "guindaste", "géiser", "gêiser", "hangar", "heliponto", "heliporto",
        "hipódromo", "hortifruti", "kartódromo", "laboratório", "lar", "lava-jato", "local",
        "lugar", "lugarejo", "mapa", "marco", "mastro", "mata-burro", "memorial", "miradouro",
        "mirante", "moinho", "mosaico", "motel", "mural", "naufrágio", "navio", "observatório",
        "oratório", "painel", "patíbulo", "pavilhão", "pelourinho", "penhasco", "picadeiro", "pico",
        "píer", "planetário", "playground", "polidesportivo", "ponto", "portal", "portão", "poste",
        "postigo", "povoado", "poço", "prédio", "pub", "quartel", "quiosque", "radar", "refúgio",
        "relvado", "relógio", "reservatório", "resort", "ringue", "rinque", "rio", "santuário",
        "silo", "sítio", "tabuleiro", "tanque", "telefone", "telescópio", "telheiro", "telégrafo",
        "templo", "torniquete", "totem", "trailer", "tribunal", "tronco", "túmulo", "vertedouro",
        "videoclube", "vulcão", "zoológico")
    words(NounType(Gender.F), "abertura", "academia", "adega", "aeronave", "agência", "albufeira", "aldeia", "autoescola",
        "baliza", "banca", "barragem", "barreira", "baía", "bilheteira", "bilheteria", "boate",
        "boia", "boutique", "cabana", "cabine", "cachoeira", "cafeteria", "caixa", "cancela",
        "caravana", "casa-barco", "cascata", "catedral", "catenária", "catraca", "cavalariça",
        "cervejaria", "cidade", "comporta", "concessionária", "confeitaria", "conservatória",
        "copiadora", "creche", "cripta", "crista", "cruz", "cumeada", "delegacia", "destilaria",
        "discoteca", "distribuidora", "doca", "drogaria", "embaixada", "embarcação", "empresa",
        "ervanária", "escada", "escultura", "estante", "estufa", "estátua", "faixa", "fazenda",
        "ferrovia", "floricultura", "frutaria", "fundação", "funerária", "fábrica", "galeria",
        "garagem", "gelataria", "geleira", "grelha", "grua", "imobiliária", "instalação",
        "joalharia", "joalheria", "lavandaria", "lavanderia", "livraria", "lixeira", "locadora",
        "locomotiva", "mangueira", "maquete", "marina", "marmoraria", "mesa", "mesquita", "mina",
        "moradia", "máquina", "nascente", "oficina", "organização", "papelaria", "parafarmácia",
        "paragem", "passadeira", "pedra", "peixaria", "pensão", "perfumaria", "piscina", "placa",
        "plataforma", "porta", "portinhola", "praia", "prisão", "quadra", "queijaria", "receção",
        "recepção", "redação", "relojoaria", "reprografia", "reserva", "residência", "retrosaria",
        "rocha", "rotatória", "sala", "sauna", "selaria", "serralheria", "serraria", "sinagoga",
        "sinalização", "sirene", "sorveteria", "subestação", "tabacaria", "tinturaria", "torneira",
        "torre", "usina", "vaga", "videolocadora", "vidraçaria", "vinícola", "zona", "área",
        "ótica", "óptica")
    words(NounType(Gender.M, plural = true), "semáforos", "correios", "contentores", "banhos")
    words(NounType(Gender.F, plural = true), "ruínas", "garagens", "instalações")
}

// The preposition a template's wording stands for, with its article fused or not.
private val portugueseBase = mapOf(
    "em" to "em", "na" to "em", "no" to "em", "nas" to "em", "nos" to "em",
    "de" to "de", "da" to "de", "do" to "de", "das" to "de", "dos" to "de",
    "a" to "a", "à" to "a", "ao" to "a", "às" to "a", "aos" to "a",
    "por" to "por", "pela" to "por", "pelo" to "por",
)
private val portugueseFused = mapOf(
    "em" to listOf("no", "na", "nos", "nas"),
    "de" to listOf("do", "da", "dos", "das"),
    "a" to listOf("ao", "à", "aos", "às"),
    "por" to listOf("pelo", "pela", "pelos", "pelas"),
)

// Towns whose article isn't part of the name on the map: «no Porto», «da Figueira da Foz»
private val portugueseMasculineTowns = setOf("Porto", "Rio de Janeiro", "Funchal", "Barreiro", "Seixal", "Montijo",
    "Estoril", "Entroncamento", "Cartaxo", "Fundão", "Bombarral", "Cadaval", "Cacém")
private val portugueseFeminineTowns = setOf("Guarda", "Covilhã", "Figueira da Foz", "Amadora", "Trofa", "Maia",
    "Nazaré", "Golegã", "Lourinhã", "Marinha Grande", "Moita", "Póvoa de Varzim", "Póvoa de Lanhoso", "Ericeira",
    "Costa da Caparica")

private fun portuguesePhrase(preposition: String, name: String, typed: Boolean, isTown: Boolean): String {
    val first = name.substringBefore(' ')
    val rest = name.substring(first.length)
    val base = portugueseBase[preposition.lowercase()] ?: preposition.lowercase()

    // Index into the fused forms: masculine / feminine, singular / plural.
    fun phrase(index: Int, body: String): String {
        val fused = portugueseFused[base]?.get(index)
            ?: "$base ${listOf("o", "a", "os", "as")[index]}"
        return capitaliseLike(preposition, fused) + " " + body
    }

    if (isTown) {
        if (name in portugueseMasculineTowns) return phrase(0, name)
        if (name in portugueseFeminineTowns) return phrase(1, name)
    }
    portugueseTypes[first.lowercase()]?.takeIf { typed }?.let { type ->
        return phrase((if (type.gender == Gender.M) 0 else 1) + (if (type.plural) 2 else 0), name)
    }
    // Road numbers are feminine («na A1», «da BR-101») except the itinerários («no IC19», «no IP3»)
    roadNumberLetters(name)?.let { return phrase(if (it == "IC" || it == "IP") 0 else 1, name) }
    // A name's own article («O Mosteiro», «A Brasileira») fuses the same way.
    val ownArticle = listOf("O", "A", "Os", "As").indexOf(first)
    if (ownArticle >= 0 && rest.isNotEmpty()) return phrase(ownArticle, rest.trimStart())
    return "$preposition $name"
}

// --- Catalan -----------------------------------------------------------------------------------

// Catalan contracts «el» and «els» with a, de and per («al carrer Major», «pel passeig de Gràcia»),
// and elides el, la and de before a vowel («l'avinguda Diagonal», «d'Olot»). Road words and the
// app's own words go lowercase after the article; place words keep the name's capital.
private val catalanTypes: Map<String, NounType> = buildMap {
    words(NounType(Gender.M, lowercase = true), "carrer", "passeig", "passatge", "camí", "carreró",
        "pont", "túnel", "sender", "moll", "torrent", "viaducte", "circuit", "ferrocarril", "pas",
        "contenidor", "carril", "barri", "c/", "pg.", "ptge.")
    words(NounType(Gender.F, lowercase = true), "plaça", "ronda", "rambla", "travessera", "travessia",
        "via", "carretera", "baixada", "pujada", "rotonda", "pista", "placeta", "riera", "vorera",
        "ruta", "bústia", "zona", "pl.", "ctra.")
    words(NounType(Gender.F, elides = true, lowercase = true), "avinguda", "autopista", "autovia",
        "entrada", "andana", "urbanització", "av.", "avda.")
    words(NounType(Gender.M, elides = true, lowercase = true), "aparcament")
    words(NounType(Gender.F, lowercase = true, plural = true), "escales")
    words(NounType(Gender.F), "biblioteca", "universitat", "farmàcia", "parada", "piscina",
        "parròquia", "platja", "casa", "torre", "terminal")
    words(NounType(Gender.F, elides = true), "estació", "escola", "església", "ermita")
    words(NounType(Gender.M), "parc", "mercat", "museu", "teatre", "restaurant", "centre", "jardí",
        "cementiri", "poliesportiu", "banc", "castell", "monestir", "camp", "palau", "col·legi")
    words(NounType(Gender.M, elides = true), "hospital", "hotel", "institut", "ajuntament", "estadi",
        "aeroport")
    words(NounType(Gender.M, plural = true), "jardins")
}

private const val CATALAN_VOWELS = "aeiouàèéíïòóúüAEIOUÀÈÉÍÏÒÓÚÜ"

// Letters whose Catalan names start with a vowel sound (efa, hac, ela, ema, ena, erra, essa), which
// is how a road number is read: «l'N-340», «l'M80», but «la C-32».
private const val CATALAN_VOWEL_LETTER_NAMES = "AEFHILMNORS"

private fun catalanPhrase(preposition: String, name: String, typed: Boolean): String {
    val first = name.substringBefore(' ')
    val rest = name.substring(first.length)
    val lower = preposition.lowercase()

    // «a» + el = al, «de» + el = del, «per» + el = pel, and the same with els
    fun withArticle(article: String): String {
        val stem = when (lower) {
            "a" -> "a"
            "de" -> "de"
            "per" -> "pe"
            else -> null
        }
        return if (stem != null && (article == "el " || article == "els ")) {
            capitaliseLike(preposition, stem + article.drop(1))
        } else {
            "$preposition $article"
        }
    }

    catalanTypes[first.lowercase()]?.takeIf { typed }?.let { type ->
        val article = when {
            type.elides -> "l'"
            type.gender == Gender.M -> if (type.plural) "els " else "el "
            else -> if (type.plural) "les " else "la "
        }
        return withArticle(article) + (if (type.lowercase) first.lowercase() else first) + rest
    }
    roadNumberLetters(name)?.let { letters ->
        return withArticle(if (letters[0] in CATALAN_VOWEL_LETTER_NAMES) "l'" else "la ") + name
    }
    // A name's own article is written small in a sentence: «al Prat», «de la Garriga», «a l'Hospitalet»
    if (first in listOf("El", "Els", "La", "Les") && rest.isNotEmpty()) {
        return withArticle(first.lowercase() + " ") + rest.trimStart()
    }
    if ((name.startsWith("L'") || name.startsWith("L’")) && name.length > 2) {
        return withArticle("l'") + name.substring(2)
    }
    val silentH = name.length > 1 && name[0] in "Hh" && name[1] in CATALAN_VOWELS
    if (lower == "de" && name.isNotEmpty() && (name[0] in CATALAN_VOWELS || silentH)) {
        return capitaliseLike(preposition, "d'") + name
    }
    return "$preposition $name"
}

// ---------------------------------------------------------------------------------------------
// Swedish, Danish, Norwegian, Dutch: an article before a way that has no name.
// ---------------------------------------------------------------------------------------------

// A street name takes no article («På Storgatan»), but the app describes a way without a name by its
// type, and then a missing article changes the meaning: «På Väg som går mellan…» and «Op Weg
// tussen…» are heard as "on the way". «{sv:På %1$s}» gives «På en väg som går mellan…».
private val germanicMarker = Regex("\\{(sv|da|nb|nl):(\\S+) ([^{}]+)\\}")

/**
 * The names of the app's own way types, lowercase, by article, and the words that its confect_name_*
 * templates put straight after one. Only those words show that a name is a description: «Stig till
 * Moor Road» is one, but «Stig Bergmans väg» and «Väg 40» are names. GrammarMarkerStringsTest checks
 * these against the translations.
 */
private class GermanicWays(val articles: Map<String, List<String>>, val connectors: Set<String>) {
    val articleByType: List<Pair<String, String>> =
        articles.flatMap { (article, types) -> types.map { it to article } }
            .sortedByDescending { it.first.length }
}

private val germanicWays = mapOf(
    "sv" to GermanicWays(
        mapOf(
            "en" to listOf("väg", "gångväg", "stig", "trappa", "motorväg", "stamväg", "cykelbana", "gågata",
                "trottoar", "tävlingsbana", "bussgata", "spårbussbana", "färjerutt", "perrong",
                "brygga", "byggarbetsplats"),
            "ett" to listOf("övergångsställe"),
        ),
        setOf("till", "via", "som", "intill", "längs"),
    ),
    "da" to GermanicWays(
        mapOf(
            "en" to listOf("vej", "sti", "trappe", "motorvej", "hovedvej", "cykelsti", "gågade", "gangsti", "racerbane",
                "busvej", "guidet busbane", "færgerute", "perron", "pier", "fodgængerovergang",
                "byggeplads"),
            "et" to listOf("spor", "fortov"),
        ),
        setOf("til", "via", "langs"),
    ),
    "nb" to GermanicWays(
        mapOf(
            "en" to listOf("bilvei", "vei", "sti", "trapp", "motorvei", "hovedvei", "gangvei", "gågate",
                "sykkelsti", "racerbane", "bussvei", "guidet bussvei", "fergerute", "perrong",
                "brygge", "byggeplass"),
            "et" to listOf("fortau", "gangfelt"),
        ),
        setOf("til", "via", "som", "ved", "langs"),
    ),
    "nl" to GermanicWays(
        mapOf(
            "een" to listOf("weg", "pad", "baan", "trap", "autosnelweg", "hoofdweg", "fietspad", "voetpad",
                "voetgangersgebied",
                "stoep", "racebaan", "busbaan", "geleide busbaan", "veerroute", "perron", "pier",
                "oversteekplaats", "bouwplaats"),
        ),
        setOf("naar", "via", "tussen", "langs", "naast"),
    ),
)

internal fun resolveGermanicArticles(text: String): String {
    if ('{' !in text) return text
    return germanicMarker.replace(text) { match ->
        val (language, preposition, name) = match.destructured
        val ways = germanicWays.getValue(language)
        val lower = name.lowercase()
        val way = ways.articleByType.firstOrNull { (type, _) ->
            lower.startsWith(type) && isDescription(name.substring(type.length), ways.connectors)
        }
        if (way == null) {
            "$preposition $name"
        } else {
            "$preposition ${way.second} ${name.replaceFirstChar { it.lowercaseChar() }}"
        }
    }
}

internal fun isDescription(rest: String, connectors: Set<String>): Boolean =
    rest.isEmpty() || rest[0] == ',' ||
        (rest[0] == ' ' && rest.substring(1).takeWhile { it.isLetter() } in connectors)

/**
 * What follows [word] when it is a label in front of a name, as the osm_*_named templates write a
 * stop or a station: «Przystanek autobusowy: Walnut Road», «Stacja kolejowa – Barnhill», «Železničná
 * stanica Ashfield». Null if [rest] isn't a name after a label.
 *
 * After a preposition the label takes its case like any other of the app's words, and the colon or
 * dash that set it apart goes: «tuż za stacją kolejową Barnhill», not «tuż za Stacja kolejowa –
 * Barnhill». With only a space between them, a one-word label can't be told from a name («Park
 * Tivoli»), so that is left alone.
 */
internal fun nameAfterLabel(word: String, rest: String): String? = when {
    rest.startsWith(": ") -> rest.substring(1)
    rest.startsWith(" – ") -> rest.substring(2)
    ' ' in word && rest.length > 1 && rest[0] == ' ' && !rest[1].isLowerCase() && rest[1] != '–' -> rest
    else -> null
}

// ---------------------------------------------------------------------------------------------
// Greek: the article agrees with the road word, which takes the accusative or the genitive.
// ---------------------------------------------------------------------------------------------

// The templates write the feminine «Στην %1$s» and «κατά μήκος της %1$s», which is right for a street
// name (οδός is feminine) and for a road number, but not for the app's own «Δρόμος» and «Μονοπάτι».
// «{el:Στην %1$s}» becomes «Στον δρόμο που…», «{el:της %1$s}» «του μονοπατιού προς…». Any other name
// keeps the template's wording.
private val greekMarker = Regex("\\{el:([Σσ]την|της) ([^{}]+)\\}")

/** A road word's article after σε and in the genitive, with the matching forms of the word. */
private class GreekWord(val at: String, val accusative: String, val of: String, val genitive: String)

private val greekWords: Map<String, GreekWord> = buildMap {
    fun masculine(stem: String) = put(stem + "ος", GreekWord("στον", stem + "ο", "του", stem + "ου"))
    listOf("δρόμ", "χωματόδρομ", "αυτοκινητόδρομ", "λεωφορειόδρομ", "ποδηλατόδρομ", "πεζόδρομ",
        "σιδηρόδρομ").forEach { masculine(it) }
    put("καθοδηγούμενος λεωφορειόδρομος",
        GreekWord("στον", "καθοδηγούμενο λεωφορειόδρομο", "του", "καθοδηγούμενου λεωφορειόδρομου"))
    put("μονοπάτι", GreekWord("στο", "μονοπάτι", "του", "μονοπατιού"))
    put("πεζοδρόμιο", GreekWord("στο", "πεζοδρόμιο", "του", "πεζοδρομίου"))
    put("εργοτάξιο", GreekWord("στο", "εργοτάξιο", "του", "εργοταξίου"))
    put("τραμ", GreekWord("στο", "τραμ", "του", "τραμ"))
    put("τρένο", GreekWord("στο", "τρένο", "του", "τρένου"))
    put("σκαλιά", GreekWord("στα", "σκαλιά", "των", "σκαλιών"))
    put("εθνική οδός", GreekWord("στην", "εθνική οδό", "της", "εθνικής οδού"))
    put("οδός", GreekWord("στην", "οδό", "της", "οδού"))
    put("λεωφόρος", GreekWord("στη", "λεωφόρο", "της", "λεωφόρου"))
    put("πλατεία", GreekWord("στην", "πλατεία", "της", "πλατείας"))
    put("πίστα", GreekWord("στην", "πίστα", "της", "πίστας"))
    put("αποβάθρα", GreekWord("στην", "αποβάθρα", "της", "αποβάθρας"))
    put("προβλήτα", GreekWord("στην", "προβλήτα", "της", "προβλήτας"))
    put("διάβαση", GreekWord("στη", "διάβαση", "της", "διάβασης"))
}
private val greekWordsLongestFirst = greekWords.keys.sortedByDescending { it.length }

internal fun resolveGreekArticles(text: String): String {
    if ('{' !in text) return text
    return greekMarker.replace(text) { match ->
        val (article, name) = match.destructured
        val lower = name.lowercase()
        val key = greekWordsLongestFirst.firstOrNull {
            lower.startsWith(it) && name.getOrNull(it.length)?.isLetter() != true
        } ?: return@replace "$article $name"
        val word = greekWords.getValue(key)
        val rest = name.substring(key.length)
        // «λεωφόρος Αλεξάνδρας» is a name and keeps its capital; «μονοπάτι προς…» is not
        val isName = name[0].isUpperCase() && rest.length > 1 && rest[1].isUpperCase()
        fun written(form: String) = if (isName) form.replaceFirstChar { it.uppercaseChar() } else form
        if (article == "της") {
            word.of + " " + written(word.genitive) + rest
        } else {
            capitaliseLike(article, word.at) + " " + written(word.accusative) + rest
        }
    }
}
