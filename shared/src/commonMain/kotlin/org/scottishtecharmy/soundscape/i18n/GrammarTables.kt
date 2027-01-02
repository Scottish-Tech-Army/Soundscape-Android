package org.scottishtecharmy.soundscape.i18n

// ---------------------------------------------------------------------------------------------
// Polish, Russian, Czech, Slovak, Ukrainian, Croatian, Icelandic, Romanian and Greek:
// «Na {pl-loc:%1$s}» puts the app's own word into the form the template names.
// ---------------------------------------------------------------------------------------------

// This does what [resolveSlavicCases] does for Slovenian and Serbian: a word in the table is declined
// and written small («Na ścieżce do Lennox Park»), and everything else, map names included, stays as
// it is.
//
// Words can come before a bar: «{hr-ins:cestom|%1$s}». They introduce a name («cestom Main Street»)
// and are left out when the word itself is declined («stazom»).
private val tableMarker =
    Regex("\\{(pl|ru|cs|sk|uk|hr|is|ro|el)-([a-z]{3}):(?:([^{}|]+)\\|)?([^{}|]+)\\}")

/**
 * [cases] names the forms after the nominative, in the order that [table] gives them. Each line of
 * [table] is one name. In a word that changes, a bar ends the part that stays the same, and the
 * endings follow it, nominative first: «ścież|ka:ki:ką:ce:kę rowerow|a:ej:ą:ej:ą».
 *
 * The ways come first, then a line with «--», then the places. [connectors] are the words that the
 * confect_name_* templates put straight after a way type. They show that a longer text is a
 * description and not a name. Only a way has a description, so «Hotel do Chiado» is a name although
 * «do» is a connector. GrammarMarkerStringsTest checks all of this against the translations.
 */
private class WordTable(cases: String, connectors: String, table: String) {
    private val cases = cases.split(' ')
    private val connectors = connectors.split(' ').toSet()

    /** The forms of each name by its lowercase nominative, which comes first in the list */
    private val words: Map<String, List<String>> = formsOf(table.substringBefore("--")) + formsOf(table.substringAfter("--"))
    private val ways = formsOf(table.substringBefore("--")).keys
    private val longestFirst = words.keys.sortedByDescending { it.length }

    private fun formsOf(lines: String) = lines.trimIndent().lines().filter { it.isNotBlank() }.associate { line ->
        val forms = List(this.cases.size + 1) { index ->
            line.trim().split(' ').joinToString(" ") { word ->
                if ('|' in word) word.substringBefore('|') + word.substringAfter('|').split(':')[index] else word
            }
        }
        forms[0].lowercase() to forms
    }

    /** The word that [name] is, or that it is a description of */
    fun find(name: String): String? {
        val lower = name.lowercase()
        return longestFirst.firstOrNull {
            lower.startsWith(it) &&
                isDescription(name.substring(it.length), if (it in ways) connectors else emptySet())
        }
    }

    /** The place that [name] starts with as a label, and the name after it: see [nameAfterLabel] */
    fun findLabel(name: String): Pair<String, String>? {
        val lower = name.lowercase()
        for (word in longestFirst) {
            if (word in ways || !lower.startsWith(word)) continue
            val rest = nameAfterLabel(word, name.substring(word.length)) ?: continue
            return word to rest
        }
        return null
    }

    fun form(word: String, case: String): String? = words.getValue(word).getOrNull(cases.indexOf(case) + 1)
}

private val wordTables: Map<String, Lazy<WordTable>> = mapOf(
    "pl" to lazy {
        WordTable("gen ins loc acc", "do przez między obok", """
            dro|ga:gi:gą:dze:gę
            ścież|ka:ki:ką:ce:kę
            schod|y:ów:ami:ach:y
            autostra|da:dy:dą:dzie:dę
            dro|ga:gi:gą:dze:gę główn|a:ej:ą:ej:ą
            ścież|ka:ki:ką:ce:kę rowerow|a:ej:ą:ej:ą
            depta|k:ka:kiem:ku:k
            dro|ga:gi:gą:dze:gę autobusow|a:ej:ą:ej:ą
            to|r:ru:rem:rze:r autobusow|y:ego:ym:ym:y
            to|r:ru:rem:rze:r wyścigow|y:ego:ym:ym:y
            przejści|e:a:em:u:e dla pieszych
            peron|:u:em:ie:
            pomo|st:stu:stem:ście:st
            chodni|k:ka:kiem:ku:k
            --
            główn|e:ego:ym:ym:e wejści|e:a:em:u:e
            wejści|e:a:em:u:e
            przystan|ek:ku:kiem:ku:ek autobusow|y:ego:ym:ym:y
            przystan|ek:ku:kiem:ku:ek tramwajow|y:ego:ym:ym:y
            stacj|a:i:ą:i:ę kolejow|a:ej:ą:ej:ą
            stacj|a:i:ą:i:ę metra
            stacj|a:i:ą:i:ę paliw
            terminal|:u:em:u: promow|y:ego:ym:ym:y
            parking|:u:iem:u:
            plac|:u:em:u: zabaw
            kosz|:a:em:u: na recykling
            kosz|:a:em:u: na śmieci
            skrzyn|ka:ki:ką:ce:kę pocztow|a:ej:ą:ej:ą
            park|:u:iem:u:
            ogr|ód:odu:odem:odzie:ód
            szko|ła:ły:łą:le:łę
            kawiarni|a::ą::ę
            bram|a:y:ą:ie:ę
            mo|st:stu:stem:ście:st
            tunel|:u:em:u:
            wind|a:y:ą:zie:ę
            ław|ka:ki:ką:ce:kę
            wia|ta:ty:tą:cie:tę
            punk|t:tu:tem:cie:t widokow|y:ego:ym:ym:y
            st|ół:ołu:ołem:ole:ół piknikow|y:ego:ym:ym:y
            fontann|a:y:ą:ie:ę
            miejsc|e:a:em:u:e kultu
            kości|ół:oła:ołem:ele:ół
            cmentarz|:a:em:u:
            sklep|:u:em:ie: osiedlow|y:ego:ym:ym:y
            supermarke|t:tu:tem:cie:t
            restauracj|a:i:ą:i:ę
            pub|:u:em:ie:
            ratusz|:a:em:u:
            galeri|a:i:ą:i:ę sztuki
            uniwersyte|t:tu:tem:cie:t
            boisk|o:a:iem:u:o sportow|e:ego:ym:ym:e
            boisk|o:a:iem:u:o piłkarsk|ie:iego:im:im:ie
            basen|:u:em:ie:
            centrum sportow|e:ego:ym:ym:e
            bibliote|ka:ki:ką:ce:kę
            bankoma|t:tu:tem:cie:t
            apte|ka:ki:ką:ce:kę
            szpital|:a:em:u:
            hotel|:u:em:u:
            komisaria|t:tu:tem:cie:t policji
        """)
    },
    "ru" to lazy {
        WordTable("gen ins loc acc dat", "к между через рядом", """
            дорог|а:и:ой:е:у:е
            дорожк|а:и:ой:е:у:е
            грунтов|ая:ой:ой:ой:ую:ой дорог|а:и:ой:е:у:е
            ступен|ьки:ек:ьками:ьках:ьки:ькам
            автомагистрал|ь:и:ью:и:ь:и
            магистральн|ая:ой:ой:ой:ую:ой дорог|а:и:ой:е:у:е
            велосипедн|ая:ой:ой:ой:ую:ой дорожк|а:и:ой:е:у:е
            пешеходн|ая:ой:ой:ой:ую:ой улиц|а:ы:ей:е:у:е
            выделенн|ая:ой:ой:ой:ую:ой автобусн|ая:ой:ой:ой:ую:ой дорог|а:и:ой:е:у:е
            направляющ|ая:ей:ей:ей:ую:ей для автобусов
            гоночн|ая:ой:ой:ой:ую:ой трасс|а:ы:ой:е:у:е
            пешеходн|ый:ого:ым:ом:ый:ому переход|:а:ом:е::у
            платформ|а:ы:ой:е:у:е
            пирс|:а:ом:е::у
            тротуар|:а:ом:е::у
            трамва|й:я:ем:е:й:ю
            поезд|:а:ом:е::у
            --
            главн|ый:ого:ым:ом:ый:ому вход|:а:ом:е::у
            вход|:а:ом:е::у
            автобусн|ая:ой:ой:ой:ую:ой остановк|а:и:ой:е:у:е
            трамвайн|ая:ой:ой:ой:ую:ой остановк|а:и:ой:е:у:е
            железнодорожн|ая:ой:ой:ой:ую:ой станци|я:и:ей:и:ю:и
            станци|я:и:ей:и:ю:и метро
            автозаправочн|ая:ой:ой:ой:ую:ой станци|я:и:ей:и:ю:и
            паромн|ый:ого:ым:ом:ый:ому терминал|:а:ом:е::у
            парковк|а:и:ой:е:у:е
            детск|ая:ой:ой:ой:ую:ой площадк|а:и:ой:е:у:е
            смотров|ая:ой:ой:ой:ую:ой площадк|а:и:ой:е:у:е
            спортивн|ая:ой:ой:ой:ую:ой площадк|а:и:ой:е:у:е
            контейнер|:а:ом:е::у для раздельного сбора мусора
            почтов|ый:ого:ым:ом:ый:ому ящик|:а:ом:е::у
            парк|:а:ом:е::у
            сад|:а:ом:е::у
            школ|а:ы:ой:е:у:е
            кафе
            ворот|а::ами:ах:а:ам
            мост|:а:ом:у::у
            туннел|ь:я:ем:е:ь:ю
            лифт|:а:ом:е::у
            скамейк|а:и:ой:е:у:е
            навес|:а:ом:е::у
            стол|:а:ом:е::у для пикника
            фонтан|:а:ом:е::у
            религиозн|ое:ого:ым:ом:ое:ому здани|е:я:ем:и:е:ю
            церк|овь:ви:овью:ви:овь:ви
            кладбищ|е:а:ем:е:е:у
            магазин|:а:ом:е::у товаров повседневного спроса
            супермаркет|:а:ом:е::у
            ресторан|:а:ом:е::у
            паб|:а:ом:е::у
            здани|е:я:ем:и:е:ю администрации
            галере|я:и:ей:е:ю:е
            университет|:а:ом:е::у
            футбольн|ое:ого:ым:ом:ое:ому пол|е:я:ем:е:е:ю
            бассейн|:а:ом:е::у
            спортивн|ый:ого:ым:ом:ый:ому центр|:а:ом:е::у
            библиотек|а:и:ой:е:у:е
            банкомат|:а:ом:е::у
            мусорн|ая:ой:ой:ой:ую:ой корзин|а:ы:ой:е:у:е
            аптек|а:и:ой:е:у:е
            больниц|а:ы:ей:е:у:е
            отел|ь:я:ем:е:ь:ю
            полицейск|ий:ого:им:ом:ий:ому участ|ок:ка:ком:ке:ок:ку
        """)
    },
    "cs" to lazy {
        WordTable("gen ins loc acc", "do spojující u k", """
            silnic|e:e:í:i:i
            pěšin|a:y:ou:ě:u
            schod|y:ů:y:ech:y
            dálnic|e:e:í:i:i
            silnic|e:e:í:i:i pro motorová vozidla
            cyklostez|ka:ky:kou:ce:ku
            pěší zón|a:y:ou:ě:u
            silnic|e:e:í:i:i pouze pro autobusy
            vodicí drá|ha:hy:hou:ze:hu pro autobusy
            závodní drá|ha:hy:hou:ze:hu
            přechod|:u:em:u: pro chodce
            nástupiš|tě:tě:těm:ti:tě
            mol|o:a:em:u:o
            chodník|:u:em:u:
            --
            hlavn|í:ího:ím:ím:í vchod|:u:em:u:
            vchod|:u:em:u:
            autobusov|á:é:ou:é:ou zastáv|ka:ky:kou:ce:ku
            tramvajov|á:é:ou:é:ou zastáv|ka:ky:kou:ce:ku
            vlakov|é:ého:ým:ém:é nádraží|::m::
            stanic|e:e:í:i:i metra
            přístaviš|tě:tě:těm:ti:tě trajektu
            parkoviš|tě:tě:těm:ti:tě
            dětsk|é:ého:ým:ém:é hřiš|tě:tě:těm:ti:tě
            kontejner|:u:em:u: na tříděný odpad
            poštovní schrán|ka:ky:kou:ce:ku
            park|:u:em:u:
            zahrad|a:y:ou:ě:u
            škol|a:y:ou:e:u
            kavárn|a:y:ou:ě:u
            brán|a:y:ou:ě:u
            most|:u:em:ě:
            tunel|:u:em:u:
            výtah|:u:em:u:
            lavič|ka:ky:kou:ce:ku
            přístřeš|ek:ku:kem:ku:ek
            vyhlíd|ka:ky:kou:ce:ku
            piknikov|ý:ého:ým:ém:ý st|ůl:olu:olem:ole:ůl
            fontán|a:y:ou:ě:u
            míst|o:a:em:ě:o bohoslužby
            kostel|:a:em:e:
            hřbitov|:a:em:ě:
            večer|ka:ky:kou:ce:ku
            supermarket|:u:em:u:
            restaurac|e:e:í:i:i
            hospod|a:y:ou:ě:u
            radnic|e:e:í:i:i
            galeri|e:e:í:i:i
            univerzit|a:y:ou:ě:u
            sportovn|í:ího:ím:ím:í hřiš|tě:tě:těm:ti:tě
            fotbalov|é:ého:ým:ém:é hřiš|tě:tě:těm:ti:tě
            bazén|:u:em:u:
            sportovn|í:ího:ím:ím:í centr|um:a:em:u:um
            knihovn|a:y:ou:ě:u
            bankomat|:u:em:u:
            odpadkov|ý:ého:ým:ém:ý koš|:e:em:i:
            lékárn|a:y:ou:ě:u
            nemocnic|e:e:í:i:i
            hotel|:u:em:u:
            čerpací stanic|e:e:í:i:i
            policejní stanic|e:e:í:i:i
        """)
    },
    "sk" to lazy {
        WordTable("gen ins loc acc", "do medzi cez vedľa k", """
            cest|a:y:ou:e:u
            cestičk|a:y:ou:e:u
            schod|y:ov:mi:och:y
            diaľnic|a:e:ou:i:u
            cest|a:y:ou:e:u I. triedy
            cyklochodník|:a:om:u:
            peš|ia:ej:ou:ej:iu ulic|a:e:ou:i:u
            cest|a:y:ou:e:u pre autobusy
            riaden|á:ej:ou:ej:ú autobusov|á:ej:ou:ej:ú dráh|a:y:ou:e:u
            pretekársk|a:ej:ou:ej:u dráh|a:y:ou:e:u
            priechod|:u:om:e: pre chodcov
            nástupiš|te:ťa:ťom:ti:te
            mól|o:a:om:e:o
            chodník|:a:om:u:
            --
            hlavn|ý:ého:ým:om:ý vchod|:u:om:e:
            vchod|:u:om:e:
            autobusov|á:ej:ou:ej:ú zastávk|a:y:ou:e:u
            zastávk|a:y:ou:e:u električky
            železničn|á:ej:ou:ej:ú stanic|a:e:ou:i:u
            stanic|a:e:ou:i:u metra
            trajektov|ý:ého:ým:om:ý terminál|:u:om:i:
            parkovisk|o:a:om:u:o
            detsk|é:ého:ým:om:é ihrisk|o:a:om:u:o
            recyklačn|ý:ého:ým:om:ý kontajner|:a:om:i:
            poštov|á:ej:ou:ej:ú schránk|a:y:ou:e:u
            park|:u:om:u:
            záhrad|a:y:ou:e:u
            škol|a:y:ou:e:u
            kaviar|eň:ne:ňou:ni:eň
            brán|a:y:ou:e:u
            most|:a:om:e:
            tunel|:a:om:i:
            výťah|:u:om:u:
            lavičk|a:y:ou:e:u
            prístreš|ok:ku:kom:ku:ok
            vyhliadk|a:y:ou:e:u
            st|ôl:ola:olom:ole:ôl na piknik
            fontán|a:y:ou:e:u
            miest|o:a:om:e:o bohoslužieb
            kostol|:a:om:e:
            cintorín|:a:om:e:
            večierk|a:y:ou:e:u
            supermarket|:u:om:e:
            reštauráci|a:e:ou:i:u
            krčm|a:y:ou:e:u
            radnic|a:e:ou:i:u
            galéri|a:e:ou:i:u
            univerzit|a:y:ou:e:u
            športov|é:ého:ým:om:é ihrisk|o:a:om:u:o
            futbalov|é:ého:ým:om:é ihrisk|o:a:om:u:o
            bazén|:a:om:e:
            športov|é:ého:ým:om:é centr|um:a:om:e:um
            knižnic|a:e:ou:i:u
            bankomat|:u:om:e:
            odpadkov|ý:ého:ým:om:ý k|ôš:oša:ošom:oši:ôš
            lekár|eň:ne:ňou:ni:eň
            nemocnic|a:e:ou:i:u
            hotel|:a:om:i:
            čerpac|ia:ej:ou:ej:iu stanic|a:e:ou:i:u
            policajn|á:ej:ou:ej:ú stanic|a:e:ou:i:u
        """)
    },
    "uk" to lazy {
        WordTable("gen ins loc acc", "між через поруч", """
            доро|га:ги:гою:зі:гу
            стеж|ка:ки:кою:ці:ку
            ґрунтов|а:ої:ою:ій:у доро|га:ги:гою:зі:гу
            сход|и:ів:ами:ах:и
            автомагістрал|ь:і:лю:і:ь
            транзитн|а:ої:ою:ій:у доро|га:ги:гою:зі:гу
            велосипедн|а:ої:ою:ій:у доріж|ка:ки:кою:ці:ку
            пішохідн|а:ої:ою:ій:у вулиц|я:і:ею:і:ю
            автобусн|а:ої:ою:ій:у доро|га:ги:гою:зі:гу
            автобусн|а:ої:ою:ій:у доро|га:ги:гою:зі:гу з напрямними
            гоночн|а:ої:ою:ій:у трас|а:и:ою:і:у
            пішохідн|ий:ого:им:ому:ий перех|ід:оду:одом:оді:ід
            платформ|а:и:ою:і:у
            пірс|:у:ом:і:
            тротуар|:у:ом:і:
            --
            головн|ий:ого:им:ому:ий вх|ід:оду:одом:оді:ід
            вх|ід:оду:одом:оді:ід
            автобусн|а:ої:ою:ій:у зупин|ка:ки:кою:ці:ку
            трамвайн|а:ої:ою:ій:у зупин|ка:ки:кою:ці:ку
            залізничн|а:ої:ою:ій:у станці|я:ї:єю:ї:ю
            станці|я:ї:єю:ї:ю метро
            автозаправн|а:ої:ою:ій:у станці|я:ї:єю:ї:ю
            поромн|ий:ого:им:ому:ий термінал|:у:ом:і:
            парков|ка:ки:кою:ці:ку
            дитяч|ий:ого:им:ому:ий майданчик|:а:ом:у:
            оглядов|ий:ого:им:ому:ий майданчик|:а:ом:у:
            спортивн|ий:ого:им:ому:ий майданчик|:а:ом:у:
            контейнер|:а:ом:і: для вторсировини
            поштов|а:ої:ою:ій:у скринь|ка:ки:кою:ці:ку
            парк|:у:ом:у:
            сад|:у:ом:у:
            школ|а:и:ою:і:у
            кафе
            вор|ота:іт:отами:отах:ота
            м|іст:осту:остом:осту:іст
            тунел|ь:ю:ем:і:ь
            ліфт|:а:ом:і:
            лав|а:и:ою:і:у
            навіс|:у:ом:і:
            ст|іл:олу:олом:олі:іл для пікніка
            фонтан|:у:ом:і:
            культов|а:ої:ою:ій:у споруд|а:и:ою:і:у
            церк|ва:ви:вою:ві:ву
            кладовищ|е:а:ем:і:е
            мінімаркет|:у:ом:і:
            супермаркет|:у:ом:і:
            ресторан|:у:ом:і:
            паб|:у:ом:і:
            адміністраці|я:ї:єю:ї:ю населеного пункту
            галере|я:ї:єю:ї:ю
            університет|:у:ом:і:
            футбольн|е:ого:им:ому:е пол|е:я:ем:і:е
            басейн|:у:ом:і:
            спортивн|ий:ого:им:ому:ий центр|:у:ом:і:
            бібліоте|ка:ки:кою:ці:ку
            банкомат|:а:ом:і:
            кошик|:а:ом:у: для сміття
            апте|ка:ки:кою:ці:ку
            лікар|ня:ні:нею:ні:ню
            готел|ь:ю:ем:і:ь
            поліцейськ|а:ої:ою:ій:у дільниц|я:і:ею:і:ю
        """)
    },
    "hr" to lazy {
        WordTable("gen ins loc", "do između pored bez", """
            cest|a:e:om:i
            staz|a:e:om:i
            stepenic|e:a:ama:ama
            autocest|a:e:om:i
            magistraln|a:e:om:oj cest|a:e:om:i
            biciklističk|a:e:om:oj staz|a:e:om:i
            pješačk|a:e:om:oj ulic|a:e:om:i
            cest|a:e:om:i samo za autobuse
            vođen|a:e:om:oj autobusn|a:e:om:oj tra|ka:ke:kom:ci
            trkališt|e:a:em:u
            pješačk|i:og:im:om prijelaz|:a:om:u
            peron|:a:om:u
            mol|:a:om:u
            pločnik|:a:om:u
            --
            glavn|i:og:im:om ulaz|:a:om:u
            ulaz|:a:om:u
            autobusn|o:og:im:om stajališt|e:a:em:u
            tramvajsk|o:og:im:om stajališt|e:a:em:u
            željezničk|i:og:im:om kolodvor|:a:om:u
            metro stanic|a:e:om:i
            trajektn|i:og:im:om terminal|:a:om:u
            parkirališt|e:a:em:u
            dječj|e:eg:im:em igrališt|e:a:em:u
            spremnik|:a:om:u za reciklažu
            poštansk|i:og:im:om sandučić|:a:em:u
            park|:a:om:u
            vrt|:a:om:u
            škol|a:e:om:i
            kafić|:a:em:u
            vrat|a:a:ima:ima
            most|:a:om:u
            tunel|:a:om:u
            dizal|o:a:om:u
            klup|a:e:om:i
            nadstrešnic|a:e:om:i
            vidikov|ac:ca:cem:cu
            stol|:a:om:u za piknik
            fontan|a:e:om:i
            vjersk|i:og:im:om objekt|:a:om:u
            crkv|a:e:om:i
            groblj|e:a:em:u
            trgovin|a:e:om:i mješovitom robom
            supermarket|:a:om:u
            restoran|:a:om:u
            pub|:a:om:u
            gradsk|a:e:om:oj vijećnic|a:e:om:i
            galerij|a:e:om:i
            sveučilišt|e:a:em:u
            sportsk|o:og:im:om igrališt|e:a:em:u
            nogometn|o:og:im:om igrališt|e:a:em:u
            bazen|:a:om:u
            sportsk|i:og:im:om cent|ar:ra:rom:ru
            knjižnic|a:e:om:i
            bankomat|:a:om:u
            koš|:a:em:u za otpatke
            ljekarn|a:e:om:i
            bolnic|a:e:om:i
            hotel|:a:om:u
            benzinsk|a:e:om:oj postaj|a:e:om:i
            policijsk|a:e:om:oj postaj|a:e:om:i
        """)
    },
    "is" to lazy {
        WordTable("acc dat gen", "til um sem við að", """
            veg|ur::i:ar
            stíg|ur:::s
            slóð|i:a:a:a
            tr|öppur:öppur:öppum:appa
            hraðbraut|:::ar
            stofnveg|ur::i:ar
            hjólastíg|ur:::s
            göngug|ata:ötu:ötu:ötu
            strætóbraut|:::ar
            leiðstýrð|:a:ri:rar strætóbraut|:::ar
            keppnisbraut|:::ar
            gangbraut|:::ar
            pall|ur::i:s
            bryggj|a:u:u:u
            gangstétt|:::ar
            --
            aðalinngang|ur::i:s
            inngang|ur::i:s
            stoppistöð|:::var
            sporvagnastopp|::i:s
            lestarstöð|:::var
            neðanjarðarlestarstöð|:::var
            ferjuh|öfn:öfn:öfn:afnar
            bílastæði|:::s
            leiksvæði|:::s
            endurvinnslutunn|a:u:u:u
            póstkass|i:a:a:a
            almenningsgarð|ur::i:s
            garð|ur::i:s
            skól|i:a:a:a
            kaffihús|::i:s
            hlið|::i:s
            brú|:::ar
            g|öng:öng:öngum:anga
            lyft|a:u:u:u
            bekk|ur:::jar með borði
            bekk|ur:::jar
            skýli|:::s
            útsýnisstað|ur:::ar
            gosbrunn|ur::i:s
            guðshús|::i:s
            kirkj|a:u:u:u
            grafreit|ur:::s
            hverfisbúð|:::ar
            matvöruverslun|:::ar
            veitingastað|ur:::ar
            krá|:::r
            ráðhús|::i:s
            gallerí|::i:s
            háskól|i:a:a:a
            íþróttav|öllur:öll:elli:allar
            fótboltav|öllur:öll:elli:allar
            sundlaug|:::ar
            íþróttamiðstöð|:::var
            bókas|afn:afn:afni:afns
            hraðbank|i:a:a:a
            ruslatunn|a:u:u:u
            apótek|::i:s
            sjúkrahús|::i:s
            hótel|::i:s
            eldsneytisstöð|:::var
            lögreglustöð|:::var
        """)
    },
    // After a preposition, a Romanian noun takes its article only if something describes it: «până la
    // peron», but «până la locul de joacă» and «pe cărarea până la Lennox Park». See [resolveWordTables].
    "ro" to lazy {
        WordTable("def", "până între lângă", """
            drum|:ul
            cărar|e:ea
            drum|:ul de pământ
            scăr|i:ile
            autostra|dă:da
            drum|:ul principal
            pist|ă:a de biciclete
            stra|dă:da pietonală
            drum|:ul pentru autobuze
            cal|e:ea ghidată pentru autobuze
            pist|ă:a de curse
            trecer|e:ea de pietoni
            peron|:ul
            debarcader|:ul
            trotuar|:ul
            --
            intrar|e:ea principală
            intrar|e:ea
            stați|e:a de autobuz
            stați|e:a de tramvai
            gar|ă:a
            stați|e:a de metrou
            terminal|:ul de feribot
            parcar|e:ea
            loc|:ul de joacă
            coș|:ul de reciclare
            cuti|e:a poștală
            parc|:ul
            grădin|ă:a
            școal|ă:a
            cafenea|:ua
            poart|ă:a
            pod|:ul
            tunel|:ul
            lift|:ul
            băncuț|ă:a
            adăpost|:ul
            punct|:ul panoramic
            mas|ă:a de picnic
            fântân|ă:a arteziană
            lăcaș|:ul de cult
            biseric|ă:a
            cimitir|:ul
            magazin|:ul alimentar
            supermarket|:ul
            restaurant|:ul
            pub|:ul
            primări|e:a
            galeri|e:a de artă
            universitate|:a
            teren|:ul de sport
            teren|:ul de fotbal
            piscin|ă:a
            centru|:l sportiv
            bibliotec|ă:a
            bancomat|:ul
            coș|:ul de gunoi
            farmaci|e:a
            spital|:ul
            hotel|:ul
            stați|e:a de combustibil
            secți|e:a de poliție
        """)
    },
    // Only for the templates without an article. «{el:Στην %1$s}» is resolved by [resolveGreekArticles].
    "el" to lazy {
        WordTable("gen acc", "προς που δίπλα με", """
            δρόμ|ος:ου:ο
            μονοπ|άτι:ατιού:άτι
            χωματόδρομ|ος:ου:ο
            σκαλ|ιά:ιών:ιά
            αυτοκινητόδρομ|ος:ου:ο
            εθνικ|ή:ής:ή οδ|ός:ού:ό
            ποδηλατόδρομ|ος:ου:ο
            πεζόδρομ|ος:ου:ο
            λεωφορειόδρομ|ος:ου:ο
            καθοδηγούμεν|ος:ου:ο λεωφορειόδρομ|ος:ου:ο
            πίστ|α:ας:α αγώνων
            διάβασ|η:ης:η πεζών
            αποβάθρ|α:ας:α σταθμού
            προβλήτ|α:ας:α
            πεζοδρ|όμιο:ομίου:όμιο
            --
            κύρι|α:ας:α ε|ίσοδος:ισόδου:ίσοδο
            ε|ίσοδος:ισόδου:ίσοδο
            στάσ|η:ης:η λεωφορείου
            στάσ|η:ης:η τραμ
            σιδηροδρομικ|ός:ού:ό σταθμ|ός:ού:ό
            σταθμ|ός:ού:ό μετρό
            τερματικ|ός:ού:ό σταθμ|ός:ού:ό φέρι
            χώρ|ος:ου:ο στάθμευσης
            παιδικ|ή:ής:ή χαρ|ά:άς:ά
            κάδ|ος:ου:ο ανακύκλωσης
            γραμματοκιβ|ώτιο:ωτίου:ώτιο
            πάρκ|ο:ου:ο
            κήπ|ος:ου:ο
            σχολεί|ο:ου:ο
            καφέ
            πύλ|η:ης:η
            γέφυρ|α:ας:α
            σήραγγ|α:ας:α
            ανελκυστήρ|ας:α:α
            παγκ|άκι:ακιού:άκι
            στ|έγαστρο:εγάστρου:έγαστρο
            σημεί|ο:ου:ο θέας
            τραπ|έζι:εζιού:έζι πικνίκ
            σιντριβ|άνι:ανιού:άνι
            τόπ|ος:ου:ο λατρείας
            εκκλησί|α:ας:α
            νεκροταφεί|ο:ου:ο
            ψιλικατζίδικ|ο:ου:ο
            σούπερ μάρκετ
            εστιατ|όριο:ορίου:όριο
            παμπ
            δημαρχεί|ο:ου:ο
            γκαλερί
            πανεπιστ|ήμιο:ημίου:ήμιο
            γ|ήπεδο:ηπέδου:ήπεδο
            γ|ήπεδο:ηπέδου:ήπεδο ποδοσφαίρου
            πισίν|α:ας:α
            αθλητικ|ό:ού:ό κέντρ|ο:ου:ο
            βιβλιοθήκ|η:ης:η
            καλ|άθι:αθιού:άθι αχρήστων
            φαρμακεί|ο:ου:ο
            νοσοκομεί|ο:ου:ο
            ξενοδοχεί|ο:ου:ο
            πρατ|ήριο:ηρίου:ήριο καυσίμων
            αστυνομικ|ό:ού:ό τμήμ|α:ατος:α
        """)
    },
)

// Only the app's own words are in small letters here
private val russianWith = Regex(" с (?=[сзшж][бвгджзклмнпрстфхцчшщ])")

internal fun resolveWordTables(text: String): String {
    if ('{' !in text) return text
    var russian = false
    val resolved = tableMarker.replace(text) { match ->
        val (language, case, label, name) = match.destructured
        val asWritten = if (label.isEmpty()) name else "$label $name"
        val table = wordTables.getValue(language).value
        val described = table.find(name)
        val labelled = if (described == null) table.findLabel(name) else null
        val word = described ?: labelled?.first ?: return@replace asWritten
        val rest = labelled?.second ?: name.substring(word.length)
        val bare = language == "ro" && ' ' !in word && !rest.startsWith(' ')
        val form = if (bare) word else table.form(word, case) ?: return@replace asWritten
        if (language == "ru") russian = true
        form + rest
    }
    // «Рядом с» is outside the marker, and becomes «Рядом со» before «школой», «станцией», «столом»
    return if (russian) russianWith.replace(resolved, " со ") else resolved
}

// ---------------------------------------------------------------------------------------------
// Bengali: «{bn:%1$s-এ}» and «{bn:%1$s-এর}» join the ending to a word written in Bengali.
// ---------------------------------------------------------------------------------------------

// The ending is written apart after a Latin name («Main Street-এ»), but it is part of a Bengali word,
// and depends on its last sound: «পথ» → «পথে», «রাস্তা» → «রাস্তায়», «জেটি» → «জেটিতে».
private val bengaliMarker = Regex("\\{bn:([^{}|]+)-(এর|এ)\\}")

// What confect_name_to_dead_end puts after the way, which takes the ending: «পথে, কানাগলি»
private const val BENGALI_DEAD_END = ", কানাগলি"

internal fun resolveBengaliEndings(text: String): String {
    if ('{' !in text) return text
    return bengaliMarker.replace(text) { match ->
        val (name, ending) = match.destructured
        val tail = if (name.endsWith(BENGALI_DEAD_END)) BENGALI_DEAD_END else ""
        val word = name.removeSuffix(tail)
        val genitive = ending == "এর"
        val joined = when (word.lastOrNull()) {
            'া' -> if (genitive) "র" else "\u09DF"
            in '\u09BF'..'\u09CC' -> if (genitive) "র" else "তে"
            // A consonant, with or without a dot under it
            in 'ক'..'হ', '\u09BC', in '\u09DC'..'\u09DF' -> if (genitive) "ের" else "ে"
            'ং' -> if (genitive) "\u09DFের" else "\u09DFে"
            else -> "-$ending"
        }
        word + joined + tail
    }
}
