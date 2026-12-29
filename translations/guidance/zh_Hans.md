# Chinese, Simplified (zh_Hans) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` (Weblate code `zh_Hans`, resource dir `values-zh-rCN`) |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | 2026-02-17 (Benjamin Lin, one Weblate edit) |
| Register | **Mixed**: «您» 312, «你» 46. See ZH-R1 |

Read with [`_common.md`](_common.md).

## Status of this file

There is one native-speaker touch. Benjamin Lin (`cecc87ab4`, 2026-02-17)
made a small edit: he tightened `settings_explanation` and rewrote the three
intersection-direction strings (ZH-G1). Everything else comes from AI passes
since 2026-02-08. The authored Siri phrases (`zh-Hans.lproj`) match the help
text. Questions: `docs/translation-questions/questions-zh_Hans.md` (Q1…Q9).

## Glossary

| English | Chinese | Status | Note |
|---|---|---|---|
| Callout | 提示 (54) / 播报 (56) | `unconfirmed` | **Split corpus** (C12). See ZH-T1 |
| Audio Beacon | 音频信标 | `unconfirmed` | |
| Marker | 标记点 | `unconfirmed` | |
| Waypoint | 航点 | `unconfirmed` | An aviation/marine term. Amap and Baidu say «途经点». See ZH-T2 |
| Landmarks | 地标 | `unconfirmed` | |
| Intersection | 路口 | `unconfirmed` | |
| Sleep / Snooze | 休眠 / 小睡 | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | 详细 / 简化 / 基本 / 静音 | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was 详细 / 平衡 / 简略 / 静音 |
| dead end | 死胡同 | `unconfirmed` | |
| goes left / right / ahead | 左转 / 右转 / 直行 | `unconfirmed` | Benjamin's wording. See ZH-G1 |

## Rules

### ZH-G1 — «左转» reads as "turn left" (`unconfirmed`, native speaker's own change)

Benjamin replaced «%s，向左延伸» ("…, extends to the left") with «%s，左转»
("…, turn left"), and did the same for right and ahead. C11 explains why an
instruction is wrong here: Soundscape describes which way each road *goes*
and never tells the user to turn. But «向左延伸» evidently sounded wrong to a
native ear. **Don't revert to it.** Ask for a third option that is both
natural and descriptive, such as «%s，通向左侧» or «%s在左侧». Record whatever
is decided under C8.

### ZH-R1 — «您» vs «你» (`unconfirmed`)

The 46 «你» are almost all in the newer Siri/voice-assistant strings
(`help_text_assistant_*`, `siri_desc_*`, `action_*`). The rest of the app
uses «您». Standardising on «您» is the obvious default, but spoken Siri
responses may be deliberately informal. Ask.

### ZH-T1 — Callout: «提示» or «播报» (`unconfirmed`)

The settings say «提示» («允许提示», «提示详细程度»), and the help/Siri text says
«自动播报». «播报» (announce/broadcast) is what Chinese navigation apps use
for spoken guidance. Pick one.

### ZH-T2 — Waypoint «航点» (`unconfirmed`)

34 occurrences. «途经点» is the consumer-map term (C1). The Siri route choices
in `Localizable.xcstrings` would move with it.

### ZH-C1 — Siri phrases are Chinese and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

Nothing yet. «向左延伸» is effectively rejected by Benjamin's edit. Record it
here once ZH-G1 is settled.

## Open questions

1. Intersections: «%s，左转» sounds like an instruction. Which is better:
   «%s，通向左侧», «%s在左侧», or something else? (ZH-G1)
2. «您» or «你»? (ZH-R1)
3. Callout: «提示» or «播报»? (ZH-T1)
4. Waypoint: «航点» or «途经点»? (ZH-T2)
5. «通往%2$s的%1$s» for "path to Moor Road" (since 2026-12-29; was «%1$s到%2$s», heard as
   "from the path to Moor Road"): clear and natural? (C10)
6. Siri phrases «Soundscape 周围 / 路线 / 信标…»: natural to say?
7. Beacon «音频信标»: natural? (AI-only term, asked for confirmation)
8. **The four detail levels** (详细 / 简化 / 基本 / 静音), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
9. Anything else.

## Provenance

**2026-02-08 → 2026-09-24 — AI passes**, plus one native edit
(`cecc87ab4`, Benjamin Lin, 2026-02-17).
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 25 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Beacon styles translated (Dave's decision, as for Romanian): 闪耀、微光、触感、叮、掉落、信号、木槌, all `unconfirmed`. In the Siri example, «Soundscape 周围 周围» repeats because the group and the option share a name in the iOS phrases. Uploaded live.

**2026-09-29 — full review.** 5 fixes. Home buttons «我的周围»/«我的前方» → «周围»/«前方», the names in the help page titles, 17 help and tour strings and the Siri phrases (the labels lose the two-line break). «原始模式» → «经典模式», the setting's label. «*取消静音信标按钮*» → «*取消静音信标*按钮» (2). Live strings re-checked before upload; uploaded with `--skip-validate` and verified live. **Held:** ZH-G1, ZH-R1, ZH-T1, ZH-T2.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 23 flagged, 18 applied in `0af603716`. Findings: `translations/review/2026-09-30-all-languages/zh_Hans-findings.json`.
Most serious fixed:
- `faq_when_to_use_soundscape_answer`: First testimonial mistranslated: English is "got off the bus and headed off in the wrong direction", target says "got off the wrong bus" (下错公交车).
- `confect_name_to_via`: Same C10 from–to problem as confect_name_to, plus stray spaces around the placeholders;
- `confect_name_via`: «%1$s经由%2$s» reads as a clause ("Path goes via X") rather than a way description;
Held for a person: `confect_name_to` (reviewer: Open question).

**2026-11-27 — full review, no speaker involved.** All 1697 units read by `/translation-review`; 29 flagged, 27 applied. Most serious: `directions_generic_train`/`_tram` named the vehicle where the note asks for the line, so travel callouts said «沿列车向北行驶»; the eight `directions_along_facing_*` strings («在%1$s上面向北») ran together as «上面» ("above") and now read «在%1$s上，面朝北»; two help strings said «路由您自己选», heard as «路由» ("routing"); `osm_adult_gaming_centre` «成人游戏中心» suggested sexual content and `osm_nightclub` «夜总会» a hostess venue. Left for a human: `help_config_voices_content_ios` keeps the iOS Settings path in English (quote the zh-Hans iOS labels from applelocalization.com), and `siri_short_detail` «详细» is the same word as the Detailed level («详细程度» suggested) but feeds the Siri catalog via `scripts/generate-ios-siri-strings.py`, so change it with the Siri phrases (ZH-C1).

**2026-12-28 — `osm_track`, no speaker involved.** «跑道» → «土路». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was the same word as Running Track, and also a runway. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 25 flagged, 24 applied. All word choices are AI, `unconfirmed`. Most serious:
- Speech errors: «已停止监听» suggests eavesdropping → «已停止聆听», matching «正在聆听».
- `menu_main_menu` «顶层菜单» → «主菜单», the name used elsewhere, with its quote in the audio menu help.
- `osm_boatyard` «船坞» was the same as Dock → «船艇修造厂»; `osm_variety_store` was the same as General Store → «平价百货店»; `osm_pitch_running` / `osm_running` «跑道» is also a runway → «跑步道»; `osm_contact_line` → «接触网».

Words made consistent: home screen «主屏幕», spaces around "Soundscape" in Chinese text, Wi-Fi. Also changed: `menu_manage_locale` «语言和地区», "four quadrants" → «四个方向», `osm_health_food`, and athletics track, motocross, paragliding and estate agent names that differed for the same English.

Left for a speaker:
- `osm_service_road` «辅路» is mostly a frontage road beside a main road; the English covers access roads and alleys. «内部道路»? It is also in the callout detail description and help.
- Do the travel callouts sound like descriptions now that they begin «正在» (since 2026-12-29; a blind reader heard «向北行驶» as an instruction, C11)?

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_music` «乐器店» → «唱片店»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «出入口» → «救援定位牌»
- `osm_sun_protection` «防晒用品店» → «遮阳篷店»
- `osm_coffee` «咖啡店» → «咖啡豆店»
- `osm_diving` «潜水场» → «跳水池»
- `osm_fireplace` «壁炉» → «壁炉店»
- `osm_craft` «手工艺品店» → «手工材料店»
- `osm_rigger` «索具工» → «帆船索具工»
- `osm_insulation` «隔热材料» → «隔热工程公司»
- `osm_airfield` «飞机场» → «军用机场»
- `osm_transit` «公共交通线路» → «有轨电车或地铁线路»
- `osm_navigationaid` «助航标志» → «航空助航标志»
- `osm_training_area` «训练场» → «军事训练场»
- `osm_signal` «信号灯» → «铁路信号机»
- `osm_energy` «能源公司» → «能源设备店»
- `osm_beach_resort` «海滨度假村» → «海滨浴场»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_terminal` «客运站» → «航站楼». The current text means a coach or passenger transport station; this is an airport terminal building.
- `osm_climbing_adventure` «攀岩探险» → «高空绳索乐园». The current text means rock-climbing adventure; this is an adventure park with rope walks and wires.
- `osm_games` «游戏店» → «桌游店». The current text is normally understood as video games; this shop sells board and card games.
- `osm_art` «美术用品店» → «艺术品店». The current text is a shop for art supplies; this shop sells works of art.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «监控» → «监控摄像头»
- `osm_handicraft` «手工艺品店» → «手工艺工坊»
- `osm_range` «射击场» → «军事靶场»
- `osm_apartment` «公寓» → «度假公寓»
- `osm_covered_pavilion` «有顶凉亭» → «顶棚»
- `osm_forestry` «林业» → «林业办公室»
- `osm_educational_institution` «教育机构» → «教育机构办公室»
- `osm_free_flying` «自由飞行区» → «滑翔伞场地»
- `osm_vacant` «空置场所» → «空置店铺»
- `osm_jeweller` «珠宝店» → «珠宝工坊»
- `osm_retail` «零售店» → «商铺楼»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «汉普郡门» → «铁丝网门».
- `osm_swing_gate` «摆动门» → «平开式栏杆».
- `osm_horse_stile` «马匹通道» → «可跨越矮栏».
- `osm_sally_port` «出击门» → «双重安全门». A literal copy of the English that listeners won't recognise; this is a secure controlled entrance with two sets of doors.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «公共设施» → «公共建筑»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «核爆地点» → «核试验场»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_busway` «公交专用道» → «公交专用路»
- `osm_playground` «游乐场» → «儿童游乐场»
- `osm_information_point` «信息点» → «问讯处»
- `osm_tomb` «墓» → «陵墓»
- `osm_kiln` «窑» → «窑炉»
- `osm_weir` «堰» → «拦河堰»
- `osm_waste_disposal` «废物处理站» → «垃圾投放点»
- `osm_watchmaker` «钟表店» → «钟表维修店»
- `osm_beverages` «饮品店» → «瓶装饮料店»
- `osm_pasta` «意面店» → «意面食材店»
- `osm_toboggan` «平底雪橇» → «雪橇滑道»
- `osm_bobsleigh` «有舵雪橇» → «雪车赛道»
- `osm_hockey` «曲棍球» → «曲棍球或冰球场»
- `osm_upholsterer` «家具装饰师» → «沙发翻新店»
- `osm_ev_charging` «电动车充电站» → «电动汽车充电站»
- `osm_gambling` «赌场» → «博彩场所»
- `osm_memorial` «纪念地» → «纪念物»
- `osm_studio` «工作室» → «演播室»
- `osm_pavillion` «体育馆» → «运动场更衣室»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_ahead_road_heading_n` (and 23 like it): «前方 %1$s，向北前行» → «前方 %1$s，您正在向北前行». Heard as: Proceed north (an instruction).
- `directions_traveling_n` (and 16 like it): «向北行驶» → «正在向北行驶». Heard as: Drive north along the M80 (a driving instruction).
- `confect_name_to`: «%1$s到%2$s» → «通往%2$s的%1$s». Heard as: just crossed the path and got to New pathway.
- `confect_name_to_dead_end` (and 5 like it): «%1$s，尽头不通» → «尽头不通的%1$s». Heard as: A road, its end is blocked, so turn left (or: turn left into a dead end).
- `directions_on_road_and_settlement_since`: «在%1$s，接近%2$s，距%4$s已行驶%3$s» → «在%1$s上，在%2$s附近，离开%4$s后已行驶%3$s». Heard as: approaching West End, yet 250 metres from or past it.

Left for a speaker, or for code:
- `directions_name_goes_left`, `_right` and `_continues_ahead` are Benjamin Lin's wording. «左转», «右转» and «直行» were heard as orders to turn or go on. Would «%1$s，在左侧» be better?

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_on_road_and_settlement` (and 2 like it): «在%1$s，接近%2$s» → «在%1$s上，在%2$s附近». Heard as: approaching Milngavie.
- `directions_on_road` (and 1 like it): «在%1$s» → «在%1$s上». Heard as: at Main Street, sounds unfinished.
- `confect_name_via`: «经由%2$s的%1$s» → «要经过%2$s的%1$s». Heard as: the path by way of steps... to where?.
- `osm_shelter`: «遮蔽处» → «避雨亭». Heard as: a place to hide or take cover.
- `action_route_started`: «正在启动%1$s» → «正在开始路线%1$s». Heard as: launching something called "To the library".
- `action_no_route_active`: «没有正在播放的路线» → «没有正在进行的路线». Heard as: no route is being played, like music.
