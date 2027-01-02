---
title: Releaseopmerkingen
layout: page
nav_order: 5
has_toc: false
lang: nl
permalink: /release-notes.html
machine-translated: true
---

# Releaseopmerkingen

Soundscape 2.0 is een grote release en is nu als productieversie beschikbaar op Android.
De belangrijkste
verandering is dat Soundscape nu ook iets nuttigs te melden heeft wanneer u met de auto, de bus of
de trein reist, en niet langer alleen wanneer u te voet gaat. Daarnaast is er veel kleiner werk
verzet aan de manier waarop plaatsen worden beschreven, zijn er eenentwintig nieuwe talen bijgekomen en
is er een lange lijst met oplossingen.

Opmerkingen bij oudere versies staan op de pagina
[Releaseopmerkingen voor 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Wijzigingen in 2.0.136

Dit zijn de wijzigingen sinds de vorige productieversie, 2.0.120.

* **Soundscape waarschuwt u bij het openen als de locatie niet werkt**, en zegt waarom het u niet
  kan vertellen wat er om u heen is: bijvoorbeeld omdat het uw locatie niet mag gebruiken, of omdat
  de locatie op uw telefoon is uitgeschakeld. De waarschuwing wordt voorgelezen door uw schermlezer,
  of uitgesproken door Soundscape als u er geen gebruikt. Op de iPhone waarschuwt het u ook als de
  aankondigingen stoppen wanneer u uw telefoon vergrendelt.
* **Een nieuw scherm *Problemen oplossen* in het hoofdmenu** laat zien of Soundscape de machtigingen
  en telefooninstellingen heeft die het nodig heeft; tik op een onderdeel dat niet in orde is om het
  te verhelpen. Het scherm laat ook zien hoe nauwkeurig uw locatie is, speelt een testbericht af
  zodat u het geluid kunt controleren, en bevat *Contact opnemen met ondersteuning*. *Instellingen
  terugzetten naar standaardwaarden* staat nu hier in plaats van in *Instellingen*.
* **Als u loopt, zegt Soundscape in welke richting u de weg vóór u volgt**, bijvoorbeeld *Vóór u
  Moor Road, u loopt naar het noorden*.
* **Plaatsen worden nauwkeuriger beschreven.** Een pub wordt niet meer *Slijterij* genoemd, en een
  laadstation niet meer *Tankstation*. Veel meer soorten plaatsen worden beschreven, zoals
  escaperooms en pakketautomaten, en hekken, overstapjes en slagbomen hebben duidelijkere namen.
* **Boerderijen worden aangekondigd.** Op kleinere wegen noemt Soundscape boerderijen met een naam
  wanneer u er in een voertuig langskomt. Een boerderij zonder naam heet nu *Boerderij*, zowel
  wanneer u loopt als bij *Om me heen* en *Vóór me*.
* **Een nieuwe instelling, *Modus voor richtingen***, die de *Modus voor relatieve richtingen*
  vervangt. De standaardwaarde, *Windrichtingen*, werkt zoals voorheen: *Om me heen*, *Vóór me* en
  *Markeringen in de buurt* geven windrichtingen, en de automatische meldingen gebruiken links,
  rechts en rechtdoor. Kiest u *Kloknotatie*, *Graden* of *Links/Rechts*, dan geldt dat nu ook voor
  *Om me heen*, *Vóór me* en *Markeringen in de buurt*, en niet alleen voor de automatische
  meldingen. De richting waarin u reist, wordt altijd als windrichting gegeven.
* **Drie geluiden uit de oorspronkelijke Soundscape-app zijn terug**: een geluid wanneer Soundscape
  start of ontwaakt, een geluid wanneer u het baken dempt, en een geluid voordat Soundscape u
  vertelt welke weg er voor u ligt of langs welke weg u reist.
* ***Mijn locatie* noemt een huisnummer of een plaats in de buurt vanuit de richting waar die
  ligt**, in plaats van vanaf waar u staat, zodat u hoort aan welke kant het is.
* ***Mijn locatie* antwoordt sneller** wanneer de internetverbinding traag is en uw telefoon het
  adres al kent.
* **Verbeteringen aan het baken.** Een baken dat stil was gevallen, is weer te horen wanneer u het
  dempen opheft, of na een telefoongesprek of een wissel van koptelefoon. Een nieuw baken of een
  nieuwe route begint altijd ongedempt, ook als u het vorige had gedempt. Snel op volgende of vorige
  drukken tijdens een route laat niet langer het verkeerde baken spelen, en *Baken stoppen* via een
  snelkoppeling of spraakassistent haalt het baken nu ook van het startscherm.
* **Op Android worden aankondigingen niet meer afgekapt** wanneer een drukbezette telefoon de spraak
  traag aanmaakt. Hierdoor kon ook de volgende aankondiging wegvallen.
* **Op Android gaat een aankondiging niet meer verloren** wanneer de telefoon net de spraakengine
  heeft gesloten om geheugen vrij te maken en die snel opnieuw kan starten.
* **Op Android vallen de aankondigingen niet meer minutenlang stil** wanneer de spraakengine van de
  telefoon niet begint te spreken.
* Op Android is een crash verholpen die kon optreden wanneer een koptelefoon of ander audioapparaat
  werd losgekoppeld.
* Op de iPhone loopt het openen van *Instellingen* niet meer vast nadat u daar enkele schakelaars
  hebt gewijzigd.
* ***Markering gemaakt* en *Route gemaakt* worden weer uitgesproken** wanneer u een markering of een
  route opslaat.
* **Bij het zoeken naar een adres staat het dichtstbijzijnde resultaat bovenaan**, wanneer meerdere
  plaatsen hetzelfde adres hebben.
* **Plaatsnamen.** Een plaats wordt genoemd bij de naam in uw taal, daarna bij de Engelse naam als
  uw taal in Latijnse letters wordt geschreven, en anders bij de plaatselijke naam. Door de computer
  gemaakte spellingen in Latijnse letters worden niet meer gebruikt.
* **Offline kaarten kunnen met anderen worden gedeeld**, die ze kunnen installeren zonder iets te
  downloaden. Zie [Offline kaarten delen](#sharing-offline-maps) voor wanneer dat handig is en hoe
  het werkt.
* **De details van een offline kaart tonen de datum waarop die is gemaakt**, zodat u de kaart op uw
  telefoon met de nieuwste kunt vergelijken.
* **Offline kaarten geven aan wat ze beslaan**: een stad en omgeving, een hele staat of provincie,
  of een heel land. Sommige, zoals Quebec en New York, hebben dezelfde naam als een stad die erin
  ligt.
* **Aankondigingen en plaatsnamen zijn in de meeste talen duidelijker**, met veel verbeteringen in
  grammatica en formulering. De meeste zijn met AI gemaakt en niet door een moedertaalspreker
  gecontroleerd. Laat ons via *Contact opnemen met ondersteuning* weten als iets verkeerd klinkt.

### Offline kaarten delen {#sharing-offline-maps}

Met een offline kaart werkt Soundscape zonder internetverbinding. Tot nu toe moest iedereen een
eigen kaart downloaden. Nu kan één persoon een kaart downloaden en doorgeven, wat handig is wanneer:

* iemand geen kaarten kan downloaden, omdat de verbinding traag of onbetrouwbaar is of omdat onze
  server niet bereikbaar is
* mobiele data duur of beperkt is: een kaart kan rechtstreeks naar een telefoon in de buurt worden
  gestuurd zonder data te verbruiken
* een groep naar dezelfde plek gaat en maar één persoon de kaart hoeft te downloaden.

Om een gedownloade kaart aan iemand anders door te geven, open je *Offline kaarten*, selecteer je de
kaart en selecteer je daarna *Offline kaart delen*. Kaartbestanden zijn vaak te groot voor e-mail,
maar je kunt ze versturen in veel berichtenapps of rechtstreeks naar een telefoon in de buurt. Op
Android-telefoons slaat *Kopie opslaan* het bestand op waar je maar wilt, bijvoorbeeld op een
USB-stick.

Gebruik Quick Share op Android of AirDrop op de iPhone om een kaart naar een telefoon in de buurt te
sturen. Op de iPhone kan de kaart via de deelopties ook in de app Bestanden worden bewaard.

Als je geen offline kaart kunt downloaden, kan iemand die dat wel kan je het kaartbestand sturen,
bijvoorbeeld in een berichtenapp. Om de kaart te installeren, open je *Offline kaarten*, selecteer
je *Offline kaart importeren uit bestand* en kies je het bestand.

Het bestand kan ook met Soundscape worden geopend, rechtstreeks vanuit de app waarin het is
ontvangen. Kaarten kunnen tussen Android en iPhone worden gedeeld, maar beide personen hebben deze
versie van Soundscape of een nieuwere nodig.

## Wijzigingen tussen 2.0.95 en 2.0.120

We hebben verschillende problemen opgelost die sinds 2.0.95 zijn gemeld, en de aankondigingen zijn
betrouwbaarder en de adressen nauwkeuriger:

* Aankondigingen tijdens het lopen beginnen eerder nadat u uit de bus of auto bent gestapt, en
  Soundscape merkt sneller dat uw trein het station heeft verlaten.
* De aankondigingen van kruispunten zijn duidelijker en nauwkeuriger, ook wanneer u op een stoep
  loopt die los van de weg in kaart is gebracht. Twee kruispunten op een paar meter van elkaar die
  naar dezelfde plek leiden, worden nu maar één keer aangekondigd.
* Soundscape meldt wanneer een weg eindigt bij een hek waar u niet door kunt.
* Paden rond stations worden beter beschreven, bijvoorbeeld *Pad naar Perron*, en gedeelde fiets- en
  voetpaden, zoals jaagpaden langs kanalen, worden aangekondigd wanneer u erop komt, in plaats van
  als stoep van een weg te worden behandeld.
* *Mijn locatie* blijft niet meer stil bij een slechte netwerkverbinding.
* Een probleem met het downloaden van offline kaarten is opgelost.
* De wegen bij een kruising worden altijd op volgorde van links naar rechts beschreven.
* Huisnummers worden betrouwbaarder gevonden wanneer het adres de straat anders spelt dan de kaart,
  bijvoorbeeld met of zonder accenten of in afgekorte vorm.
* Rivieren die als wateroppervlak in kaart zijn gebracht, worden bij de naam van de rivier genoemd.
* Litouws is toegevoegd, en veel vertalingen beschrijven een naamloze spoor- of tramlijn nu correct
  in plaats van de trein of tram te noemen.

Sommige dingen werken iets anders. Soundscape kan nu de stappenteller van uw telefoon gebruiken om
te weten wanneer u loopt, zodat het eerder merkt dat u uit een voertuig bent gestapt of bent blijven
staan; de eerste keer dat u deze versie opent, wordt u om een nieuwe toestemming gevraagd: *Fysieke
activiteit* (*Beweging en conditie* op iPhone). Stemmen zijn nu gegroepeerd per taal, tikken op een
stem speelt een voorbeeld af, en met *Automatisch* wordt de standaardstem voor uw taal gebruikt. Het
menu-item *Reisopname delen* is verdwenen: als *Reisregistratie inschakelen* aanstaat, vraagt
*Contact opnemen met ondersteuning* of uw opgenomen reis moet worden meegestuurd. Die opname beslaat
nu altijd het laatste uur. U kunt de taal van de app weer kiezen in *Instellingen*. Op de iPhone
vraagt de installatie nu meteen om locatietoegang en de nieuwe toestemming, en legt uit hoe u
locatietoegang op *Altijd* zet, wat Soundscape nodig heeft om in uw zak te blijven werken.

## Nieuw in 2.0

* **Meldingen tijdens het reizen met auto, bus of trein.** Soundscape merkt op wanneer u zich met
  snelheid verplaatst en beschrijft uw reis in plaats van uw directe omgeving.
* **Melding wanneer u water en spoorlijnen kruist.** Rivieren, kanalen, zeearmen en spoorlijnen
  worden aangekondigd wanneer u ze oversteekt, zowel lopend als onderweg.
* **Kies hoeveel Soundscape zegt.** Met de nieuwe instelling *Detailniveau aankondigingen* is
  Soundscape stiller op drukke plekken, en met *Aan te kondigen plaatsen* kiest u over welke soorten
  plaatsen u hoort. U kunt het detailniveau onderweg met de knoppen van uw koptelefoon wijzigen.
* **Weet hoe ver het volgende kruispunt is.** Kruispunten worden op een vaste afstand aangekondigd
  als u nadert, en de aankondiging zegt nu hoe ver de stoeprand is.
* **Zoek naar een soort plaats, of naar coördinaten.** Zoek op „apotheek” of „bushalte” om de
  dichtstbijzijnde te vinden, hoe ze ook heten, of plak coördinaten, een kaartlink of een Plus Code.
* **Aparte knoppen voor Markeringen en Routes.** Het scherm *Markeringen en routes* met zijn twee
  tabbladen is opgesplitst in een scherm *Markeringen* en een scherm *Routes*, elk met een eigen
  knop op het startscherm. Het scherm Markeringen heeft een knop *Nieuw* om uw huidige locatie of
  een plaats in de buurt op te slaan.
* **Open een plaats in een andere kaart-app**, zoals Google Maps, vanuit de locatiedetails of de
  lijsten.
* **Meer van het baken op het beginscherm.** Het toont nu de afstand en richting, en heeft
  schermlezeracties om het baken aan te kondigen, er meer over te horen of het als markering op te
  slaan.
* **Betere adressen en plaatsnamen.** Plaatsen zonder eigen adres krijgen nu de straat en de buurt
  waarin ze liggen, huisnummers worden aan de juiste kant van de straat gekoppeld en bushaltes in
  Groot-Brittannië gebruiken hun officiële namen.
* **Eenentwintig nieuwe talen**, waarmee het totaal op 47 komt. Ook deze documentatiewebsite is vertaald.
* **Wek bij vertrek.** Wanneer u Soundscape in de slaapstand zet, zet de nieuwe knop *Wek bij
  vertrek* hem in plaats daarvan in de sluimerstand, en hij wordt vanzelf wakker zodra u vertrekt.
* **Kortere, natuurlijkere afstanden**, met grotere eenheden wanneer u zich snel verplaatst.
* **Sneller afsluiten.** *Soundscape afsluiten* staat nu bovenaan het hoofdmenu.
* **Verbeteringen aan offlinekaarten**, waaronder het bijwerken van een reeds gedownloade kaart en
  een kaart met de beschikbare regio's op deze website.
* **Veel toegankelijkheidswerk** aan TalkBack, vooral rond de introductieschermen.
* **Zeer veel oplossingen voor crashes en stabiliteit.**

De spraakbediening is in 2.0 **verwijderd**. Zie [Verwijderde
onderdelen](#things-that-have-been-removed) hieronder voor wat u in plaats daarvan kunt doen.

---

## Uitgebreider

### Reizen met auto, bus of trein

Dit is de grootste nieuwe functie voor bestaande gebruikers. Voorheen had Soundscape bijzonder
weinig te melden zodra u in een voertuig stapte: het bleef uw directe omgeving beschrijven, wat bij
snelheid neerkwam op een stroom van dingen waar u allang voorbij was.

Soundscape merkt nu op dat u sneller gaat dan wandeltempo en verandert wat het u vertelt. Er is
niets in te schakelen, en zodra u vaart mindert of uitstapt en gaat lopen, keert alles vanzelf terug
naar normaal.

Onderweg hoort u:

* **Waar u bent**, zo nu en dan: de weg waarop u zich bevindt en uw rijrichting, bijvoorbeeld
  «Noordwaarts over de M8». Genummerde wegen worden met hun nummer aangekondigd, en Soundscape
  herhaalt dezelfde weg niet telkens wanneer de straatnaam verandert. Een weg wordt pas genoemd als u er een kort stuk over hebt gereden, zodat een reeks afslagen door een woonwijk niet op elke hoek een aankondiging oplevert.
* **Steden en dorpen** waar u naartoe rijdt, met de afstand, evenals plaatsen waar u vandaan gaat of
  waar u eenvoudigweg langs komt.
* **Knooppunten en afritten** zodra u ze bereikt. Alleen die op de rijbaan waarop u rijdt – niet op een weg waar u vlak langs komt of aan de andere kant van de snelweg.
* **Grote oriëntatiepunten** waar u langs komt, zoals parken, ziekenhuizen, stadions en
  winkelcentra.
* **Bus-, tram- en treinhaltes** waar u langs komt. Soundscape noemt alleen de haltes aan uw kant
  van de weg, omdat die aan de overkant de tegenovergestelde richting bedienen.
* **Rivieren, kanalen en spoorlijnen die u kruist.**
* **Tunnels**, wat vooral verklaart waarom Soundscape zo meteen stilvalt: daarbinnen is geen
  gps-signaal.

In een **trein** begrijpt Soundscape dat u zich op een spoorlijn bevindt en niet op een weg, en
vertelt het u langs welke plaatsen u komt en hoe ver u sinds het laatste station bent gekomen. Dat
uitzoeken is lastiger dan het klinkt, want snelwegen en spoorlijnen liggen vaak kilometers lang naast
elkaar. Een flink deel van het werk in deze release ging dan ook zitten in het niet verwisselen van
de een met de ander.

De gewone meldingen voor voetgangers — winkels in de buurt, oversteekplaatsen enzovoort — worden
tijdens het reizen bewust achtergehouden, en de afstanden waarop dingen worden aangekondigd zijn
flink vergroot, zodat u er iets over hoort voordat u er al voorbij bent.

### Kruispunten

De meest gestelde vraag over kruispuntaankondigingen was hoe ver het kruispunt eigenlijk is.
Soundscape zegt het u nu: „Kruispunt 30 meter verwijderd”. De afstand wordt gemeten tot de stoeprand
van de straat die u gaat oversteken, niet tot het midden van het kruispunt, want daar stopt u
werkelijk.

De aankondiging komt ook op een vaster punt. Eerder kon die op 45 meter of op 10 meter komen, zonder
dat u het verschil kon horen. Nu wacht ze tot het kruispunt ongeveer 30 meter weg is, zodat de
afstand elke keer ongeveer hetzelfde betekent.

### Water en spoorlijnen kruisen

Soundscape vertelt u nu wanneer u een rivier, kanaal, zeearm, baai of spoorlijn kruist. Dit werkt
zowel lopend als onderweg en geldt zowel voor eronderdoor als eroverheen, zodat een voetgangersbrug
en een tunneltje allebei worden beschreven.

### Kiezen hoeveel Soundscape zegt

Wat we het vaakst over Soundscape horen, is dat het te veel zegt op drukke plekken zoals een
stadscentrum. Het onderdeel *Aankondigingen beheren* in *Instellingen* heeft nu drie instellingen in
plaats van de oude lijst met schakelaars:

* **Detailniveau aankondigingen** is Stil, Essentieel, Vereenvoudigd of Uitgebreid. *Uitgebreid* is
  wat Soundscape altijd deed, en daar begint u mee. *Vereenvoudigd* laat kleine paden en ventwegen weg
  en herhaalt zich minder vaak. *Essentieel* kondigt alleen straten, kruispunten en herkenningspunten aan.
  *Stil* doet helemaal geen automatische aankondigingen, terwijl bakens, routes en de knoppen op het
  beginscherm gewoon blijven werken. Het vervangt de oude schakelaar *Aankondigingen toestaan*; als u
  die had uitgezet, staat het detailniveau op Stil. De niveaus gelden ook als u reist: *Vereenvoudigd* noemt de weg waarop u rijdt minder vaak, en *Essentieel* noemt alleen hoofdwegen en genummerde wegen en laat bushaltes weg.
* **Straten en kruispunten** zet de aankondigingen van kruispunten en van de straat waar u bent aan
  of uit.
* **Aan te kondigen plaatsen** is een lijst om aan te vinken: Alles, Herkenningspunten, Openbaar
  vervoer, Eten en drinken, Supermarkten en buurtwinkels, Banken en geldautomaten of Geen plaatsen.
  Vink er zoveel aan als u wilt, bijvoorbeeld herkenningspunten en bushaltes. Uw markeringen worden
  altijd aangekondigd.

Het juiste detailniveau verandert terwijl u loopt, dus u hoeft er niet voor naar Instellingen. Met
*Vorige* op uw koptelefoon zet u het detailniveau steeds één stap lager, van Uitgebreid via
Vereenvoudigd en Essentieel naar Stil, en dan weer terug naar Uitgebreid. Het nieuwe niveau wordt
telkens uitgesproken. Dit werkt in beide modi van de mediaregelaars, en daardoor zijn de knoppen van
de koptelefoon een beetje veranderd:

* In de *Originele modus* kondigt *Volgende* nu *Om me heen* aan als er geen route loopt, en *Mijn
  locatie* zit niet meer op de knoppen. Terwijl er een route loopt, gaan *Volgende* en *Vorige* nog
  steeds van routepunt naar routepunt.
* In de modus *Audiomenu* gaat *Vorige* niet meer terug door het menu. *Volgende* loopt er nog steeds
  doorheen en *Afspelen/Pauzeren* kiest nog steeds. Markeringen en routes staan in het menu nu op
  naam, en nadat u er een hebt gestart, springt het menu terug naar het begin in plaats van u diep in
  de lijst te laten.

### Zoeken

De zoekbalk begrijpt nu meer dan alleen plaatsnamen:

* **Soorten plaatsen.** Zoek op „apotheek”, „toilet”, „geldautomaat” enzovoort, in uw eigen taal, en
  Soundscape toont de dichtstbijzijnde plaatsen van die soort, hoe ze ook heten. Plaatsen zonder naam,
  zoals de meeste toiletten en bankjes, staan erin als wat ze zijn, met hun adres.
* **Coördinaten, kaartlinks en Plus Codes.** Plak een paar getallen, graden en minuten, een link van
  Google Maps, Apple Kaarten of OpenStreetMap, of een Plus Code, en Soundscape geeft u precies die
  plek. Een los paar getallen kan op twee manieren gelezen worden; als beide kunnen, krijgt u beide
  aangeboden, de dichtstbijzijnde eerst.
* **Offline zoeken.** Zoeken kijkt nu altijd ook in uw gedownloade kaarten, naast online, en vindt zo
  veel meer plaatsen zonder naam. Als u zonder internetverbinding zoekt en geen offline kaart hebt
  van waar u bent, zegt Soundscape dat, in plaats van gewoon niets te vinden.

### Een plaats openen in een andere app

In de locatiedetails staat een nieuwe knop **Openen in kaart-app**, met een lijst van de kaart- en
navigatie-apps op uw telefoon. Vink *Altijd deze app gebruiken* aan en de knop heet bijvoorbeeld
*Openen in Google Maps* en opent die meteen; lang drukken toont de lijst weer. De lijsten *Plaatsen in
de buurt* en *Markeringen* hebben ook de schermlezeracties *Openen in…* en *Delen*.

### Markeringen en routes

Markeringen en routes deelden eerder één scherm, *Markeringen en routes*, met een tabblad voor elk,
en het was makkelijk om uit het oog te verliezen op welk tabblad u was. Nu zijn het twee aparte
schermen, elk met een eigen knop op het startscherm: *Markeringen* en *Routes*, net onder *Plaatsen
in de buurt*.

Elk scherm heeft rechtsboven een knop *Nieuw*. Op het scherm Routes maakt die een route, zoals
voorheen. Op het scherm Markeringen is die nieuw: hij toont *Huidige locatie* en de categorieën van
*Plaatsen in de buurt*, zodat u een markering kunt opslaan zonder eerst terug te gaan naar het
startscherm om de plaats te zoeken. Schermlezers noemen de knoppen *Nieuwe markering* en *Nieuwe
route*.

### Het baken en markeringen

* Het baken op het beginscherm toont nu zijn **afstand en richting**, en een schermlezer leest het
  bijvoorbeeld als „Audiobaken bij Milngavie Library, 390 meter, zuidoosten”. Routes tonen op
  dezelfde manier de afstand tot het huidige routepunt.
* Het baken heeft drie **schermlezeracties**: *Baken aankondigen* zegt waar het is, *Meer info*
  voegt het adres toe, en *Toevoegen aan markeringen* slaat het op.
* U kunt weer **een markering verplaatsen** door de kaart te slepen in het scherm *Markering
  bewerken*.

### Betere adressen en plaatsnamen

Er is veel werk gestoken in het laten beschrijven van plaatsen zoals een mens dat zou doen:

* Plaatsen zonder eigen adres worden nu beschreven aan de hand van de straat en de buurt waarin ze
  liggen, in plaats van vaag te blijven.
* Huisnummers worden aan de juiste kant van de straat gekoppeld. Voorheen kon een adres vanaf de
  overkant van de stoep worden gemeld.
* Het adres van een plaats herhaalt de naam van die plaats niet meer.
* Bushaltes in Groot-Brittannië gebruiken hun officiële namen uit het openbaar vervoer, doorgaans
  die op de dienstregeling en op het bordje bij de halte.
* Naamloze voetpaden langs een rivier of kanaal worden nu genoemd naar het water dat ze volgen.
* Paden en wegen zonder naam worden zinniger beschreven, en de gebruikte woorden zijn netjes vertaald
  in plaats van in het Engels te verschijnen.

### Talen

In 2.0 zijn eenentwintig nieuwe talen toegevoegd: Arabisch, Bengaals, Bulgaars, Catalaans, Kroatisch,
Tsjechisch, Hausa, Hongaars, Indonesisch, Koreaans, Litouws, Marathi, Servisch, Slowaaks, Sloveens, Swahili,
Tamil, Telugu, Thai, Urdu en Vietnamees. Deze talen bevinden zich allemaal in het alfastadium en we
horen graag hoe accuraat ze zijn. In totaal is Soundscape nu in 47 talen beschikbaar, en ook deze
documentatiewebsite is vertaald.

Egyptisch Arabisch is opgegaan in het Arabisch en Luganda is teruggetrokken, omdat geen van beide
genoeg vertaalde tekst had om nuttig te zijn.

Vertalingen zijn gemeenschapswerk en we stellen uw hulp op prijs, of uw correcties waar iets slecht
leest. Elke tekst kan worden verbeterd op
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Slaapstand

De slaapstand heeft een nieuwe knop: ***Wek bij vertrek***. Als u die kiest, gaat Soundscape in de
sluimerstand: hij blijft stil tot u het gebied verlaat en wordt dan vanzelf wakker. Dat is handig
wanneer u ergens aankomt en rust wilt tot u weer vertrekt.

### Afstanden en spraak

Uitgesproken afstanden zijn korter en natuurlijker gemaakt, en Soundscape schakelt nu over op
grotere eenheden wanneer u snel gaat: mijlen of kilometers in plaats van een lange telling in voet
of meters. Elke taal bepaalt zelf hoe een gedeeltelijke afstand wordt uitgesproken, wat voorheen in
een Engels gevormd patroon was geperst.

### Offlinekaarten

Offlinekaarten kwamen met 1.0 en zijn sindsdien gestaag verbeterd:

* Een gedownloade kaart kan nu ter plekke worden bijgewerkt wanneer er een nieuwere versie is, via
  het detailscherm van het kaartgebied.
* Kaarten die niet bruikbaar zijn — bijvoorbeeld een beschadigde download — worden nu duidelijk
  gemarkeerd in plaats van stilzwijgend te falen.
* Downloads zijn betrouwbaarder, en het scherm toont wat er gebeurt terwijl de lijst met beschikbare
  kaarten wordt opgehaald, in plaats van een laadindicator over het hele scherm.
* Een voltooide download verschijnt pas als voltooid wanneer die werkelijk klaar is voor gebruik.
* Er is een [kaart met de beschikbare regio's]({{ "/users/help-offline-map-extracts.html" | relative_url }})
  op deze website.

### Toegankelijkheid

Er is bijzonder veel werk verzet aan het gedrag van schermlezers, vooral in de introductieschermen
waar de focus voorheen naar de verkeerde plek sprong. Andere verbeteringen zijn een betere weergave
van bestandsgroottes en decimale getallen, correcte hints van het type «dubbeltik om...» in talen
die het werkwoord achteraan plaatsen, en zinnige hints waar er helemaal geen waren ingesteld.

### Menu's en navigatie

* **Soundscape afsluiten** is nu het eerste item in het hoofdmenu in plaats van ergens verderop.
* Het hoofdmenu laat aan één kant geen strook van het scherm meer zien, wat schermlezergebruikers
  een verwarrend extra tikgebied gaf.
* Het terugveeggebaar van het systeem slaat geen niveau meer over wanneer u door categorieën bladert
  in Plaatsen in de buurt.
* De *audiotutorial* heeft een nieuwe naam: **Geleide zelfstudie**.
* De instellingen zijn opgeruimd, en *Instellingen terugzetten naar standaardwaarden* wist nu werkelijk alles.

### Stabiliteit

2.0 bevat een lange lijst opgeloste crashes en vastlopers, waaronder het vastlopen van de app op het
startscherm, vastlopers bij het herstellen van instellingen, crashes bij een beschadigde gedownloade
kaart, crashes bij het openen van routedetails vanaf het startscherm, crashes bij het wisselen van
taal en diverse problemen die automatisch via de Play Store werden gemeld. Ook het gedrag rond accu
en opstarten is robuuster gemaakt op telefoons die achtergrond-apps agressief afsluiten.

### Verwijderde onderdelen
{: #things-that-have-been-removed }

* **De spraakbediening** is verwijderd. Die werkte nooit betrouwbaar genoeg om te behouden, en de
  mediatoetsen op koptelefoons dekken grotendeels hetzelfde af — zie
  [Hulp bij het gebruik van mediatoetsen]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape is ook klaar voor spraakopdrachten via Gemini op Android 16 en hoger, maar die werken
  pas als Google de ondersteuning ervoor in Gemini uitbrengt.

## Problemen aan ons melden

Klopt er iets niet, dan horen we dat graag. Mail de Help Desk op
<{{ site.support_email }}>, of vraag het op Slack als u STA-lid bent.

Was een melding onjuist of bleef die uit, dan helpt een opname van uw reis ons enorm: we kunnen die
opnieuw afspelen en precies zien waarmee Soundscape werkte. Instructies vindt u onder
[Een locatieopname voor foutopsporing aanleveren]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Een opmerking over de iPhone

Al het bovenstaande gaat over de Android-app, maar het is nuttig te weten waar de rest van het werk
in deze release naartoe ging. Soundscape draait nu ook op de iPhone, en beide apps worden gebouwd
vanuit dezelfde gedeelde code: dezelfde schermen, dezelfde formuleringen en dezelfde meldingen. Een
nieuwe functie zoals de reismeldingen hierboven verschijnt daardoor op allebei tegelijk in plaats
van twee keer geschreven te worden. Die gedeelde basis verklaart waarom 2.0 zo lang duurde, en zou
toekomstige releases op beide platforms sneller beschikbaar moeten maken. De iPhone-app is nu als
openbare bèta beschikbaar via Apples TestFlight-app, en iedereen kan meedoen: installeer TestFlight
uit de App Store en open <https://testflight.apple.com/join/XFb7C5JN> op uw iPhone.
