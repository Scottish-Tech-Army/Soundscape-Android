# Bulgarian (bg) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units, 769 excluding `osm_*` (2026-09-24) |
| Last native-speaker input | **none yet** |
| Reporter platform | — |
| Register | Formal «Вие», consistent (`unconfirmed`, see BG-R1) |

Read with [`_common.md`](_common.md).

---

## Status of this file

**No native speaker has reviewed Bulgarian.** All 14 commits to
`values-bg/strings.xml` (since 2026-08-23) are AI passes through Weblate. As
with `pl.md` and `fr.md`, everything is `unconfirmed` and exists for the first
reviewers to react to. Nothing is swept from it.

The corpus is in better shape than most AI-only languages. It is consistent
on register, every UI label starts with a capital, and the accessibility
hints are verbal nouns («изключване на звука на аудио маяка»), which slot
grammatically into «Двукратно докосване за %1$s» (BG-B1: 12 that had
drifted were fixed on 2026-09-29). The open items are all term choices.

The questions for reviewers are in `docs/translation-questions/questions-bg.md`, numbered
Q1…Q11 to match the Open questions below.

---

## Glossary

| English | Bulgarian | Status | Why |
|---|---|---|---|
| Callout | аудио съобщение / съобщение | `unconfirmed` | 31 × «аудио съобщение», plus bare «съобщения» in newer strings («Детайлност на съобщенията»). Long for a word spoken this often. See BG-T1 / Q1 |
| Audio Beacon | аудио маяк | `unconfirmed` | 34 occurrences, but also 4 × «звуков маяк». See BG-T2 / Q2 |
| Marker | маркер | `unconfirmed` | 85 occurrences, consistent |
| Waypoint | пътна точка | `unconfirmed` | Common in Bulgarian GPS vocabulary, but unverified (rule C1). See Q3 |
| Landmarks | забележителности | `unconfirmed` | Consistent |
| Intersection | кръстовище | `unconfirmed` | 23 occurrences |
| Junction (motorway, with ref) | възел | `unconfirmed` | `directions_junction_with_ref` «Възел %1$s» |
| Sleep / Snooze | Сън / Заспал ; Дремещ | `unconfirmed` | See BG-T3 / Q4 |
| Callout Detail | Детайлност на съобщенията | `unconfirmed` | AI pass, 2026-09-23 |
| Detailed / Simplified / Essential / Silent | Подробно / Опростено / Основно / Без звук | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Подробно / Балансирано / Тихо / Без звук |
| Destination | дестинация | `unconfirmed` | 17 occurrences. An anglicism; «местоназначение» or «цел» may be more natural. See Q6 |
| dead end | задънена улица | `unconfirmed` | Grammatically fine in the template. See BG-G1 |

---

## Rules

### BG-G1 — `confect_name_dead_end` is *not* a C9 case (`agreed`, no change)

Rule C9 in `_common.md` lists the Slavic languages whose templates put the
dead-end string in the wrong case. **Bulgarian is not one of them, and the
omission is correct.** Bulgarian has lost noun case, so «Пътека до задънена
улица» (`confect_name_to` «%1$s до %2$s») is grammatical as it stands. OSM
names in the same slot are fine for the same reason. Recorded so that a
reviewer applying C9 across the Slavic languages doesn't "fix" it.
**2026-12-29:** that settled the grammar only. «към задънена улица» was heard as leading to some other
street, so the template is now «%1$s без изход» (AI choice, `unconfirmed`).

### BG-R1 — Formal «Вие» throughout (`unconfirmed`)

«Докоснете», «Готови сте!», «Добре дошли!». The plural forms also avoid any
gender agreement with the user, which is a real advantage for a spoken
interface (compare IS-G3 in `is.md`). Keep it unless the reviewers say
otherwise.

Cosmetic side issue: the polite pronoun is capitalised «Ви» 90 times and
lowercase «ви» 44 times. Formal Bulgarian writing capitalises it when
addressing one person. It is invisible to speech, so ask which convention to
standardise on rather than sweeping. See Q5.

### BG-T1 — Callout: «аудио съобщение» is long (`unconfirmed`)

It is spoken often and runs to about eight syllables. Newer strings already drop
«аудио» («Детайлност на съобщенията»), so the corpus is quietly moving
toward bare «съобщение». «известие» is shorter still but is what Android
calls system notifications (`first_launch_permissions_notification`
«Известия»), which is the same collision as fr/pl/is. See Q1.

### BG-T2 — Beacon: «аудио маяк» vs «звуков маяк» (`unconfirmed`)

34 against 4. Pick one. Probably the majority form, but a speaker may prefer
«звуков», which is Bulgarian rather than a borrowed prefix. See Q2.

### BG-T3 — Sleep/Snooze labels (`unconfirmed`)

`sleep_sleep` is the noun «Сън» on a *button*, where a verb or verbal noun
(«Заспиване», «Приспиване») would be expected. The status labels «Заспал» /
«Дремещ» are masculine participles agreeing with Soundscape. «Дремещ» in
particular may sound odd. See Q4.

### BG-T4 — «Пътувате» vs «Вървите» is correct as it stands (`agreed`, no change)

`directions_traveling_*` is «Пътувате на север» and `directions_heading_*` is
«Вървите на север». «Вървите» literally means "you are walking", which looks
wrong for a generic "heading", but it isn't. `CompassFacingDirections.kt`
uses *Traveling* only when `inVehicle` and *Heading* only when walking, so
the verbs match the situations exactly. Don't "fix" «Вървите» into something
neutral. The same split is worth checking in other languages, which may not
have noticed it.

### BG-B1 — Hints are verbal nouns (`agreed`, fixed 2026-09-29)

«Двукратно докосване за %1$s» ("double tap for …") needs a verbal noun: «отваряне на менюто», «приспиване на Soundscape», «информация за …». Not a «да»-clause («за чуете», «за отворите», which is missing its «да»), an imperative («изберете») or a finite verb («възстановява»). Check any new hint.

### BG-C1 — Siri command phrases stay in English (`agreed`)

There is no `bg.lproj/AppShortcuts.strings`, and Siri doesn't support
Bulgarian, so `help_text_assistant_*_ios` quotes the English phrases. The
same reasoning as PL-C1.

---

## Rejected

Nothing yet (rule C8 when there is).

---

## Open questions for the first native-speaker round

These are the questions in `docs/translation-questions/questions-bg.md`, in the same order.

1. **Callout:** «аудио съобщение», «съобщение» or something else? (BG-T1)
2. **Beacon:** «аудио маяк» or «звуков маяк»? (BG-T2)
3. **Waypoint «пътна точка»:** natural? What do your navigation apps say?
4. **Sleep/Snooze:** «Сън», «Заспал», «Дремещ». (BG-T3)
5. **«Вие» OK? And «Ви» or «ви»?** (BG-R1)
6. **«дестинация» or «местоназначение» / «цел»?**
7. **The four detail levels** (Подробно / Опростено / Основно / Без звук), renamed 2026-09-30 (C22): clear by ear, and better names for the middle two?
8. **Siri phrases stay English:** OK? (BG-C1)
9. **Points of interest «забележителности» vs «интересни места»:** the landmarks word is used for both.
10. **Button labels in the informal imperative** («Спри маршрута», «Чуй околността си») under a formal «Вие» register: OK? (BG-R1)
11. **Anything else.**

---

## Provenance

**2026-08-23 → 2026-09-24 — AI translation passes only.** 14 Weblate commits.

**2026-09-24 — corpus sweep, no speaker involved.** Built this file and the
question sheet. Checked C9 against Bulgarian grammar (it does not apply) and
the double-tap template against the hint strings (it composes correctly).
Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `confect_name_to` → «%1$s към %2$s» (and `_to_via`), as its note asks. «до» stays for "next to". Uploaded live.

**2026-09-29 — Full review of all 1586 units, 21 fixes uploaded.** No human Bulgarian edits in Weblate. Fixed:
- **12 hints** had drifted from verbal nouns to «да»-clauses without «да», imperatives or a finite verb (BG-B1), plus 2 with a capital «Показване».
- **`relative_left_right_direction_behind*`:** «Назад» ('backwards') → «Отзад» (3).
- **Help text now names the real button or filter:** «*Изключи звука на маяка*», «бутона *Включи звука на маяка*», «*Обществен транспорт*».
- **`faq_how_to_use_beacon_answer`:** retranslated whole. It was translated from an older English with a sailboat-tacking sentence (C16).

Uploaded with `--skip-validate`; all 21 re-fetched and matched exactly.

Not changed, now questionnaire Q9 and Q10:
- "Points of interest" is mostly «забележителности», the landmarks word (one setting says «интересни места»).
- Button labels use the informal imperative («Спри маршрута», «Чуй околността си») under an otherwise formal «Вие» register (BG-R1).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 21 flagged, 15 applied in `dc35e8edb`. Findings: `translations/review/2026-09-30-all-languages/bg-findings.json`.
Most serious fixed:
- `osm_block`: barrier=block is a large concrete block across a path.
- `osm_shed`: «Навес» is an open canopy/lean-to;
- `confect_name_joins`: %1$s is a way type of any gender (Пътека, Пешеходна алея are feminine, Стълби plural), but the relative pronoun «който» is masculine, so it gives 'Пътека, който свързва…'.
Also changed the same day:
- `c85663f73`: `help_text_remote_control_how` now names the real Around Me button, following the English fix.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «железопътната линия» / «трамвайната линия», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved.** 19 fixes in `b937355ed`: iOS voices help quotes Apple's «С подобрение» / «Четене и изговаряне», Shortcuts «Бързи команди»; terms-of-use quotes restored; full-screen map buttons capitalised as labels; remote-control help "the same as in Original mode" restored; storage line «където има %2$s»; «Маякът е зададен на %1$s»; place names: services «Крайпътен комплекс» («сервиз» is a car repair shop), winery «Винарска изба», tax adviser «Данъчни консултации», boules «Петанк», DIY «Магазин „Направи си сам“», «Галски игри», builders' merchant, confectionery, running track; chemist «Магазин за здравни и хигиенни стоки» (AI coinage, `unconfirmed`; «Дрогерия» is `osm_drugstore`).

**2026-12-28 — `osm_track`, no speaker involved.** «Писта» → «Черен път». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was a racing track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 39 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_ahead_road`, its eight `_heading_*` strings and `relative_left_right_direction_ahead*`: «Напред» is the command "forward!" (C11), and the Go button → «Отпред», the pair of «Отзад». `preview_go_title` and the headphone button keep «Напред».
- `directions_name_goes_left` / `_right` «завива» (the road bends, or you turn) → «води наляво/надясно», as in the help.
- `directions_transit_stop_with_landmark` «за» ("intended for") → «близо до»: the second name is a landmark near the stop.
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` had English word order → a comma between the two names.
- `osm_viewpoint` «Гледна точка» is a point of view → «Място с панорамна гледка»; `osm_wreck` «Останки» suggested human remains → «Останки от кораб»; `osm_boatyard` was a shipyard → «Лодкостроителница».

Words made consistent: «основно меню», «мултимедийни контроли», «Начален екран», service road «Обслужващ път», Wi-Fi. Also changed: `callouts_streets_and_junctions_description` (now covers vehicles), `osm_pylon`, `osm_bmx`, `osm_table_soccer` «Джаги», `osm_water`, and swimming, climbing, paragliding, estate agent and electronics names that differed for the same English.

**2026-12-28 — changes from the full review undone after checking the map data, no speaker involved.** `osm_mast` is «Мачта» again. «Антенна мачта» was too narrow: in OpenStreetMap about 60% of masts are for communications, but 30% carry lights.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Точка за достъп» → «Табела за спешни случаи»
- `osm_sun_protection` «Магазин за слънцезащита» → «Фирма за сенници и щори»
- `osm_coffee` «Кафене» → «Магазин за кафе»
- `osm_diving` «Гмуркане» → «Скокове във вода»
- `osm_fireplace` «Камина» → «Магазин за камини»
- `osm_craft` «Магазин за занаяти» → «Магазин за творчески материали»
- `osm_rigger` «Такелажник» → «Майстор на корабен такелаж»
- `osm_rc_car` «Радиоуправляем автомобил» → «Писта за радиоуправляеми коли»
- `osm_insulation` «Изолации» → «Фирма за изолации»
- `osm_airfield` «Летателно поле» → «Военно летище»
- `osm_transit` «Транспортна линия» → «Трамвайна или метро линия»
- `osm_navigationaid` «Навигационно средство» → «Авиационно навигационно средство»
- `osm_training_area` «Тренировъчна зона» → «Военен полигон»
- `osm_signal` «Сигнал» → «Железопътен сигнал»
- `osm_energy` «Енергийна компания» → «Магазин за енергийно оборудване»
- `osm_beach_resort` «Плажен курорт» → «Уреден плаж»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_cabin` «Хижа» → «Дървена къщичка». 'Хижа' is a mountain lodge where hikers stay; this is a small wooden house.
- `osm_educational_institution` «Учебно заведение» → «Образователна организация». 'Учебно заведение' means a school or college, which the comment rules out; this is an organisation's office.
- `osm_multi` «Многофункционален» → «Съоръжение за различни спортове». A bare masculine adjective ('multifunctional') with no noun, not understandable when heard alone.
- `osm_kissing_gate` «Порта тип „целувка“» → «Пешеходна порта». Literal 'gate of the kiss type', which means nothing in Bulgarian; the comment says it has nothing to do with kissing.
- `osm_kent_carriage_gap` «Кентски процеп за карета» → «Проход за каруци». Word-for-word 'Kentish slit for a carriage' is not understandable; it is a gap between posts that lets carriages through.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Видеонаблюдение» → «Камера за видеонаблюдение»
- `osm_handicraft` «Магазин за занаятчийски изделия» → «Занаятчийска работилница»
- `osm_range` «Стрелбище» → «Военно стрелбище»
- `osm_apartment` «Апартамент» → «Ваканционен апартамент»
- `osm_chalet` «Шале» → «Ваканционна къща»
- `osm_covered_pavilion` «Покрит павилион» → «Навес»
- `osm_turntable` «Въртяща се платформа» → «Железопътна въртяща платформа»
- `osm_climbing_adventure` «Приключенско катерене» → «Въжен парк»
- `osm_educational_institution` «Образователна организация» → «Офис на образователна организация»
- `osm_free_flying` «Свободен полет» → «Зона за парапланеризъм»
- `osm_vacant` «Незает имот» → «Празен магазин»
- `osm_terminal` «Терминал» → «Летищен терминал»
- `osm_games` «Магазин за игри» → «Магазин за настолни игри»
- `osm_jeweller` «Бижутерия» → «Бижутерско ателие»
- `osm_retail` «Магазин на дребно» → «Сграда с магазини»
- `osm_music` «Магазин за музика» → «Магазин за музикални записи»
- `osm_art` «Магазин за изкуство» → «Магазин за произведения на изкуството»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Хампширска порта» → «Телена порта».
- `osm_bollard` «Болард» → «Антипаркинг колче». 'Болард' is a technical and nautical loanword many listeners won't know; people call these posts 'антипаркинг колчета'.
- `osm_swing_gate` «Порта на панти» → «Въртяща се бариера».
- `osm_horse_stile` «Прелаз за коне» → «Ниска преграда за коне».
- `osm_jersey_barrier` «Джърси бариера» → «Пътна разделителна преграда». A half-translated name that says only 'Jersey barrier'; it doesn't tell a listener that it is a heavy traffic barrier.
- `osm_sally_port` «Потерна» → «Охраняем вход». 'Потерна' is a fortification term few people know, and it doesn't fit a prison entrance.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Промишлено предприятие» → «Фабрика»
- `osm_stand_builder` «Строител на щандове» → «Строител на изложбени щандове»
- `osm_public` «Обществен обект» → «Обществена сграда»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Място на ядрен взрив» → «Ядрен полигон»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_watchmaker` «Часовникарски магазин» → «Часовникарско ателие»
- `osm_crane` «Кран» → «Подемен кран»
- `osm_milestone` «Пътен камък» → «Километричен камък»
- `osm_fire_flapper` «Уред за гасене на пожари» → «Тупалка за гасене на пожари»
- `osm_confectionery` «Магазин за сладкарски изделия» → «Магазин за захарни изделия»
- `osm_model` «Магазин за модели» → «Магазин за моделизъм»
- `osm_sailmaker` «Майстор на платна» → «Майстор на корабни платна»
- `osm_orienteering` «Ориентиране» → «Спортно ориентиране»
- `osm_bunker_silo` «Силозен бункер» → «Силажна яма»
- `osm_studio` «Студио» → «Звукозаписно или телевизионно студио»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_away_from_settlement`: «далеч от %1$s, на %2$s зад Вас» → «и се отдалечавате от %1$s, вече на %2$s зад Вас». Heard as: You are travelling north-east on the M80, a long way from Cumbernauld, 1.3 km behind you.
- `stationary_on_way`: «Без движение на %1$s» → «Стоите неподвижно на %1$s». Heard as: There is no traffic on Main Street.
- `confect_name_next_to` (and 1 like it): «%1$s до %2$s» → «%1$s покрай %2$s». Heard as: A path that goes as far as Allander Water.
- `confect_name_to_dead_end` (and 1 like it): «%1$s към задънена улица» → «%1$s без изход». Heard as: A road or path that leads to some other street, which is a dead end.
- `osm_tram_stop` (and 1 like it): «Спирка на трамвай» → «Трамвайна спирка». Heard as: A stop of a tram.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_since` (and 1 like it): «На %1$s, %2$s от %3$s» → «На %1$s, %2$s след %3$s». Heard as: On the M80, 630 metres from Cumbernauld Community Park, with no hint whether it is ahead or behind.
- `confect_name_to_via` (and 2 like it): «%1$s към %2$s през %3$s» → «%1$s към %2$s, през %3$s». Heard as: A path to Douglas House, whose main entrance is through a tunnel; or a gate with "no access via the steps".
- `intersection_approaching_intersection`: «Приближаване на кръстовище» → «Приближаване към кръстовище». Heard as: The approaching of a junction, as if the junction were coming nearer.
- `directions_junction_with_ref` (and 1 like it): «Възел %1$s» → «Пътен възел %1$s». Heard as: Knot 17, or hub 17.
- `osm_shelter`: «Заслон» → «Навес». Heard as: A mountain refuge.
- `action_no_route_active`: «В момента не се изпълнява маршрут» → «В момента няма активен маршрут». Heard as: No route is being executed at the moment.
