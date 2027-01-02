---
title: "Eesti"
layout: default
nav_exclude: true
search_exclude: true
permalink: /translation-questions/questions-et/
content_lang: et
---

# Soundscape'i eestikeelne tõlge — mõned küsimused

> Saatke oma vastused e-postiga aadressile **{{ site.support_email }}** ja märkige teemareale keel.


*Estonian translation — questions for native-speaker reviewers. English
glosses in italics are for the maintainer.*

Tere ja aitäh, et olete nõus seda vaatama.

Eestikeelse tõlke algus pärineb ühelt vabatahtlikult, kuid suur osa on uus ja
keegi eesti emakeelega inimene pole seda üle vaadanud. **Rakendust ei pea
tundma ega installima:** iga küsimuse juures on kirjas, millal tekst kõlab, mis
see on inglise keeles ja kuidas see praegu eesti keeles kõlab.

## Mis on Soundscape?

Soundscape on tasuta telefonirakendus pimedatele ja vaegnägijatele. Seda
kasutatakse kõndimise ajal, kõrvaklappidega, telefon sageli taskus. Rakendus ei
juhata nagu navigaator („pöörake vasakule“), vaid ütleb valjult, mis on
lähedal, et inimene saaks ise orienteeruda.

Mõned mõisted, mis küsimustes korduvad:

- **Häälteade** *(callout)*: lühike suuline teade millegi kohta, millest
  möödute, näiteks „Kohvik“, „Kõnnitee Viru tänav kõrval“ või „Kõnnib põhja
  suunas Viru tänaval“. See kõlab ruumiliselt sellest suunast, kus asi on.
- **Helimajakas** *(audio beacon)*: kui valite sihtkoha, kõlab kõrvaklappides
  ühtlane korduv heli sihtkoha suunast. Kui pöörate, heli „liigub“ kaasa, nii et
  sihtkohta saab minna kuulmise järgi.
- **Marker** ja **marsruut** *(marker, route)*: salvestatud kohad ja nende jada,
  mille helimajakas ükshaaval läbi juhatab.

Pimedad kasutavad telefoni **ekraanilugejaga** (Androidis TalkBack, iPhone'is
VoiceOver): iga nuppu ja teksti loeb ette sünteetiline hääl. Rakenduse tekste
seega peaaegu alati *kuulatakse*, mitte ei loeta, ja sageli tänavamüras. Kõige
tähtsam on, et need oleksid lühikesed, selged ja kuulates loomulikud.

Mõisted on täpsemalt kirjeldatud (inglise keeles)
[sellel lehel]({{ "/developers/translation-terminology.html" | relative_url }}).

## Kuidas vastata

Vastake e-kirjaga ja märkige küsimuse number („Q1: ma ütleksin…“). Kõigele ei
pea vastama. Kui miski on juba hea, aitab ka lühike „OK“.

---

### Q1 — „Sina“ või „teie“? *(Mixed register)*

**Millal see kõlab:** kogu rakenduses.

**Kuidas see praegu kõlab:** rakendus kasutab mõlemat: kohati „sina“ („Meil ei
õnnestu sinu asukohta tuvastada“, „Nüüd kuuled helimajakat“), kohati „teie“
(„Olete valmis!“).

**Mis meid kahtlema paneb:** segamini kasutamine on kindlasti viga, kuid me ei
tea, kumb sobib sellisele rakendusele paremini.

**Küsimus:** kumba peaks kasutama kõikjal?

### Q2 — „Rada, mis lõpeb tupikuga“ *(Dead-end way description)*

**Millal see kõlab:** kõndimise ajal, kui möödute kõrvalteest. Rakendus ütleb,
kuhu see viib.

**Inglise keeles:** „Path to Moor Road“, „Path to dead end“.

**Kuidas see praegu kõlab:** „Rada kuni Moor Road“, „Rada, mis lõpeb tupikuga“.
29. detsembrini 2026 oli viimane „Rada kuni ummiktee“.

**Mis meid kahtlema paneb:** „kuni“ väldib nime käänamist (rakendus ei oska
nimesid käänata), kuid „kuni ummiktee“ kõlas nii, nagu viiks
rada mõnele teisele tänavale. Uut sõnastust ei ole ükski emakeelne kõneleja kontrollinud.

**Küsimus:** kas „Rada, mis lõpeb tupikuga“ kõlab loomulikult või ütleksite teisiti?

### Q3 — „Sõidad põhja suunas“ *(Traveling, used in a vehicle)*

**Millal see kõlab:** kui kasutaja sõidab (näiteks bussiga) ja rakendus ütleb
sõidusuuna.

**Inglise keeles:** „Traveling north“, „Traveling north along Viru tänav“.

**Kuidas see praegu kõlab:** „Sõidad põhja suunas“, „Sõidad põhja suunas Viru
tänaval“. 29. detsembrini 2026 oli see „Liigub põhja suunas“.

**Mis meid kahtlema paneb:** „Liigub“ kõlas nii, nagu räägitaks kellestki teisest.
Kõndides ütleb rakendus nüüd „Liigud põhja suunas“.

**Küsimus:** kas see kõlab loomulikult või oleks „Sõidate põhja suunas“ parem?

### Q4 — „Häälteade“ *(Callout)*

**Millal see kõlab:** see on ülal kirjeldatud lühikeste teadete nimi. Seda näeb
eriti seadetes, näiteks „Automaatsed häälteated“.

**Inglise keeles:** „Callout“, „Automatic Callouts“.

**Kuidas see praegu kõlab:** „Häälteade“, „Automaatsed häälteated“.

**Mis meid kahtlema paneb:** termin valiti masintõlkega.

**Küsimus:** kas see on loomulik? Kui ei, mida ütleksite?

### Q5 — „Uinak“ *(Snooze)*

**Millal see kõlab:** avaekraani nupul ja siis, kui rakendus ütleb, mis olekus
ta on. Rakenduse saab peatada kahel viisil: täielikult, kuni te selle ise
käivitate („Unerežiimis“), või ajutiselt, nii et see **ärkab ise**, kui te
praegusest kohast lahkute (näiteks kodust).

**Inglise keeles:** „Sleeping“ ja „Snoozing“.

**Kuidas see praegu kõlab:** „Unerežiimis“ ja „Uinakul“.

**Mis meid kahtlema paneb:** kas „Uinakul“ annab mõista, et rakendus ärkab ise.

**Küsimus:** kas see on arusaadav? Kas ütleksite teisiti?

### Q6 — Tänavanimed teadetes *(Street names now inflected)*

**Millal see kõlab:** peaaegu igas kõndimise ajal kõlavas teates.

**Inglise keeles:** „On Pärnu maantee“, „On Metsa between …“.

**Kuidas see praegu kõlab:** varem ütles rakendus „Teel Pärnu maantee“ ja
„Tänaval Metsa“, sest ta ei osanud nimesid käänata. Nüüd käänab ta nime lõppu:
„Pärnu maanteel“, „Kalda põigul“, „Kadrioru puiesteel“. Kaardiandmetes on
tänavanimed ilma sõnata „tänav“ („Metsa“), nii et ühesõnalise nime puhul ütleb
rakendus „Metsa tänaval“. Kui nime ei saa käänata (nt „E20“), jääb „Teel E20“.
Sama käänamine on nüüd ka teadetes „Traveling north along …“: varem „Liigub
põhja suunas mööda Pärnu maantee“, nüüd „Sõidad põhja suunas Pärnu maanteel“.

**Mis meid kahtlema paneb:** kas iga ühesõnaline nimi on tõesti tänav.

**Küsimus:** kas see kõlab õigesti? Kas teate nimesid, mida see valesti käänab?

### Q7 — Neli üksikasjalikkuse taset *(Four detail levels, renamed 2026-09-30)*

**Millal see kõlab:** seadetes, kus valitakse kõrva järgi, kui palju rakendus teel räägib.

**Inglise keeles:** „Detailed / Simplified / Essential / Silent“

**Kuidas see praegu kõlab:** Üksikasjalik / Lihtsustatud / Põhiline / Hääletu. Lihtsustatud jätab väiksemad rajad välja ja kordab harvem; Põhiline teatab ainult tänavatest, ristmikest ja orientiiridest.

**Mis meid kahtlema paneb:** nimetasime just kaks keskmist taset ümber. Enne olid need „Tasakaalustatud“ ja „Vaikne“, kuid teiste keelte emakeelsed kõnelejad pidasid vanu ingliskeelseid nimesid ebaselgeks: „Vaikne“ kõlab nagu helitugevus. Uued nimed valisime meie, mitte eesti keele emakeelne kõneleja.

**Küsimus:** kas neli taset on kuuldes kergesti eristatavad ja arusaadavad? Kas nimetaksid kaks keskmist teisiti?

### Q8 — „Kella kolme suunas“ *(Clock-face directions)*

**Millal see kõlab:** kui valite seadetes „Kella numbrilaud“, ütleb rakendus,
kus miski asub nagu kella sihverplaadil: kell 12 otse ees, kell 3 paremal, kell
9 vasakul. Näiteks: „Kohvik, 20 meetrit, kell 3“.

**Inglise keeles:** „Cafe, 20 meters, at 3 o'clock“.

**Kuidas see praegu kõlab:** „kella %1$s suunas“, näiteks „kella kolme suunas“.
29. detsembrini 2026 oli see „kell 3“.

**Mis meid kahtlema paneb:** „kell 3“ on tavaline kellaaeg, nii et teade
kõlas nagu lahtiolekuaeg. Uut sõnastust ei ole ükski emakeelne kõneleja kontrollinud.

**Küsimus:** kas „kella kolme suunas“ on suunana arusaadav ja loomulik, või
ütleksite teisiti?

### Q9 — „Marker“ *(Marker)*

**Millal see kõlab:** kui salvestate koha, et rakendus seda edaspidi nimetaks,
ja kui küsite lähedal asuvaid salvestatud kohti.

**Inglise keeles:** „Marker“, „There are no nearby markers“.

**Kuidas see praegu kõlab:** „Marker“, „Lähedal ei ole markereid“.

**Mis meid kahtlema paneb:** „marker“ on eesti keeles ka viltpliiats.

**Küsimus:** kas „marker“ on salvestatud koha kohta arusaadav, või ütleksite
näiteks „tähis“?

### Q10 — Midagi muud? *(Anything else)*

Kui mõni lause kõlab nagu tõlge inglise keelest, on liiga pikk või ebaselge,
andke teada.

Suur aitäh!
