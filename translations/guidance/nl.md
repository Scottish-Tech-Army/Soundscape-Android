# Dutch (nl) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional nl-NL iOS localisation (C14). 209 of 359 shared keys still verbatim, 29 drifted |
| Last native-speaker input | 2026-09-28: one reviewer's answers to `questions-nl.md` Q1–Q5 (applied 2026-09-30, Dave's call not to wait for more). The pasted answer was cut off in Q3 |
| Register | Formal «u», consistent with Microsoft, `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

Dutch started from Microsoft's professional translation (C14). One core
term has **changed** away from Microsoft (NL-T1). The Siri phrases (`nl.lproj`)
match the help text. Questions: `docs/translation-questions/questions-nl.md` (Q1…Q5, round 2 since 2026-09-30).

## Glossary

| English | Dutch | Status | Note |
|---|---|---|---|
| Callout | aankondiging | `agreed` (Dave, 2026-09-25; see NL-T1) | **Microsoft said «waarschuwing»**. See NL-T1 |
| Audio Beacon | audiobaken | `confirmed` | Microsoft; reviewer Q5 «prima» |
| Marker | markering | `confirmed` | Microsoft; reviewer Q5: fine if used consistently. «opgeslagen plek» might read better in help prose (`provisional`, not swept) |
| Waypoint | routepunt | `confirmed` | Microsoft |
| Intersection | kruispunt | `confirmed` | Microsoft |
| Sleep / Snooze | Slapen / Slaapstand ; Sluimerstand | `confirmed` | Microsoft |
| Traveling / Heading | U rijdt / U loopt naar het noorden | `confirmed` | Microsoft. The vehicle/walking split, spelled out |
| Detail levels | Uitgebreid / Vereenvoudigd / Essentieel / Stil | `agreed` (Dave), `unconfirmed` (speaker) | English renamed 2026-09-30 (C22); literal on Dave's call. The reviewer had Normaal / Beperkt. See NL-L1 |
| Landmarks | herkenningspunten | `unconfirmed` | AI |
| Way to a dead end | %1$s, doodlopend | `agreed` | New template `confect_name_to_dead_end` (code, 2026-09-30). See NL-G1 |

## Rules

### NL-T1 — Callout moved from «waarschuwing» to «aankondiging» (`agreed`, Dave 2026-09-25)

**Decided 2026-09-25: Dutch keeps «aankondiging».** This was weighed against real counter-evidence. Microsoft's «waarschuwing» is still used 79 times in the Soundscape Community Dutch file, and its native translators (Nathanja and Bram Duvigneau, 2023) kept it in all 21 strings they edited that contain it. Dave's view is that Community edits were piecemeal in Weblate and don't settle a term, and that «waarschuwing» ("warning") frames every callout as an alert. Don't restore «waarschuwing» from Microsoft's or the Community's files (C8).

Microsoft's word was «waarschuwingen» ("warnings"), which frames every
callout as an alert. A later AI pass switched all of them (70 now, 0 left) to
«aankondigingen» ("announcements"), which fits the concept better. That
makes it a C14 case where the drift is probably right, but it replaced a
professional choice, so get it confirmed and then defend it.

### NL-B1 — VoiceOver: «om» needs «te» (`agreed`; template «Dubbeltik: %1$s» 2026-09-30)

Reviewer (Q1): would prefer «Tik dubbel om het audiobaken te dempen», but accepts «Dubbeltik: %1$s», dropping the article in the hints. The preferred form needs «te» in about 40 hints, and TalkBack on Android reads those hints too (C13), so the template-only fix was applied. Dropping articles from the hints isn't swept, because it's cosmetic and it would change what TalkBack says as well. The text below is the original diagnosis.

«Dubbel tik om %1$s» + bare-infinitive hints («het audiobaken dempen») gives
«Dubbel tik om het audiobaken dempen» (should be «…te dempen»). ~40 of the 43
hints are affected. Fix the **template only** (C13): «Dubbeltik: %1$s». While
there, «Dubbel tik» should be «Dubbeltik», which is Microsoft's spelling and
Apple's.

### NL-G1 — Dead ends: «Pad, doodlopend» (`agreed`, code 2026-09-30)

Reviewer (Q2): «Doodlopend pad». The path itself is the dead end, not somewhere it leads to. Dave chose a code fix. `confect_name_dead_end` and its use as the `%2$s` of `confect_name_to` are replaced by `confect_name_to_dead_end` («%1$s to dead end») and `confect_name_to_dead_end_via` («%1$s to dead end via %2$s») in `WayGenerator.kt` (`deadEndName`).

The reviewer's exact «Doodlopend pad» was not possible. `%1$s` is either the way type **or a road's own name** («Ladywood to dead end»), so «Doodlopend Ladywood» would be wrong. And «doodlopend»/«doodlopende» would have to agree with the gender of the way type. Dutch uses **«%1$s, doodlopend»** / **«%1$s via %2$s, doodlopend»**, which keeps the reviewer's point and works for both. Every other language got its old output back, built from its own `confect_name_to` plus `confect_name_dead_end`. The text below is the original diagnosis.

`confect_name_to` «%1$s naar %2$s» gives «Pad naar Doodlopende weg»: a
capital letter mid-sentence and no article. Candidates: dead end →
«een doodlopende weg», or the template «Doodlopend %1$s» for this case.

### NL-C1 — Siri phrases are Dutch and live outside Weblate (`agreed`)

The same coupling as FR-C1. **2026-09-30:** the reviewer (Q4) wants verbs («Soundscape, start de route», «…stop het baken»). Only the two phrases that already contain a verb changed: «Soundscape start de route» and «Soundscape stop het baken». They were changed in `nl.lproj/AppShortcuts.strings`, in `Localizable.xcstrings` ("You can say…") and in `help_text_assistant_commands_ios`. The group words omgeving / route / baken / lijst / detail stay as they are, because Siri needs the "<app> <group> <choice>" shape.

### NL-L1 — Detail levels: Uitgebreid / Vereenvoudigd / Essentieel / Stil (`agreed` 2026-09-30, after the English rename)

**Later on 2026-09-30:** the English levels were renamed Simplified / Essential (C22), and Dave chose literal names over the reviewer's Normaal / Beperkt. Round-2 question 4.

Reviewer (Q3). «Gebalanceerd» was an anglicism, and «Rustig» sat too close to «Stil». 9 strings swept. This is the third language (after Polish and French) to reject the literal Balanced/Quiet. The iOS Siri detail choices have no Dutch entries at all (see FR-L1).

### NL-S1 — Capitals only for real names (`confirmed` 2026-09-30)

Reviewer (Q5). Common nouns stay lowercase mid-sentence («doodlopende weg», «markeringen»). Quoted UI labels keep their own capital («Tik op *Markeringen en routes*»), and so do the unquoted button names in `tour_*`, which name a button. Two prose uses fixed (`help_text_routes_content_how_1`, `faq_tip_create_marker_at_bus_stop`).

## Rejected

- **«Tik dubbel om … te dempen»** (reviewer's first choice for Q1): it needs «te» in about 40 hints, which TalkBack also reads. Their accepted fallback «Dubbeltik: %1$s» was used instead.
- **«Doodlopend pad»** exactly as written (Q2): it can't agree with road names or grammatical gender. See NL-G1.
- **Verbs for every Siri group** (Q4): they'd break Siri's "<group> <choice>" shape.

**«waarschuwing» for Callout** (2026-09-25). It is attractive: it's Microsoft's term, and the Community's native Dutch translators kept it in 21 edited strings. It was rejected because it means "warning", and because piecemeal Weblate edits don't settle a term. See NL-T1.

## Questionnaire round 1 — answered 2026-09-28

Q1 → NL-B1, Q2 → NL-G1, Q3 → NL-L1, Q4 → NL-C1, Q5 → «u» `confirmed`, NL-S1, glossary notes.

## Open questions for round 2

Numbered as on `questions-nl.md`; Q5 is "anything else".

1. «Pad, doodlopend» / «Dorpsstraat, doodlopend»: natural?
2. Detail levels after the English rename: Uitgebreid / Vereenvoudigd / Essentieel / Stil (reviewer had Normaal / Beperkt). Also: the Q3 answer was cut off after «Stil».
3. In help texts, would «opgeslagen plek» read better than «markering»?
4. `street_description_since` «Op %1$s, %2$s voorbij %3$s» since 2026-12-05 (was «sinds», which is temporal). AI choice: natural, or «na»? (Replaces the Enhanced-voices question, settled 2026-12-05 from Apple's own label «Verbeterd».)

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`nl-NL.lproj`).
**2025 → 2026-09 — AI passes**, plus Weblate bulk operations.
**2026-09-24 — corpus sweep** with a Microsoft comparison. Nothing uploaded.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 17 were restored to Microsoft's wording and 11 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 17 uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 24 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Near and at were both «Bij»: `directions_near_name` → «Nabij %1$s» and `directions_near_settlement_inline` → «nabij %1$s», matching `directions_near_road_and_settlement`. Full stop added to `settings_reset_button_hint`. Uploaded live.

**2026-09-29 — Full review of all 1586 units, 32 fixes uploaded.** The Weblate log shows no human Dutch edits. The open questions above were not re-flagged. Fixed:
- **Microsoft errors:**
  - «waarin u loopt» → «kijkt» for "facing" in the four `help_text_*_how` button strings and `help_text_my_location_when`.
  - `terms_of_use_medical_safety_disclaimer`: «moeten» → «moet», «mobiele vaardigheden» → «mobiliteitsvaardigheden».
  - `faq_turn_beacon_back_on_question`: «mij» → «mijn».
- **Other meaning fixes:**
  - `relative_clock_direction` «op %1$s uur» («om» is a time of day).
  - English word order in `osm_train_station_named` («Station %1$s»), `osm_subway_named`, both ferry-terminal names, and the two entrance templates («%2$s van %1$s», «…, vanaf %3$s»).
  - `osm_services` «Verzorgingsplaats».
- **NL-T1 leftover:** `callouts_nothing_to_call_out_now` «waarschuwen» → «aankondigen».
- **Other terminology:**
  - `ui_action_button_nearby_markers` «Markers⏎vlakbij» → «Markeringen⏎in de buurt», the name the help and tutorial use.
  - `tour_continue_hint` «tutorial» → «zelfstudie».
  - `osm_generic_landmark` «Oriëntatiepunt» → «Herkenningspunt».
- **Grammar:**
  - Stray «te» in `location_detail_exit_full_screen_hint` and `all_places_nearby_description`.
  - `help_config_voices_content_ios` («door naar … te gaan en op een stem te tikken»).
  - `help_text_assistant_when` («als u om een aankondiging vraagt, wordt de app niet geopend»; «Bluetooth-koptelefoon»).
- **Formatting:**
  - Lower-case `settings_collapse_section` / `settings_expand_section` hints.
  - *…* restored in `help_text_routes_content_how_1`.
  - Sentence case for six OSM names.

Uploaded with `--skip-validate`; all 32 re-fetched and matched exactly.

**2026-09-30 — first reviewer's questionnaire applied.** Answers received 2026-09-28 and held until Dave chose to proceed. 12 strings in `/tmp/translation-review/nl-findings.json`. Siri phrases changed in the iOS files. NL-G1 needed a code change (new dead-end templates) and values for all 45 languages. The 12 strings were uploaded and verified live the same day. The dead-end values wait until Weblate has the new keys.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 23 flagged, 19 applied in `075e376b0`. Findings: `translations/review/2026-09-30-all-languages/nl-findings.json`.
Most serious fixed:
- `faq_why_does_beacon_disappear_answer`: «met name» means «particularly/notably», not «fundamentally»;
- `osm_lift_gate`: OSM barrier=lift_gate is a boom barrier (arm that swings up), which Dutch calls «slagboom».
- `osm_sally_port`: «Sallypoort» isn't Dutch;
Held for a person: `help_config_voices_content_ios` (reviewer: unconfirmed).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «het spoor» / «de tramlijn», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-05 — full review (1697 units), no speaker involved.** 29 flagged, all applied in `0810f0157`. `street_description_since` «sinds» (time) → «voorbij» (asked as Q4); iOS voices help: «Verbeterd» and «Lezen en spreken», Apple's labels (settles the old Q4); «Imperial» → «Imperiaal»; `preview_go_hint` imperative → infinitive; exit-full-screen label capitalised; «Dat voltooit de zelfstudie» → «Hiermee is de zelfstudie voltooid»; «audionavigatie», «wifi». Place types that shared a word: garages «Garageboxen» (was «Autogarages», = car repair), dressmaker «Naaiatelier» (= tailor), lifeguard tower «Reddingstoren» and rescue station «Reddingsstation» (were «Reddingspost»), motor «Motorvoertuigenzaak» (= motorcycle); crane «Hijskraan» (not a tap), dormitory «Studentenhuis», trade, tax, metal construction, works; three bracketed glosses removed (read aloud). English link text in the three credits translated («OpenStreetMap-bijdragers»). All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track` stays «Baan» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Landweg» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 42 flagged, 42 applied. All word choices are AI, `unconfirmed`. Most serious:
- `help_offline_import_description`, `help_offline_share_description` and `offline_maps_export_failed` said «je» → «u».
- `directions_on_road_and_settlement_since` «sinds» is about time → «voorbij», as in `street_description_since`. Open question 4 asks about the same word.
- The six `relative_left_right_direction_*` strings changed were not normal Dutch → «Linksvoor», «Rechtsachter», «Vóór u» and so on.
- `osm_ridge` «Kam» is heard as a hair comb → «Bergkam»; `osm_horse_stile` was a road crossing → «Overstap voor paarden»; `osm_sally_port` «Uitvalspoort» is a castle gate → «Beveiligde toegangssluis».

Also changed: `relative_left_right_direction_ahead_left`, `relative_left_right_direction_ahead_right`, `relative_left_right_direction_behind_left`, `relative_left_right_direction_behind_right`, `relative_left_right_direction_ahead`, `relative_left_right_direction_behind`, `menu_manage_locale`, `settings_voice_command_listening_prompt_description`, `settings_mix_audio_description`, `faq_why_not_every_business_question`, `faq_difference_from_map_apps_question`, `permissions_required`, `new_version_info_completed`, `osm_contact_line` «Bovenleiding», `osm_town` «Kleine stad», `osm_kiln` «Keramiekoven», `osm_pylon` «Hoogspanningsmast», `osm_block` «Betonblok», `osm_religion` «Religieuze plek», `osm_sport` «Sportlocatie», `osm_rc_car` «Baan voor radiografisch bestuurde auto’s», `osm_multi` «Multifunctionele sportlocatie», `osm_jersey_barrier` «Betonnen wegafscheiding», `osm_unmanaged_crossing` «Oversteekplaats zonder verkeerslichten», `osm_full_height_turnstile` «Tourniquet op volle hoogte», `osm_bunker_silo` «Sleufsilo», `osm_ambulance_station` «Ambulancepost», `osm_pavillion` «Sportpaviljoen», `osm_american_football` «American-footballveld», `osm_gas_station` «Tankstation», `osm_motocross` «Motorcrossbaan», `osm_swimming_area` «Zwemplek», `osm_climbing` «Klimplek», `osm_pitch_free_flying` «Paraglidinglocatie», `osm_realtor` «Makelaarskantoor».

**2026-12-28 — serious faults found by a full review, no speaker involved.** The English comments of the map feature strings had been corrected since the review before. All `unconfirmed`.
- `osm_beacon` «Baken» is the app's own word for its audio beacon → «Scheepvaartbaken»
- `osm_fireplace` «Haard» is a fireplace, not a shop → «Haardenwinkel»
- `osm_rigger` «Hijsmonteur» works with lifting gear, not sailing boats → «Scheepstuiger»
- `osm_access_point` «Toegangspunt» is an entrance or a Wi-Fi access point → «Locatiebord voor noodgevallen»
- `tour_beacon_demo_locked` «vlak voor u houden» is heard as "right in front of you" → «plat voor u houden», as in the help pages

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_sun_protection` «Zonnebeschermingswinkel» → «Zonweringsbedrijf»
- `osm_diving` «Duiklocatie» → «Schoonspringlocatie»
- `osm_food` «Voedselwinkel» → «Levensmiddelenwinkel»
- `osm_insulation` «Isolatie» → «Isolatiebedrijf»
- `osm_airfield` «Vliegveld» → «Militair vliegveld»
- `osm_transit` «Route openbaar vervoer» → «Tram- of metrolijn»
- `osm_navigationaid` «Navigatiehulpmiddel» → «Luchtvaartnavigatiemiddel»
- `osm_training_area` «Oefenterrein» → «Militair oefenterrein»
- `osm_signal` «Signaal» → «Spoorwegsein»
- `osm_energy` «Energiebedrijf» → «Winkel voor energieapparatuur»
- `osm_beach_resort` «Strandresort» → «Strandbad»

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Bewaking» → «Bewakingscamera»
- `osm_handicraft` «Ambachtelijke winkel» → «Ambachtelijke werkplaats»
- `osm_range` «Schietterrein» → «Militair schietterrein»
- `osm_apartment` «Appartement» → «Vakantieappartement»
- `osm_chalet` «Chalet» → «Vakantiehuisje»
- `osm_covered_pavilion` «Overdekt paviljoen» → «Overkapping»
- `osm_turntable` «Draaischijf» → «Locomotiefdraaischijf»
- `osm_forestry` «Bosbeheer» → «Bosbeheerkantoor»
- `osm_educational_institution` «Onderwijsinstelling» → «Kantoor van onderwijsorganisatie»
- `osm_free_flying` «Vrij vliegen» → «Paraglidinglocatie»
- `osm_vacant` «Leegstaand pand» → «Leegstaande winkel»
- `osm_terminal` «Terminal» → «Luchthaventerminal»
- `osm_games` «Spellenwinkel» → «Bordspellenwinkel»
- `osm_jeweller` «Juwelier» → «Goudsmederij»
- `osm_retail` «Winkel» → «Winkelgebouw»
- `osm_music` «Muziekwinkel» → «Platenwinkel»
- `osm_art` «Kunstwinkel» → «Kunsthandel»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire-poort» → «Draadpoort».
- `osm_swing_gate` «Draaipoort» → «Draaiboom».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_paddle_tennis` «Paddletennis» → «Padel»
- `osm_works` «Fabriekscomplex» → «Fabriek»
- `osm_stand_builder` «Standbouwer» → «Beursstandbouwer»
- `osm_public` «Openbare voorziening» → «Openbaar gebouw»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Locatie van een kernexplosie» → «Locatie van een kernproef»
- `osm_apartments` «Appartementen» → «Appartementengebouw»

**2026-12-29 — changed strings reviewed against the corrected English comments, no speaker involved.** Names that meant something other than their comment, or could be heard as something else, and some that weren't the usual word. All `unconfirmed`.
- `stationary_on_way` «U beweegt niet op %1$s» → «U staat stil op %1$s»
- `osm_clinic` «Kliniek» → «Medisch centrum»
- `osm_milestone` «Mijlpaal» → «Kilometerpaal»
- `osm_transformer_tower` «Transformatormast» → «Transformatortoren»
- `osm_parking_entrance` «Ingang parkeerterrein» → «Ingang parkeergarage»
- `osm_painter` «Schilder» → «Huisschilder»
- `osm_reservoir` «Waterreservoir» → «Spaarbekken»
- `osm_9pin` «9-pinsbaan» → «Kegelbaan»
- `osm_kneipp_water_cure` «Kneipp-Waterkuur» → «Kneippbad»
- `osm_transportation` «Vervoersvoorziening» → «Gebouw voor openbaar vervoer»
- `osm_cattle_grid` «Koeienrooster» → «Veerooster»
- `osm_hunting_stand` «Jachtuitkijkpost» → «Hoogzit»
- `osm_speed_camera` «Snelheidscamera» → «Flitspaal»
- `osm_veterinary` «Dierenkliniek» → «Dierenarts»
- `osm_variety_store` «Winkel met diverse artikelen» → «Discountwinkel»
- `osm_caravan_site` «Caravanplaats» → «Caravan- en camperterrein»
- `osm_beverages` «Drankwinkel» → «Drankenwinkel»
- `osm_slipway` «Boothelling» → «Trailerhelling»
- `osm_stable` «Stal» → «Paardenstal»
- `osm_kent_carriage_gap` «Kent-doorgang voor koetsen» → «Doorgang voor koetsen»

Left for a speaker: `osm_cycle_barrier` «Versmalde doorgang fietspad» is Microsoft's wording. Is «Fietssluis» what people say?

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `intersection_approaching_intersection_distance`: «Kruispunt %1$s verwijderd» → «Kruispunt over %1$s». Heard as: 'junction 10 metres removed'.
- `directions_name_is_currently` (and 1 like it): «%1$s is nu %2$s.» → «%1$s ligt nu op %2$s.». Heard as: the library is now 40 metres (its size).
- `confect_name_next_to`: «%1$s naast %2$s» → «%1$s langs %2$s». Heard as: a path standing beside the water.

Left for a speaker, or for code:
- `directions_along_traveling_*` «U rijdt naar het noorden langs %1$s» is Microsoft's wording, but was heard as driving beside the road. «op» or «over»?
- `osm_path` and `osm_road` after «Op»: «Op Pad» and «Op Weg» were heard as the idioms "out and about" and "on my way". Needs code («een pad») or another word.

**2026-12-29 — articles before roads are chosen in code (C18), no speaker involved.** An unnamed way takes its article: «Op een weg tussen…», «Op een pad…».

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_along_heading_n` (and 15 like it): «U loopt naar het noorden {nl:langs %1$s}» → «U loopt naar het noorden {nl:op %1$s}». Heard as: you are walking past Main Street / looking past Main Street.
- `callouts_audio_beacon_distance`: «Het baken is momenteel %1$s verwijderd» → «Het baken is momenteel %1$s bij u vandaan». Heard as: the beacon has been removed / is removed 1.2 km.
- `directions_away_from_settlement`: «weg van %1$s, %2$s achter u» → «met %1$s %2$s achter u». Heard as: 'the M80 road of Cumbernauld', then 1.3 km behind you.
- `osm_shelter`: «Schuilplaats» → «Schuilhuisje». Heard as: a hiding place or refuge from danger.
- `osm_information_map`: «Kaartbord» → «Informatiebord met plattegrond». Heard as: a cardboard or card board of some kind.
- `action_no_route_active`: «Er wordt geen route afgespeeld» → «Er is geen route actief». Heard as: no route is being played back, like a recording.

Riding is still «langs» (open, above); walking is now «op», so decide the riding strings to match.
