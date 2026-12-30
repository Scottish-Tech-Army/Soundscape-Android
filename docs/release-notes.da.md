---
title: Udgivelsesnoter
layout: page
nav_order: 5
has_toc: false
lang: da
permalink: /release-notes.html
machine-translated: true
---

# Udgivelsesnoter

Soundscape 2.0 er en stor udgivelse og er nu i produktion på Android.
Den vigtigste ændring er, at
Soundscape nu har noget nyttigt at sige, når du rejser med bil, bus eller tog, og ikke længere kun
når du går. Dertil kommer en mængde mindre arbejde med, hvordan steder beskrives, enogtyve nye sprog og
en lang liste af rettelser.

Noter til ældre versioner findes på siden
[Udgivelsesnoter for 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Ændringer i 2.0.134

Dette er ændringerne siden den forrige produktionsversion, 2.0.120.

* **Soundscape advarer dig, når du åbner appen, hvis placeringen ikke virker**, og siger, hvorfor
  den ikke kan fortælle dig, hvad der er omkring dig: for eksempel fordi den ikke har lov til at
  bruge din placering, eller fordi placering er slået fra på telefonen. Advarslen læses op af din
  skærmlæser eller siges af Soundscape, hvis du ikke bruger en. På iPhone advarer den dig også, hvis
  lydbeskederne stopper, når du låser telefonen.
* **En ny skærm, *Fejlfinding*, i hovedmenuen** viser, om Soundscape har de tilladelser og
  telefonindstillinger, den har brug for; tryk på et punkt, der ikke er i orden, for at rette det.
  Skærmen viser også, hvor præcis din placering er, afspiller en testbesked, så du kan tjekke lyden,
  og indeholder *Kontakt support*. *Gendan standardindstillinger* findes nu her i stedet for i
  *Indstillinger*.
* **Når du går, siger Soundscape, hvilken vej du bevæger dig ad vejen foran dig**, for eksempel
  *Forude Moor Road, på vej nord*.
* **Steder beskrives mere præcist.** En pub beskrives ikke længere som *Spiritusbutik* og en
  ladestation ikke som *Tankstation*. Mange flere slags steder beskrives, såsom escape rooms og
  pakkebokse, og låger, stenter og bomme har tydeligere navne.
* **Gårde nævnes.** På mindre veje fortæller Soundscape dig om gårde med et navn, når du passerer
  dem i et køretøj. En gård uden navn kaldes nu *Gård*, både når du går, og i *Omkring mig* og
  *Foran mig*.
* **En ny indstilling, *Tilstand for retninger***, der erstatter *Tilstand for relative retninger*.
  Standardindstillingen, *Verdenshjørner*, virker som før: *Omkring mig*, *Foran mig* og *Mærker i
  nærheden* angiver verdenshjørner, og de automatiske meddelelser bruger venstre, højre og ligeud.
  Vælger du *Urskive*, *Grader* eller *Venstre/Højre*, gælder det nu også for *Omkring mig*, *Foran
  mig* og *Mærker i nærheden* og ikke kun for de automatiske meddelelser. Den retning, du bevæger
  dig i, angives altid som et verdenshjørne.
* **Tre lyde fra den oprindelige Soundscape-app er tilbage**: en lyd, når Soundscape starter eller
  vågner, en lyd, når du slår lyden fra på lydfyret, og en lyd, før Soundscape fortæller dig,
  hvilken vej der ligger foran dig, eller hvilken vej du kører ad.
* ***Min placering* siger et husnummer eller et sted i nærheden fra dets retning**, i stedet for fra
  der, hvor du står, så du kan høre, hvilken side det ligger på.
* ***Min placering* svarer hurtigere**, når internetforbindelsen er langsom, og telefonen allerede
  kender adressen.
* **Rettelser til lydfyret.** Et lydfyr, der var blevet tavst, kommer tilbage, når du slår lyden til
  igen, eller efter et telefonopkald eller et skift af hovedtelefoner. Et nyt lydfyr eller en ny
  rute starter altid med lyd, også selvom du havde slået lyden fra på det forrige. Hurtige tryk på
  næste eller forrige under en rute får ikke længere det forkerte lydfyr til at spille, og *Stop
  lydfyr* fra en genvej eller en stemmeassistent fjerner nu også lydfyret fra startskærmen.
* **På Android bliver lydbeskeder ikke længere afbrudt**, når en travl telefon er langsom til at
  danne talen. Det kunne også betyde, at den næste lydbesked ikke blev læst op.
* **På Android går en lydbesked ikke længere tabt**, når telefonen netop har lukket sin talemaskine
  for at frigøre hukommelse og hurtigt kan starte den igen.
* **På Android stopper lydbeskederne ikke længere i flere minutter**, når telefonens talemaskine
  ikke begynder at tale.
* På Android er der rettet et nedbrud, som kunne ske, når hovedtelefoner eller en anden lydenhed
  blev afbrudt.
* På iPhone går appen ikke længere ned, når du åbner *Indstillinger*, efter at du har ændret nogle
  af kontakterne der.
* ***Mærke oprettet* og *Rute er oprettet* siges igen**, når du gemmer et mærke eller en rute.
* **Når du søger efter en adresse, vises det nærmeste resultat først**, hvis flere byer har den
  samme adresse.
* **Stednavne.** Et sted kaldes ved sit navn på dit sprog, derefter ved sit engelske navn, hvis dit
  sprog skrives med latinske bogstaver, og ellers ved sit lokale navn. Computergenererede stavemåder
  med latinske bogstaver bruges ikke længere.
* **Offline-kort kan deles med andre**, som kan installere dem uden at downloade noget. Se [Deling
  af offline-kort](#sharing-offline-maps) for at læse, hvornår det er nyttigt, og hvordan du gør.
* **Detaljerne om et offline-kort viser, hvornår det blev oprettet**, så du kan sammenligne kortet
  på din telefon med det nyeste.
* **Offline-kort fortæller, hvad de dækker**: en by og dens omegn, en hel delstat eller provins
  eller et helt land. Nogle, for eksempel Quebec og New York, har samme navn som en by i dem.
* **Lydbeskeder og stednavne er tydeligere på de fleste sprog**, med mange rettelser af grammatik og
  formuleringer. De fleste er lavet med AI og er ikke kontrolleret af en modersmålstaler, så fortæl
  os via *Kontakt support*, hvis noget lyder forkert.

### Deling af offline-kort {#sharing-offline-maps}

Med et offline-kort virker Soundscape uden internetforbindelse. Hidtil skulle alle downloade deres
eget. Nu kan én person downloade et kort og give det videre, og det er nyttigt, når:

* nogen ikke kan downloade kort, fordi deres forbindelse er langsom eller ustabil, eller fordi de
  ikke kan nå vores server
* mobildata er dyre eller begrænsede: et kort kan sendes direkte til en telefon i nærheden uden at
  bruge data
* en gruppe skal til det samme sted, og kun én af dem behøver at downloade kortet.

Du kan give et downloadet kort videre til en anden ved at åbne *Offline-kort*, vælge kortet og
derefter vælge *Del offline-kort*. Kortfiler er ofte for store til e-mail, men kan sendes i mange
beskedapps eller direkte til en telefon i nærheden. På Android-telefoner gemmer *Gem en kopi* filen
der, hvor du vælger, for eksempel på et USB-drev.

Brug Quick Share på Android eller AirDrop på iPhone til at sende et kort til en telefon i nærheden.
På iPhone kan du også gemme kortet i appen Arkiver via delingsmulighederne.

Hvis du ikke kan downloade et offline-kort, kan en, der kan, sende dig kortfilen, for eksempel i en
beskedapp. Du installerer det ved at åbne *Offline-kort*, vælge *Importér offline-kort fra fil* og
vælge filen.

Du kan også åbne filen med Soundscape direkte fra den app, du modtog den i. Kort kan deles mellem
Android og iPhone, men begge personer skal have denne version af Soundscape eller en nyere.

## Ændringer mellem 2.0.95 og 2.0.120

Vi har rettet flere problemer, som er blevet rapporteret siden 2.0.95, og lydbeskederne er mere
pålidelige og adresserne mere præcise:

* Lydbeskeder, mens du går, starter hurtigere, når du står af bussen eller ud af bilen, og
  Soundscape opdager hurtigere, når dit tog er kørt fra stationen.
* Lydbeskeder om vejkryds er tydeligere og mere præcise, også når du går på et fortov, der er
  kortlagt separat fra vejen. To vejkryds få meter fra hinanden, der fører til samme sted, bliver nu
  kun nævnt én gang.
* Soundscape fortæller dig, når en vej ender ved en port, du ikke kan komme igennem.
* Stier omkring stationer beskrives bedre, for eksempel *Sti til Perron*, og fælles stier for gående
  og cyklister, såsom trækstier langs kanaler, bliver nævnt, når du kommer ind på dem, i stedet for
  at blive behandlet som en vejs fortov.
* *Min placering* forbliver ikke længere tavs ved en dårlig netværksforbindelse.
* Et problem med at downloade offlinekort er rettet.
* Vejene ved et kryds beskrives altid i rækkefølge fra venstre mod højre.
* Husnumre findes mere pålideligt, når adressen staver gaden anderledes end kortet, for eksempel med
  eller uden accenter eller i forkortet form.
* Floder, der er kortlagt som et vandområde, nævnes ved flodens navn.
* Litauisk er kommet til, og mange oversættelser beskriver nu en unavngiven jernbane- eller
  sporvognslinje korrekt i stedet for at nævne toget eller sporvognen.

Nogle ting fungerer lidt anderledes. Soundscape kan nu bruge din telefons skridttæller til at
registrere, hvornår du går, så den hurtigere opdager, at du er steget ud af et køretøj eller er
stoppet; du bliver bedt om en ny tilladelse, *Fysisk aktivitet* (*Motion & fitness* på iPhone), når
du åbner denne version første gang. Stemmerne er nu grupperet efter sprog, et tryk på en stemme
afspiller en prøve, og vælger du *Automatisk*, bruges standardstemmen for dit sprog. Menupunktet
*Del optagelse af rejse* er fjernet: når *Aktivér optagelse af rejser* er slået til, spørger
*Kontakt support*, om din optagede rejse skal med, og optagelsen dækker nu altid den seneste time.
Du kan igen vælge appens sprog under *Indstillinger*. På iPhone beder opsætningen nu straks om
adgang til placering og om den nye tilladelse og forklarer, hvordan du giver adgang til placering
*Altid*, som Soundscape skal bruge for at blive ved med at virke i lommen.

## Nyt i 2.0

* **Meldinger under rejser med bil, bus eller tog.** Soundscape registrerer, at du bevæger dig med
  fart, og beskriver din rejse i stedet for dine umiddelbare omgivelser.
* **Besked når du krydser vand og jernbaner.** Floder, kanaler, fjorde og jernbanestrækninger
  meldes, når du krydser dem — både til fods og undervejs.
* **Vælg, hvor meget Soundscape siger.** Den nye indstilling *Detaljeniveau for lydbeskeder* gør
  Soundscape mere stille på travle steder, og med *Steder der skal annonceres* vælger du, hvilke slags
  steder du hører om. Du kan ændre detaljeniveauet med knapperne på dine høretelefoner, mens du går.
* **Hør, hvor langt der er til næste vejkryds.** Vejkryds annonceres i en ensartet afstand, når du
  nærmer dig, og lydbeskeden siger nu, hvor langt der er til kantstenen.
* **Søg efter en slags sted eller efter koordinater.** Søg efter "apotek" eller "busstoppested" for
  at finde de nærmeste, uanset hvad de hedder, eller indsæt koordinater, et kortlink eller en Plus
  Code.
* **Separate knapper til Mærker og Ruter.** Skærmen *Mærker og ruter* og dens to faner er delt op i
  en *Mærker*-skærm og en *Ruter*-skærm, hver med sin egen knap på startskærmen. Skærmen Mærker har
  en *Ny*-knap til at gemme din aktuelle placering eller et sted i nærheden.
* **Åbn et sted i en anden kortapp**, fx Google Maps, fra oplysningerne om placeringen eller fra
  listerne.
* **Mere fra lydfyret på startskærmen.** Det viser nu afstand og retning og har skærmlæserhandlinger,
  så du kan få en lydbesked om lydfyret, høre mere om det eller gemme det som mærke.
* **Bedre adresser og stednavne.** Steder uden egen adresse får nu den gade og det område, de ligger
  i, husnumre knyttes til den rigtige side af gaden, og busstoppesteder i Storbritannien bruger deres
  officielle navne.
* **Enogtyve nye sprog**, så der nu er 47 i alt. Også dette dokumentationswebsted er oversat.
* **Væk, når jeg forlader stedet.** Når du sætter Soundscape i dvale, kan den nye knap *Væk, når jeg
  forlader stedet* i stedet sætte den i slumretilstand, så den vågner af sig selv, når du går.
* **Kortere, mere naturlige afstande**, med større enheder når du bevæger dig hurtigt.
* **En hurtigere vej ud.** *Afslut Soundscape* ligger nu øverst i hovedmenuen.
* **Forbedringer af offlinekort**, herunder opdatering af et allerede hentet kort og et kort over de
  tilgængelige regioner på dette websted.
* **Meget tilgængelighedsarbejde** med TalkBack, især omkring introduktionsskærmene.
* **Særdeles mange rettelser af nedbrud og stabilitet.**

Stemmestyringen er **fjernet** i 2.0. Se [Fjernede funktioner](#things-that-have-been-removed)
nedenfor for, hvad du kan gøre i stedet.

---

## Mere udførligt

### At rejse med bil, bus eller tog

Dette er den største nyhed for eksisterende brugere. Tidligere havde Soundscape meget lidt at sige,
så snart du satte dig ind i et køretøj: den blev ved med at beskrive dine umiddelbare omgivelser,
hvilket ved fart betød en strøm af ting, du for længst var kørt forbi.

Soundscape bemærker nu, at du bevæger dig hurtigere end gangtempo, og ændrer det, den fortæller dig.
Der er intet at slå til, og alt vender af sig selv tilbage til det normale, så snart du sætter farten
ned eller stiger ud og går.

Undervejs hører du:

* **Hvor du er**, med jævne mellemrum — vejen, du kører på, og din retning, for eksempel »Kører mod
  nord ad M8«. Veje med et nummer meldes med deres nummer, og Soundscape gentager ikke den samme vej,
  hver gang gadenavnet skifter. En vej nævnes først, når du har fulgt den et lille stykke, så en række sving gennem et boligkvarter ikke giver en lydbesked ved hvert hjørne.
* **Byer og landsbyer**, du kører imod, med afstanden, samt dem, du kører væk fra eller blot passerer.
* **Motorvejskryds og frakørsler**, når du når dem. Kun dem på den side af motorvejen, du kører på – ikke på en vej, du passerer tæt på.
* **Store landemærker**, du passerer, såsom parker, hospitaler, stadioner og indkøbscentre.
* **Bus-, sporvogns- og togstoppesteder**, du passerer. Soundscape nævner kun stoppesteder i din side
  af vejen, da dem på den modsatte side betjener den modsatte retning.
* **Floder, kanaler og jernbaner, du krydser.**
* **Tunneler**, hvilket først og fremmest forklarer, hvorfor Soundscape er ved at blive tavs — der er
  intet GPS-signal derinde.

I et **tog** regner Soundscape ud, at du er på en jernbane og ikke en vej, og fortæller dig, hvilke
byer du passerer, og hvor langt du er kommet siden sidste station. Det er sværere, end det lyder, for
motorveje og jernbaner ligger ofte side om side i kilometervis, så en god del af arbejdet i denne
udgivelse gik med ikke at forveksle det ene med det andet.

De almindelige meldinger for gående — butikker i nærheden, fodgængerovergange og så videre — holdes
bevidst tilbage, mens du rejser, og afstandene, hvorpå ting meldes, er strakt betydeligt, så du hører
om noget, før du er kørt forbi det.

### Vejkryds

Det mest almindelige spørgsmål om lydbeskeder ved vejkryds var, hvor langt væk krydset egentlig er.
Nu siger Soundscape det: "Vejkryds 30 meter væk". Afstanden måles til kantstenen på den gade, du skal
til at krydse, og ikke til midten af krydset, for det er der, du faktisk stopper.

Lydbeskeden kommer også på et mere ensartet tidspunkt. Før kunne den komme 45 meter eller 10 meter
før, uden noget der skilte de to ad. Nu venter den, til krydset er omkring 30 meter væk, så afstanden
betyder nogenlunde det samme hver gang.

### At krydse vand og jernbaner

Soundscape fortæller dig nu, når du krydser en flod, en kanal, en fjord, en bugt eller en
jernbanestrækning. Det virker både til fods og undervejs og dækker både at gå under og over, så både
en gangbro og en underføring beskrives.

### Vælg, hvor meget Soundscape siger

Det, vi oftest hører om Soundscape, er, at den siger for meget på travle steder som en bymidte.
Afsnittet *Administrer lydbeskeder* i *Indstillinger* har nu tre indstillinger i stedet for den
gamle liste med kontakter:

* **Detaljeniveau for lydbeskeder** er Lydløs, Essentiel, Forenklet eller Detaljeret. *Detaljeret* er
  det, Soundscape altid har gjort, og det er udgangspunktet. *Forenklet* udelader mindre stier og
  servicevej og gentager sig sjældnere. *Essentiel* annoncerer kun gader, vejkryds og landemærker.
  *Lydløs* giver slet ingen automatiske lydbeskeder, mens lydfyr, ruter og knapperne på startskærmen
  fortsat virker. Indstillingen erstatter den gamle kontakt *Tillad lydbeskeder*, og hvis du havde
  slået den fra, står detaljeniveauet nu på Lydløs. Niveauerne gælder også, når du rejser: *Forenklet* beskriver vejen, du er på, sjældnere, og *Essentiel* nævner kun hovedveje og nummererede veje og udelader busstoppesteder.
* **Gader og vejkryds** slår lydbeskeder om vejkryds og om den gade, du er på, til eller fra.
* **Steder der skal annonceres** er en liste, du kan sætte flueben i: Alt, Landemærker, Offentlig
  transport, Mad og drikke, Dagligvarer og nærbutikker, Banker og hæveautomater eller Ingen steder.
  Vælg så mange, du vil, fx landemærker og busstoppesteder. Dine mærker annonceres altid.

Det rette detaljeniveau skifter, mens du går, så du behøver ikke gå ind i Indstillinger for at ændre
det. Når du trykker på *Forrige* på dine høretelefoner, sænkes detaljeniveauet ét trin ad gangen, fra
Detaljeret over Forenklet og Essentiel til Lydløs og så rundt til Detaljeret igen. Det nye niveau
siges hver gang. Det virker i begge tilstande for medieknapperne, og det betyder, at knapperne på
høretelefonerne er ændret en smule:

* I *Originaltilstand* annoncerer *Næste* nu *Omkring mig*, når der ikke afspilles en rute, og *Min
  placering* ligger ikke længere på knapperne. Mens en rute afspilles, flytter *Næste* og *Forrige*
  stadig mellem vejpunkterne.
* I tilstanden *Lydmenu* går *Forrige* ikke længere baglæns gennem menuen. *Næste* går stadig
  gennem den, og *Afspil/Pause* vælger stadig. Mærker og ruter står nu i navneorden i menuen, og når
  du har startet et, går menuen tilbage til toppen i stedet for at efterlade dig dybt nede i listen.

### Søgning

Søgelinjen forstår nu mere end stednavne:

* **Slags steder.** Søg efter "apotek", "toilet", "hæveautomat" og så videre på dit eget sprog, og
  Soundscape viser de nærmeste steder af den slags, uanset hvad de hedder. Steder uden navn, som de
  fleste toiletter og bænke, vises som det, de er, med deres adresse.
* **Koordinater, kortlinks og Plus Codes.** Indsæt et talpar, grader og minutter, et link fra Google
  Maps, Apple Kort eller OpenStreetMap eller en Plus Code, og Soundscape giver dig præcis det sted.
  Et talpar alene kan læses begge veje, så hvor begge giver mening, får du begge tilbudt, det nærmeste
  først.
* **Søgning offline.** Søgningen kigger nu altid i dine downloadede kort ud over online, så den finder
  langt flere steder uden navn. Hvis du søger uden internetforbindelse og ikke har et offlinekort over
  det sted, du er, siger Soundscape det i stedet for bare ikke at finde noget.

### Åbn et sted i en anden app

Oplysninger om placering har en ny knap, **Åbn i kortapp**, som viser kort- og navigationsapps på din
telefon. Sæt flueben i *Brug altid denne app*, så hedder knappen fx *Åbn i Google Maps* og åbner den
med det samme; et langt tryk henter listen frem igen. Listerne *Steder i nærheden* og *Mærker* har
også skærmlæserhandlingerne *Åbn i …* og *Del*.

### Mærker og ruter

Mærker og ruter delte tidligere én skærm, *Mærker og ruter*, med en fane til hver, og det var let at
miste overblikket over, hvilken fane man var på. Nu er de to separate skærme, hver med sin egen knap
på startskærmen: *Mærker* og *Ruter*, lige under *Steder i nærheden*.

Hver skærm har en *Ny*-knap øverst til højre. På skærmen Ruter opretter den en rute som hidtil. På
skærmen Mærker er den ny: den viser *Aktuel placering* og kategorierne fra *Steder i nærheden*, så
du kan gemme et mærke uden først at gå tilbage til startskærmen for at finde stedet. Skærmlæsere
annoncerer knapperne som *Nyt mærke* og *Ny rute*.

### Lydfyret og mærker

* Lydfyret på startskærmen viser nu sin **afstand og retning**, og en skærmlæser læser det fx som
  "Lydfyr ved Milngavie Library, 390 meter, sydøst". Ruter viser på samme måde afstanden til det
  aktuelle vejpunkt.
* Lydfyret har tre **skærmlæserhandlinger**: *Lydbesked om lydfyr* siger, hvor det er, *Flere
  oplysninger* tilføjer adressen, og *Føj til mærker* gemmer det.
* Du kan igen **flytte et mærke** ved at trække i kortet fra skærmen *Rediger mærke*.

### Bedre adresser og stednavne

Der er lagt meget arbejde i, at Soundscape beskriver steder, som et menneske ville gøre:

* Steder uden egen adresse beskrives nu ud fra den gade og det område, de ligger i, i stedet for at
  forblive vage.
* Husnumre knyttes til den rigtige side af gaden. Tidligere kunne en adresse blive meldt fra det
  modsatte fortov.
* Et steds adresse gentager ikke længere stedets eget navn.
* Busstoppesteder i Storbritannien bruger deres officielle navne fra den kollektive trafik, som regel
  dem, der står på køreplanen og på skiltet ved stoppestedet.
* Unavngivne stier langs en flod eller kanal opkaldes nu efter det vand, de følger.
* Stier og veje uden navn beskrives mere fornuftigt, og de ord, der bruges om dem, er ordentligt
  oversat i stedet for at optræde på engelsk.

### Sprog

Enogtyve nye sprog er kommet til i 2.0: arabisk, bengali, bulgarsk, catalansk, kroatisk, tjekkisk,
hausa, ungarsk, indonesisk, koreansk, litauisk, marathi, serbisk, slovakisk, slovensk, swahili, tamil, telugu,
thai, urdu og vietnamesisk. Disse sprog er alle i alfa-stadiet, og vi vil meget gerne have
tilbagemeldinger om, hvor præcise de er. I alt er Soundscape nu tilgængelig på 47 sprog, og dette
dokumentationswebsted er også oversat.

Egyptisk arabisk er lagt sammen med arabisk, og luganda er trukket tilbage, da ingen af dem havde
nok oversat tekst til at være nyttige.

Oversættelser er fælles arbejde, og vi tager gerne imod din hjælp eller dine rettelser, hvor noget
læses dårligt. Enhver tekst kan forbedres på
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Dvaletilstand

Dvaletilstand har fået en ny knap, ***Væk, når jeg forlader stedet***. Når du vælger den, går
Soundscape i slumretilstand: den er stille, indtil du forlader området, og vågner så af sig selv.
Det er nyttigt, når du ankommer et sted og vil have ro, indtil du tager af sted igen.

### Afstande og tale

Talte afstande er blevet kortere og mere naturlige, og Soundscape skifter nu til større enheder, når
du bevæger dig hurtigt — miles eller kilometer i stedet for en lang optælling i fod eller meter.
Hvert sprog bestemmer selv, hvordan en brøkdelsafstand udtales, hvilket tidligere var presset ind i
et engelsk formet mønster.

### Offlinekort

Offlinekort kom med 1.0 og er løbende blevet forbedret:

* Et hentet kort kan nu opdateres på stedet, når en nyere version er tilgængelig, fra
  detaljeskærmen for kortudsnittet.
* Kort, der ikke kan bruges — for eksempel en beskadiget hentning — markeres nu tydeligt i stedet for
  at fejle i stilhed.
* Hentninger er mere pålidelige, og skærmen viser, hvad der sker, mens listen over tilgængelige kort
  hentes, i stedet for en indlæsningsindikator på hele skærmen.
* En færdig hentning vises først som færdig, når den reelt er klar til brug.
* Der findes et [kort over de tilgængelige regioner]({{ "/users/help-offline-map-extracts.html" | relative_url }})
  på dette websted.

### Tilgængelighed

Der er lagt meget stort arbejde i skærmlæseres adfærd, især i introduktionsskærmene, hvor fokus
tidligere sprang det forkerte sted hen. Andre forbedringer omfatter bedre oplæsning af filstørrelser
og decimaltal, korrekte hjælpetekster af typen »dobbelttryk for at ...« på sprog, der placerer
udsagnsordet sidst, og fornuftige hjælpetekster, hvor der slet ingen var.

### Menuer og navigation

* **Afslut Soundscape** er nu det første punkt i hovedmenuen i stedet for at ligge længere nede.
* Hovedmenuen viser ikke længere en stribe af skærmen i den ene side, hvilket gav skærmlæserbrugere
  et forvirrende ekstra område at trykke på.
* Systemets tilbage-bevægelse springer ikke længere et niveau over, når du gennemser kategorier under
  Steder i nærheden.
* *Lydvejledningen* har fået et nyt navn: **Guidet tutorial**.
* Indstillingerne er ryddet op, og *Gendan standardindstillinger* rydder nu alt korrekt.

### Stabilitet

2.0 indeholder en lang liste af rettede nedbrud og fastfrysninger, blandt andet at appen frøs på
startskærmen, fastfrysninger ved nulstilling af indstillinger, nedbrud ved et beskadiget hentet kort,
nedbrud ved åbning af rutedetaljer fra startskærmen, nedbrud ved sprogskift samt flere problemer, der
blev indberettet automatisk via Play Butik. Adfærden omkring batteri og opstart er også gjort mere
robust på telefoner, der aggressivt lukker baggrundsapps.

### Fjernede funktioner
{: #things-that-have-been-removed }

* **Stemmestyringen** er fjernet. Den fungerede aldrig pålideligt nok til at beholde, og
  medieknapperne på hovedtelefoner dækker stort set det samme — se
  [Hjælp til brug af medieknapper]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape er også klar til stemmekommandoer via Gemini på Android 16 og nyere, men de virker først,
  når Google frigiver understøttelsen i Gemini.

## Sådan fortæller du os om problemer

Er der noget galt, hører vi gerne om det. Skriv til Help Desk på
<{{ site.support_email }}>, eller spørg på Slack, hvis du er STA-medlem.

Var en melding forkert eller udeblev den, hjælper en optagelse af din tur os enormt — vi kan afspille
den igen og se præcis, hvad Soundscape arbejdede ud fra. Vejledning findes under
[Levering af en positionsoptagelse til fejlfinding]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## En bemærkning om iPhone

Alt ovenstående handler om Android-appen, men det er værd at vide, hvor resten af arbejdet i denne
udgivelse er gået hen. Soundscape kører nu også på iPhone, og begge apps bygges ud fra den samme
fælles kode — de samme skærme, de samme formuleringer og de samme meldinger. En ny funktion som
rejsemeldingerne ovenfor kommer derfor til begge på én gang i stedet for at blive skrevet to gange.
Det fælles fundament er grunden til, at 2.0 tog så lang tid, og det er også det, der skulle få
fremtidige udgivelser til at komme hurtigere på begge platforme. iPhone-appen er nu i offentlig beta
via Apples TestFlight-app, og alle kan være med: installer TestFlight fra App Store, og åbn
<https://testflight.apple.com/join/XFb7C5JN> på din iPhone.
