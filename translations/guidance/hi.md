# Hindi (hi) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «आप» throughout (394, no «तुम»). Consistent, `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Hindi.** The history goes back to 2026-02 and
is all AI passes plus five "Anonymous" Weblate commits, which are mechanical
(copyright placeholders, whitespace). Everything is `unconfirmed` except the
two grammar defects, HI-B1 and HI-G1, whose *diagnosis* is `agreed`.

Questions for reviewers: `docs/translation-questions/questions-hi.md` (Q1…Q10).

## Glossary

| English | Hindi | Status | Note |
|---|---|---|---|
| Callout | कॉलआउट (77) / घोषणा (13) | `unconfirmed` | Split corpus (C12). See Q1 |
| Audio Beacon | ऑडियो बीकन | `unconfirmed` | Loanword. See Q2 |
| Marker | मार्कर | `unconfirmed` | |
| Waypoint | मार्ग बिंदु | `unconfirmed` | Native coinage. See Q3 |
| Landmarks | लैंडमार्क | `unconfirmed` | |
| Intersection | चौराहा | `unconfirmed` | |
| Sleep / Snooze | स्लीप / स्नूज़ मोड | `unconfirmed` | Loanwords. See Q4 |
| Detailed / Simplified / Essential / Silent | विस्तृत / सरलीकृत / आवश्यक / मौन | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was विस्तृत / संतुलित / शांत / मौन |
| dead end | बंद गली | `unconfirmed` | Common Hindi for a dead-end lane |
| Traveling / Heading | यात्रा / चलते हुए | `agreed` | Correct: Heading is only used when walking (see `bg.md` BG-T4) |

## Rules

### HI-B1 — VoiceOver hints read as two commands (`agreed` defect, `unconfirmed` wording)

`talkback_double_tap_template` is «दो बार टैप करें %1$s» ("tap twice
%1$s"), and the ~40 `*_hint` fragments substituted into it are full
imperatives (`beacon_action_mute_beacon_acc_hint` «ऑडियो बीकन म्यूट करें»).
VoiceOver on iOS therefore says «दो बार टैप करें ऑडियो बीकन म्यूट करें», two
commands back to back. The English comment explicitly asks for an
infinitive fragment placed where the grammar needs it.

**Fix the template first (see `_common.md` C13).** The same hints are
TalkBack's action labels on Android, so rewriting ~40 of them to suit iOS
would change what Android says too. A frame that fits the existing
imperatives, e.g. «%1$s — इसके लिए दो बार टैप करें» ("mute the beacon: tap
twice for this"), is a one-string, iOS-only fix. Rewriting the hints into
the oblique infinitive («ऑडियो बीकन म्यूट करने के लिए दो बार टैप करें», as
bn/ta/ur do) is cleaner, but only do it once a Hindi TalkBack user confirms
it also reads well on Android. See Q5.

### HI-G1 — `confect_name_to` said "from … to" (`agreed` defect, `fixed` 2026-12-28, wording `unconfirmed`)

«%1$s से %2$s तक» meant "from the path to Moor Road". See `_common.md` C10. It is
now «%1$s, %2$s तक», and `confect_name_to_via` was «%1$s, %3$s के रास्ते %2$s तक» (now «वाया», see the last entry), both on
the pattern of `confect_name_to_dead_end`. The earlier candidate «%2$s तक जाने वाला %1$s»
is masculine, but `%1$s` can be feminine («सड़क»).

### HI-C1 — Siri phrases stay in English (`agreed`)

There is no `hi.lproj/AppShortcuts.strings`, so the help text quotes the
English commands. Keep it that way (see PL-C1).

## Rejected

Nothing yet.

## Open questions

1. Callout: «कॉलआउट» or «घोषणा»? The corpus uses both.
2. Beacon: is «ऑडियो बीकन» understood, or is there a Hindi word?
3. Waypoint «मार्ग बिंदु»: natural? What do your map apps say?
4. Sleep/Snooze: «स्लीप» / «स्नूज़» are loanwords. Are they what your phone says?
5. VoiceOver: «… म्यूट करने के लिए दो बार टैप करें» or «… म्यूट करें — इसके लिए दो बार
   टैप करें»? And what does Android TalkBack say around the same hint? (HI-B1, C13)
6. «%2$s तक जाने वाला %1$s» for "path to Moor Road"? (HI-G1)
7. Is «आप» the right register?
8. **The four detail levels** (विस्तृत / सरलीकृत / आवश्यक / मौन), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
9. **"Ahead" + road name** (`directions_ahead_road`, C24): «%1$s आगे» since 2026-09-30, name first like «%1$s के पास» (AI choice; was «आगे %1$s»). Natural by ear?
10. Anything else.

## Provenance

**2026-02-08 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Found HI-B1 by reading the hint strings
against the template, and HI-G1 as part of the C10 cross-language check.
Nothing uploaded.

**2026-09-25 — truncation repaired (C16).** `faq_what_can_I_set_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Beacon styles translated (Dave's decision, as for Romanian): वर्तमान, मूल, चमक, झिलमिल, स्पर्शनीय, पिंग, गिरना, सिग्नल, हथौड़ी, all `unconfirmed`. `osm_playground` → «बच्चों का खेल का मैदान», `osm_recreation_ground` → «मनोरंजन मैदान», `osm_water` → «जल निकाय» (each had been a copy of a sibling). Uploaded live.

**2026-09-29 — Full review of all 1586 units, nothing uploaded.** No new defects found. HI-B1 (the hint template) and HI-G1 (`confect_name_to`) stay open for a reviewer.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 41 flagged, 36 applied in `3677f02f5`. Findings: `translations/review/2026-09-30-all-languages/hi-findings.json`.
Most serious fixed:
- `faq_difference_from_map_apps_answer`: "किसी दुकान के दाहिनी ओर से गुजरते हैं" means passing along the shop's right-hand side, which puts the shop on the user's LEFT;
- `help_text_automatic_callouts_what`: Ungrammatical first sentence ("उसके उस दिशा से उसका नाम" - उसके does not agree with दिशा, and the clause order is garbled);
- `trademark_disclaimer`: Broken grammar: the subject list is in the oblique case ("उत्पादों, कंपनी नामों") with no postposition, so the sentence does not parse.

**2026-11-27 — full review, no speaker involved.** All 1697 units read by `/translation-review`; 34 flagged, 32 applied. Most serious: `first_launch_callouts_message` had lost "as you approach them" (C16); `confect_name_to_dead_end` and its `_via` variant had the HI-G1 «से … तक» defect and now follow the locked-gate pattern («%1$s, बंद गली तक»); `confect_name_joins` used a masculine verb that agreed with %1$s; the eight `directions_along_facing_*` strings were a bare noun («… की ओर मुख») and now read «… की ओर मुख किए हुए». Left for a speaker: `osm_garages` «गैराज» (in India usually a repair workshop) and `osm_stile` «स्टाइल» (sounds like "style"; also `osm_horse_stile`).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «रेल लाइन» / «ट्राम लाइन», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-28 — `osm_track` stays «ट्रैक» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «कच्चा रास्ता» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 92 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_traveling_*` and `directions_along_traveling_*` were a bare noun («… की ओर यात्रा») → «… यात्रा करते हुए»; `directions_facing_*` → «… की ओर मुख किए हुए», like the versions with a road name.
- «गीज़र» is a bathroom water heater (`osm_geyser` → «गर्म पानी का प्राकृतिक फव्वारा»); «चश्मा» is a pair of glasses (`osm_spring`, `osm_hot_spring` → «सोता»); «खेत» is one field (`osm_farm` → «फ़ार्म»).
- `osm_beacon` was the Soundscape beacon word → «नेविगेशन संकेत चिह्न»; `osm_lock_gate` sounded like a locked gate → «नहर का लॉक गेट»; `osm_tax` read as the government tax office → «कर सलाहकार कार्यालय».
- «कॉलआउट» is masculine: «के कॉलआउट».

Words made consistent: voice command «वॉइस आदेश», map «मानचित्र» (not «नक्शा»), destination «गंतव्य» (not «मंज़िल»), speech recognition «आवाज़ की पहचान» (not «वाणी»), «मुख्य मेनू», background «बैकग्राउंड», «सर्विस रोड», and the spellings «कम्पास», «फ़ोन», «फ़ेरी», Wi-Fi. Also changed: `menu_manage_locale` «भाषा और क्षेत्र», `stationary_on_way`, `location_item_not_selected`, `ui_action_button_around_me_acc_hint`, `osm_block`, `osm_pylon`, `osm_health_food`, `osm_fuel`, `osm_boules`, and shop and sports names that differed for the same English.

Left for a speaker:
- Voice command: is «आदेश» natural, or do people say «कमांड»?

**2026-12-28 — "from path to" corrected, no speaker involved.** `confect_name_to` and `confect_name_to_via` no longer read as a journey starting at the path (HI-G1, C10). Earlier notes that hold `confect_name_to` for a person are out of date; the question sheet now asks about the new wording.

**2026-12-28 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. All the new wording is `unconfirmed`. Changed:
- The `directions_cardinal_*_bound` strings say «… की ओर जाने के लिए», after a comma: «पूर्व की ओर» was heard as where the stop is, not where its buses go.
- The `_via` strings say «वाया %1$s», because «के रास्ते» and «से होकर» need an oblique ending («सीढ़ियों») that a filled-in word can't take. This replaces the `_via` wording in HI-G1.
- `directions_name_goes_left` / `_right` have no verb now: «जाती है» is feminine, and «पथ» isn't.
- `directions_name_is_currently…` «इतनी दूर है:»; `callouts_no_nearby_markers`, `action_no_markers_saved`, `menu_no_routes`.

Not changed: `directions_ahead_road…` is still a question on the sheet, but the blind reader heard «पथ, X तक आगे» as "carry on as far as X", which supports «आगे %1$s».

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_water_tank` «पानी की टंकी» → «अग्निशमन जल टंकी»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «प्रवेश बिंदु» → «आपातकालीन स्थान चिह्न»
- `osm_sun_protection` «धूप से सुरक्षा की दुकान» → «सायबान और ब्लाइंड की दुकान»
- `osm_coffee` «कॉफ़ी की दुकान» → «कॉफ़ी बीन्स की दुकान»
- `osm_diving` «डाइविंग» → «डाइविंग बोर्ड»
- `osm_fireplace` «अंगीठी» → «फ़ायरप्लेस की दुकान»
- `osm_craft` «हस्तशिल्प की दुकान» → «कला और शिल्प सामग्री की दुकान»
- `osm_chemist` «केमिस्ट की दुकान» → «प्रसाधन और सफ़ाई सामान की दुकान»
- `osm_rigger` «रिगर» → «पाल-नाव की रस्सियाँ लगाने वाला»
- `osm_rc_car` «रिमोट-कंट्रोल कार» → «रिमोट-कंट्रोल कार ट्रैक»
- `osm_beauty` «ब्यूटी शॉप» → «ब्यूटी पार्लर»
- `osm_food` «खाद्य दुकान» → «खाद्य सामग्री की दुकान»
- `osm_insulation` «इन्सुलेशन» → «इन्सुलेशन लगाने वाला»
- `osm_airfield` «हवाई पट्टी» → «सैन्य हवाई पट्टी»
- `osm_tea` «चाय की दुकान» → «चायपत्ती की दुकान»
- `osm_transit` «परिवहन मार्ग» → «मेट्रो या ट्राम लाइन»
- `osm_navigationaid` «नौवहन सहायक» → «विमान नेविगेशन संकेत»
- `osm_training_area` «प्रशिक्षण क्षेत्र» → «सैन्य प्रशिक्षण क्षेत्र»
- `osm_signal` «सिग्नल» → «रेलवे सिग्नल»
- `osm_energy` «ऊर्जा कंपनी» → «सौर ऊर्जा उपकरण की दुकान»
- `osm_beach_resort` «बीच रिज़ॉर्ट» → «सुविधाओं वाला समुद्र तट»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_garage` «गैराज» → «गाड़ी रखने का गैराज». In India «गैराज» on its own normally means a car repair workshop, which the comment rules out.
- `osm_garages` «गैराज» → «गाड़ियाँ रखने के गैराज». In India «गैराज» on its own normally means a car repair workshop, which the comment rules out.
- `osm_assembly_point` «सभा स्थल» → «आपातकालीन एकत्र होने का स्थान». «सभा स्थल» is a venue for meetings or rallies; nothing says it is where people gather in an evacuation.
- `osm_bike_parking` «बाइक पार्किंग» → «साइकिल पार्किंग». In Hindi «बाइक» means a motorcycle, so this is heard as motorcycle parking.
- `osm_kitchen` «रसोई सामान की दुकान» → «मॉड्यूलर किचन की दुकान». Means a kitchenware shop, but this one plans and sells fitted kitchens.
- `osm_free_flying` «फ्री फ्लाइट» → «पैराग्लाइडिंग स्थल». Heard as a free (no cost) plane flight; this is the same feature as osm_pitch_free_flying, whose name fits.
- `osm_pier` «घाट» → «जेटी». «घाट» is a flight of steps down to a river, not a walkway on supports out over the water.
- `osm_stile` «स्टाइल» → «बाड़ पार करने की सीढ़ी». «स्टाइल» is heard as the word style and says nothing about steps over a fence.
- `osm_horse_stile` «हॉर्स स्टाइल» → «घोड़ों के लिए नीचा अवरोध». Heard as horse style; it is a low barrier that horses and walkers step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «निगरानी» → «सीसीटीवी कैमरा»
- `osm_handicraft` «हस्तशिल्प की दुकान» → «हस्तशिल्प कार्यशाला»
- `osm_range` «फायरिंग रेंज» → «सैन्य फायरिंग रेंज»
- `osm_apartment` «अपार्टमेंट» → «हॉलिडे अपार्टमेंट»
- `osm_chalet` «शैले» → «हॉलिडे कॉटेज»
- `osm_covered_pavilion` «ढका हुआ मंडप» → «खंभों वाली छत»
- `osm_multi` «बहुउपयोगी» → «बहु-खेल परिसर»
- `osm_turntable` «टर्नटेबल» → «रेलवे टर्नटेबल»
- `osm_forestry` «वानिकी» → «वानिकी कार्यालय»
- `osm_climbing_adventure` «रोमांचक चढ़ाई» → «एडवेंचर पार्क»
- `osm_educational_institution` «शैक्षणिक संस्थान» → «शैक्षणिक संस्था का कार्यालय»
- `osm_vacant` «रिक्त संपत्ति» → «खाली दुकान»
- `osm_terminal` «टर्मिनल» → «हवाई अड्डा टर्मिनल»
- `osm_games` «गेम्स की दुकान» → «बोर्ड गेम की दुकान»
- `osm_jeweller` «आभूषण की दुकान» → «गहने बनाने की दुकान»
- `osm_retail` «खुदरा दुकान» → «दुकानों की इमारत»
- `osm_music` «संगीत की दुकान» → «म्यूज़िक सीडी की दुकान»
- `osm_beacon` «नेविगेशन संकेत चिह्न» → «जहाज़ों के लिए संकेत दीप»
- `osm_art` «कला की दुकान» → «कलाकृतियों की दुकान»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «हैम्पशायर गेट» → «तार की बाड़ का गेट».
- `osm_kent_carriage_gap` «केंट कैरिज गैप» → «घोड़ागाड़ी के लिए खंभों का अवरोध». A transliteration that is not understandable; it is a row of posts that lets carriages through and stops cars.
- `osm_jersey_barrier` «जर्सी बैरियर» → «सड़क का भारी बैरियर». «जर्सी» is heard as the garment, which the comment rules out.
- `osm_sally_port` «सैली पोर्ट» → «दोहरे दरवाज़े वाला सुरक्षा द्वार». A transliteration that means nothing in Hindi and can be heard as a port called Sally.
- `osm_cattle_grid` «पशु अवरोधक» → «पशु रोधक जाली». Says only animal barrier, so the listener isn't told about the grid of bars underfoot.
- `osm_sump_buster` «सम्प बस्टर» → «कार रोकने वाला सड़क अवरोध». A transliteration that is not understandable; it is a block in the road that stops ordinary cars.
- `osm_kissing_gate` «किसिंग गेट» → «एक-एक व्यक्ति वाला गेट». A transliteration heard as a gate for kissing, which the comment rules out.
- `osm_spikes` «स्पाइक्स» → «सड़क पर लगी कीलें». The bare loanword suggests spiked shoes or hair and doesn't mention the road.
- `osm_swing_gate` «स्विंग गेट» → «बगल में घूमने वाला बैरियर».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_stand_builder` «स्टैंड निर्माता» → «प्रदर्शनी स्टैंड निर्माता»
- `osm_public` «सार्वजनिक सुविधा» → «सार्वजनिक भवन»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «परमाणु विस्फोट स्थल» → «परमाणु परीक्षण स्थल»
- `osm_apartments` «अपार्टमेंट» → «अपार्टमेंट भवन»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_monitoring_station` «निगरानी केंद्र» → «पर्यावरण निगरानी केंद्र»
- `osm_mast` «एंटीना मस्तूल» → «ऊँचा खंभा»
- `osm_water_fountain` «पेयजल फव्वारा» → «पीने का पानी»
- `osm_pitch_climbing` «चढ़ाई क्षेत्र» → «रॉक क्लाइंबिंग क्षेत्र»
- `osm_climbing` «चढ़ाई क्षेत्र» → «रॉक क्लाइंबिंग क्षेत्र»
- `osm_entrance_named_with_destination` «%1$s %2$s %3$s से» → «%1$s, %2$s, %3$s से»
- `osm_entrance_with_destination` «%1$s %2$s» → «%1$s, %2$s»
- `osm_information` «सूचना» → «पर्यटक जानकारी»
- `osm_firepit` «अग्निकुंड» → «अलाव की जगह»
- `osm_deli` «डेली की दुकान» → «डेलिकेटेसन की दुकान»
- `osm_cheese` «चीज़ की दुकान» → «पनीर और चीज़ की दुकान»
- `osm_baby_hatch` «शिशु सुरक्षा केंद्र» → «आश्रय पालना स्थल»
- `osm_ice_stock` «आइस स्टॉक» → «आइस स्टॉक खेल»
- `osm_window_blind` «झिलमिली की दुकान» → «खिड़की के ब्लाइंड की दुकान»
- `osm_toboggan` «टोबॉगन» → «स्लेजिंग ढलान»
- `osm_doityourself` «डीआईवाई की दुकान» → «घर की मरम्मत के सामान की दुकान»
- `osm_bunker_silo` «बंकर साइलो» → «चारा भंडारण साइलो»
- `osm_apron` «विमान एप्रन» → «विमान पार्किंग क्षेत्र»
- `osm_roundhouse` «राउंडहाउस» → «लोको शेड»
- `osm_gasometer` «गैस टंकी» → «विशाल गैस भंडारण टैंक»
- `osm_pillory` «काठ का कुंदा» → «सज़ा देने का शिकंजा»
- `osm_services` «सेवा क्षेत्र» → «राजमार्ग विश्राम स्थल»
- `osm_offshore_platform` «अपतटीय मंच» → «समुद्री औद्योगिक प्लेटफ़ॉर्म»
- `osm_car_rental` «कार किराया» → «कार किराया केंद्र»
- `osm_bicycle_rental` «साइकिल किराया» → «साइकिल किराया केंद्र»
- `osm_water_point` «पानी का स्थान» → «पानी भरने का स्थान»
- `osm_sinkhole` «सिंकहोल» → «ज़मीन धँसने से बना गड्ढा»
- `osm_parking_space` «पार्किंग स्थान» → «एक गाड़ी की पार्किंग»

Left for a speaker:
- `osm_ridge` «कटक»: «कटक» may be heard as the city of Cuttack, but «धार» also means edge or stream, so a speaker should choose.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_intersection`: «%1$s के चौराहे के पास» → «पास में चौराहा: %1$s». Heard as: Main Street; near the Station Road crossroads.
- `confect_name_to` (and 1 like it): «%1$s, %2$s तक» → «%2$s तक %1$s». Heard as: On the path between the two, path, just after "up to New pathway" (does not parse).
- `action_route_stopped`: «मार्ग रोक दिया गया» → «मार्गदर्शन बंद कर दिया गया». Heard as: The road has been blocked.
- `directions_away_from_settlement` (and 1 like it): «%1$s से दूर, %2$s आपके पीछे» → «%1$s %2$s पीछे». Heard as: Far from Cumbernauld, 1.3 km behind you; and, for the other, "travelling towards the northeast, towards Cumbernauld".
- `osm_information_map`: «मानचित्र पट्ट» → «मानचित्र बोर्ड». Heard as: Some kind of map plaque, guessed at.
- `osm_playground` (and 2 like it): «बच्चों का खेल का मैदान» → «चिल्ड्रन पार्क». Heard as: A clumsy "children's game's ground", ungrammatical before «तक».
- `confect_name_no_access_gate` (and 2 like it): «प्रवेश वर्जित गेट» → «प्रवेश वर्जित वाला गेट». Heard as: Path by the stairs, entry forbidden, up to the gate.
- `action_at_route_start`: «आप पहले से ही पहले मार्ग बिंदु पर हैं» → «आप अभी पहले मार्ग बिंदु पर ही हैं». Heard as: You are already-first at the first route point (a stumble).

`confect_name_to` puts the place first so that «के ठीक बाद» and «से» can follow the way (HI-G1).

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The `directions_cardinal_*_bound` strings say «… की ओर जाने वाला»: «… जाने के लिए» was heard as a purpose ("the stop is coming closer in order to go east"). The `_via` strings say «रास्ते में %2$s» ("on the way, steps"): «वाया» is only used before place names on timetables. Both take a filled-in word unchanged. AI, `unconfirmed`.
