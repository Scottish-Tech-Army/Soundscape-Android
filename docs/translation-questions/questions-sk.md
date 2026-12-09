---
title: "Slovenčina"
layout: default
nav_exclude: true
search_exclude: true
permalink: /translation-questions/questions-sk/
content_lang: sk
---

# Slovenský preklad Soundscape — niekoľko otázok

> Odpovede pošlite e-mailom na **{{ site.support_email }}** a do predmetu uveďte jazyk.


*Slovak translation — questions for native-speaker reviewers. English glosses
in italics are for the maintainer.*

Dobrý deň a ďakujeme, že ste ochotní sa na to pozrieť.

Slovenský preklad vznikol bez pomoci rodeného hovoriaceho. Prvé odpovede od
rodeného hovoriaceho sme už dostali a zapracovali (pozri nižšie), ostalo však
niekoľko otázok, pri ktorých je váš názor veľmi cenný. **Aplikáciu nemusíte
poznať ani inštalovať:** pri každej otázke nájdete, kedy text zaznie, ako znie
po anglicky a ako znie teraz po slovensky.

## Čo je Soundscape?

Soundscape je bezplatná aplikácia do telefónu pre nevidiacich a slabozrakých.
Používa sa počas chôdze, so slúchadlami, telefón býva často vo vrecku. Nenaviguje
krok za krokom ako navigácia („odbočte vľavo“), ale nahlas hovorí, čo je
v blízkosti, aby sa človek mohol orientovať sám.

Niekoľko pojmov, ktoré sa v otázkach objavujú:

- **Oznámenie** *(callout)*: krátka hovorená správa o niečom, okolo čoho práve
  idete, napríklad „Kaviareň“, „Chodník vedľa Hlavná ulica“ alebo „Smerujete na
  sever po Hlavná ulica“. Znie priestorovo, zo smeru, kde sa daná vec nachádza.
- **Zvukový navádzač** *(audio beacon)*: keď si zvolíte cieľ, v slúchadlách znie
  pravidelný, opakujúci sa zvuk zo smeru cieľa. Keď sa otočíte, zvuk sa „posunie“,
  takže k cieľu môžete dôjsť podľa sluchu.
- **Značka** a **trasa** *(marker, route)*: uložené miesta a ich postupnosť, ktorou
  vás zvukový navádzač prevedie jedno po druhom.

Nevidiaci ovládajú telefón pomocou **čítačky obrazovky** (TalkBack v Androide,
VoiceOver na iPhone): každé tlačidlo a každý text číta syntetický hlas. Texty
aplikácie sa preto takmer vždy *počúvajú*, nie čítajú, a často v pouličnom hluku.
Najdôležitejšie je, aby boli krátke, zrozumiteľné a prirodzené na počúvanie.

Pojmy sú podrobnejšie opísané (po anglicky)
[na tejto stránke]({{ "/developers/translation-terminology.html" | relative_url }}).

## Čo sme už rozhodli *(Settled, 2026-12-09)*

Na základe odpovedí rodeného hovoriaceho:

- *Callout* = **oznámenie** (predtým „hlásenie“), napríklad „Automatické
  oznámenia“.
- *Audio beacon* = **zvukový navádzač** (predtým „zvukový maják“).
- *Snoozing* = **Stíšené** (predtým „Drieme“).
- *Facing north* = **Smerom na sever** (predtým „Čelom na sever“).
- *You're ready!* = **Všetko je pripravené!** (predtým „Ste pripravení!“).
- Pokyn VoiceOveru: „Ak chcete stlmiť zvukový navádzač, dvakrát ťuknite“.
- Aplikácia všade vyká.
- *Crosswalk* zostáva **priechod pre chodcov**, ako v zákone o cestnej premávke.

## Ako odpovedať

Stačí odpovedať e-mailom a uviesť čísla otázok („Q1: povedal(a) by som…“). Nie je
potrebné odpovedať na všetko. Ak je niečo v poriadku, napíšte „OK“, aj to veľmi
pomôže.

---

### Q1 — Dve stredné úrovne podrobnosti *(Simplified / Essential)*

**Kedy to zaznie:** v nastaveniach, kde sa podľa sluchu vyberá, koľko aplikácia
cestou hovorí, a pri prepínaní tlačidlom na slúchadlách, keď aplikácia povie
názov novej úrovne.

**Po anglicky:** „Detailed / Simplified / Essential / Silent“

**Ako to znie teraz:** Podrobný / Zjednodušený / Základný / Bez zvuku.
Zjednodušený vynecháva menšie chodníky a obslužné cesty a menej sa opakuje;
Základný ohlasuje len ulice, križovatky a orientačné body.

**Čím si nie sme istí:** rodený hovoriaci nám napísal, že „Zjednodušený“
a „Základný“ majú veľmi blízky význam a v pouličnom hluku sa ťažko rozlišujú.
Iné názvy však nenavrhol.

**Otázka:** ktorú dvojicu by ste použili pre tieto dve úrovne?

- „**Stredný**“ / „**Základný**“
- „**Zjednodušený**“ / „**Len to hlavné**“
- „**Bežný**“ / „**Minimálny**“
- vlastný návrh

### Q2 — Sloveso k slovu „oznámenie“ *(the verb "call out")*

**Kedy to zaznie:** v pomocníkovi a v nastaveniach, napríklad „Keď kráčate,
Soundscape ohlasuje ulice, križovatky a miesta vo vašom okolí.“, v nastavení
„Miesta na ohlasovanie“ a v zvukovom menu „Ohlásiť navádzač“.

**Po anglicky:** „As you walk, Soundscape calls out streets, intersections and
places near you.“, „Places to Call Out“, „Call out Beacon“.

**Ako to znie teraz:** podstatné meno je teraz „oznámenie“, sloveso však zostalo
„ohlasovať / ohlásiť“.

**Čím si nie sme istí:** či sa majú podstatné meno a sloveso zhodovať.

**Otázka:** je „ohlasovať“ v poriadku, alebo by malo byť „Soundscape oznamuje
ulice…“, „Miesta na oznamovanie“ a „Oznámiť navádzač“?

### Q3 — „Stíšené“ a „prebudí sa“ *(Snoozing and "wake up")*

**Kedy to zaznie:** keď aplikáciu dočasne pozastavíte, aby sa sama zapla, keď
odídete z miesta, kde ste. Na hlavnej obrazovke je vtedy „Stíšené“ a pod tým
správa.

**Po anglicky:** „Soundscape is currently snoozing. When you leave your current
location, Soundscape will automatically wake up.“

**Ako to znie teraz:** „Aplikácia Soundscape je momentálne stíšená. Keď opustíte
svoju aktuálnu polohu, Soundscape sa automaticky prebudí.“ Tlačidlo, ktoré tento
režim zapína, sa volá „Prebudiť pri odchode“.

**Čím si nie sme istí:** „Stíšené“ nahradilo „Drieme“, no slovo „prebudí“ pochádza
ešte z obrazu spánku.

**Otázka:** je táto kombinácia v poriadku, alebo by malo byť „Soundscape sa
automaticky znova zapne“ (a tlačidlo napríklad „Zapnúť pri odchode“)?

### Q4 — Niečo ďalšie? *(Anything else)*

Ak nejaká veta znie ako preklad z angličtiny, je príliš dlhá alebo nezrozumiteľná,
dajte nám vedieť.

Veľmi pekne ďakujeme!
