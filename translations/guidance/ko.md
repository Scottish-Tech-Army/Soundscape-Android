# Korean (ko) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal 합니다/하세요체, `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Korean.** It has been AI-only since
2026-08-22, and it is the cleanest corpus in this sweep:
- Callout is consistently «안내» (128) with no loanword split.
- Waypoint is the native map term «경유지».
- `confect_name_to` «%2$s(으)로 이어지는 %1$s» is the model C10 answer.
- Particle markers such as «을(를)», «(으)로» and «(이)라» are resolved in code
  (C18). Keep writing them. `street_description_between` hard-coded
  «%2$s와», which is wrong after a consonant; it was changed to «%2$s과(와)» on
  Weblate on 2026-09-25.
- The iOS template was «%1$s하려면 두 번 탭하세요». That was wrong: it needs a 하다-noun, and 39 of 51 hints end in -기, giving «음소거하기하려면». Changed to «두 번 탭하여 %1$s» on 2026-09-29 (C13, KO-B1).
- The Siri phrases (`ko.lproj`) match the help text.

The questions are confirmation, not repair. Questions:
`docs/translation-questions/questions-ko.md` (Q1…Q11).

## Glossary

| English | Korean | Status | Note |
|---|---|---|---|
| Callout | 안내 | `unconfirmed` | Consistent |
| Audio Beacon | 오디오 비콘 | `unconfirmed` | |
| Marker | 마커 | `unconfirmed` | |
| Waypoint | 경유지 | `unconfirmed` | |
| Landmarks | 랜드마크 | `unconfirmed` | |
| Intersection | 교차로 | `unconfirmed` | |
| Sleep / Snooze | 잠자기 / 스누즈 | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | 상세 / 간소화 / 핵심 / 무음 | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was 상세 / 균형 / 간략 / 무음 |
| dead end | 막다른 길 | `unconfirmed` | |

## Rules

### KO-C1 — Siri phrases are Korean and live outside Weblate (`agreed`)

The same coupling as FR-C1.

### KO-S1 — "On X" said the user was driving (`fixed`, 2026-09-25)

The four `directions_on_road*` strings («On %1$s», also heard on foot) said
«%1$s에서 주행 중» ("driving on X"). Now «%1$s에 있음», matching the terse
«…움직이지 않음» style. The `*_traveling_*` strings keep «주행 중»: they are only
used in a vehicle.

### KO-B1 — Hints are -기 forms; the iOS template fits them (`agreed` defect, frame `unconfirmed`)

`talkback_double_tap_template` is now «두 번 탭하여 %1$s», which works with -기, -하기 and bare-noun hints. The three hints that ended in «-합니다» are now -기 forms. **New hints must be -기 forms.** What Android TalkBack says around them is unknown (Q6).

## Rejected

Nothing yet.

## Open questions

1. Callout «안내»: right for short spoken descriptions?
2. Beacon «오디오 비콘»: understood?
3. Snooze «스누즈»: understood?
4. Siri phrases «Soundscape 주변 / 경로 / 비콘…»: natural to say?
5. Register: is 합니다체 right?
6. Screen reader hints: is «두 번 탭하여 오디오 비콘 음소거하기» natural, and what does Android TalkBack say around the hint? (KO-B1)
7. **The four detail levels** (상세 / 간소화 / 핵심 / 무음), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Path `osm_path`: «보행로» since 2026-12-29 (AI choice; a blind reader found «소로» a written-style word, hard to catch). `osm_walking_path` has the same name, but no current map tag produces it. Natural by ear?
9. **"Ahead" + road name** (`directions_ahead_road`, C24): «앞쪽에 %1$s» since 2026-09-30 (AI choice; was «앞쪽 %1$s» with no particle). Natural, or «%1$s이(가) 앞에 있습니다»?
10. `directions_on_road_at_junction` «%1$s에 있음, %2$s» drops the "at": understood? «%2$s에» would put the particle on the junction's place name when it has one. (held by the 2026-12-04 review)
11. Anything else.

## Provenance

**2026-08-22 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-29 — full review.** 10 fixes. iOS template «%1$s하려면 두 번 탭하세요» → «두 번 탭하여 %1$s» and three «-합니다» hints → -기 (KO-B1). Help named the mute buttons «비콘 음소거…» (labels «오디오 비콘 음소거…», 3 strings) and the Location Details screen «위치 세부정보» (2). `faq_difference_from_map_apps_answer` «주변적 설명» → «설명». Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 22 flagged, 18 applied in `de28e7ec8`. Findings: `translations/review/2026-09-30-all-languages/ko-findings.json`.
Most serious fixed:
- `help_text_assistant_commands_ios`: Wrong quotative particle after a fixed word: «명령» ends in a consonant, so it must be «명령*이라고», not «명령*라고».
- `action_route_started`: «%1$s 시작합니다» drops the object particle («Home to Work 시작합니다»).
- `first_launch_callouts_title`: «주변 환경 소리 듣기» means "hear the sounds of your surroundings".
Held for a person: `help_config_voices_content_ios` (reviewer: on a device).

**2026-11-27 — unnamed train/tram line (C30), left for a speaker.** `directions_generic_train` / `directions_generic_tram` still name the vehicle: «기차에 있음» (on the train) reads naturally; naming the line would sound like being on the tracks. Left as it is.

**2026-12-04 — full review (1697 units), no speaker involved.** 30 flagged, 28 applied in `228eda821`. Ten "Double tap to" hints (marker/route name and description fields, the four sort actions, two search buttons) lacked the -기 form (KO-B1). `settings_direction_mode_clockface` «시계 방향» means clockwise → «몇 시 방향»; the getting-started titles read as "start route/marker" → «…사용 시작하기»; two beacon voice commands said «에서» (from) → «에». `universal_links_marker_share_message` had a literal «을(를)» that the share path never resolves (`SharedNavGraph.kt` uses `stringResource` only) → «%2$s 링크를». **Settled former Q8:** iOS calls Enhanced voices «고품질» (applelocalization.com, iOS 26, `AccessibilitySettings.bundle` key `ENHANCED`), now in `help_config_voices_content_ios`. OSM: trade shop «잡화점» → «건축자재 판매점», tax office «세무서» → «세무사무소», apartment (a unit) → «아파트 세대», dock (same word as pier) → «선착장», wreck (sounded like debris) → «난파선», free flight → «활공장». «휴대전화» → «휴대폰» in two strings like the other 36; English "library"/"license" in two credits. All AI choices, `unconfirmed`. Held: `osm_path` (Q8), `directions_on_road_at_junction` (Q10).

**2026-12-28 — `osm_track` stays «트랙» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «비포장도로» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 25 flagged, 25 applied. All word choices are AI, `unconfirmed`. Most serious:
- The eight `directions_cardinal_*_bound` strings were written-style compounds that mislead by ear: «동행» is heard as "going together", «서행» as "driving slowly" → «동쪽 방향», «서쪽 방향» and so on.
- `osm_garages` «차고지» is a bus depot → «차고 단지»; `osm_motor` said car accessories → «자동차 판매점»; `osm_firepit` «화덕» is a cooking stove → «모닥불 자리».
- `osm_boatbuilder` «보트 제작소» and `osm_boatyard` «보트 정비소» were both «조선소», a shipyard for large ships.

Words made consistent: service road «서비스 도로», details «세부 정보», holding the phone flat «수평으로». Also changed: `osm_turnstile` «회전식 출입구», and sports, toy shop and shoe shop names that differed for the same English. Particles written as «을(를)» or «(으)로» are resolved by the app, so they are not faults. Nothing new left for a speaker.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «출입 지점» → «구조 위치 표지판»
- `osm_sun_protection` «햇빛 차단용품점» → «차양 시공업체»
- `osm_coffee` «커피숍» → «커피 원두 판매점»
- `osm_fireplace` «벽난로» → «벽난로 판매점»
- `osm_craft` «공예품점» → «공예 재료점»
- `osm_rigger` «리깅 작업자» → «요트 밧줄 작업소»
- `osm_rc_car` «무선 조종 자동차» → «무선 조종 자동차 트랙»
- `osm_beauty` «미용용품점» → «뷰티 숍»
- `osm_airfield` «비행장» → «군용 비행장»
- `osm_tea` «찻집» → «찻잎 판매점»
- `osm_transit` «대중교통 노선» → «트램·지하철 노선»
- `osm_navigationaid` «항해 보조 시설» → «항공 유도 시설»
- `osm_training_area` «훈련장» → «군사 훈련장»
- `osm_signal` «신호기» → «철도 신호기»
- `osm_energy` «에너지 기업» → «에너지 설비 판매점»
- `osm_beach_resort` «해변 리조트» → «해수욕장»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_surveillance` «감시 구역» → «감시 카메라». Says 'surveillance zone'; the feature is a camera.
- `osm_information` «안내소» → «안내 시설». «안내소» is a staffed information office, but this is of unknown kind and is often only a sign, board or map.
- `osm_kitchen` «주방용품점» → «주방 가구점». «주방용품점» sells pots and utensils; this shop plans and sells fitted kitchens.
- `osm_music` «음악용품점» → «음반 가게». «음악용품점» suggests instruments and accessories; this shop sells records and CDs.
- `osm_games` «게임 판매점» → «보드게임 판매점». «게임 판매점» is heard as a video game shop, which is a separate feature; this one sells board and card games.
- `osm_art` «미술용품점» → «미술품 판매점». «미술용품점» sells art supplies; this shop sells works of art.
- `osm_swing_gate` «여닫이문» → «여닫이 차단봉». «여닫이문» is an ordinary hinged door; this is a bar or pole across a road that swings sideways for vehicles.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_handicraft` «수공예품점» → «수공예 공방»
- `osm_range` «사격장» → «군 사격장»
- `osm_apartment` «아파트 세대» → «숙박용 아파트»
- `osm_chalet` «샬레» → «독채 펜션»
- `osm_covered_pavilion` «지붕이 있는 정자» → «지붕 구조물»
- `osm_multi` «다목적 시설» → «다목적 체육 시설»
- `osm_turntable` «회전대» → «기관차 회전대»
- `osm_forestry` «임업» → «산림 관리 사무소»
- `osm_climbing_adventure` «클라이밍 어드벤처» → «로프 체험 시설»
- `osm_educational_institution` «교육기관» → «교육기관 사무소»
- `osm_free_flying` «활공장» → «패러글라이딩장»
- `osm_vacant` «공실 건물» → «빈 점포»
- `osm_terminal` «터미널» → «공항 터미널»
- `osm_jeweller` «보석상» → «귀금속 세공소»
- `osm_retail` «소매점» → «상가 건물»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_block` «블록» → «차단 블록». «블록» alone suggests a city block or paving block; this is a large obstacle placed to stop vehicles.
- `osm_hampshire_gate` «햄프셔 게이트» → «철사 울타리 문».
- `osm_kent_carriage_gap` «켄트 캐리지 갭» → «마차 통로». «켄트 캐리지 갭» is a transliteration that means nothing in Korean; it is a gap between posts for horse-drawn carriages.
- `osm_sally_port` «샐리 포트» → «이중 보안 출입문». «샐리 포트» is a transliteration that means nothing in Korean; it is a secure entrance with two sets of doors.
- `osm_kissing_gate` «키싱 게이트» → «가축 방지 쪽문». «키싱 게이트» is a transliteration that means nothing in Korean; it is a small gate for one person that keeps livestock in.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «급수대» → «수도꼭지»
- `osm_public` «공공시설» → «공공 건물»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_raceway` «경주로» → «자동차 경주 트랙»
- `osm_mast` «안테나 기둥» → «높은 기둥»
- `osm_waste_disposal` «폐기물 처리소» → «쓰레기 수거장»
- `osm_pastry` «제과점» → «케이크 가게»
- `osm_hunting_stand` «수렵대» → «사냥용 망루»
- `osm_model_aerodrome` «모형 비행장» → «모형 항공기 비행장»
- `osm_bookmaker` «마권 판매소» → «베팅 업소»
- `osm_adult_gaming_centre` «도박장» → «성인 오락실»
- `osm_charging_station` «충전소» → «전기차 충전소»
- `osm_telecommunication` «통신기기 판매점» → «통신사 영업점»
- `osm_internet_cafe` «인터넷 카페» → «PC방»
- `osm_wilderness_hut` «야생 대피소» → «오지 대피소»
- `osm_college` «단과대학» → «전문대학»
- `osm_weir` «보» → «수중보»
- `osm_slipway` «선박 진수로» → «보트 경사로»
- `osm_bicycle_repair_station` «자전거 수리소» → «자전거 수리대»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_away_from_settlement`: «%1$s에서 멀어지는 방향으로, %2$s 뒤» → «%1$s에서 %2$s 멀어짐». Heard as: in 1.3 km from now, something will happen.
- `directions_at_poi`: «%1$s에서» → «현재 위치: %1$s». Heard as: an unfinished phrase: at Giffnock..., or from Giffnock.
- `directions_name_is_currently` (and 1 like it): «%1$s은(는) 현재 %2$s에 있습니다.» → «%1$s까지의 거리는 현재 %2$s입니다.». Heard as: the library is currently at (the mark of) 40 metres.
- `directions_at_junction_inline`: «%1$s에서» → «%1$s 지점». Heard as: at, or from, junction 5... and the sentence is cut off.
- `osm_path`: «소로» → «보행로». Heard as: a narrow lane, in a written-style word that is hard to recognise by ear.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_intersection`: «%1$s 교차로 근처» → «교차로 근처: %1$s». Heard as: on Main Street, near the Station Road junction.
- `street_description_relative_after`: «%1$s, %2$s 바로 다음» → «%1$s, %2$s을(를) 막 지난 지점». Heard as: the lane leading to New pathway comes next.
- `directions_towards_settlement`: «%1$s 방향으로 %2$s 거리» → «%1$s까지 %2$s 거리». Heard as: something unnamed lies 1.6 km off in the direction of Cumbernauld.
- `confect_name_to_via` (and 4 like it): «%3$s을(를) 지나 %2$s(으)로 이어지는 %1$s» → «%3$s을(를) 거쳐 %2$s(으)로 이어지는 %1$s». Heard as: a path that passes by some steps.
- `street_description_since` (and 1 like it): «%1$s, %3$s부터 %2$s 지남» → «%1$s, %3$s에서 %2$s 지남». Heard as: passed 630 metres, starting from the park (understood, but ungrammatical).
- `stationary_on_way`: «%1$s에서 움직이지 않음» → «%1$s에 멈춰 있음». Heard as: something on Main Street does not move, as if stuck.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** «%4$s 중 %3$s번째» → «%4$s개 중 %3$s번째» in the beacon-set callout: «2 중» was heard as «이 중», "among these". AI, `unconfirmed`.
