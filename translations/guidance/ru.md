# Russian (ru) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | 2025-11-11 (Yurt Page, Weblate). There is also a one-line edit by A Berezutskyi, 2026-02-17 |
| Register | Formal «вы» (no «ты»). `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

Russian has real native input. **Yurt Page** translated about 380 lines in the
legacy `android-app` component (commits `65792745f`, `474bdfd39`,
`4f6ea2a58`, `da79e566e`, 2025-08-22 → 2025-11-11) and chose the core
terminology. **A Berezutskyi** reworded `settings_explanation` (`92f1756ef`).
Yurt Page's terms still ship and are marked `confirmed` in the Spanish-file
sense: "confirmed then, not re-checked since." Everything newer is AI.

The authored Siri phrases (`ru.lproj`) match the help text. Questions:
`docs/translation-questions/questions-ru.md` (Q1…Q12).

## Glossary

| English | Russian | Status | Note |
|---|---|---|---|
| Callout | уточнение | `confirmed` | Yurt Page's choice («Разрешить уточнения»). Now consistent (66). His early help text also used «выноски»/«сноски» (the Office "text bubble" sense) and «подсказки». Those are gone except 3 «подсказ-». See RU-T1 |
| Audio Beacon | звуковой маяк | `confirmed` | Yurt Page |
| Marker | отметка | `confirmed` | Yurt Page («Отметки») |
| Waypoint | путевая точка | `confirmed` | Yurt Page |
| Landmarks | достопримечательности | `confirmed` | Yurt Page. Note it means *tourist sights*, which is narrower than "landmark". See Q3 |
| Intersection | перекрёсток | `confirmed` | Yurt Page |
| Sleep / Snooze | Сон / Спящий режим ; Отложенный режим | `unconfirmed` | Yurt Page wrote «Спание» for sleeping, which has since been replaced. «Отложенный режим» is AI. See Q4 |
| Detailed / Simplified / Essential / Silent | Подробный / Упрощённый / Основной / Беззвучный | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Подробный / Сбалансированный / Тихий / Беззвучный |
| dead end | тупик | `confirmed` word; case fixed 2026-09-24 («тупику»). See RU-G1 |

## Rules

### RU-G1 — «к тупик» must be dative «к тупику» (`confirmed` fixed 2026-09-24)

**Fixed 2026-09-24:** `confect_name_dead_end` is now «тупику», uploaded to Weblate and verified live.

This is rule C9, and Russian is already on its list. `confect_name_to` is
«%1$s к %2$s», and «к» governs the dative. One string, pure grammar.

### RU-T1 — Callout: «уточнение» (`confirmed`, but ask once)

«Уточнение» means "clarification/refinement", an unusual choice for a
spontaneous spoken description. It was a native speaker's choice, so it is
defended, but it's worth one question. The 3 remaining «подсказ-» uses should
follow whichever word wins.

### RU-S1 — «Движется на север» has no subject (`unconfirmed`)

`directions_traveling_*` «Движется на север» ("is moving north", third
person, no subject) vs `directions_heading_*` «На север». Traveling is
vehicle-only (see `bg.md` BG-T4). «Вы едете на север» or «Едем на север»
may be what a speaker expects.

### RU-S2 — «Вы» vs «вы» (`unconfirmed`, cosmetic)

The corpus mixes both (Вы 29, вы 38; «ваш» almost always lowercase). It is
invisible to speech. Ask which convention to use.

### RU-C1 — Siri phrases are Russian and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

«выноска» / «сноска» for Callout. These appear in Yurt Page's early help
text, but they are Microsoft Office's term for a text-bubble annotation, a
visual thing with no connection to speech. They have been replaced by
«уточнение» and must not come back.

## Open questions

1. Callout «уточнение»: still the best word? (RU-T1)
2. «Движется на север»: how should it be said? «Едете на север», and «по» or «вдоль» the road? (RU-S1)
3. Landmarks «достопримечательности»: too "tourist" for a park or a church?
4. Snooze «Отложенный режим»: clear?
5. «Вы» or «вы»? (RU-S2)
6. Siri phrases «Soundscape окружение / маршрут / маяк / выключи маяк…»: natural?
7. **The four detail levels** (Подробный / Упрощённый / Основной / Беззвучный), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Motorway junctions: «На M8 у съезда 2, Robroyston» since 2026-12-04 (was ungrammatical «у Съезд 2»; the junction strings are heard after «у» and «возле», so genitive). «съезд» or «развязка»? AI choice.
9. `directions_name_goes_left`/`_right` «поворачивает налево»: heard as the road itself bending? «идёт налево» or «уходит налево»?
10. The `confect_*_via` strings «через Ступеньки»: heard as skipping over the steps? «…, по пути Ступеньки»?
11. `callouts_nothing_to_call_out_now` «Сейчас нечего уточнять»: heard as "nothing to clarify"? «Сейчас нечего сообщить»?
12. Anything else.

*Settled 2026-12-08: old Q7 (two home-button names) was resolved on 2026-10-01 under C27: buttons «Передо⏎мной» / «Ближайшие⏎отметки», help and tour match. Removed and renumbered.*

## Provenance

**2025-08-22 → 2025-11-11 — native speaker (Yurt Page)**, legacy component.
**2026-02-17 — A Berezutskyi**, one-line edit.
**2026 — AI passes.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-24 — dead-end case fix applied.** `confect_name_dead_end` → «тупику» (the C9 batch fix across ru, cs, sk, hr, sr, sl, pl and is).

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 25 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Byte `*_a11y` plurals: the «few» form had no number; `%1$s` restored. `osm_nutrition_supplements` → «Магазин пищевых добавок», loading indicator → «Загрузка» (no «…»). «ЗАГС» kept. Uploaded live.

**2026-09-29 — full review (1586 units).** 40 flagged, and 38 were uploaded and verified live. Button
`ui_action_button_my_location` «Моя позиция» → «Моё местоположение», matching the help and tutorial.
Meaning fixes: «приобретите» ("buy") → «возьмите», the non-word «разбудится» → «проснётся» (2), a missing «на»,
«об окружении», «он» for Soundscape, the generic help heading «Когда это использовать?»,
`confect_name_joins` «между» (gender-neutral), «вы увидите» → «вы заметите», «кардинальное направление» →
«сторона света», «называет названия». Terminology: 9 strings used «пути» for Routes → «маршруты», the Terms
title → «Условия использования», «маркеры» → «отметки», plus 2 OSM names with brackets/slashes read aloud.
Markup: 12 help/FAQ strings had replaced `*…*` with plain «…», now `*«…»*`. Held: Q7 (two button names).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 41 flagged, 22 applied in `fecc2e43e`. Findings: `translations/review/2026-09-30-all-languages/ru-findings.json`.
Most serious fixed:
- `directions_away_from_settlement`: «в стороне от» means 'off to one side of', not 'moving away from';
- `relative_left_right_direction_left`: «Налево» is a direction of motion ('turn/go to the left');
- `relative_left_right_direction_right`: «Направо» is a direction of motion ('go to the right');
Held for a person: `terms_of_use_message` (legal text); `terms_of_use_service_agreement` (legal text); `help_text_ahead_of_me_what` (reviewer: open question).
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).

**2026-10-01 — home-button names.** Ahead of Me button «Впереди\nменя» → «Передо\nмной»; help and tour «Отметки рядом» → «Ближайшие отметки» (5 strings) (C27).

**2026-11-27 — unnamed train/tram line (C30), left for a speaker.** `directions_generic_train` / `directions_generic_tram` still name the vehicle: «На %1$s» needs the prepositional («железной дороге») and «вдоль %1$s» the genitive («железной дороги»), so no one word fits; a template needs rewording.

**2026-12-04 — full review (1697 units), no speaker involved.** 43 flagged, 40 applied in `cd52bfa1a`. Junction callouts said «у Съезд 15»; `directions_junction_with_ref(_and_name)` are now genitive «съезда %1$s» (asked as Q9). Ten OSM names had a bracketed gloss the screen reader reads aloud («Додзё (зал боевых искусств)» …). Place types wrong or sharing a word: trade shop «Торговая точка» → «Магазин стройматериалов», trophy («трофеи») → «Магазин кубков и наград», caravan site («караван») → «Стоянка для автодомов», beacon «Бакен» (a buoy) → «Навигационный знак», lift gate → «Шлагбаум», fire flapper «лопатка» → «хлопушка», confectionery (= pastry), beauty (= cosmetics), variety store (= general), rugby league (= union), debris (= wreck). `search_button_current_location_accessibility_hint` used the non-word «предпросмотреть» and mixed cases; `faq_how_to_use_beacon_answer` said a beacon is a beacon for your ears; iOS Shortcuts is «Быстрые команды»; iOS Enhanced voices «Улучшенное качество» (applelocalization.com, iOS 26). Compass points «Северо-восток» …; expand/collapse lower case after «чтобы»; `location_detail_exit_full_screen_hint` was a lowercase hint, now a label; quotes restored in the share message; English «contributors»/«library» in the credits translated. All AI choices, `unconfirmed`. **Held:** the three head-tracker battery strings say «%d процентов», wrong for 1, 2–4, 21–24…; needs a plurals resource in English, not a translation fix.

**2026-12-28 — `osm_track`, no speaker involved.** «Трасса» → «Грунтовая дорога». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was usually a main highway. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 42 flagged, 41 applied. All word choices are AI, `unconfirmed`. Most serious:
- The 8 `directions_facing_*` callouts (standing) were «На север», identical to `directions_heading_*` (walking) → «Лицом на север». Yurt Page's file had «На север» for heading, which stays, and a separate wording for facing.
- `osm_shelter` «Укрытие» is often an air-raid shelter → «Навес»; `osm_recycling` was a processing plant → «Пункт приёма вторсырья»; `osm_town` «Посёлок» is smaller than a town → «Небольшой город»; `osm_train_terminal` → «Железнодорожный вокзал»; `osm_townhall` «Ратуша» is a historic building → «Здание администрации».
- Place types that shared a word: `osm_chemist` (= pharmacy) → «Магазин косметики и бытовой химии», `osm_water_point` (= water tap) → «Водоразборная колонка».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the entrance and the place name together → a comma between them, same order.
- `settings_voice_command_listening_prompt_description` did not say what is announced → «Сообщать голосом, что приложение слушает, …».

Also changed: `callouts_streets_and_junctions_description` (now covers vehicles), `menu_manage_locale` «Язык и регион», `settings_media_controls_voice_command` «Голосовая команда», `settings_mix_audio_description` «мультимедиа», `menu_open_source_licenses`, `osm_place_of_worship` «Религиозное здание», `osm_optician` «Оптика», `osm_bunker_silo` «Силосная траншея», `osm_pylon`, `osm_block`, `osm_religion`, `osm_rc_car`, `osm_contact_line` «Контактный провод», `osm_jersey_barrier`, `osm_climbing_adventure` «Верёвочный парк», `osm_pavillion`, and gas station, athletics, running, motocross, climbing, paragliding and estate agent names that differed for the same English.

Left for a speaker: `directions_name_goes_left` «поворачивает налево» can be heard as "the road bends left"; the help and the welcome example say «идёт налево». It was in Yurt Page's file, so it was not changed.

**2026-12-28 — 3 faults found by blind review (one agent read only the translation, another compared it with the English), no speaker involved.** "Passing over/under" «Проезд над %1$s» was heard as a vehicle passage and is also used on foot → «Под вами %1$s» / «Над вами %1$s». `callouts_verbosity_set` «Подробность уточнений: Подробный» didn't agree → «Уровень подробности: %1$s». `directions_transit_stop_street_locality_bound` got the comma before the direction.

Two strings by Yurt Page were changed as well, on Dave's decision. `directions_near_name` «Рядом с %1$s» → «Возле %1$s»: our own change of the junctions to the genitive had made «Рядом с съезда 5», and «возле» takes that case. `directions_along_facing_*` «На север вдоль …» → «Лицом на север вдоль …», to match `directions_facing_*`.

Held for a speaker, because the wording is Yurt Page's: `directions_traveling_*` and `directions_along_traveling_*` (Q2), `directions_name_goes_left`/`_right` (Q9), the `confect_*_via` strings (Q10) and `callouts_nothing_to_call_out_now` (Q11).

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Точка доступа» → «Табличка для вызова спасателей»
- `osm_sun_protection` «Магазин солнцезащитных средств» → «Установка маркиз и жалюзи»
- `osm_coffee` «Кофейня» → «Магазин кофе»
- `osm_diving` «Место для дайвинга» → «Место для прыжков в воду»
- `osm_fireplace` «Камин» → «Магазин каминов»
- `osm_rigger` «Такелажник» → «Мастер по парусному такелажу»
- `osm_food` «Точка продажи еды» → «Продуктовый магазин»
- `osm_airfield` «Аэродром» → «Военный аэродром»
- `osm_transit` «Маршрут общественного транспорта» → «Линия трамвая или метро»
- `osm_navigationaid` «Навигационный знак» → «Аэронавигационный знак»
- `osm_training_area` «Учебный полигон» → «Военный полигон»
- `osm_signal` «Сигнальное устройство» → «Железнодорожный сигнал»
- `osm_energy` «Энергетическая компания» → «Магазин энергетического оборудования»
- `osm_beach_resort` «Пляжный курорт» → «Оборудованный пляж»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_art` «Художественный магазин» → «Магазин произведений искусства». «Художественный магазин» is understood as a shop for artists' materials, not one that sells works of art.
- `osm_marina` «Марина» → «Яхтенная стоянка». Heard alone, «Марина» is a woman's first name; few listeners would take it as a yacht harbour.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Система наблюдения» → «Камера видеонаблюдения»
- `osm_handicraft` «Магазин изделий ручной работы» → «Ремесленная мастерская»
- `osm_range` «Стрельбище» → «Военное стрельбище»
- `osm_apartment` «Квартира» → «Апартаменты для отдыха»
- `osm_chalet` «Шале» → «Коттедж для отдыха»
- `osm_covered_pavilion` «Крытый павильон» → «Навес на опорах»
- `osm_multi` «Многофункциональная площадка» → «Многофункциональная спортивная площадка»
- `osm_turntable` «Поворотная платформа» → «Железнодорожный поворотный круг»
- `osm_forestry` «Лесное хозяйство» → «Лесничество»
- `osm_educational_institution` «Учебное заведение» → «Офис образовательной организации»
- `osm_free_flying` «Безмоторный полёт» → «Площадка для парапланеризма»
- `osm_vacant` «Пустующее помещение» → «Пустующий магазин»
- `osm_terminal` «Терминал» → «Терминал аэропорта»
- `osm_games` «Магазин игр» → «Магазин настольных игр»
- `osm_jeweller` «Ювелирный магазин» → «Ювелирная мастерская»
- `osm_retail` «Розничный магазин» → «Торговое здание»
- `osm_music` «Музыкальный магазин» → «Магазин музыкальных записей»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Хэмпширские ворота» → «Проволочные ворота».
- `osm_swing_gate` «Распашные ворота» → «Поворотный шлагбаум».
- `osm_horse_stile` «Проход для лошадей» → «Перелаз для лошадей».
- `osm_sump_buster` «Барьер для низко расположенных автомобилей» → «Препятствие для легковых автомобилей». «Низко расположенных автомобилей» means cars located low down; the feature stops ordinary cars.
- `osm_toll_booth` «Пункт оплаты» → «Пункт оплаты проезда». «Пункт оплаты» does not mention a road toll and is easily confused with the bill payment office («Пункт приёма платежей»).

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Кран с питьевой водой» → «Водопроводный кран»
- `osm_works` «Промышленное предприятие» → «Завод»
- `osm_public` «Общественный объект» → «Общественное здание»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Место ядерного взрыва» → «Место ядерного испытания»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_path` «Тропа» → «Дорожка»
- `osm_tax` «Налоговый консультант» → «Офис по налоговым вопросам»
- `osm_orienteering` «Место для ориентирования» → «Место для спортивного ориентирования»
- `osm_general` «Универсальный магазин» → «Магазин смешанных товаров»
- `osm_stonemason` «Каменщик» → «Мастер по камню»
- `osm_terrace` «Дома рядовой застройки» → «Таунхаусы»
- `osm_wreck` «Обломки» → «Остов корабля»
- `osm_dock` «Пристань» → «Корабельный док»

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_at_poi`: «В %1$s» → «Вы здесь: %1$s». Heard as: In Giffnock.
- `confect_name_to_dead_end` (and 1 like it): «%1$s к тупику» → «%1$s, тупик». Heard as: Ahead is Haymarket towards a dead end; you are walking west.
- `directions_transit_stop_with_landmark`: «%1$s рядом с %2$s» → «%1$s, рядом с %2$s». Heard as: Bus stop: Haymarket Station, Haymarket, to the west next to Roseberry Crescent.
- `directions_cardinal_*_bound`: «На север» → «направление на север»; `directions_name_is_currently*` now says «расстояние»; «близко к» → «недалеко от», and "past" a place is «после». For a speaker: `directions_heading_*` «На север» and the train and tram stand-ins «поезд», «трамвай».

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. «На дорожке между…», «к детской площадке», «через ступеньки», «рядом со школой» («с» becomes «со» where it must). This also settles «трамвай» and «поезд»: «На трамвае», «вдоль трамвая». `directions_at_poi` «Вы здесь: …» keeps the nominative. An AI choice, `unconfirmed`.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** «%2$s от вас» → «до него %2$s» in the two beacon-set callouts: «от вас» needs «в 65 километрах», a case the filled-in distance can't take. AI, `unconfirmed`.

**2027-01-02 — "via steps" is now a whole string (C37).** The question sheet's Q10 quotes the new wording and asks whether the noun should be declined; the open question above it still describes the old, filled-in form.
