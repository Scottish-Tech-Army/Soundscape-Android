# Lithuanian (lt) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1697 units (2026-11-27) |
| Last native-speaker input | 2026-11-27: Robertas (Lithuania, GitHub `RobertasTa`) approved the glossary before translation and changed one term (Audio Beacon = «švyturys»), then read the finished text in a three-column review table and changed nothing |
| Register | Polite plural «jūs» throughout. See LT-R1 |
| Reporter platform | Android 15, free Lithuanian TTS engine "Ingutė". See LT-V1 |
| Questions | `docs/translation-questions/questions-lt.md` (Q1…Q4) |

Read with [`_common.md`](_common.md).

## Status of this file

Lithuanian arrived on 2026-11-27 as a complete first translation contributed from
outside the project: all 1697 units, written with `strings_sync.py` (fetch →
validate → apply) by a native speaker working with Claude. The glossary rows
marked `confirmed` were approved by the native speaker before translation
started. The rules marked `agreed` were chosen during translation and are
applied across the whole corpus; the native speaker read the result and did not
object, but **the text itself was drafted by AI, and there is no guarantee that
every string was checked** (Dave, 2026-12-29). So a string counts as a person's
choice only where an entry here says so, although the import commit carries
Robertas's name. Nobody has yet *heard* them in the app, because Lithuanian is not
enabled. No blind Lithuanian user has tested it. There is no `lt.lproj`, so the
Siri phrases stay in English (the quoted phrases in `help_text_assistant_*`).

Words for what a blind pedestrian meets in the street follow the public audio
guides of the Lithuanian Union of the Blind and Visually Impaired (LASS,
lass.lt): «pėsčiųjų perėja», «orientyras», «taktilinis», «ekrano skaitytuvas».

## Glossary

| English | Lithuanian | Status | Note |
|---|---|---|---|
| Audio Beacon | švyturys | `confirmed` | The native speaker's own choice. Never «garso švyturys», see Rejected |
| Callout | pranešimas | `confirmed` | |
| Marker | žymė | `confirmed` | |
| Route | maršrutas | `confirmed` | |
| Waypoint | maršruto taškas | `confirmed` | Short form «taškas» on buttons («Kitas taškas») |
| Point of interest | vieta | `confirmed` | |
| Intersection | sankryža | `confirmed` | |
| My Location / Around Me / Ahead of Me / Nearby Markers | Mano vieta / Aplink mane / Priešais mane / Artimiausios žymės | `confirmed` | C27: one name each, everywhere |
| Places Nearby | Vietos netoliese | `confirmed` | |
| Sleep | Miego režimas | `confirmed` | |
| Offline map | žemėlapis be interneto | `confirmed` | Menu: «Žemėlapiai be interneto» |
| Detailed / Simplified / Essential / Silent | Išsamus / Supaprastintas / Esminis / Tylus | `agreed` | |
| Landmark | orientyras | `agreed` | LASS word |
| head tracker | galvos sekiklis | `agreed` | |
| screen reader | ekrano skaitytuvas | `agreed` | |
| guided tutorial | mokomoji apžvalga | `agreed` | |

## Rules

### LT-R1 — Polite «jūs», and no form that shows the user's gender (`agreed`)

Second person plural everywhere («galite», «palieskite»), never «tu».
Lithuanian adjectives and participles agree in gender, so C15 applies:
`first_launch_prompt_title` is the impersonal «Viskas paruošta!». Adverbial
forms such as «norėdami», «kurdami» are the ordinary polite plural and are fine.

### LT-G1 — Map names are never declined; use a label (C17) (`agreed`)

Lithuanian has seven cases and every preposition governs one, while map names
arrive in the nominative («Švyturio gatvė», «Maxima»). Every template that
takes a name therefore keeps the name in the nominative after a comma or a
colon:

- `confect_name_to` «%1$s, veda į: %2$s», `confect_name_via` «%1$s, per: %2$s»,
  `confect_name_to_dead_end` «%1$s, aklavietė»
- `directions_at_poi` «Esate čia: %1$s», `directions_approaching_name` «Artėja %1$s»
- `street_description_between` «Esate: %1$s, tarp: %2$s ir %3$s»
- `osm_bus_stop_named` «Autobusų stotelė: %1$s», `osm_train_station_named`
  «Geležinkelio stotis: %1$s»

Do not "fix" these into «%1$s link %2$s» or «ties %1$s»: the name would have to
be in the genitive or instrumental. A C18 marker could do better one day:
Lithuanian street names end in a small closed set of words that decline
regularly (gatvė / g., alėja / al., prospektas / pr., aikštė / a., plentas /
pl., kelias, takas, skersgatvis / skg.). Not written, not in code.

### LT-G2 — `osm_*` names are nominative singular, capitalised (C9) (`agreed`)

They are substituted into the LT-G1 templates as the subject or after a colon.
The only lower-case one is `osm_main_entrance` «pagrindinis įėjimas», which
follows a comma in `osm_entrance_with_destination` «%1$s, %2$s».

### LT-G3 — Hints are lower-case infinitives (C13) (`agreed`, see Q1)

«nutildyti švyturį», «išgirsti apie vietas priešais jus». They compose with the
iOS template `talkback_double_tap_template` «Dukart palieskite, kad galėtumėte
%1$s».

### LT-G4 — Four plural forms; distances are labels in the nominative (`agreed`)

CLDR categories one / few / many / other: «%1$s metras / metrai / metro /
metrų». `many` is the fraction form (genitive singular, «1,5 metro»); Compose
selects on integers so it is not reached, but it must be present. A distance is
never put after a preposition that would change its case.

### LT-G5 — Clock positions are genitive ordinals (C20) (`agreed`)

`relative_clock_direction` is «%1$s valandos kryptimi», and
`relative_clock_hour_1`…`12` are «pirmos», «antros», «trečios» … «dvyliktos».
A bare digit would be read as a cardinal («trys valandos kryptimi»). Degrees
(C25) are a label: «kryptis %1$s laipsniai / laipsnių».

### LT-G6 — A real lighthouse is «Jūrų švyturys» (C19) (`agreed`)

«Švyturys» alone is the Audio Beacon, so `osm_lighthouse` is «Jūrų švyturys»
and `osm_beacon` is «Signalinis žiburys». Don't shorten either.

### LT-G7 — Movement lines address the user (`agreed`)

Facing «Veidu į šiaurę», Heading «Einate į šiaurę», Traveling «Važiuojate į
šiaurę». The `*_bound` directions are lower case («šiaurės kryptimi») because
they follow a stop name.

### LT-G8 — No slash between alternatives (`agreed`, 2026-11-27)

The Lithuanian voice reads «/» aloud («pasvirasis brūkšnys»), so «Kairė /
dešinė» is heard as three words of punctuation. Write «ir» or «arba»:
`settings_direction_mode_left_right` «Kairė ir dešinė», the media button
«leisti arba pristabdyti». Found by synthesising every spoken string with
Ingutė and transcribing it back with a Lithuanian recogniser (1588 strings);
brackets, dashes and «…» are silent and fine.

### LT-V1 — Speech (`confirmed` by test on 2.0.95, 2026-11-27)

A free neural Lithuanian voice exists as an ordinary Android TTS engine:
"Ingutė", https://github.com/RobertasTa/android-lt . It appears under Settings →
Audio → Text-to-Speech Engine and speaks the callouts well. Source feedback
(C7): after the app language was changed, Soundscape kept the engine it had
stored earlier (Google), and Ingutė had to be chosen by hand.

## Unconfirmed word choices

Picked from several candidates; a second native speaker may prefer another.

| Key | English | Lithuanian | Alternative |
|---|---|---|---|
| `osm_convenience` | Convenience Shop | Smulkių prekių parduotuvė | Krautuvėlė (shorter when spoken) |
| `osm_supermarket` | Supermarket | Maisto prekių parduotuvė | Prekybos centras (kept for Mall) |
| `osm_townhall` | Town Hall | Savivaldybė | Rotušė |
| `osm_pier` | Pier | Lieptas | Prieplauka, Molas |
| `osm_city` / `osm_town` / `osm_village` / `osm_hamlet` | City / Town / Village / Hamlet | Didmiestis / Miestas / Gyvenvietė / Kaimas | Miestas / Miestelis / Kaimas / Viensėdis |
| `osm_information_tactile_map` | Tactile Map | Taktilinis žemėlapis | Liečiamasis, Reljefinis |
| `osm_stile` | Stile | Perlipa | a real but rare word |
| `osm_hostel` | Hostel | Hostelis | «Nakvynės namai» sounds like a shelter |
| `osm_ice_stock`, `osm_bandy`, `osm_pitch_pickleball`, `osm_korfball`, `osm_fire_flapper` | rare sports and objects | Aisštokas, Bendis, Piklbolo aikštelė, Korfbolas, Ugnies plaktuvas | unverified |

## Rejected

### «garso švyturys» for Audio Beacon (`rejected`, 2026-11-27)

The literal "sound lighthouse" was the first proposal. The native speaker cut
it to «švyturys»: it is said dozens of times on a walk, and the short word is
enough once the user has heard the beacon. LT-G6 handles the one clash.

## Open questions

- **Q1.** What does Lithuanian TalkBack say around an `onClick` label? LT-G3
  assumes a frame that takes an infinitive. Check on a phone with TalkBack in
  Lithuanian once the language is enabled.
- **Q2.** Do the label forms of LT-G1 sound acceptable to blind listeners on a
  real walk, or tiring? Needs a walk test in Vilnius or Kaunas.
- **Q3.** The unconfirmed place-type words above: settlement names
  (`osm_city`…`osm_hamlet`), `osm_convenience`, `osm_supermarket`,
  `osm_townhall`, `osm_pier`.

**2026-12-07 — full review (1697 units), no speaker involved.** 11 fixes in `38226e4f5`: `directions_at_junction_inline` «ties %1$s» (forbidden by LT-G1) → «ties: %1$s»; iOS voices help now quotes Apple's Lithuanian labels («Pagerinta», «Skaitymas ir ištarimas», «Perskaitomas turinys») from applelocalization.com, which settles old Q3 (removed, questions renumbered); credit link text translated; «rodomos» → «išvardytos» in the tutorial; «programoje Soundscape», «skiltyje Nustatymai»; water skiing and skateboarding name the activity.

**2026-12-28 — `osm_track` is «Takas», the same word as Path (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". The word before the review was misleading or unclear, and «Lauko keliukas» was tried the same day and undone: Dave prefers Path to a forest or field road. The shared word is deliberate.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 8 flagged, 8 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_crane` «Kranas» is also a water tap → «Kėlimo kranas».
- `callouts_streets_and_junctions_description` said the street you walk along; it also applies in a vehicle → «gatvė, kurioje esate».

Also changed: `osm_pylon` «Elektros linijos atrama», `osm_block` «Betono blokas», `osm_religion` «Religinė vieta», `osm_monitoring_station` «Matavimo stotis», `osm_pitch_swimming` «Maudykla», `osm_swimming` «Baseinas».

**2026-12-29 — map names whose English was misleading (Dave's decision), no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. A named translator had written these from the old English. The new wording is AI, `unconfirmed`.
- `osm_access_point` «Prieigos taškas» → «Gelbėjimo taškas»
- `osm_sun_protection` «Apsaugos nuo saulės priemonių parduotuvė» → «Markizių ir žaliuzių dirbtuvė»
- `osm_diving` «Nardymas» → «Šuoliai į vandenį»
- `osm_fireplace` «Ugniakuras» → «Židinių parduotuvė»
- `osm_rigger` «Takelažininkas» → «Burlaivių takelažo meistras»
- `osm_airfield` «Aerodromas» → «Karinis aerodromas»
- `osm_transit` «Viešojo transporto maršrutas» → «Tramvajaus ar metro linija»
- `osm_navigationaid` «Navigacijos ženklas» → «Aeronavigacijos ženklas»
- `osm_training_area` «Pratybų teritorija» → «Karinis poligonas»
- `osm_signal` «Signalinis įrenginys» → «Geležinkelio signalas»
- `osm_energy` «Energetikos įmonė» → «Energetikos įrangos parduotuvė»
- `osm_beach_resort` «Paplūdimio poilsiavietė» → «Įrengtas paplūdimys»

**2026-12-29 — four serious faults from the review against the corrected English comments (Dave's decision), no speaker involved.** A named translator wrote the old wording. The new wording is AI, `unconfirmed`.
- `directions_crossing_railway_generic` «Važiuojate virš geležinkelio» → «Apačioje – geležinkelis». Said "you are driving", but it is also spoken on foot.
- `directions_going_under_railway_generic` «Važiuojate po geležinkeliu» → «Viršuje – geležinkelis». Same.
- `osm_hockey` «Riedulys» → «Ledo ritulys arba žolės riedulys». Field hockey only; the data doesn't say which kind.
- `osm_wreck` «Nuolaužos» → «Laivo nuolaužos». Heard as debris, not a shipwreck.

**2026-12-29 — 20 more map names whose English was vague (Dave's decision), no speaker involved.** The English now says what each feature is. A named translator had written these 14 from the old English; the other six were still right. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. The new wording is AI, `unconfirmed`.
- `osm_surveillance` «Vaizdo stebėjimas» → «Vaizdo stebėjimo kamera»
- `osm_handicraft` «Rankdarbių parduotuvė» → «Amatų dirbtuvė»
- `osm_range` «Šaudymo poligonas» → «Karinis šaudymo poligonas»
- `osm_apartment` «Butas» → «Atostogų apartamentai»
- `osm_covered_pavilion` «Dengta pavėsinė» → «Stoginė»
- `osm_turntable` «Sukamoji platforma» → «Lokomotyvų sukamoji platforma»
- `osm_educational_institution` «Švietimo įstaiga» → «Švietimo įstaigos biuras»
- `osm_free_flying` «Laisvasis skraidymas» → «Skraidymo parasparniais vieta»
- `osm_vacant` «Tuščios patalpos» → «Tuščia parduotuvė»
- `osm_terminal` «Terminalas» → «Oro uosto terminalas»
- `osm_games` «Žaidimų parduotuvė» → «Stalo žaidimų parduotuvė»
- `osm_retail` «Mažmeninė parduotuvė» → «Pastatas su parduotuvėmis»
- `osm_music` «Muzikos parduotuvė» → «Muzikos įrašų parduotuvė»
- `osm_art` «Meno parduotuvė» → «Meno kūrinių parduotuvė»

**2026-12-29 — `osm_swing_gate` (Dave's decision), no speaker involved.** The English is now "Swing Barrier": a bar that turns sideways. A named translator had written «Varstomi vartai» (hinged gate) from "Swing Gate" → «Pasukamas užkardas», to go with `osm_lift_gate` «Užkardas». AI, `unconfirmed`.

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.

Left for a speaker:
- `osm_catalogue` «Katalogų parduotuvė»: held because the import carries a translator's name. It is AI wording like the rest.

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_on_road_and_settlement_since`: «Važiuojate: %1$s, netoli: %2$s, %3$s nuo paskutinės stoties: %4$s» → «Važiuojate: %1$s, netoli: %2$s, %3$s nuo: %4$s». Heard as: 0.3 km from the last station of the line, Giffnock (the terminus).
- `street_description_relative_after`: «Esate: %1$s, ką tik praėjote: %2$s» → «Esate: %1$s, ką tik buvo: %2$s». Heard as: You are: path ..., you have just walked past: path (wrong case).
- `directions_away_from_settlement`: «už nugaros – %1$s, nutolta %2$s» → «toldami nuo: %1$s, atstumas %2$s». Heard as: You are travelling north-east, the M80 is behind you; Cumbernauld, 1.3 km.

Held at first as Robertas's wording, then changed: see "Status of this file".

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_no_access_gate` (and 2 like it): «Vartai be praėjimo» → «Vartai, praėjimas draudžiamas». Heard as: A path, at the end a gate without a passage; unclear whether shut, blocked or private.
- `osm_shelter`: «Pastogė» → «Stoginė». Heard as: Eaves, an attic, or a roof over one's head.
- `confect_name_via` (and 3 like it): «%1$s, per: %2$s» → «%1$s, pakeliui: %2$s». Heard as: A path, leads to Main Street, over: steps (wrong case).
- `directions_entering_tunnel_named` (and 1 like it): «Įeinate: %1$s» → «Įeinate į tunelį: %1$s». Heard as: You are driving in ... Clyde Tunnel; the name hangs loose.
- `directions_name_is_currently` (and 1 like it): «%1$s – dabar %2$s.» → «%1$s, atstumas dabar %2$s.». Heard as: Milngavie Library - now 40 metres (nothing says away).
- `directions_name_goes_left` (and 1 like it): «%1$s, veda į kairę» → «%1$s, eina į kairę». Heard as: A path, leads to Main Street, leads to the left: two destinations, or a stutter.
- `directions_close_to_settlement_inline` (and 1 like it): «greta: %1$s» → «netoli: %1$s». Heard as: Near Main Street, right beside Milngavie.
- 2026-12-31, heard on Google's Lithuanian voice: it says nothing for «km» (so «12 km» was silent) and reads «0,8» as «nulis aštuoni». Spoken distances now use `distance_format_km_a11y` and the mark as a word, «1 kablelis 2 kilometrai»; see `_common.md` C32. The plural after a decimal is the `few` form («kilometrai»), where «kilometro» would be the grammatical one: a question for a speaker.
