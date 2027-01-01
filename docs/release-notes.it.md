---
title: Note di rilascio
layout: page
nav_order: 5
has_toc: false
lang: it
permalink: /release-notes.html
machine-translated: true
---

# Note di rilascio

Soundscape 2.0 è una versione importante ed è ora in produzione su Android.
La novità principale è che
ora Soundscape ha qualcosa di utile da dire anche quando viaggi in auto, in autobus o in treno, e
non soltanto quando cammini. Ci sono inoltre molti interventi più piccoli su come vengono descritti
i luoghi, ventuno nuove lingue e un lungo elenco di correzioni.

Le note delle versioni precedenti si trovano nella pagina
[Note di rilascio per la 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Novità della 2.0.135

Queste sono le modifiche dalla precedente versione di produzione, la 2.0.120.

* **Soundscape ti avvisa all’apertura se la posizione non funziona**, e spiega perché non può dirti
  che cosa c’è intorno a te: per esempio, perché non è autorizzato a usare la tua posizione o perché
  la posizione è disattivata sul telefono. L’avviso viene letto dallo screen reader oppure, se non
  ne usi uno, pronunciato da Soundscape. Su iPhone ti avvisa anche se le notifiche si
  interromperanno quando blocchi il telefono.
* **Una nuova schermata *Risoluzione dei problemi* nel menu principale** mostra se Soundscape ha le
  autorizzazioni e le impostazioni del telefono di cui ha bisogno; tocca una voce che non va per
  correggerla. La schermata mostra anche quanto è precisa la tua posizione, riproduce un messaggio
  di prova per controllare l’audio e contiene *Contatta l'assistenza*. *Ripristina impostazioni
  predefinite* si trova ora qui, invece che in *Impostazioni*.
* **Quando cammini, Soundscape dice in che direzione stai percorrendo la strada davanti a te**, per
  esempio *Davanti a te Moor Road, sei diretto verso nord*.
* **I luoghi sono descritti con più precisione.** Un pub non è più descritto come *Negozio di
  alcolici*, né una colonnina di ricarica come *Stazione di servizio*. Sono descritti molti altri
  tipi di luoghi, come le escape room e gli armadietti per pacchi, e cancelli, scalette e barriere
  hanno nomi più chiari.
* **Le fattorie vengono annunciate.** Sulle strade minori, Soundscape ti segnala le fattorie che
  hanno un nome quando ci passi accanto in un veicolo. Una fattoria senza nome ora si chiama
  *Fattoria*, sia quando cammini sia in *Intorno a me* e *Davanti a me*.
* **Una nuova impostazione, *Modalità direzioni***, che sostituisce *Modalità direzioni relative*.
  L’impostazione predefinita, *Punti cardinali*, funziona come prima: *Intorno a me*, *Davanti a me*
  e *Indicatori nelle vicinanze* indicano i punti cardinali, e gli annunci automatici usano
  sinistra, destra e avanti. Scegliendo *Quadrante dell'orologio*, *Gradi* o *Sinistra/Destra*, ora
  la scelta vale per *Intorno a me*, *Davanti a me* e *Indicatori nelle vicinanze* oltre che per gli
  annunci automatici. La direzione in cui ti muovi è sempre indicata come punto cardinale.
* **Tornano tre suoni dell’app Soundscape originale**: un suono quando Soundscape si avvia o si
  riattiva, un suono quando silenzi l’audiofaro e un suono prima che Soundscape ti dica quale strada
  hai davanti o lungo quale strada stai viaggiando.
* ***La mia posizione* annuncia un numero civico o un luogo vicino dalla sua direzione**, invece che
  dal punto in cui ti trovi, così senti da che lato si trova.
* ***La mia posizione* risponde prima** quando la connessione a Internet è lenta e il telefono
  conosce già l’indirizzo.
* **Correzioni all’audiofaro.** Un audiofaro rimasto in silenzio torna a farsi sentire quando
  riattivi l’audio, oppure dopo una telefonata o un cambio di cuffie. Un nuovo audiofaro o un nuovo
  percorso parte sempre con l’audio attivo, anche se avevi silenziato il precedente. Premere
  velocemente avanti o indietro durante un percorso non lascia più suonare l’audiofaro sbagliato, e
  *Interrompi audiofaro* da una scorciatoia o da un assistente vocale ora rimuove l’audiofaro anche
  dalla schermata principale.
* **Su Android, le notifiche non vengono più interrotte prima della fine** quando un telefono
  sovraccarico è lento a generare la voce. Questo poteva anche impedire la lettura della notifica
  successiva.
* **Su Android, una notifica non va più persa** quando il telefono ha appena chiuso il motore di
  sintesi vocale per liberare memoria e può riavviarlo rapidamente.
* **Su Android, le notifiche non si interrompono più per minuti** quando il motore di sintesi vocale
  del telefono non inizia a parlare.
* Su Android è stato corretto un arresto anomalo che poteva verificarsi quando si scollegavano le
  cuffie o un altro dispositivo audio.
* Su iPhone, aprire *Impostazioni* non provoca più un arresto anomalo dopo che vi hai modificato
  alcuni interruttori.
* ***Indicatore creato* e *Percorso creato* vengono di nuovo pronunciati** quando salvi un
  indicatore o un percorso.
* **La ricerca di un indirizzo mostra per primo il risultato più vicino**, quando lo stesso
  indirizzo esiste in più località.
* **Nomi dei luoghi.** Un luogo viene chiamato con il suo nome nella tua lingua, poi con il nome
  inglese se la tua lingua si scrive in caratteri latini, e altrimenti con il nome locale. Le grafie
  in caratteri latini generate automaticamente non vengono più usate.
* **Le mappe offline si possono condividere con altre persone**, che possono installarle senza
  scaricare nulla. In [Condividere le mappe offline](#sharing-offline-maps) spieghiamo quando è
  utile e come si fa.
* **I dettagli di una mappa offline mostrano la data in cui è stata creata**, così puoi confrontare
  la mappa sul telefono con la più recente.
* **Le mappe offline indicano che cosa coprono**: una città e i dintorni, un intero stato o
  provincia, oppure un intero paese. Alcune, come Quebec e New York, hanno lo stesso nome di una
  città al loro interno.
* **Le notifiche e i nomi dei luoghi sono più chiari nella maggior parte delle lingue**, con molte
  correzioni di grammatica e formulazione. La maggior parte è stata fatta con l’IA e non è stata
  verificata da un madrelingua: segnalaci tutto ciò che suona sbagliato con *Contatta l'assistenza*.

### Condividere le mappe offline {#sharing-offline-maps}

Con una mappa offline, Soundscape funziona senza connessione a Internet. Finora ognuno doveva
scaricare la propria. Ora una sola persona può scaricare una mappa e passarla ad altri, il che è
utile quando:

* qualcuno non può scaricare le mappe perché ha una connessione lenta o instabile, o perché non
  riesce a raggiungere il nostro server
* i dati mobili sono costosi o limitati: una mappa si può inviare direttamente a un telefono vicino
  senza consumarne
* un gruppo va nello stesso posto e basta che una sola persona scarichi la mappa.

Per passare una mappa scaricata a un'altra persona, apri *Mappe offline*, seleziona la mappa, poi
seleziona *Condividi mappa offline*. I file delle mappe sono spesso troppo grandi per l'email, ma si
possono inviare in molte app di messaggistica o direttamente a un telefono vicino. Sui telefoni
Android, *Salva una copia* salva il file dove preferisci, ad esempio su una chiavetta USB.

Per inviare una mappa a un telefono vicino, usa Quick Share su Android o AirDrop su iPhone. Su
iPhone puoi anche salvare la mappa nell’app File dalle opzioni di condivisione.

Se non riesci a scaricare una mappa offline, qualcuno che può farlo può inviarti il file della
mappa, ad esempio in un'app di messaggistica. Per installarla, apri *Mappe offline*, seleziona
*Importa mappa offline da file* e scegli il file.

Puoi anche aprire il file con Soundscape direttamente dall’app in cui l’hai ricevuto. Le mappe si
possono condividere tra Android e iPhone, ma entrambe le persone devono avere questa versione di
Soundscape o una successiva.

## Modifiche tra la 2.0.95 e la 2.0.120

Abbiamo corretto diversi problemi segnalati dalla 2.0.95, e le notifiche sono più affidabili e gli
indirizzi più precisi:

* Le notifiche a piedi iniziano prima dopo che scendi dall'autobus o dall'auto, e Soundscape si
  accorge più rapidamente che il tuo treno è partito dalla stazione.
* Le notifiche sugli incroci sono più chiare e precise, anche quando cammini su un marciapiede
  mappato separatamente dalla strada. Due incroci a pochi metri di distanza che portano allo stesso
  posto ora vengono annunciati una volta sola.
* Soundscape ti avvisa quando una strada finisce a un cancello che non puoi attraversare.
* I sentieri intorno alle stazioni sono descritti meglio, per esempio *Sentiero alla banchina*, e i
  percorsi condivisi, come le alzaie lungo i canali, vengono annunciati quando li imbocchi invece di
  essere trattati come il marciapiede di una strada.
* *La mia posizione* non resta più in silenzio con una connessione di rete debole.
* È stato corretto un problema nello scaricare le mappe offline.
* Le strade di un incrocio sono sempre descritte in ordine, da sinistra a destra.
* I numeri civici vengono trovati in modo più affidabile quando l’indirizzo scrive la strada in modo
  diverso dalla mappa, per esempio con o senza accenti o in forma abbreviata.
* I fiumi mappati come specchio d’acqua sono indicati con il nome del fiume.
* È stato aggiunto il lituano, e molte traduzioni ora descrivono correttamente una linea ferroviaria
  o tranviaria senza nome, invece di nominare il treno o il tram.

Alcune cose funzionano in modo un po' diverso. Soundscape ora può usare il contapassi del telefono
per capire quando stai camminando, così si accorge prima che sei sceso da un veicolo o ti sei
fermato; la prima volta che apri questa versione ti verrà chiesta una nuova autorizzazione,
*Attività fisica* (*Movimento e fitness* su iPhone). Ora le voci sono raggruppate per lingua,
toccandone una se ne ascolta un esempio e scegliendo *Automatico* si usa la voce predefinita della
tua lingua. La voce di menu *Condividi la registrazione del viaggio* è stata rimossa: con *Abilitare
la registrazione del viaggio* attivo, *Contatta l'assistenza* ti chiede se includere il percorso
registrato, che ora copre sempre l'ultima ora. Puoi di nuovo scegliere la lingua dell’app in
*Impostazioni*. Su iPhone, la configurazione chiede ora fin dall’inizio l’accesso alla posizione e
la nuova autorizzazione, e spiega come consentire l’accesso alla posizione *Sempre*, necessario a
Soundscape per continuare a funzionare in tasca.

## Novità della versione 2.0

* **Annunci durante i viaggi in auto, autobus o treno.** Soundscape riconosce quando ti muovi a
  velocità sostenuta e descrive il viaggio anziché ciò che ti circonda immediatamente.
* **Avvisi quando attraversi corsi d'acqua e ferrovie.** Fiumi, canali, insenature e linee
  ferroviarie vengono annunciati mentre li attraversi, sia a piedi sia in viaggio.
* **Scegli quanto ti dice Soundscape.** La nuova impostazione *Dettaglio delle notifiche* rende
  Soundscape più discreto nei luoghi affollati, e *Luoghi da annunciare* ti permette di scegliere di
  quali tipi di luogo sentire parlare. Puoi cambiare il dettaglio con i pulsanti delle cuffie mentre
  cammini.
* **Sapere quanto dista il prossimo incrocio.** Gli incroci vengono annunciati a una distanza
  costante mentre ti avvicini, e la notifica ora dice quanto dista il bordo del marciapiede.
* **Cercare un tipo di luogo, o delle coordinate.** Cerca «farmacia» o «fermata dell'autobus» per
  trovare le più vicine, comunque si chiamino, oppure incolla delle coordinate, un link di una mappa
  o un Plus Code.
* **Pulsanti separati per Indicatori e Percorsi.** La schermata *Indicatori e Percorsi* con le sue
  due schede è stata divisa in una schermata *Indicatori* e una schermata *Percorsi*, ciascuna con
  il proprio pulsante nella schermata iniziale. La schermata Indicatori ha un pulsante *Nuovo* per
  salvare la tua posizione attuale o un luogo nelle vicinanze.
* **Aprire un luogo in un'altra app di mappe**, come Google Maps, dai dettagli della posizione o dagli
  elenchi.
* **Più informazioni dall'audiofaro nella schermata principale.** Ora mostra distanza e direzione, e
  ha azioni per lo screen reader per annunciare l'audiofaro, saperne di più o salvarlo come
  indicatore.
* **Indirizzi e nomi di luoghi migliori.** I luoghi privi di un indirizzo proprio ricevono ora la
  via e la zona in cui si trovano, i numeri civici vengono associati al lato corretto della strada e
  le fermate degli autobus in Gran Bretagna usano i nomi ufficiali.
* **Ventuno nuove lingue**, per un totale di 47. Anche questo sito di documentazione è tradotto.
* **Riattiva quando mi allontano.** Quando metti Soundscape in modalità Sospendi, il nuovo pulsante
  *Riattiva quando mi allontano* lo mette invece in modalità Posponi, e si riattiva da solo quando
  lasci il luogo.
* **Distanze più brevi e naturali**, con unità più grandi quando ti muovi velocemente.
* **Un'uscita più rapida.** *Esci da Soundscape* è ora in cima al menu principale.
* **Miglioramenti alle mappe offline**, tra cui l'aggiornamento di una mappa già scaricata e una
  mappa delle regioni disponibili su questo sito.
* **Molto lavoro sull'accessibilità** con TalkBack, in particolare nelle schermate introduttive.
* **Moltissime correzioni di arresti anomali e stabilità.**

Nella versione 2.0 è stato **rimosso** il controllo vocale. Vedi [Elementi
rimossi](#things-that-have-been-removed) più avanti per sapere cosa fare invece.

---

## Più in dettaglio

### Viaggiare in auto, autobus o treno

È la novità più grande per chi già usa l'app. In precedenza Soundscape aveva ben poco da dire una
volta saliti su un veicolo: continuava a descrivere l'ambiente immediato, il che a velocità
sostenuta si traduceva in un flusso di cose ormai superate.

Ora Soundscape si accorge che ti stai muovendo più velocemente del passo d'uomo e cambia ciò che ti
comunica. Non c'è nulla da attivare e tutto torna alla normalità da solo non appena rallenti o scendi
e prosegui a piedi.

Durante il viaggio sentirai:

* **Dove ti trovi**, di tanto in tanto: la strada su cui sei e la direzione di marcia, per esempio
  «In viaggio verso nord lungo la M8». Le strade con un numero vengono annunciate con il loro numero
  e Soundscape non riannuncia la stessa strada a ogni cambio di toponimo. Una strada viene nominata solo dopo che l'hai percorsa per un breve tratto, così una serie di svolte in un quartiere residenziale non porta una notifica a ogni angolo.
* **Città e paesi** verso cui ti dirigi, con la distanza, oltre a quelli da cui ti allontani o
  davanti a cui semplicemente passi.
* **Svincoli e uscite autostradali** quando li raggiungi. Solo quelli della carreggiata che stai percorrendo, non quelli di una strada vicina o della carreggiata opposta dell'autostrada.
* **Grandi punti di riferimento** mentre li superi, come parchi, ospedali, stadi e centri
  commerciali.
* **Fermate di autobus, tram e treno** mentre le superi. Soundscape cita solo le fermate sul tuo
  lato della strada, poiché quelle sul lato opposto servono la direzione contraria.
* **Fiumi, canali e ferrovie che attraversi.**
* **Gallerie**, il che spiega soprattutto perché Soundscape sta per ammutolire: al loro interno non
  c'è segnale GPS.

In **treno** Soundscape capisce che ti trovi su una ferrovia e non su una strada, e ti indica le
località che stai superando e quanta strada hai percorso dall'ultima stazione. Capirlo è più
difficile di quanto sembri, perché autostrade e linee ferroviarie corrono spesso affiancate per
chilometri: buona parte del lavoro di questa versione è servita proprio a non scambiare l'una per
l'altra.

Gli annunci ordinari per chi cammina (negozi vicini, attraversamenti stradali e così via) vengono
volutamente trattenuti durante il viaggio, e le distanze alle quali le cose vengono annunciate sono
molto ampliate, così da avvisarti prima che tu le abbia superate.

### Incroci

La domanda più frequente sulle notifiche degli incroci era a che distanza si trovi davvero
l'incrocio. Ora Soundscape te lo dice: «Incrocio a 30 metri». La distanza è misurata fino al bordo
del marciapiede della strada che stai per attraversare, non fino al centro dell'incrocio, perché è lì
che ti fermi davvero.

Anche il momento della notifica è più costante. Prima poteva arrivare a 45 metri o a 10 metri, senza
nulla che permettesse di distinguerli. Ora aspetta che l'incrocio sia a circa 30 metri, così la
distanza significa più o meno la stessa cosa ogni volta.

### Attraversare corsi d'acqua e ferrovie

Soundscape ora ti avvisa quando attraversi un fiume, un canale, un'insenatura, una baia o una linea
ferroviaria. Funziona sia a piedi sia in viaggio e comprende tanto il passaggio sotto quanto quello
sopra, così vengono descritti sia una passerella sia un sottopasso.

### Scegliere quanto ti dice Soundscape

La cosa che ci sentiamo dire più spesso su Soundscape è che parla troppo nei luoghi affollati come un
centro città. La sezione *Gestisci notifiche* delle *Impostazioni* ha ora tre impostazioni al posto
della vecchia lista di interruttori:

* **Dettaglio delle notifiche** può essere Silenzioso, Essenziale, Semplificato o Dettagliato.
  *Dettagliato* è quello che Soundscape ha sempre fatto, ed è il punto di partenza. *Semplificato*
  tralascia i sentieri minori e le strade di servizio e si ripete meno spesso. *Essenziale* annuncia
  solo strade, incroci e punti di riferimento. *Silenzioso* non fa nessuna notifica automatica, mentre
  audiofari, percorsi e pulsanti della schermata principale continuano a funzionare. Sostituisce il
  vecchio interruttore *Consenti notifiche*: se lo avevi disattivato, troverai il Dettaglio delle
  notifiche impostato su Silenzioso. I livelli valgono anche quando viaggi: *Semplificato* nomina meno spesso la strada che stai percorrendo, ed *Essenziale* nomina solo le strade principali e numerate e tralascia le fermate dell'autobus.
* **Strade e incroci** attiva o disattiva le notifiche sugli incroci e sulla strada in cui ti trovi.
* **Luoghi da annunciare** è un elenco da spuntare: Tutto, Punti di riferimento, Trasporto pubblico,
  Cibi e bevande, Generi alimentari e minimarket, Banche e sportelli bancomat oppure Nessun luogo.
  Spuntane quanti vuoi, per esempio punti di riferimento e fermate dell'autobus. I tuoi indicatori
  vengono sempre annunciati.

Il dettaglio giusto cambia mentre cammini, quindi non devi entrare nelle Impostazioni per
modificarlo. Premendo *Indietro* sulle cuffie il Dettaglio delle notifiche scende di un livello alla
volta, da Dettagliato a Semplificato, Essenziale e Silenzioso, e poi torna a Dettagliato. Il nuovo
livello viene detto ogni volta. Funziona in entrambe le modalità dei controlli di riproduzione, e
per questo i pulsanti delle cuffie sono cambiati un po':

* In *Modalità originale*, *Avanti* ora annuncia *Intorno a me* quando non c'è nessun percorso in
  corso, e *La mia posizione* non è più sui pulsanti. Durante un percorso, *Avanti* e *Indietro*
  continuano a passare da un waypoint all'altro.
* In modalità *Menu audio*, *Indietro* non torna più indietro nel menu. *Avanti* continua a
  scorrerlo e *Riproduci/Pausa* continua a selezionare. Indicatori e percorsi nel menu sono ora
  elencati per nome, e dopo averne avviato uno il menu torna all'inizio invece di lasciarti in fondo
  all'elenco.

### Ricerca

La barra di ricerca ora capisce più dei soli nomi di luoghi:

* **Tipi di luogo.** Cerca «farmacia», «bagno», «bancomat» e così via, nella tua lingua, e Soundscape
  elenca i luoghi più vicini di quel tipo, comunque si chiamino. I luoghi senza nome, come la maggior
  parte dei bagni e delle panchine, sono elencati per ciò che sono, con il loro indirizzo.
* **Coordinate, link di mappe e Plus Code.** Incolla una coppia di numeri, gradi e minuti, un link di
  Google Maps, Apple Mappe o OpenStreetMap, oppure un Plus Code, e Soundscape ti dà quel punto
  esatto. Una semplice coppia di numeri si può leggere nei due sensi, quindi quando entrambi hanno
  senso ti vengono proposti tutti e due, il più vicino per primo.
* **Ricerca offline.** La ricerca ora guarda sempre anche nelle mappe scaricate oltre che online,
  e trova così molti più luoghi senza nome. Se cerchi senza connessione a internet e non hai una
  mappa offline del luogo in cui ti trovi, Soundscape te lo dice invece di non trovare semplicemente
  nulla.

### Aprire un luogo in un'altra app

I dettagli della posizione hanno un nuovo pulsante, **Apri in un'app di mappe**, che elenca le app di
mappe e di navigazione del telefono. Spunta *Usa sempre questa app* e il pulsante diventa, per
esempio, *Apri in Google Maps*, e la apre subito; una pressione prolungata fa tornare l'elenco. Gli
elenchi *Luoghi nelle vicinanze* e *Indicatori* hanno anche le azioni per lo screen reader *Apri in…*
e *Condividi*.

### Indicatori e Percorsi

Indicatori e percorsi condividevano un'unica schermata, *Indicatori e Percorsi*, con una scheda per
ciascuno, ed era facile perdere di vista in quale scheda ti trovavi. Ora sono due schermate
separate, ciascuna con il proprio pulsante nella schermata iniziale: *Indicatori* e *Percorsi*,
subito sotto *Luoghi nelle vicinanze*.

Ogni schermata ha un pulsante *Nuovo* in alto a destra. Nella schermata Percorsi crea un percorso,
come prima. Nella schermata Indicatori è una novità: propone *Posizione attuale* e le categorie di
*Luoghi nelle vicinanze*, così puoi salvare un indicatore senza dover prima tornare alla schermata
iniziale per trovare il luogo. Gli screen reader annunciano i pulsanti come *Nuovo indicatore* e
*Nuovo Percorso*.

### L'audiofaro e gli indicatori

* L'audiofaro nella schermata principale ora mostra **distanza e direzione**, e uno screen reader lo
  legge per esempio come «Audiofaro su Milngavie Library, 390 metri, sud est». I percorsi mostrano
  allo stesso modo la distanza dal waypoint attuale.
* L'audiofaro ha tre **azioni per lo screen reader**: *Annuncia audiofaro* dice dove si trova,
  *Ulteriori informazioni* aggiunge l'indirizzo e *Aggiungi a indicatori* lo salva.
* Puoi di nuovo **spostare un indicatore** trascinando la mappa dalla schermata *Modifica
  indicatore*.

### Indirizzi e nomi di luoghi migliori

Molto lavoro è stato dedicato a far sì che Soundscape descriva i luoghi come farebbe una persona:

* I luoghi privi di un indirizzo proprio vengono ora descritti tramite la via e la zona in cui si
  trovano, anziché restare vaghi.
* I numeri civici vengono associati al lato corretto della strada. In precedenza un indirizzo poteva
  essere segnalato dal marciapiede opposto.
* L'indirizzo di un luogo non ripete più il nome del luogo stesso.
* Le fermate degli autobus in Gran Bretagna usano i nomi ufficiali del trasporto pubblico, di norma
  quelli che compaiono sugli orari e sul palo della fermata.
* I sentieri senza nome che costeggiano un fiume o un canale prendono ora il nome del corso d'acqua
  che seguono.
* Sentieri e strade senza nome sono descritti in modo più sensato e i termini usati sono tradotti
  correttamente anziché comparire in inglese.

### Lingue

Nella versione 2.0 sono state aggiunte ventuno nuove lingue: arabo, bengalese, bulgaro, catalano,
croato, ceco, hausa, ungherese, indonesiano, coreano, lituano, marathi, serbo, slovacco, sloveno, swahili,
tamil, telugu, thai, urdu e vietnamita. Queste lingue sono tutte in fase alfa e ci interessa molto
ricevere riscontri sulla loro accuratezza. In totale Soundscape è ora disponibile in 47 lingue e
anche questo sito di documentazione è stato tradotto.

L'arabo egiziano è confluito nell'arabo e il luganda è stato ritirato, poiché nessuno dei due aveva
testo tradotto sufficiente per essere utile.

Le traduzioni sono un lavoro collettivo e accogliamo volentieri il tuo aiuto, o le tue correzioni
quando qualcosa si legge male. Ogni stringa può essere migliorata su
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Modalità Sospendi

La modalità Sospendi ha un nuovo pulsante, ***Riattiva quando mi allontano***. Se lo scegli,
Soundscape passa in modalità Posponi: resta in silenzio finché non lasci la zona e poi si riattiva
da solo. È utile quando arrivi da qualche parte e vuoi silenzio fino alla prossima partenza.

### Distanze e voce

Le distanze pronunciate sono state accorciate e rese più naturali, e Soundscape passa ora a unità
più grandi quando ti muovi velocemente: miglia o chilometri anziché un lungo conteggio in piedi o
metri. Ogni lingua decide da sé come esprimere una distanza frazionaria, cosa che prima era forzata
in uno schema di stampo inglese.

### Mappe offline

Le mappe offline sono arrivate con la 1.0 e sono state costantemente migliorate:

* Una mappa scaricata può ora essere aggiornata sul posto quando è disponibile una versione più
  recente, dalla schermata dei dettagli dell'estratto.
* Le mappe inutilizzabili, per esempio un download danneggiato, vengono ora chiaramente segnalate
  anziché fallire in silenzio.
* I download sono più affidabili e la schermata mostra cosa sta accadendo mentre viene recuperato
  l'elenco delle mappe disponibili, anziché un indicatore di caricamento a schermo intero.
* Un download completato compare come completato solo quando è davvero pronto all'uso.
* Su questo sito è disponibile una
  [mappa delle regioni disponibili]({{ "/users/help-offline-map-extracts.html" | relative_url }}).

### Accessibilità

È stato svolto moltissimo lavoro sul comportamento degli screen reader, soprattutto nelle schermate
introduttive, dove in precedenza il focus finiva nel punto sbagliato. Tra gli altri miglioramenti:
una lettura migliore di dimensioni dei file e numeri decimali, suggerimenti corretti del tipo «tocca
due volte per...» nelle lingue che pongono il verbo in fondo e indicazioni sensate dove non ne era
stata impostata alcuna.

### Menu e navigazione

* **Esci da Soundscape** è ora la prima voce del menu principale anziché trovarsi più in basso.
* Il menu principale non lascia più visibile una striscia di schermo su un lato, che offriva a chi
  usa uno screen reader un'ulteriore area su cui toccare, fonte di confusione.
* Il gesto di ritorno di sistema non salta più un livello mentre sfogli le categorie in Luoghi nelle
  vicinanze.
* Il *tutorial audio* è stato rinominato **tutorial guidato**.
* Le impostazioni sono state riordinate e *Ripristina impostazioni predefinite* ora cancella davvero
  tutto.

### Stabilità

La versione 2.0 comprende un lungo elenco di correzioni di arresti anomali e blocchi, tra cui il
blocco dell'app sulla schermata iniziale, i blocchi al ripristino delle impostazioni, gli arresti
con una mappa scaricata danneggiata, gli arresti all'apertura dei dettagli di un percorso dalla
schermata principale, gli arresti al cambio di lingua e diversi problemi segnalati automaticamente
tramite il Play Store. Anche il comportamento all'avvio e rispetto alla batteria è stato reso più
robusto sui telefoni che chiudono in modo aggressivo le app in background.

### Elementi rimossi
{: #things-that-have-been-removed }

* **Il controllo vocale** è stato rimosso. Non ha mai funzionato in modo abbastanza affidabile da
  giustificarne il mantenimento e i tasti multimediali delle cuffie coprono in gran parte le stesse
  esigenze: vedi
  [Guida all'uso dei comandi multimediali]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape è anche pronto per i comandi vocali con Gemini su Android 16 e versioni successive, ma
  non funzioneranno finché Google non ne rilascerà il supporto in Gemini.

## Segnalarci un problema

Se qualcosa non va, ci farebbe piacere saperlo. Scrivi all'Help Desk all'indirizzo
<{{ site.support_email }}>, oppure chiedi su Slack se sei membro della STA.

Se un annuncio è stato sbagliato o non è arrivato, una registrazione del tuo viaggio ci aiuta
moltissimo: possiamo riprodurla e vedere esattamente su quali dati stava lavorando Soundscape. Le
istruzioni si trovano in
[Fornire una registrazione della posizione per il debug]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Una nota sull'iPhone

Tutto quanto precede riguarda l'app Android, ma vale la pena sapere dove è finito il resto del
lavoro di questa versione. Soundscape ora funziona anche su iPhone ed entrambe le app sono costruite
a partire dallo stesso codice condiviso: le stesse schermate, le stesse formulazioni e gli stessi
annunci. Una novità come gli annunci di viaggio descritti sopra arriva così su entrambe
contemporaneamente, anziché essere scritta due volte. Questa base comune spiega perché la 2.0 ha
richiesto tanto tempo ed è ciò che dovrebbe far arrivare più rapidamente le prossime versioni su
entrambe le piattaforme. L'app per iPhone è ora in beta pubblica tramite l'app TestFlight di Apple,
e chiunque può partecipare: installa TestFlight dall'App Store e apri
<https://testflight.apple.com/join/XFb7C5JN> sul tuo iPhone.
