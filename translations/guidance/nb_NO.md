# Norwegian Bokmål (nb_NO) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` (Weblate code `nb_NO`, resource dir `values-nb`) |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional nb-NO iOS localisation (C14). 212 of 359 shared keys still verbatim, 26 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | «du», consistent with Microsoft, `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

Norwegian started from Microsoft's professional translation (C14), and every
core term is still Microsoft's. There are no defects:
- The VoiceOver template composes correctly («Dobbelttrykk for å slå av
  lydsignalet»).
- «blindvei» is lowercase. «Sti til blindvei» was heard as leading to another road, so since 2026-12-29
  it is «Sti, blindvei».
- The Siri phrases (`nb.lproj`) match the help text.

Questions are confirmations. Questions: `docs/translation-questions/questions-nb_NO.md`
(Q1…Q5).

## Glossary

| English | Norwegian | Status | Note |
|---|---|---|---|
| Callout | melding | `confirmed` | Microsoft |
| Audio Beacon | lydsignal | `confirmed` | Microsoft |
| Marker | markør | `confirmed` | Microsoft |
| Waypoint | veipunkt | `confirmed` | Microsoft |
| Intersection | veikryss | `confirmed` | Microsoft |
| Sleep / Snooze | dvalemodus ; pausemodus | `confirmed` | Microsoft |
| Traveling / Heading | Kjører / Du går mot nord | `confirmed` | Microsoft. The vehicle/walking split |
| Detailed / Simplified / Essential / Silent | Detaljert / Forenklet / Grunnleggende / Lydløs | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Detaljert / Balansert / Stille / Lydløs |
| dead end | blindvei | `unconfirmed` | AI |

## Rules

### NB-B1 — Hints are infinitives (`agreed`, fixed 2026-09-29)

Accessibility hints go into «Dobbelttrykk for å %1$s» (and TalkBack's «…for å <label>»), so they must be infinitives («dele», «høre», «legge til»), as Microsoft wrote them, never imperatives («del», «hør», «legg til»). Check any new hint. See DA-B1.

### NB-C1 — Siri phrases are Norwegian and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

Nothing yet.

## Open questions

1. Callout «melding»: confused with text messages or notifications?
2. The four detail levels (Detaljert / Forenklet / Grunnleggende / Lydløs), renamed 2026-09-30 (C22): clear by ear? Better names for the middle two?
3. Siri phrases «Soundscape omgivelser / rute / lydsignal / stopp lydsignal…»: natural?
4. New place names «Koie», «Pengespillhall», «Passasjegrind», «Parkeringsbås», «Helligdom ved veien» (2026-12-07 review, AI coinages): natural?
5. Anything else.

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`nb-NO.lproj`).
**2025 → 2026-09 — AI passes**, plus Weblate bulk operations.
**2026-09-24 — corpus sweep** with a Microsoft comparison. Nothing uploaded.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 22 were restored to Microsoft's wording and 3 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 22 uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Rugby → «Rugby league-bane» / «Rugby union-bane» (both had been «Rugbybane»). Uploaded live.

**2026-09-29 — Full review of all 1586 units, 38 fixes uploaded.** The Weblate log shows no human Norwegian edits. Fixed:
- **30 accessibility hints** had drifted from Microsoft's infinitives to imperatives (NB-B1), including the collapse/expand section hints.
- **`ui_action_button_nearby_markers`:** «Markører⏎I nærhet» → «Markører⏎i nærheten».
- **Typos and parse errors:** «en knappene» → «en av knappene»; «alternativet for å *Del*» → «alternativet *Del*».
- **Markup:** *…* restored in `help_text_routes_content_how_1`.
- **Tunnel callouts:** «går inn» → «kjører inn» (travel mode). Since 2026-10-19 there are walking and vehicle keys (C29): walking «Du går inn i…», `_vehicle` keeps «Du kjører inn i…».
- **`menu_open_source_licenses`:** «Lisenser for åpen kildekode» (it read as a command).
- **`osm_deli`:** «Delikatessebutikk».

Uploaded with `--skip-validate`; all 38 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 22 flagged, 19 applied in `d93638c56`. Findings: `translations/review/2026-09-30-all-languages/nb_NO-findings.json`.
Most serious fixed:
- `faq_when_to_use_soundscape_answer`: The five user testimonials lost their quotation marks, so they read (and are heard) as Soundscape's own first-person claims rather than quoted users;
- `help_text_nearby_markers_how`: English says "up to four markers";
- `osm_post_box`: «Postboks» is a P.O. box (rented box at a post office);
Held for a person: `terms_of_use_service_agreement` (legal text).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «jernbanen» / «trikkelinjen», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-07 — full review (1697 units), no speaker involved.** 21 fixes in `994da4c51`: credit link text translated; iOS voices help quotes Apple's «Forbedret», «Opplesing og tale», «Opplest innhold» (Enhanced had been left in English); full-screen map buttons are labels; «Kissing-gate»/«Hampshire-gate» → «Passasjegrind»/«Hampshire-grind» («gate» is 'street'); «%1$s T-banestasjon»; callout settings help «stikkveier», the word callouts use; names shared by two place types split (hut «Koie», airfield «Flyfelt», works «Fabrikk», pedestrianised area, parking space, dressmaker, adult gaming centre). New coinages asked in Q4. Cabin/chalet («Hytte») and airport/aerodrome («Flyplass») still share a word.

**2026-12-28 — `osm_track` is «Sti», the same word as Path (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". The word before the review was misleading or unclear, and «Traktorvei» was tried the same day and undone: Dave prefers Path to a forest, field or tractor road. The shared word is deliberate.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 68 flagged, 64 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `directions_on_road_and_settlement_since` and `street_description_since` «siden» means "ago" → «etter».
- `route_detail_action_start_route_reverse` «i revers» is a car's reverse gear → «i omvendt rekkefølge».
- `osm_barracks` «Barakker» are workmen's huts → «Kaserne»; `osm_cliff_diving` «Klippestup» is a precipice → «Klippestuping»; `osm_tax` «Skattekontor» is the tax authority → «Skatterådgiver»; `osm_pylon` → «Høyspentmast».
- `settings_voice_command_listening_prompt_description` told the user to read a prompt aloud → «Sier fra at appen lytter før …».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them. Named ferry and train stations lost their hyphen («%1$s togstasjon»), like the metro one.

Words made consistent: main menu «Hovedmeny» (was «Toppmeny»), «offlinekart», «stedstjenester», note «notat», «markere», «destinasjonen» (not «målet»), «virksomhet» (not «bedrift»), direction of travel «bevegelsesretningen», plain hyphens. Also changed: `menu_manage_locale` «Språk og region», `settings_mix_audio` «Bland lyd …» and its quote in the help, `relative_left_right_direction_left`/`_right` «Til venstre»/«Til høyre», `osm_covered_pavilion` «Overbygd paviljong» (Microsoft's «Paviljong» left out "covered"), `osm_pavillion` «Klubbhus», `osm_services` «Rasteplass», `osm_shelter` «Leskur», and swimming, paragliding, toy shop and beach volleyball names that differed for the same English.

Kept as Microsoft's: «Korsbom», «Parkeringsinngang», «Telefon», «kunngjør» in `faq_why_not_every_business_question`, «angitt» in the beacon messages.

Left for a speaker: setting a beacon is «angi» in Microsoft's text and the beacon messages but «sette» in our help pages, so which one everywhere? `beacon_styles_drop` «Slipp» (Microsoft's, "let go"): «Dråpe»? `osm_chemist` is «Apotek», the same as the pharmacy. `osm_fire_flapper` is a whole phrase: «Brannsmekker»?

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_newsagent` «Kiosk» → «Aviskiosk»
- `osm_chalet` «Hytte» → «Feriehytte»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Tilgangspunkt» → «Redningspunkt»
- `osm_sun_protection` «Butikk for solbeskyttelse» → «Butikk for solskjerming»
- `osm_coffee` «Kafé» → «Kaffebutikk»
- `osm_diving` «Dykking» → «Stuping»
- `osm_fireplace` «Peis» → «Peisbutikk»
- `osm_craft` «Hobby- og håndverksbutikk» → «Hobbybutikk»
- `osm_chemist` «Apotek» → «Helse- og skjønnhetsbutikk»
- `osm_rigger` «Riggarbeider» → «Riggverksted for seilbåter»
- `osm_beauty` «Skjønnhetsbutikk» → «Skjønnhetssalong»
- `osm_food` «Matutsalg» → «Matbutikk»
- `osm_insulation` «Isolasjon» → «Isolasjonsfirma»
- `osm_airfield` «Flyfelt» → «Militær flyplass»
- `osm_transit` «Kollektivrute» → «Trikk- eller T-banelinje»
- `osm_navigationaid` «Navigasjonsmerke» → «Flynavigasjonsanlegg»
- `osm_training_area` «Øvingsområde» → «Militært øvingsområde»
- `osm_signal` «Signal» → «Jernbanesignal»
- `osm_energy` «Energiselskap» → «Energiutstyrsbutikk»
- `osm_beach_resort` «Strandresort» → «Badestrand med fasiliteter»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_sump_buster` «Høydehinder» → «Bilsperre i veien». Height obstacle suggests a limit on headroom; this is a block in the road surface that damages ordinary cars.
- `osm_folly` «Folly» → «Prydbygning». The English word is left untranslated and means nothing to a Norwegian listener; this is a building made only for decoration.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Overvåkning» → «Overvåkningskamera»
- `osm_handicraft` «Håndverksbutikk» → «Håndverksverksted»
- `osm_range` «Skytebane» → «Militært skytefelt»
- `osm_apartment` «Leilighet» → «Ferieleilighet»
- `osm_covered_pavilion` «Overbygd paviljong» → «Takoverbygg»
- `osm_multi` «Flerbruksanlegg» → «Flerbruksidrettsanlegg»
- `osm_turntable` «Dreieskive» → «Svingskive for lokomotiver»
- `osm_forestry` «Skogbruk» → «Skogbrukskontor»
- `osm_educational_institution` «Utdanningsinstitusjon» → «Kontor for utdanningsorganisasjon»
- `osm_free_flying` «Friflyging» → «Paraglidingområde»
- `osm_vacant` «Ledig lokale» → «Tom butikk»
- `osm_terminal` «Terminal» → «Flyplassterminal»
- `osm_games` «Spillbutikk» → «Brettspillbutikk»
- `osm_retail` «Detaljhandel» → «Butikkbygg»
- `osm_music` «Musikkbutikk» → «Platebutikk»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire-grind» → «Trådgrind».
- `osm_kent_carriage_gap` «Kent-vognspalte» → «Stolpesperre for biler». A word-for-word copy that is not understandable; this is a row of posts that stops cars.
- `osm_swing_gate` «Svingport» → «Svingbom».
- `osm_horse_stile` «Hestepassasje» → «Lav sperre på ridesti».
- `directions_name_is_currently_street_address` «%1$s er nå %2$s. Adressen er %3$s.» → «Avstanden til %1$s er nå %2$s. Adressen er %3$s.». When only a distance is given, X er nå 700 meter sounds like the size of the place, not how far away it is.
- `directions_name_is_currently` «%1$s er nå %2$s.» → «Avstanden til %1$s er nå %2$s.». When only a distance is given, X er nå 700 meter sounds like the size of the place, not how far away it is.
- `osm_debris` «Rusk» → «Hindringer på bakken». Rusk means specks or bits of litter; this is rubble or material blocking the way.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_stand_builder` «Standbygger» → «Messestandbygger»
- `osm_public` «Offentlig anlegg» → «Offentlig bygning»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Sted for kjernefysisk eksplosjon» → «Sted for atomprøvesprengning»
- `osm_apartments` «Leiligheter» → «Boligblokk»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_monitoring_station` «Overvåkningsstasjon» → «Målestasjon»
- `osm_candles` «Lysbutikk» → «Stearinlysbutikk»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `osm_road`: «Vei» → «Bilvei». Heard as: 'On the way that joins...': 'på vei' is the fixed phrase for 'on the way'.
- `confect_name_to_dead_end` (and 1 like it): «%1$s til blindvei» → «%1$s, blindvei». Heard as: a road that leads to some other road, which is a dead end.

For a speaker: is «Bilvei» right for an unnamed road in the country?

**2026-12-29 — articles before roads are chosen in code (C18), no speaker involved.** An unnamed way takes its article: «På en bilvei som forbinder…».

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_to_via` (and 2 like it): «%1$s til %2$s via %3$s» → «%1$s via %3$s til %2$s». Heard as: a path to Douglas House, whose main entrance is through a tunnel.
- `relative_degrees_direction`: «one: ved %1$s grad | other: ved %1$s grader» → «one: retning %1$s grad | other: retning %1$s grader». Heard as: '20 metres, at 30 degrees', worded like a temperature.
- `directions_facing_n` (and 15 like it): «Du står mot nord» → «Du står vendt mot nord». Heard as: standing towards the north along the street; not clearly the way you are facing.
- `confect_name_next_to` (and 1 like it): «%1$s ved siden av %2$s» → «%1$s langs %2$s». Heard as: a path at the side of Allander Water, as if beside an object.
- `action_no_route_active`: «Ingen rute spilles av» → «Ingen rute er i gang». Heard as: no route is being played back, like a recording.

**2026-12-31 — `check-translations.py` findings fixed, no speaker involved.** AI choices, `unconfirmed`. Three names were shared by two features: `osm_tax` «Skatterådgiver» → «Skatterådgivning», `osm_water_works` «Vannverk» → «Vannbehandlingsanlegg» (`osm_water_utility` keeps «Vannverk»), `osm_stone` «Stein» → «Kampestein» (`osm_rock` keeps «Stein»).

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The five `_via` strings say «via en %2$s»: «en sti via Trapp» sounded like a place name. Trapp, tunnel and bro all take «en». AI, `unconfirmed`.
