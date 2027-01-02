# Thai (th) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | «คุณ» (438), polite and neutral, `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Thai.** It has been AI-only since
2026-08-22. The authored Siri phrases (`iosApp/iosApp/th.lproj/AppShortcuts.strings`)
match the help text. The main risk is two detail levels that sound too alike.
Questions: `docs/translation-questions/questions-th.md` (Q1…Q8).

## Glossary

| English | Thai | Status | Note |
|---|---|---|---|
| Callout | การแจ้งเตือน(ด้วยเสียง) | `unconfirmed` | 67. «การแจ้งเตือน» is also Android's word for notifications. See Q1 |
| Audio Beacon | บีคอนเสียง | `unconfirmed` | |
| Marker | หมุด | `unconfirmed` | "Pin". Natural |
| Waypoint | จุดผ่านทาง | `unconfirmed` | |
| Landmarks | จุดสังเกต | `unconfirmed` | |
| Intersection | ทางแยก | `unconfirmed` | |
| Sleep / Snooze | สลีป / สนูซ | `unconfirmed` | Loanwords (C12) |
| Detailed / Simplified / Essential / Silent | ละเอียด / แบบง่าย / เฉพาะที่สำคัญ / เงียบสนิท | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was ละเอียด / สมดุล / **เงียบ / เงียบสนิท** |
| dead end | ทางตัน | `unconfirmed` | |

## Rules

### TH-T1 — Quiet and Silent share a root (`unconfirmed`)

«เงียบ» (quiet) vs «เงียบสนิท» (completely quiet). This is the Polish PL-T1
problem again, and worse, because one is a prefix of the other. English
"Quiet" means *fewer* callouts, not almost no sound. «กระชับ» or «สั้น»
("brief", like mr/te/ur/ko) would separate them. 14 strings contain
«เงียบ»: the two level names, `callouts_verbosity_description`,
`action_no_such_callout_detail`, the `help_text_automatic_callouts_*` and
`help_text_assistant_commands*` help, and three FAQ entries. Some of these
use «เงียบ» in its ordinary sense (`faq_tip_beacon_quiet`,
`help_text_remote_control_how`), so check each one before sweeping (C5). `Localizable.xcstrings` has no Thai level
names (checked 2026-09-24), so nothing outside Weblate moves.

### TH-C1 — Siri phrases are Thai and live outside Weblate (`agreed`)

The same coupling as FR-C1: a phrase change must land in `th.lproj`, in
`Localizable.xcstrings` and in the two `help_text_assistant_*_ios` strings.

## Rejected

Nothing yet.

## Open questions

1. Callout «การแจ้งเตือน»: confused with phone notifications?
2. The four detail levels (ละเอียด / แบบง่าย / เฉพาะที่สำคัญ / เงียบสนิท), renamed 2026-09-30 (C22), which also ends the «เงียบ» / «เงียบสนิท» clash: clear by ear? (TH-T1)
3. Waypoint «จุดผ่านทาง»: natural?
4. Sleep/Snooze «สลีป» / «สนูซ»: understood?
5. Siri phrases «Soundscape รอบตัว / เส้นทาง / บีคอน…»: natural to say?
6. Is «คุณ» right?
7. Beacon «บีคอนเสียง»: natural? (AI-only term, asked for confirmation)
8. Anything else.

## Provenance

**2026-08-22 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-29 — Stale beacon FAQ fixed (C16).** `faq_how_to_use_beacon_answer` had been translated from an older English. Three passages were replaced to match the current source:
- the sailboat-tacking sentence, now "you may still need to make navigation choices along the way to work around obstacles";
- "turn the phone slowly", now "slowly turn in a circle";
- "the lighthouse metaphor … has natural implications", now "This design has a few natural results".

The extra *…* pair around the "tacks" word went with the sentence. The rest of the text was left unchanged. The new wording is `unconfirmed`. Found by a cross-language check after the bg/hr reviews. Uploaded and verified live.

**2026-09-29 — full review.** 5 fixes. «รายละเอียดสถานที่» → «รายละเอียดตำแหน่ง», the screen title (3 strings); «*ปุ่มเปิดเสียงบีคอน*» → «ปุ่ม *เปิดเสียงบีคอน*» (2). Live strings re-checked before upload; uploaded with `--skip-validate` and verified live. **Held:** TH-T1.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 21 flagged, 20 applied in `aa8ef5cbe`. Findings: `translations/review/2026-09-30-all-languages/th-findings.json`.
Most serious fixed:
- `directions_away_from_settlement`: %2$s is a distance ("away from Strathblane, 5.0 km behind you");
- `directions_name_is_currently`: %2$s is a distance plus direction ("700 metres, north west");
- `directions_name_is_currently_street_address`: Same sentence as directions_name_is_currently (translator note asks to keep them consistent);
Also changed the same day:
- `7ca86e582`: `new_version_info_details` got the English paragraph breaks back, which the release-notes dialog now splits Thai on.

**2026-09-30 — `osm_path` no longer shares the Routes word.** It said «เส้นทางเดิน», the same word as `routes_title`, so a footpath sounded like a route. Now «ทางเดิน», a footpath word (AI choice, `unconfirmed`). The English comment now says Path means a footpath and must not share a word with Routes.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «ทางรถไฟ» / «ทางรถราง», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 5 flagged, all applied in `7cb8e97de`. Garages «อู่ซ่อมรถ» (a repair workshop, same as `osm_car_repair`) → «โรงจอดรถ»; trade shop «ร้านค้าทั่วไป» (general store) → «ร้านวัสดุก่อสร้าง»; tax office read as the revenue department → «สำนักงานที่ปรึกษาภาษี». `callouts_streets_and_junctions_description` said "the road you are walking on", which excludes travel → «ถนนที่คุณอยู่». `voice_cmd_not_recognized` said the list would be «แสดง» (shown); it is read aloud → «บอก». All AI choices, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 15 flagged, 15 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_track` «ลู่แข่ง» → «ทางลูกรัง». The app speaks it for unnamed farm and forest tracks (`highway=track`), and the old word was a racing or running track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day.
- `osm_beacon` «ทุ่นสัญญาณนำทาง» was a floating buoy → «สัญญาณนำทาง»; `osm_hardware` «ร้านฮาร์ดแวร์» suggested computer hardware → «ร้านขายเครื่องมือช่าง»; `osm_music` said "musical instrument shop", which is another string → «ร้านขายแผ่นเพลง».
- `osm_information_tactile_map` / `_model` could be taken for a touchscreen → «แผนที่นูนสำหรับสัมผัส», «แบบจำลองสำหรับสัมผัส».
- `directions_transit_stop_with_landmark` «สำหรับ» ("intended for") → «ใกล้».

Words made consistent: marking a place is «ปักหมุด» (not «ทำเครื่องหมาย»), and callouts are «แจ้งเตือน» (not «ประกาศ»). Also changed: `osm_shopping_mall` «ศูนย์การค้า» and `osm_stadium` «สนามกีฬาขนาดใหญ่» (shared words with department store and sports field), `osm_bowls` «โบลส์สนามหญ้า». Nothing new left for a speaker.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_paragliding` «พื้นที่ร่อนร่มบิน» → «จุดร่มร่อน»
- `osm_pitch_climbing` «ลานปีนผา» → «พื้นที่ปีนผา»
- `osm_dock` «ท่าเทียบเรือ» → «อู่เรือ»
- `first_launch_callouts_example_1` «คาเฟ่» → «ร้านกาแฟ»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «จุดเข้าถึง» → «ป้ายระบุตำแหน่งฉุกเฉิน»
- `osm_sun_protection` «ร้านอุปกรณ์กันแดด» → «ร้านกันสาดและมู่ลี่»
- `osm_coffee` «ร้านกาแฟ» → «ร้านขายเมล็ดกาแฟ»
- `osm_diving` «ดำน้ำ» → «กระโดดน้ำ»
- `osm_fireplace` «เตาผิง» → «ร้านเตาผิง»
- `osm_craft` «ร้านงานฝีมือ» → «ร้านอุปกรณ์งานฝีมือ»
- `osm_chemist` «ร้านเภสัชกรรม» → «ร้านขายของใช้ส่วนตัว»
- `osm_rigger` «ช่างติดตั้งอุปกรณ์ยก» → «ช่างติดตั้งเสาและเชือกเรือใบ»
- `osm_rc_car` «รถบังคับวิทยุ» → «สนามรถบังคับวิทยุ»
- `osm_beauty` «ร้านความงาม» → «ร้านเสริมสวย»
- `osm_food` «ร้านจำหน่ายอาหาร» → «ร้านขายอาหารและของชำ»
- `osm_insulation` «ฉนวนกันความร้อน» → «ช่างติดตั้งฉนวนกันความร้อน»
- `osm_airfield` «สนามบินขนาดเล็ก» → «สนามบินทหาร»
- `osm_tea` «ร้านชา» → «ร้านขายใบชา»
- `osm_transit` «เส้นทางขนส่งสาธารณะ» → «ทางรถรางหรือรถไฟฟ้าใต้ดิน»
- `osm_navigationaid` «เครื่องช่วยเดินเรือ» → «เครื่องช่วยเดินอากาศ»
- `osm_training_area` «พื้นที่ฝึกซ้อม» → «พื้นที่ฝึกทหาร»
- `osm_signal` «สัญญาณ» → «สัญญาณรถไฟ»
- `osm_energy` «บริษัทพลังงาน» → «ร้านอุปกรณ์พลังงาน»
- `osm_beach_resort` «รีสอร์ตชายหาด» → «ชายหาดที่มีสิ่งอำนวยความสะดวก»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_pylon` «เสาไพลอน» → «เสาไฟฟ้าแรงสูง». The loanword suggests a tall advertising sign or a bridge pylon; the everyday name for a power-line tower is the high-voltage pole.
- `osm_surveillance` «จุดเฝ้าระวัง» → «กล้องวงจรปิด». Current text means a watch or monitoring point; the feature is a CCTV camera.
- `osm_adult_gaming_centre` «ศูนย์เกมสำหรับผู้ใหญ่» → «ร้านตู้เกมพนัน». Current text says 'games centre for adults' and gives no hint of gambling machines.
- `osm_paddle_tennis` «พาเดิลเทนนิส» → «สนามพาเดล». Current text names North American paddle tennis; the comment says these are padel courts, called สนามพาเดล elsewhere.
- `osm_climbing_adventure` «กิจกรรมปีนผา» → «สวนผจญภัยไต่เชือก». Current text means rock-climbing activity; the feature is a rope-walk adventure park.
- `osm_vacant` «พื้นที่ว่าง» → «ร้านค้าว่าง». Current text means empty space or free area; the feature is an empty, closed shop.
- `osm_games` «ร้านเกม» → «ร้านขายบอร์ดเกม». Current text is the everyday Thai name for a computer gaming cafe; this shop sells board and card games.
- `osm_bunker_silo` «ไซโลเก็บพืชผล» → «บ่อหมักหญ้าอาหารสัตว์». Current text is heard as a tower silo for crops, which the comment rules out; this is an open-topped silage store.
- `osm_forestry` «พื้นที่ป่าไม้» → «สำนักงานป่าไม้». Current text means a forest area; the comment says it is a forestry office, not the forest.
- `osm_wreck` «ซากยานพาหนะ» → «ซากเรือ». Current text means a wrecked vehicle; the feature is a shipwreck.
- `osm_sally_port` «ประตูทางออกลับ» → «ประตูนิรภัยสองชั้น». Current text means a secret exit door; this is a secure controlled entrance with two sets of doors.
- `osm_health_food` «ร้านอาหารเพื่อสุขภาพ» → «ร้านขายสินค้าเพื่อสุขภาพ». Current text is heard as a restaurant serving healthy food; it is a shop for health food and supplements.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_handicraft` «ร้านหัตถกรรม» → «โรงงานหัตถกรรม»
- `osm_range` «สนามยิงปืน» → «สนามยิงปืนทหาร»
- `osm_apartment` «อพาร์ตเมนต์» → «ห้องพักตากอากาศ»
- `osm_covered_pavilion` «ศาลา» → «หลังคาคลุม»
- `osm_multi` «อเนกประสงค์» → «สนามกีฬาอเนกประสงค์»
- `osm_turntable` «แท่นหมุน» → «วงเวียนกลับรถจักร»
- `osm_educational_institution` «สถาบันการศึกษา» → «สำนักงานองค์กรการศึกษา»
- `osm_free_flying` «พื้นที่กีฬาการบินอิสระ» → «จุดร่มร่อน»
- `osm_terminal` «อาคารผู้โดยสาร» → «อาคารผู้โดยสารสนามบิน»
- `osm_jeweller` «ร้านเครื่องประดับ» → «ร้านทำเครื่องประดับ»
- `osm_retail` «ร้านค้าปลีก» → «อาคารร้านค้า»
- `osm_beacon` «สัญญาณนำทาง» → «สัญญาณนำทางเรือ»
- `osm_art` «ร้านศิลปะ» → «ร้านขายงานศิลปะ»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «ประตูแบบแฮมป์เชียร์» → «ประตูรั้วลวด».
- `osm_swing_gate` «ประตูบานสวิง» → «ไม้กั้นแบบเปิดด้านข้าง».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «สิ่งอำนวยความสะดวกสาธารณะ» → «อาคารราชการ»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_entrance_with_destination` «%1$s %2$s» → «%2$s %1$s»
- `osm_entrance_named_with_destination` «%1$s %2$s จาก %3$s» → «%2$s %1$s จาก %3$s»
- `osm_information` «ป้ายข้อมูล» → «จุดข้อมูลนักท่องเที่ยว»
- `osm_highway_ramp` «ทางลาดเชื่อมทางหลวง» → «ทางเชื่อมเข้าออกทางหลวง»
- `osm_cliff_diving` «กระโดดหน้าผา» → «กระโดดน้ำจากหน้าผา»
- `osm_antiques` «ร้านของเก่า» → «ร้านขายของโบราณ»
- `osm_confectionery` «ร้านขนมหวาน» → «ร้านลูกกวาด»
- `osm_appliance` «ร้านเครื่องใช้ในครัวเรือน» → «ร้านเครื่องใช้ไฟฟ้า»
- `osm_electronics` «ร้านเครื่องใช้ไฟฟ้า» → «ร้านอุปกรณ์อิเล็กทรอนิกส์»
- `osm_consumer_electronics_store` «ร้านเครื่องใช้ไฟฟ้า» → «ร้านอุปกรณ์อิเล็กทรอนิกส์»
- `osm_pavillion` «ศาลา» → «อาคารข้างสนามกีฬา»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_name_goes_left` (and 2 like it): «%1$s, ไปทางซ้าย» → «%1$s, อยู่ทางซ้าย». Heard as: Path to Lennox Park: go left (an order).
- `directions_ahead_road` (and 8 like it): «ข้างหน้า %1$s» → «ข้างหน้าคือ %1$s». Heard as: I am in front of Haymarket; with a direction added, it is unclear who or what is heading west.
- `directions_crossing_waterway` (and 3 like it): «ผ่านเหนือ %1$s» → «กำลังผ่านด้านบนของ %1$s». Heard as: Passing to the north of the railway, or passing over it.
- `directions_facing_n` (and 15 like it): «หันหน้าไปทางทิศเหนือ» → «คุณกำลังหันหน้าไปทางทิศเหนือ». Heard as: Turn and face north (an order).
- `osm_lawyer`: «ทนายความ» → «สำนักงานทนายความ». Heard as: A lawyer (a person) is 20 metres away.
- `directions_on_road_and_settlement` (and 2 like it): «บน %1$s และใกล้ %2$s» → «บน %1$s ใกล้ %2$s». Heard as: On the road linking a car park and Station Road and (a third thing) near Orchardhill; in the longer string, near Orchard Park for 0.3 km.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_relative_after`: «บน %1$s หลังจาก %2$s» → «บน %1$s เพิ่งผ่าน %2$s». Heard as: On the path…, after (at a later time than) the path to New pathway.
- `stationary_on_way`: «ไม่เคลื่อนที่บน %1$s» → «คุณหยุดอยู่บน %1$s». Heard as: Not moving on Main Street: a technical status, and it isn't clear what isn't moving.
- `directions_generic_train` (and 1 like it): «ทางรถไฟ» → «เส้นทางรถไฟ». Heard as: On the tram track, as if standing on it.
- `confect_name_to_dead_end` (and 1 like it): «%1$s ไปยังทางตัน» → «%1$s ซึ่งเป็นทางตัน». Heard as: A road that goes to some dead end, as if that were a destination.
- `osm_shelter`: «ที่พักคอย» → «ที่หลบแดดหลบฝน». Heard as: A place to stay and wait; also the name of the Covid isolation centres.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `action_no_route_active` «ไม่มีเส้นทางที่กำลังเล่นอยู่» → «ไม่มีเส้นทางที่ใช้งานอยู่», matching the no-beacon callout: a route is not "played". AI, `unconfirmed`.
