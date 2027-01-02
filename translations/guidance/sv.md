# Swedish (sv) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional sv-SE iOS localisation (C14). 225 of 359 shared keys still verbatim, 15 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | «du», consistent with Microsoft, `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

Swedish started from Microsoft's professional translation (C14) and has
drifted the least of the Nordic languages. The VoiceOver template composes
correctly («Dubbeltryck för att stänga av ljudfyren»). The Siri phrases
(`sv.lproj`) match the help text. There is one real inconsistency (SV-T1).
Questions: `docs/translation-questions/questions-sv.md` (Q1…Q6).

## Glossary

| English | Swedish | Status | Note |
|---|---|---|---|
| Callout | informationsljud | `confirmed` | Microsoft |
| Audio Beacon | ljudfyr | `confirmed` | Microsoft |
| Marker | platsmarkör | `confirmed` | Microsoft |
| Waypoint | brytpunkt | `confirmed` | Microsoft |
| Intersection | vägkorsning | `confirmed` | Microsoft |
| Sleep / Snooze | Inaktivera / Inaktiverad ; Snoozar | `confirmed` | Microsoft, restored 2026-09-25 (C14 parity). See SV-T1 |
| Traveling / Heading | Reser / På väg norrut | `confirmed` | Microsoft |
| Detailed / Simplified / Essential / Silent | Detaljerad / Förenklad / Grundläggande / Tyst | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Detaljerad / Balanserad / Lågmäld / Tyst |
| dead end | återvändsgata | `unconfirmed` | AI |

## Rules

### SV-T1 — The Sleep button and its status no longer match (`confirmed` fixed; **superseded 2026-09-25**)

**Superseded 2026-09-25:** under Dave's iOS-parity policy (C14), the whole family went back to Microsoft's «Inaktivera» (button) / «Inaktiverad» (status) / «Snoozar» (snooze), and the three help/FAQ strings that quote the button (*"Viloläge"* → *"Inaktivera"*) followed. Unquoted «viloläge» still names the mode, which Microsoft did too. The 2026-09-24 fix below («I viloläge») is kept for the record but no longer ships.

**Fixed 2026-09-24:** `sleep_sleeping` «Inaktiverad» → «I viloläge», uploaded and verified live. «I viloläge» (status) stays distinct from the button «Viloläge». Serbian SR-T1 shows why that matters.

Microsoft's pair was «Inaktivera» (button) / «Inaktiverad» (status). An AI
pass changed the button to «Viloläge» ("sleep mode") and left the status as
«Inaktiverad». «Viloläge» has since spread to 11 strings, including the
sleep message, the a11y hint and every FAQ answer about it. So the outlier
is now the **status alone**: `sleep_sleeping` → «I viloläge» is a one-string
fix. The other «inaktiver-» uses in the corpus mean "turn off" in general
(C5) and stay. This is the case recorded in `_common.md` C14.

### SV-B1 — Hints are infinitives (`agreed`, fixed 2026-09-29)

Accessibility hints go into «Dubbeltryck för att %1$s» (and TalkBack's «…för att <label>»), so they must be infinitives: «lägga till», «göra», «välja», never «lägg till», «Gör», «välj». Check any new hint. See DA-B1.

### SV-G1 — «ljudfyr» is common gender (`agreed`, fixed 2026-09-29)

«en ljudfyr», «ljudfyren», matching «fyr». The assistant and Siri strings had drifted to «ett ljudfyr» / «ljudfyret».

### SV-C1 — Siri phrases are Swedish and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

Nothing yet.

## Open questions

Numbered as on the questionnaire.

1. Sleep/Snooze are back to Microsoft's «Inaktivera» / «Inaktiverad» / «Snoozar». OK?
2. «Gångväg» for an unnamed path and «Gångväg, återvändsgata» for a dead end (both since 2026-12-29): natural?
3. Siri phrases «Soundscape omgivning / rutt / ljudfyr / stoppa ljudfyr…»: natural?
4. **The four detail levels** (Detaljerad / Förenklad / Grundläggande / Tyst), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
5. New place names «Spelhall för penningspel», «Spelombud», «Överfallsdamm», «Koja», «Semesterstuga» (2026-12-07 review, AI coinages to split names shared by two place types): natural?
6. Anything else.

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`sv-SE.lproj`).
**2025 → 2026-09 — AI passes**, plus Weblate bulk operations.
**2026-09-24 — corpus sweep** with a Microsoft comparison. Nothing uploaded.

**2026-09-24 — SV-T1 applied.** `sleep_sleeping` → «I viloläge», uploaded and verified live.

**2026-09-25 — Sleep/Snooze iOS parity (Dave's decision, C14).** `sleep_sleep` → «Inaktivera», `sleep_sleeping` → «Inaktiverad», `sleep_snoozing` → «Snoozar», plus the quoted button name in `help_text_automatic_callouts_how_1`, `faq_controlling_what_you_hear_answer` and `faq_tip_turning_off_auto_callouts`. 6 units, verified live.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 9 were restored to Microsoft's wording and 4 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 9 uploaded and verified live.

**2026-09-25 — truncation repaired (C16).** `help_text_my_location_what`, `help_text_my_location_how`, `tour_start_beacon` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 25 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Loading indicator → «Läser in». Uploaded live.

**2026-09-29 — Full review of all 1586 units, 31 fixes uploaded.** The Weblate log shows no human Swedish edits. Fixed:
- **Microsoft errors:**
  - "facing" rendered as walking / «färdriktningen» in `help_text_my_location_what`/`_when` and the four `help_text_*_how`, plus three times in `faq_why_does_beacon_disappear_answer` → «det håll du är vänd (åt)».
  - «bland att» → «bland annat»; «*Min plats mig*» → «*Min plats*».
  - `terms_of_use_medical_safety_disclaimer`: «medicinsk utrustning» → «rådgivning» for "medical advice".
  - `help_creating_markers_page_title` «Skapa».
- **Other:**
  - `faq_supported_phones_answer`: a stale Android-only sentence, now with iOS 16 (C16).
  - `relative_clock_direction` «på klockan %1$s».
  - The two travel-mode tunnel callouts: «går in» → «åker in». Since 2026-10-19 the tunnel callout has walking and vehicle keys (C29): the walking pair is «Du går in i…», the `_vehicle` pair keeps «Du åker in i…».
  - 9 imperative hints (SV-B1).
  - 7 neuter «ljudfyr» slips (SV-G1).
  - Two OSM name capitals.

Uploaded with `--skip-validate`; all 31 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 25 flagged, 19 applied in `78cd685bb`. Findings: `translations/review/2026-09-30-all-languages/sv-findings.json`.
Most serious fixed:
- `help_text_assistant_what`: «det beror på att Google släpper stöd» means 'that is because Google releases support' — the opposite of 'that depends on Google releasing support'.
- `street_description_until`: «tills» is a temporal conjunction ('until [time]');
- `street_description_since`: «sedan» is temporal ('since [time]');
Held for a person: `terms_of_use_medical_safety_disclaimer` (legal text).

**2026-10-01 — home-button names.** Nearby Markers button «Markörer\nnära» → «Platsmarkörer\ni närheten» (C27).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «järnvägen» / «spårvägen», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-07 — full review (1697 units), no speaker involved.** 30 fixes in `12d4099b5`: credit link text translated; iOS voices help now quotes Apple's «Förbättrad», «Uppläsning och tal», «Talat innehåll»; the three full-screen map buttons are labels, not «Dubbeltryck för att» infinitives (their English note says so); miles → «engelsk mil / engelska mil» (a Swedish «mil» is 10 km); «precis innan» → «precis före»; «Laddar…» → «Läser in…»; place names that shared a word split (rock/stone, hut/cabin/chalet, arcade/gambling, betting/games/video-game shop, dressmaker/tailor, works/plant, weir/dam); bracketed glosses dropped from kissing gate and Kent carriage gap. New coinages asked in Q5.

**2026-12-28 — `osm_track` is «Stig», the same word as Path (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". The word before the review was misleading or unclear, and «Traktorväg» was tried the same day and undone: Dave prefers Path to a forest, field or tractor road. The shared word is deliberate. **Superseded 2026-12-29:** Dave split them, see the end of this file.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 31 flagged, 29 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `settings_direction_mode_clockface` «Klockslag» is a time of day → «Urtavla».
- `first_launch_callouts_message` (Microsoft's) said you know where you are by reading out the roads yourself → «Soundscape hjälper dig att veta …». `first_launch_welcome_description` «säkert» (Microsoft's) can be heard as "safely" → «tryggt». Don't restore either (C14, check 4).
- `ios_permission_motion` had lost a verb → «märka när du går».
- `osm_tax` «Skattekontor» is the tax authority → «Skatterådgivning»; `osm_pylon` → «Kraftledningsstolpe»; `osm_turntable` → «Vändskiva»; `osm_bus_guideway` «Guidad» is a guided tour → «Spårbussbana»; `osm_shelter` «Skydd» is "protection" → «Vindskydd».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.

Restored to Microsoft's: `callouts_audio_beacon_description` (its key there is `callouts.audio_beacon.info`). Also changed: `callouts_streets_and_junctions_description` (now covers vehicles), `menu_manage_locale` «Språk och region», `offline_map_wifi_only` «wifi», `relative_left_right_direction_left`/`_right` «till vänster»/«till höger», `osm_busway` «Bussgata», `osm_fire_flapper` «Branddaska», `osm_water`, `osm_block`, `osm_religion`, `osm_sport`, `osm_health_food`, `osm_climbing_adventure`, `osm_jersey_barrier`, `osm_pavillion` «Klubbhus», and beach volleyball and paragliding names that differed for the same English.

Left for a speaker: `osm_chemist` is «Apotek», the same as the pharmacy. The last clause of `terms_of_use_medical_safety_disclaimer` «hur exakt den informationen presenteras» is ungrammatical, but it is legal text; suggested «hur exakt den presenterade informationen är».

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Åtkomstpunkt» → «Räddningspunkt»
- `osm_sun_protection` «Solskyddsbutik» → «Markisfirma»
- `osm_diving` «Dykning» → «Simhopp»
- `osm_fireplace` «Eldstad» → «Kaminbutik»
- `osm_craft` «Hantverksbutik» → «Hobbybutik»
- `osm_chemist` «Apotek» → «Drogeri»
- `osm_rigger` «Riggare» → «Båtriggare»
- `osm_beauty` «Skönhetsbutik» → «Skönhetssalong»
- `osm_food` «Matställe» → «Livsmedelsbutik»
- `osm_insulation` «Isolering» → «Isoleringsfirma»
- `osm_airfield` «Flygfält» → «Militärt flygfält»
- `osm_transit` «Kollektivtrafikrutt» → «Spårvägs- eller tunnelbanelinje»
- `osm_navigationaid` «Navigationsmärke» → «Flygnavigeringshjälpmedel»
- `osm_training_area` «Övningsområde» → «Militärt övningsområde»
- `osm_signal` «Signal» → «Järnvägssignal»
- `osm_energy` «Energibolag» → «Butik för energiutrustning»
- `osm_beach_resort` «Strandresort» → «Badstrand med service»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_barn` «Ladugård» → «Lada». 'Ladugård' is a building for cattle; a barn for crops, hay or machinery is 'lada'.
- `osm_monitoring_station` «Övervakningsstation» → «Mätstation». 'Övervakningsstation' suggests surveillance; this station measures air, weather or water level.
- `osm_water_utility` «Vattenverk» → «Vattenbolag». 'Vattenverk' is a water treatment plant and already the name of osm_water_works; this is the water company's office.
- `stationary_on_way` «Ingen rörelse på %1$s» → «Du står stilla på %1$s». 'Ingen rörelse på' says there is no movement or activity on the road; it is the user who is standing still.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Övervakning» → «Övervakningskamera»
- `osm_handicraft` «Hantverksbutik» → «Hantverksverkstad»
- `osm_range` «Skjutbana» → «Militärt skjutfält»
- `osm_apartment` «Lägenhet» → «Semesterlägenhet»
- `osm_covered_pavilion` «Övertäckt paviljong» → «Skärmtak»
- `osm_multi` «Flerbruksanläggning» → «Multisportanläggning»
- `osm_turntable` «Vändskiva» → «Lokvändskiva»
- `osm_forestry` «Skogsbruk» → «Skogskontor»
- `osm_climbing_adventure` «Klätterpark» → «Höghöjdsbana»
- `osm_educational_institution` «Utbildningsinstitution» → «Kontor för utbildningsorganisation»
- `osm_free_flying` «Friflygning» → «Skärmflygningsplats»
- `osm_vacant` «Tom lokal» → «Tom butik»
- `osm_terminal` «Terminal» → «Flygplatsterminal»
- `osm_games` «Spelbutik» → «Brädspelsbutik»
- `osm_retail` «Butik» → «Butiksbyggnad»
- `osm_music` «Musikaffär» → «Skivaffär»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshiregrind» → «Trådgrind».
- `osm_horse_stile` «Hästpassage» → «Lågt hinder på ridväg».
- `confect_name_to_no_access_gate_via` «%1$s till grind med tillträde förbjudet via %2$s» → «%1$s via %2$s till grind med tillträde förbjudet». With 'via' last it can be heard as 'access forbidden via steps'; the steps belong to the path, so 'via' should come before the gate.
- `osm_full_height_turnstile` «Helhöjdsvridspärr» → «Rotationsgrind». 'Helhöjdsvridspärr' is an invented compound that is hard to catch by ear; the usual term is 'rotationsgrind'.
- `osm_swing_gate` «Svänggrind» → «Svängbom».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «Offentlig anläggning» → «Offentlig byggnad»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_apartments` «Lägenheter» → «Flerbostadshus»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_crane` «Kran» → «Lyftkran»
- `osm_sports_field` «Idrottsplats» → «Idrottsplan»
- `osm_assembly_point` «Samlingsplats» → «Återsamlingsplats»
- `osm_social_centre` «Socialt centrum» → «Samlingslokal»
- `osm_folly` «Folly» → «Prydnadsbyggnad»
- `osm_transportation` «Transportanläggning» → «Byggnad för kollektivtrafik»
- `osm_farm` «Gård» → «Bondgård»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `confect_name_to_dead_end` (and 1 like it): «%1$s till återvändsgata» → «%1$s, återvändsgata». Heard as: a road that leads to some other street, which is a dead end.
- `relative_degrees_direction`: «one: vid %1$s grad | other: vid %1$s grader» → «one: i riktning %1$s grad | other: i riktning %1$s grader». Heard as: 'at 140 degrees', as said of a temperature or an oven.
- `osm_path` «Stig» → «Gångväg». Heard as: "climb!", or a man's name. Dave decided on 2026-12-29 to split it from `osm_track`, which stays «Stig».

Left for a speaker, or for code:
- «På Väg» for an unnamed road was heard as "on the way". It needs code («på en väg») or another word.
- `osm_track` is still «Stig», which can be heard as "climb!" or as a name. A better word for a farm or forest track? Dave tried «Traktorväg» and undid it.

**2026-12-29 — articles before roads are chosen in code (C18), no speaker involved.** An unnamed way takes its article: «På en väg som går mellan…». This closes the «På Väg» point above.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_along_traveling_n` (and 7 like it): «Reser norrut {sv:utmed %1$s}» → «Reser norrut {sv:på %1$s}». Heard as: travelling north-east alongside the M80, perhaps on another road beside it.
- `street_description_since` (and 1 like it): «{sv:På %1$s}, %2$s från %3$s» → «{sv:På %1$s}, %2$s efter %3$s». Heard as: 630 metres from the park, with no hint whether it is ahead or already passed.
- `osm_shelter`: «Vindskydd» → «Väderskydd». Heard as: a hikers' lean-to in the forest, or a windbreak.
- `street_description_intersection`: «Nära korsningen vid %1$s» → «Nära korsningen %1$s». Heard as: near the junction that is located at Main Street, Station Road.
- `confect_name_next_to`: «%1$s intill %2$s» → «%1$s längs %2$s». Heard as: a trail beside the water at some point.
- `confect_name_no_access_gate` (and 2 like it): «Grind med tillträde förbjudet» → «Grind, tillträde förbjudet». Heard as: a gate 'with access forbidden': understood, but stilted.
- `action_no_route_active`: «Ingen rutt spelas upp» → «Ingen rutt är aktiv». Heard as: no route is being played back, like a recording.

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The five `_via` strings say «via en %2$s»: «Gångväg via Trappa» had no article. Trappa, tunnel and bro all take «en». AI, `unconfirmed`.
