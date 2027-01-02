# Bengali (bn) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «আপনি» («আপনি প্রস্তুত!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Bengali.** It has been AI-only since
2026-08-21. Structurally sound: the VoiceOver hints are «-তে» infinitives
that compose correctly with «%1$s ডাবল ট্যাপ করুন», and `confect_name_to`
«%2$s পর্যন্ত %1$s» avoids the C10 misreading. The open items are term
choices. Questions: `docs/translation-questions/questions-bn.md` (Q1…Q10).

## Glossary

| English | Bengali | Status | Note |
|---|---|---|---|
| Callout | কলআউট (66) / ঘোষণা (33) | `unconfirmed` | **Split corpus**. Even the settings disagree: «ঘোষণা চালু করুন» vs «কলআউট বিবরণ». See BN-T1 |
| Audio Beacon | অডিও বীকন | `unconfirmed` | Loanword (C12) |
| Marker | মার্কার | `unconfirmed` | |
| Waypoint | ওয়েপয়েন্ট | `unconfirmed` | Loanword. See Q3 |
| Landmarks | ল্যান্ডমার্ক | `unconfirmed` | |
| Intersection | মোড় | `unconfirmed` | |
| Sleep / Snooze | ঘুম / স্নুজ | `unconfirmed` | «ঘুম» is a noun on a button. See Q4 |
| Detailed / Simplified / Essential / Silent | বিস্তারিত / সরলীকৃত / প্রয়োজনীয় / নীরব | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was বিস্তারিত / ভারসাম্যপূর্ণ / শান্ত / নীরব |
| dead end | কানাগলি | `unconfirmed` | Since 2026-12-29 (AI choice); was «শেষ প্রান্ত», "far end". See BN-T2 |

## Rules

### BN-T1 — Pick one word for Callout (`unconfirmed`)

The corpus uses two words for the same concept (C12). Whichever wins, sweep
the other: about 33 or 66 strings, including verb forms (C3).

### BN-T2 — «শেষ প্রান্ত» for dead end (`unconfirmed`)

This lands in `confect_name_to` as «শেষ প্রান্ত পর্যন্ত পথ», which reads as
"path up to the far end". «কানাগলি» (a blind alley) is the usual term. Ask.
**2026-12-29:** a blind reader heard nothing about there being no way through, so the template is
now «%1$s, কানাগলি» (AI choice).

### BN-C1 — Siri phrases stay in English (`agreed`)

There is no `bn.lproj`. See PL-C1.

### BN-B1 — Hint form (`agreed`, fixed 2026-09-29)

Hints are «-তে» infinitives to fit «%1$s ডাবল ট্যাপ করুন»; never «…করুন» imperatives. Check any new hint.

## Rejected

Nothing yet.

## Open questions

1. Callout: «কলআউট» or «ঘোষণা»? (BN-T1)
2. Beacon «অডিও বীকন»: understood?
3. Waypoint: «ওয়েপয়েন্ট» or a Bengali word?
4. Sleep/Snooze: «ঘুম» / «স্নুজ»: natural as button and status labels?
5. Dead end: «কানাগলি» since 2026-12-29. Right for a footpath or a wide road too? (BN-T2)
6. Is «আপনি» right?
7. **The four detail levels** (বিস্তারিত / সরলীকৃত / প্রয়োজনীয় / নীরব), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. **"Ahead" + road name** (`directions_ahead_road`, C24): «%1$s সামনে» since 2026-09-30, name first like «%1$s-এর কাছে» (AI choice; was «সামনে %1$s»). Natural by ear?
9. **Water: «জল» or «পানি»?** The corpus is mostly «জল» (West Bengal: «পানীয় জল», «জলাধার», and `osm_water_fountain` since 2026-12-04), and `osm_water_point` too since 2026-12-29 («জল ভরার স্থান»; was «পানির কল», Bangladesh). No variety has been chosen. Which, and should it be one throughout?
10. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-29 — Full review of all 1586 units.** 12 fixes uploaded. 5 hints had drifted to «…করুন» imperatives and now use the «-তে» infinitive required by «%1$s ডাবল ট্যাপ করুন» (BN-B1). Help text now uses the real labels «আমার চারপাশ» and «কাছাকাছি স্থান». Uploaded with `--skip-validate` and re-fetched: all matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 23 flagged, 20 applied in `f2e2a5ea8`. Findings: `translations/review/2026-09-30-all-languages/bn-findings.json`.
Most serious fixed:
- `help_text_ahead_of_me_how`: The last clause «আপনি প্রায় সবগুলোই আপনার সামনে থাকা বেশ কয়েকটি আগ্রহের স্থান» is garbled ('you almost all of them several points of interest in front of you').
- `osm_gas_station`: «গ্যাস স্টেশন» usually means a CNG or gas-cylinder station in Bengali.
- `settings_keep_value`: This is a TalkBack hint (SettingsComponents.kt passes it to talkbackHint), so it follows 'Double tap to'.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «রেললাইন» / «ট্রামলাইন», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — five-string check across all languages, no speaker involved.** The three full-screen map buttons are spoken as labels, but had the «-তে» hint form; now commands («…করুন», «…বের হন») (`0172f7236`).

**2026-12-04 — full review (1697 units), no speaker involved.** 12 flagged, 11 applied in `17fd06c95`: a spoken reply that said the command list would be «দেখাবে» (shown), now «শোনাবে»; «নিজের ভাষা» (own language) for your own Siri wording; and mistranslated or misspelt OSM types (trade shop, tax office, builder, stonemason, dyke, sport venue, drinking fountain, perfumery, «দূরবিন»). `osm_water_fountain` now uses «জল», like most of the corpus, which raised Q9. Held: `open_in_app_change`, which TalkBack reads after "Double tap and hold to" (needs «-তে») but iOS uses as an action name (needs a label); one string can't do both, in any language.

**2026-12-28 — `osm_track` stays «ট্র্যাক» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «কাঁচা রাস্তা» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 28 flagged, 26 applied. All word choices are AI, `unconfirmed`. Most serious:
- `ui_back_button_title` «পেছনে» is the "behind" of the directions → «ফিরে যান»; `stationary_on_way` «নড়াচড়া করছেন না» was "not fidgeting" → «থেমে আছেন».
- `osm_lock_gate` «লক গেট» sounded like a locked gate → «খালের লক গেট»; `osm_saddler` «জিন» alone is also jinn, gene and jeans → «ঘোড়ার জিন প্রস্তুতকারী».
- Split from words they shared: `osm_music` «সঙ্গীত সামগ্রীর দোকান» (not only instruments), `osm_debris` «ভাঙা জিনিসের স্তূপ» (not ruins).
- Spelling: «বিপজ্জনক» in `osm_danger_area`, «পথ চলুন» in `first_launch_welcome_description`.

Words made consistent: tunnel «সুড়ঙ্গ» (not «টানেল»), offline map «মানচিত্র» (not «ম্যাপ»), service road «সার্ভিস রোড», previous waypoint «আগের ওয়েপয়েন্ট», "3D" with a Western digit, golf «গল্ফ», rink «রিঙ্ক». Swimming, climbing, running, boules and coffee shop strings with the same English now match. Also changed: `osm_bird_hide`, `osm_upholsterer`, and `legacy_migration_failed` names support as the menu does.

Left for a speaker:
- `osm_pillory` «কাষ্ঠদণ্ড» is just a wooden rod. Is there a word for a pillory?
- `osm_geyser` has the same words as `osm_hot_spring`, «উষ্ণ প্রস্রবণ». Is there a word that keeps the eruption?

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «প্রবেশ বিন্দু» → «জরুরি অবস্থান ফলক»
- `osm_sun_protection` «রোদ থেকে সুরক্ষার দোকান» → «সানশেড ও ব্লাইন্ডের দোকান»
- `osm_coffee` «কফির দোকান» → «কফি বীজ ও গুঁড়োর দোকান»
- `osm_diving` «ডাইভিং» → «ডাইভিং বোর্ড»
- `osm_fireplace` «ফায়ারপ্লেস» → «ফায়ারপ্লেসের দোকান»
- `osm_craft` «কারুশিল্পের দোকান» → «কারুশিল্পের উপকরণের দোকান»
- `osm_chemist` «কেমিস্টের দোকান» → «টয়লেট্রিজের দোকান»
- `osm_rigger` «রিগিং কর্মী» → «পালতোলা নৌকার দড়ির কারিগর»
- `osm_rc_car` «রিমোট-কন্ট্রোল গাড়ি» → «রিমোট-কন্ট্রোল গাড়ির ট্র্যাক»
- `osm_beauty` «সৌন্দর্য পণ্যের দোকান» → «বিউটি পার্লার»
- `osm_food` «খাবারের দোকান» → «খাদ্যসামগ্রীর দোকান»
- `osm_insulation` «নিরোধক» → «তাপ নিরোধক বসানোর কারিগর»
- `osm_airfield` «বিমানক্ষেত্র» → «সামরিক বিমানঘাঁটি»
- `osm_tea` «চায়ের দোকান» → «চা পাতার দোকান»
- `osm_transit` «ট্রানজিট রুট» → «ট্রাম বা মেট্রো লাইন»
- `osm_navigationaid` «নেভিগেশন সহায়ক» → «বিমানের দিকনির্দেশক»
- `osm_training_area` «প্রশিক্ষণ এলাকা» → «সামরিক প্রশিক্ষণ এলাকা»
- `osm_signal` «সিগন্যাল» → «রেল সিগন্যাল»
- `osm_energy` «জ্বালানি সংস্থা» → «বিদ্যুৎ উৎপাদন সরঞ্জামের দোকান»
- `osm_beach_resort` «সৈকত রিসোর্ট» → «সুবিধাযুক্ত স্নানের সৈকত»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `menu_manage_locale` «লোকেল» → «ভাষা ও অঞ্চল». Transliterates the computing term "locale", which the comment rules out and most users would not understand.
- `osm_nursing_home` «নার্সিং হোম» → «বয়স্ক পরিচর্যা কেন্দ্র». In Bengali «নার্সিং হোম» is a private hospital, not residential care for elderly or disabled people.
- `osm_art` «শিল্পসামগ্রীর দোকান» → «শিল্পকর্মের দোকান». «শিল্পসামগ্রী» sounds like art supplies or even industrial goods; the shop sells works of art.
- `osm_artwork_installation` «শিল্প স্থাপনা» → «ইনস্টলেশন শিল্পকর্ম». «শিল্প স্থাপনা» is heard as an industrial facility, since «শিল্প» also means industry.
- `osm_kissing_gate` «কিসিং গেট» → «একজন করে যাওয়ার গেট». Transliterates "kissing", which the comment says it has nothing to do with, and does not tell the listener what the gate is.
- `osm_horse_stile` «ঘোড়া পারাপারের স্থান» → «ঘোড়া ডিঙানোর নিচু বাধা». Says "place where horses cross", which the comment rules out; it is a low barrier to step over.
- `osm_pillory` «কাষ্ঠদণ্ড» → «প্রকাশ্য শাস্তির খুঁটি». «কাষ্ঠদণ্ড» is just a wooden rod and does not suggest a punishment device; the replacement needs a speaker to confirm it.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «নজরদারি» → «সিসিটিভি ক্যামেরা»
- `osm_handicraft` «হস্তশিল্পের দোকান» → «হস্তশিল্পের কারখানা»
- `osm_range` «শুটিং রেঞ্জ» → «সামরিক ফায়ারিং রেঞ্জ»
- `osm_apartment` «অ্যাপার্টমেন্ট» → «ছুটি কাটানোর ফ্ল্যাট»
- `osm_chalet` «শ্যালে» → «ছুটি কাটানোর কটেজ»
- `osm_covered_pavilion` «আচ্ছাদিত প্যাভিলিয়ন» → «ছাদঢাকা খোলা জায়গা»
- `osm_multi` «বহুমুখী ব্যবহার» → «বহুমুখী ক্রীড়াস্থল»
- `osm_turntable` «টার্নটেবিল» → «রেল টার্নটেবিল»
- `osm_forestry` «বন বিভাগ» → «বন বিভাগের কার্যালয়»
- `osm_climbing_adventure` «রোমাঞ্চকর আরোহণ» → «দড়িপথের অ্যাডভেঞ্চার পার্ক»
- `osm_educational_institution` «শিক্ষা প্রতিষ্ঠান» → «শিক্ষা সংস্থার কার্যালয়»
- `osm_free_flying` «মুক্ত উড্ডয়ন» → «প্যারাগ্লাইডিং স্থান»
- `osm_vacant` «খালি সম্পত্তি» → «খালি দোকানঘর»
- `osm_terminal` «টার্মিনাল» → «বিমানবন্দর টার্মিনাল»
- `osm_games` «গেমসের দোকান» → «বোর্ড গেমের দোকান»
- `osm_jeweller` «গয়নার দোকান» → «গয়না তৈরির দোকান»
- `osm_retail` «খুচরা দোকান» → «দোকানের ভবন»
- `osm_music` «সঙ্গীত সামগ্রীর দোকান» → «গানের সিডির দোকান»
- `osm_beacon` «সংকেত স্তম্ভ» → «জাহাজের সংকেত স্তম্ভ»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_block` «ব্লক» → «পথ আটকানোর ব্লক». «ব্লক» alone is usually a city or administrative block, which the comment rules out.
- `osm_hampshire_gate` «হ্যাম্পশায়ার গেট» → «তারের বেড়ার গেট».
- `osm_kent_carriage_gap` «কেন্ট ক্যারেজ গ্যাপ» → «ঘোড়ার গাড়ি যাওয়ার ফাঁক». The transliteration is not understandable; it is a gap between posts that lets horse-drawn carriages through.
- `osm_jersey_barrier` «জার্সি ব্যারিয়ার» → «রাস্তার ভারী ব্যারিয়ার». «জার্সি» is heard as a sports shirt, which the comment rules out.
- `osm_sally_port` «স্যালি পোর্ট» → «সুরক্ষিত প্রবেশদ্বার». The transliteration sounds like a port named Sally; it is a secure entrance.
- `directions_crossing_waterway` «%1$s-এর উপর দিয়ে যাচ্ছে» → «%1$s-এর উপর দিয়ে যাচ্ছেন». «যাচ্ছে» says something else is passing over; the traveller is «যাচ্ছেন», like «এগোচ্ছেন» and «থেমে আছেন» in other callouts.
- `directions_crossing_railway_generic` «রেলপথের উপর দিয়ে যাচ্ছে» → «রেলপথের উপর দিয়ে যাচ্ছেন». «যাচ্ছে» says something else, such as a train, is passing over the railway; the traveller needs «যাচ্ছেন».
- `directions_going_under_railway` «%1$s-এর নিচ দিয়ে যাচ্ছে» → «%1$s-এর নিচ দিয়ে যাচ্ছেন». «যাচ্ছে» says something else is passing under; the traveller needs «যাচ্ছেন».
- `directions_going_under_railway_generic` «রেলপথের নিচ দিয়ে যাচ্ছে» → «রেলপথের নিচ দিয়ে যাচ্ছেন». «যাচ্ছে» says something else is passing under the railway; the traveller needs «যাচ্ছেন».
- `osm_cattle_grid` «গবাদি পশু বাধা» → «গবাদি পশু আটকানোর গ্রিড». "Livestock obstacle" does not tell a walker that there is a grid of bars in the ground.
- `osm_sump_buster` «সাম্প বাস্টার» → «গাড়ি আটকানোর উঁচু ব্লক». The transliteration is not understandable; it is a raised block that stops ordinary cars.
- `osm_swing_gate` «সুইং গেট» → «পাশে ঘোরা ব্যারিয়ার».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «সর্বজনীন স্থাপনা» → «সরকারি ভবন»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «পারমাণবিক বিস্ফোরণস্থল» → «পারমাণবিক পরীক্ষাস্থল»
- `osm_apartments` «অ্যাপার্টমেন্ট» → «অ্যাপার্টমেন্ট ভবন»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_shelter` «আশ্রয়স্থল» → «ছাউনি»
- `osm_assembly_point` «সমাবেশ স্থল» → «জরুরি সমাবেশ স্থল»
- `osm_fire_flapper` «ফায়ার ফ্ল্যাপার» → «আগুন নেভানোর ঝাড়ু»
- `osm_mast` «মাস্ট» → «উঁচু খুঁটি»
- `osm_pylon` «পাইলন» → «বিদ্যুতের টাওয়ার»
- `osm_wayside_shrine` «পথপার্শ্বের মন্দির» → «পথপার্শ্বের ছোট উপাসনাস্থল»
- `osm_waste_disposal` «বর্জ্য নিষ্কাশন» → «আবর্জনা ফেলার স্থান»
- `osm_garden_centre` «বাগান কেন্দ্র» → «বাগান সামগ্রীর দোকান»
- `osm_deli` «ডেলি দোকান» → «তৈরি খাবারের দোকান»
- `osm_cabin` «কেবিন» → «কাঠের ছোট ঘর»
- `osm_garages` «গ্যারেজ» → «গাড়ি রাখার সারিবদ্ধ গ্যারেজ»
- `osm_garage` «গ্যারেজ» → «গাড়ি রাখার গ্যারেজ»
- `osm_shoemaker` «জুতা প্রস্তুতকারক» → «জুতা তৈরি ও মেরামতের দোকান»
- `osm_kitchen` «রান্নাঘরের সরঞ্জামের দোকান» → «মডুলার কিচেনের দোকান»
- `osm_bunker_silo` «বাংকার সাইলো» → «পশুখাদ্যের খোলা সাইলো»
- `osm_frame` «ফ্রেমের দোকান» → «ছবি বাঁধাইয়ের দোকান»
- `osm_seafood` «সামুদ্রিক খাবারের দোকান» → «মাছের দোকান»
- `osm_dressmaker` «পোশাক প্রস্তুতকারক» → «মহিলাদের পোশাকের দর্জি»
- `osm_scaffolder` «স্ক্যাফোল্ডার» → «ভারা বাঁধার মিস্ত্রি»
- `osm_roundhouse` «রাউন্ডহাউস» → «রেল ইঞ্জিনের গোলাকার শেড»
- `osm_wreck` «ভগ্নাবশেষ» → «জাহাজের ধ্বংসাবশেষ»
- `osm_services` «সার্ভিস এলাকা» → «হাইওয়ের বিশ্রাম এলাকা»
- `osm_digester` «পয়ঃডাইজেস্টার» → «বায়োগ্যাস ট্যাংক»
- `osm_water_point` «পানির কল» → «জল ভরার স্থান»
- `osm_watermill` «জলকল» → «জলচালিত মিল»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `confect_name_to_dead_end` (and 1 like it): «শেষ প্রান্ত পর্যন্ত %1$s» → «%1$s, কানাগলি». Heard as: 'Road as far as the far end': the end of what is not said, and nothing says there is no way through.
- `directions_name_is_currently` (and 1 like it): «%1$s এখন %2$s।» → «%1$s-এর বর্তমান দূরত্ব %2$s।». Heard as: 'Milngavie Library is now 1.2 kilometres', as if that were its size.
- `directions_away_from_settlement`: «%1$s থেকে দূরে, %2$s আপনার পেছনে» → «%1$s থেকে দূরে, সেটি আপনার %2$s পেছনে». Heard as: 'A journey far from Cumbernauld, 1.3 kilometres behind you': both far away and close, and it is not clear what is behind.
- `directions_traveling_n` (and 15 like it): «উত্তর দিকে যাত্রা» → «উত্তর দিকে যাচ্ছেন». Heard as: 'A journey, or setting off, north along the M80': a title or a departure notice, not what you are doing now.
- `directions_entering_tunnel` (and 3 like it): «একটি সুড়ঙ্গে ঢোকা হচ্ছে» → «একটি সুড়ঙ্গে ঢুকছেন». Heard as: 'A tunnel is being entered', by whom is not said.
- `directions_on_road_and_settlement` (and 1 like it): «%1$s-এ এবং %2$s-এর নিকটে» → «%1$s ধরে, %2$s-এর কাছে». Heard as: 'On the road e and near Orchardhill': a loose syllable and a stumble; «ট্রামলাইন-এ» puts you on the tram tracks.
- `directions_at_junction_inline` (and 2 like it): «%1$s-এ» → «%1$s-এর কাছ দিয়ে». Heard as: 'A journey north-east along the M80 to (or at) junction 5'; 'a journey to (or near) Cumbernauld'.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_on_road_at_junction`: «%1$s-এ, %2$s-তে» → «%1$s-এ, %2$s-এর কাছে». Heard as: 'On the M8, at junction 17': fine with a bare number, wrong with a name.
- `directions_junction_with_ref` (and 1 like it): «জংশন %1$s» → «%1$s নম্বর ইন্টারচেঞ্জ». Heard as: 'Near junction 5', suggesting a railway junction.
- `street_description_intersection`: «%1$s-এর মোড়ের কাছে» → «মোড়ের কাছে: %1$s». Heard as: 'Main Street, near the junction with Station Road': as if you are on Main Street.
- `street_description_since`: «%1$s-এ, %3$s থেকে %2$s» → «%1$s-এ, %3$s পেরিয়ে %2$s». Heard as: 'On the M80, 630 metres from Cumbernauld Community Park': before or after it is not said.
- `confect_name_via`: «%2$s হয়ে %1$s» → «%2$s দিয়ে যাওয়া %1$s». Heard as: 'Via stairs path': stairs that have turned into a path, or a path reached by stairs.
- `directions_approaching_name` (and 1 like it): «%1$s এগিয়ে আসছে» → «%1$s-এর কাছাকাছি পৌঁছাচ্ছেন». Heard as: 'Thornliebank is coming forward, towards you'.
- `confect_name_joins`: «%2$s এবং %3$s সংযুক্তকারী %1$s» → «%2$s এবং %3$s সংযোগকারী %1$s». Heard as: 'A road connecting a parking lot and Station Road', in odd Bengali.
- `osm_recycling_bin`: «পুনর্ব্যবহার বিন» → «রিসাইক্লিং বিন». Heard as: 'A reuse bin'.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. The ending is joined to any word written in Bengali: «পথে», «রাস্তার কাছে», «কাম্বারনল্ডের দিকে». Latin names keep the hyphen. An AI choice, `unconfirmed`.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `directions_away_from_settlement` «%1$s থেকে দূরে» → «%1$s ছেড়ে যাচ্ছেন» ("far from" is not "moving away from"); `directions_towards_settlement` → «%2$s দূরের {bn:%1$s-এর} দিকে», so that the distance belongs to the town. AI, `unconfirmed`.
