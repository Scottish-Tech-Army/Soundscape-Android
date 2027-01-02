# Vietnamese (vi) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | «bạn» (433), the standard for apps, `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Vietnamese.** It has been AI-only since
2026-08-21. There is one `agreed` meaning defect (VI-G1) and one term with
the wrong sense (VI-T1). Questions: `docs/translation-questions/questions-vi.md` (Q1…Q8).

## Glossary

| English | Vietnamese | Status | Note |
|---|---|---|---|
| Callout | thông báo (âm thanh) | `unconfirmed` | 102. Also means system notification |
| Audio Beacon | Đèn hiệu âm thanh | `unconfirmed` | **«đèn» = lamp**. See VI-T1 |
| Marker | Điểm đánh dấu | `unconfirmed` | |
| Waypoint | Điểm dừng | `unconfirmed` | "Stop". Matches what uk chose via Google Maps (C1) |
| Landmarks | Điểm mốc | `unconfirmed` | |
| Intersection | giao lộ | `unconfirmed` | |
| Sleep / Snooze | Ngủ / Tạm nghỉ | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Chi tiết / Đơn giản / Thiết yếu / Im lặng | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Chi tiết / Cân bằng / Yên tĩnh / Im lặng |
| dead end | đường cụt | `unconfirmed` | |
| Traveling / Heading | Di chuyển / Đang đi | `unconfirmed` | Still two different verbs. Heading was «Đi bộ» (`agreed`) until 2026-12-29: a blind reader heard «Đi bộ hướng Bắc» as "walk north" (C11). Dave approved the change; no speaker has heard it |

## Rules

### VI-G1 — "goes left" became "turn left" (`agreed` defect, `unconfirmed` wording)

`directions_name_goes_left` «%1$s, rẽ trái» is an instruction. See
`_common.md` C11. Candidates: «%1$s, đi về bên trái», «%1$s ở bên trái».
It's two strings: `_goes_left` «rẽ trái» and `_goes_right` «rẽ phải». `_continues_ahead`
«tiếp tục phía trước» is already descriptive.

### VI-T1 — Beacon «Đèn hiệu» is a light (`unconfirmed`)

C12. 116 occurrences, so ask first. Candidates: «tín hiệu âm thanh»,
«âm báo hướng».

### VI-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

## Rejected

Nothing yet.

## Open questions

1. Intersection descriptions: «%1$s, ở bên trái» since 2026-12-29 (was «rẽ trái», "turn left").
   Clear and natural? (VI-G1)
2. Beacon «Đèn hiệu âm thanh»: odd for a sound? (VI-T1)
3. Waypoint «Điểm dừng»: natural? (The waypoint uses of «điểm mốc», which is also the Landmarks word, were unified to «điểm dừng» on 2026-09-29.)
4. Callout «thông báo»: confused with phone notifications?
5. Snooze «Tạm nghỉ»: clear?
6. Is «bạn» right?
7. **The four detail levels** (Chi tiết / Đơn giản / Thiết yếu / Im lặng), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-29 — full review.** 15 fixes. Waypoint «điểm mốc» (the Landmarks word) and Route «tuyến đường» in 5 strings → «điểm dừng», «lộ trình». Help names now match the labels («Chi tiết vị trí», «Quản lý thông báo thoại», «Bật tiếng đèn hiệu», «Phương tiện công cộng»). `faq_tip_beacon_quiet` «sẽ im lặng» → «sẽ nhỏ đi». Three hints lower-cased. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live. **Held:** VI-G1.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 200 flagged, 197 applied in `99fbc6402`. Findings: `translations/review/2026-09-30-all-languages/vi-findings.json`.
Most serious fixed:
- `search_synonyms_taxi`: «xe ôm» (motorbike taxi) does not use taxi stands, so searching it returns taxi ranks
- `faq_when_to_use_soundscape_answer`: The user testimonials lost their quotation marks, so they read as the app speaking about itself ("Soundscape helped me…");
- `help_text_creating_markers_content_1`: UI name does not match the button label «Lưu làm điểm đánh dấu» (Vietnamese labels are sentence case)

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «tuyến đường sắt» / «tuyến tàu điện», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 17 flagged, all applied in `7744d0a91`. Help text: `help_basics_direction` «giữ thêm điện thoại» read as "hold an extra phone" → «đồng thời giữ điện thoại nằm phẳng»; `help_text_remote_control_original` «điểm dừng trước khi bạn» ("the stop before you") → «điểm dừng trước đó»; `faq_road_names_answer` now says one road left and one right. Five labels were title case (`first_launch_change_language`, `faq_title`, `battery_optimization_title`, `menu_media_controls`, `settings_theme_light_dark`) → sentence case, and `help_text_remote_control_modes` quotes the new label. Restored the quotes around the marker name in `universal_links_marker_share_message`; the medical disclaimer's «hiển thị» (displayed) → «cung cấp». OSM: landmark «Địa danh» (a place name) → «Điểm mốc» (glossary), gambling arcade read as adult content → «Khu trò chơi điện tử có thưởng», trade shop, skating rink (not only roller), planetarium «Cung thiên văn», tinsmith. All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track`, no speaker involved.** «Đường đua» → «Đường đất». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was the same words as Raceway. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 47 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_ahead_road` and its eight `_heading_*` strings: «Phía trước %1$s» means "in front of X" → «Phía trước là %1$s».
- «giữ thêm điện thoại» ("hold an extra phone") was still in three help answers → «đồng thời giữ điện thoại nằm phẳng». Flat is «nằm phẳng», not «nằm ngang» (sideways).
- `sleep_wake_on_leave` «Thức dậy khi rời đi» told the user to wake up → «Đánh thức khi rời đi», also where the help quotes it.
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` had English word order → a comma between the two names.
- `osm_observatory` «Đài quan sát» is a lookout → «Đài thiên văn»; `osm_escape_game` read as an emergency exit → «Phòng trò chơi thoát hiểm»; `osm_tax` read as the government tax office → «Văn phòng tư vấn thuế»; `osm_boatyard` was a shipyard → «Xưởng đóng và sửa thuyền».

Words made consistent: `menu_manage_callouts` is now «Quản lý thông báo âm thanh» (was «thông báo thoại»), also in the help; «điểm dừng xe buýt», «màn hình chính», «ki-lô-mét», Wi-Fi, and sentence case in four labels. Also changed: `osm_assembly_point`, `osm_access_point`, `osm_pylon`, `osm_water`, `osm_fuel`, `osm_netball`, `osm_golf_course`, and motocross, climbing and paragliding names that differed for the same English. VI-G1 («rẽ trái/phải») still waits on Q1.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_music` «Cửa hàng nhạc cụ» → «Cửa hàng băng đĩa nhạc»
- `osm_lifeguard_base` «Trạm cứu hộ» → «Trạm nhân viên cứu hộ»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Điểm tiếp cận» → «Biển báo vị trí cứu hộ»
- `osm_sun_protection` «Cửa hàng chống nắng» → «Xưởng làm mái hiên và rèm che nắng»
- `osm_coffee` «Quán cà phê» → «Cửa hàng cà phê hạt»
- `osm_diving` «Lặn» → «Nhảy cầu»
- `osm_fireplace` «Lò sưởi» → «Cửa hàng lò sưởi»
- `osm_craft` «Cửa hàng đồ thủ công» → «Cửa hàng nguyên liệu làm đồ thủ công»
- `osm_chemist` «Hiệu thuốc» → «Cửa hàng hóa mỹ phẩm»
- `osm_rigger` «Thợ dựng giàn» → «Xưởng lắp dây buồm»
- `osm_rc_car` «Xe điều khiển từ xa» → «Đường đua xe điều khiển từ xa»
- `osm_insulation` «Cách nhiệt» → «Nhà thầu cách nhiệt»
- `osm_airfield` «Sân bay nhỏ» → «Sân bay quân sự»
- `osm_transit` «Tuyến giao thông công cộng» → «Đường tàu điện hoặc tàu điện ngầm»
- `osm_navigationaid` «Thiết bị hỗ trợ hàng hải» → «Thiết bị dẫn đường hàng không»
- `osm_training_area` «Khu vực huấn luyện» → «Khu huấn luyện quân sự»
- `osm_signal` «Tín hiệu» → «Tín hiệu đường sắt»
- `osm_energy` «Công ty năng lượng» → «Cửa hàng thiết bị năng lượng»
- `osm_beach_resort` «Khu nghỉ dưỡng bãi biển» → «Bãi tắm có dịch vụ»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_terminal` «Bến» → «Nhà ga sân bay». «Bến» alone is a bus station or boat landing, not an airport terminal.
- `osm_climbing_adventure` «Leo núi mạo hiểm» → «Khu vui chơi đu dây mạo hiểm». Says 'extreme mountaineering', but it is a rope and wire adventure park.
- `osm_garage` «Ga-ra ô tô» → «Nhà để ô tô». «Ga-ra ô tô» is the everyday word for a car repair workshop, which the comment rules out.
- `osm_garages` «Ga-ra ô tô» → «Dãy nhà để ô tô». «Ga-ra ô tô» is the everyday word for a car repair workshop, not a row of lock-up garages.
- `osm_waste_disposal` «Nơi xử lý rác thải» → «Điểm tập kết rác». Says a place where waste is treated or processed; this is where people bring household rubbish to large bins.
- `osm_bunker_silo` «Silo chứa» → «Hố ủ thức ăn gia súc». Same name as the tower Silo, which the comment rules out; this is an open-topped store for silage.
- `osm_kent_carriage_gap` «Khe chắn xe ngựa Kent» → «Hàng cọc chắn ô tô». Says a gap that blocks horse carriages, the opposite: the posts let carriages through and stop cars.
- `osm_turnstile` «Cửa xoay» → «Cổng xoay». «Cửa xoay» is a revolving door in a building, not a turnstile.
- `osm_turntable` «Bàn xoay» → «Bàn xoay đầu máy xe lửa». «Bàn xoay» alone is a potter's wheel or rotating table top; nothing says it turns locomotives.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Giám sát» → «Camera giám sát»
- `osm_handicraft` «Cửa hàng thủ công mỹ nghệ» → «Xưởng thủ công mỹ nghệ»
- `osm_range` «Trường bắn» → «Trường bắn quân sự»
- `osm_apartment` «Căn hộ» → «Căn hộ nghỉ dưỡng»
- `osm_chalet` «Nhà gỗ nghỉ dưỡng» → «Nhà nghỉ dưỡng»
- `osm_covered_pavilion` «Nhà mái che» → «Mái che»
- `osm_multi` «Đa năng» → «Khu thể thao đa năng»
- `osm_forestry` «Lâm nghiệp» → «Văn phòng lâm nghiệp»
- `osm_educational_institution` «Cơ sở giáo dục» → «Văn phòng tổ chức giáo dục»
- `osm_free_flying` «Khu vực bay tự do» → «Khu vực dù lượn»
- `osm_vacant` «Mặt bằng bỏ trống» → «Cửa hàng bỏ trống»
- `osm_games` «Cửa hàng trò chơi» → «Cửa hàng board game»
- `osm_jeweller` «Cửa hàng trang sức» → «Xưởng kim hoàn»
- `osm_retail` «Cửa hàng bán lẻ» → «Tòa nhà cửa hàng»
- `osm_art` «Cửa hàng nghệ thuật» → «Cửa hàng tác phẩm nghệ thuật»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Cổng Hampshire» → «Cổng rào dây thép».
- `osm_swing_gate` «Cổng bản lề» → «Thanh chắn xoay ngang».
- `osm_cattle_grid` «Lưới chắn gia súc» → «Rãnh song sắt chắn gia súc». «Lưới chắn» sounds like a mesh fence, so a walker isn't told of bars over a pit in the road.
- `confect_name_to_no_access_gate_via` «%1$s đến cổng cấm vào qua %2$s» → «%1$s qua %2$s đến cổng cấm vào». «cấm vào qua cầu» runs together as 'no entry via the bridge'; putting what is passed first avoids it.
- `osm_full_height_turnstile` «Cửa xoay toàn thân» → «Cổng xoay cao toàn thân». «Cửa xoay» is a revolving door; should match the corrected Turnstile.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_paddle_tennis` «Quần vợt Paddle» → «Padel»
- `osm_works` «Nhà máy công nghiệp» → «Nhà máy»
- `osm_public` «Công trình công cộng» → «Tòa nhà công cộng»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_rock` «Đá» → «Mỏm đá»
- `osm_stone` «Đá» → «Tảng đá»
- `osm_milestone` «Cột mốc» → «Cột cây số»
- `osm_shoemaker` «Thợ đóng giày» → «Tiệm đóng và sửa giày»
- `osm_watchmaker` «Cửa hàng đồng hồ» → «Tiệm sửa đồng hồ»
- `osm_model_aerodrome` «Sân bay mô hình» → «Sân bay cho máy bay mô hình»
- `osm_toboggan` «Trượt máng» → «Trượt tuyết bằng xe trượt»
- `osm_studio` «Studio» → «Phòng thu»

Left for a speaker:
- `osm_ice_stock` «Ném đá trên băng»: «Ném đá» does sound like pelting with stones, but the suggested «bi đá trên băng» is the Vietnamese name of curling, a different sport with its own string, so a speaker should choose.
- `osm_platform` «Sân ga»: «Sân ga» is railway only, but the suggestion is an unusual phrase that loses the platform itself; a speaker should say whether one word can cover bus platforms too.

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_name_goes_left` (and 1 like it): «%1$s, rẽ trái» → «%1$s, ở bên trái». Heard as: Path to Lennox Park: turn left (an order).
- `stationary_on_way`: «Không di chuyển trên %1$s» → «Đang đứng yên trên %1$s». Heard as: Don't travel on Main Street, or: moving, but not on Main Street.
- `directions_ahead_road_heading_n` (and 7 like it): «Phía trước là %1$s, đi bộ hướng Bắc» → «Phía trước là %1$s, bạn đang đi về hướng Bắc». Heard as: Ahead is Gavin's Mill Road; walk west (an order).
- `directions_heading_n` (and 15 like it): «Đi bộ hướng Bắc» → «Đang đi về hướng Bắc». Heard as: Walk north on Main Street (an order), and on foot even when on a bus.
- `directions_crossing_waterway` (and 3 like it): «Đi phía trên %1$s» → «Đang đi qua phía trên %1$s». Heard as: Go along on top of the railway (an order).
- `confect_name_to_dead_end` (and 1 like it): «%1$s đến đường cụt» → «%1$s, đường cụt». Heard as: A path that leads to some other street, which is a dead end.
- `confect_name_to_locked_gate_via`: «%1$s đến cổng bị khóa qua %2$s» → «%1$s qua %2$s đến cổng bị khóa». Heard as: Path to a gate that is locked by way of steps.
- `directions_on_road_and_settlement` (and 1 like it): «Trên %1$s và gần %2$s» → «Trên %1$s, gần %2$s». Heard as: On the road joining the car park and Station Road and (a third thing) near Orchardhill.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_to_via`: «%1$s đến %2$s qua %3$s» → «%1$s qua %3$s đến %2$s». Heard as: Path to Douglas House, whose main entrance is through a tunnel.
- `directions_name_continues_ahead`: «%1$s, tiếp tục phía trước» → «%1$s, ở phía trước». Heard as: Main Street: keep going ahead (an order).
- `directions_traveling_n` (and 15 like it): «Di chuyển hướng Bắc» → «Đang di chuyển theo hướng Bắc». Heard as: Move north-east on the M80 (possibly an order).
- `directions_facing_n` (and 15 like it): «Hướng về phía Bắc» → «Đang quay mặt về hướng Bắc». Heard as: Facing or heading towards the north on Main Street.
- `directions_away_from_settlement`: «đang rời xa %1$s, %2$s ở phía sau bạn» → «rời xa %1$s, cách bạn %2$s ở phía sau». Heard as: On the M80, which is moving away from Cumbernauld; 1.3 km behind you.
- `osm_shelter`: «Mái che trú» → «Mái che mưa nắng». Heard as: A roof for sheltering… (from what?).
- `osm_car_wash`: «Rửa xe» → «Điểm rửa xe». Heard as: Wash the car (an action).
- `voice_cmd_routes_list` (and 1 like it): «Các lộ trình khả dụng là,» → «Các lộ trình hiện có là,». Heard as: The usable routes are….

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `directions_towards_settlement` «hướng về %1$s, cách %2$s» → «đi về phía %1$s, còn cách %2$s»: «hướng» was said twice and the distance hung. AI, `unconfirmed`.
