---
title: Väljalaskemärkmed
layout: page
nav_order: 5
has_toc: false
lang: et
permalink: /release-notes.html
machine-translated: true
---

# Väljalaskemärkmed

Soundscape 2.0 on suur väljalase ja on nüüd Androidis tootmisversioonina saadaval.
Kõige olulisem muudatus on see, et
nüüd on Soundscape'il midagi kasulikku öelda ka siis, kui sõidad autoga, bussiga või rongiga, mitte
üksnes jalgsi liikudes. Lisaks on tehtud palju väiksemat tööd kohtade kirjeldamise osas, lisandunud on
kakskümmend üks uut keelt ja pikk paranduste loend.

Vanemate versioonide märkmed on lehel
[1.x väljalaskemärkmed]({{ "/v1.0-release-notes.html" | relative_url }}).

## Muudatused versioonis 2.0.134

Need on muudatused alates eelmisest tootmisversioonist 2.0.120.

* **Soundscape hoiatab avamisel, kui asukoht ei tööta**, ja ütleb, miks see ei saa sulle öelda, mis
  su ümber on: näiteks seetõttu, et sellel pole luba sinu asukohta kasutada, või seetõttu, et
  asukoht on telefonis välja lülitatud. Hoiatuse loeb ette ekraanilugeja või, kui sa seda ei kasuta,
  ütleb selle Soundscape. iPhone'is hoiatab see ka siis, kui häälteated telefoni lukustamisel
  lõpevad.
* **Uus kuva *Tõrkeotsing* peamenüüs** näitab, kas Soundscape'il on vajalikud load ja telefoni
  seadistused; puuduta punkti, mis pole korras, et see parandada. Kuva näitab ka, kui täpne on sinu
  asukoht, esitab heli kontrollimiseks proovisõnumi ja sisaldab valikut *Võta ühendust toega*.
  *Lähtesta seadistused vaikeväärtustele* on nüüd siin, mitte *Seadistustes*.
* **Kõndides ütleb Soundscape, mis suunas sa ees oleval teel liigud**, näiteks *Otse ees Moor Road,
  liigud põhja suunas*.
* **Kohti kirjeldatakse täpsemalt.** Pubi ei nimetata enam *Alkoholipood* ega laadimisjaama
  *Tankla*. Kirjeldatakse palju rohkem kohaliike, näiteks põgenemistube ja pakiautomaate, ning
  väravatel, aiaületuskohtadel ja tõkkepuudel on selgemad nimed.
* **Taludest teatatakse.** Väiksematel teedel ütleb Soundscape sulle nimega taludest, kui neist
  sõidukiga möödud. Nimeta talu on nüüd *Talu*, nii kõndides kui ka valikutes *Minu ümber* ja *Minu
  ees*.
* **Uus seadistus *Suundade režiim***, mis asendab seadistuse *Suhteliste suundade režiim*.
  Vaikimisi valik *Ilmakaared* töötab nagu varem: *Minu ümber*, *Minu ees* ja *Lähedal asuvad
  markerid* annavad ilmakaared ning automaatsed teadaanded kasutavad vasakul, paremal ja otse. Kui
  valite *Kella numbrilaud*, *Kraadid* või *Vasak/Parem*, kehtib see nüüd ka funktsioonidele *Minu
  ümber*, *Minu ees* ja *Lähedal asuvad markerid*, mitte ainult automaatsetele teadaannetele. Teie
  liikumissuund antakse alati ilmakaarena.
* **Kolm heli algsest Soundscape'i rakendusest on tagasi**: heli, kui Soundscape käivitub või ärkab,
  heli, kui vaigistate majaka, ja heli enne, kui Soundscape ütleb, milline tee on teie ees või mööda
  millist teed te liigute.
* ***Minu asukoht* ütleb majanumbri või läheduses oleva koha selle suunast**, mitte sealt, kus te
  seisate, nii et kuulete, kummal pool see asub.
* ***Minu asukoht* vastab kiiremini**, kui internetiühendus on aeglane ja telefon juba teab
  aadressi.
* **Majaka parandused.** Vaikseks jäänud majakas kostab taas, kui vaigistuse tühistate, või pärast
  telefonikõnet või kõrvaklappide vahetust. Uus majakas või marsruut algab alati vaigistamata, isegi
  kui vaigistasite eelmise. Kiire vajutamine nupule järgmine või eelmine marsruudil ei jäta enam
  valet majakat mängima ning *Peata majakas* otsetee või häälassistendi kaudu eemaldab nüüd majaka
  ka avakuvalt.
* **Androidis ei katke häälteated enam poole pealt**, kui hõivatud telefon loob kõnet aeglaselt. See
  võis takistada ka järgmise häälteate esitamist.
* **Androidis ei lähe häälteade enam kaduma**, kui telefon on mälu vabastamiseks kõnemootori äsja
  sulgenud ja saab selle kiiresti uuesti käivitada.
* **Androidis ei jää häälteated enam minutiteks vait**, kui telefoni kõnemootor ei hakka rääkima.
* Androidis parandati krahh, mis võis tekkida kõrvaklappide või muu heliseadme ühenduse katkemisel.
* iPhone'is ei jookse rakendus enam kokku, kui avate *Seadistused* pärast seda, kui olete seal mõnda
  lülitit muutnud.
* ***Marker loodud* ja *Marsruut loodud* öeldakse jälle välja**, kui salvestad markeri või
  marsruudi.
* **Aadressi otsimisel on lähim tulemus esimene**, kui sama aadress on mitmes asulas.
* **Kohanimed.** Kohta nimetatakse selle nimega sinu keeles, seejärel ingliskeelse nimega, kui sinu
  keelt kirjutatakse ladina tähtedega, ja muidu kohaliku nimega. Arvuti loodud ladinatähelisi
  kirjapilte enam ei kasutata.
* **Võrguühenduseta kaarte saab jagada teistega**, kes saavad need installida midagi alla laadimata.
  Millal see kasulik on ja kuidas seda teha, loe jaotisest [Võrguühenduseta kaartide
  jagamine](#sharing-offline-maps).
* **Võrguühenduseta kaardi üksikasjad näitavad selle loomise kuupäeva**, nii et saad võrrelda
  telefonis olevat kaarti uusimaga.
* **Võrguühenduseta kaardid ütlevad, mida need hõlmavad**: linna ja selle ümbrust, tervet osariiki
  või provintsi või tervet riiki. Mõnel, näiteks Québecil ja New Yorgil, on sama nimi kui selles
  asuval linnal.
* **Häälteated ja kohanimetused on enamikus keeltes selgemad** tänu paljudele grammatika- ja
  sõnastusparandustele. Enamik neist on tehtud tehisintellektiga ja emakeelne kõneleja pole neid
  kontrollinud, seega anna meile valiku *Võta ühendust toega* kaudu teada, kui miski kõlab valesti.

### Võrguühenduseta kaartide jagamine {#sharing-offline-maps}

Võrguühenduseta kaardiga töötab Soundscape ilma internetiühenduseta. Seni pidi igaüks oma kaardi ise
alla laadima. Nüüd saab üks inimene kaardi alla laadida ja teistele edasi anda, millest on abi siis,
kui:

* keegi ei saa kaarte alla laadida, sest tema ühendus on aeglane või ebakindel või ta ei pääse ligi
  meie serverile
* mobiilne andmeside on kallis või piiratud: kaardi saab saata otse läheduses olevasse telefoni
  andmemahtu kulutamata
* rühm läheb samasse kohta ja kaardi peab alla laadima ainult üks neist.

Allalaaditud kaardi edasiandmiseks teisele inimesele ava *Võrguühenduseta kaardid*, vali kaart ja
seejärel vali *Jaga võrguühenduseta kaarti*. Kaardifailid on e-posti jaoks sageli liiga suured, kuid
neid saab saata paljudes sõnumirakendustes või otse läheduses olevasse telefoni. Androidi
telefonides salvestab *Salvesta koopia* faili sinu valitud kohta, näiteks USB-mälupulgale.

Kaardi saatmiseks läheduses olevasse telefoni kasuta Androidis Quick Share'i või iPhone'is AirDropi.
iPhone'is saad kaardi jagamisvalikutest salvestada ka rakendusse Failid.

Kui sa ei saa võrguühenduseta kaarti alla laadida, võib keegi, kes saab, saata sulle kaardifaili,
näiteks sõnumirakenduses. Selle installimiseks ava *Võrguühenduseta kaardid*, vali *Impordi
võrguühenduseta kaart failist* ja vali fail.

Faili saab Soundscape'iga avada ka otse rakendusest, milles selle said. Kaarte saab jagada Androidi
ja iPhone'i vahel, kuid mõlemal inimesel peab olema see või uuem Soundscape'i versioon.

## Muudatused versioonide 2.0.95 ja 2.0.120 vahel

Parandasime mitu pärast versiooni 2.0.95 teatatud probleemi ning häälteated on usaldusväärsemad ja
aadressid täpsemad:

* Kõndimise häälteated algavad varem, kui oled bussist või autost väljunud, ja Soundscape märkab
  kiiremini, et sinu rong on jaamast lahkunud.
* Ristmike häälteated on selgemad ja täpsemad, ka siis, kui kõnnid kõnniteel, mis on kaardile kantud
  teest eraldi. Kahest mõne meetri kaugusel asuvast ristmikust, mis viivad samasse kohta, teatatakse
  nüüd ainult üks kord.
* Soundscape ütleb, kui tee lõpeb väravaga, millest sa läbi ei pääse.
* Jaamade ümbruse radu kirjeldatakse paremini, näiteks *Rada kuni Peron*, ja jalakäijate ja
  jalgratturite ühisteedest, nagu kanalite äärsed vedamisrajad, teatatakse, kui neile jõuad, selle
  asemel et käsitleda neid tee kõnniteena.
* *Minu asukoht* ei jää enam nõrga võrguühenduse korral vait.
* Parandatud on probleem võrguühenduseta kaartide allalaadimisel.
* Ristmiku teed kirjeldatakse alati järjekorras vasakult paremale.
* Majanumbrid leitakse usaldusväärsemalt, kui aadressis on tänava nimi kirjutatud teisiti kui
  kaardil, näiteks täppidega või ilma või lühendatud kujul.
* Veealana kaardistatud jõgesid nimetatakse jõe nimega.
* Lisandus leedu keel ning paljud tõlked kirjeldavad nüüd nimetut raudtee- või trammiliini õigesti,
  selle asemel et nimetada rongi või trammi.

Mõni asi toimib veidi teisiti. Soundscape saab nüüd kasutada su telefoni sammuloendurit, et teada,
millal sa kõnnid, nii et ta märkab varem, et oled sõidukist väljunud või peatunud; selle versiooni
esmakordsel avamisel küsitakse sinult uut luba *Kehaline aktiivsus* (iPhone’is *Liikumine ja
vormisolek*). Hääled on nüüd rühmitatud keele järgi, häälel toksamine esitab näidise ja valik
*Automaatne* kasutab sinu keele vaikehäält. Menüüvalik *Jaga reisi salvestust* on kadunud: kui *Luba
reisi salvestamine* on sisse lülitatud, küsib *Võta ühendust toega*, kas lisada sinu salvestatud
teekond, mis hõlmab nüüd alati viimast tundi. Rakenduse keelt saab taas valida *Seadistustes*.
iPhone'is küsib seadistamine nüüd kohe alguses asukohale juurdepääsu ja uut luba ning selgitab,
kuidas lubada asukohale juurdepääs *Alati*, mida Soundscape vajab, et taskus edasi töötada.

## Mis on uut versioonis 2.0

* **Teated auto, bussi või rongiga sõites.** Soundscape tunneb ära, et liigud kiirusega, ja kirjeldab
  sinu teekonda vahetu ümbruse asemel.
* **Teade veekogude ja raudteede ületamisel.** Jõgesid, kanaleid, lahtesid ja raudteeliine
  teavitatakse nende ületamisel, nii jalgsi kui ka sõites.
* **Valige, kui palju Soundscape räägib.** Uus seadistus *Häälteadete detailsus* muudab Soundscape'i
  rahvarohketes kohtades vaiksemaks ning *Teatatavad kohad* laseb valida, milliseid kohti te kuulete.
  Detailsust saab kõndimise ajal muuta kõrvaklappide nuppudega.
* **Teadke, kui kaugel on järgmine ristmik.** Ristmikest teatatakse lähenedes ühtlasel kaugusel ning
  häälteade ütleb nüüd, kui kaugel on äärekivi.
* **Otsige kohatüüpi või koordinaate.** Otsige „apteek“ või „bussipeatus“, et leida lähimad, olgu
  nende nimi mis tahes, või kleepige koordinaadid, kaardilink või Plus Code.
* **Eraldi nupud markerite ja marsruutide jaoks.** Ekraan *Markerid ja marsruudid* ning selle kaks
  vahekaarti on jagatud ekraaniks *Markerid* ja ekraaniks *Marsruudid*, kummalgi oma nupp avakuval.
  Ekraanil Markerid on nupp *Uus*, millega saad salvestada oma praeguse asukoha või lähedal asuva
  koha.
* **Avage koht teises kaardirakenduses**, näiteks Google Mapsis, asukoha üksikasjadest või loenditest.
* **Rohkem avakuva helimajakalt.** See näitab nüüd kaugust ja suunda ning sellel on ekraanilugeja
  toimingud helimajakast teatamiseks, selle kohta rohkem kuulmiseks või markerina salvestamiseks.
* **Paremad aadressid ja kohanimed.** Ilma oma aadressita kohad saavad nüüd tänava ja piirkonna, kus
  nad asuvad, majanumbrid seotakse tänava õige poolega ning Suurbritannia bussipeatused kasutavad oma
  ametlikke nimesid.
* **Kakskümmend üks uut keelt**, kokku on neid nüüd 47. Ka see dokumentatsioonisait on tõlgitud.
* **Ärka lahkumisel.** Kui lülitad Soundscape'i unerežiimi, paneb uus nupp *Ärka lahkumisel* selle
  hoopis uinakurežiimi ja see ärkab ise, kui sa lahkud.
* **Lühemad, loomulikumad vahemaad**, suuremate ühikutega, kui liigud kiiresti.
* **Kiirem väljumine.** *Välju Soundscape'ist* on nüüd peamenüü ülaosas.
* **Võrguühenduseta kaartide parandused**, sealhulgas juba alla laaditud kaardi kohapealne uuendamine
  ja saadaolevate piirkondade kaart sellel saidil.
* **Palju ligipääsetavuse tööd** TalkBackiga, eriti tutvustusekraanide juures.
* **Väga palju kokkujooksmiste ja stabiilsuse parandusi.**

Versioonis 2.0 on hääljuhtimine **eemaldatud**. Vaata allpool [Eemaldatud
funktsioonid](#things-that-have-been-removed), mida selle asemel teha.

---

## Üksikasjalikumalt

### Sõit auto, bussi või rongiga

See on olemasolevate kasutajate jaoks suurim uuendus. Varem oli Soundscape'il väga vähe öelda kohe,
kui sõidukisse istusid: ta kirjeldas edasi sinu vahetut ümbrust, mis kiirusel tähendas voogu asjadest,
millest olid ammu möödunud.

Nüüd märkab Soundscape, et liigud kiiremini kui kõndides, ja muudab seda, mida sulle räägib. Midagi
pole vaja sisse lülitada ning kõik läheb ise tagasi tavapäraseks niipea, kui aeglustad või väljud ja
kõnnid edasi.

Sõidu ajal kuuled:

* **Kus sa oled**, aeg-ajalt — tee, millel sõidad, ja sinu suund, näiteks „Sõit põhja suunas mööda
  M8-t”. Numbriga teed teatatakse nende numbriga ning Soundscape ei korda sama teed iga kord, kui
  tänava nimi muutub. Teed nimetatakse alles siis, kui oled sellel natuke maad sõitnud, nii et pöörete jada läbi elurajooni ei too kaasa teadet igal nurgal.
* **Linnad ja külad**, mille poole liigud, koos vahemaaga, samuti need, millest eemaldud või millest
  lihtsalt möödud.
* **Maanteesõlmed ja mahasõidud**, kui nendeni jõuad. Ainult need, mis on sinu sõidusuunas – mitte lähedal asuval teel ega kiirtee vastassuunas.
* **Suured maamärgid**, millest möödud, näiteks pargid, haiglad, staadionid ja kaubanduskeskused.
* **Bussi-, trammi- ja rongipeatused**, millest möödud. Soundscape mainib ainult sinupoolseid
  peatusi, sest teisel pool teed asuvad teenindavad vastassuunda.
* **Jõed, kanalid ja raudteed, mida ületad.**
* **Tunnelid**, mis selgitab peamiselt, miks Soundscape kohe vaikima jääb — sees pole GPS-signaali.

**Rongis** saab Soundscape aru, et oled raudteel, mitte maanteel, ja ütleb, millistest asulatest
möödud ning kui kaugele oled viimasest jaamast jõudnud. Selle väljaselgitamine on raskem, kui kõlab,
sest maanteed ja raudteeliinid ehitatakse tihti kilomeetrite kaupa kõrvuti, nii et hea osa selle
väljalaske tööst läks sellele, et üht teisega mitte segi ajada.

Tavalised jalakäija teated — lähedal asuvad poed, ülekäigurajad ja nii edasi — peetakse sõidu ajal
meelega kinni, ning vahemaad, mille pealt asju teatatakse, on tublisti pikendatud, et saaksid millestki
teada enne, kui oled sellest möödunud.

### Ristmikud

Kõige sagedasem küsimus ristmike häälteadete kohta oli, kui kaugel ristmik tegelikult on. Nüüd ütleb
Soundscape selle teile: „Ristmik 30 meetri kaugusel“. Kaugust mõõdetakse selle tänava äärekivini,
mida hakkate ületama, mitte ristmiku keskele, sest just seal te tegelikult peatute.

Häälteade tuleb ka ühtlasemas kohas. Varem võis see tulla 45 või 10 meetri kaugusel, ilma et neid oleks
saanud eristada. Nüüd ootab see, kuni ristmik on umbes 30 meetri kaugusel, nii et kaugus tähendab iga
kord enam-vähem sama.

### Veekogude ja raudteede ületamine

Soundscape ütleb nüüd, kui ületad jõe, kanali, lahe, abaja või raudteeliini. See toimib nii jalgsi kui
sõites ning hõlmab niisama hästi alt läbi kui ka pealt üle minemist, nii et kirjeldatakse nii
jalakäijate silda kui ka tunnelit.

### Valige, kui palju Soundscape räägib

Kõige sagedamini kuuleme Soundscape'i kohta, et see räägib rahvarohketes kohtades, näiteks kesklinnas,
liiga palju. *Seadistuste* jaotises *Halda häälteateid* on nüüd vana lülitite loendi asemel kolm
seadistust:

* **Häälteadete detailsus** on Hääletu, Põhiline, Lihtsustatud või Üksikasjalik. *Üksikasjalik* on
  see, mida Soundscape on alati teinud, ja sellest alustate. *Lihtsustatud* jätab välja väiksemad
  rajad ja teenindusteed ning kordab ennast harvem. *Põhiline* teatab ainult tänavatest, ristmikest ja
  maamärkidest. *Hääletu* ei tee üldse automaatseid häälteateid, kuid helimajakad, marsruudid ja
  avakuva nupud töötavad edasi. See asendab vana lüliti *Luba häälteated*; kui see oli välja lülitatud,
  on detailsus nüüd seatud olekusse Hääletu. Tasemed kehtivad ka sõites: *Lihtsustatud* nimetab teed, millel oled, harvemini ja *Põhiline* nimetab ainult põhi- ja numbriga teid ning jätab bussipeatused välja.
* **Tänavad ja ristmikud** lülitab sisse või välja häälteated ristmike ja tänava kohta, millel olete.
* **Teatatavad kohad** on märgitav loend: Kõik, Maamärgid, Ühistransport, Toit ja jook, Toidupoed ja
  väikepoed, Pangad ja sularahaautomaadid või Ühtegi kohta. Märkige nii palju, kui soovite, näiteks
  maamärgid ja bussipeatused. Teie markeritest teatatakse alati.

Sobiv detailsus muutub kõndimise ajal, nii et selle muutmiseks ei pea seadistustesse minema.
Kõrvaklappide nupp *Eelmine* vähendab häälteadete detailsust korraga ühe astme võrra, Üksikasjalikust
Lihtsustatu ja Põhilise kaudu Hääletuni ning siis uuesti Üksikasjalikuks. Uus tase öeldakse iga kord.
See töötab meedianuppude mõlemas režiimis, mistõttu kõrvaklappide nupud on veidi muutunud:

* *Algses režiimis* teatab *Järgmine* nüüd *Minu ümber*, kui ühtegi marsruuti ei esitata, ja *Minu
  asukoht* pole enam nuppudel. Marsruudi esitamise ajal liiguvad *Järgmine* ja *Eelmine* endiselt
  teekonnapunktide vahel.
* *Helimenüü* režiimis ei liigu *Eelmine* enam menüüs tagasi. *Järgmine* liigub endiselt menüüs edasi
  ja *Esita/Paus* valib endiselt. Menüüs on markerid ja marsruudid nüüd nime järgi sorditud ning pärast
  ühe käivitamist naaseb menüü algusesse, selle asemel et jätta teid sügavale loendisse.

### Otsing

Otsinguriba mõistab nüüd enamat kui kohanimesid:

* **Kohatüübid.** Otsige oma keeles „apteek“, „tualett“, „sularahaautomaat“ ja nii edasi ning
  Soundscape loetleb lähimad seda tüüpi kohad, olgu nende nimi mis tahes. Nimeta kohad, nagu enamik
  tualette ja pinke, kuvatakse selle järgi, mis nad on, koos aadressiga.
* **Koordinaadid, kaardilingid ja Plus Code'id.** Kleepige arvupaar, kraadid ja minutid, link Google
  Mapsist, Apple Mapsist või OpenStreetMapist või Plus Code ning Soundscape annab teile täpselt selle
  koha. Paljast arvupaari saab lugeda mõlemat pidi, nii et kui mõlemal on mõte, pakutakse teile
  mõlemat, lähim esimesena.
* **Võrguühenduseta otsing.** Otsing vaatab nüüd alati ka teie allalaaditud kaarte, mitte ainult
  võrgus, ja leiab nii palju rohkem nimeta kohti. Kui otsite ilma internetiühenduseta ja teil pole
  asukohast võrguühenduseta kaarti, ütleb Soundscape selle, selle asemel et lihtsalt mitte midagi
  leida.

### Koha avamine teises rakenduses

Asukoha üksikasjades on uus nupp **Ava kaardirakenduses**, mis loetleb teie telefoni kaardi- ja
navigeerimisrakendused. Märkige *Kasuta alati seda rakendust* ja nupp muutub näiteks *Ava rakenduses
Google Maps* ning avab selle kohe; pikk vajutus toob loendi tagasi. Loenditel *Lähedal asuvad kohad*
ja *Markerid* on ka ekraanilugeja toimingud *Ava rakenduses…* ja *Jaga*.

### Markerid ja marsruudid

Markeritel ja marsruutidel oli varem üks ühine ekraan, *Markerid ja marsruudid*, kummagi jaoks oma
vahekaardiga, ja kergesti ununes, millisel vahekaardil parasjagu oldi. Nüüd on need kaks eraldi
ekraani, kummalgi oma nupp avakuval: *Markerid* ja *Marsruudid*, kohe nupu *Lähedal asuvad kohad*
all.

Kummalgi ekraanil on paremas ülanurgas nupp *Uus*. Ekraanil Marsruudid loob see marsruudi, nagu
varemgi. Ekraanil Markerid on see uus: see näitab valikut *Praegune asukoht* ja jaotise *Lähedal
asuvad kohad* kategooriaid, nii et saad markeri salvestada, ilma et peaksid koha leidmiseks
avakuvale tagasi minema. Ekraanilugejad teatavad nupud nimedega *Uus marker* ja *Uus marsruut*.

### Helimajakas ja markerid

* Avakuva helimajakas näitab nüüd oma **kaugust ja suunda** ning ekraanilugeja loeb seda näiteks nii:
  „Helimajakas asukohas Milngavie Library, 390 meetrit, kagu“. Marsruudid näitavad samamoodi kaugust
  praeguse teekonnapunktini.
* Helimajakal on kolm **ekraanilugeja toimingut**: *Teata helimajakast* ütleb, kus see on,
  *Lisateave* lisab aadressi ja *Lisa markeritesse* salvestab selle.
* **Markerit saab taas liigutada**, lohistades kaarti kuval *Muuda markerit*.

### Paremad aadressid ja kohanimed

Palju tööd on tehtud selleks, et Soundscape kirjeldaks kohti nii, nagu inimene teeks:

* Ilma oma aadressita kohti kirjeldatakse nüüd tänava ja piirkonna kaudu, kus nad asuvad, selle
  asemel et jääda ebamääraseks.
* Majanumbrid seotakse tänava õige poolega. Varem võidi aadress teatada vastaskülje kõnniteelt.
* Koha aadress ei korda enam koha enda nime.
* Suurbritannia bussipeatused kasutavad ametlikke ühistranspordi nimesid, tavaliselt neid, mis on
  sõiduplaanil ja peatuse sildil.
* Nimeta jalgteed, mis kulgevad mööda jõge või kanalit, kannavad nüüd selle vee nime, mida nad
  järgivad.
* Nimeta radu ja teid kirjeldatakse mõistlikumalt ning nende kohta kasutatavad sõnad on korralikult
  tõlgitud, mitte ei ilmu inglise keeles.

### Keeled

Versioonis 2.0 lisandus kakskümmend üks uut keelt: araabia, bengali, bulgaaria, katalaani, horvaadi,
tšehhi, hausa, ungari, indoneesia, korea, leedu, marathi, serbia, slovaki, sloveeni, suahiili, tamili,
telugu, tai, urdu ja vietnami. Kõik need keeled on alfajärgus ja ootame väga tagasisidet nende
täpsuse kohta. Kokku on Soundscape nüüd saadaval 47 keeles ning ka see dokumentatsioonisait on
tõlgitud.

Egiptuse araabia keel liideti araabia keelega ja luganda võeti tagasi, sest kummalgi polnud piisavalt
tõlgitud teksti, et kasulik olla.

Tõlked on kogukonna töö ja oleme tänulikud sinu abi või paranduste eest seal, kus miski loeb halvasti.
Iga teksti saab parandada aadressil
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Unerežiim

Unerežiimil on uus nupp ***Ärka lahkumisel***. Kui selle valid, läheb Soundscape uinakurežiimi: see
vaikib, kuni piirkonnast lahkud, ja ärkab siis ise. See on kasulik, kui kuhugi jõuad ja tahad
vaikust kuni järgmise väljumiseni.

### Vahemaad ja kõne

Väljaöeldud vahemaad on lühemad ja loomulikumad ning Soundscape läheb nüüd kiiresti liikudes üle
suurematele ühikutele — miilidele või kilomeetritele, mitte pikale loendile jalgades või meetrites.
Iga keel otsustab ise, kuidas murdosalist vahemaad öelda; varem oli see surutud inglise keele
kujulisse mustrisse.

### Võrguühenduseta kaardid

Võrguühenduseta kaardid tulid versiooniga 1.0 ja neid on pidevalt parandatud:

* Alla laaditud kaarti saab nüüd kohapeal uuendada, kui saadaval on uuem versioon, väljavõtte
  üksikasjade ekraanilt.
* Kaardid, mida ei saa kasutada — näiteks rikutud allalaadimine — märgistatakse nüüd selgelt, selle
  asemel et vaikselt ebaõnnestuda.
* Allalaadimised on usaldusväärsemad ja ekraan näitab, mis toimub, kui saadaolevate kaartide loendit
  hangitakse, täisekraanilise laadimisnäidiku asemel.
* Lõpetatud allalaadimine kuvatakse lõpetatuna alles siis, kui see on tõesti kasutusvalmis.
* Sellel saidil on
  [saadaolevate piirkondade kaart]({{ "/users/help-offline-map-extracts.html" | relative_url }}).

### Ligipääsetavus

Väga palju tööd on tehtud ekraanilugejate käitumisega, eriti tutvustusekraanidel, kus fookus hüppas
varem valesse kohta. Muude paranduste hulka kuuluvad failisuuruste ja kümnendarvude parem ettelugemine,
õiged „topeltpuudutus, et...” vihjed keeltes, mis panevad tegusõna lõppu, ning mõistlikud vihjed seal,
kus neid polnud üldse määratud.

### Menüüd ja navigeerimine

* **Välju Soundscape'ist** on nüüd peamenüü esimene kirje, mitte kusagil allpool.
* Peamenüü ei jäta enam ühele küljele ekraaniriba nähtavaks, mis andis ekraanilugeja kasutajatele
  segadust tekitava lisaala puudutamiseks.
* Süsteemi tagasiliigutus ei jäta enam taset vahele, kui sirvid kategooriaid jaotises Lähedal asuvad
  kohad.
* *Heliõpetus* on ümber nimetatud **juhendatud õpetuseks**.
* Sätted on korrastatud ja *Lähtesta seadistused vaikeväärtustele* tühjendab nüüd kõik korralikult.

### Stabiilsus

2.0 sisaldab pikka loendit parandatud kokkujooksmistest ja hangumistest, nende hulgas rakenduse
hangumine avaekraanil, hangumised sätete lähtestamisel, kokkujooksmised rikutud allalaaditud kaardi
korral, kokkujooksmised marsruudi üksikasjade avamisel avaekraanilt, kokkujooksmised keele vahetamisel
ning mitu Play poe kaudu automaatselt teatatud probleemi. Aku ja käivitusega seotud käitumine on samuti
muudetud töökindlamaks telefonides, mis sulgevad taustarakendusi agressiivselt.

### Eemaldatud funktsioonid
{: #things-that-have-been-removed }

* **Hääljuhtimine** on eemaldatud. See ei töötanud kunagi piisavalt usaldusväärselt, et seda alles
  hoida, ja kõrvaklappide meedianupud katavad suures osas sama — vaata
  [Abi meedianuppude kasutamise kohta]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape on valmis ka Gemini kaudu antavateks häälkäsklusteks Android 16-s ja uuemates, kuid need
  hakkavad tööle alles siis, kui Google avaldab nende toe Geminis.

## Kuidas meile probleemidest teatada

Kui midagi pole korras, tahaksime sellest kuulda. Kirjuta Help Deskile aadressil
<{{ site.support_email }}> või küsi Slackis, kui oled STA liige.

Kui teade oli vale või jäi üldse tulemata, aitab sinu teekonna salvestus meid tohutult — saame selle
uuesti läbi mängida ja näha täpselt, millele Soundscape tugines. Juhised on jaotises
[Asukohasalvestuse esitamine silumiseks]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Märkus iPhone'i kohta

Kõik ülaltoodu käib Androidi rakenduse kohta, kuid tasub teada, kuhu läks selle väljalaske ülejäänud
töö. Soundscape töötab nüüd ka iPhone'is ja mõlemad rakendused ehitatakse samast jagatud koodist —
samad ekraanid, sama sõnastus ja samad teated. Nii jõuab uuendus, nagu ülalkirjeldatud sõiduteated,
mõlemasse korraga, selle asemel et seda kaks korda kirjutada. See ühine alus selgitab, miks 2.0 nii
kaua aega võttis, ja just see peaks tooma tulevased väljalasked mõlemale platvormile kiiremini.
iPhone'i rakendus on nüüd avalikus beetaversioonis Apple'i TestFlighti rakenduse kaudu ja liituda
saab igaüks: paigalda TestFlight App Store'ist ja ava oma iPhone'is
<https://testflight.apple.com/join/XFb7C5JN>.
