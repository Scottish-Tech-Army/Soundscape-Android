---
title: Poznámky k vydání
layout: page
nav_order: 5
has_toc: false
lang: cs
permalink: /release-notes.html
machine-translated: true
---

# Poznámky k vydání

Soundscape 2.0 je velké vydání a nyní je na Androidu v produkční verzi.
Hlavní změnou je,
že Soundscape má nyní co užitečného říci i tehdy, když cestujete autem, autobusem nebo vlakem, a
nejen když jdete pěšky. Přibyla také spousta drobnější práce na tom, jak jsou popisována místa,
dvacet jedna nových jazyků a dlouhý seznam oprav.

Poznámky ke starším verzím najdete na stránce
[Poznámky k vydání pro 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Změny ve verzi 2.0.136

Toto jsou změny od předchozí produkční verze 2.0.120.

* **Soundscape vás při otevření upozorní, když nefunguje poloha**, a řekne, proč vám nemůže sdělit,
  co je kolem vás: například proto, že nemá povoleno používat vaši polohu, nebo proto, že je poloha
  v telefonu vypnutá. Upozornění přečte vaše čtečka obrazovky, nebo ho vysloví Soundscape, pokud
  žádnou nepoužíváte. Na iPhonu vás upozorní také na to, že hlášení po uzamčení telefonu ustanou.
* **Nová obrazovka *Řešení potíží* v hlavní nabídce** ukazuje, zda má Soundscape potřebná oprávnění
  a nastavení telefonu; klepnutím na položku, která není v pořádku, ji můžete napravit. Obrazovka
  také ukazuje, jak přesná je vaše poloha, přehraje zkušební zprávu, abyste mohli zkontrolovat zvuk,
  a obsahuje *Kontaktovat podporu*. *Obnovit výchozí nastavení* je nyní zde místo v *Nastavení*.
* **Při chůzi Soundscape říká, kterým směrem jdete po silnici před vámi**, například *Vpředu Moor
  Road, jdete na sever*.
* **Místa jsou popsána přesněji.** Hospoda už není popsána jako *Obchod s alkoholem* ani nabíjecí
  stanice jako *Čerpací stanice*. Popsáno je mnohem více druhů míst, například únikové hry a výdejní
  boxy, a branky, přelezy a závory mají jasnější názvy.
* **Hlásí se farmy.** Na menších silnicích vám Soundscape řekne o farmách, které mají název, když
  kolem nich projíždíte ve vozidle. Farma bez názvu se nyní nazývá *Farma*, a to při chůzi i v
  *Kolem mě* a *Přede mnou*.
* **Nové nastavení *Režim směrů***, které nahrazuje *Režim relativních směrů*. Výchozí volba
  *Světové strany* funguje jako dřív: *Kolem mě*, *Přede mnou* a *Značky v okolí* udávají světové
  strany a automatická hlášení používají vlevo, vpravo a rovně. Když zvolíte *Ciferník hodin*,
  *Stupně* nebo *Vlevo/vpravo*, platí to nyní i pro *Kolem mě*, *Přede mnou* a *Značky v okolí*,
  nejen pro automatická hlášení. Směr, kterým se pohybujete, se vždy udává jako světová strana.
* **Vrátily se tři zvuky z původní aplikace Soundscape**: zvuk při spuštění nebo probuzení
  Soundscape, zvuk při ztlumení majáku a zvuk předtím, než vám Soundscape řekne, která cesta je před
  vámi nebo po které cestě jedete.
* ***Moje poloha* oznamuje číslo domu nebo místo v okolí ze směru, kde se nachází**, a ne z místa,
  kde stojíte, takže uslyšíte, na které straně je.
* ***Moje poloha* odpoví dříve**, když je internetové připojení pomalé a telefon už adresu zná.
* **Opravy majáku.** Maják, který utichl, se znovu ozve, když zrušíte ztlumení, nebo po telefonním
  hovoru či výměně sluchátek. Nový maják nebo trasa vždy začíná neztlumená, i když jste ten
  předchozí ztlumili. Rychlé mačkání tlačítek další nebo předchozí na trase už nenechá hrát špatný
  maják a *Zastavit maják* ze zkratky nebo hlasového asistenta nyní maják odstraní i z domovské
  obrazovky.
* **Na Androidu už se hlášení neusekávají**, když vytížený telefon vytváří řeč pomalu. Kvůli tomu
  také někdy nezaznělo další hlášení.
* **Na Androidu se hlášení už neztratí**, když telefon právě ukončil hlasový modul, aby uvolnil
  paměť, a dokáže ho rychle znovu spustit.
* **Na Androidu už hlášení neutichnou na několik minut**, když hlasový modul telefonu nezačne
  mluvit.
* Na Androidu byl opraven pád, ke kterému mohlo dojít při odpojení sluchátek nebo jiného zvukového
  zařízení.
* Na iPhonu už aplikace nespadne při otevření *Nastavení* poté, co jste tam změnili některé
  přepínače.
* ***Značka byla vytvořena* a *Trasa byla vytvořena* se znovu vyslovuje**, když uložíte značku nebo
  trasu.
* **Při hledání adresy je nejbližší výsledek na prvním místě**, když má stejnou adresu více obcí.
* **Názvy míst.** Místo se nazývá svým názvem ve vašem jazyce, potom anglickým názvem, pokud se váš
  jazyk píše latinkou, a jinak místním názvem. Automaticky vytvořené přepisy do latinky se už
  nepoužívají.
* **Offline mapy lze sdílet s dalšími lidmi**, kteří si je nainstalují, aniž by cokoli stahovali.
  Kdy se to hodí a jak na to, se dočtete v části [Sdílení offline map](#sharing-offline-maps).
* **Podrobnosti o offline mapě ukazují datum jejího vytvoření**, takže můžete mapu v telefonu
  porovnat s nejnovější.
* **Offline mapy uvádějí, co pokrývají**: město a okolí, celý stát federace nebo provincii, nebo
  celou zemi. Některé, například Québec a New York, mají stejný název jako město, které v nich leží.
* **Hlášení a názvy míst jsou ve většině jazyků srozumitelnější**, s mnoha opravami gramatiky a
  formulací. Většina z nich vznikla pomocí AI a rodilý mluvčí je nezkontroloval, takže pokud něco
  zní špatně, dejte nám vědět přes *Kontaktovat podporu*.

### Sdílení offline map {#sharing-offline-maps}

S offline mapou funguje Soundscape bez připojení k internetu. Dosud si každý musel stáhnout vlastní.
Teď může mapu stáhnout jeden člověk a předat ji ostatním, což se hodí, když:

* si někdo mapy stáhnout nemůže, protože má pomalé nebo nespolehlivé připojení nebo se nedostane na
  náš server
* jsou mobilní data drahá nebo omezená: mapu lze poslat přímo do telefonu v okolí, aniž by se nějaká
  spotřebovala
* skupina jede na stejné místo a mapu stačí stáhnout jen jednomu z ní.

Chcete-li předat staženou mapu někomu jinému, otevřete *Offline mapy*, vyberte mapu a pak vyberte
*Sdílet offline mapu*. Soubory s mapami bývají pro e-mail příliš velké, ale lze je poslat v mnoha
aplikacích pro zasílání zpráv nebo přímo do telefonu v okolí. Na telefonech s Androidem uloží
*Uložit kopii* soubor tam, kam si zvolíte, například na USB disk.

Mapu do telefonu v okolí pošlete na Androidu pomocí Quick Share a na iPhonu pomocí AirDropu. Na
iPhonu můžete mapu z možností sdílení také uložit do aplikace Soubory.

Pokud offline mapu stáhnout nemůžete, může vám soubor s mapou poslat někdo, kdo to dokáže, například
v aplikaci pro zasílání zpráv. Mapu nainstalujete tak, že otevřete *Offline mapy*, vyberete
*Importovat offline mapu ze souboru* a zvolíte soubor.

Soubor můžete v Soundscape otevřít i přímo z aplikace, ve které jste ho dostali. Mapy lze sdílet
mezi Androidem a iPhonem, ale oba potřebují tuto nebo novější verzi Soundscape.

## Změny mezi verzemi 2.0.95 a 2.0.120

Opravili jsme několik problémů nahlášených od verze 2.0.95 a hlášení jsou spolehlivější a adresy
přesnější:

* Hlášení při chůzi začínají dříve, když vystoupíte z autobusu nebo z auta, a Soundscape rychleji
  pozná, že váš vlak odjel ze stanice.
* Hlášení křižovatek jsou srozumitelnější a přesnější, i když jdete po chodníku, který je v mapě
  zakreslen odděleně od silnice. Dvě křižovatky pár metrů od sebe, které vedou na stejné místo, se
  teď ohlásí jen jednou.
* Soundscape vám řekne, když cesta končí u brány, kterou nelze projít.
* Cesty kolem nádraží se popisují lépe, například *Cesta do Nástupiště*, a společné stezky pro
  chodce a cyklisty, třeba vlečné stezky podél kanálů, se ohlásí, když na ně vstoupíte, místo aby se
  braly jako chodník u silnice.
* *Moje poloha* už při slabém připojení k síti nemlčí.
* Opravili jsme problém se stahováním offline map.
* Cesty na křižovatce se vždy popisují popořadě zleva doprava.
* Čísla domů se najdou spolehlivěji, když adresa píše ulici jinak než mapa, například s diakritikou
  nebo bez ní nebo ve zkrácené podobě.
* Řeky zmapované jako vodní plocha se uvádějí názvem řeky.
* Přibyla litevština a mnoho překladů nyní správně popisuje nepojmenovanou železniční nebo
  tramvajovou trať, místo aby jmenovaly vlak nebo tramvaj.

Některé věci fungují trochu jinak. Soundscape teď může pomocí krokoměru ve vašem telefonu poznat,
kdy jdete pěšky, takže dříve zjistí, že jste vystoupili z vozidla nebo se zastavili; při prvním
otevření této verze budete požádáni o nové oprávnění *Fyzická aktivita* (na iPhonu *Pohyb a
kondice*). Hlasy jsou nyní seskupené podle jazyka, klepnutím na hlas přehrajete ukázku a volba
*Automaticky* použije výchozí hlas pro váš jazyk. Položka nabídky *Sdílet záznam cesty* zmizela:
když je zapnuto *Povolit záznam cesty*, *Kontaktovat podporu* se zeptá, zda připojit vaši
zaznamenanou cestu, která teď vždy pokrývá poslední hodinu. Jazyk aplikace si opět můžete zvolit v
*Nastavení*. Na iPhonu nastavení nyní hned na začátku žádá o přístup k poloze a nové oprávnění a
vysvětluje, jak povolit přístup k poloze *Vždy*, který Soundscape potřebuje, aby fungoval v kapse.

## Novinky ve verzi 2.0

* **Hlášení při cestě autem, autobusem nebo vlakem.** Soundscape pozná, že se pohybujete rychlostí,
  a popisuje vaši cestu místo bezprostředního okolí.
* **Upozornění při překonávání vodních toků a železnic.** Řeky, kanály, zálivy a železniční tratě
  jsou ohlašovány, když je překračujete — pěšky i za jízdy.
* **Zvolte, kolik toho Soundscape říká.** Nové nastavení *Podrobnost hlášení* ztiší Soundscape na
  rušných místech a v *Místech k ohlašování* si vyberete, o jakých druzích míst chcete slyšet.
  Podrobnost můžete měnit tlačítky na sluchátkách i za chůze.
* **Víte, jak daleko je další křižovatka.** Křižovatky se ohlašují ve stálé vzdálenosti, když se k
  nim blížíte, a hlášení teď říká, jak daleko je obrubník.
* **Hledejte druh místa nebo souřadnice.** Vyhledejte „lékárna“ nebo „autobusová zastávka“ a najdete
  ty nejbližší, ať se jmenují jakkoli, nebo vložte souřadnice, odkaz na mapu či Plus Code.
* **Samostatná tlačítka pro Značky a Trasy.** Obrazovka *Značky a trasy* se dvěma kartami byla
  rozdělena na obrazovku *Značky* a obrazovku *Trasy*, každou s vlastním tlačítkem na domovské
  obrazovce. Obrazovka Značky má tlačítko *Nová* pro uložení vaší aktuální polohy nebo místa v
  okolí.
* **Otevřete místo v jiné mapové aplikaci**, třeba v Mapách Google, z podrobností o místě nebo ze
  seznamů.
* **Víc z majáku na domovské obrazovce.** Nyní ukazuje vzdálenost a směr a má akce pro čtečku
  obrazovky, kterými maják ohlásíte, zjistíte o něm víc nebo ho uložíte jako značku.
* **Lepší adresy a názvy míst.** Místa bez vlastní adresy nyní dostávají ulici a oblast, v níž leží,
  čísla popisná jsou přiřazena ke správné straně ulice a autobusové zastávky ve Velké Británii
  používají své oficiální názvy.
* **Dvacet jedna nových jazyků**, celkem tedy 47. Přeložen byl i tento dokumentační web.
* **Probudit při odchodu.** Když Soundscape přepnete do režimu spánku, nové tlačítko *Probudit při
  odchodu* jej místo toho přepne do režimu dřímání a aplikace se sama probudí, jakmile odejdete.
* **Kratší, přirozenější vzdálenosti**, s většími jednotkami, když se pohybujete rychle.
* **Rychlejší cesta ven.** *Ukončit Soundscape* je nyní na začátku hlavní nabídky.
* **Vylepšení offline map**, včetně aktualizace již stažené mapy a mapy dostupných oblastí na tomto
  webu.
* **Hodně práce na přístupnosti** s TalkBackem, zejména u úvodních obrazovek.
* **Velmi mnoho oprav pádů a stability.**

Ve verzi 2.0 bylo **odstraněno** hlasové ovládání. Co dělat místo toho, najdete níže v části
[Odstraněné funkce](#things-that-have-been-removed).

---

## Podrobněji

### Cestování autem, autobusem nebo vlakem

Jde o největší novinku pro stávající uživatele. Dříve měl Soundscape jen velmi málo co říci, jakmile
jste nasedli do vozidla: dál popisoval vaše bezprostřední okolí, což při rychlosti znamenalo proud
věcí, kolem kterých jste už dávno projeli.

Soundscape nyní pozná, že se pohybujete rychleji než chůzí, a mění to, co vám sděluje. Není třeba nic
zapínat a jakmile zpomalíte nebo vystoupíte a jdete pěšky, vše se samo vrátí do normálu.

Během cesty uslyšíte:

* **Kde jste**, čas od času — silnici, po níž jedete, a směr jízdy, například „Jízda na sever po
  M8“. Silnice s číslem jsou ohlašovány svým číslem a Soundscape neopakuje tutéž silnici pokaždé,
  když se změní název ulice. Silnice se ohlásí až poté, co po ní ujedete kus cesty, takže série odboček v obytné čtvrti nepřinese hlášení na každém rohu.
* **Města a vesnice**, k nimž míříte, se vzdáleností, i ty, od nichž se vzdalujete nebo které jen
  míjíte.
* **Dálniční křižovatky a sjezdy**, jakmile k nim dojedete. Jen ty na jízdním pásu, po kterém jedete – ne na silnici, kolem které projíždíte, ani na druhé straně dálnice.
* **Velké orientační body**, které míjíte, například parky, nemocnice, stadiony a obchodní centra.
* **Autobusové, tramvajové a vlakové zastávky**, které míjíte. Soundscape zmiňuje jen zastávky na
  vaší straně silnice, protože ty na protější straně slouží opačnému směru.
* **Řeky, kanály a železnice, které překračujete.**
* **Tunely**, což hlavně vysvětluje, proč Soundscape za chvíli ztichne — uvnitř není signál GPS.

Ve **vlaku** Soundscape rozpozná, že jste na železnici, a ne na silnici, a řekne vám, kolem jakých
obcí projíždíte a jakou vzdálenost jste ujeli od poslední stanice. Zjistit to je těžší, než to zní,
protože dálnice a železniční tratě jsou často stavěny vedle sebe celé kilometry, takže značná část
práce v tomto vydání šla do toho, aby se jedno nezaměňovalo za druhé.

Běžná hlášení pro chodce — obchody v okolí, přechody a tak dále — jsou během jízdy záměrně zadržena a
vzdálenosti, na nichž se věci ohlašují, byly výrazně prodlouženy, abyste se o něčem dozvěděli dříve,
než to minete.

### Křižovatky

Nejčastější otázka k hlášení křižovatek byla, jak daleko ta křižovatka vlastně je. Soundscape vám to
teď řekne: „Křižovatka 30 metrů daleko“. Vzdálenost se měří k obrubníku ulice, kterou se chystáte
přejít, ne ke středu křižovatky, protože tam se skutečně zastavíte.

Hlášení také přichází na stálejším místě. Dříve mohlo zaznít 45 metrů předem, nebo 10 metrů předem, a
nebylo jak to rozlišit. Teď počká, až je křižovatka asi 30 metrů daleko, takže vzdálenost znamená
pokaždé zhruba totéž.

### Překonávání vodních toků a železnic

Soundscape vám nyní řekne, když překračujete řeku, kanál, záliv, zátoku nebo železniční trať. Funguje
to pěšky i za jízdy a zahrnuje jak průchod pod, tak nad, takže je popsána jak lávka, tak podchod.

### Zvolte, kolik toho Soundscape říká

Nejčastěji o Soundscape slýcháme, že na rušných místech, jako je centrum města, mluví příliš. Oddíl
*Spravovat hlášení* v *Nastavení* má teď místo starého seznamu přepínačů tři nastavení:

* **Podrobnost hlášení** je Bez zvuku, Základní, Zjednodušený nebo Podrobný. *Podrobný* je to, co Soundscape
  dělal vždycky, a je výchozí. *Zjednodušený* vynechává menší cesty a obslužné komunikace a méně se
  opakuje. *Základní* ohlašuje jen ulice, křižovatky a orientační body. *Bez zvuku* nedělá žádná
  automatická hlášení, zatímco majáky, trasy a tlačítka na domovské obrazovce dál fungují. Nahrazuje
  starý přepínač *Povolit hlášení*; pokud jste ho měli vypnutý, najdete Podrobnost hlášení nastavenou
  na Bez zvuku. Úrovně platí i při jízdě: *Zjednodušený* ohlašuje silnici, po které jedete, méně často a *Základní* jmenuje jen hlavní a číslované silnice a vynechává autobusové zastávky.
* **Ulice a křižovatky** zapíná nebo vypíná hlášení o křižovatkách a o ulici, na které jste.
* **Místa k ohlašování** je seznam k zaškrtnutí: Vše, Orientační body, Veřejná doprava, Jídlo a pití,
  Potraviny a smíšené zboží, Banky a bankomaty nebo Žádná místa. Zaškrtněte jich, kolik chcete,
  například orientační body a autobusové zastávky. Vaše značky se ohlašují vždy.

Vhodná podrobnost se za chůze mění, takže kvůli ní nemusíte chodit do Nastavení. Stisknutím
*Předchozí* na sluchátkách snížíte podrobnost hlášení vždy o jeden stupeň, z Podrobného přes Zjednodušený
a Základní na Bez zvuku a pak zase zpět na Podrobný. Nový stupeň se pokaždé ohlásí. Funguje to v obou
režimech ovládání médií, a proto se tlačítka sluchátek trochu změnila:

* V *Původním režimu* teď *Další* ohlásí *Kolem mě*, když se nepřehrává žádná trasa, a *Moje poloha*
  už na tlačítkách není. Při přehrávání trasy *Další* a *Předchozí* dál přecházejí mezi trasovými
  body.
* V režimu *Zvukové menu* se *Předchozí* už nevrací v menu zpět. *Další* jím dál prochází a
  *Přehrát/Pozastavit* dál vybírá. Značky a trasy jsou teď v menu seřazené podle názvu a po spuštění
  jedné z nich se menu vrátí na začátek, místo aby vás nechalo hluboko v seznamu.

### Vyhledávání

Vyhledávací pole teď rozumí víc než jen názvům míst:

* **Druhy míst.** Vyhledejte ve svém jazyce „lékárna“, „toaleta“, „bankomat“ a podobně a Soundscape
  vypíše nejbližší místa tohoto druhu, ať se jmenují jakkoli. Místa bez názvu, jako většina toalet a
  laviček, jsou uvedena podle toho, čím jsou, i s adresou.
* **Souřadnice, odkazy na mapy a Plus Codes.** Vložte dvojici čísel, stupně a minuty, odkaz z Map
  Google, Map Apple nebo OpenStreetMap, případně Plus Code, a Soundscape vám dá přesně to místo.
  Samotnou dvojici čísel lze číst oběma směry, takže když dávají smysl oba, dostanete oba, bližší
  první.
* **Vyhledávání offline.** Vyhledávání se teď vždy dívá i do stažených map, nejen online, a najde tak
  mnohem víc míst bez názvu. Pokud hledáte bez připojení k internetu a nemáte offline mapu místa, kde
  jste, Soundscape vám to řekne, místo aby prostě nic nenašel.

### Otevření místa v jiné aplikaci

Podrobnosti o místě mají nové tlačítko **Otevřít v mapové aplikaci**, které vypíše mapové a navigační
aplikace ve vašem telefonu. Zaškrtněte *Vždy používat tuto aplikaci* a tlačítko se změní například na
*Otevřít v aplikaci Mapy Google* a otevře ji hned; dlouhé stisknutí vrátí seznam. Seznamy *Místa v
okolí* a *Značky* mají také akce pro čtečku obrazovky *Otevřít v aplikaci…* a *Sdílet*.

### Značky a trasy

Značky a trasy dříve sdílely jednu obrazovku, *Značky a trasy*, s kartou pro každou z nich, a snadno
se stalo, že jste ztratili přehled, na které kartě jste. Nyní jsou to dvě samostatné obrazovky,
každá s vlastním tlačítkem na domovské obrazovce: *Značky* a *Trasy*, hned pod *Místa v okolí*.

Každá obrazovka má v pravém horním rohu tlačítko *Nová*. Na obrazovce Trasy vytvoří trasu, stejně
jako dříve. Na obrazovce Značky je nové: nabídne *Aktuální poloha* a kategorie *Místa v okolí*,
takže značku uložíte, aniž byste se museli vracet na domovskou obrazovku a místo nejdřív hledat.
Čtečky obrazovky tlačítka ohlašují jako *Nová značka* a *Nová trasa*.

### Maják a značky

* Maják na domovské obrazovce teď ukazuje svou **vzdálenost a směr** a čtečka obrazovky ho přečte
  například jako „Maják na Milngavie Library, 390 metrů, jihovýchod“. Trasy stejně ukazují vzdálenost
  k aktuálnímu trasovému bodu.
* Maják má tři **akce pro čtečku obrazovky**: *Ohlásit maják* řekne, kde je, *Další informace* přidá
  adresu a *Přidat do značek* ho uloží.
* **Značku můžete znovu přesunout** tažením mapy na obrazovce *Upravit značku*.

### Lepší adresy a názvy míst

Hodně práce bylo vloženo do toho, aby Soundscape popisoval místa tak, jak by to udělal člověk:

* Místa bez vlastní adresy jsou nyní popsána ulicí a oblastí, v níž leží, místo aby zůstala neurčitá.
* Čísla popisná jsou přiřazena ke správné straně ulice. Dříve mohla být adresa hlášena z protějšího
  chodníku.
* Adresa místa už neopakuje název samotného místa.
* Autobusové zastávky ve Velké Británii používají oficiální názvy veřejné dopravy, obvykle ty z
  jízdního řádu a z označníku zastávky.
* Nepojmenované pěšiny vedoucí podél řeky nebo kanálu jsou nyní pojmenovány podle vody, kterou
  sledují.
* Cesty a silnice bez názvu jsou popsány rozumněji a slova pro ně použitá jsou řádně přeložena místo
  toho, aby se objevovala anglicky.

### Jazyky

Ve verzi 2.0 přibylo dvacet jedna nových jazyků: arabština, bengálština, bulharština, katalánština,
chorvatština, čeština, hauština, maďarština, indonéština, korejština, litevština, maráthština, srbština,
slovenština, slovinština, svahilština, tamilština, telugština, thajština, urdština a vietnamština.
Všechny tyto jazyky jsou ve fázi alfa a velmi stojíme o zpětnou vazbu k jejich přesnosti. Celkem je
nyní Soundscape dostupný ve 47 jazycích a přeložen byl i tento dokumentační web.

Egyptská arabština byla sloučena s arabštinou a lugandština byla stažena, protože ani jedna neměla
dost přeloženého textu, aby byla užitečná.

Překlady jsou dílem komunity a rádi uvítáme vaši pomoc nebo opravy tam, kde se něco čte špatně.
Jakýkoli text lze zlepšit na
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Režim spánku

Režim spánku má nové tlačítko ***Probudit při odchodu***. Když ho vyberete, Soundscape přejde do
režimu dřímání: zůstane potichu, dokud neopustíte oblast, a pak se sám probudí. To se hodí, když
někam dorazíte a chcete klid, dokud se zase nevydáte na cestu.

### Vzdálenosti a řeč

Vyslovované vzdálenosti byly zkráceny a znějí přirozeněji a Soundscape nyní přechází na větší
jednotky, když se pohybujete rychle — míle nebo kilometry místo dlouhého počítání ve stopách či
metrech. Každý jazyk sám rozhoduje, jak vyslovit zlomkovou vzdálenost, což bylo dříve vtěsnáno do
anglicky utvářeného vzorce.

### Offline mapy

Offline mapy přišly s verzí 1.0 a jsou soustavně vylepšovány:

* Staženou mapu lze nyní aktualizovat na místě, jakmile je k dispozici novější verze, z obrazovky
  s podrobnostmi výřezu.
* Mapy, které nelze použít — například poškozené stažení — jsou nyní zřetelně označeny, místo aby
  selhaly potichu.
* Stahování je spolehlivější a obrazovka ukazuje, co se děje, zatímco se načítá seznam dostupných
  map, místo indikátoru přes celou obrazovku.
* Dokončené stažení se jako dokončené zobrazí až tehdy, když je skutečně připraveno k použití.
* Na tomto webu je
  [mapa dostupných oblastí]({{ "/users/help-offline-map-extracts.html" | relative_url }}).

### Přístupnost

Velké množství práce bylo věnováno chování čteček obrazovky, zejména na úvodních obrazovkách, kde
zaměření dříve skákalo na nesprávné místo. Mezi další vylepšení patří lepší čtení velikostí souborů a
desetinných čísel, správné nápovědy typu „dvojitým klepnutím...“ v jazycích, které kladou sloveso na
konec, a smysluplné nápovědy tam, kde žádné nastaveny nebyly.

### Nabídky a navigace

* **Ukončit Soundscape** je nyní první položkou hlavní nabídky, místo aby byla někde níže.
* Hlavní nabídka už nenechává po straně vidět pruh obrazovky, který uživatelům čteček dával matoucí
  další plochu ke klepnutí.
* Systémové gesto zpět už nepřeskakuje úroveň, když procházíte kategorie v Místech v okolí.
* *Zvukový průvodce* má nový název: **Průvodce aplikací**.
* Nastavení bylo uklizeno a *Obnovit výchozí nastavení* nyní správně vymaže vše.

### Stabilita

Verze 2.0 obsahuje dlouhý seznam opravených pádů a zamrznutí, mimo jiné zamrznutí aplikace na úvodní
obrazovce, zamrznutí při obnovování nastavení, pády při poškozené stažené mapě, pády při otevírání
podrobností trasy z domovské obrazovky, pády při změně jazyka a několik problémů hlášených
automaticky přes Obchod Play. Chování ohledně baterie a spouštění bylo rovněž zpevněno na telefonech,
které agresivně ukončují aplikace na pozadí.

### Odstraněné funkce
{: #things-that-have-been-removed }

* **Hlasové ovládání** bylo odstraněno. Nikdy nefungovalo dost spolehlivě na to, aby stálo za
  zachování, a multimediální tlačítka na sluchátkách pokrývají z velké části totéž — viz
  [Nápovědu k používání multimediálních tlačítek]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape je také připravený na hlasové příkazy přes Gemini v Androidu 16 a novějším, ty ale
  nebudou fungovat, dokud Google jejich podporu v Gemini nezveřejní.

## Jak nám nahlásit problém

Pokud něco není v pořádku, rádi se to dozvíme. Napište na Help Desk na adresu
<{{ site.support_email }}> nebo se zeptejte na Slacku, jste-li členem STA.

Pokud bylo hlášení chybné nebo nepřišlo, záznam vaší cesty nám nesmírně pomůže — můžeme jej přehrát a
přesně vidět, z čeho Soundscape vycházel. Pokyny najdete v části
[Poskytnutí záznamu polohy pro ladění]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Poznámka k iPhonu

Vše výše uvedené se týká aplikace pro Android, ale stojí za to vědět, kam šel zbytek práce v tomto
vydání. Soundscape nyní běží i na iPhonu a obě aplikace jsou sestaveny ze stejného sdíleného kódu —
stejné obrazovky, stejné formulace a stejná hlášení. Novinka jako výše popsaná cestovní hlášení se
tak dostane do obou naráz, místo aby byla psána dvakrát. Tento společný základ je důvodem, proč
verze 2.0 trvala tak dlouho, a měl by zajistit, aby budoucí vydání přicházela rychleji na obě
platformy. Aplikace pro iPhone je teď ve veřejné betě přes aplikaci TestFlight od Applu a připojit
se může kdokoli: nainstalujte si TestFlight z App Storu a na iPhonu otevřete
<https://testflight.apple.com/join/XFb7C5JN>.
