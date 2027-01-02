# Telugu (te) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «మీరు» («మీరు సిద్ధంగా ఉన్నారు!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Telugu.** It has been AI-only since
2026-08-21. Structurally sound: `confect_name_to` «%2$s వరకు వెళ్ళే %1$s» is
correct under C10, and the double-tap template now composes (fixed 2026-09-29, TE-B1).
It leans heavily on loanwords. Questions: `docs/translation-questions/questions-te.md`
(Q1…Q9).

## Glossary

| English | Telugu | Status | Note |
|---|---|---|---|
| Callout | కాలౌట్ | `unconfirmed` | Loanword, consistent (88). See Q1 |
| Audio Beacon | ఆడియో బీకాన్ | `unconfirmed` | Loanword |
| Marker | మార్కర్ | `unconfirmed` | |
| Waypoint | వేపాయింట్ | `unconfirmed` | Loanword |
| Landmarks | మైలురాళ్లు | `unconfirmed` | Literally "milestones", which may mean achievements rather than places. See Q3 |
| Intersection | కూడలి | `unconfirmed` | |
| Sleep / Snooze | నిద్ర / స్నూజ్ | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | వివరణాత్మకం / సరళీకృతం / ముఖ్యం / నిశ్శబ్దం | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was వివరణాత్మకం / సమతుల్యం / క్లుప్తం / నిశ్శబ్దం |
| dead end | డెడ్ ఎండ్ | `unconfirmed` | Loanword where a Telugu word may exist. See Q4 |

## Rules

### TE-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

### TE-B1 — Hint form (`agreed`, fixed 2026-09-29)

The template is «%1$s రెండుసార్లు నొక్కండి»; the hints carry the «-డానికి» infinitive, so the template must not repeat «చేయడానికి». Check any new hint.

## Rejected

Nothing yet.

## Open questions

1. Callout, beacon, waypoint are all loanwords («కాలౌట్», «బీకాన్»,
   «వేపాయింట్»). Understood, or are there better Telugu words? (C12)
2. Is «మీరు» right?
3. Landmarks «మైలురాళ్లు»: do they sound like places, or like achievements?
4. Dead end: «డెడ్ ఎండ్» or a Telugu word?
5. Sleep/Snooze «నిద్ర» / «స్నూజ్»: natural?
6. **The four detail levels** (వివరణాత్మకం / సరళీకృతం / ముఖ్యం / నిశ్శబ్దం), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
7. **"Ahead" + road name** (`directions_ahead_road`, C24): «మీ ముందు %1$s» since 2026-12-29, as «%1$s ముందు» was heard as "in front of the road". Natural by ear?
8. Neighbourhood `osm_neighbourhood` «పొరుగు ప్రాంతం» reads as "the neighbouring area", not a part of a town. «కాలనీ», «బస్తీ», «పేట»?
9. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Full stop added to `settings_reset_button_hint`. Uploaded live.

**2026-09-29 — Full review of all 1586 units.** 14 fixes uploaded. **The double-tap template was broken:** «%1$s చేయడానికి రెండుసార్లు నొక్కండి» plus hints ending «…చేయడానికి» gave «…చేయడానికి చేయడానికి…». The earlier note in this file that it composed well was wrong. The template is now «%1$s రెండుసార్లు నొక్కండి» (TE-B1), and 2 more hints moved to «-డానికి». 11 help strings now use the real button, filter and mode labels («బీకాన్‌ను మ్యూట్ చేయి», «ప్రజా రవాణా», «ఒరిజినల్ మోడ్», …). Uploaded with `--skip-validate` and re-fetched: all matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 40 flagged, 32 applied in `12bf5dc4b`. Findings: `translations/review/2026-09-30-all-languages/te-findings.json`.
Most serious fixed:
- `settings_keep_value`: Passed to talkbackHint, so on iOS it becomes «ఉంచు రెండుసార్లు నొక్కండి».
- `settings_use_value`: Passed to talkbackHint, so on iOS it becomes «ఉపయోగించు రెండుసార్లు నొక్కండి».
- `route_detail_action_start_route_disabled_hint`: Despite the _hint key this is shown as visible Text on the add/edit route screen (SharedAddAndEditRouteScreen.kt), not as a TalkBack hint, so the -డానికి fragment ('to ad
Held for a person: `terms_of_use_medical_safety_disclaimer` (legal text).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «రైలు మార్గం» / «ట్రామ్ మార్గం», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 12 flagged, 10 applied in `65066e663`. The three full-screen map buttons are spoken as labels, so they became polite commands («-ండి») instead of the «-డానికి» hint form. Also the bus/tram stops setting (the app announces, not the user), Telugu words in the home-screen buttons help heading, and five OSM types (lift gate, trade shop, perfumery, life ring, planetarium). Held: `osm_neighbourhood` (Q8); `first_launch_permissions_location_always` quotes the iOS button "Allow While Using App" without «అనుమతించండి», to be fixed once the Telugu iOS label is checked on a device.

**2026-12-28 — `osm_track` stays «ట్రాక్» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «మట్టి రోడ్డు» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 83 flagged, 82 applied. All word choices are AI, `unconfirmed`. Most serious:
- 48 direction callouts (`Travelling`, `Facing` and `Heading`, with and without "along") said "it is" («నడుస్తోంది», «ప్రయాణిస్తోంది», «ముఖం పెట్టి ఉంది») → «…న్నారు», which goes with «మీరు». The nine "Ahead" strings already did this. Use the «-న్నారు» form for anything the user is doing.
- `voice_cmd_speech_recognition_error_cannot_listen_to_download_events` said «వినికిడి లోపం», hearing impairment.
- `directions_transit_stop_with_landmark` «కోసం» ("intended for", "for the sake of") → «సమీపంలో»: the second name is a landmark near the stop.
- Reverse routes said «వెనుకవైపు» ("at the back") → «వ్యతిరేక దిశలో», in the button, hint, name and help.
- `osm_grave_yard` had the word for a cremation ground → «సమాధుల స్థలం»; `osm_geyser` «గీజర్» is a bathroom water heater → «ఎగజిమ్మే వేడి నీటి ఊట»; `osm_tax` read as the tax authority → «పన్ను సలహా కార్యాలయం»; `osm_adult_gaming_centre` → «జూదం ఆర్కేడ్»; `osm_vacant` → «ఖాళీ ఆస్తి».

Words made consistent: «మార్కర్‌లు» (not «మార్కర్లు»), version «వెర్షన్» (not «సంస్కరణ»), simulation «స్థాన అనుకరణ», court «కోర్టు». Split from words they shared: `osm_rock` «బండరాయి», `osm_debris` «శిథిలాల కుప్ప», `osm_boules` «పెటాంక్», `osm_bowls` «లాన్ బౌల్స్». Also changed: `settings_reset_dialog_title`, `callouts_streets_and_junctions_description`, `osm_observatory`, `osm_climbing_adventure`.

Left for a speaker:
- Landmark is «ప్రముఖ స్థలం» in `osm_generic_landmark` but «మైలురాళ్లు» in settings and help, which is also `osm_milestone`. Bears on Q3.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_beauty` «సౌందర్య సాధనాల దుకాణం» → «బ్యూటీ పార్లర్»
- `osm_pitch_climbing` «అధిరోహణ ప్రాంతం» → «రాక్ క్లైంబింగ్ ప్రాంతం»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «యాక్సెస్ పాయింట్» → «అత్యవసర స్థాన సూచిక»
- `osm_sun_protection` «ఎండ నుండి రక్షణ దుకాణం» → «సన్‌షేడ్‌ల దుకాణం»
- `osm_coffee` «కాఫీ దుకాణం» → «కాఫీ పొడి దుకాణం»
- `osm_diving` «డైవింగ్» → «డైవింగ్ బోర్డ్»
- `osm_fireplace` «ఫైర్‌ప్లేస్» → «ఫైర్‌ప్లేస్ దుకాణం»
- `osm_craft` «క్రాఫ్ట్ దుకాణం» → «క్రాఫ్ట్ సామగ్రి దుకాణం»
- `osm_chemist` «కెమిస్ట్ దుకాణం» → «పరిశుభ్రత వస్తువుల దుకాణం»
- `osm_rigger` «రిగ్గర్» → «నౌకా తాళ్ల తయారీదారు»
- `osm_rc_car` «రిమోట్ కంట్రోల్ కారు» → «రిమోట్ కంట్రోల్ కార్ల ట్రాక్»
- `osm_food` «ఆహార దుకాణం» → «ఆహార పదార్థాల దుకాణం»
- `osm_insulation` «ఇన్సులేషన్» → «ఇన్సులేషన్ సేవలు»
- `osm_airfield` «విమానాశ్రయ మైదానం» → «సైనిక విమాన క్షేత్రం»
- `osm_tea` «టీ దుకాణం» → «టీ పొడి దుకాణం»
- `osm_transit` «ట్రాన్సిట్ మార్గం» → «ట్రామ్ లేదా మెట్రో లైన్»
- `osm_navigationaid` «నావిగేషన్ సహాయం» → «విమాన నావిగేషన్ పరికరం»
- `osm_training_area` «శిక్షణ ప్రాంతం» → «సైనిక శిక్షణ ప్రాంతం»
- `osm_signal` «సిగ్నల్» → «రైల్వే సిగ్నల్»
- `osm_energy` «ఇంధన సంస్థ» → «విద్యుత్ ఉత్పత్తి పరికరాల దుకాణం»
- `osm_beach_resort` «బీచ్ రిసార్ట్» → «సౌకర్యాలున్న బీచ్»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_garages` «గ్యారేజీలు» → «కార్ల షెడ్లు». In Telugu గ్యారేజీ is above all a vehicle repair workshop, which the comment rules out.
- `osm_garage` «గ్యారేజీ» → «కారు షెడ్». In Telugu గ్యారేజీ is above all a vehicle repair workshop, which the comment rules out.
- `osm_nursing_home` «నర్సింగ్ హోమ్» → «వృద్ధుల సంరక్షణ గృహం». In India a "nursing home" is a small private hospital, not a care home for elderly or disabled people.
- `osm_subway_entrance` «సబ్‌వే ప్రవేశ ద్వారం» → «మెట్రో ప్రవేశ ద్వారం». In India "subway" is a pedestrian underpass, so this sends the listener to a road crossing instead of a metro station.
- `osm_forestry` «అటవీ ప్రాంతం» → «అటవీ కార్యాలయం». Says "forest area"; the comment says it is the office, not the forest.
- `osm_fencing` «ఫెన్సింగ్» → «కత్తిసాము». ఫెన్సింగ్ is the everyday word for a wire fence, which the comment rules out; కత్తిసాము is the sport with swords.
- `osm_pylon` «పైలాన్» → «విద్యుత్ టవర్». In Telugu పైలాన్ is a commemorative column unveiled at public ceremonies, not a tower that carries power lines.
- `osm_block` «బ్లాక్» → «అడ్డు దిమ్మె». బ్లాక్ is heard as a building block or city block, both ruled out by the comment; this is a concrete or stone obstacle.
- `osm_watering_place` «నీరు తాగే స్థలం» → «పశువులు నీరు తాగే స్థలం». Says "place to drink water", so a listener would take it as drinking water for people; it is for animals.
- `osm_shelter` «ఆశ్రయం» → «నీడనిచ్చే షెడ్». ఆశ్రయం means refuge or a home for the needy, which the comment rules out; this is a small roofed structure.
- `osm_beacon` «నావిగేషన్ బీకాన్» → «ఓడల మార్గదర్శక దీపం». బీకాన్ is the app's own word for its audio beacon, so "navigation beacon" sounds like that; the comment forbids it.
- `osm_saddler` «జీన్ల తయారీదారు» → «గుర్రపు జీనుల తయారీదారు». జీన్ల is heard as "jeans"; the word for a saddle is జీను, plural జీనులు.
- `osm_subway` «సబ్‌వే స్టేషన్» → «మెట్రో స్టేషన్». «సబ్‌వే» is a pedestrian underpass in India; changed with `osm_subway_entrance`.
- `osm_subway_named` «%1$s సబ్‌వే స్టేషన్» → «%1$s మెట్రో స్టేషన్». «సబ్‌వే» is a pedestrian underpass in India; changed with `osm_subway_entrance`.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «నిఘా» → «నిఘా కెమెరా»
- `osm_handicraft` «హస్తకళల దుకాణం» → «హస్తకళల కార్యశాల»
- `osm_range` «కాల్పుల మైదానం» → «సైనిక కాల్పుల మైదానం»
- `osm_apartment` «అపార్ట్‌మెంట్» → «పర్యాటక అద్దె ఫ్లాట్»
- `osm_chalet` «చాలెట్» → «అద్దె కాటేజీ»
- `osm_covered_pavilion` «కప్పబడిన మండపం» → «స్తంభాలపై పైకప్పు»
- `osm_multi` «బహుళ వినియోగం» → «బహుళ క్రీడల ప్రాంగణం»
- `osm_turntable` «టర్న్‌టేబుల్» → «రైలు ఇంజిన్ టర్న్‌టేబుల్»
- `osm_climbing_adventure` «సాహస క్లైంబింగ్» → «రోప్ అడ్వెంచర్ పార్క్»
- `osm_educational_institution` «విద్యా సంస్థ» → «విద్యా సంస్థ కార్యాలయం»
- `osm_free_flying` «ఫ్రీ ఫ్లయింగ్ ప్రాంతం» → «పారాగ్లైడింగ్ స్థలం»
- `osm_vacant` «ఖాళీ ఆస్తి» → «ఖాళీ దుకాణం»
- `osm_terminal` «టెర్మినల్» → «విమానాశ్రయ టెర్మినల్»
- `osm_games` «ఆటల దుకాణం» → «బోర్డ్ గేమ్‌ల దుకాణం»
- `osm_jeweller` «నగల దుకాణం» → «నగల తయారీ కేంద్రం»
- `osm_retail` «రిటైల్ దుకాణం» → «దుకాణాల భవనం»
- `osm_music` «సంగీత దుకాణం» → «మ్యూజిక్ సీడీల దుకాణం»
- `osm_art` «కళా దుకాణం» → «కళాఖండాల దుకాణం»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «హాంప్‌షైర్ గేట్» → «తీగ కంచె గేటు».
- `osm_kent_carriage_gap` «కెంట్ క్యారేజ్ గ్యాప్» → «వాహనాలను ఆపే స్తంభాల వరుస». The bare transliteration is not understandable; it is a row of posts that stops cars, an obstacle worth naming clearly.
- `osm_jersey_barrier` «జెర్సీ బారియర్» → «ట్రాఫిక్ అడ్డు గోడ». జెర్సీ is heard as the garment, which the comment rules out; it is a heavy barrier that separates or blocks traffic.
- `osm_sally_port` «సాలీ పోర్ట్» → «రెండు తలుపుల భద్రతా ద్వారం». The bare loanword is not understood and పోర్ట్ is heard as a harbour; it is a secure entrance to a prison or fortress.
- `directions_crossing_waterway` «%1$s పై నుండి వెళుతోంది» → «%1$s పై నుండి వెళుతున్నారు». The verb says "it is going"; the recorded decision is to use the -న్నారు form for what the user is doing.
- `directions_crossing_railway_generic` «రైల్వే పై నుండి వెళుతోంది» → «రైల్వే పై నుండి వెళుతున్నారు». The verb says "it is going", as if the railway or a train were moving; use the -న్నారు form for what the user is doing.
- `directions_going_under_railway` «%1$s కింద నుండి వెళుతోంది» → «%1$s కింద నుండి వెళుతున్నారు». The verb says "it is going"; the recorded decision is to use the -న్నారు form for what the user is doing.
- `directions_going_under_railway_generic` «రైల్వే కింద నుండి వెళుతోంది» → «రైల్వే కింద నుండి వెళుతున్నారు». The verb says "it is going", as if the railway or a train were moving; use the -న్నారు form for what the user is doing.
- `osm_sump_buster` «సంప్ బస్టర్» → «కార్లను ఆపే రోడ్డు దిమ్మె». The bare transliteration is not understandable; it is a block in the road that stops ordinary cars.
- `stationary_on_way` «%1$s పై కదలడం లేదు» → «మీరు %1$s పై కదలకుండా ఉన్నారు». No subject, so it can be heard as the traffic not moving; the comment says it is the user who is standing still.
- `confect_name_to_via` «%3$s మీదుగా %2$sకు వెళ్ళే %1$s» → «%3$s ద్వారా %2$sకు వెళ్ళే %1$s». మీదుగా literally says "over the top of", so with a tunnel it can be heard as going over it; ద్వారా means through or by way of.
- `confect_name_via` «%2$s మీదుగా %1$s» → «%2$s ద్వారా %1$s». మీదుగా literally says "over the top of", so with a tunnel it can be heard as going over it; ద్వారా means through or by way of.
- `confect_name_to_dead_end_via` «%2$s మీదుగా డెడ్ ఎండ్‌కు వెళ్ళే %1$s» → «%2$s ద్వారా డెడ్ ఎండ్‌కు వెళ్ళే %1$s». మీదుగా literally says "over the top of", so with a tunnel it can be heard as going over it; ద్వారా means through or by way of.
- `confect_name_to_locked_gate_via` «%2$s మీదుగా తాళం వేసిన గేటుకు వెళ్ళే %1$s» → «%2$s ద్వారా తాళం వేసిన గేటుకు వెళ్ళే %1$s». మీదుగా literally says "over the top of", so with a tunnel it can be heard as going over it; ద్వారా means through or by way of.
- `confect_name_to_no_access_gate_via` «%2$s మీదుగా ప్రవేశం నిషేధించిన గేటుకు వెళ్ళే %1$s» → «%2$s ద్వారా ప్రవేశం నిషేధించిన గేటుకు వెళ్ళే %1$s». మీదుగా literally says "over the top of", so with a tunnel it can be heard as going over it; ద్వారా means through or by way of.
- `menu_manage_locale` «లొకేల్» → «భాష మరియు ప్రాంతం». Transliterates the computing term "locale", which the comment says to avoid and most users won't know.
- `osm_kissing_gate` «కిస్సింగ్ గేట్» → «ఒక్కొక్కరే వెళ్లే గేటు». The transliteration is heard as "kissing", which the comment rules out; it is a gate that lets one person through at a time.
- `osm_spikes` «ముళ్ల అవరోధాలు» → «రోడ్డుపై ఇనుప ముళ్లు». "Thorn barriers" is heard as a thorn hedge or barbed wire; these are spikes in the road that damage tyres.
- `osm_swing_gate` «స్వింగ్ గేట్» → «పక్కకు తిరిగే బారియర్».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_paddle_tennis` «పాడిల్ టెన్నిస్» → «పాడెల్ టెన్నిస్»
- `osm_public` «ప్రజా సదుపాయం» → «ప్రజా భవనం»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «అణు విస్ఫోటన స్థలం» → «అణు పరీక్షా స్థలం»
- `osm_apartments` «అపార్టుమెంట్లు» → «అపార్టుమెంట్ భవనం»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_assembly_point` «సమావేశ స్థలం» → «అత్యవసర సమావేశ స్థలం»
- `osm_fire_flapper` «అగ్నిని ఆర్పే పరికరం» → «మంటలను ఆర్పే చీపురు»
- `osm_barn` «కొట్టం» → «వ్యవసాయ గిడ్డంగి»
- `osm_cabin` «కేబిన్» → «చెక్క ఇల్లు»
- `osm_hunting_stand` «వేట వేదిక» → «వేట మంచె»
- `osm_bungalow` «బంగళా» → «ఒకే అంతస్తు ఇల్లు»
- `osm_houseware` «గృహోపకరణాల దుకాణం» → «ఇంటి సామాన్ల దుకాణం»
- `osm_kitchen` «వంటగది వస్తువుల దుకాణం» → «మాడ్యులర్ కిచెన్ దుకాణం»
- `osm_party` «పార్టీ సామగ్రి దుకాణం» → «వేడుకల సామగ్రి దుకాణం»
- `osm_obstacle_course` «అవరోధాల మార్గం» → «అవరోధాల శిక్షణ మైదానం»
- `osm_bunker_silo` «బంకర్ సైలో» → «పశువుల మేత నిల్వ స్థలం»
- `osm_model` «మోడల్ దుకాణం» → «స్కేల్ మోడళ్ల దుకాణం»
- `osm_roundhouse` «రౌండ్‌హౌస్» → «రైలు ఇంజిన్ల షెడ్»
- `osm_attraction` «ఆకర్షణ» → «పర్యాటక ఆకర్షణ»
- `osm_services` «సేవా ప్రాంతం» → «హైవే విశ్రాంతి కేంద్రం»
- `osm_danger_area` «ప్రమాద ప్రాంతం» → «సైనిక ప్రమాదకర ప్రాంతం»
- `osm_sport` «క్రీడా మైదానం» → «క్రీడా ప్రాంగణం»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_ahead_road` (and 8 like it): «%1$s ముందు» → «మీ ముందు %1$s». Heard as: 'In front of (or before) Main Street, you are walking north': the user is placed in front of the road, or the phrase sounds cut off.
- `confect_name_to` (and 1 like it): «%2$sకు వెళ్ళే %1$s» → «%2$s వరకు వెళ్ళే %1$s». Heard as: 'Path to the main entrance', with a wrong ending on 'entrance'; «బిన్కు», «బాక్స్కు» and «ప్లాట్‌ఫారమ్కు» run into hard clusters.
- `confect_name_via` (and 4 like it): «%2$s ద్వారా %1$s» → «దారిలో %2$s ఉన్న %1$s». Heard as: 'Through steps, a path': for a path without a destination the steps hang loose, or attach to the user ('walking by way of steps').
- `intersection_approaching_intersection_distance` (and 4 like it): «కూడలి %1$s దూరంలో» → «కూడలికి ఇంకా %1$s». Heard as: 'Junction at 10 metres distance', with the wrong form of 'metres'.
- `relative_clock_direction` (and 12 like it): «%1$s గంటల దిశలో» → «%1$s దిశలో». Heard as: 'In the direction of 1 o'clocks', a plural with one.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_intersection`: «%1$s కూడలికి సమీపంలో» → «కూడలి సమీపంలో: %1$s». Heard as: 'On Main Street, near the Station Road junction'.
- `directions_name_is_currently` (and 1 like it): «%1$s ప్రస్తుతం %2$s.» → «%1$s ప్రస్తుత దూరం %2$s.». Heard as: 'Milngavie Library is currently 40 metres'.
- `street_description_relative_before` (and 1 like it): «%1$sలో %2$sకు ముందు» → «%1$sలో, %2$s రావడానికి కొంచెం ముందు». Heard as: 'On Rupert Street, before St John's Bridge' / 'after the path to New pathway', at any distance.
- `directions_on_road_and_settlement` (and 3 like it): «%1$s పై మరియు %2$sకి దగ్గరలో» → «%1$sలో, %2$s దగ్గరలో». Heard as: 'On top of the tram line and close to West End'; the 'and' sounds translated.
- `directions_on_road` (and 2 like it): «%1$s పై» → «%1$sలో». Heard as: 'On top of / above Main Street'; 'you are motionless on top of Main Street'.
- `street_description_since`: «%1$sలో, %3$s నుండి %2$s» → «%1$sలో, %3$s దాటి %2$s». Heard as: 'On the M80, 630 metres from Cumbernauld Community Park', on either side of it.
- `directions_away_from_settlement`: «%1$s నుండి దూరంగా, %2$s మీ వెనుక» → «%1$s నుండి దూరంగా, అది మీ వెనుక %2$s». Heard as: 'away from Cumbernauld, 1.3 kee-mee mee behind'.
- `confect_name_joins`: «%2$s మరియు %3$sలను కలిపే %1$s» → «%2$s నుండి %3$s వరకు వెళ్ళే %1$s». Heard as: Understood here, but the ending breaks on other names («పార్కింగ్ స్థలంలను»).

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** «ఏ బీకాన్ యాక్టివ్‌గా లేదు», «ఏ రూట్ ప్లే కావడం లేదు» → «బీకాన్ ఏదీ యాక్టివ్‌గా లేదు», «రూట్ ఏదీ ప్లే కావడం లేదు»: the old ones were heard as questions ("which beacon is not active?"). AI, `unconfirmed`.
