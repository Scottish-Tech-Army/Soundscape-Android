---
title: Bilješke o izdanju
layout: page
nav_order: 5
has_toc: false
lang: hr
permalink: /release-notes.html
machine-translated: true
---

# Bilješke o izdanju

Soundscape 2.0 veliko je izdanje i sada je u produkcijskoj verziji na Androidu.
Glavna je promjena to što
Soundscape sada ima nešto korisno za reći i kada putujete automobilom, autobusom ili vlakom, a ne samo
kada hodate. Uz to je obavljeno mnogo manjih zahvata u načinu opisivanja mjesta, dodan je dvadeset i jedan
novi jezik i dug je popis ispravaka.

Bilješke za starija izdanja nalaze se na stranici
[Bilješke o izdanjima 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Promjene u verziji 2.0.135

Ovo su promjene od prethodne produkcijske verzije 2.0.120.

* **Soundscape vas pri otvaranju upozorava ako lokacija ne radi** i govori zašto vam ne može reći
  što je oko vas: primjerice, zato što nema dopuštenje za korištenje vaše lokacije ili zato što je
  lokacija isključena na telefonu. Upozorenje čita vaš čitač zaslona, a ako ga ne koristite,
  izgovara ga Soundscape. Na iPhoneu vas upozorava i ako će najave utihnuti kada zaključate telefon.
* **Novi zaslon *Rješavanje problema* u glavnom izborniku** pokazuje ima li Soundscape potrebna
  dopuštenja i postavke telefona; dodirnite stavku koja nije u redu kako biste je ispravili. Zaslon
  pokazuje i koliko je vaša lokacija precizna, reproducira probnu poruku kako biste mogli provjeriti
  zvuk i sadrži *Kontaktiraj podršku*. *Vrati postavke na zadano* sada je ovdje, a ne u
  *Postavkama*.
* **Dok hodate, Soundscape govori u kojem smjeru idete cestom ispred vas**, primjerice *Sprijeda
  Moor Road, krećete se prema sjeveru*.
* **Mjesta su točnije opisana.** Pub se više ne opisuje kao *Trgovina alkoholnim pićima*, a
  punionica kao *Benzinska postaja*. Opisano je mnogo više vrsta mjesta, primjerice escape roomovi i
  paketomati, a vrata, prijelazi preko ograde i rampe imaju jasnije nazive.
* **Najavljuju se farme.** Na manjim cestama Soundscape vam govori o farmama koje imaju naziv dok
  prolazite pokraj njih u vozilu. Farma bez naziva sada se zove *Farma*, i dok hodate i u *Oko mene*
  i *Ispred mene*.
* **Nova postavka *Način smjerova***, koja zamjenjuje *Način relativnih smjerova*. Zadana mogućnost
  *Strane svijeta* radi kao i dosad: *Oko mene*, *Ispred mene* i *Oznake u blizini* navode strane
  svijeta, a automatske obavijesti koriste lijevo, desno i ravno. Ako odaberete *Brojčanik sata*,
  *Stupnjevi* ili *Lijevo/Desno*, to sada vrijedi i za *Oko mene*, *Ispred mene* i *Oznake u
  blizini*, a ne samo za automatske obavijesti. Smjer u kojem putujete uvijek se navodi kao strana
  svijeta.
* **Vratila su se tri zvuka iz izvorne aplikacije Soundscape**: zvuk kad se Soundscape pokrene ili
  probudi, zvuk kad utišate svjetionik i zvuk prije nego što vam Soundscape kaže koja je cesta
  ispred vas ili kojom cestom putujete.
* ***Moja lokacija* izgovara kućni broj ili obližnje mjesto iz smjera u kojem se nalazi**, a ne s
  mjesta na kojem stojite, pa čujete s koje je strane.
* ***Moja lokacija* odgovara brže** kada je internetska veza spora, a telefon već zna adresu.
* **Ispravci svjetionika.** Svjetionik koji je utihnuo ponovno se čuje kad isključite utišavanje,
  ili nakon telefonskog poziva ili promjene slušalica. Novi svjetionik ili ruta uvijek počinje bez
  utišavanja, čak i ako ste prethodni utišali. Brzo pritiskanje sljedećeg ili prethodnog na ruti
  više ne ostavlja da svira pogrešan svjetionik, a *Zaustavi svjetionik* iz prečaca ili glasovnog
  pomoćnika sada uklanja svjetionik i s početnog zaslona.
* **Na Androidu se najave više ne prekidaju prije kraja** kada zauzet telefon sporo stvara govor.
  Zbog toga se ponekad nije izgovorila ni sljedeća najava.
* **Na Androidu se najava više ne gubi** kada je telefon upravo zatvorio govorni mehanizam radi
  oslobađanja memorije, a može ga brzo ponovno pokrenuti.
* **Na Androidu najave više ne utihnu na nekoliko minuta** kada govorni mehanizam telefona ne počne
  govoriti.
* Na Androidu je ispravljeno rušenje do kojeg je moglo doći pri odspajanju slušalica ili drugog
  audiouređaja.
* Na iPhoneu se aplikacija više ne ruši pri otvaranju *Postavki* nakon što ste ondje promijenili
  neke prekidače.
* ***Oznaka izrađena* i *Ruta izrađena* ponovno se izgovara** kada spremite oznaku ili rutu.
* **Pri traženju adrese najbliži je rezultat prvi**, kada više mjesta ima istu adresu.
* **Nazivi mjesta.** Mjesto se naziva svojim nazivom na vašem jeziku, zatim engleskim nazivom ako se
  vaš jezik piše latinicom, a inače lokalnim nazivom. Računalno stvoreni zapisi latinicom više se ne
  koriste.
* **Izvanmrežne karte mogu se dijeliti s drugima**, koji ih mogu instalirati bez ikakvog
  preuzimanja. Kada je to korisno i kako se radi, pročitajte u odjeljku [Dijeljenje izvanmrežnih
  karata](#sharing-offline-maps).
* **Pojedinosti o izvanmrežnoj karti prikazuju datum njezine izrade**, pa kartu na telefonu možete
  usporediti s najnovijom.
* **Izvanmrežne karte navode što obuhvaćaju**: grad i okolicu, cijelu saveznu državu ili pokrajinu
  ili cijelu zemlju. Neke, poput Quebeca i New Yorka, imaju isti naziv kao grad u njima.
* **Najave i nazivi mjesta jasniji su na većini jezika**, uz mnogo ispravaka gramatike i izričaja.
  Većina je napravljena pomoću umjetne inteligencije i nije ih provjerio izvorni govornik, pa nam
  putem *Kontaktiraj podršku* javite ako nešto zvuči pogrešno.

### Dijeljenje izvanmrežnih karata {#sharing-offline-maps}

Uz izvanmrežnu kartu Soundscape radi bez internetske veze. Dosad je svatko morao preuzeti svoju.
Sada jedna osoba može preuzeti kartu i proslijediti je drugima, što je korisno kada:

* netko ne može preuzeti karte jer mu je veza spora ili nepouzdana ili ne može pristupiti našem
  poslužitelju
* su mobilni podaci skupi ili ograničeni: karta se može poslati izravno na telefon u blizini bez
  njihove potrošnje
* grupa ide na isto mjesto, a samo jedna osoba treba preuzeti kartu.

Da biste preuzetu kartu proslijedili nekom drugom, otvorite *Izvanmrežne karte*, odaberite kartu, a
zatim odaberite *Podijeli izvanmrežnu kartu*. Datoteke karata često su prevelike za e-poštu, ali
mogu se poslati u mnogim aplikacijama za poruke ili izravno na telefon u blizini. Na Android
telefonima *Spremi kopiju* sprema datoteku na mjesto koje odaberete, na primjer na USB pogon.

Za slanje karte na telefon u blizini upotrijebite Quick Share na Androidu ili AirDrop na iPhoneu. Na
iPhoneu kartu možete i spremiti u aplikaciju Datoteke iz opcija dijeljenja.

Ako ne možete preuzeti izvanmrežnu kartu, netko tko može može vam poslati datoteku karte, na primjer
u aplikaciji za poruke. Da biste je instalirali, otvorite *Izvanmrežne karte*, odaberite *Uvezi
izvanmrežnu kartu iz datoteke* i odaberite datoteku.

Datoteku možete otvoriti u Soundscapeu i izravno iz aplikacije u kojoj ste je primili. Karte se mogu
dijeliti između Androida i iPhonea, ali obje osobe trebaju ovu ili noviju verziju Soundscapea.

## Promjene između verzija 2.0.95 i 2.0.120

Ispravili smo nekoliko problema prijavljenih od verzije 2.0.95, a najave su pouzdanije i adrese
točnije:

* Najave tijekom hodanja počinju ranije nakon što izađete iz autobusa ili automobila, a Soundscape
  brže primijeti da je vaš vlak krenuo sa stanice.
* Najave raskrižja jasnije su i točnije, i kada hodate po nogostupu koji je na karti ucrtan odvojeno
  od ceste. Dva raskrižja nekoliko metara jedno od drugog koja vode na isto mjesto sada se
  najavljuju samo jednom.
* Soundscape vam kaže kada put završava kod vrata kroz koja ne možete proći.
* Staze oko stanica bolje su opisane, na primjer *Staza do Peron*, a zajedničke
  pješačko-biciklističke staze, poput staza uz kanale, najavljuju se kada stupite na njih, umjesto
  da se tretiraju kao nogostup uz cestu.
* *Moja lokacija* više ne šuti pri slaboj mrežnoj vezi.
* Ispravljen je problem s preuzimanjem izvanmrežnih karata.
* Ceste na raskrižju uvijek se opisuju redom slijeva nadesno.
* Kućni brojevi pronalaze se pouzdanije kad adresa piše ulicu drukčije nego karta, primjerice s
  dijakritičkim znakovima ili bez njih ili u skraćenom obliku.
* Rijeke ucrtane kao vodena površina nazivaju se imenom rijeke.
* Dodan je litavski, a mnogi prijevodi sada ispravno opisuju neimenovanu željezničku ili tramvajsku
  prugu umjesto da imenuju vlak ili tramvaj.

Neke stvari rade malo drukčije. Soundscape sada može koristiti brojač koraka na vašem telefonu kako
bi prepoznao kada hodate, pa ranije primjećuje da ste izašli iz vozila ili stali; kada prvi put
otvorite ovu verziju, zatražit će se od vas nova dozvola *Tjelesna aktivnost* (na iPhoneu *Kretanje
i fitness*). Glasovi su sada grupirani po jeziku, dodirom glasa reproducira se primjer, a odabirom
opcije *Automatski* koristi se zadani glas za vaš jezik. Stavka izbornika *Podijeli snimku
putovanja* više ne postoji: kada je uključeno *Omogući snimanje putovanja*, *Kontaktiraj podršku*
pita želite li priložiti snimljeno putovanje, koje sada uvijek obuhvaća posljednji sat. Jezik
aplikacije ponovno možete odabrati u *Postavkama*. Na iPhoneu postavljanje sada odmah na početku
traži pristup lokaciji i novo dopuštenje te objašnjava kako dopustiti pristup lokaciji *Uvijek*,
koji je Soundscapeu potreban da bi radio u džepu.

## Novosti u verziji 2.0

* **Obavijesti tijekom putovanja automobilom, autobusom ili vlakom.** Soundscape prepoznaje da se
  krećete brzinom i opisuje vaše putovanje umjesto neposredne okoline.
* **Obavijest kada prelazite vode i željezničke pruge.** Rijeke, kanali, zaljevi i željezničke pruge
  najavljuju se dok ih prelazite — i pješice i u vožnji.
* **Odaberite koliko Soundscape govori.** Nova postavka *Razina detalja najava* čini Soundscape tišim
  na prometnim mjestima, a u *Mjestima za najavu* birate o kojim vrstama mjesta želite slušati. Razinu
  detalja možete mijenjati tipkama na slušalicama dok hodate.
* **Znajte koliko je udaljeno sljedeće raskrižje.** Raskrižja se najavljuju na ujednačenoj udaljenosti
  dok im se približavate, a najava sada kaže koliko je udaljen rubnik.
* **Tražite vrstu mjesta ili koordinate.** Potražite „ljekarna“ ili „autobusna stanica“ da biste
  pronašli najbliže, bez obzira na to kako se zovu, ili zalijepite koordinate, poveznicu na kartu ili
  Plus Code.
* **Zasebni gumbi za Oznake i Rute.** Zaslon *Oznake i rute* s dvije kartice podijeljen je na zaslon
  *Oznake* i zaslon *Rute*, svaki s vlastitim gumbom na početnom zaslonu. Zaslon Oznake ima gumb
  *Nova* za spremanje vaše trenutačne lokacije ili mjesta u blizini.
* **Otvorite mjesto u drugoj aplikaciji za karte**, primjerice u Google kartama, iz pojedinosti o
  lokaciji ili iz popisa.
* **Više od svjetionika na početnom zaslonu.** Sada prikazuje udaljenost i smjer te ima radnje za
  čitač zaslona kojima svjetionik najavite, saznate više o njemu ili ga spremite kao oznaku.
* **Bolje adrese i nazivi mjesta.** Mjesta bez vlastite adrese sada dobivaju ulicu i područje u kojem
  se nalaze, kućni brojevi pridružuju se ispravnoj strani ulice, a autobusna stajališta u Velikoj
  Britaniji koriste svoje službene nazive.
* **Dvadeset i jedan novi jezik**, čime ih je ukupno 47. Prevedeno je i ovo dokumentacijsko web-mjesto.
* **Probudi pri odlasku.** Kada Soundscape stavite u način rada Mirovanje, novi gumb *Probudi pri
  odlasku* umjesto toga ga prebacuje u način rada Odgoda, pa se sam probudi kada odete s mjesta.
* **Kraće, prirodnije udaljenosti**, s većim jedinicama kada se krećete brzo.
* **Brži izlaz.** *Izađi iz aplikacije Soundscape* sada je na vrhu glavnog izbornika.
* **Poboljšanja izvanmrežnih karata**, uključujući ažuriranje već preuzete karte i kartu dostupnih
  regija na ovom web-mjestu.
* **Mnogo rada na pristupačnosti** s TalkBackom, osobito oko uvodnih zaslona.
* **Vrlo mnogo ispravaka rušenja i stabilnosti.**

U verziji 2.0 **uklonjeno** je glasovno upravljanje. Pogledajte niže [Uklonjene
značajke](#things-that-have-been-removed) za to što možete učiniti umjesto toga.

---

## Detaljnije

### Putovanje automobilom, autobusom ili vlakom

Ovo je najveća novost za postojeće korisnike. Prije je Soundscape imao vrlo malo toga za reći čim
biste ušli u vozilo: nastavljao je opisivati neposrednu okolinu, što je pri brzini značilo niz stvari
pokraj kojih ste odavno prošli.

Soundscape sada primjećuje da se krećete brže od hoda i mijenja ono što vam govori. Ništa se ne mora
uključivati, a sve se samo vraća u normalu čim usporite ili izađete i nastavite pješice.

Tijekom putovanja čut ćete:

* **Gdje se nalazite**, s vremena na vrijeme — cestu kojom se krećete i smjer, primjerice „Vožnja
  prema sjeveru cestom M8”. Ceste s brojem najavljuju se svojim brojem, a Soundscape ne ponavlja istu
  cestu svaki put kad se promijeni naziv ulice. Cesta se najavljuje tek kad se njome provezete kraći dio, pa niz skretanja kroz stambeno naselje ne donosi najavu na svakom uglu.
* **Gradove i sela** prema kojima idete, s udaljenošću, kao i one od kojih se udaljavate ili pokraj
  kojih jednostavno prolazite.
* **Čvorišta i izlaze s autoceste** kada do njih dođete. Samo oni na kolniku kojim se vozite – ne na obližnjoj cesti ni na suprotnoj strani autoceste.
* **Velike orijentire** pokraj kojih prolazite, poput parkova, bolnica, stadiona i trgovačkih centara.
* **Autobusna, tramvajska i željeznička stajališta** pokraj kojih prolazite. Soundscape spominje samo
  stajališta na vašoj strani ceste jer ona na suprotnoj strani služe suprotnom smjeru.
* **Rijeke, kanale i željezničke pruge koje prelazite.**
* **Tunele**, što ponajviše objašnjava zašto će Soundscape uskoro utihnuti — unutra nema GPS signala.

U **vlaku** Soundscape prepoznaje da ste na željezničkoj pruzi, a ne na cesti, i govori vam pokraj
kojih mjesta prolazite i koliko ste prešli od posljednjeg kolodvora. To je teže nego što zvuči jer se
autoceste i željezničke pruge često grade jedna uz drugu kilometrima, pa je dobar dio rada u ovom
izdanju otišao na to da se jedno ne zamijeni s drugim.

Uobičajene obavijesti za pješake — obližnje trgovine, pješački prijelazi i tako dalje — namjerno se
zadržavaju dok putujete, a udaljenosti na kojima se stvari najavljuju znatno su povećane kako biste za
nešto saznali prije nego što to prođete.

### Raskrižja

Najčešće pitanje o najavama raskrižja bilo je koliko je raskrižje zapravo udaljeno. Soundscape vam to
sada kaže: „Raskrižje udaljeno 30 metara“. Udaljenost se mjeri do rubnika ulice koju ćete prijeći, a
ne do sredine raskrižja, jer se ondje zaista zaustavljate.

Najava također stiže na ujednačenijem mjestu. Prije je mogla stići 45 metara ili 10 metara prije
raskrižja, bez ikakvog načina da ih razlikujete. Sada čeka da raskrižje bude udaljeno oko 30 metara,
pa udaljenost svaki put znači otprilike isto.

### Prelaženje voda i željezničkih pruga

Soundscape vam sada govori kada prelazite rijeku, kanal, zaljev, uvalu ili željezničku prugu. To radi
i pješice i u vožnji te obuhvaća i prolazak ispod i iznad, pa se opisuju i pješački most i podvožnjak.

### Odaberite koliko Soundscape govori

Najčešće o Soundscapeu čujemo da previše govori na prometnim mjestima kao što je središte grada.
Odjeljak *Upravljanje najavama* u *Postavkama* sada umjesto starog popisa prekidača ima tri postavke:

* **Razina detalja najava** je Bez zvuka, Osnovno, Pojednostavljeno ili Detaljno. *Detaljno* je ono što je
  Soundscape uvijek radio i s tim počinjete. *Pojednostavljeno* izostavlja manje staze i servisne ceste i
  rjeđe se ponavlja. *Osnovno* najavljuje samo ulice, raskrižja i znamenitosti. *Bez zvuka* uopće ne daje
  automatske najave, dok svjetionici, rute i tipke na početnom zaslonu i dalje rade. Zamjenjuje stari
  prekidač *Omogući najave*; ako ste ga imali isključenog, razina detalja sada je postavljena na Bez
  zvuka. Razine vrijede i dok putujete: *Pojednostavljeno* rjeđe navodi cestu kojom se vozite, a *Osnovno* navodi samo glavne i numerirane ceste i izostavlja autobusna stajališta.
* **Ulice i raskrižja** uključuje ili isključuje najave raskrižja i ulice na kojoj se nalazite.
* **Mjesta za najavu** je popis za označavanje: Sve, Znamenitosti, Javni prijevoz, Hrana i piće,
  Namirnice i trgovine mješovitom robom, Banke i bankomati ili Bez mjesta. Označite ih koliko želite,
  primjerice znamenitosti i autobusne stanice. Vaše se oznake uvijek najavljuju.

Prava razina detalja mijenja se dok hodate, pa zbog nje ne morate ulaziti u Postavke. Pritiskom na
*Previous* na slušalicama razina detalja najava spušta se za jednu razinu odjednom, od Detaljno preko
Pojednostavljeno i Osnovno do Bez zvuka, a zatim ponovno na Detaljno. Nova razina izgovara se svaki put. To
radi u oba načina upravljanja medijima, pa su se tipke na slušalicama malo promijenile:

* U *Izvornom načinu* *Next* sada najavljuje *Oko mene* kada se ne reproducira nijedna ruta, a *Moja
  lokacija* više nije na tipkama. Dok se reproducira ruta, *Next* i *Previous* i dalje prelaze između
  putnih točaka.
* U načinu *Zvučni izbornik* *Previous* se više ne vraća unatrag kroz izbornik. *Next* i dalje
  prolazi kroz njega, a *Play/Pause* i dalje odabire. Oznake i rute u izborniku sada su poredane po
  nazivu, a nakon što pokrenete jednu od njih, izbornik se vraća na početak umjesto da vas ostavi duboko
  u popisu.

### Pretraživanje

Traka za pretraživanje sada razumije više od naziva mjesta:

* **Vrste mjesta.** Na svojem jeziku potražite „ljekarna“, „zahod“, „bankomat“ i slično, a Soundscape
  će navesti najbliža mjesta te vrste, bez obzira na to kako se zovu. Mjesta bez naziva, kao većina
  zahoda i klupa, navedena su prema tome što su, zajedno s adresom.
* **Koordinate, poveznice na karte i Plus Codes.** Zalijepite par brojeva, stupnjeve i minute,
  poveznicu iz Google karata, Apple karata ili OpenStreetMapa ili Plus Code, a Soundscape će vam dati
  upravo to mjesto. Sam par brojeva može se čitati u oba smjera, pa kada oba imaju smisla, dobit ćete
  oba, bliže prvo.
* **Pretraživanje bez veze.** Pretraživanje sada uvijek gleda i u preuzete karte, a ne samo na
  internetu, pa pronalazi mnogo više mjesta bez naziva. Ako pretražujete bez internetske veze i nemate
  izvanmrežnu kartu mjesta na kojem ste, Soundscape će vam to reći umjesto da jednostavno ništa ne
  pronađe.

### Otvaranje mjesta u drugoj aplikaciji

Pojedinosti o lokaciji imaju novi gumb **Otvori u aplikaciji za karte**, koji navodi aplikacije za
karte i navigaciju na vašem telefonu. Označite *Uvijek koristi ovu aplikaciju* i gumb se mijenja,
primjerice u *Otvori u aplikaciji Google karte*, te je odmah otvara; dugi pritisak vraća popis.
Popisi *Mjesta u blizini* i *Oznake* također imaju radnje za čitač zaslona *Otvori u aplikaciji…* i
*Podijeli*.

### Oznake i rute

Oznake i rute dosad su dijelile jedan zaslon, *Oznake i rute*, s karticom za svaku, i lako se moglo
izgubiti iz vida na kojoj ste kartici. Sada su to dva zasebna zaslona, svaki s vlastitim gumbom na
početnom zaslonu: *Oznake* i *Rute*, odmah ispod *Mjesta u blizini*.

Svaki zaslon ima gumb *Nova* u gornjem desnom kutu. Na zaslonu Rute stvara rutu, kao i prije. Na
zaslonu Oznake on je nov: nudi *Trenutačna lokacija* i kategorije *Mjesta u blizini*, pa oznaku
možete spremiti bez vraćanja na početni zaslon da biste najprije pronašli mjesto. Čitači zaslona
najavljuju gumbe kao *Nova oznaka* i *Nova ruta*.

### Svjetionik i oznake

* Svjetionik na početnom zaslonu sada prikazuje svoju **udaljenost i smjer**, a čitač zaslona čita ga,
  primjerice, kao „Svjetionik na Milngavie Library, 390 metara, jugoistok“. Rute na isti način
  prikazuju udaljenost do trenutačne putne točke.
* Svjetionik ima tri **radnje za čitač zaslona**: *Najavi svjetionik* kaže gdje je, *Više
  informacija* dodaje adresu, a *Dodaj u oznake* ga sprema.
* **Oznaku ponovno možete premjestiti** povlačenjem karte na zaslonu *Uredi oznaku*.

### Bolje adrese i nazivi mjesta

Mnogo je rada uloženo u to da Soundscape opisuje mjesta onako kako bi to učinio čovjek:

* Mjesta bez vlastite adrese sada se opisuju ulicom i područjem u kojem se nalaze, umjesto da ostanu
  neodređena.
* Kućni brojevi pridružuju se ispravnoj strani ulice. Prije je adresa mogla biti prijavljena s
  nasuprotnog pločnika.
* Adresa mjesta više ne ponavlja naziv samog mjesta.
* Autobusna stajališta u Velikoj Britaniji koriste službene nazive javnog prijevoza, obično one s
  voznog reda i s oznake na stajalištu.
* Neimenovane staze koje idu uz rijeku ili kanal sada se nazivaju prema vodi koju prate.
* Staze i ceste bez naziva opisuju se smislenije, a riječi koje se za njih koriste uredno su prevedene
  umjesto da se pojavljuju na engleskom.

### Jezici

U verziji 2.0 dodan je dvadeset i jedan novi jezik: arapski, bengalski, bugarski, katalonski, hrvatski,
češki, hausa, mađarski, indonezijski, korejski, litavski, marathi, srpski, slovački, slovenski, svahili,
tamilski, telugu, tajlandski, urdu i vijetnamski. Svi su ti jezici u alfa fazi i vrlo nam je stalo do
povratnih informacija o njihovoj točnosti. Ukupno je Soundscape sada dostupan na 47 jezika, a
prevedeno je i ovo dokumentacijsko web-mjesto.

Egipatski arapski spojen je s arapskim, a luganda je povučena jer nijedan nije imao dovoljno
prevedenog teksta da bi bio koristan.

Prijevodi su rad zajednice i rado ćemo primiti vašu pomoć ili ispravke ondje gdje se nešto loše čita.
Svaki se tekst može poboljšati na
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Način rada Mirovanje

Način rada Mirovanje ima novi gumb, ***Probudi pri odlasku***. Kada ga odaberete, Soundscape prelazi
u način rada Odgoda: ostaje tih dok ne napustite područje, a zatim se sam probudi, što je korisno
kada negdje stignete i želite mir dok ponovno ne krenete.

### Udaljenosti i govor

Izgovorene su udaljenosti skraćene i zvuče prirodnije, a Soundscape sada prelazi na veće jedinice kada
se krećete brzo — milje ili kilometre umjesto dugog brojanja u stopama ili metrima. Svaki jezik sam
odlučuje kako izgovoriti djelomičnu udaljenost, što je prije bilo utisnuto u obrazac engleskog oblika.

### Izvanmrežne karte

Izvanmrežne karte stigle su s verzijom 1.0 i stalno se poboljšavaju:

* Preuzeta se karta sada može ažurirati na mjestu kada je dostupna novija verzija, sa zaslona s
  pojedinostima isječka.
* Karte koje se ne mogu upotrijebiti — primjerice oštećeno preuzimanje — sada su jasno označene umjesto
  da tiho zakažu.
* Preuzimanja su pouzdanija, a zaslon pokazuje što se događa dok se dohvaća popis dostupnih karata,
  umjesto pokazivača učitavanja preko cijelog zaslona.
* Dovršeno se preuzimanje prikazuje kao dovršeno tek kada je uistinu spremno za upotrebu.
* Na ovom web-mjestu postoji
  [karta dostupnih regija]({{ "/users/help-offline-map-extracts.html" | relative_url }}).

### Pristupačnost

Uloženo je vrlo mnogo rada u ponašanje čitača zaslona, osobito na uvodnim zaslonima gdje je fokus prije
skakao na pogrešno mjesto. Ostala poboljšanja uključuju bolje čitanje veličina datoteka i decimalnih
brojeva, ispravne natuknice tipa „dvaput dodirnite za...” u jezicima koji glagol stavljaju na kraj te
smislene natuknice ondje gdje ih uopće nije bilo.

### Izbornici i navigacija

* **Izađi iz aplikacije Soundscape** sada je prva stavka glavnog izbornika umjesto da bude niže.
* Glavni izbornik više ne ostavlja vidljivu traku zaslona sa strane, što je korisnicima čitača zaslona
  davalo zbunjujuće dodatno područje za dodir.
* Sistemska gesta natrag više ne preskače razinu dok pregledavate kategorije u Mjestima u blizini.
* *Zvučni vodič* preimenovan je u **vođeni vodič**.
* Postavke su pospremljene, a *Vrati postavke na zadano* sada ispravno briše sve.

### Stabilnost

Verzija 2.0 uključuje dug popis ispravljenih rušenja i zamrzavanja, među njima zamrzavanje aplikacije
na početnom zaslonu, zamrzavanja pri vraćanju postavki, rušenja uz oštećenu preuzetu kartu, rušenja pri
otvaranju pojedinosti rute s početnog zaslona, rušenja pri promjeni jezika te nekoliko problema
prijavljenih automatski putem Trgovine Play. Ponašanje vezano uz bateriju i pokretanje također je
učvršćeno na telefonima koji agresivno zatvaraju pozadinske aplikacije.

### Uklonjene značajke
{: #things-that-have-been-removed }

* **Glasovno upravljanje** uklonjeno je. Nikada nije radilo dovoljno pouzdano da bi ga se zadržalo, a
  medijske tipke na slušalicama pokrivaju uvelike isto — pogledajte
  [Pomoć za upotrebu medijskih tipki]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape je spreman i za glasovne naredbe putem Geminija na Androidu 16 i novijem, ali one neće
  raditi dok Google ne objavi njihovu podršku u Geminiju.

## Kako nam prijaviti probleme

Ako nešto nije u redu, rado ćemo čuti. Pišite Help Desku na
<{{ site.support_email }}> ili pitajte na Slacku ako ste član STA-a.

Ako je obavijest bila pogrešna ili je izostala, snimka vašeg putovanja iznimno nam pomaže — možemo je
reproducirati i vidjeti točno s čime je Soundscape radio. Upute se nalaze u odjeljku
[Dostavljanje snimke lokacije za otklanjanje pogrešaka]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Napomena o iPhoneu

Sve gore navedeno odnosi se na Android aplikaciju, ali vrijedi znati kamo je otišao ostatak rada u
ovom izdanju. Soundscape sada radi i na iPhoneu, a obje se aplikacije grade iz istog zajedničkog
koda — isti zasloni, iste formulacije i iste obavijesti. Novost poput gornjih putnih obavijesti tako
stiže na obje odjednom umjesto da se piše dvaput. Ta zajednička osnova razlog je zašto je 2.0
trajala tako dugo i ona bi trebala učiniti da buduća izdanja brže stižu na obje platforme.
Aplikacija za iPhone sada je u javnoj beta verziji putem Appleove aplikacije TestFlight i svatko joj
se može pridružiti: instalirajte TestFlight iz App Storea i na iPhoneu otvorite
<https://testflight.apple.com/join/XFb7C5JN>.
