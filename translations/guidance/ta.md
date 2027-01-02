# Tamil (ta) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1691 units (2026-11-19) |
| Last native-speaker input | **none yet** |
| Register | Formal «நீங்கள்» («நீங்கள் தயார்!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Tamil.** It has been AI-only since
2026-08-22. Callout is consistently the native «அறிவிப்பு» (65). The
VoiceOver hints are «-க்க» infinitives that compose correctly with «%1$s
இரட்டை தட்டவும்». One `agreed` grammar defect: TA-G1. Questions:
`docs/translation-questions/questions-ta.md` (Q1…Q16).

## Glossary

| English | Tamil | Status | Note |
|---|---|---|---|
| Callout | அறிவிப்பு | `unconfirmed` | Consistent. Also the everyday word for a phone notification. See Q1 |
| Audio Beacon | ஒலி பீக்கன் | `unconfirmed` | Half native, half loanword |
| Marker | குறிப்பான் | `unconfirmed` | |
| Waypoint | வழிப்புள்ளி | `unconfirmed` | |
| Landmarks | அடையாளக் குறிகள் | `unconfirmed` | |
| Intersection | சந்திப்பு | `unconfirmed` | |
| Sleep / Snooze | உறக்கம் / ஸ்னூஸ் | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | விரிவு / எளிமை / அத்தியாவசியம் / மௌனம் | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was விரிவு / சமநிலை / அமைதி / மௌனம் |
| dead end | முட்டுச்சந்து | `unconfirmed` | |
| app | செயலி | `unconfirmed` | Swept 2026-11-19: «பயன்பாடு» and «ஆப்ஸ்» retired except in fixed names such as «பயன்பாட்டு விதிமுறைகள்» (Terms of Use). See Q9 |

## Rules

### TA-G1 — `confect_name_to` said "from … to" (`agreed` defect, `fixed` 2026-12-28, wording `unconfirmed`)

«%1$s முதல் %2$s வரை» meant "from the path up to Moor Road". See C10. It is now
«%2$s வரை செல்லும் %1$s», the same construction as `_via`.

### TA-T1 — Quiet vs Silent may not be distinct enough (`unconfirmed`)

The user picks these by ear. «அமைதி» and «மௌனம்» are both "quiet/silence"
words. English "Quiet" here means *fewer* callouts, not no sound. Something
like «சுருக்கம்» ("brief", which is what mr, te and ur chose) may separate
them better.

### TA-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

### TA-T2 — Marker term (`agreed`, fixed 2026-09-29)

Marker is «குறிப்பான்» everywhere (nouns); «மார்க்கர்» and the noun «குறியிடம்» are retired. The verb «குறியிடு» ("to mark") stays. Check any new hint.

### TA-G2 — The user is the subject of heading callouts (`agreed` defect, `unconfirmed` wording, fixed 2026-11-19)

`directions_heading_*` and `directions_along_heading_*` said «…நோக்கிச் செல்கிறது» ("it is going"). They are about the user, so they now end in formal «செல்கிறீர்கள்». `directions_name_goes_*` («%1$s, இடதுபுறம் செல்கிறது») is about the road and keeps the neuter. `directions_along_facing_*` said «%1$s வழியாக» ("via"), wrong for someone standing still; now «%1$s இல்», as in `stationary_on_way`. See Q8.
**2026-12-29:** «… நோக்கி முகம்» was heard as a bare "face towards"; now «… நோக்கி நிற்கிறீர்கள்» (AI choice).

### TA-G3 — Endings join Tamil words in code (`fixed` in code, 2026-12-29)

«சாலை இல்» should be «சாலையில்», but «Main Street இல்» is right. Templates write «{ta:%1$s இல்}»,
«{ta:%1$s-க்கு}», «{ta:%1$s-ஐ}» or «{ta:%1$s இலிருந்து}», and `GrammarCases.kt` joins the ending when the name
ends in a Tamil word (C18). **New spoken templates must use the marker.**

### TA-T3 — Labels vs "Double tap to" hints (`agreed`)

Check the English comment, not the key name. The `location_detail_*full_screen*_hint` keys are button labels (read as the name), so they take the command form («…முழுத்திரையாக்கு»). `settings_keep_value` and `settings_use_value` follow "Double tap to", so they take the «-க்க» infinitive («வைத்திருக்க», «பயன்படுத்த»).

## Rejected

Nothing yet.

## Open questions

1. Callout «அறிவிப்பு»: confused with phone notifications?
2. Beacon «ஒலி பீக்கன்»: understood?
3. Waypoint «வழிப்புள்ளி»: natural?
4. The four detail levels (விரிவு / எளிமை / அத்தியாவசியம் / மௌனம்), renamed 2026-09-30 (C22) partly because «அமைதி» and «மௌனம்» were too close: clear by ear now? (TA-T1)
5. «%2$s நோக்கிச் செல்லும் %1$s» for "path to Moor Road"? (TA-G1)
6. Is «நீங்கள்» right?
7. **"Ahead" + road name** (`directions_ahead_road`, C24): «முன்னால் %1$s» again since 2026-12-29, as «%1$s முன்னால்» was heard as "in front of the road". Natural by ear?
8. **Heading and facing callouts** (TA-G2): «%1$s வழியாக வடக்கு நோக்கிச் செல்கிறீர்கள்» and «%1$s இல் வடக்கு நோக்கி நிற்கிறீர்கள்» (2026-12-29), both AI choices. Natural by ear?
9. **App** «செயலி» (swept 2026-11-19 over «பயன்பாடு» / «ஆப்ஸ்»): the word people use?
10. **Transport place names**, AI changes 2026-11-19: Subway Station «சுரங்க ரயில் நிலையம்» (was the Tunnel word), Platform «நடைமேடை», Shelter «நிழற்குடை» (does it cover hiking shelters?), Pier «படகுத்துறை».
11. **No fix found:** Parking and Parking Space are both «வாகன நிறுத்துமிடம்»; Racquet «ராக்கெட்» sounds like "rocket"; beacon style Drop «சொட்டு» is a drop of liquid, the sound is an object dropped on a hard floor.
12. Northbound stop «வடக்கு நோக்கிச் செல்லும் பேருந்துகளுக்கு» (changed 2027-01-02 from «… செல்வதற்கு», which blind readers of the farm's speech heard as a purpose, "in order to go north"): natural?
13. `beacon_action_mute_beacon` «பீக்கனை முடக்கு» / `beacon_action_unmute_beacon` «பீக்கனை இயக்கு»: heard as disable / start. 12 strings quote them.
14. Route «பாதை»: «பாதை நிறுத்தப்பட்டது» is heard as a path being closed. «வழித்தடம்»?
15. `osm_defibrillator` «இதய அதிர்வுநீக்கி» (a coinage) and `osm_boutique` «பூட்டிக் கடை» (sounds like «பூட்டிய», locked; the review proposed «பொட்டிக்»): what would a speaker say?
16. Anything else.

## Provenance

**2026-08-22 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_optician` → «கண் கண்ணாடிக் கடை» (it had been the same as glazier). Full stop added to `settings_reset_button_hint`. Uploaded live.

**2026-09-29 — Full review of all 1586 units.** 40 fixes uploaded. Marker had three words: «குறிப்பான்» (glossary, the Markers screen), «மார்க்கர்» (27, including the Nearby Markers button) and «குறியிடம்» (help text). All noun forms were swept to «குறிப்பான்» (TA-T2). The verb forms «குறியிடலாம்» and «குறியிடப்பட்ட» were kept. 4 hints had drifted to imperatives and now use the infinitive. Help text now uses «பீக்கனை இயக்கு», «வெளியேறும்போது எழுப்பு» and «எனைச் சுற்றி». Uploaded with `--skip-validate` and re-fetched: all matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 28 flagged, 22 applied in `00b6e1a45`. Findings: `translations/review/2026-09-30-all-languages/ta-findings.json`.
Most serious fixed:
- `confect_name_to_via`: TA-G1 applies to _via too: 'from X up to Y via Z' instead of 'X leading to Y via Z'.
- `confect_name_to_dead_end`: Inherited TA-G1 (C21): «%1$s முதல் முட்டுச்சந்து வரை» says 'from the path up to the dead end'.
- `confect_name_to_dead_end_via`: Same TA-G1 'from … to' construction as confect_name_to_dead_end.
Held for a person: `confect_name_to` (reviewer: candidate); `terms_of_use_medical_safety_disclaimer` (legal text).

**2026-09-30 — `osm_path` no longer shares the Routes word.** It said «பாதை», the same word as `routes_title`, so a footpath sounded like a route. Now «ஒற்றையடிப் பாதை», a footpath word (AI choice, `unconfirmed`). The English comment now says Path means a footpath and must not share a word with Routes.

**2026-11-19 — full review of all 1691 units, no speaker involved.** 76 flagged, 70 applied in `518ce72af`. Findings: `translations/review/2026-11-19-ta/ta-findings.json`.
- Heading callouts now take the user as subject, facing callouts lost «வழியாக» (TA-G2, 24 strings).
- Unnamed train and tram lines name the track: «ரயில் பாதை», «டிராம் பாதை».
- Labels and hints sorted by how they are read (TA-T3).
- "App" swept to «செயலி»; typographic quotes restored in two strings; three search-synonym lists no longer list another category's word.
- About 30 place types fixed, including handball (was the volleyball word), dive centre (was "submarine"), subway (was the Tunnel word), `osm_track` (was bare «பாதை», the Routes word), and three pairs that sounded the same (wine/alcohol, beauty/cosmetics, garages/car repair).
Held for a person: `confect_name_to` (Q5), `terms_of_use_medical_safety_disclaimer` (legal text: «எனவே» misplaced in the last sentence), `first_launch_permissions_notification` (Q1), `beacon_styles_drop`, `osm_racquet`, `osm_parking_space` (Q11). Questionnaire Q8…Q11 added.

**2026-12-28 — `osm_track`, no speaker involved.** «ஓட்டப் பாதை» → «மண் சாலை». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was the same words as Running Track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 73 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- TA-G2 extended: `directions_traveling_*`, `directions_along_traveling_*`, `directions_crossing_*`, `directions_going_under_*` and the two "approaching" callouts were bare nouns or "it is going" → «பயணிக்கிறீர்கள்», «செல்கிறீர்கள்», «நெருங்குகிறீர்கள்».
- `help_text_remote_control_when_ios` quoted a setting by its old name → «மற்ற செயலிகளுடன் ஆடியோவைக் கலக்கு».
- `beacon_styles_mallet_slow` / `_very_slow` used «மட்டகம்», a different word from the plain style → «மரச்சுத்தி».
- `osm_geyser` «கெய்சர்» is a bathroom water heater → «பீறிடும் வெந்நீர் ஊற்று»; `osm_tax` read as the government tax office → «வரி ஆலோசனை அலுவலகம்»; `osm_wildlife_hide` was where the wildlife hides; `osm_information_trail_blaze` used the pavement word.

Words made consistent: phone «தொலைபேசி» (not «ஃபோன்» or «மொபைல்»), destination «இலக்கு» (not «சேருமிடம்»), "Auto" «தானியங்கி», speech recognition «பேச்சு அடையாளம் காணுதல்», degrees «டிகிரி», «முகப்புத் திரை», Wi-Fi, and three more «பயன்பாடு» → «செயலி». Each sport now has one name with and without its court. Also changed: `osm_water`, `osm_games`, `osm_highway_ramp`, `osm_boatyard`, `osm_apartment`, `osm_apartments`, the two disabled-waypoint hints, and names that differed for the same English.

Left for a speaker:
- `osm_viewpoint` «காட்சி முனை» (was «பார்வையிடம்») and the geyser wording: understood?

**2026-12-28 — changes from the full review undone after checking the map data, no speaker involved.** `osm_mast` is «கம்பம்» again. «ஆண்டெனா கம்பம்» was too narrow: in OpenStreetMap about 60% of masts are for communications, but 30% carry lights.

**2026-12-28 — "from path to" corrected, no speaker involved.** `confect_name_to` no longer read as a journey starting at the path (TA-G1, C10). Earlier notes that hold `confect_name_to` for a person are out of date; the question sheet now asks about the new wording.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «அணுகல் புள்ளி» → «அவசரகால இட அடையாளப் பலகை»
- `osm_sun_protection` «சூரிய பாதுகாப்பு கடை» → «வெயில் மறைப்புக் கடை»
- `osm_coffee` «காபி கடை» → «காபித் தூள் கடை»
- `osm_diving` «நீர்மூழ்கல்» → «நீரில் குதிக்கும் இடம்»
- `osm_fireplace` «நெருப்பிடம்» → «கணப்பு அடுப்புக் கடை»
- `osm_craft` «கைவினைப் பொருட்கள் கடை» → «கைவினை மூலப்பொருட்கள் கடை»
- `osm_chemist` «மருந்தகம்» → «சுகாதாரப் பொருட்கள் கடை»
- `osm_rigger` «ரிக்கிங் நிபுணர்» → «படகுக் கயிறு அமைப்பவர்»
- `osm_rc_car` «தொலைநிலைக் கட்டுப்பாட்டு கார்» → «ரிமோட் கார் பந்தயப் பாதை»
- `osm_food` «உணவகம்» → «உணவுப் பொருட்கள் கடை»
- `osm_insulation` «வெப்பக் காப்பு» → «வெப்பக் காப்பு நிறுவனம்»
- `osm_airfield` «விமான தளம்» → «இராணுவ விமானதளம்»
- `osm_tea` «தேநீர் கடை» → «தேயிலைக் கடை»
- `osm_transit` «போக்குவரத்துப் பாதை» → «டிராம் அல்லது மெட்ரோ பாதை»
- `osm_navigationaid` «வழிசெலுத்தல் உதவி» → «விமான வழிகாட்டிக் கருவி»
- `osm_training_area` «பயிற்சி பகுதி» → «இராணுவப் பயிற்சிப் பகுதி»
- `osm_signal` «சமிக்ஞை» → «ரயில் சமிக்ஞை»
- `osm_energy` «எரிசக்தி நிறுவனம்» → «எரிசக்தி உபகரணக் கடை»
- `osm_beach_resort` «கடற்கரை ஓய்வு விடுதி» → «வசதிகளுள்ள கடற்கரை»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_music` «இசைக் கருவி கடை» → «இசைத்தட்டுக் கடை». Says musical instrument shop, the same as osm_musical_instrument; this shop sells records and CDs.
- `osm_horse_stile` «குதிரை கடவை» → «குதிரை தாண்டும் தடுப்பு». Says 'horse crossing', which the comment rules out; it is a low barrier that horses step over.
- `osm_climbing_adventure` «சாகச மலையேற்றம்» → «கயிறு சாகசப் பூங்கா». Says 'adventure mountaineering'; it is a park with rope walks and wires between trees.
- `osm_garage` «வாகன கராஜ்» → «வாகன நிறுத்தக் கொட்டகை». The loanword «கராஜ்» is commonly heard as a repair workshop, which the comment rules out; the suggestion is the singular of osm_garages.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «கண்காணிப்பு» → «கண்காணிப்பு கேமரா»
- `osm_handicraft` «கைவினைப் பொருட்கள் கடை» → «கைவினைப் பட்டறை»
- `osm_range` «சுடுகளப் பயிற்சி மைதானம்» → «ராணுவ சுடுதளம்»
- `osm_apartment` «அடுக்குமாடிக் குடியிருப்பு» → «விடுமுறை அடுக்குமாடி வீடு»
- `osm_chalet` «மலைவீடு» → «விடுமுறை இல்லம்»
- `osm_covered_pavilion` «மூடிய பந்தல்» → «கூரைப் பந்தல்»
- `osm_multi` «பல்பயன்பாடு» → «பல்நோக்கு விளையாட்டு இடம்»
- `osm_turntable` «சுழல் தளம்» → «ரயில் சுழல் மேடை»
- `osm_forestry` «வனத்துறை» → «வனத்துறை அலுவலகம்»
- `osm_educational_institution` «கல்வி நிறுவனம்» → «கல்வி நிறுவன அலுவலகம்»
- `osm_free_flying` «சுதந்திர பறத்தல்» → «பாராகிளைடிங் தளம்»
- `osm_vacant` «காலி இடம்» → «காலிக் கடை»
- `osm_terminal` «முனையம்» → «விமான நிலைய முனையம்»
- `osm_jeweller` «நகைக் கடை» → «நகைப் பட்டறை»
- `osm_retail` «சில்லறை விற்பனை கடை» → «கடைகள் உள்ள கட்டிடம்»
- `osm_beacon` «சமிக்ஞை விளக்கு» → «கப்பல் வழிகாட்டி விளக்கு»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_block` «தடுப்புத் தொகுதி» → «தடுப்புக் கல்». «தொகுதி» is a set, volume or constituency, not a solid block of stone or concrete.
- `osm_hampshire_gate` «ஹாம்ப்ஷயர் வாயில்» → «கம்பி வேலி வாயில்».
- `osm_sump_buster` «சம்ப் பஸ்டர்» → «கார் தடுப்பு மேடு». The transliteration isn't understandable; it is a block or ridge in the road that stops cars.
- `osm_kissing_gate` «கிஸிங் கேட்» → «ஒருவர் மட்டும் செல்லும் வாயில்». The transliterated English means nothing to a Tamil listener, or suggests kissing; it is a gate that lets one person through at a time.
- `osm_swing_gate` «ஆடும் வாயில்» → «பக்கவாட்டில் திறக்கும் தடுப்பு».

**2026-12-29 — "to" says that the path arrives (C10, Dave's point), no speaker involved.** «நோக்கி» means "towards"; «வரை» is "as far as". TA-G1's "from … to" fault came from «முதல்», which isn't used. All `unconfirmed`. `directions_towards_settlement` does mean "towards" and is unchanged.
- `confect_name_to` «%2$s நோக்கிச் செல்லும் %1$s» → «%2$s வரை செல்லும் %1$s»
- `confect_name_to_via` «%3$s வழியாக %2$s நோக்கிச் செல்லும் %1$s» → «%3$s வழியாக %2$s வரை செல்லும் %1$s»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_paddle_tennis` «பேடில் டென்னிஸ்» → «பேடல் டென்னிஸ்»
- `osm_public` «பொது வசதி» → «பொது கட்டிடம்»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «அணுகுண்டு வெடிப்பு தளம்» → «அணுகுண்டு சோதனை தளம்»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_hotel` «ஹோட்டல்» → «தங்கும் விடுதி»
- `osm_convenience_store` «வசதிக் கடை» → «சிறு மளிகைக் கடை»
- `osm_water_fountain` «குடிநீர் ஊற்று» → «குடிநீர்க் குழாய்»
- `osm_pitch_badminton` «பூப்பந்து மைதானம்» → «இறகுப்பந்து மைதானம்»
- `osm_badminton` «பூப்பந்து» → «இறகுப்பந்து»
- `osm_pitch_climbing` «மலையேற்றப் பகுதி» → «பாறை ஏறும் பகுதி»
- `osm_climbing` «மலையேற்றப் பகுதி» → «பாறை ஏறும் பகுதி»
- `osm_pylon` «மின்கம்பம்» → «உயர்மின் கோபுரம்»
- `osm_pub` «மதுக்கடை (பப்)» → «பப்»
- `osm_game_feeding` «வேட்டை விலங்கு உணவளிப்பு» → «வனவிலங்குகளுக்கு உணவளிக்கும் இடம்»
- `osm_crypt` «நிலவறை» → «நிலத்தடிக் கல்லறை»
- `osm_10pin` «டென்பின் பந்துவீச்சு» → «டென்பின் பௌலிங்»
- `osm_bungalow` «பங்களா» → «ஒற்றைத் தள வீடு»
- `osm_toboggan` «பனிச்சறுக்கு பாதை» → «பனிச்சறுக்கு வண்டிப் பாதை»
- `osm_ice_skating` «பனிச் சறுக்கு மைதானம்» → «ஐஸ் ஸ்கேட்டிங் மைதானம்»
- `osm_tiler` «ஓடு பதிப்பவர்» → «டைல்ஸ் பதிப்பவர்»
- `osm_dormitory` «பொது உறைவிடம்» → «மாணவர் விடுதி»
- `osm_variety_store` «பல்பொருள் அங்காடி» → «மலிவு விலைப் பொருட்கள் கடை»
- `osm_model` «மாதிரி பொருட்கள் கடை» → «மினியேச்சர் மாடல் கடை»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `relative_left_right_direction_behind_left` (and 3 like it): «பின் இடது» → «பின்னால் இடதுபுறம்». Heard as: 15 metres, then right (a turn instruction); for ahead: before, right.
- `directions_ahead_road` (and 8 like it): «%1$s முன்னால்» → «முன்னால் %1$s». Heard as: in front of Main Street, you are going north.
- `street_description_since` (and 1 like it): «%1$s இல், %3$s முதல் %2$s» → «%1$s இல், %3$s கடந்து %2$s». Heard as: on the M80, starting from the park, 630 metres (a stretch that begins there).
- `directions_name_is_currently` (and 1 like it): «%1$s தற்போது %2$s.» → «%1$s தற்போதைய தூரம்: %2$s.». Heard as: Milngavie Library is now 40 metres.
- `directions_facing_n` (and 15 like it): «வடக்கு நோக்கி முகம்» → «வடக்கு நோக்கி நிற்கிறீர்கள்». Heard as: face towards the north (whose face is not said).
- `confect_name_via` (and 3 like it): «%2$s வழியாக %1$s» → «%2$s வழியாகச் செல்லும் %1$s». Heard as: by stairs, a path goes to the right; a path that ends, by stairs, in a dead end.
- `confect_name_joins` (and 3 like it): «%2$s மற்றும் %3$s ஐ இணைக்கும் %1$s» → «%2$s, %3$s இரண்டையும் இணைக்கும் %1$s». Heard as: connects X and Y (ending detached); a little after the path (broken ending).

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_towards_settlement` (and 4 like it): «%1$s நோக்கி, %2$s தொலைவில்» → «%1$s இன்னும் %2$s தொலைவில் உள்ளது». Heard as: you are travelling northeast via the M80 ... towards X, 1.6 km away (left hanging).
- `osm_path`: «ஒற்றையடிப் பாதை» → «நடைவழி». Heard as: a narrow single-file trail worn through fields or woods.
- `stationary_on_way`: «{ta:%1$s இல்} நகரவில்லை» → «{ta:%1$s இல்} நிற்கிறீர்கள்». Heard as: on Main Street, (something) did not move.
- `directions_on_road_at_junction`: «{ta:%1$s இல்}, %2$s இடத்தில்» → «{ta:%1$s இல்}, %2$s அருகில்». Heard as: on the M8, in the junction 17 place.
- `directions_near_road_and_settlement`: «%1$s அருகில் மற்றும் {ta:%2$s-க்கு} அருகாமையில்» → «%1$s மற்றும் %2$s அருகில்». Heard as: near Main Street and in the vicinity of Milngavie.
- `osm_laundry` (and 1 like it): «சலவை» → «சலவைக் கடை». Heard as: washing of clothes.

**2026-12-30 — full review and blind callout review, no speaker involved.** All 1719 units read by `/translation-review` and 334 callouts by `/callout-review`; 82 and 15 findings, and the 21 strings of the high and medium ones applied. All AI choices, `unconfirmed`.
- `street_description_relative_after`: «%2$s கடந்த சிறிது தூரத்தில்» → «%2$s கடந்து சிறிது தூரத்தில்». Heard as: the short distance that the path passed.
- `relative_left_right_direction_left` / `_right`: «இடது» / «வலது» → «இடதுபுறம்» / «வலதுபுறம்», as the other six have said since 2026-12-29.
- The eight `directions_cardinal_*_bound` strings: «வடக்கு நோக்கி» → «வடக்கு நோக்கிச் செல்வதற்கு», with a comma before it in `directions_transit_stop_street_locality_bound` and `_common_name_bound`. Heard as: the stop lies to the north, or part of the name. Ask a speaker whether «… செல்லும் பேருந்துகளுக்கு» is more usual.
- `distance_format_km`: «கி.மீ» → «கிலோமீட்டர்», as `distance_format_km_a11y` has. Every other unit was already spelled out.
- `callouts_places_nothing` «இடங்கள் இல்லை» → «இடங்கள் வேண்டாம்» (heard as "there are no places"), and `callouts_places_to_call_out_description` reworded to quote the option names.
- `faq_road_names_answer`: «இடம் மற்றும் வலம்» → «இடப்புறமும் வலப்புறமும்». «இடம்» is the word for a place.
- `osm_river` «ஆறு» → «நதி»: also the number six, spoken beside distances. `osm_recycling_bin` «மறுசுழற்சி கூடை» → «மறுசுழற்சித் தொட்டி». `osm_lift_gate` «தூக்கு வாயில்» → «மேல்நோக்கித் திறக்கும் தடுப்பு» («தூக்கு» is the gallows word). `osm_kent_carriage_gap` → «கார்களைத் தடுக்கும் கம்ப வரிசை».

Left for a speaker: `beacon_action_mute_beacon` «பீக்கனை முடக்கு» / «பீக்கனை இயக்கு» (heard as disable / start; 12 strings quote them); Route as «பாதை» («பாதை நிறுத்தப்பட்டது» is heard as a path being closed; «வழித்தடம்» would not collide); the last sentence of `terms_of_use_medical_safety_disclaimer`; and the Tamil iOS button names in `first_launch_permissions_location_always` (iOS may have no Tamil system language; not checked). The travelling sentence and the settlement or junction sentence after it were joined in code by a bare space, so two finite sentences ran together. The join is now the string `directions_road_then_inline`, «%1$s. %2$s» in Tamil.

**2026-12-31 — low findings of the 2026-12-30 review applied, no speaker involved.** All AI choices, `unconfirmed`. 65 strings.
- `talkback_double_tap_template` «%1$s இருமுறை தட்டவும்» (was «இரட்டை தட்டவும்», a calque).
- "In reverse" is «எதிர்த்திசையில்» in the label, hint, reversed-route name and help (was «தலைகீழாக», upside down).
- «Soundscape-ஆல் … முடியும் / முடியாது» in nine strings; consonant doubling after «இந்த» / «எந்த» / «பொது» in 15; typographic ‘…’ for ASCII apostrophes in the ten tutorial texts; «ரயில்» and «இராணுவ» spelled one way.
- "Turn-by-turn" is «ஒவ்வொரு திருப்பத்தையும் சொல்லும் வழிகாட்டுதல்» (three strings); `faq_tips_title` «உதவிக்குறிப்புகள்»; `filter_groceries` «மளிகை மற்றும் அன்றாடப் பொருள் கடைகள்»; spatial audio is «இடஞ்சார் ஒலி»; `help_text_markers_content_1` «பாதசாரிகள் கடவு»; `markers_no_markers_hint_1`; `help_text_assistant_when`; `search_synonyms_pub`.
- Map names: `osm_picnic_area` / `_table` «பிக்னிக் …», `osm_townhall` «நகராட்சி அலுவலகம்», `osm_telephone` «பொதுத் தொலைபேசி», `osm_waste_disposal` «குப்பை கொட்டும் இடம்», `osm_hearing_aids` «காது கேட்கும் கருவிக் கடை», `osm_upholsterer` «மரச்சாமான் மெத்தை உறை அமைப்பவர்», `osm_apartments` «அடுக்குமாடிக் கட்டிடம்», `osm_trophy` «பரிசுக் கோப்பைக் கடை», `osm_electronics` and `osm_consumer_electronics_store` «எலக்ட்ரானிக்ஸ் கடை», `osm_doityourself` «வீடு பழுதுபார்ப்புப் பொருட்கள் கடை», `osm_estate_agent` «ரியல் எஸ்டேட் முகவர்», `osm_attraction` «சுற்றுலாத் தலம்», `osm_generic_landmark` «அடையாளக் குறி», `osm_jersey_barrier` «கான்கிரீட் தடுப்பு».

Not changed: `osm_boutique` and `osm_defibrillator` (Q15). The scavenger-hunt callouts can't take «{ta:%1$s இல்}» until `RoutePlayer` resolves grammar markers.

**2026-12-31 — route beacon callouts take the marker.** `RoutePlayer` now resolves grammar markers, so `behavior_scavenger_hunt_callout_next_flag` and `_short_route` say «{ta:%1$s இல்} பீக்கன் அமைக்கப்பட்டது…», as `action_beacon_started` does (TA-G3).

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `directions_name_is_currently` (and the street-address one): «%1$s தற்போதைய தூரம்» → «%1$s வரை தற்போதைய தூரம்», so that the name is joined to the distance. AI, `unconfirmed`.

**2027-01-02 — «இடையே» with datives, heard on the test farm's phones, no speaker involved.** `street_description_between`: «%2$s மற்றும் %3$s இடையே» → «{ta:%2$s-க்கு}ம் {ta:%3$s-க்கு}ம் இடையே», so that the app's own words read «நடைவழிக்கும் படிக்கட்டுகளுக்கும் இடையே». A Latin name keeps the ending apart: «Hope Street-க்கும்». AI, `unconfirmed`.
