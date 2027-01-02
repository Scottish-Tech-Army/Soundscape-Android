# Ukrainian (uk) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1495 translated units (2026-09-21) |
| Last native-speaker input | 2026-09-25 |
| Reporter platform | iOS v2.0.49 (strings are shared KMP — see rule C6) |

Read with [`_common.md`](_common.md).

---

## Glossary

| English | Ukrainian | Status | Not | Why |
|---|---|---|---|---|
| Audio Beacon | звуковий маячок | `confirmed` | — | Already in use across 73 strings; native speaker confirmed it unchanged, and again as final on 2026-09-25 |
| Marker | мітка | `confirmed` | — | Already in use across 80 strings; native speaker confirmed it unchanged, and again as final on 2026-09-25 |
| Waypoint | зупинка | `agreed` | ~~маршрутна точка~~ | Google Maps Ukrainian uses «зупинка» for a stop added to a route. «маршрутна точка» was a calque of our own doc's "route point" gloss (rule C1) |
| Callout | оголошення | `confirmed` | ~~підказка~~ | Kept unchanged on the reporter's second look — see "Rejected". Ukrainian has no good word for this; «оголошення» is the settled least-bad choice, not an oversight |
| Guided tutorial | Інтерактивний тур | `agreed` | ~~Керований навчальний посібник~~, ~~Навчання~~ | Reporter proposed it 2026-09-18 as provisional ("cannot find any real examples of usage in Ukrainian applications"), confirmed OK 2026-09-21. Also replaces «Навчання» in `tour_finish` |
| Detail levels | Докладний / Спрощений / Основний / Беззвучний | `agreed` (Dave), `unconfirmed` (speaker) | — | `callouts_verbosity_level_*`. The reporter confirmed the old «Збалансований / Тихий» as distinct on 2026-09-25. When the English became Simplified / Essential (C22, 2026-09-30), Dave overrode that confirmation for literal names, to be asked again (open question). Record the reporter's answer either way |
| Dead end | тупик | `agreed` | ~~кінець дороги~~ | «кінець дороги» is "end of the road", not the street type. Reporter, 2026-09-21. See UK-G1 for the case it must take |

### Waypoint declension map (`agreed`, mechanical)

Both nouns are feminine, so the swap is regular and needs no agreement changes:

| маршрутна точка | зупинка |
|---|---|
| маршрутна точка | зупинка |
| маршрутну точку | зупинку |
| маршрутної точки | зупинки |
| маршрутній точці | зупинці |
| маршрутною точкою | зупинкою |
| маршрутні точки | зупинки |
| маршрутних точок | зупинок |

Known collision: `faq_tip_create_marker_at_bus_stop` already uses «зупинки» for
literal bus stops. Accepted — context disambiguates (rule C5).

---

## Rules

### UK-S1 — No «нове оновлення» (`agreed`)
«release» and «update» both render as «оновлення», so "new release" becomes
"new update". Drop «нове». Applies to `new_version_info_text` and its sibling
`new_version_info_completed`.

### UK-R1 — Formal register, second-person plural, throughout (`confirmed`)
Address the user as «ви» everywhere — UI, TalkBack/VoiceOver hints, audio
callouts, help pages and the tutorial: «ви можете», «ваш маршрут», plural
imperatives «Натисніть», «Оберіть». Never «ти»/«твій» or singular
imperatives («натисни», «обери»). Confirmed by the reporter 2026-09-21.

A sweep on 2026-09-21 found no informal forms in the 1495 translated units
(«ти»/«тебе»/«твій» and common singular imperatives): the rule confirms what
ships. Its job now is to keep new strings in line.

### UK-G1 — Strings slotted into a template take the template's case (`agreed` as a principle; **the dead-end application is superseded by UK-G2**)
Some strings are never shown on their own; the code substitutes them into a
template. They must be translated in the grammatical case that template's
preposition governs, not in the dictionary form.

`confect_name_dead_end` is only ever the `%2$s` of `confect_name_to`
(«%1$s у напрямку %2$s») and `confect_name_to_via` (see `WayGenerator.kt`).
«у напрямку» governs the genitive, so it is «тупика», not «тупик»:
«дорога у напрямку тупика». The reporter heard «дорога у напрямку кінець
дороги» — wrong word *and* wrong case.

Open side: the same `%2$s` slot is also filled with destination names from map
data, which arrive undeclined (question 1 below).

### UK-G2 — Direction callouts use the label form «напрямок: X» (`confirmed`, reporter 2026-09-25; live 2026-09-25)

The reporter, answering the open question about undeclined destinations:

> String «Стежка у напрямку вулиця Шевченка» does not work, it is
> grammatically incorrect and sounds broken. In Ukrainian, if we use
> prepositional phrase "у напрямку" we must put "вулиця" in the correct case
> (genitive, instead of nominative) - "вулиці". … Formation of genitive case is
> different for different words, there is no predictable pattern. … The best
> option for all these callouts of such type, including "тупик" is to use
> approach (c) «%1$s, напрямок: %2$s». … Here nominative case sounds natural.

Their second live example was «Далі дорога у напрямку парковка південь». («Далі»
is the Street Preview "Go" button, and «парковка південь» is a map name.)

The genitive can't be generated for runtime map names, so the preposition
goes and the name stands in the nominative after a label:

| Key | Was | Now |
|---|---|---|
| `confect_name_to` | «%1$s у напрямку %2$s» | «%1$s, напрямок: %2$s» |
| `confect_name_to_via` | «%1$s у напрямку %2$s через %3$s» | «%1$s, напрямок: %2$s, через %3$s» |
| `directions_towards_settlement` | «у напрямку %1$s, за %2$s» | «напрямок: %1$s, за %2$s» |
| `confect_name_dead_end` | «тупика» | «тупик» (nominative again, since there is no preposition to govern it) |

`directions_towards_settlement` wasn't named by the reporter, but it is the
same «у напрямку + map name» construction ("…, towards Kyiv, 5 km away"), so
it's in scope (C4). «через %3$s» stays, because %3$s only ever receives
«Сходи», «Міст» or «Тунель», which are inanimate, so their accusative is the
same as the nominative.

### UK-G3 — The same problem in every other preposition + map-name template (`agreed` defect, fixes pending the reporter's notes)

A sweep found **54 more templates** where a map name (road, POI, settlement or
marker) follows a case-governing preposition and so arrives nominative. For
example `directions_on_road` «На %1$s» → «На вулиця Шевченка» (needs «вулиці»),
`directions_near_name` «Поблизу %1$s» (genitive), the 24
`directions_along_*` «по/вздовж %1$s», `street_description_*` «між / до / після
%2$s», `directions_approaching_name` «до %1$s», `directions_at_poi` «У %1$s».
These are the main callouts, so this matters more than the four above.

On 2026-09-25 the reporter confirmed that other templates do need changing,
and said they are testing and noting the callouts that sound unnatural or
unclear. **Don't apply the label form across the 54 yet.** Wait for those
notes, which will say which templates are wrong and what they should become.
Some may be fine as they are, and the fix may not always be a label. The
inventory is in `/tmp/translation-review/uk-findings.json`, rule UK-G3; regenerate
it if it's gone.

### UK-T4 — Callout stays «оголошення» (`confirmed`, closed)
29 strings carry «оголошення» and all of them stay as they are. See "Rejected"
below for why, and read that before proposing anything in this area.

---

## Rejected

### Genitive dead end «тупика» — rejected 2026-09-25, superseded by UK-G2

It was the obvious fix, and a correct one in isolation: «у напрямку» governs
the genitive (UK-G1, C9), and the 2026-09-18 feedback asked for it. It was
rejected because the same slot also takes map names that can't be declined.
The label form fixes both at once and is the reporter's choice. Don't put
«тупика» back while `confect_name_to` uses the label form.

### Callout → «підказка» — rejected 2026-09-18 by the reporter who proposed it

**Do not re-propose this.** It will look like an improvement when you find the
evidence for it, because the evidence is real: Google Maps Ukrainian uses
«підказка» in Налаштування → Навігація, and the reporter cited it with a
screenshot in their first round. They withdrew it on a second look, saying
there is no really good Ukrainian translation for *callout* and the existing
«оголошення» should stay.

Both words are imperfect. «Оголошення» ("announcement") is heavier than the
English and «підказка» ("hint, prompt") is lighter — a Soundscape callout is
neither exactly. There is no third option that fixes it, so the cost of
switching 29 strings buys nothing.

This rejection also settles the practical objection that blocked the change
anyway: 6 of the 29 strings use the verb «оголошувати» ("Soundscape
автоматично оголошуватиме мітки"), and «підказка» has no natural verb, so the
change was never the mechanical swap it appeared to be (rule C3).

---

## Open questions for the next native-speaker round

1. **The other 54 map-name templates (UK-G3).** The reporter is collecting
   notes on the callouts that sound wrong (2026-09-25). Apply those when they
   arrive, then ask about any of the 54 their notes don't cover.
2. **The four detail levels** (Докладний / Спрощений / Основний / Беззвучний), renamed 2026-09-30 (C22); the reporter had confirmed the old «Збалансований / Тихий», overridden by Dave for literal names: distinct by ear? Better names for the middle two?
3. Motorway junctions: «На M8 біля з'їзду 2, Robroyston» since 2026-12-04 (was «біля З'їзд 2», a UK-G1 case: the junction strings are only heard after «біля»). «з'їзд» or «розв'язка»? AI choice.
4. Anything else.

*Answered and closed: the two locked terms, confirmed final, and the four detail levels, confirmed distinct (both 2026-09-25); undeclined destination names → the label form (UK-G2, 2026-09-25); the two callout questions, see "Rejected"; the guided-tutorial term, confirmed OK 2026-09-21; register, formal «ви» confirmed 2026-09-21.*

---

## Provenance

**2026-09-18 — native speaker, via `localisation_issues.md` + screenshots.**
Reported: a four-term glossary, two hamburger-menu strings, and two New Route
strings — 4 strings in total. Sweep found **62 affected units**:

| Rule | Units | Disposition |
|---|---|---|
| UK-T3 Waypoint | 26 | Concrete fixes generated, `high` confidence |
| UK-S1 tautology | 2 | Concrete fixes generated, `high` confidence |
| UK-T4 Callout | 29 | **Rejected** — no change (see below) |
| UK-T5 Tutorial | 6 | Held as provisional, then confirmed 2026-09-21; 6th unit `tour_finish` found on re-sweep |

Two of the four glossary terms turned out to already match what ships, which
is why they are recorded as `confirmed` rather than ignored.

**2026-09-18 (second round) — same reporter.** Withdrew their own Callout
suggestion: keep «оголошення», there is no really good Ukrainian translation.
That closes UK-T4 as `rejected` and takes the corpus-wide impact of this
feedback round from 62 units down to 33 — 28 to change, 5 still held. Three
of the four terms the reporter originally listed ended up confirming what
already ships.

Also raised upstream, not Ukrainian-specific: `docs/developers/translation-terminology.md`
had its Waypoint alternate reworded (rule C1), and `new_version_info_text` got a
translator comment warning about the tautology (rule C7).

**2026-09-21 — same reporter, bug report `localisation_UA_dead_end_translation.md`.**
iOS 26.6.2, Soundscape 2.0 (build 1062). "dead end" → «тупик», in the genitive
«тупика» after «у напрямку». 1 unit in Ukrainian, but the root cause is not
Ukrainian: the English comment calls the string a "road description" and gives
no hint it is substituted mid-sentence, so every case-inflecting language
translated it in the nominative. Ukrainian, Russian, Polish, Czech, Slovak,
Croatian, Serbian and Slovenian all have the same agreement bug (rule C9).

**2026-09-21 — same reporter.** «Інтерактивний тур» confirmed OK, so UK-T5
moves from `provisional` to `agreed`. Re-sweeping for it found a sixth unit,
`tour_finish`, where the same concept had a third rendering («Навчання
завершено») that the original «керован…/навчальн… посібник» search didn't
match (rule C4).

**2026-09-21 — same reporter.** Formal plural «ви» confirmed, to be used
throughout. UK-R1 moves to `confirmed`. The sweep found nothing to change.

**2026-09-21 — applied.** All 35 fixes uploaded to Weblate and verified live:
Waypoint → «зупинка» (26), Guided tutorial → «Інтерактивний тур» (6), the «нове
оновлення» tautology (2) and dead end → «тупика» (1). A re-sweep afterwards
found no «маршрутна точка» or «посібник» left anywhere in the corpus.

**2026-09-25 — truncation repaired (C16).** `faq_background_battery_impact_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-25 — reporter answered question 1 (undeclined destinations).** Chose approach (c), the label form. Recorded as UK-G2 (4 units), with UK-G1's genitive dead end rejected. The sweep found 54 more preposition + map-name templates (UK-G3), now question 1.

**2026-09-25 — UK-G2 applied.** The 4 units uploaded and verified live: `confect_name_to`, `confect_name_to_via`, `directions_towards_settlement`, `confect_name_dead_end` («тупик»).

**2026-09-25 — reporter answered the questionnaire.** Q1: yes, other
templates need changing too, and they are taking notes while testing (UK-G3
moves to an `agreed` defect, with fixes pending). Q2: «звуковий маячок» and
«мітка» are fine and stay. Q3: the four detail levels are easy to understand
and to tell apart, so they are now in the glossary as `confirmed`. Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 24 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Byte `*_a11y` plurals: the «few» form had no number; `%1$s` restored. Full stop removed from `settings_mix_audio_description` (the English has none). Uploaded live.

**2026-09-29 — European batch review.** 8 hints started with a capital after «Двічі торкніться, щоб» → lower case; `route_detail_action_start_route_disabled_hint` imperative «додайте» → «додати». Help: «Навколишні місця» → «Місця поблизу» (2), «Найближчі мітки» → «Мітки поблизу» (4), «Навколо Мене»/«Попереду Мене» → lower-case «мене». 15 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live. **Held:** help says button «Редагувати мітку», `markers_edit_screen_title_edit` is «Редагування мітки».

**2026-09-29 — edit-marker label.** `markers_edit_screen_title_edit` is both the screen title and the button on the location details screen (`SharedLocationDetailsScreen.kt`), so the button said «Редагування мітки» ("editing of marker") while the help and the route button say «Редагувати мітку» / «Редагувати маршрут». Now «Редагувати мітку». Uploaded and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 115 flagged, 54 applied in `9661040d4`. Findings: `translations/review/2026-09-30-all-languages/uk-findings.json`.
Most serious fixed:
- `help_text_my_location_what`: "the direction you are facing" became «напрямок, в якому ви рухаєтесь» (moving).
- `faq_why_does_beacon_disappear_answer`: The answer is about the direction you are *facing* when you stop;
- `first_launch_headphones_title`: «Як звучить Soundscape» is "What Soundscape sounds like";
Held for a person: `directions_along_heading_n` (reviewer: awaiting); `directions_along_heading_ne` (reviewer: awaiting); `directions_along_heading_e` (reviewer: awaiting); `directions_along_heading_se` (reviewer: awaiting); `directions_along_heading_s` (reviewer: awaiting); `directions_along_heading_sw` (reviewer: awaiting); `directions_along_heading_w` (reviewer: awaiting); `directions_along_heading_nw` (reviewer: awaiting).

**2026-10-01 — home-button names.** My Location button «Моє\nмісце» → «Моє\nмісцезнаходження» (C27); release notes too.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «залізниці» / «трамвайній лінії», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 36 flagged, 33 applied in `4d0d6c02e`. Junction callouts said «біля З'їзд 2»; `directions_junction_with_ref(_and_name)` are now genitive «з'їзду %1$s» (UK-G1; asked as Q3). `help_config_voices_content_ios` had the iOS menu path in English; now the Ukrainian iOS labels «Доступність» > «Читання і мовлення» > «Голоси», «Усний вміст», «Удосконалений» (applelocalization.com). Seven OSM names had a bracketed gloss read aloud (garages' also said «автомайстерні»). Place types wrong or sharing a word: trade shop → «Будівельна база», trophy → «Магазин кубків і нагород», amusement arcade («аркада») → «Зал ігрових автоматів», apartments (the building) → «Багатоквартирний будинок», bunker silo → «Силосна траншея», lift gate → «Шлагбаум», weir (= dam) → «Водозлив», dressmaker (= tailor) → «Швачка», chemist (= pharmacy) → «Магазин косметики та побутової хімії», beauty (= cosmetics) → «Салон краси», variety store (= general), realtor (two names) → «Агентство нерухомості». App «додаток»/«застосунок» → «програма» like the rest of the corpus; «Направляюча» (Russianism) → «з напрямними»; keep «зберігати» → «залишити»; the current-location hint mixed cases; beacon help «показує» → «підказує»; two stray capitals; English «contributors»/«library» in the credits translated. All AI choices, `unconfirmed`. **Held:** the three head-tracker battery strings say «%d відсотків», wrong for 1–4, 21–24…; needs a plurals resource in English.

**2026-12-28 — `osm_track`, no speaker involved.** «Траса» → «Ґрунтова дорога». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was usually a main highway. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 50 flagged, 50 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_life_ring` «Рятувальне кільце» is a finger ring → «Рятувальний круг»; `osm_crane` could be a water tap → «Підіймальний кран»; `osm_static_caravan` and `osm_caravan_site` used «караван», a camel or trade caravan → «Стаціонарний будинок на колесах», «Стоянка для автодомів».
- `osm_quango` was jargon → «Державна установа»; `osm_register_office` → «Відділ реєстрації актів цивільного стану»; `osm_train_terminal` → «Залізничний вокзал».
- `faq_title_abbreviated` «ЧаПи» is an internet abbreviation, read as a word → «Поширені запитання».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.
- `settings_voice_command_listening_prompt` and its description did not say what is announced → «Оголошувати, що програма слухає».

«ви ідете» → «ви йдете» in the 8 `directions_ahead_road_heading_*` and 8 `directions_along_heading_*` callouts. That is spelling only: the wording of the UK-G3 templates still waits for the reporter's notes.

Also changed: `callouts_streets_and_junctions_description` (now covers vehicles), `menu_manage_locale` «Мова та регіон», `first_launch_beacon_message_1` «Йдучи за його звуком», `menu_open_source_licenses`, `action_no_location` and `siri_desc_surroundings` «перебуваєте», `action_no_route_active` «не запущено», `first_launch_callouts_example_1` «Кафе» (as `osm_cafe`), `osm_toboggan` «Санна траса», `osm_surveillance`, `osm_water` «Водойма», `osm_pylon`, `osm_block`, `osm_religion`, `osm_contact_line` «Контактний провід», `osm_jersey_barrier`, `osm_multi`, `osm_pavillion`, and beach volleyball, motocross, climbing and paragliding names that differed for the same English.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Точка доступу» → «Табличка для виклику рятувальників»
- `osm_sun_protection` «Магазин засобів сонцезахисту» → «Майстерня маркіз і жалюзі»
- `osm_coffee` «Кав'ярня» → «Магазин кави»
- `osm_diving` «Місце для дайвінгу» → «Стрибки у воду»
- `osm_fireplace` «Камін» → «Магазин камінів»
- `osm_rigger` «Такелажник» → «Майстер вітрильного такелажу»
- `osm_food` «Заклад харчування» → «Продуктовий магазин»
- `osm_insulation` «Ізоляція» → «Утеплення будівель»
- `osm_airfield` «Аеродром» → «Військовий аеродром»
- `osm_transit` «Маршрут громадського транспорту» → «Лінія трамвая або метро»
- `osm_navigationaid` «Навігаційний засіб» → «Аеронавігаційний знак»
- `osm_training_area` «Тренувальна зона» → «Військовий полігон»
- `osm_signal` «Сигнал» → «Залізничний світлофор»
- `osm_energy` «Енергетична компанія» → «Магазин енергетичного обладнання»
- `osm_beach_resort` «Пляжний курорт» → «Обладнаний пляж»

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Система спостереження» → «Камера відеоспостереження»
- `osm_handicraft` «Магазин виробів ручної роботи» → «Реміснича майстерня»
- `osm_range` «Стрілецький полігон» → «Військовий стрілецький полігон»
- `osm_apartment` «Квартира» → «Апартаменти для відпочинку»
- `osm_chalet` «Шале» → «Будинок для відпочинку»
- `osm_covered_pavilion` «Критий павільйон» → «Навіс на опорах»
- `osm_multi` «Багатофункціональний майданчик» → «Багатофункціональний спортивний майданчик»
- `osm_turntable` «Поворотна платформа» → «Залізничний поворотний круг»
- `osm_forestry` «Лісове господарство» → «Лісництво»
- `osm_climbing_adventure` «Парк пригодницького скелелазіння» → «Мотузковий парк»
- `osm_educational_institution` «Освітній заклад» → «Офіс освітньої організації»
- `osm_free_flying` «Місце для безмоторного польоту» → «Майданчик для парапланеризму»
- `osm_vacant` «Порожнє приміщення» → «Порожній магазин»
- `osm_terminal` «Термінал» → «Термінал аеропорту»
- `osm_games` «Магазин ігор» → «Магазин настільних ігор»
- `osm_jeweller` «Ювелірний магазин» → «Ювелірна майстерня»
- `osm_retail` «Роздрібний магазин» → «Торгова будівля»
- `osm_music` «Музичний магазин» → «Магазин музичних записів»
- `osm_art` «Магазин мистецтва та художніх матеріалів» → «Магазин творів мистецтва»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Гемпширські ворота» → «Дротяні ворота».
- `osm_swing_gate` «Розпашні ворота» → «Поворотний шлагбаум».
- `directions_crossing_waterway` «Проїзд над %1$s» → «Ви над %1$s». «Проїзд» only fits driving, but this is also spoken on foot; «Ви над» suits walkers and passengers (the undeclined map name is the separate, already known UK-G3 problem).
- `directions_crossing_railway_generic` «Проїзд над залізницею» → «Ви над залізницею». «Проїзд» only fits driving, but this is also spoken on foot.
- `directions_going_under_railway` «Проїзд під %1$s» → «Ви під %1$s». «Проїзд» only fits driving, but this is also spoken on foot; keep symmetrical with directions_crossing_waterway.
- `directions_going_under_railway_generic` «Проїзд під залізницею» → «Ви під залізницею». «Проїзд» only fits driving, but this is also spoken on foot.

**2026-12-29 — kept as it is.** «напрямок: …» in `confect_name_to` was checked against C10 ("to" arrives) and kept: the reporter confirmed the label form (UK-G2). Worth asking whether another label would say that the path arrives.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Кран з питною водою» → «Водопровідний кран»
- `osm_paddle_tennis` «Корт для падл‑тенісу» → «Падел»
- `osm_9pin` «9-кегельний боулінг» → «Кегельбан»
- `osm_works` «Промислове підприємство» → «Завод»
- `osm_public` «Громадський об'єкт» → «Громадська будівля»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Місце ядерного вибуху» → «Місце ядерного випробування»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_rock` «Валун» → «Скеля»
- `osm_confectionery` «Кондитерський магазин» → «Магазин солодощів»
- `osm_frame` «Магазин рам» → «Багетна майстерня»
- `osm_model` «Магазин моделей» → «Магазин масштабних моделей»
- `osm_wreck` «Уламки» → «Затонуле судно»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_away_from_settlement`: «віддаляєтеся від %1$s, %2$s позаду вас» → «віддаляючись від %1$s, %2$s позаду вас». Heard as: You are travelling north-east on the M80 you are moving away from Cumbernauld, 1.3 km behind you.
- `action_no_route_active`: «Жоден маршрут не запущено» → «Жодного маршруту не запущено». Heard as: Understood as no route started, but plainly ungrammatical.
- `callouts_verbosity_set`: «Деталізація оголошень: %1$s» → «Рівень деталізації оголошень: %1$s». Heard as: Level of detail of announcements: a masculine 'Basic' with nothing to agree with.
- `directions_transit_stop_street_locality_bound` (and 2 like it): «%1$s, %2$s %3$s» → «%1$s, %2$s, %3$s». Heard as: The direction runs on from the stop or town name, and on into the landmark: "to the west near Roseberry Crescent".

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_cardinal_north_bound` (and 7 like it): «На північ» → «рух на північ». Heard as: To the north: where the stop lies, or where I should go.
- `directions_towards_settlement`: «напрямок: %1$s, за %2$s» → «попереду %1$s, за %2$s». Heard as: You are travelling north-east on the M80 direction: Cumbernauld, 1.6 km away, a label dropped into a sentence.
- `confect_name_joins`: «%1$s, що приєднується до %2$s і %3$s» → «%1$s між %2$s і %3$s». Heard as: A path that joins on to A and B.
- `directions_on_road_and_settlement_since` (and 1 like it): «На %1$s і поблизу %2$s, %3$s від %4$s» → «На %1$s, поблизу %2$s, %3$s після %4$s». Heard as: Near West End, 250 metres away from West End, as if contradicting itself.
- `directions_name_is_currently` (and 1 like it): «%1$s зараз: %2$s.» → «%1$s, відстань зараз: %2$s.». Heard as: Milngavie Library now: ..., as if news about the library itself.
- `osm_sports_field`: «Спортивне поле» → «Спортивний майданчик». Heard as: A literal "sports field", not the usual name for such a place.
- `action_item_not_found`: «Це вже не збережено в Soundscape» → «Цього вже немає серед збереженого в Soundscape». Heard as: This is already not saved, or: this time it failed to save.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. «На стежці між…», «через сходи», «одразу після стежки». The label «напрямок: Платформа» keeps the nominative, as decided in UK-G2. An AI choice, `unconfirmed`.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** «%2$s від вас» → «за %2$s від вас» in the two beacon-set callouts. AI, `unconfirmed`.
