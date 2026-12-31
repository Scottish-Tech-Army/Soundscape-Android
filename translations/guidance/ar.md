# Arabic (ar) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | 2nd person masculine verbs («اختر», «انقر»), `unconfirmed`; adjectives said of the user are avoided since 2026-12-31 |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Arabic.** It has been AI-only since
2026-08-22. The verbal-noun hints («كتم صوت المنارة الصوتية») compose with
«انقر نقرًا مزدوجًا لـ %1$s». The authored Siri phrases (`ar.lproj`) match the
help text. Questions: `docs/translation-questions/questions-ar.md` (Q1…Q13).

## Glossary

| English | Arabic | Status | Note |
|---|---|---|---|
| Callout | النداء الصوتي | `unconfirmed` | 71. «نداء» is also "a call" or "an appeal". See Q1 |
| Audio Beacon | المنارة الصوتية | `unconfirmed` | «منارة» = lighthouse, a visual image (C12) |
| Marker | علامة | `unconfirmed` | |
| Waypoint | نقطة المسار | `unconfirmed` | |
| Landmarks | المعالم | `unconfirmed` | |
| Intersection | تقاطع | `unconfirmed` | |
| Sleep / Snooze | نوم ; غافٍ | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | مفصّل / مبسّط / أساسي / صامت | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was مفصّل / متوازن / هادئ / صامت |
| dead end | طريق مسدود | `unconfirmed` | |

## Rules

### AR-R1 — Masculine by default (`unconfirmed`)

«أنت جاهز!» and other second-person forms are masculine. Arabic apps usually
accept this, but it's worth asking, and C15 suggests an impersonal
«كل شيء جاهز!».

### AR-C1 — Siri phrases are Arabic and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

Nothing yet.

## Open questions

1. Callout «النداء الصوتي»: natural? Or «التنبيه الصوتي» / «الإعلان الصوتي»?
2. Beacon «المنارة الصوتية»: odd for a sound?
3. «كل شيء جاهز!» replaced «أنت جاهز!» on 2026-12-31. Natural? Are the masculine verbs elsewhere accepted? (AR-R1)
4. Snooze «غافٍ»: clear?
5. Siri phrases «Soundscape المحيط / المسار / المنارة / أوقف المنارة…»: natural?
6. **The four detail levels** (مفصّل / مبسّط / أساسي / صامت), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
7. Northbound stop «للمتجهين نحو الشمال» (changed 2026-12-30 from «باتجاه الشمال», heard as the stop lying to the north): understood as the direction the buses go?
8. `directions_junction_with_ref` «مفرق 5»: «مفرق» is Levantine; «مخرج» or «تقاطع» for a numbered motorway junction? «تقاطع» is the street intersection word.
9. Exactly two: «2 متر» is read «اثنان متر» where Arabic says «متران» (also km, feet, miles). Acceptable by ear?
10. `osm_milestone` «علامة مسافة» can be taken for one of the user's markers («علامة. <name>», C5). Another name?
11. `beacon_action_callout_beacon` «نداء المنارة»: heard as the beacon's call, not "tell me about the beacon". Siri offers this name, so a change goes through the Siri script.
12. `osm_bus_stop` «محطة حافلات» or «موقف حافلات» for a stop in the street?
13. Anything else.

## Provenance

**2026-08-22 → 2026-09-24 — AI passes only.** **2026-09-24 — corpus sweep.**
Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_terminal` → «مبنى الركاب» (it had been «محطة», same as station). Uploaded live.

**2026-09-29 — Stale beacon FAQ fixed (C16).** `faq_how_to_use_beacon_answer` had been translated from an older English. Three passages were replaced to match the current source:
- the sailboat-tacking sentence, now "you may still need to make navigation choices along the way to work around obstacles";
- "turn the phone slowly", now "slowly turn in a circle";
- "the lighthouse metaphor … has natural implications", now "This design has a few natural results".

The extra *…* pair around the "tacks" word went with the sentence. The rest of the text was left unchanged. The new wording is `unconfirmed`. Found by a cross-language check after the bg/hr reviews. Uploaded and verified live.

**2026-09-29 — Full review of all 1586 units.** 7 fixes uploaded. The entrance templates had English word order («%2$s %1$s», «%2$s %1$s من %3$s»). Help text now uses the real labels «حفظ كعلامة», «النقل العام» and «قائمة الصوت». The verbal-noun hints were all correct. Uploaded with `--skip-validate` and re-fetched: all matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 39 flagged, 33 applied in `aa41154b3`. Findings: `translations/review/2026-09-30-all-languages/ar-findings.json`.
Most serious fixed:
- `street_description_since`: «منذ» is temporal only ('since [a time]');
- `directions_on_road_and_settlement_since`: Same as street_description_since: «منذ» is temporal, not spatial;
- `confect_name_joins`: %1$s is an indefinite way type («ممر», «طريق خدمة»), and Arabic uses no relative pronoun after an indefinite noun: «ممر الذي يصل…» is ungrammatical;
Also changed the same day:
- `ecf310fc7`: `relative_clock_direction` changed so it no longer sounds like a time of day (C20).
- `cc4943378`: help, FAQ and tutorial now give the mirrored right-to-left button positions (Sleep top-left, My Location right-most), `_common.md` C23.
- `f4fd7a092`: `relative_degrees_direction` is a plural now, and this language's forms differ by angle (C25).

**2026-11-27 — full review, no speaker involved.** All 1697 units read by `/translation-review`; 21 flagged, 19 applied. Most serious: `directions_generic_train`/`_tram` named the vehicle where the note asks for the line («خط السكة الحديدية», «خط الترام»); the six compound `relative_left_right_direction_*` labels were bare prepositions («أمام», «خلف يسار») and now read «أمامك», «خلفك إلى اليسار»…; `osm_boules` «لعبة البول» was heard as "urine"; `osm_platform` «رصيف» sounded like the pavement and is now «رصيف المحطة»; the shared-marker message had lost the quotes round the name. Left for a speaker: `osm_crossing` «ممر مشاة» sounds like walking path «ممر للمشي» (help text already says «معبر مشاة»; `osm_unmanaged_crossing` would move with it), and `help_config_voices_content_ios` needs Apple's real Arabic iOS labels (probably «تسهيلات الاستخدام», «محسّن»).

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 17 flagged, 16 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_track` «مضمار» → «طريق ترابي». The app speaks it for unnamed farm and forest tracks (`highway=track`), and the old word was a racing or running track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day.
- `osm_mineshaft` «عمود منجم» was a pillar → «بئر منجم»; `osm_lock_gate` «بوابة قفل مائي» was a padlock → «بوابة هويس»; `osm_shrine` «ضريح» is a mausoleum → «مزار», like the wayside shrine.
- `settings_head_tracking_description_android` «يُدير الصوت» read as "manages the sound" → «يدور الصوت»: the sound turns with the head.
- `osm_music` said "musical instrument shop", which is another string → «محل موسيقى».

Also changed: `osm_tax` «مكتب استشارات ضريبية» (an adviser, not the authority), `osm_bus_station` «محطة حافلات رئيسية» (was the same as bus stop), `osm_reservoir` «بحيرة خزان» (was the same as water tank). Sports now match their pitch strings: rugby «الرجبي», motocross «حلبة موتوكروس», field hockey «هوكي الميدان», padel «البادل», karting «كارتينغ», bowling «البولينغ» (`osm_9pin`).

(`directions_ahead_road` and its eight `_heading_*` strings were left for a speaker here. They became «أمامك %1$s» on 2026-12-29, after a blind review.) Left for a speaker: `osm_crossing` and `help_config_voices_content_ios` are still open, both described under 2026-11-27.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_realtor` «وكيل عقاري» → «وكيل عقارات»
- `osm_clothing_store` «متجر ملابس» → «محل ملابس»
- `osm_pitch_running` «مضمار الجري» → «مضمار جري»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «نقطة وصول» → «نقطة وصول للطوارئ»
- `osm_sun_protection` «متجر وقاية من الشمس» → «ورشة مظلات وستائر»
- `osm_coffee` «مقهى» → «متجر قهوة»
- `osm_diving` «موقع الغوص» → «منصة غطس»
- `osm_fireplace` «موقد» → «متجر مواقد»
- `osm_craft` «متجر مشغولات يدوية» → «متجر مستلزمات الحرف اليدوية»
- `osm_chemist` «صيدلية» → «متجر أدوات النظافة الشخصية»
- `osm_rigger` «فني تجهيز الحبال» → «فني حبال وأشرعة القوارب»
- `osm_rc_car` «سيارة تحكم عن بعد» → «حلبة سيارات تحكم عن بعد»
- `osm_beauty` «متجر تجميل» → «صالون تجميل»
- `osm_food` «منفذ طعام» → «متجر مواد غذائية»
- `osm_airfield` «مهبط طائرات» → «مطار عسكري»
- `osm_transit` «خط نقل عام» → «خط ترام أو مترو»
- `osm_navigationaid` «وسيلة ملاحية» → «جهاز ملاحة جوية»
- `osm_training_area` «منطقة تدريب» → «منطقة تدريب عسكري»
- `osm_signal` «إشارة» → «إشارة سكة حديد»
- `osm_energy` «شركة طاقة» → «متجر معدات الطاقة»
- `osm_beach_resort` «منتجع شاطئي» → «شاطئ مجهز بالخدمات»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_cattle_grid` «شبكة عبور الماشية» → «شبكة أرضية لمنع الماشية». Says a grid for livestock to cross, the opposite of a grid that cattle can't cross.
- `osm_barn` «حظيرة مزرعة» → «مخزن مزرعة». «حظيرة» is a pen for livestock; this building stores crops, hay or machinery.
- `osm_public_bath` «حمام عام» → «حمام عام للاستحمام». «حمام عام» is the everyday phrase for a public toilet, so a listener would expect a toilet.
- `osm_bunker_silo` «صومعة تخزين» → «مخزن أعلاف». «صومعة» is a tower silo, which the comment rules out; this is an open, walled store for silage.
- `osm_sally_port` «بوابة سرية» → «مدخل محصّن». Says a secret gate; it is a secure, controlled entrance.
- `osm_horse_stile` «ممر عبور الخيول» → «حاجز منخفض تعبره الخيول». Sounds like a horse crossing on a road, which the comment rules out, and doesn't warn of the low barrier.
- `osm_shelter` «مأوى» → «مظلة». «مأوى» is a home for homeless people or animals, which the comment rules out; «مظلة» is the everyday word for a bus or rain shelter.
- `osm_highway_ramp` «منحدر طريق سريع» → «وصلة طريق سريع». «منحدر» is a slope, which the comment rules out; this is a slip road (string not currently used).

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «مراقبة» → «كاميرا مراقبة»
- `osm_handicraft` «متجر حرف يدوية» → «ورشة حرف يدوية»
- `osm_range` «ميدان رماية» → «ميدان رماية عسكري»
- `osm_apartment` «شقة» → «شقة سياحية»
- `osm_covered_pavilion` «جناح مغطى» → «مظلة كبيرة»
- `osm_multi` «متعدد الاستخدامات» → «ملعب متعدد الاستخدامات»
- `osm_turntable` «منصة دوارة» → «منصة تدوير القاطرات»
- `osm_climbing_adventure` «مغامرات التسلق» → «متنزه مغامرات بالحبال»
- `osm_educational_institution` «مؤسسة تعليمية» → «مكتب مؤسسة تعليمية»
- `osm_free_flying` «طيران حر» → «موقع الطيران الشراعي»
- `osm_vacant` «عقار شاغر» → «محل شاغر»
- `osm_terminal` «مبنى الركاب» → «مبنى ركاب المطار»
- `osm_games` «محل ألعاب» → «محل ألعاب الطاولة»
- `osm_jeweller` «محل مجوهرات» → «ورشة مجوهرات»
- `osm_retail` «متجر تجزئة» → «مبنى متاجر»
- `osm_music` «محل موسيقى» → «محل أسطوانات موسيقية»
- `osm_art` «محل فنون» → «محل أعمال فنية»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_block` «كتلة» → «كتلة خرسانية». «كتلة» alone is just a mass or bloc, so it isn't recognised as a concrete block in the way.
- `osm_hampshire_gate` «بوابة هامبشير» → «بوابة أسلاك».
- `osm_kent_carriage_gap` «فجوة كنت للعربات» → «أعمدة لمنع مرور السيارات». «كنت» is read as the Arabic word for “I was”, so the phrase makes no sense; it is a row of posts that stops cars.
- `osm_swing_gate` «بوابة متأرجحة» → «حاجز يُفتح جانبيًا».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «منشأة صناعية» → «مصنع»
- `osm_public` «مرفق عام» → «مبنى عام»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «موقع تفجير نووي» → «موقع تجارب نووية»
- `osm_apartments` «شقق سكنية» → «عمارة سكنية»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_hunting` «متجر معدات صيد» → «متجر معدات الصيد البري»
- `osm_hunting_stand` «منصة صيد» → «منصة صيد بري»
- `osm_bowls` «البولز» → «البولينج على العشب»
- `osm_wreck` «حطام» → «حطام سفينة»
- `osm_geyser` «غيزر» → «نبع ساخن فوّار»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_facing_n` (and 15 like it): «مواجهة الشمال» → «وجهك نحو الشمال». Heard as: Confrontation with the West.
- `confect_name_to_no_access_gate_via`: «%1$s إلى بوابة ممنوع المرور منها عبر %2$s» → «%1$s عبر %2$s إلى بوابة ممنوع المرور منها». Heard as: A path to a gate where passing through by stairs is forbidden.
- `callouts_nothing_to_call_out_now`: «لا يوجد ما يمكن نداؤه الآن» → «لا يوجد ما يمكن الإعلان عنه الآن». Heard as: There is nobody or nothing to summon or call right now.
- `directions_ahead_road` (and 8 like it): «للأمام %1$s» → «أمامك %1$s». Heard as: Forward to Gavin's Mill Road; you go (or it goes) west.
- `osm_entrance_with_destination` (and 1 like it): «%2$s %1$s» → «%2$s إلى %1$s». Heard as: An entrance that is itself called Douglas House.

Left for a speaker, or for code:
- `osm_shelter` «مظلة» was heard as "umbrella" by two blind readings, and became «مظلة انتظار» on 2026-12-30. Does that fit a mountain or picnic shelter too, or is «سقيفة» better?

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_to_dead_end` (and 1 like it): «%1$s إلى طريق مسدود» → «%1$s بنهاية مسدودة». Heard as: A road leading to another road that is blocked; with a road name, being sent to a closed road.
- `street_description_relative_after` (and 1 like it): «على %1$s بعد %2$s مباشرة» → «على %1$s، مباشرةً بعد %2$s». Heard as: After a path that goes directly to New pathway.
- `stationary_on_way`: «غير متحرك على %1$s» → «أنت متوقف على %1$s». Heard as: Something immobile on Main Street.
- `directions_name_is_currently_street_address`: «%1$s حاليًا على بعد %2$s. عنوان الشارع هو %3$s.» → «%1$s حاليًا على بعد %2$s. العنوان هو %3$s.». Heard as: The street's address is 12 Main Street.
- `osm_clock`: «ساعة» → «ساعة عامة». Heard as: An hour.
- `osm_sports_field`: «ميدان رياضي» → «ملعب رياضي». Heard as: A sports square.
- `osm_crossing` (and 1 like it): «ممر مشاة» → «معبر مشاة». Heard as: A pedestrian crossing, or a pedestrian passage.
- `osm_car_wash` (and 1 like it): «غسيل سيارات» → «مغسلة سيارات». Heard as: Washing cars, the activity; and «مغسلة» as a laundry or a car wash.

**2026-12-30 — full review and blind callout review, no speaker involved.** All 1719 units read by `/translation-review` and 334 callouts by `/callout-review`; 53 and 18 findings, and the 53 strings of the high and medium ones applied. All word choices are AI, `unconfirmed`. The low findings were left.
- `directions_away_from_settlement`: «بعيدًا عن %1$s، على بعد %2$s خلفك» → «مبتعدًا عن %1$s، وهي خلفك على بعد %2$s». Heard as: far from Cumbernauld, then something unnamed 1.3 km behind you.
- The 32 `directions_heading_*`, `directions_traveling_*`, `directions_along_heading_*` and `directions_along_traveling_*` strings: «السير نحو الشمال» → «أنت تسير نحو الشمال», «التوجه نحو الشمال» → «أنت متجه نحو الشمال», and «على طول %1$s» → «على %1$s». Heard as: an instruction, "walk north", "head north-east along the M80". They now match the facing and ahead strings of 2026-12-29.
- The eight `directions_cardinal_*_bound` strings: «باتجاه الشمال» → «للمتجهين نحو الشمال». Heard as: the stop lies to the north. Ask a speaker whether this is how a northbound stop is described.
- "Close to": `directions_on_road_and_settlement` and `_since` «وقريبًا من» → «، بالقرب من»; `directions_near_road_and_settlement` → «بالقرب من %1$s، وعلى مقربة من %2$s»; `directions_close_to_settlement_inline` likewise. «قريبًا» alone is first heard as "soon".
- `distance_format_km`: «كم» → «كيلومتر» in the forms `distance_format_km_a11y` already had. «كم» is spelled like "how many". Not yet heard on a device.
- `confect_name_joins`, `street_description_between`: a space after «و», which was glued onto Latin-script names («وStation Road»).
- `help_text_automatic_callouts_vehicle`, `faq_callouts_stopping_in_vehicle_answer`: «المواقف والمحطات» → «محطات الحافلات والقطارات». «المواقف» is first heard as car parks.
- `osm_water` «مياه» → «مسطح مائي» (a body of water, not the substance). `osm_beacon` «منارة ملاحية» → «إشارة ملاحية للسفن»: «منارة» is the audio beacon's word. `osm_shelter` «مظلة» → «مظلة انتظار».

Then, the same day: `number_decimal_separator` «٫» → «.». «٫» belongs with Arabic-Indic digits, and the app prints Western ones («1.2 كيلومتر»). `talkback_double_tap_template` «انقر نقرًا مزدوجًا لـ %1$s» → «انقر نقرًا مزدوجًا ل%1$s»: the preposition stood alone before the hint, and now joins it («لكتم صوت…»). A hint must therefore be an indefinite verbal noun and never begin with «ال», which would need «لل…». Seven did, and were reworded: `preview_go_hint` «بدء التحرك…», the four `markers_sort_action_*` «ترتيب القائمة حسب…», `settings_keep_value` «إبقاء هذا الخيار», `settings_use_value` «استخدام هذا الخيار».

Left out: `osm_bus_stop` «محطة حافلات» against «موقف حافلات», and Apple's Arabic menu names in `help_config_voices_content_ios`.

**2026-12-31 — heard on phones.** The exact callout text was synthesised by the phone's speech engine and transcribed by a speech recogniser; no speaker listened. Google's engine reads «1٫6» and «1.6» identically («واحد فاصل ستة»); eSpeak dropped «٫» («واحد ستة») and reads «1.6» correctly. On Google's engine the old template «لـ %1$s» was heard as the letter name «لام» before the hint, and the new one as «لكتم صوت المنارة».

**2026-12-31 — low findings of the 2026-12-30 review applied, no speaker involved.** All AI choices, `unconfirmed`. 28 strings.
- Adjectives said of the user removed (AR-R1, C15): `first_launch_prompt_title` and `_message` «كل شيء جاهز», `settings_reset_dialog_title` «تأكيد إعادة التعيين», «تمشي» for «تكون ماشيًا» (two strings), `tour_create_marker_done` «عندما تنتهي», `tour_stop_beacon` «عندما تريد». The verbs are still masculine (Q3).
- `relative_left_right_direction_left` / `_right` «على يسارك» / «على يمينك», as the other six address the listener; `relative_degrees_direction` «بزاوية %1$s درجة» (was «عند», heard as a temperature).
- `last_entry_in_list` « و %1$s»: the space keeps «و» off a Latin-script name. `directions_transit_stop_with_landmark` «%1$s، قرب %2$s».
- `first_launch_callouts_example_3` / `_4` match the real callout («الشارع الرئيسي، يتجه يسارًا»); `offline_maps_storage` needs no agreement with the storage name; `terms_of_use_message` and `first_launch_permissions_location_always` quote marks; `faq_why_does_beacon_disappear_answer`; `tour_welcome` «خيار إلغاء…»; tanween in `action_no_such_route`.
- Map names: `osm_bowls` / `osm_pitch_bowls` «البولينغ», `osm_boules` «البيتانك», `osm_rugby_league` «دوري الرجبي», `osm_watchmaker` «ورشة ساعاتي», `osm_massage` «مركز تدليك», `osm_money_transfer` «مكتب تحويل أموال», `osm_stand_builder` «شركة تجهيز أجنحة المعارض».

Not asked and not changed: `menu_main_menu` shares «القائمة الرئيسية» with the app's main menu, and the compass abbreviations on the beacon card are Latin letters.
