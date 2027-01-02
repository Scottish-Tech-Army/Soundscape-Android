# Urdu (ur) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «آپ» («آپ تیار ہیں!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Urdu.** It has been AI-only since
2026-08-21. Structurally sound: «%1$s کے لیے دو بار تھپتھپائیں» with «-نے»
infinitive hints composes correctly, and `confect_name_to` «%1$s %2$s تک»
is acceptable under C10. The main open item is a split term. Questions:
`docs/translation-questions/questions-ur.md` (Q1…Q9).

## Glossary

| English | Urdu | Status | Note |
|---|---|---|---|
| Callout | کالآؤٹ (69) / اعلان (15) | `unconfirmed` | **Split corpus** (C12). See UR-T1 |
| Audio Beacon | آڈیو بیکن | `unconfirmed` | Loanword |
| Marker | مارکر | `unconfirmed` | |
| Waypoint | ویپوائنٹ | `unconfirmed` | Loanword |
| Landmarks | نشانات | `unconfirmed` | |
| Intersection | چوراہا | `unconfirmed` | |
| Sleep / Snooze | نیند / اسنوز | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | تفصیلی / سادہ / ضروری / خاموش | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was تفصیلی / متوازن / مختصر / خاموش |
| dead end | بند گلی | `unconfirmed` | |

## Rules

### UR-T1 — Pick one word for Callout (`unconfirmed`)

«کالآؤٹ» vs «اعلان». Sweep the loser, including verb forms (C3).

### UR-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

### UR-B1 — Hint form (`agreed`, fixed 2026-09-29)

Hints are oblique infinitives («…کرنے», «سننے») to fit «%1$s کے لیے دو بار تھپتھپائیں»; never imperatives («…کریں», «سنیں»). Check any new hint.

## Rejected

Nothing yet.

## Open questions

1. Callout: «کالآؤٹ» or «اعلان»? (UR-T1)
2. Beacon and waypoint are loanwords («آڈیو بیکن», «ویپوائنٹ»). Understood?
3. Sleep/Snooze «نیند» / «اسنوز»: natural?
4. Dead end «بند گلی»: right?
5. Is «آپ» right?
6. **The four detail levels** (تفصیلی / سادہ / ضروری / خاموش), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
7. **"Ahead" + road name** (`directions_ahead_road`, C24): «%1$s آگے» since 2026-09-30, name first like «%1$s کے قریب» (AI choice; was «آگے %1$s»). Natural by ear?
8. **Path** (`osm_path` «راستہ» reads as "way / the way to somewhere", not a footpath (it is also the %1$s of «%1$s %2$s تک»). Proposed «پگڈنڈی», which may sound rural; «پیدل راستہ» is taken by `osm_walking_path`. Which word?)
9. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-29 — Full review of all 1586 units.** 24 fixes uploaded. 15 hints had drifted to imperatives («…کریں», «سنیں») and now use the oblique infinitive («…کرنے», «سننے») required by «%1$s کے لیے دو بار تھپتھپائیں» (UR-B1). Help text now uses the real labels «بطور مارکر محفوظ کریں», «پبلک ٹرانزٹ» and «میرے اردگرد». Uploaded with `--skip-validate` and re-fetched: all matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 44 flagged, 39 applied in `817db10b0`. Findings: `translations/review/2026-09-30-all-languages/ur-findings.json`.
Most serious fixed:
- `osm_clockmaker`: English translator note '(to distinguish from Watchmaker Shop)' leaked into the translation and is read aloud as part of the POI callout
- `first_launch_welcome_description`: «مقامی آڈیو» means 'local audio';
- `faq_how_to_use_beacon_answer`: *ring* rendered «رنگ», which in Urdu means 'colour' (a TTS voice reads it as rang);
Also changed the same day:
- `cc4943378`: help, FAQ and tutorial now give the mirrored right-to-left button positions (Sleep top-left, My Location right-most), `_common.md` C23.

**2026-10-01 — home-button names.** `tour_my_location` said «میری لوکیشن»; the button says «میرا مقام» (C27).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «ریلوے لائن» / «ٹرام لائن», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 22 flagged, all applied in `9de80ae8a`. The three full-screen map buttons are spoken as labels, so they lost the «…نے» hint form; `settings_keep_value` / `settings_use_value` gained it (UR-B1). Also «اپنی سفر» → «اپنے سفر», a visual «دکھائے گی» in a spoken reply, garbled quotes around the iOS button, «سیدھا» for "flat", «میرے اردگرد» (C27), and mistranslated OSM types (drinking fountain, lift gate, cliff, shrine, «کُشتی» and others). Sheet Q6 now quotes the real detail-levels text.

**2026-12-28 — `osm_track` stays «ٹریک» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «کچا راستہ» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 58 flagged, 57 applied. All word choices are AI, `unconfirmed`. Most serious:
- `sleep_wake_up_now` / `sleep_wake_on_leave` «جاگیں» told the user to wake up → «جگائیں» (wake Soundscape), also where the help quotes them.
- `menu_rate` «درجہ بندی کریں» is "classify" → «ریٹنگ دیں»; accessibility «رسائی» is just "access" → «ایکسیسبیلٹی».
- `confect_name_joins` had a masculine verb, wrong for «سڑک» → «%1$s، %2$s اور %3$s کے درمیان», which agrees with nothing (C15). The `confect_name_*_via` strings ran two names together → «… تک، بذریعہ …».
- `directions_transit_stop_with_landmark` «برائے» ("intended for", "for the sake of") → «کے قریب»: the second name is a landmark near the stop.
- `osm_architect` «معمار» is a bricklayer → «آرکیٹیکٹ»; `osm_geyser` «گیزر» is a water heater → «ابلتا ہوا گرم چشمہ»; `osm_spring` «چشمہ» is also a pair of glasses → «قدرتی چشمہ»; `osm_mast` «مستول» is a ship's mast → «انٹینا ٹاور»; `osm_tax` read as the tax authority → «ٹیکس مشاورت کا دفتر».
- The quotation marks round the Siri phrases in the two assistant help strings were the wrong way round → “…”, as in the other strings.

Words made consistent: the app's Settings «ترتیبات» (the phone's stay «سیٹنگز»), main menu «مرکزی مینو», voice command «صوتی کمانڈ», location «مقام», accuracy «درستی», «اردگرد» as one word. Split from words they shared: `osm_wine` «وائن», `osm_games` «گیمز». Also changed: `osm_milestone` «سنگِ میل», `osm_vacant` «خالی جائیداد», `directions_on_road_and_settlement_since`, and sports, petrol and motorcycle spellings that differed for the same English.

Left for a speaker:
- `preview_title` «مقام کی نقالی» is "mimicry of a location", and a noun on a button. Is it understood as trying out a place?

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «رسائی پوائنٹ» → «ہنگامی مقام کا نشان»
- `osm_sun_protection` «دھوپ سے تحفظ کی دکان» → «سائبان اور بلائنڈز کی دکان»
- `osm_coffee` «کافی شاپ» → «کافی بینز کی دکان»
- `osm_diving` «غوطہ خوری» → «پانی میں چھلانگ لگانے کی جگہ»
- `osm_fireplace` «آتش دان» → «آتش دان کی دکان»
- `osm_craft` «دستکاری کی دکان» → «دستکاری کے سامان کی دکان»
- `osm_chemist` «کیمسٹ کی دکان» → «ذاتی نگہداشت کے سامان کی دکان»
- `osm_rigger` «سازوسامان نصب کرنے والا» → «بادبانی کشتیوں کی رسیاں لگانے والا»
- `osm_rc_car` «ریموٹ کنٹرول کار» → «ریموٹ کنٹرول کاروں کا ٹریک»
- `osm_beauty` «بیوٹی شاپ» → «بیوٹی پارلر»
- `osm_insulation` «موصلیت کار» → «عمارتوں کی انسولیشن کرنے والا»
- `osm_airfield` «ہوائی میدان» → «فوجی ہوائی اڈہ»
- `osm_tea` «چائے کی دکان» → «چائے کی پتی کی دکان»
- `osm_transit` «ٹرانزٹ روٹ» → «ٹرام یا میٹرو لائن»
- `osm_navigationaid` «بحری رہنمائی کا آلہ» → «ہوائی جہازوں کی رہنمائی کا آلہ»
- `osm_training_area` «تربیتی علاقہ» → «فوجی تربیتی علاقہ»
- `osm_signal` «سگنل» → «ریلوے سگنل»
- `osm_energy` «توانائی کمپنی» → «سولر اور توانائی کے سامان کی دکان»
- `osm_beach_resort` «ساحلی ریزورٹ» → «سہولیات والا ساحل»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_covered_pavilion` «چھت دار پویلین» → «ستونوں والی چھت». پویلین is a sports pavilion (cricket) in Urdu, which the comment rules out; this is an open-sided roof on posts.
- `osm_block` «بلاک» → «رکاوٹی بلاک». بلاک alone is a city or housing block in Urdu, which the comment rules out; it is a block placed to stop vehicles.
- `osm_model_aerodrome` «ماڈل ہوائی اڈہ» → «ماڈل ہوائی جہازوں کا میدان». ماڈل ہوائی اڈہ is heard as an exemplary ("model") airport; it is a field for flying model aircraft.
- `osm_educational_institution` «تعلیمی ادارہ» → «تعلیمی تنظیم کا دفتر». تعلیمی ادارہ is the everyday term for a school or college, which the comment rules out; it is an organisation's office.
- `osm_wreck` «جہاز کا ملبہ» → «بحری جہاز کا ملبہ». جہاز کا ملبہ is commonly heard as the wreckage of an aeroplane; this is a shipwreck.
- `osm_shelter` «پناہ گاہ» → «سائبان». پناہ گاہ is a refuge or homeless shelter, which the comment rules out; it is a roof against the weather.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «نگرانی» → «نگرانی کا کیمرہ»
- `osm_handicraft` «دستکاری کی دکان» → «دستکاری کی ورکشاپ»
- `osm_range` «فائرنگ رینج» → «فوجی فائرنگ رینج»
- `osm_apartment` «اپارٹمنٹ» → «تعطیلاتی اپارٹمنٹ»
- `osm_chalet` «پہاڑی تعطیلاتی گھر» → «تعطیلاتی کاٹیج»
- `osm_multi` «کثیر المقاصد» → «کثیر المقاصد کھیلوں کا مقام»
- `osm_turntable` «گھومنے والا پلیٹ فارم» → «انجن گھمانے والی پٹری»
- `osm_forestry` «جنگلبانی» → «جنگلات کا دفتر»
- `osm_climbing_adventure` «چڑھائی کی مہم جوئی» → «رسیوں والا ایڈونچر پارک»
- `osm_free_flying` «آزاد پرواز کا علاقہ» → «پیرا گلائیڈنگ کی جگہ»
- `osm_vacant` «خالی جائیداد» → «خالی دکان»
- `osm_terminal` «ٹرمینل» → «ہوائی اڈے کا ٹرمینل»
- `osm_games` «گیمز کی دکان» → «بورڈ گیمز کی دکان»
- `osm_jeweller` «زیورات کی دکان» → «زیورات کی ورکشاپ»
- `osm_retail` «خوردہ دکان» → «دکانوں کی عمارت»
- `osm_music` «موسیقی کی دکان» → «میوزک سی ڈی کی دکان»
- `osm_beacon` «اشاراتی مینار» → «بحری اشاراتی مینار»
- `osm_art` «آرٹ کی دکان» → «فن پاروں کی دکان»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «ہیمپشائر گیٹ» → «تاروں والا گیٹ».
- `osm_kent_carriage_gap` «کینٹ کیریج گیپ» → «گاڑیاں روکنے والے کھمبوں کی قطار». Transliterated name that an Urdu listener can't understand; it is a row of posts across the path.
- `osm_swing_gate` «جھولنے والا گیٹ» → «ایک طرف گھومنے والا بیریئر».
- `osm_horse_stile` «گھوڑوں کے گزرنے کی سیڑھی» → «گھوڑوں کے پار کرنے کی نیچی رکاوٹ».
- `osm_jersey_barrier` «جرسی بیریئر» → «کنکریٹ کا بیریئر». جرسی is a sweater in Urdu, which the comment rules out, and the term isn't known.
- `osm_cattle_grid` «مویشی گرِڈ» → «مویشی روکنے کی جالی». "Cattle grid" with گرڈ transliterated is not understandable (گرڈ suggests the electricity grid), and it is an uneven surface to walk on.
- `directions_name_is_currently_street_address` «%1$s اس وقت %2$s ہے۔ گلی کا پتہ %3$s ہے۔» → «%1$s کا موجودہ فاصلہ %2$s ہے۔ گلی کا پتہ %3$s ہے۔». "X is currently 700 metres" reads as the place's size or state in Urdu; it needs the word "distance", as the comment suggests.
- `directions_name_is_currently` «%1$s اس وقت %2$s ہے۔» → «%1$s کا موجودہ فاصلہ %2$s ہے۔». "X is currently 700 metres" reads as the place's size or state in Urdu; it needs the word "distance", as the comment suggests.
- `menu_manage_locale` «لوکیل» → «زبان اور علاقہ». Transliterates the computing term "locale", which the comment rules out and most Urdu speakers don't know.
- `osm_kissing_gate` «کسنگ گیٹ» → «ایک ایک کر کے گزرنے کا گیٹ». Transliterated, so it is either not understood or heard as something to do with kissing.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «عوامی سہولت» → «عوامی عمارت»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «جوہری دھماکے کی جگہ» → «جوہری تجربے کی جگہ»
- `osm_apartments` «اپارٹمنٹس» → «اپارٹمنٹ کی عمارت»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_water` «پانی» → «جھیل یا تالاب»
- `osm_fire_flapper` «فائر فلیپر» → «آگ بجھانے کا جھاڑو»
- `osm_mast` «انٹینا ٹاور» → «اونچا کھمبا»
- `osm_pylon` «پائلن» → «بجلی کا ٹاور»
- `osm_monitoring_station` «نگرانی اسٹیشن» → «پیمائشی اسٹیشن»
- `osm_wayside_shrine` «راستے کا مزار» → «راستے کے کنارے زیارت گاہ»
- `osm_bbq` «باربی کیو» → «باربی کیو کی انگیٹھی»
- `osm_herbalist` «عطار کی دکان» → «جڑی بوٹیوں کی دکان»
- `osm_deli` «ڈیلی کی دکان» → «تیار کھانوں کی دکان»
- `osm_substation` «سب اسٹیشن» → «بجلی کا سب اسٹیشن»
- `osm_metal_construction` «دھاتی تعمیرات» → «دھاتی کام کی ورکشاپ»
- `osm_baby_hatch` «بے بی ہیچ» → «نوزائیدہ بچہ چھوڑنے کی محفوظ جگہ»
- `osm_amusement_arcade` «کھیلوں کا آرکیڈ» → «ویڈیو گیمز کا آرکیڈ»
- `osm_pitch_climbing` «چڑھائی کی جگہ» → «کلائمبنگ ایریا»
- `osm_climbing` «چڑھائی کی جگہ» → «کلائمبنگ ایریا»
- `osm_bunker_silo` «بنکر سائیلو» → «چارے کا کھلا گودام»
- `osm_apron` «ہوائی جہازوں کا صحن» → «ہوائی جہازوں کی پارکنگ»
- `osm_model` «ماڈل کی دکان» → «اسکیل ماڈلز کی دکان»
- `osm_ship` «جہاز» → «بحری جہاز»
- `osm_subway_entrance` «سب وے کا داخلی راستہ» → «سب وے اسٹیشن کا داخلی راستہ»

Left for a speaker:
- `osm_ridge` «پہاڑی کگار»: The current word suggests a brink, but the suggestion says "long mountain peak"; only a speaker can give the usual word for a ridge.

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `menu_no_routes` (and 2 like it): «کوئی روٹ محفوظ نہیں» → «کوئی محفوظ کردہ روٹ نہیں ہے». Heard as: No route is safe; no marker is safe; that is no longer safe in Soundscape.
- `directions_name_goes_left` (and 2 like it): «%1$s، بائیں جاتی ہے» → «%1$s، بائیں طرف». Heard as: A path (masculine) with a feminine verb: a grammar mistake at nearly every unnamed path.
- `confect_name_joins`: «%1$s، %2$s اور %3$s کے درمیان» → «%2$s اور %3$s کے درمیان %1$s». Heard as: Path, on in between New pathway and the towpath: two postpositions in a row.
- `directions_along_traveling_n` (and 15 like it): «%1$s پر شمال کی طرف سفر» → «%1$s پر شمال کی طرف سفر کرتے ہوئے». Heard as: On the M80, a north-east journey Cumbernauld near: two phrases collide with no pause.
- `directions_transit_stop_street_locality_bound` (and 9 like it): «%1$s، %2$s %3$s» → «%1$s، %2$s، %3$s». Heard as: Bus stop: Moor Road, Milngavie, towards the north: the stop, or Milngavie, lies to the north.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_ahead_road_heading_n` (and 23 like it): «%1$s آگے، شمال کی جانب گامزن» → «%1$s آگے، شمال کی طرف چلتے ہوئے». Heard as: Main Street ahead, marching towards the north: the street seems to be marching.
- `confect_name_to` (and 1 like it): «%1$s %2$s تک» → «%2$s تک %1$s». Heard as: Path up to New pathway of just after; "path up to the bin ahead" can also be "path on as far as the bin".
- `directions_name_is_currently` (and 1 like it): «%1$s کا موجودہ فاصلہ %2$s ہے۔» → «%1$s، اس وقت فاصلہ %2$s۔». Heard as: The library's present distance is 1.2 kilometres, north-west; and "the alley's address is 12 Main Street".
- `osm_lawyer`: «وکیل» → «وکیل کا دفتر». Heard as: A lawyer, the person, is 20 metres away.
- `stationary_on_way`: «%1$s پر ساکن» → «آپ %1$s پر ہیں، حرکت میں نہیں». Heard as: Stationary on Main Street, or "resident of Main Street".
- `action_at_route_start`: «آپ پہلے ہی پہلے ویپوائنٹ پر ہیں» → «آپ روٹ کے پہلے ویپوائنٹ پر ہی ہیں». Heard as: You first first waypoint are at: a stumble.
- `action_no_such_callout_detail`: «%1$s نام کی کوئی کالآؤٹ تفصیل سطح نہیں ہے۔ خاموش، ضروری، سادہ یا تفصیلی منتخب کریں۔» → «کالآؤٹ تفصیل کی %1$s نام کی کوئی سطح نہیں ہے۔ خاموش، ضروری، سادہ یا تفصیلی منتخب کریں۔». Heard as: There is no "callout detail level" called Loud: three bare nouns in a row.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. «راستے پر», «بچوں کے پارک تک». In `confect_name_via`, `confect_name_to_dead_end*` and the two gate templates the way now comes after what it leads to («بند گلی تک راستہ»), as it already did in `confect_name_to`, and "via" is «، بذریعہ …» in all of them. An AI choice, `unconfirmed`.

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The `directions_cardinal_*_bound` strings say «… کی طرف جانے والا»: «… جانے کے لیے» was heard as a purpose, and stacked two postpositions when a beacon was set on the stop («کے لیے پر»). AI, `unconfirmed`.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `directions_name_continues_ahead` «سیدھ میں آگے» → «سیدھا آگے». AI, `unconfirmed`.
