---
title: Kiadási megjegyzések
layout: page
nav_order: 5
has_toc: false
lang: hu
permalink: /release-notes.html
machine-translated: true
---

# Kiadási megjegyzések

A Soundscape 2.0 nagy kiadás, és Androidon mostantól éles verzióként érhető el.
A legfontosabb változás, hogy
a Soundscape mostantól akkor is tud valami hasznosat mondani, amikor autóval, busszal vagy vonattal
utazik, nem csupán gyaloglás közben. Emellett sok kisebb munka történt azon, ahogyan a helyeket
leírja, huszonegy új nyelv került be, és hosszú a javítások listája.

A korábbi verziók megjegyzései a
[Kiadási megjegyzések az 1.x-hez]({{ "/v1.0-release-notes.html" | relative_url }}) oldalon találhatók.

## Változások a 2.0.135-ben

Ezek a változások az előző éles verzió, a 2.0.120 óta.

* **A Soundscape megnyitáskor figyelmezteti, ha a helymeghatározás nem működik**, és megmondja,
  miért nem tudja közölni, mi van Ön körül: például azért, mert nem használhatja az Ön tartózkodási
  helyét, vagy mert a helymeghatározás ki van kapcsolva a telefonon. A figyelmeztetést a
  képernyőolvasó olvassa fel, vagy ha nem használ ilyet, a Soundscape mondja ki. iPhone-on arra is
  figyelmeztet, ha a bemondások a telefon zárolásakor elhallgatnak.
* **Egy új képernyő, a *Hibaelhárítás* a főmenüben** megmutatja, hogy a Soundscape rendelkezik-e a
  szükséges engedélyekkel és telefonbeállításokkal; koppintson arra az elemre, amelyik nincs
  rendben, hogy kijavítsa. A képernyő azt is mutatja, mennyire pontos a helymeghatározás, lejátszik
  egy tesztüzenetet a hang ellenőrzéséhez, és itt van a *Kapcsolatfelvétel az ügyfélszolgálattal*
  is. A *Beállítások visszaállítása alapértelmezettre* mostantól itt található, nem a
  *Beállításokban*.
* **Gyaloglás közben a Soundscape megmondja, merre halad az Ön előtt lévő úton**, például *Ön előtt:
  Moor Road, észak felé halad*.
* **A helyek leírása pontosabb.** Egy kocsma leírása már nem *Szeszesital-bolt*, egy töltőállomásé
  pedig nem *Benzinkút*. Sokkal többféle helynek van leírása, például a szabadulószobáknak és a
  csomagautomatáknak, a kapuk, kerítésátjárók és sorompók neve pedig érthetőbb.
* **A gazdaságokat is bemondja.** Kisebb utakon a Soundscape szól a névvel rendelkező gazdaságokról,
  amikor járművel elhalad mellettük. A név nélküli gazdaság neve mostantól *Gazdaság*, gyaloglás
  közben, valamint a *Körülöttem* és a *Előttem* funkcióban is.
* **Új beállítás: *Irányok módja***, amely a *Relatív irányok módja* helyébe lép. Az alapértelmezett
  *Égtájak* a korábbiak szerint működik: a *Körülöttem*, az *Előttem* és a *Közeli jelölők*
  égtájakat mond, az automatikus bemondások pedig a balra, jobbra és egyenesen irányokat használják.
  Ha az *Óraszámlap*, a *Fokok* vagy a *Bal/Jobb* lehetőséget választja, az mostantól a
  *Körülöttem*, az *Előttem* és a *Közeli jelölők* funkcióra is vonatkozik, nem csak az automatikus
  bemondásokra. A haladási irányát mindig égtájként mondja meg.
* **Visszatért három hang az eredeti Soundscape alkalmazásból**: egy hang, amikor a Soundscape
  elindul vagy felébred, egy hang, amikor elnémítja az irányjelző hangot, és egy hang, mielőtt a
  Soundscape megmondja, melyik út van Ön előtt, vagy melyik úton halad.
* **A *Saját helyzetem* egy házszámot vagy közeli helyet abból az irányból mond be, ahol az van**,
  nem onnan, ahol Ön áll, így hallja, melyik oldalon van.
* **A *Saját helyzetem* hamarabb válaszol**, ha az internetkapcsolat lassú, és a telefon már ismeri
  a címet.
* **Javítások az irányjelző hangnál.** Az elhallgatott irányjelző hang újra megszólal, amikor
  megszünteti a némítást, illetve egy telefonhívás vagy fejhallgatócsere után. Egy új irányjelző
  hang vagy útvonal mindig némítás nélkül indul, akkor is, ha az előzőt elnémította. A következő
  vagy előző gomb gyors nyomkodása útvonal közben már nem hagyja szólni a rossz irányjelző hangot,
  és az *Irányjelző hang leállítása* egy parancsikonból vagy hangasszisztensből most a
  kezdőképernyőről is eltávolítja azt.
* **Androidon már nem szakadnak félbe a bemondások**, ha egy leterhelt telefon lassan állítja elő a
  beszédet. Emiatt a következő bemondás is elmaradhatott.
* **Androidon már nem vész el egy bemondás**, ha a telefon épp bezárta a beszédmotort, hogy memóriát
  szabadítson fel, és gyorsan újra tudja indítani.
* **Androidon a bemondások már nem maradnak el percekre**, ha a telefon beszédmotorja nem kezd el
  beszélni.
* Androidon kijavítottunk egy összeomlást, amely a fejhallgató vagy más hangeszköz leválasztásakor
  fordulhatott elő.
* iPhone-on a *Beállítások* megnyitása már nem okoz összeomlást, miután ott módosított néhány
  kapcsolót.
* **A *Jelölő létrehozva* és a *Útvonal létrehozva* üzenet újra elhangzik**, amikor jelölőt vagy
  útvonalat ment.
* **Cím keresésekor a legközelebbi találat áll az első helyen**, ha több településen is létezik
  ugyanaz a cím.
* **Helynevek.** A Soundscape egy helyet az Ön nyelvén használt nevén nevez meg, ezután az angol
  nevén, ha az Ön nyelvét latin betűkkel írják, egyébként pedig a helyi nevén. A számítógéppel
  előállított latin betűs átírásokat már nem használja.
* **Az offline térképek megoszthatók másokkal**, akik letöltés nélkül telepíthetik őket. Hogy ez
  mikor hasznos, és hogyan kell csinálni, arról itt olvashat: [Offline térképek
  megosztása](#sharing-offline-maps).
* **Az offline térkép részletei között látható a készítés dátuma**, így összehasonlíthatja a
  telefonján lévő térképet a legújabbal.
* **Az offline térképek megadják, mit fednek le**: egy várost és környékét, egy teljes államot vagy
  tartományt, vagy egy teljes országot. Némelyiknek, például Quebecnek és New Yorknak, ugyanaz a
  neve, mint egy benne található városnak.
* **A bemondások és a helyek megnevezései a legtöbb nyelven érthetőbbek**, sok nyelvtani és
  megfogalmazási javítással. A legtöbb javítás mesterséges intelligenciával készült, és anyanyelvi
  beszélő nem ellenőrizte, ezért a *Kapcsolatfelvétel az ügyfélszolgálattal* menüpontban jelezze
  nekünk, ha valami rosszul hangzik.

### Offline térképek megosztása {#sharing-offline-maps}

Offline térképpel a Soundscape internetkapcsolat nélkül is működik. Eddig mindenkinek saját magának
kellett letöltenie a térképet. Most egy ember letöltheti és továbbadhatja, ami akkor hasznos, ha:

* valaki nem tud térképet letölteni, mert lassú vagy megbízhatatlan a kapcsolata, vagy nem éri el a
  szerverünket
* a mobiladat drága vagy korlátozott: a térkép adatforgalom nélkül, közvetlenül egy közeli telefonra
  is elküldhető
* egy csoport ugyanoda megy, és elég, ha egyikük letölti a térképet.

Ha egy letöltött térképet át szeretne adni valakinek, nyissa meg az *Offline térképek* menüpontot,
válassza ki a térképet, majd válassza az *Offline térkép megosztása* lehetőséget. A térképfájlok
gyakran túl nagyok az e-mailhez, de sok üzenetküldő alkalmazásban vagy közvetlenül egy közeli
telefonra is elküldhetők. Android telefonokon a *Másolat mentése* az Ön által választott helyre
menti a fájlt, például egy USB-meghajtóra.

Ha közeli telefonra szeretne térképet küldeni, Androidon a Quick Share, iPhone-on az AirDrop
funkciót használja. iPhone-on a megosztási lehetőségek közül a Fájlok alkalmazásba is mentheti a
térképet.

Ha nem tud offline térképet letölteni, valaki, aki igen, elküldheti Önnek a térképfájlt, például egy
üzenetküldő alkalmazásban. A telepítéshez nyissa meg az *Offline térképek* menüpontot, válassza az
*Offline térkép importálása fájlból* lehetőséget, majd válassza ki a fájlt.

A fájlt közvetlenül abból az alkalmazásból is megnyithatja a Soundscape-pel, amelyben megkapta. A
térképek Android és iPhone között is megoszthatók, de mindkét félnek a Soundscape ezen vagy újabb
verziójára van szüksége.

## Változások a 2.0.95 és a 2.0.120 között

Kijavítottunk több, a 2.0.95 óta jelentett hibát, és a bemondások megbízhatóbbak, a címek pedig
pontosabbak lettek:

* A gyalogos bemondások hamarabb elindulnak, miután leszállt a buszról vagy kiszállt az autóból, és
  a Soundscape gyorsabban észreveszi, ha a vonata kigördült az állomásról.
* A kereszteződések bemondásai érthetőbbek és pontosabbak, akkor is, ha olyan járdán halad, amely az
  úttól külön van feltérképezve. Két, egymástól néhány méterre lévő kereszteződést, amelyek ugyanoda
  vezetnek, most csak egyszer mond be.
* A Soundscape szól, ha egy út olyan kapunál ér véget, amelyen nem lehet átjutni.
* Az állomások körüli ösvények leírása jobb lett, például *Ösvény a peron felé*, a közös gyalog- és
  kerékpárutakat pedig, mint a csatornák menti vontatóutakat, bemondja, amikor rájuk lép, ahelyett
  hogy egy út járdájaként kezelné őket.
* A *Saját helyzetem* már nem marad néma gyenge hálózati kapcsolatnál.
* Kijavítottunk egy hibát az offline térképek letöltésében.
* A kereszteződés útjait mindig sorrendben, balról jobbra írja le.
* A házszámokat megbízhatóbban találja meg, ha a cím másképp írja az utcát, mint a térkép, például
  ékezettel vagy anélkül, vagy rövidített formában.
* A vízfelületként térképezett folyókat a folyó nevével nevezi meg.
* Bekerült a litván nyelv, és sok fordítás most helyesen írja le a név nélküli vasúti vagy
  villamosvonalat, ahelyett, hogy a vonatot vagy a villamost nevezné meg.

Néhány dolog kicsit másképp működik. A Soundscape mostantól a telefonja lépésszámlálóját is
használhatja annak felismerésére, hogy mikor sétál, így hamarabb észreveszi, ha kiszállt egy
járműből vagy megállt; amikor először megnyitja ezt a verziót, egy új, *Fizikai aktivitás* engedélyt
kér Öntől (iPhone-on *Mozgás és fittség*). A hangok mostantól nyelv szerint vannak csoportosítva,
egy hangra koppintva meghallgathat egy mintát, az *Automatikus* választásával pedig az Ön nyelvének
alapértelmezett hangja szól. Az *Utazás felvételének megosztása* menüpont megszűnt: ha az *Utazás
rögzítésének engedélyezése* be van kapcsolva, a *Kapcsolatfelvétel az ügyfélszolgálattal*
megkérdezi, csatolja-e a rögzített útját, amely mostantól mindig az utolsó órát fedi le. Az
alkalmazás nyelvét ismét kiválaszthatja a *Beállítások* között. iPhone-on a beállítás most már
rögtön az elején kéri a helyhozzáférést és az új engedélyt, és elmagyarázza, hogyan engedélyezze a
helyhozzáférést *Mindig* értékre, amire a Soundscape-nek szüksége van ahhoz, hogy a zsebben is
működjön.

## Újdonságok a 2.0-ban

* **Bemondások autóval, busszal vagy vonattal utazás közben.** A Soundscape felismeri, ha sebességgel
  halad, és az utazását írja le a közvetlen környezete helyett.
* **Jelzés vizek és vasútvonalak keresztezésekor.** A folyókat, csatornákat, öblöket és
  vasútvonalakat bemondja, amikor áthalad rajtuk — gyalog és utazás közben egyaránt.
* **Megválaszthatja, mennyit beszél a Soundscape.** Az új *Bemondások részletessége* beállítás
  csendesebbé teszi a Soundscape-et a zsúfolt helyeken, a *Bemondandó helyek* listában pedig
  kiválaszthatja, milyen fajta helyekről halljon. A részletességet séta közben a fejhallgató gombjaival
  is módosíthatja.
* **Tudja, milyen messze van a következő kereszteződés.** A kereszteződéseket egyenletes távolságban
  mondja be, amikor közeledik, és a bemondás most azt is megmondja, milyen messze van a járdaszegély.
* **Kereshet helytípusra vagy koordinátákra.** Keressen rá a „gyógyszertár” vagy a „buszmegálló”
  szóra, és megtalálja a legközelebbieket, bármi is a nevük, vagy illesszen be koordinátákat,
  térképhivatkozást vagy Plus Code-ot.
* **Külön gomb a jelölőknek és az útvonalaknak.** A *Jelölők és útvonalak* képernyőt és két lapját
  egy *Jelölők* és egy *Útvonalak* képernyőre bontottuk, mindkettőnek saját gombja van a
  kezdőképernyőn. A Jelölők képernyőn egy *Új* gombbal mentheti a jelenlegi tartózkodási helyét vagy
  egy közeli helyet.
* **Megnyithat egy helyet egy másik térképalkalmazásban**, például a Google Térképben, a helyszín
  adataiból vagy a listákból.
* **Többet tud az irányjelző hang a kezdőképernyőn.** Most már mutatja a távolságot és az irányt, és
  képernyőolvasó-műveletei vannak az irányjelző hang bemondásához, további információkhoz és jelölőként
  való mentéséhez.
* **Jobb címek és helynevek.** A saját címmel nem rendelkező helyek mostantól megkapják az utcát és a
  területet, ahol vannak, a házszámok az utca megfelelő oldalához társulnak, a nagy-britanniai
  buszmegállók pedig a hivatalos nevüket használják.
* **Huszonegy új nyelv**, így összesen 47. Ez a dokumentációs webhely is lefordításra került.
* **Felébredés távozáskor.** Amikor Alvó módba teszi a Soundscape-et, az új *Felébredés távozáskor*
  gomb helyette Szundi módba állítja, és az alkalmazás magától felébred, amikor elhagyja a helyet.
* **Rövidebb, természetesebb távolságok**, nagyobb mértékegységekkel, amikor gyorsan halad.
* **Gyorsabb kilépés.** A *Kilépés a Soundscape-ből* mostantól a főmenü tetején van.
* **Offline térkép fejlesztések**, köztük egy már letöltött térkép helyben történő frissítése és az
  elérhető régiók térképe ezen a webhelyen.
* **Sok akadálymentesítési munka** a TalkBackkel, különösen a bevezető képernyők körül.
* **Nagyon sok összeomlás- és stabilitási javítás.**

A 2.0-ban **eltávolítottuk** a hangvezérlést. Hogy mit tehet helyette, arról lentebb, az
[Eltávolított funkciók](#things-that-have-been-removed) részben olvashat.

---

## Részletesebben

### Utazás autóval, busszal vagy vonattal

Ez a legnagyobb újdonság a meglévő felhasználók számára. Korábban a Soundscape-nek nagyon kevés
mondanivalója volt, amint beült egy járműbe: továbbra is a közvetlen környezetét írta le, ami
sebességnél olyan dolgok áradatát jelentette, amelyeken már rég túlhaladt.

A Soundscape most észreveszi, hogy gyorsabban halad a gyalogos tempónál, és megváltoztatja, amit
mond. Nincs mit bekapcsolni, és minden magától visszaáll a megszokottra, amint lassít, vagy kiszáll
és gyalogol.

Utazás közben ezeket fogja hallani:

* **Hol tart**, időnként — az utat, amelyen halad, és az irányát, például „Észak felé az M8-on”. A
  számozott utakat a számukkal mondja be, és a Soundscape nem ismétli meg ugyanazt az utat minden
  alkalommal, amikor az utcanév megváltozik. Egy utat csak akkor mond be, ha már megtett rajta egy rövid szakaszt, így egy lakóövezeten át vezető kanyarsor nem jár bemondással minden saroknál.
* **Városok és falvak**, amelyek felé tart, a távolsággal együtt, valamint azok, amelyektől
  távolodik, vagy amelyeket egyszerűen elhagy.
* **Autópálya-csomópontok és -lehajtók**, amint eléri őket. Csak azokat, amelyek az Ön által használt úttesten vannak – nem egy közeli úton vagy az autópálya másik oldalán.
* **Nagy tájékozódási pontok**, amelyek mellett elhalad, például parkok, kórházak, stadionok és
  bevásárlóközpontok.
* **Busz-, villamos- és vasúti megállók**, amelyek mellett elhalad. A Soundscape csak az Ön oldalán
  lévő megállókat említi, mivel a túloldaliak az ellenkező irányt szolgálják ki.
* **Folyók, csatornák és vasútvonalak, amelyeket keresztez.**
* **Alagutak**, ami főként azt magyarázza, miért fog a Soundscape elhallgatni — odabent nincs
  GPS-jel.

**Vonaton** a Soundscape felismeri, hogy vasúton van, nem úton, és megmondja, mely települések mellett
halad el, és mekkora utat tett meg az utolsó állomás óta. Ezt kitalálni nehezebb, mint amilyennek
hangzik, mert az autópályákat és a vasútvonalakat gyakran kilométereken át egymás mellé építik, így a
kiadás munkájának jó része arra ment el, hogy ne keverje össze a kettőt.

A szokásos gyalogos bemondásokat — közeli boltok, gyalogátkelők és így tovább — szándékosan
visszatartja utazás közben, és a távolságok, amelyeken a dolgokat bemondja, jelentősen megnőttek,
hogy azelőtt értesüljön valamiről, mielőtt elhaladna mellette.

### Kereszteződések

A kereszteződések bemondásával kapcsolatban a leggyakoribb kérdés az volt, hogy valójában milyen
messze van a kereszteződés. Most a Soundscape megmondja: „Kereszteződés 30 méter távolságra”. A
távolságot annak az utcának a járdaszegélyéig méri, amelyen át fog kelni, nem a kereszteződés
közepéig, mert valójában ott áll meg.

A bemondás egyenletesebb ponton is érkezik. Korábban 45 vagy 10 méterrel előtte is jöhetett, és semmi
nem különböztette meg a kettőt. Most megvárja, amíg a kereszteződés körülbelül 30 méterre van, így a
távolság minden alkalommal nagyjából ugyanazt jelenti.

### Vizek és vasútvonalak keresztezése

A Soundscape mostantól szól, amikor folyót, csatornát, öblöt, tengeröblöt vagy vasútvonalat
keresztez. Ez gyalog és utazás közben egyaránt működik, és az alatta, valamint a fölötte való áthaladást
is lefedi, így a gyalogoshidat és az aluljárót is leírja.

### Mennyit beszéljen a Soundscape

A leggyakrabban azt halljuk a Soundscape-ről, hogy túl sokat beszél a zsúfolt helyeken, például a
belvárosban. A *Beállítások* *Bemondások kezelése* szakaszában a régi kapcsolólista helyett most három
beállítás van:

* **Bemondások részletessége**: Néma, Alapvető, Egyszerűsített vagy Részletes. A *Részletes* az, amit a
  Soundscape mindig is csinált, és innen indul. A *Egyszerűsített* kihagyja a kisebb ösvényeket és a
  szervizutakat, és ritkábban ismétli magát. A *Alapvető* csak az utcákat, a kereszteződéseket és a
  nevezetességeket mondja be. A *Néma* egyáltalán nem ad automatikus bemondásokat, az irányjelző hangok, az
  útvonalak és a kezdőképernyő gombjai azonban továbbra is működnek. A régi *Bemondások
  engedélyezése* kapcsolót váltja fel; ha az ki volt kapcsolva, a részletesség most Némára van állítva. A szintek utazás közben is érvényesek: az *Egyszerűsített* ritkábban mondja be, melyik úton halad, az *Alapvető* pedig csak a főutakat és a számozott utakat nevezi meg, a buszmegállókat kihagyja.
* Az **Utcák és kereszteződések** be- vagy kikapcsolja a kereszteződésekről és az éppen használt
  utcáról szóló bemondásokat.
* A **Bemondandó helyek** egy bejelölhető lista: Minden, Nevezetességek, Tömegközlekedés, Étel és ital,
  Élelmiszerboltok és közértek, Bankok és bankautomaták vagy Nincsenek helyek. Annyit jelöljön be,
  amennyit szeretne, például nevezetességeket és buszmegállókat. A jelölőit mindig bemondja.

A megfelelő részletesség séta közben változik, ezért a módosításához nem kell a Beállításokba mennie.
A fejhallgató *Előző* gombjának megnyomásával a bemondások részletessége egyszerre egy szinttel lejjebb
kerül, Részletesről Egyszerűsítetton és Alapvetően át Némáig, majd újra Részletesre. Az új szintet
minden alkalommal kimondja. Ez a médiavezérlők mindkét módjában működik, ezért a fejhallgató gombjai
kissé megváltoztak:

* *Eredeti módban* a *Következő* most a *Körülöttem* bemondást adja, ha nem fut útvonal, a *Saját
  helyzetem* pedig már nincs a gombokon. Útvonal közben a *Következő* és az *Előző* továbbra is az
  útvonalpontok között lép.
* *Hangmenü* módban az *Előző* már nem lép vissza a menüben. A *Következő* továbbra is végigmegy
  rajta, a *Lejátszás/Szünet* pedig továbbra is kiválaszt. A menüben a jelölők és útvonalak most név
  szerint rendezve szerepelnek, és ha elindít egyet, a menü visszaugrik az elejére, ahelyett hogy
  mélyen a listában hagyná.

### Keresés

A keresősáv most már többet ért a helyneveknél:

* **Helytípusok.** Keressen rá a saját nyelvén a „gyógyszertár”, „mosdó”, „bankautomata” és hasonló
  szavakra, és a Soundscape felsorolja a legközelebbi ilyen helyeket, bármi is a nevük. A név nélküli
  helyek, mint a legtöbb mosdó és pad, aszerint jelennek meg, amik, a címükkel együtt.
* **Koordináták, térképhivatkozások és Plus Code-ok.** Illesszen be egy számpárt, fokot és percet, egy
  Google Térkép-, Apple Térképek- vagy OpenStreetMap-hivatkozást vagy egy Plus Code-ot, és a Soundscape
  pontosan azt a helyet adja meg. Egy puszta számpár kétféleképpen is olvasható, így ha mindkettőnek
  van értelme, mindkettőt felkínálja, a közelebbit előre.
* **Offline keresés.** A keresés most már mindig a letöltött térképeken is keres az online találatok
  mellett, így sokkal több név nélküli helyet talál. Ha internetkapcsolat nélkül keres, és nincs
  offline térképe arról a helyről, ahol van, a Soundscape ezt megmondja, ahelyett hogy egyszerűen nem
  találna semmit.

### Hely megnyitása másik alkalmazásban

A helyszín adataiban új gomb van, a **Megnyitás térképalkalmazásban**, amely felsorolja a telefonon
lévő térkép- és navigációs alkalmazásokat. Jelölje be a *Mindig ezzel az alkalmazással* lehetőséget,
és a gomb például *Megnyitás itt: Google Térkép* lesz, és azonnal megnyitja; hosszú megnyomással újra
megjelenik a lista. A *Közeli helyek* és a *Jelölők* listában a *Megnyitás itt:…* és a *Megosztás* képernyőolvasó-művelet is elérhető.

### Jelölők és útvonalak

A jelölők és az útvonalak korábban egy képernyőn osztoztak, a *Jelölők és útvonalak* képernyőn,
mindkettőnek saját lappal, és könnyű volt elfelejteni, melyik lapon van. Most két külön képernyő,
mindkettőnek saját gombja van a kezdőképernyőn: *Jelölők* és *Útvonalak*, közvetlenül a *Közeli
helyek* alatt.

Mindkét képernyő jobb felső sarkában van egy *Új* gomb. Az Útvonalak képernyőn útvonalat hoz létre,
ahogy eddig is. A Jelölők képernyőn új: felkínálja a *Jelenlegi hely* lehetőséget és a *Közeli
helyek* kategóriáit, így jelölőt menthet anélkül, hogy előbb visszamenne a kezdőképernyőre
megkeresni a helyet. A képernyőolvasók a gombokat *Új jelölő* és *Új útvonal* néven mondják be.

### Az irányjelző hang és a jelölők

* A kezdőképernyőn lévő irányjelző hang most mutatja a **távolságot és az irányt**, a képernyőolvasó pedig
  például így olvassa fel: „Irányjelző hang itt: Milngavie Library, 390 méter, délkelet”. Az útvonalak
  ugyanígy mutatják a távolságot az aktuális útvonalpontig.
* Az irányjelző hangnak három **képernyőolvasó-művelete** van: az *Irányjelző hang bemondása* megmondja, hol van,
  a *További információ* hozzáadja a címet, a *Hozzáadás a jelölőkhöz* pedig elmenti.
* Újra **áthelyezhet egy jelölőt** a térkép húzásával a *Jelölő szerkesztése* képernyőn.

### Jobb címek és helynevek

Sok munka ment abba, hogy a Soundscape úgy írja le a helyeket, ahogyan egy ember tenné:

* A saját címmel nem rendelkező helyeket mostantól az utca és a terület alapján írja le, ahol vannak,
  ahelyett hogy homályosak maradnának.
* A házszámok az utca megfelelő oldalához társulnak. Korábban előfordult, hogy egy címet a szemközti
  járdáról jelentett.
* Egy hely címe már nem ismétli meg magának a helynek a nevét.
* A nagy-britanniai buszmegállók a hivatalos tömegközlekedési nevüket használják, jellemzően azokat,
  amelyek a menetrendben és a megálló tábláján szerepelnek.
* A folyó vagy csatorna mentén futó, névtelen gyalogutakat mostantól arról a vízről nevezi el,
  amelyet követnek.
* A név nélküli ösvényeket és utakat értelmesebben írja le, és a rájuk használt szavak rendesen le
  vannak fordítva, ahelyett hogy angolul jelennének meg.

### Nyelvek

A 2.0-ban huszonegy új nyelv került be: arab, bengáli, bolgár, katalán, horvát, cseh, hausza, magyar,
indonéz, koreai, litván, maráthi, szerb, szlovák, szlovén, szuahéli, tamil, telugu, thai, urdu és vietnámi.
Ezek a nyelvek mind alfa állapotban vannak, és nagyon várjuk a visszajelzéseket a pontosságukról.
Összesen a Soundscape mostantól 47 nyelven érhető el, és ez a dokumentációs webhely is lefordításra
került.

Az egyiptomi arab beolvadt az arabba, a luganda pedig visszavonásra került, mivel egyiknek sem volt
elég lefordított szövege ahhoz, hogy hasznos legyen.

A fordítások közösségi munka, és szívesen fogadjuk a segítségét vagy javításait ott, ahol valami
rosszul olvasható. Bármely szöveg javítható a
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/> címen.

### Alvó mód

Az Alvó módnak új gombja van: ***Felébredés távozáskor***. Ha ezt választja, a Soundscape Szundi
módba kerül: csendben marad, amíg el nem hagyja a területet, majd magától felébred. Ez akkor
hasznos, amikor megérkezik valahová, és csendet szeretne, amíg újra el nem indul.

### Távolságok és beszéd

A kimondott távolságok rövidebbek és természetesebbek lettek, és a Soundscape mostantól nagyobb
mértékegységekre vált, amikor gyorsan halad — mérföldre vagy kilométerre a lábban vagy méterben való
hosszas számolás helyett. Minden nyelv maga dönti el, hogyan mondja ki a tört távolságot, ami korábban
angol formájú mintába volt kényszerítve.

### Offline térképek

Az offline térképek az 1.0-val érkeztek, és folyamatosan fejlődtek:

* Egy letöltött térkép mostantól helyben frissíthető, ha újabb verzió érhető el, a kivonat adatlapjáról.
* A nem használható térképek — például egy sérült letöltés — mostantól egyértelműen meg vannak jelölve,
  ahelyett hogy csendben hibáznának.
* A letöltések megbízhatóbbak, és a képernyő megmutatja, mi történik, miközben az elérhető térképek
  listája betöltődik, teljes képernyős töltésjelző helyett.
* Egy befejezett letöltés csak akkor jelenik meg befejezettként, amikor valóban használatra kész.
* Ezen a webhelyen elérhető az
  [elérhető régiók térképe]({{ "/users/help-offline-map-extracts.html" | relative_url }}).

### Akadálymentesség

Rendkívül sok munka ment a képernyőolvasók viselkedésébe, különösen a bevezető képernyőkön, ahol a
fókusz korábban rossz helyre ugrott. További fejlesztések: a fájlméretek és tizedes számok jobb
felolvasása, helyes „koppintson duplán a...” súgók az igét a végére helyező nyelvekben, valamint
értelmes súgók ott, ahol egyáltalán nem voltak beállítva.

### Menük és navigáció

* A **Kilépés a Soundscape-ből** mostantól a főmenü első eleme, nem pedig lejjebb található.
* A főmenü már nem hagy látszani egy sávot a képernyő szélén, ami a képernyőolvasót használóknak
  zavaró további koppintási területet adott.
* A rendszer vissza mozdulata már nem ugrik át egy szintet, amikor a Közeli helyek kategóriái között
  böngészik.
* A *hangos oktatóanyag* új neve: **Vezetett bemutató**.
* A beállítások rendezettebbek lettek, és a *Beállítások visszaállítása alapértelmezettre* mostantól helyesen töröl mindent.

### Stabilitás

A 2.0 hosszú listát tartalmaz a javított összeomlásokból és lefagyásokból, köztük az alkalmazás
lefagyása az indítóképernyőn, lefagyások a beállítások visszaállításakor, összeomlások sérült
letöltött térkép esetén, összeomlások az útvonal részleteinek a kezdőképernyőről való megnyitásakor,
összeomlások nyelvváltáskor, valamint több, a Play Áruházon keresztül automatikusan jelentett
probléma. Az akkumulátorral és az indulással kapcsolatos viselkedés is stabilabb lett azokon a
telefonokon, amelyek agresszíven zárják be a háttéralkalmazásokat.

### Eltávolított funkciók
{: #things-that-have-been-removed }

* **A hangvezérlést** eltávolítottuk. Soha nem működött elég megbízhatóan ahhoz, hogy megérje
  megtartani, és a fejhallgatók médiagombjai nagyrészt ugyanazt fedik le — lásd a
  [Médiavezérlők használatához nyújtott súgót]({{ "/users/help-using-media-controls.html" | relative_url }}).
  A Soundscape a Geminin keresztül adott hangutasításokra is fel van készülve Android 16-on és
  újabbon, ezek azonban csak akkor fognak működni, ha a Google kiadja a támogatásukat a Geminiben.

## Hogyan jelezze a problémákat

Ha valami nem stimmel, szívesen hallunk róla. Írjon a Help Desknek a
<{{ site.support_email }}> címre, vagy kérdezzen a Slacken, ha STA-tag.

Ha egy bemondás hibás volt vagy elmaradt, az útjáról készült felvétel óriási segítség — le tudjuk
játszani, és pontosan látjuk, mivel dolgozott a Soundscape. Az útmutató a
[Helyzetrögzítés biztosítása hibakereséshez]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace)
részben található.

## Megjegyzés az iPhone-ról

A fentiek mind az Android-alkalmazásról szólnak, de érdemes tudni, hová ment a kiadás munkájának
többi része. A Soundscape mostantól iPhone-on is fut, és mindkét alkalmazás ugyanabból a megosztott
kódból épül — ugyanazok a képernyők, ugyanazok a megfogalmazások és ugyanazok a bemondások. Egy
újdonság, mint a fenti utazási bemondások, így egyszerre érkezik mindkettőre, ahelyett hogy kétszer
kellene megírni. Ez a közös alap a magyarázata annak, miért tartott ilyen sokáig a 2.0, és ennek
köszönhetően a jövőbeli kiadásoknak gyorsabban kell megérkezniük mindkét platformra. Az iPhone-os
alkalmazás mostantól nyilvános bétában érhető el az Apple TestFlight alkalmazásán keresztül, és
bárki csatlakozhat: telepítse a TestFlightot az App Store-ból, majd nyissa meg iPhone-ján a
<https://testflight.apple.com/join/XFb7C5JN> címet.
