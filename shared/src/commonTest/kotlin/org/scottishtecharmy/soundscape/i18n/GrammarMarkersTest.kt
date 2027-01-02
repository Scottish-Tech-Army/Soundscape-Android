package org.scottishtecharmy.soundscape.i18n

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class GrammarMarkersTest {

    private fun hu(text: String) = resolveGrammarMarkers(text)
    private fun ko(text: String) = resolveGrammarMarkers(text)

    @Test
    fun textWithoutMarkersIsReturnedUnchanged() {
        val text = "Walking north on Main Street (A82)"
        assertEquals(text, resolveGrammarMarkers(text))
        assertEquals("Haladás észak felé az úton", hu("Haladás észak felé az úton"))
    }

    // --- Hungarian -----------------------------------------------------------------------

    @Test
    fun hungarianWordsChooseByFirstLetter() {
        assertEquals("Haladás észak felé a Rákóczi úton", hu("Haladás észak felé a(z) Rákóczi úton"))
        assertEquals("Haladás észak felé az Andrássy úton", hu("Haladás észak felé a(z) Andrássy úton"))
        assertEquals("Járda az Üllői mellett", hu("Járda a(z) Üllői mellett"))
        assertEquals("Járda az őrház mellett", hu("Járda a(z) őrház mellett"))
        assertEquals("Járda a Szent István mellett", hu("Járda a(z) Szent István mellett"))
    }

    @Test
    fun hungarianCapitalisedArticleKeepsItsCase() {
        assertEquals("Az Erzsébet körúton", hu("A(z) Erzsébet körúton"))
        assertEquals("A Váci úton", hu("A(z) Váci úton"))
    }

    @Test
    fun hungarianAbbreviationsAndRoadNumbersGoByLetterName() {
        assertEquals("az M7 úton", hu("a(z) M7 úton"))       // em
        assertEquals("az M0 úton", hu("a(z) M0 úton"))
        assertEquals("az SZTE mellett", hu("a(z) SZTE mellett")) // esz
        assertEquals("az ELTE mellett", hu("a(z) ELTE mellett"))
        assertEquals("a BKV mellett", hu("a(z) BKV mellett"))    // bé
        assertEquals("a K mellett", hu("a(z) K mellett"))        // ká
        assertEquals("az X mellett", hu("a(z) X mellett"))       // iksz
    }

    @Test
    fun hungarianNumbersGoByTheirSpokenForm() {
        assertEquals("az 1-es úton", hu("a(z) 1-es úton"))       // egy
        assertEquals("az 5 közül", hu("a(z) 5 közül"))           // öt
        assertEquals("az 52 közül", hu("a(z) 52 közül"))         // ötvenkettő
        assertEquals("az 500 közül", hu("a(z) 500 közül"))       // ötszáz
        assertEquals("az 1000 közül", hu("a(z) 1000 közül"))     // ezer
        assertEquals("az 1500 közül", hu("a(z) 1500 közül"))     // ezerötszáz
        assertEquals("az 5000 közül", hu("a(z) 5000 közül"))     // ötezer
        assertEquals("az 1000000 közül", hu("a(z) 1000000 közül")) // egymillió
        assertEquals("a 2 közül", hu("a(z) 2 közül"))            // kettő
        assertEquals("a 12 közül", hu("a(z) 12 közül"))          // tizenkettő
        assertEquals("a 15 közül", hu("a(z) 15 közül"))          // tizenöt
        assertEquals("a 100 közül", hu("a(z) 100 közül"))        // száz
        assertEquals("a 10000 közül", hu("a(z) 10000 közül"))    // tízezer
        assertEquals("a 0 közül", hu("a(z) 0 közül"))            // nulla
    }

    @Test
    fun hungarianResolvesEveryMarkerInAString() {
        assertEquals(
            "A Kossuth úton, az Arany János és a Petőfi között",
            hu("A(z) Kossuth úton, a(z) Arany János és a(z) Petőfi között"),
        )
    }

    @Test
    fun hungarianLooksPastOpeningQuotes() {
        assertEquals("az „Oktogon” felé", hu("a(z) „Oktogon” felé"))
        assertEquals("a \"Blaha\" felé", hu("a(z) \"Blaha\" felé"))
    }

    @Test
    fun hungarianWithNothingToFollowFallsBackToA() {
        assertEquals("Járda a , majd", hu("Járda a(z) , majd"))
        assertEquals("Járda a", hu("Járda a(z)"))
    }

    @Test
    fun hungarianMarkerInsideAWordIsLeftAlone() {
        assertEquals("Pizza(z) Bar", hu("Pizza(z) Bar"))
    }

    // Road names below are real ones from the Budapest extract.
    @Test
    fun hungarianRoadCaseInflectsTheNamesOwnStreetWord() {
        assertEquals("Gyaloglás észak felé az Andrássy úton", hu("Gyaloglás észak felé a(z) Andrássy út{úton}"))
        assertEquals("Gyaloglás észak felé a Váci utcán", hu("Gyaloglás észak felé a(z) Váci utca{úton}"))
        assertEquals("A Deák Ferenc téren", hu("A(z) Deák Ferenc tér{úton}"))
        assertEquals("A Hősök terén", hu("A(z) Hősök tere{úton}"))
        assertEquals("Az Erzsébet körúton", hu("A(z) Erzsébet körút{úton}"))
        assertEquals("Az Árpád fejedelem útján", hu("A(z) Árpád fejedelem útja{úton}"))
        assertEquals("A Budai alsó rakparton", hu("A(z) Budai alsó rakpart{úton}"))
        assertEquals("A Liszt Ferenc sétányon", hu("A(z) Liszt Ferenc sétány{úton}"))
        assertEquals("A Kazinczy közön", hu("A(z) Kazinczy köz{úton}"))
        assertEquals("A Margit hídon", hu("A(z) Margit híd{úton}"))
    }

    @Test
    fun hungarianRoadCaseMatchesCompoundsLongestFirst() {
        assertEquals("A Nagykörúton", hu("A(z) Nagykörút{úton}"))
        assertEquals("A Bajcsy-Zsilinszky úton", hu("A(z) Bajcsy-Zsilinszky út{úton}"))
        assertEquals("A Duna-korzón", hu("A(z) Duna-korzó{úton}"))
        assertEquals("A Pincesoron", hu("A(z) Pincesor{úton}"))
        assertEquals("A Dunakeszi alagútban", hu("A(z) Dunakeszi alagút{úton}")) // not «alagúton»
        assertEquals("A Városligeti fasoron", hu("A(z) Városligeti fasor{úton}"))
    }

    @Test
    fun hungarianRoadCaseCoversUnnamedWayClassNames() {
        assertEquals("Az Ösvényen", hu("A(z) Ösvény{úton}"))
        assertEquals("Az Úton", hu("A(z) Út{úton}"))
        assertEquals("A Gyalogúton", hu("A(z) Gyalogút{úton}"))
        assertEquals("Az Autópályán", hu("A(z) Autópálya{úton}"))
        assertEquals("A Főútvonalon", hu("A(z) Főútvonal{úton}"))
        assertEquals("A Lépcsőn", hu("A(z) Lépcső{úton}"))
    }

    @Test
    fun hungarianRoadCaseFallsBackToUtonForOtherNames() {
        assertEquals("A Rudas fürdő úton", hu("A(z) Rudas fürdő{úton}"))
        assertEquals("Az M1 (Bécsi út) úton", hu("A(z) M1 (Bécsi út){úton}"))
    }

    @Test
    fun hungarianRoadCaseGivesRouteNumbersTheirSuffix() {
        assertEquals("Az M7-es úton", hu("A(z) M7{úton}"))    // hét
        assertEquals("az M0-s úton", hu("a(z) M0{úton}"))     // nulla
        assertEquals("az M5-ös úton", hu("a(z) M5{úton}"))    // öt
        assertEquals("a 8-as úton", hu("a(z) 8{úton}"))       // nyolc
        assertEquals("a 6-os úton", hu("a(z) 6{úton}"))       // hat
        assertEquals("a 35-ös úton", hu("a(z) 35{úton}"))     // harmincöt
        assertEquals("a 70-es úton", hu("a(z) 70{úton}"))     // hetven
        assertEquals("a 30-as úton", hu("a(z) 30{úton}"))     // harminc
        assertEquals("a 100-as úton", hu("a(z) 100{úton}"))   // száz
        assertEquals("az 1000-es úton", hu("a(z) 1000{úton}")) // ezer
        // Already written with its suffix: left alone.
        assertEquals("az M7-es úton", hu("a(z) M7-es{úton}"))
    }

    @Test
    fun hungarianNumberSuffixFollowsTheLastWordSaid() {
        val expected = mapOf(
            "1" to "-es", "2" to "-es", "3" to "-as", "4" to "-es", "5" to "-ös",
            "6" to "-os", "7" to "-es", "8" to "-as", "9" to "-es", "0" to "-s",
            "10" to "-es", "20" to "-as", "30" to "-as", "40" to "-es", "50" to "-es",
            "60" to "-as", "70" to "-es", "80" to "-as", "90" to "-es",
            "200" to "-as", "2000" to "-es", "121" to "-es", "86" to "-os",
        )
        for ((digits, suffix) in expected) assertEquals(suffix, hungarianNumberSuffix(digits), digits)
    }

    @Test
    fun hungarianRoadCaseWorksInRealTemplates() {
        assertEquals(
            "A Kossuth Lajos utcán, az Astoria és a Ferenciek tere között",
            hu("A(z) Kossuth Lajos utca{úton}, a(z) Astoria és a(z) Ferenciek tere között"),
        )
        assertEquals("Nem mozogsz a Rákóczi úton", hu("Nem mozogsz a(z) Rákóczi út{úton}"))
    }

    @Test
    fun hungarianTerminativeAttachesToTheName() {
        assertEquals(
            "A Rákóczi úton, 120 méter a Váci utcáig",
            hu("A(z) Rákóczi út{úton}, 120 méter a(z) Váci utca{-ig}"),
        )
        assertEquals("a Hősök teréig", hu("a(z) Hősök tere{-ig}"))
        assertEquals("az Astoriáig", hu("a(z) Astoria{-ig}"))
        assertEquals("a Deák Ferenc térig", hu("a(z) Deák Ferenc tér{-ig}"))
        assertEquals("az Erzsébet körútig", hu("a(z) Erzsébet körút{-ig}"))
        assertEquals("a Kazinczy közig", hu("a(z) Kazinczy köz{-ig}"))
        assertEquals("az M7-ig", hu("a(z) M7{-ig}"))
        assertEquals("a BKV-ig", hu("a(z) BKV{-ig}"))
    }

    // --- Korean --------------------------------------------------------------------------

    @Test
    fun koreanParticlesFollowTheFinalConsonant() {
        // 강남역 ends in ㄱ, 서초 in a vowel.
        assertEquals("강남역을 지나는 길", ko("강남역을(를) 지나는 길"))
        assertEquals("서초를 지나는 길", ko("서초을(를) 지나는 길"))
        assertEquals("강남역과 서초를 연결하는 길", ko("강남역과(와) 서초을(를) 연결하는 길"))
        assertEquals("서초와 강남역을 연결하는 길", ko("서초과(와) 강남역을(를) 연결하는 길"))
        assertEquals("강남역이 있습니다", ko("강남역이(가) 있습니다"))
        assertEquals("서초가 있습니다", ko("서초이(가) 있습니다"))
        assertEquals("강남역은", ko("강남역은(는)"))
        assertEquals("서초는", ko("서초은(는)"))
    }

    @Test
    fun koreanReversedMarkerOrderIsResolvedTheSameWay() {
        assertEquals("강남역을", ko("강남역를(을)"))
        assertEquals("서초를", ko("서초를(을)"))
        assertEquals("서초와", ko("서초와(과)"))
    }

    @Test
    fun koreanRoTakesRoAfterAVowelOrRieul() {
        assertEquals("강남역으로 이어지는 길", ko("강남역(으)로 이어지는 길"))
        assertEquals("서초로 이어지는 길", ko("서초(으)로 이어지는 길"))
        assertEquals("서울로 이어지는 길", ko("서울(으)로 이어지는 길"))
        // ㄹ is only special for (으)로.
        assertEquals("서울을 지나는 길", ko("서울을(를) 지나는 길"))
    }

    @Test
    fun koreanCopulaIsDroppedAfterAVowel() {
        assertEquals("강남역이라는 경로를 찾을 수 없습니다", ko("강남역(이)라는 경로를 찾을 수 없습니다"))
        assertEquals("출근길이라는 경로", ko("출근길(이)라는 경로"))
        assertEquals("학교라는 경로를 찾을 수 없습니다", ko("학교(이)라는 경로를 찾을 수 없습니다"))
    }

    @Test
    fun koreanNumbersAreReadInSinoKorean() {
        assertEquals("1번 출구로", ko("1번 출구(으)로"))
        assertEquals("7로", ko("7(으)로"))        // 칠
        assertEquals("3으로", ko("3(으)로"))      // 삼
        assertEquals("2로", ko("2(으)로"))        // 이
        assertEquals("10을", ko("10을(를)"))      // 십
        assertEquals("100을", ko("100을(를)"))    // 백
        assertEquals("5를", ko("5을(를)"))        // 오
        assertEquals("M7을", ko("M7을(를)"))      // 칠
    }

    @Test
    fun koreanLatinTextGoesByLetterNameOrSpelling() {
        assertEquals("KTX를", ko("KTX을(를)"))              // 엑스
        assertEquals("BTL을", ko("BTL을(를)"))              // 엘
        assertEquals("A로", ko("A(으)로"))                 // 에이
        assertEquals("Main Street를", ko("Main Street을(를)")) // 스트리트
        assertEquals("City Hall을", ko("City Hall을(를)"))     // 홀
        assertEquals("City Hall로", ko("City Hall(으)로"))
        assertEquals("Gangnam을", ko("Gangnam을(를)"))         // 강남
        assertEquals("Sinchon을", ko("Sinchon을(를)"))         // 신촌
        assertEquals("Wangsimni를", ko("Wangsimni을(를)"))     // 왕십리
    }

    @Test
    fun koreanLooksPastClosingQuotes() {
        assertEquals("“강남역”을", ko("“강남역”을(를)"))
        assertEquals("'서초'를", ko("'서초'을(를)"))
    }

    @Test
    fun koreanFallsBackToTheUnbracketedForm() {
        assertEquals("江南을", ko("江南을(를)"))
        assertEquals("를 지나는 길", ko("를(을) 지나는 길"))
        assertEquals("로 이어지는 길", ko("(으)로 이어지는 길"))
        assertEquals("라는 경로", ko("(이)라는 경로"))
    }

    @Test
    fun koreanRealTemplatesResolve() {
        assertEquals(
            "서초역을 지나 강남대로로 이어지는 테헤란로",
            ko("서초역을(를) 지나 강남대로(으)로 이어지는 테헤란로"),
        )
        assertEquals(
            "논현로와 강남대로를 연결하는 테헤란로",
            ko("논현로과(와) 강남대로을(를) 연결하는 테헤란로"),
        )
    }

    // --- Turkish -------------------------------------------------------------------------

    private fun tr(text: String) = resolveGrammarMarkers(text)

    @Test
    fun turkishLocativeFollowsHarmonyAndHardening() {
        assertEquals("İstanbul'da", tr("İstanbul'{DA}"))
        assertEquals("Kadıköy'de", tr("Kadıköy'{DA}"))
        assertEquals("Park'ta", tr("Park'{DA}"))
        assertEquals("Beşiktaş'ta", tr("Beşiktaş'{DA}"))
        assertEquals("Üsküdar'dan", tr("Üsküdar'{DAn}"))
        assertEquals("Bebek'ten", tr("Bebek'{DAn}"))
    }

    @Test
    fun turkishVowelFinalNamesTakeABufferConsonant() {
        assertEquals("Ankara'ya", tr("Ankara'{A}"))
        assertEquals("İzmir'e", tr("İzmir'{A}"))
        assertEquals("Bursa'yı", tr("Bursa'{I}"))
        assertEquals("Ankara'nın", tr("Ankara'{In}"))
        assertEquals("İzmir'in", tr("İzmir'{In}"))
        assertEquals("Konya'da", tr("Konya'{DA}"))
    }

    @Test
    fun turkishDottedAndDotlessIAreKeptApart() {
        assertEquals("Isparta'ya", tr("Isparta'{A}"))
        assertEquals("Iğdır'ın", tr("Iğdır'{In}"))
        assertEquals("İnebolu'nun", tr("İnebolu'{In}"))
    }

    @Test
    fun turkishPossessivePlaceNamesTakeTheExtraN() {
        assertEquals("Atatürk Caddesi'nde", tr("Atatürk Caddesi'{DA}"))
        assertEquals("Bağdat Caddesi'ne", tr("Bağdat Caddesi'{A}"))
        // English street words with a silent last letter go by their sound
        assertEquals("Thornwood Drive'a", tr("Thornwood Drive'{A}"))
        assertEquals("Thornwood Place'e", tr("Thornwood Place'{A}"))
        assertEquals("Novar Drive'da", tr("Novar Drive'{DA}"))
        assertEquals("Fifth Avenue'ya", tr("Fifth Avenue'{A}"))
        assertEquals("Byres Road'a", tr("Byres Road'{A}"))
        assertEquals("Moda Parkı'ndan", tr("Moda Parkı'{DAn}"))
        assertEquals("Kadıköy Mahallesi'nin", tr("Kadıköy Mahallesi'{In}"))
        assertEquals("İstiklal Sokağı'nı", tr("İstiklal Sokağı'{I}"))
        assertEquals("Galata Köprüsü'nde", tr("Galata Köprüsü'{DA}"))
        assertEquals("İstanbul Havalimanı'na", tr("İstanbul Havalimanı'{A}"))
        assertEquals("Taksim Meydanı'nda", tr("Taksim Meydanı'{DA}"))
    }

    @Test
    fun turkishStreetAbbreviationsAreReadInFull() {
        assertEquals("Bağdat Cd.'nde", tr("Bağdat Cd.'{DA}"))
        assertEquals("Moda Sk.'na", tr("Moda Sk.'{A}"))
    }

    @Test
    fun turkishNumbersGoByTheirLastSpokenWord() {
        assertEquals("saat 3'te", tr("saat 3'{DA}"))   // üç
        assertEquals("saat 4'te", tr("saat 4'{DA}"))   // dört
        assertEquals("saat 5'te", tr("saat 5'{DA}"))   // beş
        assertEquals("saat 6'da", tr("saat 6'{DA}"))   // altı
        assertEquals("saat 9'da", tr("saat 9'{DA}"))   // dokuz
        assertEquals("saat 10'da", tr("saat 10'{DA}")) // on
        assertEquals("saat 12'de", tr("saat 12'{DA}")) // on iki
        assertEquals("40'ta", tr("40'{DA}"))           // kırk
        assertEquals("60'ta", tr("60'{DA}"))           // altmış
        assertEquals("100'de", tr("100'{DA}"))         // yüz
        assertEquals("2000'de", tr("2000'{DA}"))       // iki bin
        assertEquals("0'da", tr("0'{DA}"))             // sıfır
        assertEquals("3'ün", tr("3'{In}"))
        assertEquals("5'in", tr("5'{In}"))
        assertEquals("2'nin", tr("2'{In}"))
        assertEquals("6'nın", tr("6'{In}"))
        assertEquals("10'un", tr("10'{In}"))
        assertEquals("D100'e", tr("D100'{A}"))
        assertEquals("E5'te", tr("E5'{DA}"))
    }

    @Test
    fun turkishAbbreviationsGoByLetterName() {
        assertEquals("TRT'ye", tr("TRT'{A}"))  // te
        assertEquals("ABD'de", tr("ABD'{DA}")) // de
        assertEquals("THY'nin", tr("THY'{In}")) // ye
        assertEquals("AVM'den", tr("AVM'{DAn}"))
    }

    @Test
    fun turkishRealTemplatesResolve() {
        assertEquals(
            "Moda Caddesi üzerinden Kadıköy İskelesi'nden Bağdat Caddesi'ne",
            tr("Moda Caddesi üzerinden Kadıköy İskelesi'{DAn} Bağdat Caddesi'{A}"),
        )
        assertEquals(
            "İş rotası: 5'in 2. ara noktasında",
            tr("İş rotası: 5'{In} 2. ara noktasında"),
        )
        assertEquals("Kadıköy'den uzaklaşıyorsunuz", tr("Kadıköy'{DAn} uzaklaşıyorsunuz"))
    }

    @Test
    fun turkishCurlyApostropheIsKept() {
        assertEquals("Ankara’ya", tr("Ankara’{A}"))
    }

    @Test
    fun turkishFallsBackToTheFrontForm() {
        assertEquals("★'de", tr("★'{DA}"))
        assertEquals("'e yakın", tr("'{A} yakın"))
    }

    // --- Finnish (names from the Helsinki extract) ------------------------------------------

    private fun fi(text: String) = resolveGrammarMarkers(text)

    @Test
    fun finnishRoadNameTakesTheAdessive() {
        assertEquals("Mannerheimintiellä", fi("{Tiellä Mannerheimintie}"))
        assertEquals("Aleksanterinkadulla, välillä A ja B", fi("{Kadulla Aleksanterinkatu}, välillä A ja B"))
        assertEquals("Matkalla pohjoiseen Hämeentiellä", fi("Matkalla pohjoiseen {tiellä Hämeentie}"))
        assertEquals("Kauppatorilla", fi("{Tiellä Kauppatori}"))
        assertEquals("Kalliomäellä", fi("{Tiellä Kalliomäki}"))
        assertEquals("Kirkkopolulla", fi("{Tiellä Kirkkopolku}"))
        assertEquals("Pitkänsillalla", fi("{Tiellä Pitkänsilta}"))
        assertEquals("Pohjoisesplanadilla", fi("{Kadulla Pohjoisesplanadi}"))
        assertEquals("Muurlan kuntoradalla", fi("{Tiellä Muurlan kuntorata}"))
    }

    @Test
    fun finnishLeadingAdjectiveDeclinesTooButGenitivesDoNot() {
        assertEquals("Vanhalla Vihdintiellä", fi("{Tiellä Vanha Vihdintie}"))
        assertEquals("Itäisellä Harjutiellä", fi("{Tiellä Itäinen Harjutie}"))
        assertEquals("Toisella linjalla", fi("{Kadulla Toinen linja}"))
        assertEquals("Ali-Seppälän tiellä", fi("{Tiellä Ali-Seppälän tie}"))
        assertEquals("Toivo Kuulan polulla", fi("{Tiellä Toivo Kuulan polku}"))
    }

    @Test
    fun finnishUnknownNamesKeepTheLabel() {
        assertEquals("Tiellä Almas väg", fi("{Tiellä Almas väg}"))
        assertEquals("Tiellä Etelä-Pohjoinen 2", fi("{Tiellä Etelä-Pohjoinen 2}"))
        assertEquals("matkalla tiellä E18", fi("matkalla {tiellä E18}"))
    }

    @Test
    fun finnishDescribedWayTakesTheEndingItself() {
        assertEquals("Tiellä kohteiden Pysäköintialue ja Station Road välillä",
            fi("{Tiellä Tie kohteiden Pysäköintialue ja Station Road välillä}"))
        assertEquals("Polulla kohteeseen Kauppatie", fi("{Kadulla Polku kohteeseen Kauppatie}"))
        assertEquals("Polulla, Portaat reitillä", fi("{Tiellä Polku, Portaat reitillä}"))
        assertEquals("Olet paikallasi polulla, umpikuja, Portaat reitillä",
            fi("Olet paikallasi {tiellä Polku, umpikuja, Portaat reitillä}"))
        assertEquals("Jalkakäytävällä tien Mannerheimintie vieressä",
            fi("{Tiellä Jalkakäytävä tien Mannerheimintie vieressä}"))
        assertEquals("Hämeentiellä lukitulle portille", fi("{Tiellä Hämeentie lukitulle portille}"))
        assertEquals("Tiellä M80, umpikuja", fi("{Tiellä M80, umpikuja}"))
        assertEquals("Ohjatulla bussiväylällä", fi("{Tiellä Ohjattu bussiväylä}"))
        assertEquals("Raitiotiellä ja lähellä", fi("{Tiellä raitiotie} ja lähellä"))
        // A comma can be part of a name
        assertEquals("Tiellä Glasgow, Barrhead and Kilmarnock Line", fi("{Tiellä Glasgow, Barrhead and Kilmarnock Line}"))
    }

    @Test
    fun finnishMarkerLeavesOtherBracesAlone() {
        assertEquals("{Jotain muuta}", fi("{Jotain muuta}"))
    }

    // --- Estonian (names from the Tallinn extract) ------------------------------------------

    private fun et(text: String) = resolveGrammarMarkers(text)

    @Test
    fun estonianStreetWordTakesTheAdessive() {
        assertEquals("Pärnu maanteel ja Kesklinna lähedal", et("{Teel Pärnu maantee} ja Kesklinna lähedal"))
        assertEquals("Järvevana teel", et("{Teel Järvevana tee}"))
        assertEquals("Kalda põigul, A ja B vahel", et("{Tänaval Kalda põik}, A ja B vahel"))
        assertEquals("Ei liigu Kadrioru kivisillal", et("Ei liigu {teel Kadrioru kivisild}"))
        assertEquals("Pirita kergliiklusteel", et("{Teel Pirita kergliiklustee}"))
        assertEquals("Nõmme terviserajal", et("{Teel Nõmme terviserada}"))
        assertEquals("Vabaduse väljakul", et("{Tänaval Vabaduse väljak}"))
    }

    @Test
    fun estonianAbbreviationsAreReadInFull() {
        assertEquals("Pärnu maanteel", et("{Teel Pärnu mnt}"))
        assertEquals("Kadrioru puiesteel", et("{Tänaval Kadrioru pst}"))
    }

    @Test
    fun estonianSingleWordNamesAreTanavStreets() {
        assertEquals("Metsa tänaval", et("{Tänaval Metsa}"))
        assertEquals("Ei liigu Tisleri tänaval", et("Ei liigu {teel Tisleri}"))
        assertEquals("Kahala-Hirvli tänaval", et("{Teel Kahala-Hirvli}"))
    }

    @Test
    fun estonianUnnamedWayClassKeepsItsCapital() {
        assertEquals("Rajal", et("{Teel Rada}"))
    }

    @Test
    fun estonianOtherNamesKeepTheLabel() {
        assertEquals("Teel Tallinn–Tartu 2", et("{Teel Tallinn–Tartu 2}"))
        assertEquals("Tänaval E20", et("{Tänaval E20}"))
    }

    @Test
    fun estonianDescribedWayTakesTheEndingItself() {
        assertEquals("Rajal, mis ühendab Tee ja Parkla", et("{Tänaval Rada, mis ühendab Tee ja Parkla}"))
        assertEquals("Rajal kuni Lennox Park", et("{Teel Rada kuni Lennox Park}"))
        assertEquals("Teel, mis lõpeb tupikuga, teel on Trepp", et("{Teel Tee, mis lõpeb tupikuga, teel on Trepp}"))
        assertEquals("Kõnniteel Main Street kõrval", et("{Tänaval Kõnnitee Main Street kõrval}"))
        assertEquals("Rajal peronini", et("{Teel Rada peronini}"))
        assertEquals("Pärnu maanteel lukustatud väravani", et("{Teel Pärnu mnt lukustatud väravani}"))
        assertEquals("Teel M80, teel on Trepp", et("{Teel M80, teel on Trepp}"))
        // A comma can be part of a name
        assertEquals("Teel Glasgow, Barrhead and Kilmarnock Line", et("{Teel Glasgow, Barrhead and Kilmarnock Line}"))
        // A name that only starts like a way type
        assertEquals("Tee Metsa tänaval", et("{Teel Tee Metsa tänav}"))
    }

    @Test
    fun estonianTerminativeJoinsOrdinaryWordsOnly() {
        assertEquals("Rada peronini", et("Rada {kuni Peron}"))
        assertEquals("Tee mänguväljakuni, teel on Trepp", et("Tee {kuni Mänguväljak}, teel on Trepp"))
        assertEquals("Rada kuni Lennox Park", et("Rada {kuni Lennox Park}"))
    }

    // --- Slovenian and Serbian -------------------------------------------------------------

    @Test
    fun slovenianWaysTakeTheCaseTheTemplateNames() {
        val f = ::resolveGrammarMarkers
        assertEquals("Na pešpoti, ki povezuje cesto in Main Street",
            f("Na {sl-loc:Pešpot, ki povezuje cesto in Main Street}"))
        assertEquals("Na cesti do Moor Road tik za pešpotjo", f("Na {sl-loc:Cesta do Moor Road} tik za {sl-ins:Pešpot}"))
        assertEquals("Na pešpoti brez izhoda", f("Na {sl-loc:Pešpot brez izhoda}"))
        assertEquals("Pešpot do zavetja pred dežjem", f("Pešpot do {sl-gen:Zavetje pred dežjem}"))
        assertEquals("Pešpot do poštnega nabiralnika", f("Pešpot do {sl-gen:Poštni nabiralnik}"))
        assertEquals("Vožnja proti severu po hitri cesti", f("Vožnja proti severu po {sl-loc:Hitra cesta}"))
        assertEquals("Pešpot do športnega centra", f("Pešpot do {sl-gen:Športni center}"))
    }

    @Test
    fun serbianWaysTakeTheCaseTheTemplateNames() {
        val f = ::resolveGrammarMarkers
        assertEquals("На стази што спаја паркинг и Station Road", f("На {sr-loc:Стаза што спаја паркинг и Station Road}"))
        assertEquals("На путу непосредно после стазе", f("На {sr-loc:Пут} непосредно после {sr-gen:Стаза}"))
        assertEquals("Стаза до поштанског сандучета", f("Стаза до {sr-gen:Поштанско сандуче}"))
        assertEquals("На трамвајској прузи", f("На {sr-loc:трамвајска пруга}"))
        assertEquals("Путовање ка северу дуж железничке пруге", f("Путовање ка северу дуж {sr-gen:железничка пруга}"))
    }

    @Test
    fun slavicNamesAreLeftAlone() {
        val f = ::resolveGrammarMarkers
        assertEquals("Na Main Street", f("Na {sl-loc:Main Street}"))
        assertEquals("Na M80", f("Na {sl-loc:M80}"))
        assertEquals("Pešpot do Park Tivoli", f("Pešpot do {sl-gen:Park Tivoli}"))
        assertEquals("Na Cesta v Mestni log", f("Na {sl-loc:Cesta v Mestni log}"))
        assertEquals("На Пут Михајла Пупина", f("На {sr-loc:Пут Михајла Пупина}"))
        // Not the start of a longer word
        assertEquals("Na Cestar", f("Na {sl-loc:Cestar}"))
    }

    // --- Tamil -----------------------------------------------------------------------------

    @Test
    fun tamilEndingsJoinTamilWords() {
        val f = ::resolveGrammarMarkers
        assertEquals("சாலையில்", f("{ta:சாலை இல்}"))
        assertEquals("அண்ணா சாலையில், X அருகில்", f("{ta:அண்ணா சாலை இல்}, X அருகில்"))
        assertEquals("காந்தி தெருவில்", f("{ta:காந்தி தெரு இல்}"))
        assertEquals("படிக்கட்டுகளில்", f("{ta:படிக்கட்டுகள் இல்}"))
        assertEquals("பாலத்தில்", f("{ta:பாலம் இல்}"))
        assertEquals("டிராமில்", f("{ta:டிராம் இல்}"))
        assertEquals("மவுண்ட் ரோட்டில்", f("{ta:மவுண்ட் ரோடு இல்}"))
        assertEquals("அடையாறு".dropLast(2) + "ற்றுக்கு", f("{ta:அடையாறு-க்கு}"))
        assertEquals("சந்தில்", f("{ta:சந்து இல்}"))
        assertEquals("பூங்காவில்", f("{ta:பூங்கா இல்}"))
        assertEquals("பாதைக்கு மேலே", f("{ta:பாதை-க்கு} மேலே"))
        assertEquals("திருவள்ளூருக்கு", f("{ta:திருவள்ளூர்-க்கு}"))
        // «இடையே» takes the dative and «உம்» on both: street_description_between
        assertEquals(
            "நடைவழியில், பாலத்துக்கும் படிக்கட்டுகளுக்கும் இடையே",
            f("{ta:நடைவழி இல்}, {ta:பாலம்-க்கு}ம் {ta:படிக்கட்டுகள்-க்கு}ம் இடையே"),
        )
        assertEquals("Hope Street-க்கும் Bath Street-க்கும் இடையே", f("{ta:Hope Street-க்கு}ம் {ta:Bath Street-க்கு}ம் இடையே"))
        assertEquals("ரயில் நிலையத்தை நெருங்குகிறீர்கள்", f("{ta:ரயில் நிலையம்-ஐ} நெருங்குகிறீர்கள்"))
        assertEquals("சென்னையிலிருந்து விலகி", f("{ta:சென்னை இலிருந்து} விலகி"))
    }

    @Test
    fun tamilEndingsStayApartFromOtherNames() {
        val f = ::resolveGrammarMarkers
        assertEquals("Main Street இல்", f("{ta:Main Street இல்}"))
        assertEquals("M80-க்கு", f("{ta:M80-க்கு}"))
        assertEquals("சந்திப்பு 5 இல்", f("{ta:சந்திப்பு 5 இல்}"))
    }

    // --- Marathi and Punjabi ---------------------------------------------------------------

    @Test
    fun marathiPostpositionsJoinTheObliqueOfKnownWords() {
        val f = ::resolveGrammarMarkers
        assertEquals("वाटेवर", f("{mr:वाट|वर}"))
        assertEquals("रस्त्यावर, बोगद्याजवळ", f("{mr:रस्ता|वर}, {mr:बोगदा|जवळ}"))
        assertEquals("पायऱ्यांमार्गे वाट", f("{mr:पायऱ्या|मार्गे} वाट"))
        assertEquals("महात्मा गांधी मार्गावरून उत्तरेकडे", f("{mr:महात्मा गांधी मार्ग|वरून} उत्तरेकडे"))
        assertEquals("मुलांच्या खेळाच्या मैदानापर्यंत वाट", f("{mr:मुलांचे खेळाचे मैदान|पर्यंत} वाट"))
        // A description that ends with the way
        assertEquals("Station Road च्या शेजारील पदपथावर", f("{mr:Station Road च्या शेजारील पदपथ|वर}"))
    }

    @Test
    fun punjabiMasculineWordsTakeTheOblique() {
        val f = ::resolveGrammarMarkers
        assertEquals("ਪੈਦਲ ਰਸਤੇ 'ਤੇ", f("{pa:ਪੈਦਲ ਰਸਤਾ|'ਤੇ}"))
        assertEquals("ਕੱਚੇ ਰਸਤੇ ਤੋਂ ਠੀਕ ਬਾਅਦ", f("{pa:ਕੱਚਾ ਰਸਤਾ|ਤੋਂ ਠੀਕ ਬਾਅਦ}"))
        assertEquals("Douglas House, ਮੁੱਖ ਦਰਵਾਜ਼ੇ ਤੱਕ", f("{pa:Douglas House, ਮੁੱਖ ਦਰਵਾਜ਼ਾ|ਤੱਕ}"))
        assertEquals("ਬੱਚਿਆਂ ਦੇ ਖੇਡ ਮੈਦਾਨ ਤੱਕ", f("{pa:ਬੱਚਿਆਂ ਦਾ ਖੇਡ ਮੈਦਾਨ|ਤੱਕ}"))
        // Feminine, and unchanged
        assertEquals("ਸੜਕ 'ਤੇ", f("{pa:ਸੜਕ|'ਤੇ}"))
        assertEquals("ਸੇਵਾ ਦੇ ਨੇੜੇ", f("{pa:ਸੇਵਾ|ਦੇ ਨੇੜੇ}"))
    }

    @Test
    fun postpositionsGoOnTheWayThatStartsADescription() {
        val f = ::resolveGrammarMarkers
        assertEquals("वाटेवर, डेड एंडपर्यंत", f("{mr:वाट, डेड एंडपर्यंत|वर}"))
        assertEquals("वाटेवरून, डेड एंडपर्यंत, उत्तरेकडे", f("{mr:वाट, डेड एंडपर्यंत|वरून} उत्तरेकडे"))
        assertEquals("ਪੈਦਲ ਰਸਤੇ 'ਤੇ, New pathway ਤੱਕ, ਉੱਤਰ ਵੱਲ", f("{pa:ਪੈਦਲ ਰਸਤਾ, New pathway ਤੱਕ|'ਤੇ} ਉੱਤਰ ਵੱਲ"))
        assertEquals("ਪੈਦਲ ਰਸਤੇ 'ਤੇ, X ਤੱਕ, Y ਦੇ ਨੇੜੇ", f("{pa:ਪੈਦਲ ਰਸਤਾ, X ਤੱਕ|'ਤੇ}, {pa:Y|ਦੇ ਨੇੜੇ}"))
    }

    @Test
    fun postpositionsStayApartFromMapNames() {
        val f = ::resolveGrammarMarkers
        assertEquals("Main Street वर", f("{mr:Main Street|वर}"))
        assertEquals("M80 'ਤੇ", f("{pa:M80|'ਤੇ}"))
        // Not a description, so its commas stay where they are
        assertEquals("Glasgow, Barrhead and Kilmarnock Line वर", f("{mr:Glasgow, Barrhead and Kilmarnock Line|वर}"))
    }

    // --- UK English ------------------------------------------------------------------------

    @Test
    fun englishNamesThatNeedAnArticleGetOne() {
        val f = ::resolveGrammarMarkers
        assertEquals("Travelling north along the M80", f("Travelling north along {en:M80}"))
        assertEquals("On the A81 (Glasgow Road)", f("On {en:A81 (Glasgow Road)}"))
        assertEquals("On the A1(M)", f("On {en:A1(M)}"))
        assertEquals("On the Glasgow, Barrhead and Kilmarnock Line, close to",
            f("On {en:Glasgow, Barrhead and Kilmarnock Line}, close to"))
        assertEquals("On the Forth and Clyde Canal Towpath to dead end",
            f("On {en:Forth and Clyde Canal Towpath to dead end}"))
        assertEquals("Entering the Clyde Tunnel", f("Entering {en:Clyde Tunnel}"))
        assertEquals("Passing over the River Kelvin", f("Passing over {en-over:River Kelvin}"))
        assertEquals("Passing under the North Clyde Line", f("Passing under {en-over:North Clyde Line}"))
        // Roads are crossed too
        assertEquals("Passing over Pollok Avenue", f("Passing over {en-over:Pollok Avenue}"))
        assertEquals("Passing under the B769 (Haggs Road)", f("Passing under {en-over:B769 (Haggs Road)}"))
        assertEquals("Passing over the Allander Water", f("Passing over {en-over:Allander Water}"))
    }

    @Test
    fun englishWaysWithoutANameGetAnArticle() {
        val f = ::resolveGrammarMarkers
        assertEquals("On a path", f("On {en:Path}"))
        assertEquals("On the path to Lennox Park", f("On {en:Path to Lennox Park}"))
        assertEquals("On the cycle path that joins a road and Moor Road", f("On {en:Cycle Path that joins a road and Moor Road}"))
        assertEquals("Path via steps", f("Path via {en:Steps}"))
        assertEquals("Path to Moor Road via a tunnel", f("Path to {en:Moor Road} via {en:Tunnel}"))
        assertEquals("On the road that joins a car park and Station Road",
            f("On {en:Road that joins ${f("{en:Car Park}")} and Station Road}"))
        assertEquals("On the steps to Moor Road", f("On {en:Steps to Moor Road}"))
    }

    @Test
    fun englishStreetNamesTakeNoArticle() {
        val f = ::resolveGrammarMarkers
        for (name in listOf("Main Street", "The Mound", "the train", "River Road", "Path Street", "Road One",
            "Linehouse Lane", "Railway Road", "Tunnel Street", "Kings Way", "St John's Bridge")) {
            assertEquals("On $name", f("On {en:$name}"))
        }
    }

    @Test
    fun englishBusinessesThatLookLikeRoadNumbersTakeNoArticle() {
        val f = ::resolveGrammarMarkers
        for (name in listOf("G1 dental", "DJ55", "AB2T", "NQ64", "A2Z", "O2")) {
            assertEquals("near $name", f("near {en:$name}"))
        }
        for (name in listOf("A90 towards Forfar", "A9 northbound", "M8 to dead end", "B769 via Moor Road", "NCN7", "E17")) {
            assertEquals("On the $name", f("On {en:$name}"))
        }
    }

    @Test
    fun englishStreetsNamedAfterRiversTakeNoArticle() {
        val f = ::resolveGrammarMarkers
        for (name in listOf("River Street", "River Place", "River Leven Drive")) {
            assertEquals("Passing over $name", f("Passing over {en-over:$name}"))
        }
        assertEquals("Passing over the River Street Burn", f("Passing over {en-over:River Street Burn}"))
    }

    @Test
    fun britishStreetsAreNotTakenForStationsAndHospitals() {
        val f = ::resolveGrammarMarkers
        assertEquals("sur Station Road", f("{fr:sur Station Road}"))
        assertEquals("sur Station Road, sans issue", f("{fr:sur Station Road, sans issue}"))
        assertEquals("sur Place Street", f("{fr:sur Place Street}"))
        assertEquals("por Hospital Road", f("{es:por Hospital Road}"))
        assertEquals("a Hospital Road", f("{ca:a Hospital Road}"))
        assertEquals("em Hospital Road", f("{pt:em Hospital Road}"))
        assertEquals("sur la place de la Station", f("{fr:sur Place de la Station}"))
        assertEquals("sur la rue Wall Street", f("{fr:sur Rue Wall Street}"))
        assertEquals("sur l’avenue du Square", f("{fr:sur Avenue du Square}"))
        assertEquals("vers le Centre Commercial Saint-Max Avenue", f("{fr:vers Centre Commercial Saint-Max Avenue}"))
    }

    @Test
    fun namesCanContainTheCharactersThatMarkersUse() {
        fun f(template: String, name: Any): String {
            val names = protectNames(arrayOf(name))
            return resolveGrammarMarkersWithTowns(template.replace("@", names[0].toString()), names.filterIsInstance<TownName>())
        }
        assertEquals("near Craobh {Kroov}", f("near {en:@}", "Craobh {Kroov}"))
        assertEquals("BMW | Kymco जवळ", f("{mr:@|जवळ}", "BMW | Kymco"))
        assertEquals("BMW | Kymco ਦੇ ਨੇੜੇ", f("{pa:@|ਦੇ ਨੇੜੇ}", "BMW | Kymco"))
        assertEquals("de Ponte {Nova}", f("{pt:de @}", TownName("Ponte {Nova}", isDistrict = false)))
        assertEquals("{산}을", f("@을(를)", "{산}"))
        // Text without a marker gets its characters back too
        assertEquals("At A {b|c}", f("At @", "A {b|c}"))
    }

    // --- French (names from the Paris extract) ----------------------------------------------

    private fun fr(text: String) = resolveGrammarMarkers(text)

    @Test
    fun frenchStreetTypesTakeTheirArticle() {
        assertEquals("En direction du nord le long de la rue de Rivoli", fr("En direction du nord le long {fr:de Rue de Rivoli}"))
        assertEquals("Sur le boulevard Haussmann", fr("{fr:Sur Boulevard Haussmann}"))
        assertEquals("Vous approchez de l’avenue des Lys", fr("Vous approchez {fr:de Avenue des Lys}"))
        assertEquals("Trottoir à côté du chemin du Midi", fr("Trottoir à côté {fr:de Chemin du Midi}"))
        assertEquals("Sentier au passage des Hirondelles", fr("Sentier {fr:à Passage des Hirondelles}"))
        assertEquals("Immobile sur l’allée du Bois Ribot", fr("Immobile {fr:sur Allée du Bois Ribot}"))
    }

    @Test
    fun frenchPlaceTypesKeepTheirCapital() {
        assertEquals("À proximité du Lycée Marie Curie", fr("À proximité {fr:de Lycée Marie Curie}"))
        assertEquals("À proximité de l’École maternelle Brunet", fr("À proximité {fr:de École maternelle Brunet}"))
        assertEquals("Au Centre Pompidou", fr("{fr:À Centre Pompidou}"))
    }

    // The name of a building's entrance is built from the app's own words
    @Test
    fun frenchEntrancesTakeTheirArticle() {
        assertEquals(
            "Chemin menant à l’entrée principale de Douglas House via Tunnel",
            fr("Chemin menant {fr:à entrée principale de Douglas House} via Tunnel"),
        )
        assertEquals("À proximité de l’entrée", fr("À proximité {fr:de Entrée}"))
    }

    // A path to something without a name of its own ends in the app's word for it
    @Test
    fun frenchMapFeaturesTakeTheirArticle() {
        assertEquals("Chemin menant à la boîte aux lettres", fr("Chemin menant {fr:à Boîte aux lettres}"))
        assertEquals("Arrêt de bus près de la poubelle de recyclage", fr("Arrêt de bus près {fr:de Poubelle de recyclage}"))
        assertEquals("Route menant à l’aire de jeux", fr("Route menant {fr:à Aire de jeux}"))
    }

    @Test
    fun frenchNamesWithTheirOwnArticleContract() {
        assertEquals("Vous approchez du Bon Marché", fr("Vous approchez {fr:de Le Bon Marché}"))
        assertEquals("À proximité des Halles", fr("À proximité {fr:de Les Halles}"))
        assertEquals("Aux Halles", fr("{fr:À Les Halles}"))
        assertEquals("vers Le Havre, à 5 km", fr("{fr:vers Le Havre}, à 5 km"))
        assertEquals("près de La Défense", fr("près {fr:de La Défense}"))
    }

    @Test
    fun frenchDeElidesBeforeAVowel() {
        assertEquals("près d’Orléans", fr("près {fr:de Orléans}"))
        assertEquals("près de Montmartre", fr("près {fr:de Montmartre}"))
    }

    @Test
    fun frenchDeadEndGetsItsArticle() {
        assertEquals("Sentier à l’impasse", fr("Sentier {fr:à impasse}"))
    }

    // An indefinite article already in the substituted text must be left alone, while a map name
    // still gets its own. (The French dead-end strings said «menant à une impasse» until 2026-10-20;
    // they are now «%1$s sans issue», with no marker, but «menant {fr:à …}» is still used for names.)
    @Test
    fun frenchLeadingToKeepsAnIndefiniteArticle() {
        assertEquals("Sentier menant à une impasse", fr("Sentier menant {fr:à une impasse}"))
        assertEquals("Sentier menant à la rue de Rivoli", fr("Sentier menant {fr:à Rue de Rivoli}"))
    }

    @Test
    fun frenchRealTemplatesResolve() {
        assertEquals(
            "Sur la rue de Rivoli entre la rue du Louvre et le boulevard de Sébastopol",
            fr("{fr:Sur Rue de Rivoli} {fr:entre Rue du Louvre} {fr:et Boulevard de Sébastopol}"),
        )
        assertEquals("Sur la rue de Rivoli, 50 m jusqu’à la place du Châtelet", fr("{fr:Sur Rue de Rivoli}, 50 m jusqu’{fr:à Place du Châtelet}"))
    }

    // --- Spanish (names from the Buenos Aires and San Salvador test tiles) -------------------

    private fun es(text: String) = resolveGrammarMarkers(text)

    @Test
    fun spanishRoadTypesTakeTheirArticle() {
        assertEquals("Caminando hacia el norte por la avenida de Mayo", es("Caminando hacia el norte {es:por Avenida de Mayo}"))
        assertEquals("En la calle Florida", es("{es:En Calle Florida}"))
        assertEquals("A punto de llegar al pasaje Carabelas", es("A punto de llegar {es:a Pasaje Carabelas}"))
        assertEquals("cerca del camino General Belgrano", es("cerca {es:de Camino General Belgrano}"))
        assertEquals("por la Av. Roosevelt", es("{es:por Av. Roosevelt}"))
        assertEquals("En la 2a Calle Poniente", es("{es:En 2a Calle Poniente}"))
    }

    @Test
    fun spanishPlaceTypesKeepTheirCapital() {
        assertEquals("Cerca del Hospital Italiano", es("Cerca {es:de Hospital Italiano}"))
        assertEquals("En la Escuela Nº 12", es("{es:En Escuela Nº 12}"))
    }

    @Test
    fun spanishOnlyElContracts() {
        assertEquals("Cerca del Corte Inglés", es("Cerca {es:de El Corte Inglés}"))
        assertEquals("A punto de llegar al Obelisco", es("A punto de llegar {es:a El Obelisco}"))
        assertEquals("Cerca de La Boca", es("Cerca {es:de La Boca}"))
        assertEquals("En El Salvador", es("{es:En El Salvador}"))
    }

    @Test
    fun spanishPersonNamedStreetsAreLeftAlone() {
        assertEquals("por Juan B. Justo", es("{es:por Juan B. Justo}"))
    }

    // --- Italian ------------------------------------------------------------------------------

    private fun it(text: String) = resolveGrammarMarkers(text)

    @Test
    fun italianPrepositionFusesWithTheNamesArticle() {
        assertEquals("Ti stai avvicinando alla Scala", it("Ti stai avvicinando {it:a La Scala}"))
        assertEquals("Sul Corso", it("{it:Su Il Corso}"))
        assertEquals("lontano dai Navigli", it("lontano {it:da I Navigli}"))
        assertEquals("appena prima dell’Aquila", it("appena prima {it:di L'Aquila}"))
        assertEquals("vicino agli Uffizi", it("vicino {it:a Gli Uffizi}"))
    }

    // The name of a building's entrance is built from the app's own words
    @Test
    fun italianEntrancesTakeTheirArticle() {
        assertEquals(
            "Sentiero che porta all’ingresso principale di Douglas House tramite Galleria",
            it("Sentiero che porta {it:a ingresso principale di Douglas House} tramite Galleria"),
        )
        assertEquals("vicino all’ingresso", it("vicino {it:a Ingresso}"))
    }

    @Test
    fun italianStreetTypesNeedNothing() {
        assertEquals("Su Via Roma", it("{it:Su Via Roma}"))
        assertEquals("Ti stai avvicinando a Piazza Navona", it("Ti stai avvicinando {it:a Piazza Navona}"))
    }

    // --- Portuguese ---------------------------------------------------------------------------

    private fun pt(text: String) = resolveGrammarMarkers(text)

    @Test
    fun portuguesePicksTheArticleFromTheType() {
        assertEquals("Na Rua Augusta", pt("{pt:Na Rua Augusta}"))
        assertEquals("No Largo do Carmo", pt("{pt:Na Largo do Carmo}"))
        assertEquals("Virado para norte no Cais do Sodré", pt("Virado para norte {pt:na Cais do Sodré}"))
        assertEquals("ao longo do Parque Ibirapuera", pt("ao longo {pt:da Parque Ibirapuera}"))
        assertEquals("A aproximar-se da Praça do Comércio", pt("A aproximar-se {pt:de Praça do Comércio}"))
        assertEquals("Em frente ao Mercado da Ribeira", pt("Em frente {pt:a Mercado da Ribeira}"))
        assertEquals("Na Av. Paulista", pt("{pt:Na Av. Paulista}"))
    }

    @Test
    fun portugueseLisbonAndBrazilWords() {
        assertEquals("Nas Escadinhas de São Cristóvão", pt("{pt:Na Escadinhas de São Cristóvão}"))
        assertEquals("A aproximar-se da Azinhaga dos Besouros", pt("A aproximar-se {pt:de Azinhaga dos Besouros}"))
        assertEquals("na Av da Liberdade", pt("{pt:na Av da Liberdade}"))
        assertEquals("No Acesso Norte", pt("{pt:Na Acesso Norte}"))
        assertEquals("Próximo à UBS Centro", pt("Próximo {pt:a UBS Centro}"))
        assertEquals("perto do CTG Rincão", pt("perto {pt:de CTG Rincão}"))
    }

    @Test
    fun portugueseOtherPrepositionsTakeAPlainArticle() {
        assertEquals("Trilho para o Largo do Carmo", pt("Trilho {pt:para Largo do Carmo}"))
        assertEquals("entre a Rua Augusta e o Largo do Chiado", pt("{pt:entre Rua Augusta} {pt:e Largo do Chiado}"))
    }

    @Test
    fun portugueseAppWordsForUnnamedPlacesTakeTheirArticle() {
        assertEquals("Caminho para a Plataforma", pt("Caminho {pt:para Plataforma}"))
        assertEquals("Caminho para o Marco do correio", pt("Caminho {pt:para Marco do correio}"))
        assertEquals("Caminho para o Contentor de reciclagem", pt("Caminho {pt:para Contentor de reciclagem}"))
        assertEquals("Caminho para a Caixa de Correio", pt("Caminho {pt:para Caixa de Correio}"))
        assertEquals("Caminho para a Lixeira de Reciclagem", pt("Caminho {pt:para Lixeira de Reciclagem}"))
        assertEquals("Rua para o Playground", pt("Rua {pt:para Playground}"))
        assertEquals("perto dos Semáforos", pt("perto {pt:de Semáforos}"))
        assertEquals("junto às Ruínas", pt("junto {pt:a Ruínas}"))
    }

    @Test
    fun portugueseNamesOwnArticleFuses() {
        assertEquals("perto da Brasileira", pt("perto {pt:de A Brasileira}"))
    }

    @Test
    fun portugueseUnknownNamesKeepTheTemplateWording() {
        assertEquals("Na Marquês de Pombal", pt("{pt:Na Marquês de Pombal}"))
        assertEquals("Em Lisboa", pt("{pt:Em Lisboa}"))
    }

    // ---- Towns ----

    private fun near(marker: String, town: String, isDistrict: Boolean = false) =
        resolveGrammarMarkersWithTowns("{$marker $town}", listOf(TownName(town, isDistrict)))

    @Test
    fun portugueseTownsTakeNoArticleFromTheirFirstWord() {
        for (town in listOf("Vila Real", "Vila Nova de Gaia", "Vila do Conde", "Vila Velha", "Castelo Branco",
            "Campo Maior", "Ponte de Lima", "Casal de Cambra", "Lisboa", "Jardim")) {
            assertEquals("de $town", near("pt:de", town))
            assertEquals("a $town", near("pt:a", town))
        }
        // The same words still take one in a street or a place
        assertEquals("Na Ponte Vasco da Gama", pt("{pt:Na Ponte Vasco da Gama}"))
        assertEquals("perto do Castelo de São Jorge", pt("perto {pt:de Castelo de São Jorge}"))
    }

    @Test
    fun portugueseTownsAndDistrictsThatTakeAnArticleGetIt() {
        assertEquals("do Porto", near("pt:de", "Porto"))
        assertEquals("ao Rio de Janeiro", near("pt:a", "Rio de Janeiro"))
        assertEquals("da Figueira da Foz", near("pt:de", "Figueira da Foz"))
        assertEquals("da Quinta do Conde", near("pt:de", "Quinta do Conde"))
        assertEquals("do Bairro Alto", near("pt:de", "Bairro Alto", isDistrict = true))
        assertEquals("à Vila Madalena", near("pt:a", "Vila Madalena", isDistrict = true))
    }

    @Test
    fun otherRomanceTownsTakeNoArticleFromTheirFirstWord() {
        assertEquals("de Puente Genil", near("es:de", "Puente Genil"))
        assertEquals("de Casa de Campo", near("es:de", "Casa de Campo"))
        assertEquals("de Colonia del Sacramento", near("es:de", "Colonia del Sacramento"))
        assertEquals("de la colonia Roma Norte", near("es:de", "Colonia Roma Norte", isDistrict = true))
        assertEquals("de Castell d'Aro", near("ca:de", "Castell d'Aro"))
        assertEquals("de Platja d'Aro", near("ca:de", "Platja d'Aro"))
        assertEquals("de Pont Rouge", near("fr:de", "Pont Rouge"))
        assertEquals("du quartier Latin", near("fr:de", "Quartier Latin", isDistrict = true))
    }

    @Test
    fun aTownKeepsItsOwnArticleAndElision() {
        assertEquals("du Havre", near("fr:de", "Le Havre"))
        assertEquals("d’Orléans", near("fr:de", "Orléans"))
        assertEquals("del Escorial", near("es:de", "El Escorial"))
        assertEquals("del Prat de Llobregat", near("ca:de", "El Prat de Llobregat"))
        assertEquals("d'Olot", near("ca:de", "Olot"))
        assertEquals("all’Aquila", near("it:a", "L'Aquila"))
        assertEquals("a Ponte di Legno", near("it:a", "Ponte di Legno"))
    }

    @Test
    fun onlyTheTownInASentenceFollowsTheTownRules() {
        assertEquals("Na Ponte Nova e perto de Ponte de Lima",
            resolveGrammarMarkersWithTowns("{pt:Na Ponte Nova} e perto {pt:de Ponte de Lima}", listOf(TownName("Ponte de Lima", false))))
    }

    // ---- Road numbers ----

    @Test
    fun romanceRoadNumbersTakeTheirArticle() {
        assertEquals("vers le nord le long de la M80", fr("vers le nord le long {fr:de M80}"))
        assertEquals("Sur l’A 13", fr("{fr:Sur A 13}"))
        assertEquals("Sur l’A7", fr("{fr:Sur A7}"))
        assertEquals("Passage au-dessus de la B762 (Barrhead Road)", fr("Passage au-dessus {fr:de B762 (Barrhead Road)}"))
        assertEquals("Viajando al norte por la A-7", es("Viajando al norte {es:por A-7}"))
        assertEquals("En la N-II en la salida 17", es("{es:En N-II} {es:en la salida 17}"))
        assertEquals("Sulla SS1", it("{it:Su SS1}"))
        assertEquals("Sull’A1, 50 m", it("{it:Su A1}, 50 m"))
        assertEquals("verso nord lungo la M80", it("verso nord {it:lungo M80}"))
        assertEquals("lungo l’A1", it("{it:lungo A1}"))
        assertEquals("ao longo da BR-101", pt("ao longo {pt:da BR-101}"))
        assertEquals("A passar por cima da B769 (Haggs Road)", pt("A passar por cima {pt:de B769 (Haggs Road)}"))
        assertEquals("No IC19", pt("{pt:Na IC19}"))
        assertEquals("Na EN 10", pt("{pt:Na EN 10}"))
    }

    @Test
    fun namesThatOnlyStartLikeARoadNumberAreLeftAlone() {
        assertEquals("près de M6 Boutique", fr("près {fr:de M6 Boutique}"))
        assertEquals("cerca de BBVA", es("cerca {es:de BBVA}"))
        assertEquals("vicino a Main Street", it("vicino {it:a Main Street}"))
        assertEquals("lungo Via Roma", it("{it:lungo Via Roma}"))
    }

    // ---- Catalan ----

    private fun ca(text: String) = resolveGrammarMarkers(text)

    @Test
    fun catalanRoadWordsContractAndElide() {
        assertEquals("Al carrer Major", ca("{ca:A Carrer Major}"))
        assertEquals("cap al nord pel passeig de Gràcia", ca("cap al nord {ca:per Passeig de Gràcia}"))
        assertEquals("per l'avinguda Diagonal", ca("{ca:per Avinguda Diagonal}"))
        assertEquals("al costat de la plaça de Sants", ca("al costat {ca:de Plaça de Sants}"))
        assertEquals("entre el carrer Major i la rambla Nova", ca("{ca:entre Carrer Major} {ca:i Rambla Nova}"))
        assertEquals("Camí a l'andana", ca("Camí {ca:a Andana}"))
        assertEquals("Camí per les escales", ca("Camí {ca:per Escales}"))
        assertEquals("Al camí entre New pathway i Station Road", ca("{ca:A Camí entre New pathway i Station Road}"))
        assertEquals("prop de l'Hospital Clínic", ca("prop {ca:de Hospital Clínic}"))
    }

    @Test
    fun catalanRoadNumbersElideByLetterName() {
        assertEquals("cap al nord per l'M80", ca("cap al nord {ca:per M80}"))
        assertEquals("per l'AP-7", ca("{ca:per AP-7}"))
        assertEquals("A la C-32", ca("{ca:A C-32}"))
        assertEquals("per sobre de la B762 (Barrhead Road)", ca("per sobre {ca:de B762 (Barrhead Road)}"))
    }

    @Test
    fun catalanTownsAndOtherNames() {
        assertEquals("a prop d'Olot", ca("a prop {ca:de Olot}"))
        assertEquals("a prop d'Hostafrancs", ca("a prop {ca:de Hostafrancs}"))
        assertEquals("a prop de Girona", ca("a prop {ca:de Girona}"))
        assertEquals("cap al Prat, a 2 km", ca("cap {ca:a El Prat}, a 2 km"))
        assertEquals("prop de la Garriga", ca("prop {ca:de La Garriga}"))
        assertEquals("cap a l'Hospitalet", ca("cap {ca:a L'Hospitalet}"))
        assertEquals("A Main Street", ca("{ca:A Main Street}"))
    }

    // ---- Swedish, Danish, Norwegian, Dutch ----

    private fun germanic(text: String) = resolveGrammarMarkers(text)

    @Test
    fun unnamedWaysTakeAnArticle() {
        assertEquals("På en väg som går mellan A och B", germanic("{sv:På Väg som går mellan A och B}"))
        assertEquals("precis efter en gångväg till New pathway", germanic("precis {sv:efter Gångväg till New pathway}"))
        assertEquals("På en gångväg, återvändsgata", germanic("{sv:På Gångväg, återvändsgata}"))
        assertEquals("På en vej, der forbinder A og B", germanic("{da:På Vej, der forbinder A og B}"))
        assertEquals("På et spor til A", germanic("{da:På Spor til A}"))
        assertEquals("På en bilvei", germanic("{nb:På Bilvei}"))
        assertEquals("Op een weg tussen A en B", germanic("{nl:Op Weg tussen A en B}"))
        assertEquals("U staat stil op een pad", germanic("U staat stil {nl:op Pad}"))
    }

    @Test
    fun namedStreetsTakeNoArticle() {
        assertEquals("På Main Street", germanic("{sv:På Main Street}"))
        assertEquals("På Stig Bergmans väg", germanic("{sv:På Stig Bergmans väg}"))
        assertEquals("På Väg 40", germanic("{sv:På Väg 40}"))
        assertEquals("På Vejlevej", germanic("{da:På Vejlevej}"))
        assertEquals("Op Weg der Verenigde Naties", germanic("{nl:Op Weg der Verenigde Naties}"))
        assertEquals("Op M8 bij Afslag 17", germanic("{nl:Op M8} bij Afslag 17"))
        assertEquals("På spårvägen", germanic("{sv:På spårvägen}"))
    }

    // ---- Greek ----

    private fun el(text: String) = resolveGrammarMarkers(text)

    @Test
    fun greekArticleAgreesWithTheRoadWord() {
        assertEquals("Στον δρόμο που ενώνει Α και Β", el("{el:Στην Δρόμος που ενώνει Α και Β}"))
        assertEquals("Στο μονοπάτι προς New pathway", el("{el:Στην Μονοπάτι προς New pathway}"))
        assertEquals("κατά μήκος του μονοπατιού", el("κατά μήκος {el:της Μονοπάτι}"))
        assertEquals("Στέκεστε στα σκαλιά", el("Στέκεστε {el:στην Σκαλιά}"))
        assertEquals("Στο τραμ και κοντά σε West End", el("{el:Στην τραμ} και κοντά σε West End"))
        assertEquals("κατά μήκος της Λεωφόρου Αλεξάνδρας", el("κατά μήκος {el:της Λεωφόρος Αλεξάνδρας}"))
        assertEquals("Στη Λεωφόρο Αλεξάνδρας", el("{el:Στην Λεωφόρος Αλεξάνδρας}"))
    }

    @Test
    fun greekStreetNamesKeepTheTemplateWording() {
        assertEquals("Στην Ερμού", el("{el:Στην Ερμού}"))
        assertEquals("κατά μήκος της M80", el("κατά μήκος {el:της M80}"))
    }

    // ---- Word tables, Bengali and Urdu ----

    @Test
    fun unnamedWaysTakeTheCaseTheTemplateNames() {
        val f = ::resolveGrammarMarkers
        assertEquals("Na ścieżce do peronu", f("Na {pl-loc:Ścieżka do peronu}"))
        assertEquals("przez skrzynkę pocztową", f("przez {pl-acc:Skrzynka pocztowa}"))
        assertEquals("Дорожка к детской площадке", f("Дорожка к {ru-dat:Детская площадка}"))
        assertEquals("рядом со ступеньками", f("рядом с {ru-ins:Ступеньки}"))
        assertEquals("рядом со школой", f("рядом с {ru-ins:Школа}"))
        assertEquals("рядом с садом", f("рядом с {ru-ins:Сад}"))
        assertEquals("рядом с Сквер", f("рядом с {ru-ins:Сквер}"))
        assertEquals("Na pěšině spojující Aa a Bb", f("Na {cs-loc:Pěšina spojující Aa a Bb}"))
        assertEquals("po ceste I. triedy", f("po {sk-loc:Cesta I. triedy}"))
        assertEquals("На стежці, напрямок: Aa", f("На {uk-loc:Стежка, напрямок: Aa}"))
        assertEquals("Á stíg sem tengir Aa og Bb", f("Á {is-dat:Stígur sem tengir Aa og Bb}"))
        assertEquals("προς χώρο στάθμευσης", f("προς {el-acc:Χώρος στάθμευσης}"))
    }

    @Test
    fun wordTablesLeaveNamesAlone() {
        val f = ::resolveGrammarMarkers
        for (name in listOf("Main Street", "Park Łazienkowski", "Most Poniatowskiego", "Droga Królewska", "Parkway")) {
            assertEquals("Na $name", f("Na {pl-loc:$name}"))
        }
    }

    @Test
    fun onlyWaysHaveDescriptions() {
        val f = ::resolveGrammarMarkers
        for (language in listOf("pl", "cs", "sk", "hr", "sl")) {
            assertEquals("Hotel do Chiado", f("{$language-loc:Hotel do Chiado}"))
            assertNotEquals("Hotel", f("{$language-loc:Hotel}"))
        }
    }

    @Test
    fun wordsBeforeTheBarOnlyIntroduceNames() {
        val f = ::resolveGrammarMarkers
        assertEquals("prema sjeveru cestom Haymarket", f("prema sjeveru {hr-ins:cestom|Haymarket}"))
        assertEquals("prema sjeveru stazom do Aa", f("prema sjeveru {hr-ins:cestom|Staza do Aa}"))
    }

    @Test
    fun romanianNounsTakeTheirArticleOnlyWhenDescribed() {
        val f = ::resolveGrammarMarkers
        assertEquals("până la peron", f("până la {ro-def:Peron}"))
        assertEquals("până la locul de joacă", f("până la {ro-def:Loc de joacă}"))
        assertEquals("Pe cărarea între Aa și Bb", f("Pe {ro-def:Cărare între Aa și Bb}"))
        assertEquals("Pe cărare, pe drum: Pod", f("Pe {ro-def:Cărare, pe drum: Pod}"))
    }

    @Test
    fun italianAndSpanishOwnWordsTakeTheirArticle() {
        val f = ::resolveGrammarMarkers
        assertEquals("Sul sentiero che collega Aa e Bb", f("{it:Su Sentiero che collega Aa e Bb}"))
        assertEquals("fino all’area di parcheggio", f("fino {it:a Area di parcheggio}"))
        assertEquals("passando per gli scalini", f("passando {it:per Scalini}"))
        assertEquals("a Strada del Vino", f("{it:a Strada del Vino}"))
        assertEquals("hacia el andén", f("{es:hacia Andén}"))
        assertEquals("cerca del buzón de correos", f("cerca {es:de Buzón de correos}"))
        assertEquals("vía las escaleras", f("{es:vía Escaleras}"))
        assertEquals("hacia Andén 2", f("{es:hacia Andén 2}"))
    }

    @Test
    fun bengaliEndingsJoinBengaliWords() {
        val f = ::resolveGrammarMarkers
        assertEquals("পথে", f("{bn:পথ-এ}"))
        assertEquals("রাস্তা\u09DF", f("{bn:রাস্তা-এ}"))
        assertEquals("জেটিতে", f("{bn:জেটি-এ}"))
        assertEquals("রাস্তার কাছে", f("{bn:রাস্তা-এর} কাছে"))
        assertEquals("পথে, কানাগলি", f("{bn:পথ, কানাগলি-এ}"))
        assertEquals("Main Street-এর কাছে", f("{bn:Main Street-এর} কাছে"))
    }

    @Test
    fun urduWordsTakeTheObliqueBeforeAPostposition() {
        val f = ::resolveGrammarMarkers
        assertEquals("Aa تک راستے پر", f("{ur:Aa تک راستہ|پر}"))
        assertEquals("Aa تک راستے پر، بذریعہ پل، شمال", f("{ur:Aa تک راستہ، بذریعہ پل|پر} شمال"))
        assertEquals("بچوں کے پارک تک", f("{ur:بچوں کا پارک|تک}"))
        assertEquals("Main Street پر", f("{ur:Main Street|پر}"))
    }

    /**
     * A stop or a station is a label in front of a name. After a preposition the label takes its
     * case, and the colon or dash that set it apart goes. The phones said «tuż za Stacja kolejowa –
     * Barnhill railway station».
     */
    @Test
    fun aLabelInFrontOfANameIsDeclined() {
        val f = ::resolveGrammarMarkers
        assertEquals(
            "tuż za stacją kolejową Barnhill railway station",
            f("tuż za {pl-ins:Stacja kolejowa – Barnhill railway station}"),
        )
        assertEquals(
            "tuż za przystankiem autobusowym Walnut Road, w kierunku północnym",
            f("tuż za {pl-ins:Przystanek autobusowy: Walnut Road, w kierunku północnym}"),
        )
        assertEquals(
            "blízko železničnej stanice Ashfield railway station",
            f("blízko {sk-gen:Železničná stanica Ashfield railway station}"),
        )
        assertEquals(
            "λίγο μετά από σιδηροδρομικό σταθμό Possilpark and Parkhouse",
            f("λίγο μετά από {el-acc:Σιδηροδρομικός σταθμός Possilpark and Parkhouse}"),
        )
        assertEquals(
            "între stația de autobuz Buchanan Bus Station",
            f("între {ro-def:Stație de autobuz: Buchanan Bus Station}"),
        )
        assertEquals(
            "tik za železniško postajo Ashfield",
            f("tik za {sl-ins:Železniška postaja Ashfield}"),
        )
        // A name that only starts like one of the app's words is still a name
        assertEquals("Na Park Tivoli", f("Na {pl-loc:Park Tivoli}"))
    }

    /** The same for the article in Italian, French and Catalan: «Ti stai avvicinando a Stazione ferroviaria…» */
    @Test
    fun aLabelInFrontOfANameTakesItsArticle() {
        val f = ::resolveGrammarMarkers
        assertEquals("alla stazione ferroviaria Maryhill", f("{it:a Stazione ferroviaria Maryhill}"))
        assertEquals("dopo la fermata dell'autobus Walnut Road", f("{it:dopo Fermata dell'autobus: Walnut Road}"))
        assertEquals("al terminal dei traghetti Gourock", f("{it:a Terminal dei traghetti Gourock}"))
        assertEquals("Su Strada del Vino", f("{it:Su Strada del Vino}"))
        assertEquals("à l’Arrêt de bus : Walnut Road", f("{fr:à Arrêt de bus : Walnut Road}"))
        assertEquals("du Terminal de ferry de Gourock", f("{fr:de Terminal de ferry de Gourock}"))
        assertEquals("a la Terminal de ferri de Gourock", f("{ca:a Terminal de ferri de Gourock}"))
    }
}
