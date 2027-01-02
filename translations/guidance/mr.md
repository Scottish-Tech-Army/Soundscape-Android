# Marathi (mr) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «तुम्ही» («तुम्ही तयार आहात!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Marathi.** It has been AI-only since
2026-08-22. One of the cleanest AI corpora so far:
- Callout is consistently «ध्वनी सूचना» (77, no loanword split).
- `confect_name_to` is «%2$s पर्यंत %1$s» since 2026-12-29: it reaches the place (C10) and agrees with nothing.
- The VoiceOver template «%1$sसाठी डबल टॅप करा» composes correctly.

Questions: `docs/translation-questions/questions-mr.md` (Q1…Q9).

## Glossary

| English | Marathi | Status | Note |
|---|---|---|---|
| Callout | ध्वनी सूचना | `unconfirmed` | Consistent. «सूचना» alone also means a system notification. See Q1 |
| Audio Beacon | ऑडिओ बीकन | `unconfirmed` | Loanword (C12) |
| Marker | मार्कर | `unconfirmed` | |
| Waypoint | मार्ग बिंदू | `unconfirmed` | |
| Landmarks | खुणा | `unconfirmed` | |
| Intersection | चौक | `unconfirmed` | |
| Sleep / Snooze | झोप मोड / स्नूझ मोड | `unconfirmed` | `sleep_sleep` is «झोप मोड» ("sleep mode") on a *button*. See Q3 |
| Detailed / Simplified / Essential / Silent | तपशीलवार / सरलीकृत / आवश्यक / निःशब्द | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was तपशीलवार / संतुलित / संक्षिप्त / निःशब्द |
| dead end | डेड एंड | `unconfirmed` | Was «बंद रस्ता», heard as "road closed". See MR-T1 |

## Rules

### MR-T1 — «बंद रस्ता» was heard as "road closed" (`unconfirmed` wording, changed 2026-12-29)

For a blind pedestrian, "this road is closed" and "this road leads nowhere"
are different warnings. If «बंद रस्ता» reads first as *closed*, a dead-end
word («बोळ»?, «पुढे रस्ता नाही») is needed. Ask.
**2026-12-29:** a blind reader did hear "closed", so it is now the loanword «डेड एंड», as in Telugu (AI
choice). Whether listeners know the word is the open question.

### MR-C1 — Siri phrases stay in English (`agreed`)

There is no `mr.lproj`. See PL-C1.

### MR-B1 — Hint form (`agreed`, fixed 2026-09-29)

Hints end in the «-ण्या» oblique form so the template «%1$sसाठी डबल टॅप करा» reads «…करण्यासाठी»; never imperatives, and no final full stop. Check any new hint.

## Rejected

Nothing yet.

## Open questions

1. Callout «ध्वनी सूचना»: clear, or confused with phone notifications?
2. Beacon «ऑडिओ बीकन»: understood?
3. Sleep button «झोप मोड»: natural as something you press?
4. Dead end: «डेड एंड» since 2026-12-29 (was «बंद रस्ता», heard as "road closed"). Understood? (MR-T1)
5. Is «तुम्ही» right?
6. **The four detail levels** (तपशीलवार / सरलीकृत / आवश्यक / निःशब्द), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
7. **"Ahead" + road name** (`directions_ahead_road`, C24): «पुढे %1$s» again since 2026-12-29, as «%1$s पुढे» was heard as "beyond the road". Natural by ear?
8. **Way descriptions**: since 2026-12-29 `confect_name_to` is «%2$s पर्यंत %1$s» and `confect_name_joins` «%2$s आणि %3$s यांच्यामधील %1$s», which agree with no gender (AI choices). Natural by ear?
9. Anything else.

## Provenance

**2026-08-22 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-25 — truncation repaired (C16).** `faq_mobile_data_use_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-29 — Stale beacon FAQ fixed (C16).** `faq_how_to_use_beacon_answer` had been translated from an older English. Three passages were replaced to match the current source:
- the sailboat-tacking sentence, now "you may still need to make navigation choices along the way to work around obstacles";
- "turn the phone slowly", now "slowly turn in a circle";
- "the lighthouse metaphor … has natural implications", now "This design has a few natural results".

The extra *…* pair around the "tacks" word went with the sentence. The rest of the text was left unchanged. The new wording is `unconfirmed`. Found by a cross-language check after the bg/hr reviews. Uploaded and verified live.

**2026-09-29 — Full review of all 1586 units.** 20 fixes uploaded. 18 hints had drifted to imperatives and now use the «-ण्या» oblique form, which the template «%1$sसाठी डबल टॅप करा» joins with «साठी» (MR-B1). The full stop was dropped from `settings_reset_button_hint`, because it would land before «साठी». Help text now uses «*माझ्या भोवती*» and «*झोप मोड*». Uploaded with `--skip-validate` and re-fetched: all matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 24 flagged, 19 applied in `4cf00fed2`. Findings: `translations/review/2026-09-30-all-languages/mr-findings.json`.
Most serious fixed:
- `confect_name_to_dead_end`: «बंद रस्ता कडे» is ungrammatical: «कडे» needs the oblique «बंद रस्त्याकडे».
- `confect_name_to_dead_end_via`: Same as confect_name_to_dead_end: «बंद रस्ता कडे» needs the oblique «बंद रस्त्याकडे», and «जाणारा» must not agree with %1$s (feminine «वाट» gives «…जाणारा वाट»).
- `faq_tip_create_marker_at_bus_stop`: «तुमचे उतरण्याचे थांबे किती जवळ आले आहे» mixes a plural subject with a singular verb;
Also changed the same day:
- `c85663f73`: `help_text_remote_control_how` now names the real Around Me button, following the English fix.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «रेल्वे मार्ग» / «ट्राम मार्ग», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 17 flagged, all applied in `6eeb98a7c`. The three full-screen map buttons are spoken as labels, so they lost the «-ण्या» hint form; `settings_keep_value` / `settings_use_value` gained it (MR-B1). `confect_name_joins` no longer agrees with the way type (Q8, which also asks about `confect_name_to`). Also «रचना» for a command's shape, and mistranslated or inconsistent OSM types (wreck, contact line, garages, trade shop, lifeguard, «बॉलिंग» and others).

**2026-12-28 — `osm_track` stays «ट्रॅक» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «कच्चा रस्ता» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 97 flagged, 96 applied. All word choices are AI, `unconfirmed`. Most serious:
- 44 direction callouts (`Travelling`, `Heading` and `Passing over/under`) said "it is" («जात आहे», «प्रवास करत आहे») → «…त आहात», which goes with «तुम्ही». Use that form for anything the user is doing.
- `sleep_wake_up_now` / `sleep_wake_on_leave` «जागे व्हा» told the user to wake up → «जागे करा» (wake Soundscape), also where the help quotes them.
- `directions_transit_stop_with_landmark` «साठी» ("intended for") → «जवळ»: the second name is a landmark near the stop.
- «बीकन» is masculine: «बीकन सेट केला», «बीकन थांबवला», «तो … वाजतो».
- Hints with two or three verbs: only the last ends in «-ण्या» (the template adds «साठी»); the earlier ones need «-ण्यासाठी» themselves (MR-B1).
- `osm_geyser` «गिझर» is a household water heater → «गरम पाण्याचा नैसर्गिक फवारा»; `osm_tax` read as the tax authority → «कर सल्ला कार्यालय»; `osm_lock_gate` sounded like a locked gate → «कालव्याचे लॉक गेट».

Words made consistent: voice command «व्हॉइस आदेश», share «शेअर», notes «नोंदी», main screen «मुख्य स्क्रीन», save «जतन», speech «बोलणे» (not «वाक्»). Also changed: `menu_manage_locale` «भाषा», `settings_theme_contrast_regular` «सामान्य», `osm_mast`, `osm_debris`, `osm_boules`, `osm_9pin`, `osm_fuel`, `osm_barracks`, `osm_games`, `osm_lifeguard_place`, and sports and toy shop names that differed for the same English.

Left for a speaker:
- `osm_campanile` «घंटाघर» usually means a clock tower. Is there a word for a bell tower?

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «प्रवेश बिंदू» → «आपत्कालीन स्थान फलक»
- `osm_sun_protection` «सूर्यसंरक्षण दुकान» → «ऑनिंग आणि ब्लाइंड्स कारागीर»
- `osm_coffee` «कॉफी शॉप» → «कॉफी पावडरचे दुकान»
- `osm_diving` «डायव्हिंग» → «डायव्हिंग बोर्ड»
- `osm_fireplace` «शेगडी» → «फायरप्लेसचे दुकान»
- `osm_craft` «कारागिरी दुकान» → «हस्तकला साहित्य दुकान»
- `osm_chemist` «केमिस्ट दुकान» → «प्रसाधन व स्वच्छता साहित्य दुकान»
- `osm_rigger` «रिगिंग कारागीर» → «शिडाच्या बोटींच्या दोऱ्यांचा कारागीर»
- `osm_rc_car` «रिमोट-कंट्रोल कार» → «रिमोट-कंट्रोल कार ट्रॅक»
- `osm_beauty` «सौंदर्य दुकान» → «ब्युटी पार्लर»
- `osm_food` «खाद्यपदार्थ विक्री ठिकाण» → «खाद्यपदार्थांचे दुकान»
- `osm_insulation` «इन्सुलेशन» → «इन्सुलेशन सेवा»
- `osm_airfield` «हवाई पट्टी» → «लष्करी हवाई पट्टी»
- `osm_tea` «चहा दुकान» → «चहा पावडरचे दुकान»
- `osm_transit` «सार्वजनिक वाहतूक मार्ग» → «ट्राम किंवा मेट्रो मार्ग»
- `osm_navigationaid` «नौवहन साधन» → «विमान दिशादर्शक उपकरण»
- `osm_training_area` «प्रशिक्षण क्षेत्र» → «लष्करी प्रशिक्षण क्षेत्र»
- `osm_signal` «सिग्नल» → «रेल्वे सिग्नल»
- `osm_energy` «ऊर्जा कंपनी» → «ऊर्जा उपकरणांचे दुकान»
- `osm_beach_resort` «बीच रिसॉर्ट» → «सुविधा असलेला समुद्रकिनारा»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `stationary_on_way` «%1$s वर हालचाल नाही» → «तुम्ही %1$s वर थांबलेले आहात». Says 'there is no movement on Main Street', which sounds like the traffic; it is the user who is standing still.
- `osm_mast` «अँटेना टॉवर» → «उंच खांब». Says 'antenna tower', but the comment says a thin mast or pole that may carry lights or other equipment, not only aerials.
- `osm_kitchen` «स्वयंपाकघर साहित्य दुकान» → «मॉड्युलर किचन शोरूम». Says 'kitchen supplies shop', heard as pots and utensils; it plans and sells fitted kitchens.
- `osm_garage` «गॅरेज» → «गाडी ठेवण्याचे गॅरेज». गॅरेज alone in Marathi usually means a car repair workshop, which the comment rules out.
- `osm_garages` «गॅरेजची रांग» → «गाड्या ठेवण्याच्या गॅरेजची रांग». गॅरेज alone in Marathi usually means a repair workshop, so this sounds like a row of workshops.
- `osm_climbing_adventure` «साहसी गिर्यारोहण» → «ॲडव्हेंचर पार्क». Says 'adventurous mountaineering'; it is an adventure park with rope walks between trees or poles.
- `osm_forestry` «वनक्षेत्र» → «वन कार्यालय». वनक्षेत्र is the forest area itself, which the comment rules out; this is a forestry office.
- `osm_beacon` «बीकन» → «जहाजांसाठी दिशादर्शक दिवा». The app uses बीकन for its own audio beacon, and the comment says this ship's light must not share that name.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «निगराणी» → «सीसीटीव्ही कॅमेरा»
- `osm_handicraft` «हस्तकला दुकान» → «हस्तकला कार्यशाळा»
- `osm_range` «नेमबाजी क्षेत्र» → «लष्करी गोळीबार क्षेत्र»
- `osm_apartment` «सदनिका» → «हॉलिडे अपार्टमेंट»
- `osm_chalet` «डोंगरी निवासस्थान» → «हॉलिडे कॉटेज»
- `osm_covered_pavilion` «छत असलेला मंडप» → «खांबांवरील छत»
- `osm_multi` «बहुउद्देशीय» → «बहुउद्देशीय क्रीडांगण»
- `osm_turntable` «फिरता प्लॅटफॉर्म» → «इंजिन फिरवण्याची चकती»
- `osm_educational_institution` «शैक्षणिक संस्था» → «शैक्षणिक संस्थेचे कार्यालय»
- `osm_free_flying` «मुक्त उड्डाण» → «पॅराग्लायडिंग स्थळ»
- `osm_vacant` «रिकामी मालमत्ता» → «रिकामे दुकान»
- `osm_terminal` «टर्मिनल» → «विमानतळ टर्मिनल»
- `osm_games` «गेम्सचे दुकान» → «बोर्ड गेमचे दुकान»
- `osm_jeweller` «दागिन्यांचे दुकान» → «दागिने घडवण्याचे दुकान»
- `osm_retail` «किरकोळ दुकान» → «दुकानांची इमारत»
- `osm_music` «संगीत दुकान» → «संगीत सीडी दुकान»
- `osm_art` «कला दुकान» → «कलाकृतींचे दुकान»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «हॅम्पशायर गेट» → «तारेचे गेट».
- `osm_kent_carriage_gap` «केंट कॅरेज गॅप» → «गाड्या रोखणारे खांब». The English name spelled in Marathi isn't understood; it is a row of posts that stops cars.
- `osm_swing_gate` «झुलता दरवाजा» → «बाजूला फिरणारा अडथळा».
- `osm_horse_stile` «अश्व फाटक» → «घोड्यांनी ओलांडण्याचा कमी उंचीचा अडथळा».
- `osm_jersey_barrier` «जर्सी बॅरियर» → «रस्त्यावरील जड अडथळा». जर्सी is heard as the garment, and the name doesn't say that it is a heavy road barrier.
- `osm_sump_buster` «सम्प बस्टर» → «गाड्या रोखणारा उंचवटा». The English name spelled in Marathi isn't understood; it is a block or ridge in the road that stops ordinary cars.
- `directions_name_is_currently_street_address` «%1$s सध्या %2$s आहे. रस्त्याचा पत्ता %3$s आहे.» → «%1$s पर्यंतचे सध्याचे अंतर: %2$s. पत्ता %3$s आहे.». रस्त्याचा पत्ता means 'the address of the road', and '%1$s is 700 metres' doesn't say that it is a distance away.
- `confect_name_to_via` «%3$s मार्गे %2$s कडे जाणारा %1$s» → «%1$s, %3$s मार्गे %2$s कडे». जाणारा is masculine but वाट (Path) is feminine, giving the ungrammatical «जाणारा वाट»; this form matches the dead-end strings (confect_name_to has the same fault).
- `menu_manage_locale` «भाषा» → «भाषा आणि प्रदेश». 'Language' alone hides that the region and distance units are in this group.
- `osm_kissing_gate` «किसिंग गेट» → «एकेक व्यक्तीसाठी गेट». The transliteration is heard as 'kissing', which the comment rules out, and doesn't tell what the gate does.
- `directions_name_is_currently` «%1$s सध्या %2$s आहे.» → «%1$s पर्यंतचे सध्याचे अंतर: %2$s.».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «सार्वजनिक सुविधा» → «सार्वजनिक इमारत»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «अणुस्फोट स्थळ» → «अणुचाचणी स्थळ»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_entrance_named_with_destination` «%3$s पासून %1$s चे %2$s» → «%1$s चे %2$s, %3$s च्या बाजूने»
- `osm_playground` «खेळाचे मैदान» → «मुलांचे खेळाचे मैदान»
- `osm_fire_flapper` «अग्निशमन फडके» → «आग विझवण्याचा झाडू»
- `osm_substation` «उपकेंद्र» → «वीज उपकेंद्र»
- `osm_deli` «डेली दुकान» → «तयार खाद्यपदार्थांचे दुकान»
- `osm_baby_hatch` «बाल सुरक्षा पेटी» → «नवजात बाळ सुरक्षितपणे सोपवण्याचा पाळणा»
- `osm_camp_site` «शिबिर स्थळ» → «कॅम्पिंग स्थळ»
- `osm_model_aerodrome` «मॉडेल विमानतळ» → «मॉडेल विमान उड्डाण मैदान»
- `osm_pitch_climbing` «गिर्यारोहण क्षेत्र» → «क्लाइंबिंग क्षेत्र»
- `osm_climbing` «गिर्यारोहण क्षेत्र» → «क्लाइंबिंग क्षेत्र»
- `osm_apron` «विमान एप्रन» → «विमाने उभी करण्याची जागा»
- `osm_attraction` «आकर्षण» → «पर्यटन स्थळ»
- `osm_services` «सेवा क्षेत्र» → «महामार्गावरील सुविधा केंद्र»
- `osm_ridge` «डोंगररांग» → «डोंगराची धार»
- `osm_sinkhole` «सिंकहोल» → «जमीन खचून पडलेला खड्डा»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_ahead_road` (and 8 like it): «%1$s पुढे» → «पुढे %1$s». Heard as: Beyond Main Street / past Main Street (or: Main Street is somewhere ahead), you are going north.
- `confect_name_to_dead_end` (and 1 like it): «%1$s, बंद रस्त्याकडे» → «%1$s, डेड एंडपर्यंत». Heard as: A road towards a closed road, goes to the left.
- `directions_cardinal_north_bound` (and 9 like it): «उत्तरेकडे» → «उत्तरेकडे जाण्यासाठी». Heard as: Bus stop: Broadmead, over to the south-west.
- `confect_name_to`: «%2$s कडे जाणारा %1$s» → «%2$s पर्यंत %1$s». Heard as: A path going to Lennox Park goes left, with a plain gender mistake.
- `directions_name_goes_left` (and 2 like it): «%1$s, डावीकडे जाते» → «%1$s, डावीकडे». Heard as: A road goes to the left, with the wrong gender.
- `confect_name_joins`: «%1$s, %2$s आणि %3$s यांच्या दरम्यान» → «%2$s आणि %3$s यांच्यामधील %1$s». Heard as: Road, on in between a car park and Station Road, and in the vicinity of Orchardhill.
- `directions_generic_tram` (and 1 like it): «ट्राम मार्ग» → «ट्राम लाईन». Heard as: Tram line, on, and close to West End.
- `osm_pier`: «धक्का» → «जेट्टी». Heard as: A shove, a jolt.

The app's own words before a postposition («वाट वर», «फलाट कडे») were left for code: see the next entry.

**2026-12-29 — endings on the app's own words are chosen in code (C18), no speaker involved.** 59 templates now write a name and its postposition as «{mr:%1$s|वर}». «वाट वर» → «वाटेवर», «रस्ता जवळ» → «रस्त्याजवळ», «पायऱ्या मार्गे» → «पायऱ्यांमार्गे», «वाट, डेड एंडपर्यंत वर» → «वाटेवर, डेड एंडपर्यंत». Map names keep the postposition apart, now always with a space («Main Street वरून»). The endings are AI choices, `unconfirmed`.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_to_via` (and 5 like it): «%1$s, {mr:%3$s|मार्गे} {mr:%2$s|कडे}» → «%1$s, %3$s पार करून {mr:%2$s|पर्यंत}». Heard as: A path, via steps (bare noun), towards Main Street, goes to the left.
- `directions_away_from_settlement`: «{mr:%1$s|पासून} दूर, %2$s तुमच्या मागे» → «{mr:%1$s|पासून} दूर जात, %2$s तुमच्या मागे». Heard as: You are travelling north-east along the M80, far from Cumbernauld, 1.3 km behind you.
- `street_description_intersection`: «%1$s च्या चौकाजवळ» → «%1$s यांच्या चौकाजवळ». Heard as: On Main Street, near the Station Road crossroads.

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The `directions_cardinal_*_bound` strings say «…कडे जाणारा»: «…कडे जाण्यासाठी» was heard as a purpose ("is coming near in order to go west"). AI, `unconfirmed`.
