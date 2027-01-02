# Danish (da) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional da-DK iOS localisation (C14). 165 of 359 shared keys still verbatim, **73 drifted**, the most of any language |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | «du», consistent with Microsoft, `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

Danish started from Microsoft's professional translation (C14). It has
drifted the most, but on inspection the drift is mostly tidying:
- It consolidated Microsoft's own «markør»/«mærke» split to «mærke» (130 vs 2).
- «waypoint» became «vejpunkt».
- «Kører nord» became «Kører mod nord» (24 compass strings).
- Beacon sound names were renamed. See DA-T1, since those are names users
  may know.

The VoiceOver template composes correctly («Dobbelttryk for at slå lydfyret
fra»). The Siri phrases (`da.lproj`) match the help text. Questions:
`docs/translation-questions/questions-da.md` (Q1…Q6).

## Glossary

| English | Danish | Status | Note |
|---|---|---|---|
| Callout | lydbesked | `confirmed` | Microsoft |
| Audio Beacon | lydfyr | `confirmed` | Microsoft |
| Marker | mærke | `confirmed` | Microsoft's majority form, now consistent |
| Waypoint | vejpunkt | `unconfirmed` | Microsoft mixed «vejpunkt» and «waypoint». Now consistent |
| Intersection | (vej)kryds | `confirmed` | Microsoft said «kryds», and some strings now say «vejkryds» |
| Sleep / Snooze | Dvale / I dvale ; Slumrer | `confirmed` | Microsoft. Snooze restored from «I slumretilstand» 2026-09-25 (C14 parity) |
| Detailed / Simplified / Essential / Silent | Detaljeret / Forenklet / Essentiel / Lydløs | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Detaljeret / Balanceret / Stille / Lydløs |
| dead end | Blind vej | `unconfirmed` | AI. See DA-G1 |

## Rules

### DA-T1 — Beacon style names were renamed (`unconfirmed`)

`beacon_styles_*`: «Hammer» → «Kølle», «Dråbe» → «Drop», «Glitre» →
«Glimmer», «Igangværende» → «Nuværende», «Oprindelig» → «Original». These
are the names of sounds users choose between, and long-time users may know
the Microsoft ones. Ask whether the renames are improvements or churn.

### DA-G1 — «til Blind vej» (`agreed` defect, `unconfirmed` wording)

`confect_name_to` «%1$s til %2$s» gives «Sti til Blind vej», with a capital
letter mid-sentence. Danish usually writes «blindvej» as one word. Candidate:
«blindvej» (lowercase, one word), with or without «en».
**2026-12-29:** «til blindvej» was heard as leading to some other cul-de-sac, so the template is now
«%1$s, ender blindt» (AI choice).

### DA-B1 — Hints are infinitives (`agreed`, fixed 2026-09-29)

Accessibility hints (`*_hint`, `*_acc_hint`) are inserted into «Dobbelttryk for at %1$s» on iOS, and TalkBack builds «…for at <label>» from them on Android. They must be infinitives («gemme», «høre», «åbne»), as Microsoft wrote them, never imperatives («gem», «hør», «åbn»). Check any new hint for this.

### DA-T2 — Shop names end in a shop word (`agreed`, fixed 2026-09-29)

An `osm_*` "… Shop" is announced as a place, so it needs -butik, -forretning, -handel or -forhandler («Isbutik», «Dyrehandel»), not the bare goods («Is», «Kæledyr»), which are heard as the object itself.

### DA-C1 — Siri phrases are Danish and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

Nothing yet.

## Open questions

Numbered as on the questionnaire.

1. «Sti, ender blindt», since 2026-12-29: natural? (DA-G1)
2. The four detail levels (Detaljeret / Forenklet / Essentiel / Lydløs), renamed 2026-09-30 (C22): clear by ear?
   Better names for the middle two?
3. Siri phrases «Soundscape omgivelser / rute / lydfyr / stop lydfyr…»: natural?
4. Shop names «Isbutik», «Kaffebutik», «Dyrehandel», «Isenkræmmer»…: natural? (DA-T2, AI coinages)
5. New place names «Arkadehal», «Materialist», «Autocamperplads», «Storby», «Sivegade» (2026-12-07 review, AI coinages): natural?
6. Anything else.

*Settled 2026-09-25 (C14 drift pass): beacon sound names restored to
Microsoft's («Hammer», «Dråbe», «Glitre»), DA-T1; compass phrasing restored to
Microsoft's «Kører nord». The «facing» strings left that wording on 2026-12-29 (see the end of this
file).*

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`da-DK.lproj`).
**2025 → 2026-09 — AI passes**, plus Weblate bulk operations.
**2026-09-24 — corpus sweep** with a Microsoft comparison. Nothing uploaded.

**2026-09-25 — Sleep/Snooze iOS parity (Dave's decision, C14).** `sleep_snoozing` → «Slumrer».

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 63 were restored to Microsoft's wording and 8 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 63 uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Full stop removed from `location_detail_full_screen_for_edit_hint`. Uploaded live.

**2026-09-29 — Full review of all 1586 units, 101 fixes uploaded.** The Weblate log shows no human Danish edits. Fixed:
- **24 accessibility hints** had drifted from Microsoft's infinitives to imperatives, which breaks «Dobbelttryk for at %1$s» (DA-B1).
- **66 `osm_*` shop names** were bare nouns (DA-T2). These are my coinages, `unconfirmed`: «Isbutik», «Kaffebutik», «Dyrehandel», «Isenkræmmer», «Spiritusbutik», «Urforretning»…
- **Microsoft errors:**
  - `first_launch_headphones_message_1`: «skal du bruge dem nu» → «så find dem frem nu».
  - `first_launch_beacon_message_1`: «det lyd» → «lyden».
  - `faq_what_can_I_set_question` → «Hvad kan jeg sætte et lydfyr på?».
  - «råbe op» → «annoncere» in the two `first_launch_callouts_*` strings.
- **Other:**
  - `no_language_selected` «Intet sprog».
  - `settings_theme_dark` «Mørkt».
  - `voice_cmd_explain_dynamic_markers`: «markører» → «mærker».
  - `osm_generic_landmark` «Landemærke».
  - *…* restored in `help_text_routes_content_how_1`.
  - `osm_tag_ferry_terminal_named` lower-case «færgeterminal».

Uploaded with `--skip-validate`; all 101 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 87 flagged, 85 applied in `8a690d674`. Findings: `translations/review/2026-09-30-all-languages/da-findings.json`.
Most serious fixed:
- `osm_post_box`: false friend. Danish «postboks» is a P.O. box; a street post box is «postkasse».
- `osm_tax`: «Skat» is heard as the Danish tax authority (Skattestyrelsen, known as SKAT) or simply "tax".
- `osm_car`: «Bil» just means "car", so a car dealership is announced as if a car were there.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «jernbanen» / «sporvognslinjen», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-07 — full review (1697 units), no speaker involved.** 38 fixes in `a02b8d559`: false friends «aflytning», «støtte», «udtalt» fixed; «1,6 km siden» → «efter»; share message word order; notifications permission → «Notifikationer» (Android's word); credit link text translated; iOS voices help quotes Apple's «Forbedret», «Læs og tal», «Oplæst indhold»; the three full-screen map buttons are labels (their English note says they are not read after «Dobbelttryk for at», so DA-B1 does not apply to them); sport/place names that named the object (kælk, gokart, kano…) now name the place; city «Storby», shared space «Sivegade», chemist «Materialist» and others to split shared words. New coinages asked in Q5. `osm_karting` and `osm_pitch_karting` now both «Gokartbane»: same place.

**2026-12-28 — `osm_track` stays «Spor» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Markvej» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 37 flagged, 36 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `street_description_since` «125 m siden» means "125 m ago" → «efter»; `street_description_until` «indtil» is time → «til».
- `settings_voice_command_listening_prompt_description` told the user to read a prompt aloud → «Siger, at der lyttes, før talegenkendelsen starter.»
- `osm_sump_buster` «Sump-bremse» (a swamp brake) → «Bilspærre»; `osm_busway` «Busbane» is a bus lane → «Busvej»; `osm_kiln` «Ovn» → «Keramikovn».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.

Words made consistent: main menu «Hovedmenu» (was «Topmenu»), service road «stikvej», location «placering» (not «lokalitet»), quotes »…«, media controls mode «Mediebetjeningstilstand». Also changed: `menu_manage_locale` «Sprog og region», `osm_water`, `osm_block`, `osm_pitch` «Sportsbane», `osm_pavillion` «Klubhus», `osm_religion`, `osm_transportation`, `osm_climbing_adventure`, `osm_jersey_barrier`, `osm_unmanaged_crossing` «Fodgængerovergang uden lyssignal», and swimming, paragliding and estate agent names that differed for the same English.

Kept as Microsoft's: «Lytte til Soundscape», «vælg dine præferencer», «alle forretninger», «Nærmer sig kryds», «Telefon», «Indgang» for a parking entrance.

Left for a speaker: `sleep_wake_up_now` «Aktivér nu» (Microsoft's, "activate now"): would «Væk nu» be clearer?

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Adgangspunkt» → «Redningspunkt»
- `osm_sun_protection` «Butik med solbeskyttelse» → «Markiseforretning»
- `osm_diving` «Dykning» → «Udspring»
- `osm_fireplace` «Pejs» → «Brændeovnsbutik»
- `osm_rigger` «Rigger» → «Bådrigger»
- `osm_food` «Spisested» → «Fødevarebutik»
- `osm_insulation` «Isolering» → «Isoleringsfirma»
- `osm_airfield` «Flyveplads» → «Militær flyveplads»
- `osm_transit` «Rute for offentlig transport» → «Letbane- eller metrolinje»
- `osm_navigationaid` «Navigationsmærke» → «Flynavigationsanlæg»
- `osm_training_area` «Træningsområde» → «Militært øvelsesområde»
- `osm_signal` «Signal» → «Jernbanesignal»
- `osm_energy` «Energiselskab» → «Butik med energiudstyr»
- `osm_beach_resort` «Strandresort» → «Badestrand med faciliteter»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_pitch_cycling` «Cykelbane» → «Cykelløbsbane». "Cykelbane" is the Danish term for a painted cycle lane on a road, not a track for racing or training.
- `osm_transformer_tower` «Transformatormast» → «Transformatortårn». "Mast" is a pole or pylon, but this is a small tall building housing a transformer.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Overvågning» → «Overvågningskamera»
- `osm_handicraft` «Kunsthåndværksbutik» → «Kunsthåndværksværksted»
- `osm_range` «Skydebane» → «Militært skydeterræn»
- `osm_apartment` «Lejlighed» → «Ferielejlighed»
- `osm_chalet` «Chalet» → «Feriehus»
- `osm_covered_pavilion` «Overdækket pavillon» → «Overdækning»
- `osm_turntable` «Drejeskive» → «Jernbanedrejeskive»
- `osm_forestry` «Skovbrug» → «Skovbrugskontor»
- `osm_educational_institution` «Uddannelsesinstitution» → «Kontor for uddannelsesorganisation»
- `osm_free_flying` «Fri flyvning» → «Paraglidingområde»
- `osm_vacant` «Tom ejendom» → «Tom butik»
- `osm_terminal` «Terminal» → «Lufthavnsterminal»
- `osm_games` «Spilbutik» → «Brætspilsbutik»
- `osm_retail` «Detailhandel» → «Butiksbygning»
- `osm_music` «Musikforretning» → «Pladebutik»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_swing_gate` «Svingport» → «Svingbom».
- `osm_sally_port` «Udfaldsport» → «Sikkerhedssluse». "Udfaldsport" is an obscure fortress term that doesn't convey a secure entrance with two sets of doors.
- `directions_name_is_currently_street_address` «%1$s er i øjeblikket %2$s. Adressen er %3$s.» → «%1$s er i øjeblikket i en afstand af %2$s. Adressen er %3$s.». "X er i øjeblikket 700 meter" doesn't say it is a distance away and can sound like a size when no direction follows.
- `directions_name_is_currently` «%1$s er i øjeblikket %2$s.» → «%1$s er i øjeblikket i en afstand af %2$s.». "X er i øjeblikket 700 meter" doesn't say it is a distance away and can sound like a size when no direction follows.
- `osm_hampshire_gate` «Hampshire-låge» → «Trådlåge».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Industrianlæg» → «Fabrik»
- `osm_stand_builder` «Standbygger» → «Messestandbygger»
- `osm_public` «Offentligt anlæg» → «Offentlig bygning»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Sted for nuklear eksplosion» → «Sted for atomprøvesprængning»
- `osm_apartments` «Lejligheder» → «Etageejendom»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_stone` «Bautasten» → «Kampesten»
- `osm_monitoring_station` «Overvågningsstation» → «Målestation»
- `osm_bbq` «Grill» → «Grillplads»
- `osm_baby_hatch` «Babyklap» → «Babyluge»
- `osm_public_bath` «Badehus» → «Offentligt badehus»
- `osm_folly` «Folly» → «Prydbygning»
- `osm_candles` «Lysbutik» → «Stearinlysbutik»
- `osm_pillory` «Skamstol» → «Gabestok»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `confect_name_to_dead_end` (and 1 like it): «%1$s til blindvej» → «%1$s, ender blindt». Heard as: Haymarket to a cul-de-sac: a route from Haymarket to some other road that is a dead end.
- `directions_along_facing_n` (and 15 like it): «Vender nord ad %1$s» → «Vendt mod nord på %1$s». Heard as: turning, or turning round, to the north along Main Street.
- `relative_degrees_direction`: «one: ved %1$s grad | other: ved %1$s grader» → «one: i retning %1$s grad | other: i retning %1$s grader». Heard as: a park, 20 metres, at 30 degrees, like a temperature.
- `confect_name_next_to` (and 1 like it): «%1$s ved siden af %2$s» → «%1$s langs %2$s». Heard as: a path at the side of Allander Water, as one object beside another.

Dave approved changing the 16 «facing» strings, which are Microsoft's wording (Adam Ward) and were restored on 2026-09-25, knowing whose they were: «Vender nord» was heard as turning round.

**2026-12-29 — articles before roads are chosen in code (C18), no speaker involved.** An unnamed way takes its article: «På en vej, der forbinder…», «På et spor…», so `osm_road` stays «Vej».

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_intersection`: «Nær krydset ved %1$s» → «Nær krydset %1$s». Heard as: near the junction at Main Street, Station Road: a junction somewhere at an address, or an unfinished list.
- `directions_name_is_currently` (and 1 like it): «%1$s er i øjeblikket i en afstand af %2$s.» → «Afstanden til %1$s er lige nu %2$s.». Heard as: the library is at the moment located at a distance of 1.2 km, as if it might move.
- `directions_name_continues_ahead`: «%1$s, fortsætter fremad» → «%1$s, fortsætter ligeud». Heard as: Main Street continues forwards.
- `stationary_on_way`: «Ikke i bevægelse {da:på %1$s}» → «Du står stille {da:på %1$s}». Heard as: not in motion on Main Street.
- `action_no_route_active`: «Der afspilles ingen rute» → «Der er ingen rute i gang». Heard as: no route is being played back, like a recording.
- `relative_left_right_direction_behind` (and 2 like it): «bagved» → «bag dig». Heard as: a post box, 10 metres, behind it.

**2026-12-31 — `check-translations.py` findings fixed, no speaker involved.** AI choices, `unconfirmed`. Two names were shared by two features: `osm_tax` «Skatterådgiver» → «Skatterådgivning» (`osm_tax_advisor` keeps the person), `osm_water_utility` «Vandværk» → «Vandforsyning» (`osm_water_works` keeps the plant).

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The five `_via` strings say «via en %2$s»: «Sti via Trappe» had no article. Trappe, tunnel and bro all take «en». AI, `unconfirmed`.
