# Finnish (fi) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional fi-FI localisation (C14). 212 of 359 shared keys still verbatim, 24 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | «sinä» (2sg), `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

A Microsoft baseline in good condition. The VoiceOver template is **fine**.
An earlier note (FR-B1 in `fr.md`) worried that «Kaksoisnapauta %1$s» lacked
a connective, but the hints are translative infinitives («hiljentääksesi
äänimajakan», "in order to mute the beacon"), which carry the "to" meaning
themselves. The Siri phrases (`fi.lproj`) match the help text. Questions:
`docs/translation-questions/questions-fi.md` (Q1…Q8).

## Glossary

| English | Finnish | Status | Note |
|---|---|---|---|
| Callout | ilmoitus | `confirmed` | Microsoft. Also Android's word for notifications |
| Audio Beacon | äänimajakka | `confirmed` | Microsoft |
| Marker | merkitsin | `agreed` (Dave, 2026-09-25) | Ricky Tigg's term in the Soundscape Community (2025), now used everywhere. It replaced Microsoft's «merkintä» in 83 Weblate strings and 5 `Localizable.xcstrings` Siri strings. See FI-T1 |
| Waypoint | reittipiste | `confirmed` | Microsoft |
| Intersection | risteys | `confirmed` | Microsoft |
| Sleep / Snooze | lepotila ; odotustila | `confirmed` | Microsoft |
| Detailed / Simplified / Essential / Silent | Yksityiskohtainen / Yksinkertaistettu / Olennainen / Äänetön | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Yksityiskohtainen / Tasapainoinen / Hiljainen / Äänetön |
| dead end | umpikuja | `unconfirmed` | AI. See FI-G1 |

## Rules

### FI-G1 — «kohteeseen umpikuja» (`unconfirmed`)

`confect_name_to` «%1$s kohteeseen %2$s» ("… to the destination X") is a
clever dodge. «kohteeseen» carries the illative, so the substituted name can
stay nominative, which suits OSM street names (compare IS-G2). But for the
dead-end case it gives «Polku kohteeseen umpikuja» where a speaker would say
«Polku umpikujaan». Ask whether it's acceptable, or whether dead end should
get its own phrasing.
**2026-12-29:** a blind reader heard a place called "Dead End", so dead ends have their own phrasing,
«%1$s, umpikuja» (AI choice).

### FI-C1 — Siri phrases are Finnish and live outside Weblate (`agreed`)

The same coupling as FR-C1.

### FI-T1 — Soundscape Community is the Finnish reference for Ricky Tigg's edits (`agreed`, Dave 2026-09-25)

Ricky Tigg edited 108 Finnish strings in the Soundscape Community app
(2025-01 → 2025-02, `sc/fi-FI.lproj`). Only 7 of them apply to our app with
the same English. All 7 were adopted, including his «käännösohjeita» in
`help_text_destination_beacons_when`. That overturns this file's earlier
"ambiguous" objection to the word, because a native speaker chose it.

He also began switching Marker from «merkintä» to «merkitsin» but reached
only 22 strings. The Community file uses both (32/38). **Dave's decision:
apply «merkitsin» everywhere.** The case forms follow Ricky's own usage:
merkinnät→merkitsimet, merkintöjä→merkitsimiä, merkinnän→merkitsimen,
merkinnäksi→merkitsimeksi, merkinnöistäsi→merkitsimistäsi, and so on.
**«merkinnyt» is the verb "has marked", not the noun (C3), and stays.**
The Siri strings in `iosApp/iosApp/Localizable.xcstrings` ("Marker",
"Markers", "Nearby Markers" and two descriptions) switched in the same step,
so the help text still names choices Siri recognises (FI-C1).

### FI-B1 — Hints use the translative infinitive (`agreed`, fixed 2026-09-29)

«Kaksoisnapauta %1$s» needs «avataksesi», «kuullaksesi», «muokataksesi» ('in order to…'), as Microsoft wrote them, never «avaa», «kuule», «muokkaa». Check any new hint.

### FI-T2 — Button and screen names (`agreed`, 2026-09-29)

Nearby Markers is «Lähiympäristön merkitsimet» (button, help, tutorial). Places Nearby is «Lähiympäristön paikat». Location Details is Microsoft's «Sijainnin tiedot». The Siri phrase «Lähellä olevat merkitsimet» is separate (FI-C1).

## Rejected

Nothing yet.

### FI-G2 — Road templates named the road type twice (`fixed` in code, 2026-09-25)

34 templates wrote «Tiellä %1$s» / «Kadulla %1$s» ("on the road X"), a label that
avoids inflecting the name but doubles it: «Tiellä Mannerheimintie», «Kadulla
Aleksanterinkatu». They now write «{Tiellä %1$s}» and `resolveGrammarMarkers()`
(C18) inflects the name itself: «Mannerheimintiellä», «Aleksanterinkadulla»,
«Vanhalla Vihdintiellä». Measured on the Helsinki extract: 94% of Finnish street
names are covered; the rest (Swedish names, «E18») keep the label. **New road
templates must use the wrapped form.**

## Open questions

1. «Polku, umpikuja» (since 2026-12-29) or «Polku umpikujaan»? (FI-G1)
2. Callout «ilmoitus»: confused with phone notifications?
3. The four detail levels (Yksityiskohtainen / Yksinkertaistettu / Olennainen / Äänetön), renamed 2026-09-30 (C22): clear by ear? Better names for the middle two?
4. Siri phrases «Soundscape ympäristö / reitti / majakka / pysäytä majakka…»: natural?
5. Street names are now inflected («Mannerheimintiellä», «Vanhalla Vihdintiellä») instead of «Tiellä X». Right? Any names it gets wrong? (FI-G2)
6. Clock-face directions: «kello kolmessa» since 2026-12-29 (was «kello 3», heard as a time). Right, or «kello kolmen suunnassa»?
7. `confect_name_*via`: «kulkien %2$s kautta» needed a genitive the name never gets; now «kulkien kohteen %2$s kautta» (same dodge as FI-G1, applied 2026-12-07). Acceptable?
8. Anything else.

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`fi-FI.lproj`). **2025 → 2026 —
AI passes.** **2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-25 — Sleep/Snooze iOS parity (Dave's decision, C14).** `sleep_snoozing` «Odotustilassa» → Microsoft's «Odotustila».

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 15 were restored to Microsoft's wording, 90 fixed or term-changed and 4 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 105 uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_platform` → «Asemalaituri», `osm_dock` → «Satama-allas» (both had been «Laituri»), `osm_college` → «Opisto». Uploaded live.

**2026-09-29 — Full review of all 1586 units, 38 fixes uploaded.** The Weblate log shows no human Finnish edits. Fixed:
- **17 hints** had drifted from the translative infinitive to imperatives (FI-B1).
- **Unified names (FI-T2):**
  - Nearby Markers (button + 5 help/tour strings).
  - Places Nearby in 3 tour strings.
  - Location Details: title and 5 help strings back to Microsoft's «Sijainnin tiedot».
- **`help_text_nearby_markers_how`:** the last sentence had been copied from Ahead of Me (Microsoft's error), now "up to four markers near you".
- **`faq_miss_a_callout_answer`:** «jättämäsi» → «huomaamatta jäänyt».
- **`help_creating_markers_page_title`:** «Merkitsimien luominen».
- **Capitals:** «Merkitsimet ja reitit», and three named-place templates lower-cased.

Left for a native speaker: `relative_clock_direction` «kello %1$s» can read as a time of day. Uploaded with `--skip-validate`; all 38 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 31 flagged, 28 applied in `09c4a4e03`. Findings: `translations/review/2026-09-30-all-languages/fi-findings.json`.
Most serious fixed:
- `faq_how_close_to_destination_answer`: "to within several meters, but not less" is about precision;
- `osm_beauty`: OSM shop=beauty is a beauty salon (services), not a cosmetics shop.
- `osm_adult_gaming_centre`: Same word as osm_amusement_arcade «Pelihalli», so the two can't be told apart.
Held for a person: `terms_of_use_message` (legal text); `terms_of_use_service_agreement` (legal text).

**2026-10-01 — home-button names.** `help_text_assistant_commands_ios` said *Lähellä olevat merkitsimet*; Siri and the button say «Lähiympäristön merkitsimet» (C27).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «rautatie» / «raitiotie», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-07 — full review (1697 units), no speaker involved.** 29 fixes in `a188f76e1`: home buttons no longer hyphenated across the line break (C27; «Lähiympäristö» and «Edessäpäin» written to the XML directly, since `apply` rejects a label without `\n`, «Oma\nsijaintini»); iOS voices help uses Apple's «Parempi»; credit link text translated; `confect_name_*via` «kulkien kohteen %N$s kautta» (asked in Q7); beacon FAQ lighthouse tautology and «näyttää»; place types that shared a word split (pastry «Konditoria», rock «Kivilohkare», works «Tehdas», monument «Monumentti», weir «Pohjapato», airfield «Pienlentokenttä», chemist «Kemikalio»); garages «Autotallit», apartments «Kerrostalo», «Siilo», «Rattikelkkailu», «Nurmikeilailu», «Ajojohdin». Not changed: `terms_of_use_message` (held, legal text); the comma in «Herää kun poistut» (quoted verbatim in help and release notes); `osm_ses_station` = `osm_rescue_station` «Pelastusasema» (no confident alternative).

**2026-12-28 — `osm_track` is «Polku», the same word as Path (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". The word before the review was misleading or unclear, and «Metsätie» was tried the same day and undone: Dave prefers Path to a forest or field road. The shared word is deliberate.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 28 flagged, 28 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- Distances arrive as «50 metriä», so «%1$s päässä» and «%2$s etäisyydellä» were ungrammatical in `callouts_audio_beacon_distance`, `intersection_approaching_intersection_distance`, `directions_towards_settlement` and both `behavior_scavenger_hunt_callout_next_flag*`. Reworded with «etäisyys %N$s» or «Risteykseen %1$s» (C9). Don't restore Microsoft's wording: it fails check 3 of C14.
- `settings_voice_command_listening_prompt_description` told the user to utter a prompt → «Sovellus kertoo kuuntelevansa, ennen kuin puheentunnistus alkaa.»
- `osm_tax` «Verotoimisto» is the tax authority → «Veroneuvonta»; `osm_signal` «Signaali» → «Opastin»; `osm_kiln` → «Keramiikkauuni»; `osm_pylon` → «Suurjännitepylväs».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → commas between them, and «osoitteesta» ("from the address") is gone.

Words made consistent: voice command «puhekomento» (was also «äänikomento»), «sijaintipalvelut» in lower case. Also changed: `offline_map_details_name` «Kartan nimi», `osm_water`, `osm_block`, `osm_religion`, `osm_jersey_barrier` «Betonikaide», `osm_unmanaged_crossing` «Suojatie ilman liikennevaloja», `osm_climbing_adventure`, `osm_rc_car`, `osm_field_hockey` and `osm_netball` (to match their fields), and athletics, climbing and estate agent names that differed for the same English.

Not changed: the comma in «Herää kun poistut» (see 2026-12-07).

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Sisäänpääsykohta» → «Hätäpaikannuspiste»
- `osm_sun_protection` «Aurinkosuojatuotteiden kauppa» → «Markiisiliike»
- `osm_coffee` «Kahvila» → «Kahvikauppa»
- `osm_diving` «Sukellus» → «Uimahypyt»
- `osm_fireplace` «Takka» → «Takkakauppa»
- `osm_craft` «Käsityökauppa» → «Askartelukauppa»
- `osm_rigger` «Riggaaja» → «Purjeveneiden riggaaja»
- `osm_food` «Ruokapaikka» → «Ruokakauppa»
- `osm_insulation` «Eristys» → «Eristysliike»
- `osm_airfield` «Pienlentokenttä» → «Sotilaslentokenttä»
- `osm_transit` «Joukkoliikennereitti» → «Raitiotie tai metrorata»
- `osm_navigationaid` «Navigointimerkki» → «Lentosuunnistuslaite»
- `osm_training_area` «Harjoitusalue» → «Sotilasharjoitusalue»
- `osm_signal` «Opastin» → «Rautatieopastin»
- `osm_energy` «Energiayhtiö» → «Energialaitekauppa»
- `osm_beach_resort` «Rantalomakeskus» → «Uimaranta palveluineen»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `stationary_on_way` «Ei liikettä {tiellä %1$s}» → «Olet paikallasi {tiellä %1$s}». "Ei liikettä" says there is no movement or traffic on the road, not that the user is standing still.
- `osm_hockey` «Maahockey» → «Hockey». "Maahockey" is field hockey only, but the data doesn't say whether it is field or ice hockey.
- `osm_educational_institution` «Oppilaitos» → «Koulutusorganisaatio». "Oppilaitos" is a school or college itself, which the comment rules out; this is an educational organisation's office.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Valvonta» → «Valvontakamera»
- `osm_handicraft` «Käsityökauppa» → «Käsityöpaja»
- `osm_range` «Ampumarata» → «Armeijan ampuma-alue»
- `osm_apartment` «Asunto» → «Loma-asunto»
- `osm_chalet` «Huvila» → «Lomamökki»
- `osm_covered_pavilion` «Katettu paviljonki» → «Katos»
- `osm_multi` «Monikäyttöinen» → «Monen lajin liikuntapaikka»
- `osm_turntable` «Kääntöpöytä» → «Veturin kääntöpöytä»
- `osm_forestry` «Metsätalous» → «Metsätaloustoimisto»
- `osm_educational_institution` «Koulutusorganisaatio» → «Koulutusorganisaation toimisto»
- `osm_free_flying` «Vapaalento» → «Varjoliitopaikka»
- `osm_vacant` «Tyhjä tila» → «Tyhjä liiketila»
- `osm_terminal` «Terminaali» → «Lentoterminaali»
- `osm_games` «Pelikauppa» → «Lautapelikauppa»
- `osm_jeweller` «Koruliike» → «Kultaseppä»
- `osm_retail` «Vähittäiskauppa» → «Myymälärakennus»
- `osm_music` «Musiikkikauppa» → «Levykauppa»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_swing_gate` «Heiluriportti» → «Kääntöpuomi».
- `osm_horse_stile` «Hevosportti» → «Matala este hevospolulla».
- `directions_name_is_currently_street_address` «%1$s on tällä hetkellä %2$s. Katuosoite on %3$s.» → «%1$s, etäisyys tällä hetkellä %2$s. Katuosoite on %3$s.». "X on tällä hetkellä 700 metriä" sounds like the size of the place; keep it the same as directions_name_is_currently.
- `directions_name_is_currently` «%1$s on tällä hetkellä %2$s.» → «%1$s, etäisyys tällä hetkellä %2$s.». "X on tällä hetkellä 700 metriä" sounds like the size of the place; "etäisyys" makes it a distance, as in the other distance callouts.
- `osm_toll_booth` «Maksupiste» → «Tietullipiste». "Maksupiste" is any place to pay, such as a till; it doesn't say road toll.
- `osm_hampshire_gate` «Hampshire-portti» → «Lanka-aitaportti».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «Julkinen tila» → «Julkinen rakennus»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_parking_entrance` «Pysäköinnin sisäänkäynti» → «Pysäköintihallin sisäänajo»
- `osm_monitoring_station` «Valvontasema» → «Mittausasema»
- `osm_tomb` «Hautamuistomerkki» → «Hauta»
- `osm_repair` «Korjaamo» → «Korjauspalvelu»
- `osm_video_games` «Peliliike» → «Videopelikauppa»
- `osm_transportation` «Liikennepaikka» → «Joukkoliikenteen rakennus»
- `osm_information_guidepost` «Viitta» → «Opasviitta»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `confect_name_to_dead_end` (and 1 like it): «%1$s kohteeseen umpikuja» → «%1$s, umpikuja». Heard as: a trip from Haymarket to a destination called "Dead End".
- `directions_entering_tunnel_named` (and 1 like it): «Siirryt kohteeseen %1$s» → «Menet tunneliin: %1$s». Heard as: you are being moved or switched over to the place Clyde Tunnel.
- `relative_clock_hour_1` (and 11 like it): «1» → «yhdessä». Heard as: a time of day: "Postbox, 10 metres, six o'clock", for example the collection time.
- `osm_lawyer`: «Asianajaja» → «Asianajotoimisto». Heard as: a lawyer (the person) is 20 metres away.
- `confect_name_joins`: «%1$s, joka yhdistää tiet %2$s ja %3$s» → «%1$s kohteiden %2$s ja %3$s välillä». Heard as: on the road "Road", which connects the roads "Parking area" and Station Road.

**2026-12-29 — unnamed ways after "On…" (FI-G2, in code).** «Tiellä Tie kohteiden…» said "on the road Road", and the rule could inflect the destination («Polku kohteeseen Kauppatie») instead of the way. The way itself now takes the ending: «Tiellä kohteiden…», «Polulla kohteeseen Kauppatie». Unknown names keep the label. No speaker has checked it.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_via` (and 3 like it): «%1$s kulkien kohteen %2$s kautta» → «%1$s, %2$s reitillä». Heard as: a path, "while going via the place called Stairs", turns right.
- `street_description_since` (and 5 like it): «{Kadulla %1$s}, %2$s kuljettu kohteesta %3$s» → «{Tiellä %1$s}, %2$s kuljettu kohteesta %3$s». Heard as: on the street M80 (a motorway).
- `osm_pier`: «Laituri» → «Venelaituri». Heard as: a railway platform.

**2026-12-31 — `check-translations.py` findings fixed, no speaker involved.** AI choices, `unconfirmed`. `osm_water_works` «Vesilaitos» → «Vedenpuhdistamo»; `osm_water_utility` keeps «Vesilaitos».

**2027-01-02 — "via steps" is now a whole string (C37).** The question sheet's Q7 quotes the new wording and asks whether the noun should be declined; the open question above it still describes the old, filled-in form.
