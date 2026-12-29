# Serbian (sr) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «Ви» («Спремни сте!»), `unconfirmed` |
| Script | Cyrillic, consistent. The only Latin text is genuine UI names (iOS «Enhanced», «Play») and the English Siri phrases |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Serbian.** It has been AI-only since
2026-08-21. The VoiceOver template «Двапут додирните да %1$s» with
present-tense hints («утишате») composes correctly. Traveling/Heading are
«Путовање»/«Ходање», the correct vehicle/walking split. Questions:
`docs/translation-questions/questions-sr.md` (Q1…Q9).

## Glossary

| English | Serbian | Status | Note |
|---|---|---|---|
| Callout | најава | `unconfirmed` | Consistent |
| Audio Beacon | звучни бакен | `unconfirmed` | «бакен» is a river-navigation buoy light. See Q2 |
| Marker | маркер | `unconfirmed` | |
| Waypoint | путна тачка | `unconfirmed` | |
| Landmarks | знаменитости | `unconfirmed` | |
| Intersection | раскрсница | `unconfirmed` | |
| Sleep / Snooze | Спавање / **Спавање** ; Дремање | `unconfirmed` | See SR-T1 |
| Detailed / Simplified / Essential / Silent | Детаљно / Поједностављено / Основно / Без звука | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Детаљно / Уравнотежено / Тихо / Без звука |
| dead end | ћорсокак | `unconfirmed` word; case fixed 2026-09-24. See SR-G1 |

## Rules

### SR-G1 — «до ћорсокак» must be genitive «до ћорсокака» (`confirmed` fixed 2026-09-24)

**Fixed 2026-09-24:** `confect_name_dead_end` is now «ћорсокака», uploaded to Weblate and verified live.

Rule C9, and Serbian is on its list. One string.
**2026-12-29:** that settled the ending only. «до ћорсокака» was heard as leading to some other street,
so the template is now «%1$s, без излаза» (AI choice, `unconfirmed`).

### SR-G3 — The app's own words are declined in code (`fixed` in code, 2026-12-29)

«На Пут» and «На трамвај» were heard as moving onto the road or the tram. Templates name the case,
«На {sr-loc:%1$s}» and «дуж {sr-gen:%1$s}», and `GrammarCases.kt` declines the app's own words
(«На стази до паркинга»). `directions_generic_tram` and `_train` are now the nominative «трамвајска
пруга» and «железничка пруга», which the markers decline. Map names stay as they are. **New spoken
templates with a place or way after a preposition must use the marker** (C18).

### SR-T1 — The Sleep button and the Sleeping status are the same word (`agreed` defect, `unconfirmed` wording)

`sleep_sleep` (the button) and `sleep_sleeping` (the status) are both
«Спавање». A listener can't tell "press to sleep" from "is asleep". The
status could be «На спавању» / «У режиму спавања», and the button a verb such
as «Успавај».

### SR-G2 — FAQ questions default to the masculine (`unconfirmed`)

«…да бих смањио утицај…». There is no slash (compare HR-G2), but it is
masculine-only. An impersonal rephrase («Како смањити…») avoids gender
entirely.

### SR-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

## Rejected

Nothing yet.

## Open questions

1. Callout «најава»: natural?
2. Beacon «звучни бакен»: does «бакен» work for a sound you follow?
3. Sleep button and status are both «Спавање». What should each say? (SR-T1)
4. FAQ headings: «Како смањити…» instead of «…да бих смањио…»? (SR-G2)
5. Snooze «Дремање»: clear?
6. Is «Ви» right?
7. **The four detail levels** (Детаљно / Поједностављено / Основно / Без звука), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Beacon style «Пад» for "Drop" (was «Капљица», a water droplet; the English note says an object dropped on a hard floor). Applied 2026-12-07, AI choice: clear?
9. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-24 — dead-end case fix applied.** `confect_name_dead_end` → «ћорсокака» (the C9 batch fix across ru, cs, sk, hr, sr, sl, pl and is).

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Byte `*_a11y` plurals: the «few» form had no number; `%1$s` restored. `osm_helipad` → «Слетиште за хеликоптере», `osm_religion` → «Религија» (it had been a copy of place of worship). Uploaded live.

**2026-09-29 — European batch review.** 5 hints: imperatives «додајте», «Прикажи… уреди» → present «додате», «прикажете… уредите»; `location_detail_action_beacon_hint` «вас звуком воде» ("they guide you") → «покренете звучно навођење до ове локације». Help: «Оближња места» → «Места у близини» (2), «Успавај» → «Спавање» (1). 8 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 53 flagged, 37 applied in `2524f21ae`. Findings: `translations/review/2026-09-30-all-languages/sr-findings.json`.
Most serious fixed:
- `help_text_destination_beacons_when`: «пратите познату оријентацију» means 'follow a familiar orientation';
- `directions_away_from_settlement`: Appended to «Путовање ка југу дуж A81 …»;
- `terms_of_use_message`: %1$s is the nominative title «Уговор о услугама Scottish Tech Army»;
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).
- `c85663f73`: `help_text_remote_control_how` now names the real Around Me button, following the English fix.

**2026-11-27 — unnamed train/tram line (C30), left for a speaker.** `directions_generic_train` / `directions_generic_tram` still name the vehicle: «На %1$s» needs the locative («прузи») and «дуж %1$s» the genitive («пруге»), so no one word fits; a template needs rewording.

**2026-12-07 — full review (1697 units), no speaker involved.** 33 fixes in `9d66343c4`: junction callouts in the genitive after «код»; iOS app names «Подешавања»/«Пречице» → English Settings/Shortcuts (iOS has no Serbian); Android voice setting «Излаз за претварање текста у говор»; beacon style «Капљица» → «Пад» (asked in Q8); «тачке од интереса» made consistent; labels after «у» introduced with «одељку»/«екран» (C28); place types that shared a word split (gambling, scuba diving, lifeguard post, transformer tower, water point, confectionery); shop names given a shop word; «Игроница» → «Играоница»; weir «Преливна брана»; bracketed gloss dropped from Kent carriage gap.

**2026-12-28 — `osm_track` stays «Стаза» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Земљани пут» was tried the same day and undone: Dave wants this word replaced only where it is misleading. It is the same word as Path, which is accepted.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 70 flagged, 69 applied. All word choices are AI, `unconfirmed`. Most serious:
- The Places Nearby hint «и још тога» had a word missing → «и још много тога»; the grocery hint and filter said only "shops" → «намирнице».
- `directions_transit_stop_with_landmark` «за» read as "intended for" → «близу».
- `directions_ahead_road*` «Напред» is the command "forward!" (C11) → «Испред вас».
- Bus and tram stops were stations («станица») in the tour, the hint and `osm_tram_stop*` → «стајалиште».
- iOS steps named the Settings app «Подешавања» → «Settings», since iOS has no Serbian.
- `voice_cmd_list_*` «Прикажи» (show) → «Наброј», because the list is read aloud.
- Help on holding the phone flat: «водоравно» can mean landscape → «водоравно, екраном нагоре».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.
- `osm_barn` was a stable → «Амбар»; `osm_shelter` was a hiding place → «Надстрешница»; `osm_spending_area` was a shopping zone; `osm_busway` was a bus lane; `osm_pylon` «Пилон» → «Далеководни стуб»; `osm_sinkhole` «Понор» → «Вртача».

Words made consistent: «офлајн/онлајн», note «белешка», «Почетни екран», «Управљање медијима», speech recognition «препознавање говора», service road «приступни пут», closing quote “. «чвора» is lower case because it only follows «код». Headphone buttons are now Serbian in the help: *претходно*, *следеће*, *пусти/паузирај* (were English). Also changed: `callouts_streets_and_junctions_description` (now covers vehicles), "four quadrants" → «смера», `faq_why_not_every_business_question`, `osm_block`, `osm_water`, `osm_observatory` «Звездарница», `osm_amusement_arcade`, `osm_art`, `osm_unmanaged_crossing`, `osm_health_food`, and running track, climbing, paragliding, ferry terminal, estate agent and electronics names that differed for the same English.

Left for a speaker:
- `menu_audio_tutorial` «Вођени водич» is a tautology ("guided guide"), as in Croatian. «Вођено упутство»? It is also quoted in the help and the tour.

**2026-12-28 — changes from the full review undone after checking the map data, no speaker involved.** `osm_paddle_tennis` is «Падел тенис» again. The English note says padel, and in OpenStreetMap most courts tagged `sport=paddle_tennis` are padel courts: about 91% of the 1,180 are outside the US and Canada, where real paddle tennis is rare. Don't change it to paddle tennis. `osm_mast` is «Стуб» again. «Антенски стуб» was too narrow: in OpenStreetMap about 60% of masts are for communications, but 30% carry lights.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Приступна тачка» → «Ознака локације за хитне службе»
- `osm_sun_protection` «Продавница заштите од сунца» → «Радња за тенде и ролетне»
- `osm_diving` «Роњење» → «Скокови у воду»
- `osm_fireplace` «Камин» → «Продавница камина»
- `osm_craft` «Продавница рукотворина» → «Продавница материјала за ручни рад»
- `osm_rigger` «Ригер» → «Радионица за опрему једрилица»
- `osm_rc_car` «Аутомобил на даљинско управљање» → «Стаза за аутомобиле на даљинско управљање»
- `osm_insulation` «Изолација» → «Изолатерска фирма»
- `osm_airfield` «Летилиште» → «Војни аеродром»
- `osm_transit` «Линија јавног превоза» → «Трамвајска или метро линија»
- `osm_navigationaid` «Навигационо помагало» → «Ваздухопловно навигационо средство»
- `osm_training_area` «Подручје за обуку» → «Војни полигон»
- `osm_signal` «Сигнал» → «Железнички сигнал»
- `osm_energy` «Енергетска компанија» → «Продавница соларне и енергетске опреме»
- `osm_beach_resort` «Плажно одмаралиште» → «Уређена плажа»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `stationary_on_way` «Нема кретања на %1$s» → «Стојите на %1$s». Says there is no movement on the street, which sounds like stopped traffic; it is the user who is standing still.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Видео надзор» → «Надзорна камера»
- `osm_handicraft` «Продавница ручних радова» → «Радионица ручних радова»
- `osm_range` «Стрелиште» → «Војно стрелиште»
- `osm_apartment` «Стан» → «Апартман»
- `osm_chalet` «Планинска кућица» → «Кућа за одмор»
- `osm_covered_pavilion` «Наткривени павиљон» → «Наткривени простор»
- `osm_multi` «Вишенаменско» → «Вишенаменски спортски објекат»
- `osm_turntable` «Окретница» → «Железничка окретница»
- `osm_forestry` «Шумарство» → «Шумска управа»
- `osm_climbing_adventure` «Авантуристички парк за пењање» → «Авантуристички парк»
- `osm_educational_institution` «Образовна установа» → «Канцеларија образовне установе»
- `osm_free_flying` «Слободно летење» → «Место за параглајдинг»
- `osm_vacant` «Празан простор» → «Празан локал»
- `osm_terminal` «Терминал» → «Аеродромски терминал»
- `osm_games` «Продавница игара» → «Продавница друштвених игара»
- `osm_jeweller` «Златарска радња» → «Златарска радионица»
- `osm_retail` «Малопродајна радња» → «Зграда са продавницама»
- `osm_music` «Продавница музике» → «Продавница плоча»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Хемпшир капија» → «Жичана капија».
- `osm_swing_gate` «Капија на шарке» → «Окретна рампа».
- `osm_sally_port` «Излазна капија тврђаве» → «Сигурносна капија». Says exit gate of a fortress, but it is a secure, controlled entrance, also of a prison.
- `directions_name_is_currently_street_address` «%1$s је тренутно %2$s. Адреса је %3$s.» → «%1$s: тренутна удаљеност %2$s. Адреса је %3$s.». «је тренутно 700 метара» sounds like the size of the place; same wording as directions_name_is_currently.
- `directions_name_is_currently` «%1$s је тренутно %2$s.» → «%1$s: тренутна удаљеност %2$s.». «је тренутно 700 метара» sounds like the size of the place; Serbian needs a word for distance.
- `confect_name_to_via` «%1$s до %2$s преко %3$s» → «%1$s до %2$s, успут %3$s». «Преко» means over the top of, wrong for a tunnel, and needs a genitive that the filled-in word («Степенице», «Тунел») never has; «успут» (along the way) takes the nominative.
- `confect_name_via` «%1$s преко %2$s» → «%1$s, успут %2$s». «Преко» means over the top of, wrong for a tunnel, and needs a genitive that the filled-in word («Степенице», «Тунел») never has; «успут» (along the way) takes the nominative.
- `confect_name_to_dead_end_via` «%1$s до ћорсокака преко %2$s» → «%1$s до ћорсокака, успут %2$s». «Преко» means over the top of, wrong for a tunnel, and needs a genitive that the filled-in word («Степенице», «Тунел») never has; «успут» (along the way) takes the nominative.
- `confect_name_to_locked_gate_via` «%1$s до закључане капије преко %2$s» → «%1$s до закључане капије, успут %2$s». «Преко» means over the top of, wrong for a tunnel, and needs a genitive that the filled-in word («Степенице», «Тунел») never has; «успут» (along the way) takes the nominative.
- `confect_name_to_no_access_gate_via` «%1$s до капије са забраном пролаза преко %2$s» → «%1$s до капије са забраном пролаза, успут %2$s». «Преко» means over the top of, wrong for a tunnel, and needs a genitive that the filled-in word («Степенице», «Тунел») never has; «успут» (along the way) takes the nominative.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Индустријско постројење» → «Фабрика»
- `osm_public` «Јавни објекат» → «Јавна зграда»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Место нуклеарне експлозије» → «Место нуклеарне пробе»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_pitch_golf` «Грин за патовање» → «Вежбалиште за голф»
- `osm_raceway` «Стаза за трке» → «Стаза за ауто-мото трке»
- `osm_assembly_point` «Место за окупљање» → «Зборно место»
- `osm_transformer_tower` «Трансформаторски стуб» → «Торањска трафостаница»
- `osm_kiln` «Пећ за печење» → «Пећ за циглу или креч»
- `osm_payment_centre` «Платно место» → «Место за плаћање рачуна»
- `osm_love_hotel` «Лав хотел» → «Љубавни хотел»
- `osm_seafood` «Продавница морских плодова» → «Рибарница»
- `osm_water_works` «Водопривредно постројење» → «Постројење за припрему пијаће воде»
- `osm_manor` «Властелинско имање» → «Властелинска кућа»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_facing_n` (and 15 like it): «Окренути ка северу» → «Окренути сте ка северу». Heard as: Turn towards the north (an instruction), or a fragment "turned towards the north".
- `confect_name_to_dead_end` (and 1 like it): «%1$s до ћорсокака» → «%1$s, без излаза». Heard as: Haymarket as far as some cul-de-sac; a path that leads to another street which is a dead end.
- `intersection_approaching_intersection` (and 1 like it): «Прилазите раскрсници» → «Приближавате се раскрсници». Heard as: Either "you are approaching the intersection" or the instruction "approach the intersection"; on a train, "you are walking up to Thornliebank".

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_since` (and 1 like it): «На {sr-loc:%1$s}, %2$s од {sr-gen:%3$s}» → «На {sr-loc:%1$s}, %2$s после {sr-gen:%3$s}». Heard as: On the M80, 630 metres from Cumbernauld Community Park, with no hint whether it is ahead or behind.
- `directions_towards_settlement`: «према %1$s, удаљено %2$s» → «према %1$s, удаљеност %2$s». Heard as: A journey towards Cumbernauld, and the journey is 1.6 km away.
- `directions_heading_n` (and 15 like it): «Ходање ка северу» → «Идете ка северу». Heard as: (The act of) walking towards south-west; on a bus, walking on foot although I am sitting down.
- `directions_traveling_n` (and 15 like it): «Путовање ка северу» → «Крећете се ка северу». Heard as: A journey towards the north-east, like a title.
- `directions_junction_with_ref` (and 1 like it): «чвора %1$s» → «петље %1$s». Heard as: Near knot (or node) 5.
- `action_no_route_active`: «Ниједна рута се не репродукује» → «Ниједна рута није активна». Heard as: No route is being played back, like a recording.
