# Persian (fa) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last human input | 2025-11-01 (Khashayar Hamidzadeh, Weblate, ~490 lines). **Possibly machine-assisted**, so don't treat it as confirmed (see below) |
| Register | Formal plural («آماده‌اید!», «بزنید»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

A human, Khashayar Hamidzadeh, submitted a large Persian translation in
Weblate (2025-09-21 → 2025-11-01), after mahmood hozhabri added the language
(2025-08-28). **Dave's note (2026-09-24): this may itself have been AI
output, so give it no special credence.** His terms are therefore
`unconfirmed`, like everything else. He revised several terms more than once
(«نشانه ی صوتی» → «جهت‌نمای صوتی» for Beacon, «اعلامیه» → «اعلان» for Callout),
which is the only real evidence of human judgement.

Things that already work:
- The template «دو بار ضربه بزنید تا %1$s» composes with the hints, because
  the imperative and subjunctive 2pl are the same form («قطع کنید»).
- «مختصر» (brief) for Quiet keeps it apart from «بی‌صدا» (silent).
- There is no `fa.lproj`, so the Siri phrases stay in English.

Questions: `docs/translation-questions/questions-fa.md` (Q1…Q15).

## Glossary

| English | Persian | Status | Note |
|---|---|---|---|
| Callout | اعلان | `unconfirmed` | «اعلان» is also Android's word for a notification. See Q1 |
| Audio Beacon | جهت‌نمای صوتی | `unconfirmed` | "Audio direction-pointer". Descriptive, which is good |
| Marker | نشانه | `unconfirmed` | |
| Waypoint | نقطه‌ی بین‌راهی | `unconfirmed` | |
| Landmarks | نقاط شاخص | `unconfirmed` | |
| Intersection | تقاطع | `unconfirmed` | |
| Sleep / Snooze | حالت خواب ; حالت چرت | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | مفصل / ساده‌شده / ضروری / بی‌صدا | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was مفصل / متعادل / مختصر / بی‌صدا |
| dead end | بن‌بست | `unconfirmed` | |

## Rules

None yet beyond the glossary. The corpus has no structural defects that
this sweep could find.

## Rejected

Nothing yet.

## Open questions

1. Callout «اعلان»: confused with phone notifications?
2. Beacon «جهت‌نمای صوتی»: clear?
3. Snooze «حالت چرت»: natural?
4. Is the formal plural register right?
5. Points of interest vs Landmarks: «نقاط شاخص» is used for both. It appears in
   13 strings for "points of interest" and is also the Landmarks category
   (`callouts_places_landmarks`, the Quiet-mode description in
   `callouts_verbosity_description`, `osm_generic_landmark`). So "all places" and
   "landmarks only" sound the same. Should one of them get a different word
   (e.g. «مکان‌های دیدنی» or «مکان‌ها» for points of interest)? Raised by the
   2026-09-29 review, and unchanged until answered.
6. **The four detail levels** (مفصل / ساده‌شده / ضروری / بی‌صدا), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
7. `osm_road` «جاده», the word for a road with no name: heard as an out-of-town highway? «راه» would make «در راه…» mean "on the way". Raised by the 2026-12-30 review and its blind reader, as are Q8 to Q12.
8. `osm_police` «ایستگاه پلیس» (literal), «کلانتری» (Iran) or «پاسگاه پلیس»?
9. `osm_bollard` «ستونک»: a machine choice. What do people call them?
10. `osm_viewpoint` «منظره‌گاه»: sounds coined. «چشم‌انداز»?
11. `osm_static_caravan` «کاروان ثابت» and `osm_caravan_site` «محل توقف کاروان»: «کاروان» is mostly a group of travellers or pilgrims.
12. `terms_of_use_medical_safety_disclaimer`, clause (2): the Persian is condensed to "should not be used as a substitute" and drops "not designed or intended" and "judgment". Legal text, so not for a machine to change.
13. `callouts_verbosity_level_detailed` «مفصل», spoken alone: an unvowelled homograph (*mofassal* detailed, *mafsal* joint) that a voice may read as "joint". «پرجزئیات» or «با جزئیات کامل»? (heard on the test farm 2027-01-02)
14. `osm_path` «باریکه‌راه»: rare and bookish. «مسیر پیاده» or «راه پیاده»? (heard on the test farm 2027-01-02)
15. Anything else.

## Provenance

**2025-08-28 — mahmood hozhabri** added the language. **2025-09-21 →
2025-11-01 — Khashayar Hamidzadeh**, ~490 lines (possibly machine-assisted).
**2026 — AI passes.** **2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 24 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** «تا تا زمانی» → «تا زمانی» in `faq_controlling_what_you_hear_answer`. Rugby → «زمین راگبی لیگ» / «زمین راگبی یونیون», `osm_ferry_terminal` → «پایانه کشتی», `osm_dock` → «بارانداز» (all three had been «اسکله»). Uploaded live.

**2026-09-29 — full review (1586 units).** 30 flagged, and 29 were uploaded and verified live.
The leftover old Beacon term in `faq_what_can_I_set_question` («نشانه‌ی صوتی» → «جهت‌نمای صوتی»), a typo,
the reverse-route hint rewritten as a verb so it fits the TalkBack template, `osm_lock_gate`
«آب‌بند», `osm_wreck` «لاشهٔ کشتی», «خواهید دید» → «متوجه خواهید شد» for a sound change,
`osm_religion` without the slash, both named ferry terminals → «پایانه کشتی %1$s». Also stray `*`
removed from five `tour_*` strings, because the tutorial dialog shows plain text. And Latin «Soundscape» →
«ساند‌اسکیپ» in the running text of 15 strings (voice-command help, spoken action/Siri replies,
migration messages, GPS help). The Siri command phrases inside `*…*` stay English, because there is no
`fa.lproj`. Open: Q5 (points of interest vs Landmarks).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 15 flagged, 12 applied in `b9ddb8405`. Findings: `translations/review/2026-09-30-all-languages/fa-findings.json`.
Most serious fixed:
- `location_detail_action_beacon_hint`: Accessibility hint lands in «دو بار ضربه بزنید تا %1$s»;
- `number_decimal_separator_a11y`: Spoken decimal separator: Persian reads 2.5 as «دو ممیز پنج».
- `confect_name_to`: C10: %1$s is a way type (Path, Service road…) described as leading to %2$s.
Also changed the same day:
- `cc4943378`: help, FAQ and tutorial now give the mirrored right-to-left button positions (Sleep top-left, My Location right-most), `_common.md` C23.

**2026-09-30 — `osm_path` no longer shares the Routes word.** It said «مسیر», the same word as `routes_title`, so a footpath sounded like a route. Now «باریکه‌راه», a footpath word (AI choice, `unconfirmed`). The English comment now says Path means a footpath and must not share a word with Routes.

**2026-11-27 — full review, no speaker involved.** All 1697 units read by `/translation-review`; 31 flagged, 29 applied. Most serious: `voice_voices` said "the voice of the audio engine"; `directions_generic_train`/`_tram` named the vehicle where the note asks for the line («خط راه‌آهن», «خط تراموا»); step 3 of `help_text_creating_markers_content_1` was an unfinished "if" clause; `search_synonyms_playground` included «شهربازی» (funfair); a dozen OSM names were wrong in meaning (`osm_guide`, `osm_information_point`, `osm_signal`, `osm_tax`, `osm_trade`, `osm_lift_gate` → «راه‌بند» …); bracketed glosses that would be spoken were removed from `osm_kissing_gate`, `osm_hampshire_gate`, `osm_water_point`. Left for a speaker: `directions_ahead_road` «مستقیم %1$s» may sound like "go straight to Moor Road" (C24; «%1$s، پیش رو» is a candidate), and `osm_caravan_site` «محل توقف کاروان» is heard as a stop for a camel caravan.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 26 flagged, 24 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_track` «پیست» → «راه خاکی». The app speaks it for unnamed farm and forest tracks (`highway=track`), and «پیست» is a sports or ski track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day.
- `help_config_voices_content` and `_ios` still quoted the Voices setting by its old name; now *صداها*.
- «توقفگاه» (a car park) removed from the vehicle help and FAQ: «ایستگاه» covers both stops and stations.

Also changed: `osm_running` «پیست دویدن» («مسیر» is the Routes word), `osm_internet_cafe` «کافی‌نت», `osm_photographic_laboratory` «لابراتوار عکاسی», `osm_slipway` «رمپ به‌آب‌اندازی قایق», `osm_multi` «مجموعهٔ چندمنظوره», `osm_9pin` «بولینگ نه‌پین», `offline_map_storage_title` «محل ذخیره‌ی نقشه‌های آفلاین». Words made consistent: headphones «هندزفری» (not «هدفون»), the phone «گوشی» (not «تلفن»), voice command «فرمان» (not «دستور»), service road «راه سرویس». Still left for a speaker: `directions_ahead_road` (and now the eight `directions_ahead_road_heading_*` strings, which share its «مستقیم») and `osm_caravan_site`, both described under 2026-11-27.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_pitch_swimming` «محل شنا» → «منطقهٔ شنا»
- `osm_pitch_climbing` «محوطهٔ صخره‌نوردی» → «محل صخره‌نوردی»
- `osm_clothes` «فروشگاه پوشاک» → «فروشگاه لباس»
- `osm_reservoir` «مخزن آب» → «دریاچهٔ سد»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «نقطه دسترسی» → «تابلوی موقعیت اضطراری»
- `osm_sun_protection` «فروشگاه محصولات ضدآفتاب» → «نصب سایبان و کرکره»
- `osm_coffee` «کافه» → «قهوه‌فروشی»
- `osm_diving` «غواصی» → «شیرجه»
- `osm_fireplace` «شومینه» → «فروشگاه شومینه»
- `osm_craft` «فروشگاه صنایع‌دستی» → «فروشگاه لوازم هنری و کاردستی»
- `osm_chemist` «داروخانه» → «فروشگاه مواد شوینده و بهداشتی»
- `osm_rigger` «ریگر (نصاب تجهیزات بالابری)» → «نصاب طناب و بادبان قایق»
- `osm_rc_car` «ماشین کنترلی» → «پیست ماشین کنترلی»
- `osm_beauty` «فروشگاه زیبایی و آرایشی» → «سالن زیبایی»
- `osm_food` «محل عرضه غذا» → «فروشگاه مواد غذایی»
- `osm_airfield` «فرودگاه کوچک» → «فرودگاه نظامی»
- `osm_transit` «مسیر حمل‌و‌نقل عمومی» → «خط تراموا یا مترو»
- `osm_navigationaid` «وسیله کمک ناوبری» → «وسیله ناوبری هوایی»
- `osm_training_area` «منطقهٔ تمرین» → «منطقهٔ تمرین نظامی»
- `osm_signal` «سیگنال» → «سیگنال راه‌آهن»
- `osm_energy` «شرکت انرژی» → «فروشگاه تجهیزات انرژی»
- `osm_beach_resort` «استراحتگاه ساحلی» → «پلاژ»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_pylon` «پایلون» → «دکل برق». The loanword is used for bridge towers and roadside posts, not for a tower carrying power lines; the everyday word is 'power mast'.
- `osm_block` «بلوک» → «بلوک بتنی». Heard alone, the word means a block of flats, which the comment rules out; 'concrete block' names the obstacle.
- `osm_kitchen` «فروشگاه لوازم آشپزخانه» → «فروشگاه کابینت آشپزخانه». Means a shop for kitchen utensils; this one plans and sells fitted kitchens.
- `osm_horse_stile` «گذرگاه مخصوص اسب» → «مانع کوتاه با امکان عبور اسب». Says 'crossing for horses', which the comment rules out; it is a low barrier that must be stepped over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «سیستم نظارتی» → «دوربین مداربسته»
- `osm_handicraft` «فروشگاه صنایع دستی» → «کارگاه صنایع دستی»
- `osm_range` «میدان تیراندازی» → «میدان تیر نظامی»
- `osm_apartment` «آپارتمان» → «آپارتمان گردشگری»
- `osm_chalet` «کلبهٔ کوهستانی» → «ویلای اجاره‌ای»
- `osm_covered_pavilion` «آلاچیق سرپوشیده» → «سایبان»
- `osm_multi` «مجموعهٔ چندمنظوره» → «مجموعهٔ ورزشی چندمنظوره»
- `osm_turntable` «صفحه گردان» → «صفحهٔ گردان لوکوموتیو»
- `osm_forestry` «جنگلداری» → «ادارهٔ جنگلداری»
- `osm_climbing_adventure` «مجموعهٔ صعود ماجراجویانه» → «پارک ماجراجویی»
- `osm_educational_institution` «مؤسسه آموزشی» → «دفتر مؤسسهٔ آموزشی»
- `osm_free_flying` «پرواز آزاد» → «محل پاراگلایدر»
- `osm_vacant` «ملک خالی» → «مغازهٔ خالی»
- `osm_terminal` «پایانه» → «پایانهٔ فرودگاه»
- `osm_games` «فروشگاه بازی» → «فروشگاه بازی‌های رومیزی»
- `osm_jeweller` «جواهرفروشی» → «جواهرسازی»
- `osm_retail` «فروشگاه خرده‌فروشی» → «ساختمان فروشگاهی»
- `osm_music` «فروشگاه موسیقی» → «فروشگاه آلبوم موسیقی»
- `osm_beacon` «چراغ نشانگر» → «چراغ راهنمای کشتی‌ها»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_swing_gate` «درب لولایی» → «راه‌بند چرخان».
- `menu_manage_locale` «تنظیمات محلی» → «زبان و منطقه». 'Local settings' is the computing term the comment asks to avoid and doesn't tell the user that language is here.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «کارگاه صنعتی» → «کارخانه»
- `osm_stand_builder` «غرفه‌ساز» → «غرفه‌ساز نمایشگاه»
- `osm_public` «مکان عمومی» → «ساختمان عمومی»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «محل انفجار هسته‌ای» → «محل آزمایش هسته‌ای»
- `osm_apartments` «آپارتمان‌ها» → «ساختمان آپارتمانی»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_roundhouse` «آشیانهٔ گردان لوکوموتیو» → «آشیانهٔ مدور لوکوموتیو»
- `osm_waste_disposal` «محل دفع زباله» → «مخزن زباله»
- `osm_watchmaker` «ساعت‌فروشی و تعمیرات» → «تعمیرات ساعت»
- `osm_repair` «تعمیرگاه» → «تعمیرگاه لوازم خانگی و الکترونیکی»
- `osm_houseware` «فروشگاه لوازم خانه» → «فروشگاه ظروف و وسایل خانه»
- `osm_bunker_silo` «سیلوی انباری» → «سیلوی زمینی علوفه»
- `osm_water_works` «تأسیسات آب» → «تصفیه‌خانهٔ آب»
- `osm_attraction` «جاذبه» → «جاذبهٔ گردشگری»
- `osm_food_court` «سالن غذاخوری» → «فودکورت»
- `osm_dyke` «سد خاکی (دایک)» → «سیل‌بند»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_ahead_road` (and 8 like it): «مستقیم %1$s» → «%1$s، پیش روی شما». Heard as: "Straight to Haymarket": an instruction to go straight; before a way type, "a straight path".
- `stationary_on_way`: «در %1$s حرکت نمی‌کنید» → «در %1$s هستید و حرکت نمی‌کنید». Heard as: "You are not travelling on Main Street": may deny being on that street, or even sound like "do not travel on it".
- `relative_clock_direction`: «در ساعت %1$s» → «در جهت ساعت %1$s». Heard as: A time of day: "15 metres, at five o'clock".
- `confect_name_joins`: «%1$s که %2$s و %3$s را به هم متصل می‌کند» → «%1$s بین %2$s و %3$s». Heard as: On the path which connects A and B, but with a clear grammar error.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `relative_degrees_direction`: «one: در %1$s درجه | other: در %1$s درجه» → «one: در زاویهٔ %1$s درجه | other: در زاویهٔ %1$s درجه». Heard as: A temperature: "a park, 20 metres, at 30 degrees".
- `callouts_audio_beacon_distance`: «جهت‌نما در حال حاضر %1$s فاصله دارد» → «فاصلهٔ شما تا محل جهت‌نمای صوتی اکنون %1$s است». Heard as: "The compass / pointer is currently 1.2 km away".
- `directions_on_road_and_settlement_since`: «در %1$s و نزدیک %2$s، %3$s از %4$s» → «در %1$s و نزدیک %2$s، %3$s از %4$s گذشته». Heard as: "On Busby Railway and near Orchard Park, 0.3 km from Giffnock": a distance, not that Giffnock has been passed.
- `relative_left_right_direction_ahead_left` (and 4 like it): «جلو-چپ» → «جلو، سمت چپ». Heard as: "Back-right", as two loose words.
- `intersection_approaching_intersection_distance`: «تقاطع در %1$s» → «%1$s تا تقاطع». Heard as: "Junction, within 10 metres".
- `action_item_not_found`: «آن دیگر در ساند‌اسکیپ ذخیره نشده است» → «این مورد از ساند‌اسکیپ حذف شده است». Heard as: "That other one has not been saved in Soundscape".
- `action_route_started`: «شروع %1$s» → «مسیر %1$s شروع شد». Heard as: "Beginning of To the library": not clear that a route has started.

**2026-12-30 — full review and blind callout review, no speaker involved.** All 1718 units read by `/translation-review` and 332 callouts by `/callout-review`; 108 flagged, and the 47 high and medium ones applied. All word choices are AI, `unconfirmed`. The low findings and seven questions for a speaker were left.
- The eight `directions_cardinal_*_bound` strings: «به سمت شمال» → «جهت حرکت: شمال», with a comma before it in `directions_transit_stop_street_locality_bound`, `_common_name_bound` and `_with_landmark`. Heard as: the stop or the town lies to the north. It was also the same phrase as "Heading north".
- `confect_name_via` and the four `..._to_via` strings: «از مسیر %2$s» → «با گذر از %2$s». Heard as: a path coming from "the steps route"; «مسیر» is also the Routes word.
- `directions_name_is_currently_street_address`: «نشانی خیابان» → «نشانی». Heard as: "the address of the street".
- `directions_at_poi`: «در محل %1$s» → «در %1$s هستید». Heard as: "at the site of Giffnock".
- `osm_entrance_named_with_destination`: «%2$s %1$s از %3$s» → «%2$s %1$s، از سمت %3$s». The bare «از» attached to nothing.
- `osm_sports_field` «زمین ورزش» → «زمین ورزشی».
- "Minor paths" is «باریکه‌راه‌های فرعی» in `callouts_verbosity_description` (was «گذرگاه‌های فرعی», heard as minor crossings) and `help_text_automatic_callouts_when_2` (was «گذرهای کوچک»).
- `osm_bakery` «نانوایی و قنادی» → «نانوایی»: «قنادی» is `osm_pastry`.
- Bracketed glosses, which are read aloud, removed from 24 map names: `osm_boules` «پتانک», `osm_bobsleigh` «پیست بوبسلی», `osm_amusement_arcade` «سالن بازی‌های آرکید», `osm_dojo` «باشگاه ورزش‌های رزمی», `osm_motel` «متل», `osm_paddle_tennis` «زمین پدل», `osm_bowls` «زمین بولز چمنی», `osm_e_cigarette`, `osm_erotic`, `osm_ngo` «دفتر سازمان مردم‌نهاد», `osm_winery` «کارخانهٔ شراب‌سازی», `osm_stripclub` «کلوپ رقص برهنه», `osm_orienteering` «جهت‌یابی ورزشی», `osm_bandy`, `osm_pelota`, `osm_caterer`, `osm_swingerclub`, `osm_battlefield` «میدان نبرد تاریخی», `osm_weir` «بند رودخانه», `osm_hangar` «آشیانهٔ هواپیما», `osm_pillory`, `osm_stile` «پله‌گذر حصار», `osm_kent_carriage_gap`, `osm_jersey_barrier` «جداساز نیوجرسی». Don't add a gloss in brackets to a spoken name.

Six of the seven doubts left for a speaker are open questions Q7 to Q12. The seventh, `callouts_mobility` «تحرک», is not asked: no screen shows that string any more.

**2026-12-30 — 46 of the 54 low findings of the same review applied.** AI choices, `unconfirmed`.
- Callouts: `directions_towards_settlement` «به سمت %1$s، که %2$s جلوتر است» and `directions_away_from_settlement` «و دور شدن از %1$s، که %2$s پشت سر شماست» (the distance dangled); `directions_on_road_and_settlement` and `_since` take «،» for the «و» that doubled up with one in a road name; `action_at_route_start` / `_end` «همین حالا هم» for "already"; `callouts_no_nearby_markers` «هیچ نشانهٔ ذخیره‌شده‌ای در نزدیکی شما نیست» («نشانه» alone was heard as a sign).
- Screens: screen reader is «صفحه‌خوان»; app is «اپلیکیشن», not «اپ»; Clock face «صفحهٔ ساعت»; beacon styles Current «کنونی» and Original «اولیه» (were "new" and "old"); the "Getting Started with…" titles «شروع کار با مسیرها» / «شروع کار با نشانه‌ها»; Using Media Controls «استفاده از کنترل‌های رسانه‌ای», also where `help_text_automatic_callouts_how_1` quotes it; `search_synonyms_bakery` «نانوایی، نان‌فروشی».
- Map names: `osm_laundry` «مغازهٔ لباسشویی», `osm_shed` «انباری», `osm_telephone` «تلفن عمومی», `osm_water` «آبگیر», `osm_artwork_sculpture` «مجسمه» with `osm_artwork_statue` «تندیس», `osm_theme_park` «شهربازی», `osm_dressmaker` «خیاطی زنانه» (the tailor keeps «خیاط»), `osm_defibrillator` «دستگاه شوک قلبی», `osm_glaziery` «شیشه‌بری», `osm_carpet_layer` «نصاب موکت», `osm_floorer` «نصاب کف‌پوش», `osm_upholsterer` «رویه‌کوب مبل», `osm_tinsmith` «حلبی‌سازی», `osm_helipad` «محل فرود بالگرد», `osm_heliport` «فرودگاه بالگرد», `osm_log` «تنهٔ درخت», `osm_ridge` «خط‌الرأس», `osm_turnstile` «گیت گردان», `osm_outdoor` «فروشگاه لوازم کوهنوردی و کمپینگ», `osm_events_venue` «تالار مراسم».

Proposed and left as they are, at the maintainer's choice: `callouts_nothing_to_call_out_now` (the current text fits the string's comment), `osm_cannabis` «فروشگاه شاهدانه», `osm_bungalow` «بنگالو», `osm_hackerspace`, `osm_road_works` (the proposal used «جاده», see Q7), and the ezafe mark in `osm_ticket` «گیشه بلیت» and `osm_ferry_terminal` «پایانه کشتی». The corpus mixes «ه‌ی» and «هٔ» for the ezafe; no style is settled.

**2026-12-31 — decimal separator.** `number_decimal_separator` «٫» → «.». «٫» belongs with Persian digits («۱٫۶»), and the app prints Western ones, which gave «1٫6 کیلومتر»; it is now «1.6 کیلومتر», as in Arabic. Heard on a phone with eSpeak, transcribed by a speech recogniser: «1٫6» was read "one six" and «1.6» "one point six" («یک نقطه شش»). Google's engine has no Persian voice, so it could not be tested there. If the app ever prints Persian digits, put «٫» back.
