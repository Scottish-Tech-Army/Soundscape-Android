---
title: Opombe ob izdaji
layout: page
nav_order: 5
has_toc: false
lang: sl
permalink: /release-notes.html
machine-translated: true
---

# Opombe ob izdaji

Soundscape 2.0 je velika izdaja in je zdaj v produkcijski različici za Android.
Glavna sprememba je, da ima
Soundscape zdaj kaj koristnega povedati tudi, ko potujete z avtomobilom, avtobusom ali vlakom, in ne
le, ko hodite peš. Poleg tega je bilo opravljenega veliko manjšega dela pri tem, kako so opisani
kraji, dodanih je enaindvajset novih jezikov in dolg je seznam popravkov.

Opombe za starejše različice so na strani
[Opombe ob izdajah 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Spremembe v različici 2.0.135

To so spremembe od prejšnje produkcijske različice 2.0.120.

* **Soundscape vas ob odprtju opozori, če lokacija ne deluje**, in pove, zakaj vam ne more povedati,
  kaj je okoli vas: na primer zato, ker nima dovoljenja za uporabo vaše lokacije, ali zato, ker je
  lokacija v telefonu izklopljena. Opozorilo prebere vaš bralnik zaslona, če ga ne uporabljate, pa
  ga izgovori Soundscape. Na iPhonu vas opozori tudi, če bodo zvočna obvestila utihnila, ko
  zaklenete telefon.
* **Nov zaslon *Odpravljanje težav* v glavnem meniju** pokaže, ali ima Soundscape potrebna
  dovoljenja in nastavitve telefona; tapnite postavko, ki ni v redu, da jo popravite. Zaslon pokaže
  tudi, kako natančna je vaša lokacija, predvaja preizkusno sporočilo, da lahko preverite zvok, in
  vsebuje *Stik s podporo*. *Ponastavi nastavitve na privzete vrednosti* je zdaj tukaj namesto v
  *Nastavitvah*.
* **Med hojo Soundscape pove, v katero smer greste po cesti pred vami**, na primer *Pred vami Moor
  Road, greste proti severu*.
* **Kraji so opisani natančneje.** Pivnica ni več opisana kot *Trgovina z alkoholnimi pijačami*,
  polnilna postaja pa ne kot *Bencinska črpalka*. Opisanih je veliko več vrst krajev, na primer sobe
  pobega in paketomati, vrata, prehodi čez ograjo in zapornice pa imajo jasnejša imena.
* **Napovedane so kmetije.** Na manjših cestah vam Soundscape pove za kmetije z imenom, ko se
  peljete mimo njih. Kmetija brez imena se zdaj imenuje *Kmetija*, tako med hojo kot v *Okoli mene*
  in *Pred menoj*.
* **Nova nastavitev *Način smeri***, ki nadomešča *Način relativnih smeri*. Privzeta možnost *Strani
  neba* deluje kot doslej: *Okoli mene*, *Pred menoj* in *Oznake v bližini* navajajo strani neba,
  samodejna obvestila pa uporabljajo levo, desno in naravnost. Če izberete *Urna številčnica*,
  *Stopinje* ali *Levo/desno*, to zdaj velja tudi za *Okoli mene*, *Pred menoj* in *Oznake v
  bližini*, ne le za samodejna obvestila. Smer, v katero potujete, je vedno podana kot stran neba.
* **Vrnili so se trije zvoki iz izvirne aplikacije Soundscape**: zvok, ko se Soundscape zažene ali
  zbudi, zvok, ko utišate svetilnik, in zvok, preden vam Soundscape pove, katera cesta je pred vami
  ali po kateri cesti potujete.
* ***Moja lokacija* pove hišno številko ali bližnji kraj iz smeri, v kateri je**, in ne s kraja,
  kjer stojite, tako da slišite, na kateri strani je.
* ***Moja lokacija* odgovori hitreje**, kadar je internetna povezava počasna in telefon naslov že
  pozna.
* **Popravki svetilnika.** Svetilnik, ki je utihnil, se znova oglasi, ko izklopite utišanje, ali po
  telefonskem klicu oziroma menjavi slušalk. Nov svetilnik ali pot se vedno začne neutišan, tudi če
  ste prejšnjega utišali. Hitro pritiskanje na naslednji ali prejšnji med potjo ne pusti več igrati
  napačnega svetilnika, *Zaustavi svetilnik* iz bližnjice ali glasovnega pomočnika pa zdaj svetilnik
  odstrani tudi z začetnega zaslona.
* **V Androidu se zvočna obvestila ne prekinejo več pred koncem**, kadar zaseden telefon počasi
  ustvarja govor. Zaradi tega včasih tudi naslednje obvestilo ni bilo izgovorjeno.
* **V Androidu se zvočno obvestilo ne izgubi več**, kadar je telefon pravkar zaprl govorni
  mehanizem, da bi sprostil pomnilnik, in ga lahko hitro znova zažene.
* **V Androidu zvočna obvestila ne utihnejo več za več minut**, kadar govorni mehanizem telefona ne
  začne govoriti.
* V Androidu je odpravljeno sesutje, do katerega je lahko prišlo ob prekinitvi povezave s slušalkami
  ali drugo zvočno napravo.
* Na iPhonu se aplikacija ne sesuje več ob odpiranju *Nastavitev*, potem ko ste tam spremenili
  nekatera stikala.
* ***Oznaka ustvarjena* in *Pot ustvarjena* se znova izgovori**, ko shranite oznako ali pot.
* **Pri iskanju naslova je najbližji zadetek na prvem mestu**, kadar ima isti naslov več krajev.
* **Imena krajev.** Kraj se imenuje z imenom v vašem jeziku, nato z angleškim imenom, če se vaš
  jezik piše z latinico, sicer pa s krajevnim imenom. Samodejno ustvarjeni zapisi v latinici se ne
  uporabljajo več.
* **Zemljevide brez povezave lahko delite z drugimi**, ki jih lahko namestijo, ne da bi karkoli
  prenesli. Kdaj je to uporabno in kako to storite, preberite v razdelku [Deljenje zemljevidov brez
  povezave](#sharing-offline-maps).
* **Podrobnosti zemljevida brez povezave prikazujejo datum, ko je bil ustvarjen**, zato lahko
  zemljevid v telefonu primerjate z najnovejšim.
* **Zemljevidi brez povezave povedo, kaj zajemajo**: mesto in okolico, celotno zvezno državo ali
  provinco ali celotno državo. Nekateri, na primer Quebec in New York, imajo enako ime kot mesto v
  njih.
* **Zvočna obvestila in imena krajev so v večini jezikov jasnejši**, z veliko popravki slovnice in
  izražanja. Večina jih je narejena z umetno inteligenco in jih ni preveril naravni govorec, zato
  nam prek *Stik s podporo* sporočite, če kaj zveni narobe.

### Deljenje zemljevidov brez povezave {#sharing-offline-maps}

Z zemljevidom brez povezave Soundscape deluje brez internetne povezave. Doslej je moral vsak
prenesti svojega. Zdaj lahko zemljevid prenese ena oseba in ga posreduje drugim, kar je uporabno,
kadar:

* nekdo ne more prenesti zemljevidov, ker je njegova povezava počasna ali nezanesljiva ali ker ne
  more dostopati do našega strežnika
* so mobilni podatki dragi ali omejeni: zemljevid lahko pošljete neposredno na telefon v bližini, ne
  da bi jih porabili
* gre skupina na isti kraj in mora zemljevid prenesti le ena oseba.

Če želite preneseni zemljevid posredovati komu drugemu, odprite *Zemljevidi brez povezave*, izberite
zemljevid in nato izberite *Deli zemljevid brez povezave*. Datoteke zemljevidov so pogosto prevelike
za e-pošto, lahko pa jih pošljete v številnih aplikacijah za sporočanje ali neposredno na telefon v
bližini. V telefonih Android *Shrani kopijo* shrani datoteko tja, kamor izberete, na primer na pogon
USB.

Za pošiljanje zemljevida na telefon v bližini uporabite Quick Share v Androidu ali AirDrop v iPhonu.
V iPhonu lahko zemljevid iz možnosti deljenja shranite tudi v aplikacijo Datoteke.

Če zemljevida brez povezave ne morete prenesti, vam lahko datoteko zemljevida pošlje nekdo, ki to
zmore, na primer v aplikaciji za sporočanje. Za namestitev odprite *Zemljevidi brez povezave*,
izberite *Uvozi zemljevid brez povezave iz datoteke* in izberite datoteko.

Datoteko lahko odprete s Soundscapom tudi neposredno iz aplikacije, v kateri ste jo prejeli.
Zemljevide lahko delite med Androidom in iPhonom, vendar obe osebi potrebujeta to ali novejšo
različico Soundscapa.

## Spremembe med različicama 2.0.95 in 2.0.120

Odpravili smo več težav, prijavljenih od različice 2.0.95, zvočna obvestila pa so zanesljivejša in
naslovi natančnejši:

* Zvočna obvestila med hojo se začnejo prej, ko izstopite iz avtobusa ali avtomobila, Soundscape pa
  hitreje opazi, da je vaš vlak odpeljal s postaje.
* Zvočna obvestila o križiščih so jasnejša in natančnejša, tudi ko hodite po pločniku, ki je na
  zemljevidu vrisan ločeno od ceste. Dve križišči nekaj metrov narazen, ki vodita na isto mesto, sta
  zdaj napovedani le enkrat.
* Soundscape vam pove, ko se pot konča pri vratih, skozi katera ne morete.
* Poti okoli postaj so bolje opisane, na primer *Pot do Peron*, skupne poti za pešce in kolesarje,
  kot so vlečne poti ob kanalih, pa so napovedane, ko stopite nanje, namesto da bi jih obravnavali
  kot pločnik ob cesti.
* *Moja lokacija* ob šibki omrežni povezavi ne molči več.
* Odpravljena je težava pri prenosu zemljevidov brez povezave.
* Ceste na križišču so vedno opisane po vrsti od leve proti desni.
* Hišne številke se najdejo zanesljiveje, kadar naslov ulico zapiše drugače kot zemljevid, na primer
  s strešicami ali brez njih ali v okrajšani obliki.
* Reke, ki so na zemljevidu vodna površina, se imenujejo z imenom reke.
* Dodana je litovščina, številni prevodi pa zdaj pravilno opišejo neimenovano železniško ali
  tramvajsko progo, namesto da bi imenovali vlak ali tramvaj.

Nekatere stvari delujejo nekoliko drugače. Soundscape lahko zdaj s števcem korakov v telefonu
prepozna, kdaj hodite, zato prej opazi, da ste izstopili iz vozila ali se ustavili; ob prvem odprtju
te različice boste naprošeni za novo dovoljenje *Telesna dejavnost* (v iPhonu *Gibanje in telesna
pripravljenost*). Glasovi so zdaj razvrščeni po jezikih, dotik glasu predvaja vzorec, z možnostjo
*Samodejno* pa se uporabi privzeti glas za vaš jezik. Menijske možnosti *Deli posnetek poti* ni več:
ko je vklopljeno *Omogoči snemanje poti*, vas *Stik s podporo* vpraša, ali želite priložiti posneto
pot, ki zdaj vedno zajema zadnjo uro. Jezik aplikacije lahko znova izberete v *Nastavitvah*. Na
iPhonu namestitev zdaj takoj na začetku zaprosi za dostop do lokacije in novo dovoljenje ter
pojasni, kako dovolite dostop do lokacije *Vedno*, ki ga Soundscape potrebuje, da deluje v žepu.

## Novosti v različici 2.0

* **Obvestila med potovanjem z avtomobilom, avtobusom ali vlakom.** Soundscape prepozna, da se
  premikate s hitrostjo, in opisuje vaše potovanje namesto neposredne okolice.
* **Obvestilo, ko prečkate vode in železniške proge.** Reke, kanali, zalivi in železniške proge se
  najavijo, ko jih prečkate — peš in med vožnjo.
* **Izberite, koliko Soundscape govori.** Nova nastavitev *Raven podrobnosti obvestil* naredi
  Soundscape tišji na prometnih krajih, v *Krajih za oznanjanje* pa izberete, o katerih vrstah krajev
  želite slišati. Raven podrobnosti lahko med hojo spreminjate z gumbi na slušalkah.
* **Vedite, kako daleč je naslednje križišče.** Križišča so najavljena na enakomerni razdalji, ko se
  jim približujete, obvestilo pa zdaj pove, kako daleč je robnik.
* **Iščite vrsto kraja ali koordinate.** Poiščite »lekarna« ali »avtobusno postajališče« in našli
  boste najbližje, ne glede na ime, ali pa prilepite koordinate, povezavo do zemljevida ali Plus Code.
* **Ločena gumba za Oznake in Poti.** Zaslon *Oznake in poti* z dvema zavihkoma je razdeljen na
  zaslon *Oznake* in zaslon *Poti*, vsak z lastnim gumbom na domačem zaslonu. Zaslon Oznake ima gumb
  *Nova* za shranjevanje vaše trenutne lokacije ali kraja v bližini.
* **Odprite kraj v drugi aplikaciji za zemljevide**, na primer v Google Zemljevidih, iz podrobnosti
  lokacije ali iz seznamov.
* **Več o svetilniku na domačem zaslonu.** Zdaj prikazuje razdaljo in smer ter ima dejanja za
  bralnik zaslona, s katerimi svetilnik oznanite, izveste več o njem ali ga shranite kot oznako.
* **Boljši naslovi in imena krajev.** Kraji brez lastnega naslova zdaj dobijo ulico in območje, na
  katerem so, hišne številke se pripišejo pravi strani ulice, avtobusna postajališča v Veliki
  Britaniji pa uporabljajo svoja uradna imena.
* **Enaindvajset novih jezikov**, skupaj torej 47. Prevedeno je tudi to dokumentacijsko spletno mesto.
* **Prebudi ob odhodu.** Ko Soundscape preklopite v način spanja, ga novi gumb *Prebudi ob odhodu*
  namesto tega preklopi v način dremeža, in aplikacija se sama prebudi, ko odidete.
* **Krajše, bolj naravne razdalje**, z večjimi enotami, ko se premikate hitro.
* **Hitrejši izhod.** *Zapri Soundscape* je zdaj na vrhu glavnega menija.
* **Izboljšave zemljevidov brez povezave**, vključno s posodobitvijo že prenesenega zemljevida in
  zemljevidom razpoložljivih regij na tem spletnem mestu.
* **Veliko dela na dostopnosti** s TalkBackom, zlasti pri uvodnih zaslonih.
* **Zelo veliko popravkov sesutij in stabilnosti.**

V različici 2.0 je bilo **odstranjeno** glasovno upravljanje. Spodaj v razdelku [Odstranjene
funkcije](#things-that-have-been-removed) piše, kaj lahko storite namesto tega.

---

## Podrobneje

### Potovanje z avtomobilom, avtobusom ali vlakom

To je največja novost za obstoječe uporabnike. Prej je imel Soundscape zelo malo povedati, takoj ko
ste vstopili v vozilo: še naprej je opisoval vašo neposredno okolico, kar je pri hitrosti pomenilo tok
stvari, mimo katerih ste že zdavnaj peljali.

Soundscape zdaj opazi, da se premikate hitreje od hoje, in spremeni, kaj vam sporoča. Ničesar ni treba
vklopiti, vse pa se samo vrne v običajno stanje, takoj ko upočasnite ali izstopite in greste peš.

Med potovanjem boste slišali:

* **Kje ste**, občasno — cesto, po kateri vozite, in svojo smer, na primer »Vožnja proti severu po
  M8«. Ceste s številko se najavijo s svojo številko, Soundscape pa iste ceste ne ponavlja vsakič, ko
  se spremeni ime ulice. Cesta je imenovana šele, ko se po njej peljete kratek odsek, tako da niz zavojev skozi stanovanjsko sosesko ne prinese obvestila na vsakem vogalu.
* **Mesta in vasi**, proti katerim se peljete, z razdaljo, pa tudi tiste, od katerih se oddaljujete
  ali jih zgolj mimoidete.
* **Avtocestna vozlišča in izvoze**, ko jih dosežete. Samo tista na smernem vozišču, po katerem vozite – ne na bližnji cesti ali na nasprotni strani avtoceste.
* **Velike orientirje**, mimo katerih peljete, kot so parki, bolnišnice, stadioni in nakupovalna
  središča.
* **Avtobusna, tramvajska in železniška postajališča**, mimo katerih peljete. Soundscape omenja le
  postajališča na vaši strani ceste, saj tista na nasprotni strani služijo nasprotni smeri.
* **Reke, kanale in železniške proge, ki jih prečkate.**
* **Predore**, kar predvsem pojasnjuje, zakaj bo Soundscape kmalu utihnil — znotraj ni signala GPS.

Na **vlaku** Soundscape ugotovi, da ste na železniški progi in ne na cesti, ter vam pove, mimo katerih
krajev peljete in koliko ste prevozili od zadnje postaje. To je težje, kot se sliši, ker so avtoceste
in železniške proge pogosto zgrajene druga ob drugi kilometre daleč, zato je dober del dela v tej
izdaji šel v to, da se enega ne zamenja z drugim.

Običajna obvestila za pešce — bližnje trgovine, prehodi za pešce in tako naprej — so med potovanjem
namenoma zadržana, razdalje, na katerih se stvari najavijo, pa so precej povečane, da za nekaj izveste,
preden ste že peljali mimo.

### Križišča

Najpogostejše vprašanje o obvestilih o križiščih je bilo, kako daleč je križišče v resnici. Soundscape
vam zdaj to pove: »Križišče oddaljeno 30 metrov«. Razdalja se meri do robnika ulice, ki jo boste
prečkali, in ne do sredine križišča, saj se tam dejansko ustavite.

Obvestilo tudi pride na bolj stalnem mestu. Prej je lahko prišlo 45 metrov ali 10 metrov pred
križiščem, ne da bi ju bilo mogoče ločiti. Zdaj počaka, da je križišče oddaljeno približno 30 metrov,
tako da razdalja vsakič pomeni približno isto.

### Prečkanje voda in železniških prog

Soundscape vam zdaj pove, ko prečkate reko, kanal, zaliv, zatok ali železniško progo. To deluje peš in
med vožnjo ter zajema tako prehod pod kot nad, zato sta opisana tako brv kot podhod.

### Izberite, koliko Soundscape govori

Najpogosteje slišimo, da Soundscape na prometnih krajih, kot je mestno središče, govori preveč.
Razdelek *Upravljanje zvočnih obvestil* v *Nastavitvah* ima zdaj namesto starega seznama stikal tri
nastavitve:

* **Raven podrobnosti obvestil** je Brez zvoka, Osnovno, Poenostavljeno ali Podrobno. *Podrobno* je tisto,
  kar je Soundscape počel vedno, in je izhodišče. *Poenostavljeno* izpusti manjše poti in servisne ceste
  ter se redkeje ponavlja. *Osnovno* najavi samo ulice, križišča in znamenitosti. *Brez zvoka* ne daje
  nobenih samodejnih obvestil, svetilniki, poti in gumbi na domačem zaslonu pa še naprej delujejo.
  Nadomešča staro stikalo *Omogoči zvočna obvestila*; če ste ga imeli izklopljenega, je raven
  podrobnosti zdaj nastavljena na Brez zvoka. Ravni veljajo tudi med potovanjem: *Poenostavljeno* redkeje navaja cesto, po kateri vozite, *Osnovno* pa navaja samo glavne in oštevilčene ceste in izpusti avtobusna postajališča.
* **Ulice in križišča** vklopi ali izklopi obvestila o križiščih in o ulici, na kateri ste.
* **Kraji za oznanjanje** je seznam za označevanje: Vse, Znamenitosti, Javni prevoz, Hrana in pijača,
  Trgovine z živili in mešanim blagom, Banke in bankomati ali Brez krajev. Označite jih, kolikor
  želite, na primer znamenitosti in avtobusna postajališča. Vaše oznake so vedno najavljene.

Primerna raven podrobnosti se med hojo spreminja, zato vam je ni treba spreminjati v Nastavitvah. S
pritiskom na *Nazaj* na slušalkah znižate raven podrobnosti za eno stopnjo naenkrat, od Podrobno prek
Poenostavljeno in Osnovno do Brez zvoka ter nato spet na Podrobno. Nova raven se vsakič izgovori. To deluje
v obeh načinih upravljanja predstavnosti, zato so se gumbi na slušalkah malo spremenili:

* V *Izvirnem načinu* *Naprej* zdaj najavi *Okoli mene*, ko se ne predvaja nobena pot, *Moja
  lokacija* pa ni več na gumbih. Med predvajanjem poti se z *Naprej* in *Nazaj* še vedno premikate
  med točkami poti.
* V načinu *Zvočni meni* se *Nazaj* ne premika več nazaj po meniju. *Naprej* se po njem še vedno
  pomika, *Predvajaj/Premor* pa še vedno izbira. Oznake in poti so v meniju zdaj razvrščene po imenu,
  in ko eno od njih zaženete, se meni vrne na začetek, namesto da bi vas pustil globoko v seznamu.

### Iskanje

Iskalna vrstica zdaj razume več kot le imena krajev:

* **Vrste krajev.** V svojem jeziku poiščite »lekarna«, »stranišče«, »bankomat« in podobno, Soundscape
  pa bo navedel najbližje kraje te vrste, ne glede na ime. Kraji brez imena, kot je večina stranišč
  in klopi, so navedeni po tem, kaj so, skupaj z naslovom.
* **Koordinate, povezave do zemljevidov in Plus Codes.** Prilepite par števil, stopinje in minute,
  povezavo iz Google Zemljevidov, Apple Zemljevidov ali OpenStreetMap ali Plus Code, in Soundscape vam
  da natanko ta kraj. Sam par števil je mogoče brati v obe smeri, zato vam, kadar sta smiselni obe,
  ponudi obe, bližjo najprej.
* **Iskanje brez povezave.** Iskanje zdaj vedno pogleda tudi v prenesene zemljevide, ne le na
  spletu, in tako najde veliko več krajev brez imena. Če iščete brez internetne povezave in nimate
  zemljevida brez povezave za kraj, kjer ste, vam Soundscape to pove, namesto da preprosto ne bi našel
  ničesar.

### Odpiranje kraja v drugi aplikaciji

Podrobnosti lokacije imajo nov gumb **Odpri v aplikaciji za zemljevide**, ki navede aplikacije za
zemljevide in navigacijo v vašem telefonu. Označite *Vedno uporabi to aplikacijo* in gumb se spremeni,
na primer v *Odpri v aplikaciji Google Zemljevidi*, in jo takoj odpre; dolg pritisk znova prikaže
seznam. Seznama *Kraji v bližini* in *Oznake* imata tudi dejanji za bralnik zaslona *Odpri v
aplikaciji…* in *Deli*.

### Oznake in poti

Oznake in poti so si prej delile en zaslon, *Oznake in poti*, z zavihkom za vsako, in zlahka ste
izgubili pregled, na katerem zavihku ste. Zdaj sta to dva ločena zaslona, vsak z lastnim gumbom na
domačem zaslonu: *Oznake* in *Poti*, tik pod *Kraji v bližini*.

Vsak zaslon ima gumb *Nova* v zgornjem desnem kotu. Na zaslonu Poti ustvari pot, kot doslej. Na
zaslonu Oznake je nov: ponudi *Trenutna lokacija* in kategorije *Kraji v bližini*, tako da lahko
oznako shranite, ne da bi se najprej vrnili na domači zaslon in poiskali kraj. Bralniki zaslona
gumba napovedo kot *Nova oznaka* in *Nova pot*.

### Svetilnik in oznake

* Svetilnik na domačem zaslonu zdaj prikazuje svojo **razdaljo in smer**, bralnik zaslona pa ga
  prebere na primer kot »Svetilnik pri Milngavie Library, 390 metrov, jugovzhod«. Poti na enak način
  prikazujejo razdaljo do trenutne točke poti.
* Svetilnik ima tri **dejanja za bralnik zaslona**: *Oznani svetilnik* pove, kje je, *Več
  informacij* doda naslov, *Dodaj med oznake* pa ga shrani.
* **Oznako lahko znova premaknete** tako, da na zaslonu *Uredi oznako* povlečete zemljevid.

### Boljši naslovi in imena krajev

Veliko dela je bilo vloženega v to, da Soundscape opisuje kraje tako, kot bi jih človek:

* Kraji brez lastnega naslova so zdaj opisani z ulico in območjem, na katerem so, namesto da ostanejo
  nedoločeni.
* Hišne številke se pripišejo pravi strani ulice. Prej je bilo mogoče naslov sporočiti z nasprotnega
  pločnika.
* Naslov kraja ne ponavlja več imena kraja samega.
* Avtobusna postajališča v Veliki Britaniji uporabljajo uradna imena javnega prevoza, običajno tista z
  voznega reda in z oznake na postajališču.
* Neimenovane poti, ki tečejo ob reki ali kanalu, so zdaj poimenovane po vodi, ki ji sledijo.
* Poti in ceste brez imena so opisane bolj smiselno, besede zanje pa so pravilno prevedene, namesto da
  se pojavljajo v angleščini.

### Jeziki

V različici 2.0 je bilo dodanih enaindvajset novih jezikov: arabščina, bengalščina, bolgarščina,
katalonščina, hrvaščina, češčina, havščina, madžarščina, indonezijščina, korejščina, litovščina, maratščina,
srbščina, slovaščina, slovenščina, svahili, tamilščina, telugu, tajščina, urdujščina in vietnamščina.
Vsi ti jeziki so v fazi alfa in zelo si želimo povratnih informacij o njihovi točnosti. Skupno je
Soundscape zdaj na voljo v 47 jezikih, prevedeno pa je tudi to dokumentacijsko spletno mesto.

Egiptovska arabščina je bila združena z arabščino, luganda pa umaknjena, saj nobena ni imela dovolj
prevedenega besedila, da bi bila uporabna.

Prevodi so delo skupnosti in veseli bomo vaše pomoči ali popravkov tam, kjer se kaj slabo bere. Vsako
besedilo je mogoče izboljšati na
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Način spanja

Način spanja ima nov gumb, ***Prebudi ob odhodu***. Ko ga izberete, Soundscape preide v način
dremeža: ostane tiho, dokler ne zapustite območja, nato pa se sam prebudi. To je koristno, ko nekam
prispete in želite mir, dokler znova ne krenete.

### Razdalje in govor

Izgovorjene razdalje so bile skrajšane in zvenijo bolj naravno, Soundscape pa zdaj preide na večje
enote, ko se premikate hitro — na milje ali kilometre namesto dolgega štetja v čevljih ali metrih.
Vsak jezik sam odloči, kako izgovoriti delno razdaljo, kar je bilo prej stisnjeno v angleško oblikovan
vzorec.

### Zemljevidi brez povezave

Zemljevidi brez povezave so prišli z različico 1.0 in se nenehno izboljšujejo:

* Prenesen zemljevid je zdaj mogoče posodobiti na mestu, ko je na voljo novejša različica, na zaslonu
  s podrobnostmi izseka.
* Zemljevidi, ki jih ni mogoče uporabiti — na primer poškodovan prenos — so zdaj jasno označeni,
  namesto da bi tiho odpovedali.
* Prenosi so zanesljivejši, zaslon pa kaže, kaj se dogaja med pridobivanjem seznama razpoložljivih
  zemljevidov, namesto kazalnika nalaganja čez cel zaslon.
* Končan prenos se kot končan prikaže šele, ko je res pripravljen za uporabo.
* Na tem spletnem mestu je
  [zemljevid razpoložljivih regij]({{ "/users/help-offline-map-extracts.html" | relative_url }}).

### Dostopnost

Zelo veliko dela je bilo vloženega v vedenje bralnikov zaslona, zlasti na uvodnih zaslonih, kjer je
pozornost prej skočila na napačno mesto. Druge izboljšave vključujejo boljše branje velikosti datotek
in decimalnih števil, pravilne namige tipa »dvakrat se dotaknite za ...« v jezikih, ki glagol
postavljajo na konec, in smiselne namige tam, kjer jih sploh ni bilo.

### Meniji in navigacija

* **Zapri Soundscape** je zdaj prva postavka glavnega menija, namesto da bi bila niže.
* Glavni meni ob strani ne pušča več vidnega pasu zaslona, kar je uporabnikom bralnikov zaslona dajalo
  zmedeno dodatno območje za dotik.
* Sistemska poteza za nazaj ne preskoči več ravni, ko brskate po kategorijah v Kraji v bližini.
* *Zvočni vodnik* ima novo ime: **Vodena vadnica**.
* Nastavitve so pospravljene, *Ponastavi nastavitve na privzete vrednosti* pa zdaj pravilno počisti vse.

### Stabilnost

Različica 2.0 vključuje dolg seznam odpravljenih sesutij in zamrznitev, med njimi zamrznitev aplikacije
na začetnem zaslonu, zamrznitve pri ponastavljanju nastavitev, sesutja ob poškodovanem prenesenem
zemljevidu, sesutja pri odpiranju podrobnosti poti z domačega zaslona, sesutja ob zamenjavi jezika in
več težav, samodejno sporočenih prek trgovine Play. Vedenje glede baterije in zagona je bilo prav tako
utrjeno na telefonih, ki agresivno zapirajo aplikacije v ozadju.

### Odstranjene funkcije
{: #things-that-have-been-removed }

* **Glasovno upravljanje** je bilo odstranjeno. Nikoli ni delovalo dovolj zanesljivo, da bi ga bilo
  vredno obdržati, predstavnostne tipke na slušalkah pa pokrivajo večinoma isto — glejte
  [Pomoč pri uporabi predstavnostnih tipk]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape je pripravljen tudi na glasovne ukaze prek Gemini v Androidu 16 in novejših, vendar ne
  bodo delovali, dokler Google njihove podpore v Gemini ne izda.

## Kako nam sporočite težave

Če kaj ni v redu, bi radi izvedeli. Pišite na Help Desk na
<{{ site.support_email }}> ali vprašajte na Slacku, če ste član STA.

Če je bilo obvestilo napačno ali ga sploh ni bilo, nam posnetek vaše poti izjemno pomaga — lahko ga
predvajamo znova in natančno vidimo, s čim je Soundscape delal. Navodila so v razdelku
[Posredovanje posnetka lokacije za odpravljanje napak]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Opomba o iPhonu

Vse zgoraj navedeno se nanaša na aplikacijo za Android, a velja vedeti, kam je šel preostanek dela v
tej izdaji. Soundscape zdaj teče tudi na iPhonu, obe aplikaciji pa sta zgrajeni iz iste skupne kode
— isti zasloni, iste ubeseditve in ista obvestila. Novost, kot so zgornja potovalna obvestila, tako
pride na obe hkrati, namesto da bi bila napisana dvakrat. Ta skupna osnova je razlog, zakaj je 2.0
trajala tako dolgo, in prav ta naj bi poskrbela, da bodo prihodnje izdaje hitreje prišle na obe
platformi. Aplikacija za iPhone je zdaj v javni beta različici prek Applove aplikacije TestFlight in
pridruži se lahko vsak: namestite TestFlight iz trgovine App Store in v iPhonu odprite
<https://testflight.apple.com/join/XFb7C5JN>.
