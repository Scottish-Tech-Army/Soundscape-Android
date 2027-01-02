---
title: Versjonsmerknader
layout: page
nav_order: 5
has_toc: false
lang: nb
permalink: /release-notes.html
machine-translated: true
---

# Versjonsmerknader

Soundscape 2.0 er en stor utgivelse og er nå i produksjon på Android.
Den viktigste endringen er at
Soundscape nå har noe nyttig å si når du reiser med bil, buss eller tog, og ikke lenger bare når du
går. I tillegg kommer mye mindre arbeid med hvordan steder beskrives, tjueen nye språk og en lang liste
med feilrettinger.

Merknader for eldre versjoner finnes på siden
[Versjonsmerknader for 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Endringer i 2.0.136

Dette er endringene siden forrige produksjonsversjon, 2.0.120.

* **Soundscape advarer deg når du åpner appen hvis posisjonen ikke fungerer**, og sier hvorfor den
  ikke kan fortelle deg hva som er rundt deg: for eksempel fordi den ikke har lov til å bruke
  posisjonen din, eller fordi posisjon er slått av på telefonen. Advarselen leses opp av
  skjermleseren din, eller sies av Soundscape hvis du ikke bruker en. På iPhone advarer den deg også
  hvis meldingene stopper når du låser telefonen.
* **En ny skjerm, *Feilsøking*, i hovedmenyen** viser om Soundscape har tillatelsene og
  telefoninnstillingene den trenger; trykk på et punkt som ikke er i orden for å rette det. Skjermen
  viser også hvor nøyaktig posisjonen din er, spiller av en testmelding så du kan sjekke lyden, og
  inneholder *Kontakt brukerstøtte*. *Tilbakestill innstillingene til standard* ligger nå her i
  stedet for i *Innstillinger*.
* **Når du går, sier Soundscape hvilken retning du følger veien foran deg**, for eksempel *Foran deg
  Moor Road, går mot nord*.
* **Steder beskrives mer nøyaktig.** En pub beskrives ikke lenger som *Alkoholbutikk*, og en
  ladestasjon ikke som *Bensinstasjon*. Mange flere typer steder beskrives, for eksempel escape
  rooms og pakkebokser, og porter, gjerdeklyvere og bommer har tydeligere navn.
* **Gårder nevnes.** På mindre veier forteller Soundscape deg om gårder med navn når du passerer dem
  i et kjøretøy. En gård uten navn kalles nå *Gård*, både når du går og i *Rundt meg* og *Foran
  meg*.
* **En ny innstilling, *Modus for retninger***, som erstatter *Modus for relative retninger*.
  Standardvalget, *Himmelretninger*, virker som før: *Rundt meg*, *Foran meg* og *Markører i
  nærheten* oppgir himmelretninger, og de automatiske opplesningene bruker venstre, høyre og rett
  frem. Velger du *Klokke*, *Grader* eller *Venstre/Høyre*, gjelder det nå også for *Rundt meg*,
  *Foran meg* og *Markører i nærheten*, ikke bare for de automatiske opplesningene. Retningen du
  beveger deg i, oppgis alltid som en himmelretning.
* **Tre lyder fra den opprinnelige Soundscape-appen er tilbake**: en lyd når Soundscape starter
  eller våkner, en lyd når du demper lydsignalet, og en lyd før Soundscape forteller deg hvilken vei
  som ligger foran deg, eller hvilken vei du reiser langs.
* ***Min posisjon* sier et husnummer eller et sted i nærheten fra retningen det ligger i**, i stedet
  for fra der du står, slik at du hører hvilken side det er på.
* ***Min posisjon* svarer raskere** når internettforbindelsen er treg og telefonen allerede kjenner
  adressen.
* **Rettelser for lydsignalet.** Et lydsignal som hadde blitt stille, kommer tilbake når du slår på
  lyden igjen, eller etter en telefonsamtale eller et bytte av hodetelefoner. Et nytt lydsignal
  eller en ny rute starter alltid med lyd, selv om du hadde dempet det forrige. Raske trykk på neste
  eller forrige under en rute fører ikke lenger til at feil lydsignal spilles, og *Stopp lydsignal*
  fra en snarvei eller en stemmeassistent fjerner nå også lydsignalet fra startskjermen.
* **På Android blir ikke meldinger lenger avbrutt** når en travel telefon bruker lang tid på å lage
  talen. Dette kunne også føre til at den neste meldingen ikke ble lest opp.
* **På Android går en melding ikke lenger tapt** når telefonen nettopp har lukket talemotoren for å
  frigjøre minne og raskt kan starte den igjen.
* **På Android stopper ikke meldingene lenger i flere minutter** når telefonens talemotor ikke
  begynner å snakke.
* På Android er det rettet et krasj som kunne oppstå når hodetelefoner eller en annen lydenhet ble
  koblet fra.
* På iPhone krasjer ikke appen lenger når du åpner *Innstillinger* etter å ha endret noen av
  bryterne der.
* ***Markør opprettet* og *Ruten er opprettet* sies igjen** når du lagrer en markør eller en rute.
* **Når du søker etter en adresse, vises det nærmeste treffet først**, hvis flere steder har samme
  adresse.
* **Stedsnavn.** Et sted kalles ved navnet sitt på ditt språk, deretter ved det engelske navnet hvis
  språket ditt skrives med latinske bokstaver, og ellers ved det lokale navnet. Datagenererte
  stavemåter med latinske bokstaver brukes ikke lenger.
* **Offlinekart kan deles med andre**, som kan installere dem uten å laste ned noe. Se [Deling av
  offlinekart](#sharing-offline-maps) for når det er nyttig, og hvordan du gjør det.
* **Detaljene for et offlinekart viser datoen det ble laget**, så du kan sammenligne kartet på
  telefonen med det nyeste.
* **Offlinekart forteller hva de dekker**: en by med omegn, en hel delstat eller provins, eller et
  helt land. Noen, som Quebec og New York, har samme navn som en by i dem.
* **Meldinger og stedsnavn er tydeligere på de fleste språk**, med mange rettelser av grammatikk og
  formuleringer. De fleste er laget med KI og er ikke kontrollert av en morsmålsbruker, så si fra
  via *Kontakt brukerstøtte* hvis noe høres feil ut.

### Deling av offlinekart {#sharing-offline-maps}

Med et offlinekart fungerer Soundscape uten internettforbindelse. Til nå har alle måttet laste ned
sitt eget. Nå kan én person laste ned et kart og gi det videre, noe som er nyttig når:

* noen ikke kan laste ned kart fordi forbindelsen er treg eller ustabil, eller fordi de ikke når
  serveren vår
* mobildata er dyrt eller begrenset: et kart kan sendes direkte til en telefon i nærheten uten å
  bruke data
* en gruppe skal til samme sted, og bare én av dem trenger å laste ned kartet.

For å gi et nedlastet kart videre til noen andre åpner du *Offline-kart*, velger kartet og velger
deretter *Del offlinekart*. Kartfiler er ofte for store for e-post, men kan sendes i mange
meldingsapper eller direkte til en telefon i nærheten. På Android-telefoner lagrer *Lagre en kopi*
filen der du velger, for eksempel på en USB-minnepinne.

For å sende et kart til en telefon i nærheten bruker du Quick Share på Android eller AirDrop på
iPhone. På iPhone kan du også lagre kartet i Filer-appen fra delingsvalgene.

Hvis du ikke kan laste ned et offlinekart, kan noen som kan, sende deg kartfilen, for eksempel i en
meldingsapp. For å installere det åpner du *Offline-kart*, velger *Importer offlinekart fra fil* og
velger filen.

Du kan også åpne filen med Soundscape rett fra appen du mottok den i. Kart kan deles mellom Android
og iPhone, men begge må ha denne versjonen av Soundscape eller nyere.

## Endringer mellom 2.0.95 og 2.0.120

Vi har rettet flere problemer som er rapportert siden 2.0.95, og meldingene er mer pålitelige og
adressene mer nøyaktige:

* Meldinger når du går, starter tidligere etter at du har gått av bussen eller ut av bilen, og
  Soundscape merker raskere at toget ditt har kjørt fra stasjonen.
* Meldinger om veikryss er tydeligere og mer nøyaktige, også når du går på et fortau som er kartlagt
  separat fra veien. To veikryss noen få meter fra hverandre som fører til samme sted, meldes nå
  bare én gang.
* Soundscape sier fra når en vei ender ved en port du ikke kommer gjennom.
* Stier rundt stasjoner beskrives bedre, for eksempel *Sti til Perrong*, og felles gang- og
  sykkelveier, som slepestier langs kanaler, meldes når du kommer inn på dem, i stedet for å bli
  behandlet som fortauet til en vei.
* *Min posisjon* er ikke lenger stille ved dårlig nettverkstilkobling.
* Et problem med nedlasting av frakoblede kart er rettet.
* Veiene i et kryss beskrives alltid i rekkefølge fra venstre mot høyre.
* Husnumre blir funnet mer pålitelig når adressen staver gaten annerledes enn kartet, for eksempel
  med eller uten aksenter eller i forkortet form.
* Elver som er kartlagt som et vannområde, omtales med elvens navn.
* Litauisk er lagt til, og mange oversettelser beskriver nå en navnløs jernbane- eller trikkelinje
  riktig i stedet for å nevne toget eller trikken.

Noen ting fungerer litt annerledes. Soundscape kan nå bruke skritttelleren på telefonen for å vite
når du går, slik at den raskere merker at du har gått ut av et kjøretøy eller har stoppet; du blir
bedt om en ny tillatelse, *Fysisk aktivitet* (*Bevegelse og aktivitet* på iPhone), første gang du
åpner denne versjonen. Stemmene er nå gruppert etter språk, et trykk på en stemme spiller av en
prøve, og velger du *Automatisk*, brukes standardstemmen for språket ditt. Menyvalget *Del
reiseregistrering* er fjernet: når *Aktiver registrering av reiser* er slått på, spør *Kontakt
brukerstøtte* om den registrerte reisen din skal tas med, og registreringen dekker nå alltid den
siste timen. Du kan igjen velge språket i appen under *Innstillinger*. På iPhone spør oppsettet nå
med en gang om posisjonstilgang og den nye tillatelsen, og forklarer hvordan du gir posisjonstilgang
*Alltid*, som Soundscape trenger for å fortsette å virke i lommen.

## Nytt i 2.0

* **Meldinger under reiser med bil, buss eller tog.** Soundscape merker når du beveger deg i fart og
  beskriver reisen din i stedet for de nære omgivelsene.
* **Beskjed når du krysser vann og jernbaner.** Elver, kanaler, fjorder og jernbanelinjer kunngjøres
  når du krysser dem, både til fots og underveis.
* **Velg hvor mye Soundscape sier.** Den nye innstillingen *Detaljnivå for meldinger* gjør
  Soundscape roligere på travle steder, og med *Steder som skal leses opp* velger du hvilke typer
  steder du hører om. Du kan endre detaljnivået med knappene på hodetelefonene mens du går.
* **Hør hvor langt det er til neste veikryss.** Veikryss leses opp på en jevn avstand når du nærmer
  deg, og meldingen sier nå hvor langt det er til fortauskanten.
* **Søk etter en type sted, eller etter koordinater.** Søk etter «apotek» eller «bussholdeplass» for
  å finne de nærmeste, uansett hva de heter, eller lim inn koordinater, en kartlenke eller en Plus
  Code.
* **Egne knapper for Markører og Ruter.** Skjermen *Markører og ruter* med sine to faner er delt i
  en *Markører*-skjerm og en *Ruter*-skjerm, hver med sin egen knapp på startskjermen. Skjermen
  Markører har en *Ny*-knapp for å lagre din nåværende posisjon eller et sted i nærheten.
* **Åpne et sted i en annen kartapp**, for eksempel Google Maps, fra posisjonsinformasjonen eller fra
  listene.
* **Mer fra lydsignalet på startskjermen.** Det viser nå avstand og retning, og har
  skjermleserhandlinger for å lese opp lydsignalet, høre mer om det eller lagre det som markør.
* **Bedre adresser og stedsnavn.** Steder uten egen adresse får nå gaten og området de ligger i,
  husnumre knyttes til riktig side av gaten, og bussholdeplasser i Storbritannia bruker de offisielle
  navnene sine.
* **Tjueen nye språk**, slik at det nå er 47 til sammen. Også dette dokumentasjonsnettstedet er
  oversatt.
* **Vekk meg når jeg forlater stedet.** Når du setter Soundscape i dvalemodus, setter den nye
  knappen *Vekk meg når jeg forlater stedet* den i stedet i pausemodus, og den våkner av seg selv
  når du drar.
* **Kortere, mer naturlige avstander**, med større enheter når du beveger deg raskt.
* **En raskere vei ut.** *Avslutt Soundscape* ligger nå øverst i hovedmenyen.
* **Forbedringer av frakoblede kart**, blant annet oppdatering av et allerede nedlastet kart og et
  kart over tilgjengelige regioner på dette nettstedet.
* **Mye tilgjengelighetsarbeid** med TalkBack, særlig rundt introduksjonsskjermene.
* **Svært mange rettinger av krasj og stabilitet.**

Talestyringen er **fjernet** i 2.0. Se [Fjernede funksjoner](#things-that-have-been-removed)
nedenfor for hva du kan gjøre i stedet.

---

## Mer utfyllende

### Å reise med bil, buss eller tog

Dette er den største nyheten for eksisterende brukere. Tidligere hadde Soundscape svært lite å si så
snart du satte deg inn i et kjøretøy: den fortsatte å beskrive de nære omgivelsene, noe som i fart
betydde en strøm av ting du for lengst hadde passert.

Soundscape merker nå at du beveger deg raskere enn gangfart og endrer det den forteller deg. Det er
ingenting å slå på, og alt går tilbake til det normale av seg selv så snart du senker farten eller
går av og går videre til fots.

Underveis hører du:

* **Hvor du er**, med jevne mellomrom — veien du kjører på og retningen din, for eksempel «Kjører
  nordover langs M8». Veier med nummer kunngjøres med nummeret sitt, og Soundscape gjentar ikke den
  samme veien hver gang gatenavnet skifter. En vei nevnes først når du har fulgt den et lite stykke, så en rekke svinger gjennom et boligfelt ikke gir en melding i hvert hjørne.
* **Byer og tettsteder** du kjører mot, med avstanden, samt de du kjører fra eller bare passerer.
* **Motorveikryss og avkjørsler** når du når dem. Bare de på den siden av motorveien du kjører på – ikke på en vei du passerer i nærheten.
* **Store landemerker** du passerer, som parker, sykehus, stadioner og kjøpesentre.
* **Buss-, trikke- og togholdeplasser** du passerer. Soundscape nevner bare holdeplassene på din side
  av veien, siden de på motsatt side betjener motsatt retning.
* **Elver, kanaler og jernbaner du krysser.**
* **Tunneler**, noe som først og fremst forklarer hvorfor Soundscape er i ferd med å bli stille — det
  er ikke GPS-signal der inne.

På et **tog** finner Soundscape ut at du er på en jernbane og ikke en vei, og forteller deg hvilke
steder du passerer og hvor langt du har kommet siden forrige stasjon. Det er vanskeligere enn det
høres ut, for motorveier og jernbanelinjer bygges ofte ved siden av hverandre i mil etter mil, så en
god del av arbeidet i denne utgivelsen gikk med til å ikke forveksle det ene med det andre.

De vanlige meldingene for gående — butikker i nærheten, fotgjengeroverganger og så videre — holdes
bevisst tilbake mens du reiser, og avstandene ting kunngjøres på er strukket betydelig, slik at du
får vite om noe før du allerede har passert det.

### Veikryss

Det vanligste spørsmålet om meldinger ved veikryss var hvor langt unna krysset egentlig er. Nå sier
Soundscape det: «Veikryss 30 meter unna». Avstanden måles til fortauskanten på gaten du skal krysse,
og ikke til midten av krysset, for det er der du faktisk stopper.

Meldingen kommer også på et jevnere sted. Før kunne den komme 45 meter eller 10 meter før, uten noe
som skilte dem fra hverandre. Nå venter den til krysset er omtrent 30 meter unna, slik at avstanden
betyr omtrent det samme hver gang.

### Å krysse vann og jernbaner

Soundscape forteller deg nå når du krysser en elv, en kanal, en fjord, en bukt eller en
jernbanelinje. Det virker både til fots og underveis, og dekker både å gå under og over, slik at både
en gangbro og en undergang beskrives.

### Velg hvor mye Soundscape sier

Det vi oftest hører om Soundscape, er at den sier for mye på travle steder som et bysentrum.
Delen *Administrer meldinger* i *Innstillinger* har nå tre innstillinger i stedet for den gamle
listen med brytere:

* **Detaljnivå for meldinger** er Lydløs, Grunnleggende, Forenklet eller Detaljert. *Detaljert* er det
  Soundscape alltid har gjort, og det er utgangspunktet. *Forenklet* hopper over mindre stier og
  tjenesteveier og gjentar seg sjeldnere. *Grunnleggende* leser bare opp gater, veikryss og landemerker.
  *Lydløs* gir ingen automatiske meldinger i det hele tatt, mens lydsignaler, ruter og knappene på
  startskjermen fortsatt virker. Den erstatter den gamle bryteren *Tillat meldinger*, og hvis du
  hadde den slått av, står detaljnivået nå på Lydløs. Nivåene gjelder også når du reiser: *Forenklet* nevner veien du er på sjeldnere, og *Grunnleggende* nevner bare hovedveier og nummererte veier og utelater busstopp.
* **Gater og veikryss** slår meldinger om veikryss og om gaten du er på, av eller på.
* **Steder som skal leses opp** er en liste du kan krysse av i: Alt, Landemerker, Offentlig
  transport, Mat og drikke, Dagligvarer og nærbutikker, Banker og minibanker eller Ingen steder. Kryss
  av så mange du vil, for eksempel landemerker og bussholdeplasser. Markørene dine leses alltid opp.

Hvilket detaljnivå som passer, endrer seg mens du går, så du trenger ikke gå inn i Innstillinger for
å endre det. Når du trykker på *Forrige* på hodetelefonene, senkes detaljnivået ett trinn om gangen,
fra Detaljert via Forenklet og Grunnleggende til Lydløs, og så rundt til Detaljert igjen. Det nye nivået
leses opp hver gang. Dette virker i begge modusene for medieknappene, og derfor har knappene på
hodetelefonene endret seg litt:

* I *Originalmodus* leser *Neste* nå opp *Rundt meg* når ingen rute spilles, og *Min posisjon* er
  ikke lenger på knappene. Mens en rute spilles, flytter *Neste* og *Forrige* fortsatt mellom
  veipunktene.
* I modusen *Lydmeny* går *Forrige* ikke lenger bakover i menyen. *Neste* går fortsatt gjennom den,
  og *Spill av/Stans midlertidig* velger fortsatt. Markører og ruter står nå i navnerekkefølge i
  menyen, og når du har startet en, går menyen tilbake til toppen i stedet for å la deg bli stående
  langt nede i listen.

### Søk

Søkefeltet forstår nå mer enn stedsnavn:

* **Typer steder.** Søk etter «apotek», «toalett», «minibank» og så videre på ditt eget språk, så
  viser Soundscape de nærmeste stedene av den typen, uansett hva de heter. Steder uten navn, som de
  fleste toaletter og benker, vises som det de er, med adressen sin.
* **Koordinater, kartlenker og Plus Codes.** Lim inn et tallpar, grader og minutter, en lenke fra
  Google Maps, Apple Kart eller OpenStreetMap, eller en Plus Code, så gir Soundscape deg akkurat det
  stedet. Et tallpar alene kan leses begge veier, så der begge gir mening, får du begge, det nærmeste
  først.
* **Søk uten nett.** Søket ser nå alltid i de nedlastede kartene dine i tillegg til på nett, og finner
  dermed mange flere steder uten navn. Hvis du søker uten internettforbindelse og ikke har et
  frakoblet kart over der du er, sier Soundscape det i stedet for bare ikke å finne noe.

### Åpne et sted i en annen app

Posisjonsinformasjonen har en ny knapp, **Åpne i kartapp**, som viser kart- og navigasjonsappene på
telefonen din. Kryss av for *Bruk alltid denne appen*, så heter knappen for eksempel *Åpne i Google
Maps* og åpner den med én gang; et langt trykk henter listen fram igjen. Listene *Steder i nærheten*
og *Markører* har også skjermleserhandlingene *Åpne i …* og *Del*.

### Markører og ruter

Markører og ruter delte tidligere én skjerm, *Markører og ruter*, med en fane for hver, og det var
lett å miste oversikten over hvilken fane man var på. Nå er de to separate skjermer, hver med sin
egen knapp på startskjermen: *Markører* og *Ruter*, rett under *Steder i nærheten*.

Hver skjerm har en *Ny*-knapp øverst til høyre. På skjermen Ruter oppretter den en rute, som før. På
skjermen Markører er den ny: den viser *Nåværende posisjon* og kategoriene fra *Steder i nærheten*,
så du kan lagre en markør uten å gå tilbake til startskjermen for å finne stedet først. Skjermlesere
leser opp knappene som *Ny markør* og *Ny rute*.

### Lydsignalet og markører

* Lydsignalet på startskjermen viser nå **avstand og retning**, og en skjermleser leser det for
  eksempel som «Lydsignal ved Milngavie Library, 390 meter, sørøst». Ruter viser på samme måte
  avstanden til det gjeldende veipunktet.
* Lydsignalet har tre **skjermleserhandlinger**: *Les opp lydsignal* sier hvor det er, *Mer
  informasjon* legger til adressen, og *Legg til i markører* lagrer det.
* Du kan igjen **flytte en markør** ved å dra i kartet fra skjermen *Rediger markør*.

### Bedre adresser og stedsnavn

Det er lagt ned mye arbeid i at Soundscape skal beskrive steder slik et menneske ville gjort:

* Steder uten egen adresse beskrives nå med gaten og området de ligger i, i stedet for å forbli vage.
* Husnumre knyttes til riktig side av gaten. Tidligere kunne en adresse bli meldt fra fortauet på
  motsatt side.
* Adressen til et sted gjentar ikke lenger stedets eget navn.
* Bussholdeplasser i Storbritannia bruker de offisielle navnene fra kollektivtrafikken, vanligvis de
  som står på rutetabellen og på skiltet ved holdeplassen.
* Navnløse gangstier langs en elv eller kanal oppkalles nå etter vannet de følger.
* Stier og veier uten navn beskrives mer fornuftig, og ordene som brukes om dem er ordentlig oversatt
  i stedet for å vises på engelsk.

### Språk

Tjueen nye språk er lagt til i 2.0: arabisk, bengali, bulgarsk, katalansk, kroatisk, tsjekkisk, hausa,
ungarsk, indonesisk, koreansk, litauisk, marathi, serbisk, slovakisk, slovensk, swahili, tamil, telugu, thai,
urdu og vietnamesisk. Alle disse språkene er i alfastadiet, og vi ønsker gjerne tilbakemelding om hvor
nøyaktige de er. Til sammen er Soundscape nå tilgjengelig på 47 språk, og dette
dokumentasjonsnettstedet er også oversatt.

Egyptisk arabisk er slått sammen med arabisk, og luganda er trukket tilbake, siden ingen av dem hadde
nok oversatt tekst til å være nyttige.

Oversettelser er fellesarbeid, og vi tar gjerne imot hjelpen din, eller rettelser der noe leses
dårlig. Enhver tekst kan forbedres på
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Dvalemodus

Dvalemodus har fått en ny knapp, ***Vekk meg når jeg forlater stedet***. Når du velger den, går
Soundscape i pausemodus: den er stille til du forlater området, og våkner så av seg selv. Det er
nyttig når du kommer fram et sted og vil ha ro til du drar videre.

### Avstander og tale

Talte avstander er kortet ned og gjort mer naturlige, og Soundscape går nå over til større enheter når
du beveger deg raskt — miles eller kilometer i stedet for en lang opptelling i fot eller meter. Hvert
språk avgjør selv hvordan en brøkdelsavstand uttrykkes, noe som tidligere var presset inn i et
engelskformet mønster.

### Frakoblede kart

Frakoblede kart kom med 1.0 og er stadig blitt forbedret:

* Et nedlastet kart kan nå oppdateres på stedet når en nyere versjon finnes, fra detaljskjermen for
  kartutsnittet.
* Kart som ikke kan brukes — for eksempel en skadet nedlasting — merkes nå tydelig i stedet for å
  feile i stillhet.
* Nedlastinger er mer pålitelige, og skjermen viser hva som skjer mens listen over tilgjengelige kart
  hentes, i stedet for en lasteindikator over hele skjermen.
* En fullført nedlasting vises som fullført først når den faktisk er klar til bruk.
* Det finnes et [kart over tilgjengelige regioner]({{ "/users/help-offline-map-extracts.html" | relative_url }})
  på dette nettstedet.

### Tilgjengelighet

Det er lagt ned svært mye arbeid i hvordan skjermlesere oppfører seg, særlig i introduksjonsskjermene
der fokus tidligere hoppet til feil sted. Andre forbedringer omfatter bedre opplesing av
filstørrelser og desimaltall, riktige hint av typen «dobbelttrykk for å ...» på språk som setter
verbet sist, og fornuftige hint der det ikke var satt noen i det hele tatt.

### Menyer og navigasjon

* **Avslutt Soundscape** er nå det første punktet i hovedmenyen i stedet for å ligge lenger ned.
* Hovedmenyen viser ikke lenger en stripe av skjermen på den ene siden, noe som ga skjermleserbrukere
  et forvirrende ekstra område å trykke på.
* Systemets tilbakebevegelse hopper ikke lenger over et nivå når du blar gjennom kategorier i Steder i
  nærheten.
* *Lydveiledningen* har fått nytt navn: **Veiledet gjennomgang**.
* Innstillingene er ryddet, og *Tilbakestill innstillingene til standard* tømmer nå alt riktig.

### Stabilitet

2.0 inneholder en lang liste med rettede krasj og fastlåsinger, blant annet at appen frøs på
startskjermen, fastlåsinger ved tilbakestilling av innstillinger, krasj ved et skadet nedlastet kart,
krasj ved åpning av rutedetaljer fra startskjermen, krasj ved språkbytte samt flere problemer som ble
rapportert automatisk via Play-butikken. Oppførselen rundt batteri og oppstart er også gjort mer
robust på telefoner som aggressivt lukker apper i bakgrunnen.

### Fjernede funksjoner
{: #things-that-have-been-removed }

* **Talestyringen** er fjernet. Den fungerte aldri pålitelig nok til å beholdes, og medieknappene på
  hodetelefoner dekker stort sett det samme — se
  [Hjelp til bruk av medieknapper]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape er også klar for talekommandoer via Gemini på Android 16 og nyere, men de virker ikke før
  Google lanserer støtten for dem i Gemini.

## Å melde fra om problemer

Er det noe som ikke stemmer, vil vi gjerne høre om det. Skriv til Help Desk på
<{{ site.support_email }}>, eller spør på Slack hvis du er STA-medlem.

Var en melding feil eller uteble den, hjelper et opptak av reisen din oss enormt — vi kan spille det
av på nytt og se nøyaktig hva Soundscape jobbet ut fra. Veiledning finnes under
[Levere et posisjonsopptak for feilsøking]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## En merknad om iPhone

Alt ovenfor handler om Android-appen, men det er verdt å vite hvor resten av arbeidet i denne
utgivelsen tok veien. Soundscape kjører nå også på iPhone, og begge appene bygges fra den samme
delte koden — de samme skjermene, de samme formuleringene og de samme meldingene. En nyhet som
reisemeldingene ovenfor kommer derfor til begge samtidig i stedet for å skrives to ganger. Det
felles grunnlaget er grunnen til at 2.0 tok så lang tid, og det er også det som bør gjøre at
framtidige utgivelser kommer raskere på begge plattformene. iPhone-appen er nå i offentlig beta via
Apples TestFlight-app, og alle kan bli med: installer TestFlight fra App Store, og åpne
<https://testflight.apple.com/join/XFb7C5JN> på iPhonen din.
