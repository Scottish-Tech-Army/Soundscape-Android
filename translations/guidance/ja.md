# Japanese (ja) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none recorded** |
| Register | Polite です/ます, `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

Japanese is the oldest non-English language in the repo. The first strings
arrived in 2024-07 with the prototype (`53d4f20d5`), then grew through
developer commits (Adam Ward, Fanny Demey) and AI passes. **None of those
authors is a recorded Japanese translator.** The early strings **come from Microsoft's
professional ja-JP localisation** of the iOS app (verified 2026-09-24, see
`_common.md` C14). 209 of those ~360 keys are still Microsoft's wording, and
27 have drifted even though their English is unchanged. Microsoft's terms
are the default when a term is disputed. Everything Microsoft never had is
AI. Treat everything as `unconfirmed` until a speaker weighs in.

The authored Siri phrases (`ja.lproj`) match the help text. Questions:
`docs/translation-questions/questions-ja.md` (Q1…Q9).

## Glossary

| English | Japanese | Status | Note |
|---|---|---|---|
| Callout | コールアウト (89) / 読み上げ (20) / 案内 (14) | `unconfirmed` | **Three words** (C12). See JA-T1 |
| Audio Beacon | 音声ビーコン | `unconfirmed` | |
| Marker | マーカー | `unconfirmed` | |
| Waypoint | ウェイポイント | `unconfirmed` | Japanese map apps usually say «経由地». See Q3 |
| Landmarks | ランドマーク | `unconfirmed` | |
| Intersection | 交差点 | `unconfirmed` | |
| Sleep / Snooze | スリープ / スヌーズ | `unconfirmed` | Standard loanwords |
| Detailed / Simplified / Essential / Silent | 詳細 / 簡略 / 基本 / 無音 | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was 詳細 / バランス / 控えめ / 無音 |
| dead end | 行き止まり | `unconfirmed` | |

## Rules

### JA-G1 — `confect_name_to` said "from … to" (`agreed` defect, `fixed` 2026-12-28, wording `unconfirmed`)

«%1$s から %2$s へ» meant "from the path to Moor Road". See C10. It is now
«%2$s へ続く%1$s», the same construction as `_via`.

### JA-T1 — Three words for Callout (`unconfirmed`)

«コールアウト» is an English UI term that most Japanese users won't know.
«読み上げ» (reading aloud) and «案内» (guidance) are both natural. Pick one
and sweep, noting that «読み上げ» also means screen-reader output.

### JA-C1 — Siri phrases are Japanese and live outside Weblate (`agreed`)

The same coupling as FR-C1.

### JA-S2 — "On X" said the user was driving (`fixed`, 2026-09-25)

The four `directions_on_road*` strings («On %1$s», also heard on foot) said
«%1$s を走行中» ("driving on X"). Now «%1$s にいます», and the variants follow. The
`directions_traveling_*` strings keep «走行中»: they are only used in a vehicle.

## Rejected

Nothing yet.

## Open questions

1. Callout: «コールアウト», «読み上げ» or «案内»? (JA-T1)
2. «%2$s へ続く%1$s» for "path to Moor Road"? (JA-G1)
3. Waypoint: «ウェイポイント» or «経由地»?
4. Do the four levels 詳細 / 簡略 / 基本 / 無音 work by ear? Renamed 2026-09-30 (C22); better names for the middle two?
5. Siri phrases «Soundscape 周辺 / ルート / ビーコン…»: natural to say? `siri_short_detail` «詳細» sets the detail level but is also the Detailed level's name: «詳細度»? (held by the 2026-12-04 review; changing it means re-running `scripts/generate-ios-siri-strings.py`)
6. Is the です/ます register right?
7. Beacon «音声ビーコン»: natural? (AI-only term, asked for confirmation)
8. **"Ahead" + road name** (`directions_ahead_road`, C24): «前方に%1$s» since 2026-09-30 (AI choice; was «前方 %1$s» with no particle). Natural, or «%1$sが前方に» / «この先 %1$s»?
9. Anything else.

## Provenance

**2024-07-21 → 2026-09-24.** Prototype strings (source unknown), developer
commits, then AI passes. No recorded translator.
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 22 were restored to Microsoft's wording and 5 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 22 uploaded and verified live.

**2026-09-25 — truncation repaired (C16).** `help_text_automatic_callouts_what` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 23 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Full stop added to `settings_reset_button_hint`. Uploaded live.

**2026-09-29 — Full review of all 1586 units, 10 fixes uploaded.** The Weblate log shows no human Japanese edits, and the open questions above were not re-flagged. Fixed:
- **Literal English «or» left between two alternatives:** `osm_service_road` → «管理用道路», `osm_highway_ramp` → «ランプ».
- **`faq_supported_phones_answer`:** a stale Android-only sentence, now with iOS 16 (C16).
- **Microsoft errors:**
  - `faq_what_can_I_set_question` ("How do I set…" → «ビーコンは何に設定できますか?»).
  - `help_text_my_location_when` «向かっている方向» → «向いている方位».
- **Register:** 4 hints brought into polite «〜します» like the rest.
- **Spacing:** a stray space in `tour_stop_beacon`.

Uploaded with `--skip-validate`; all 10 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 44 flagged, 41 applied in `9c94d26d6`. Findings: `translations/review/2026-09-30-all-languages/ja-findings.json`.
Most serious fixed:
- `confect_name_to_via`: JA-G1 applies to _via too (ja.md): «から…へ» makes the way the starting point.
- `confect_name_to_dead_end`: Inherited the JA-G1 «から…へ» defect when C21 built it from confect_name_to + dead end: «小道 から 行き止まり へ» = "from the path to the dead end", with stray spaces around 行き止まり.
- `confect_name_to_dead_end_via`: Same JA-G1/C21 defect as confect_name_to_dead_end («から 行き止まり へ» = "from X to the dead end").
Held for a person: `confect_name_to` (reviewer: Candidate); `terms_of_use_message` (legal text).

**2026-11-27 — unnamed train/tram line (C30), left for a speaker.** `directions_generic_train` / `directions_generic_tram` still name the vehicle: «電車 にいます» (on the train) reads naturally; naming the line («線路 にいます») would sound like standing on the tracks. Left as it is.

**2026-12-04 — full review (1697 units), no speaker involved.** 31 flagged, 30 applied in `bc7986467`. Fourteen OSM names carried a bracketed gloss the screen reader reads aloud («診療所（一般開業医）», «スパイク（タイヤを損傷する装置）»…); each is one name now. Place types that were wrong or shared a word: trade shop «一般商店» → «建材・工具店», garages «自動車整備工場» (= car repair) → «車庫», cabin/hut both «小屋» → cabin «キャビン», highway/trunk both «幹線道路» → highway «主要道路», chemist/pharmacy both «薬局» → chemist «ドラッグストア», track «トラック» (heard as truck) → «競技用トラック», pavilion → «クラブハウス», lift gate → «遮断機», telephone → «公衆電話», shelter → «屋根付き休憩所», shared space → «歩車共存道路». Three help/FAQ texts said «水平にも持って» → «さらに…水平に持って». iOS calls Enhanced voices «拡張» (applelocalization.com, iOS 26), now in `help_config_voices_content_ios`. Restored the *…* emphasis in `terms_of_use_message`; `tour_start_beacon` lost stray spaces. All AI choices, `unconfirmed`. Held: `siri_short_detail` (Q5).

**2026-12-28 — `osm_track`, no speaker involved.** «競技用トラック» → «未舗装路». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was an athletics track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 26 flagged, 26 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_wreck` «残骸» is any wreckage → «難破船»; `osm_mast` «マスト» is a ship's mast → «アンテナ塔»; `osm_spikes` suggested sports shoes → «車両侵入防止スパイク»; `osm_association` said "non-profit organisation" → «協会».
- Five more OSM names carried a bracketed gloss that is read aloud (`osm_saddler`, `osm_gaelic_games`, `osm_swingerclub`, `osm_kissing_gate`, `osm_video`), and so did `settings_voice_command_listening_prompt_description`. One name each, no brackets.
- The last «水平にも持って» in the help → «さらに…水平に持って», like the other three.

Words made consistent: main menu «トップメニュー» (its label), phone «スマートフォン» or «端末» (not «電話»), "four directions" «4つの方向» (not «象限»). Also changed: `osm_jersey_barrier` «コンクリート防護柵», `osm_canadian_football`, and sports, pool and coffee shop names that differed for the same English. `confect_name_to` still says "from … to" and waits on Q2 (JA-G1).

**2026-12-28 — "from path to" corrected, no speaker involved.** `confect_name_to` no longer read as a journey starting at the path (JA-G1, C10). Earlier notes that hold `confect_name_to` for a person are out of date; the question sheet now asks about the new wording.

**2026-12-28 — 3 faults found by blind review (one agent read only the translation, another compared it with the English), no speaker involved.** `directions_cardinal_*_bound` «北方面» after a place name was heard as a destination ("for northern Milngavie") → «北行き», with a «、» before it in both `directions_transit_stop_*_bound` strings. `osm_entrance_named_with_destination` «（X から）» → «、X». `directions_at_junction_inline` ended on a bare «で» → «付近».

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_games` «ゲームショップ» → «ボードゲームショップ»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «アクセスポイント» → «緊急通報ポイント»
- `osm_coffee` «喫茶店» → «コーヒー豆専門店»
- `osm_diving` «ダイビングスポット» → «飛び込み台»
- `osm_fireplace` «暖炉» → «暖炉・ストーブ店»
- `osm_rigger` «リガー» → «帆船の索具工房»
- `osm_rc_car` «ラジコンカー» → «ラジコンカーコース»
- `osm_beauty` «美容店» → «美容サロン»
- `osm_food` «飲食店・食品店» → «食料品店»
- `osm_insulation` «断熱材・防音材» → «断熱工事業者»
- `osm_airfield` «飛行場» → «軍用飛行場»
- `osm_transit` «公共交通路線» → «路面電車・地下鉄の路線»
- `osm_navigationaid` «航行補助標識» → «航空標識»
- `osm_training_area` «訓練場» → «軍事演習場»
- `osm_signal` «信号» → «鉄道信号機»
- `osm_energy` «エネルギー会社» → «エネルギー機器店»
- `osm_beach_resort` «ビーチリゾート» → «海水浴場»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `menu_manage_locale` «ロケール» → «言語と地域». The comment rules out the computing term "locale", which most listeners won't know.
- `osm_waste_disposal` «廃棄物処理施設» → «ごみ集積所». Says a waste treatment plant, but the feature is a place with large bins for household rubbish.
- `osm_apartment` «アパート» → «民泊». Means an ordinary residential rental block, but the feature is a single flat let to holidaymakers.
- `osm_climbing_adventure` «クライミング施設» → «フィールドアスレチック». Says a climbing facility, but the feature is an adventure park with rope walks and wires.
- `osm_music` «楽器・音楽ショップ» → «CD・レコード店». Names musical instruments first, but the shop sells recorded music and instruments are a separate feature.
- `osm_horse_stile` «馬用通路» → «馬用またぎ柵». Says a passage for horses, but it is a low barrier to step over, so a walker is not warned of an obstacle.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «監視» → «監視カメラ»
- `osm_handicraft` «手工芸店» → «手工芸工房»
- `osm_range` «射撃場» → «軍用射撃場»
- `osm_chalet` «シャレー» → «貸別荘»
- `osm_covered_pavilion` «屋根付きパビリオン» → «屋根付きスペース»
- `osm_multi` «多目的施設» → «多目的スポーツ施設»
- `osm_turntable` «旋回台» → «転車台»
- `osm_forestry` «林業» → «林業事務所»
- `osm_educational_institution` «教育機関» → «教育機関事務所»
- `osm_free_flying` «無動力飛行» → «パラグライダー場»
- `osm_vacant` «空き物件» → «空き店舗»
- `osm_terminal` «ターミナル» → «空港ターミナル»
- `osm_jeweller` «宝飾店» → «宝飾工房»
- `osm_retail` «小売店» → «店舗ビル»
- `osm_art` «アートショップ» → «美術品店»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_block` «ブロック» → «車止めブロック». On its own it is easily taken for tactile paving or a city block; the feature is a large block that stops vehicles.
- `osm_hampshire_gate` «ハンプシャーゲート» → «ワイヤーゲート».
- `osm_kent_carriage_gap` «ケント・キャリッジギャップ» → «車止め柱の列». A transliteration that listeners won't understand; the feature is a row of posts that stops cars.
- `osm_sally_port` «サリーポート» → «保安ゲート». A bare loanword that listeners won't understand; the feature is a secure, controlled entrance.
- `osm_sump_buster` «サンプバスター» → «一般車進入防止ブロック». A transliteration that listeners won't understand; the feature is a block in the road that stops ordinary cars.
- `osm_kissing_gate` «キッシングゲート» → «家畜よけゲート». A transliteration that is heard as "kissing", which the comment rules out, and doesn't say what the gate is.
- `osm_cycle_barrier` «歩行者自転車用柵» → «自転車止め». This is the term for railings that protect pedestrians and cyclists, not a barrier that restricts bicycles.
- `osm_swing_gate` «スイングゲート» → «旋回式遮断機».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «水栓» → «蛇口»
- `osm_works` «工場・製造所» → «工場»
- `osm_public` «公共施設» → «公共建築物»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_raceway` «競走路» → «サーキット»
- `osm_assembly_point` «集合場所» → «避難場所»
- `osm_information` «案内所» → «観光案内»
- `osm_snow_net` «雪よけネット» → «雪崩防止ネット»
- `osm_mast` «アンテナ塔» → «大型ポール»
- `osm_water_tank` «貯水槽» → «防火水槽»
- `osm_football` «サッカー場» → «フットボール場»
- `osm_pasta` «パスタ店» → «パスタ販売店»
- `osm_commercial` «商業施設» → «商業ビル»
- `osm_kitchen` «キッチン用品・設備店» → «システムキッチン販売店»
- `osm_tax` «税理士事務所» → «税務事務所»
- `osm_caravan_site` «キャラバンサイト» → «オートキャンプ場»
- `osm_water_works` «水処理・給水施設» → «浄水場»
- `osm_shrine` «祠» → «神社»
- `osm_register_office` «登録事務所» → «戸籍役場»
- `osm_lock_gate` «閘門» → «水門»

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_ahead_road_heading_n` (and 7 like it): «前方に%1$s、北方向へ» → «前方に%1$s、北へ進んでいます». Heard as: Gavin's Mill Road ahead, towards the west (could be heard as: go west).
- `directions_heading_n` (and 15 like it): «北方向へ» → «北へ進んでいます». Heard as: Along Main Street towards the north; sounds like the instruction "take Main Street north".
- `directions_name_is_currently` (and 1 like it): «%1$s は現在 %2$s です。» → «%1$s は現在地から %2$s です。». Heard as: Milngavie Library is currently 40 metres (as if the library itself measures 40 metres). The address is 12 Main Street.
- `directions_away_from_settlement`: «%1$s から離れて、%2$s 後方» → «%1$s は%2$s 後方». Heard as: Moving north-east on the M80, separating from Cumbernauld, 1.3 km behind (what is behind is left hanging).
- `street_description_intersection`: «%1$s の交差点付近» → «交差点付近: %1$s». Heard as: Main Street. Near the intersection of Station Road (the two names are only listed, not joined).
- `directions_on_road_and_settlement_since`: «%1$s にいます、%2$s の近く、%4$s から %3$s» → «%1$s に乗車中、%2$s の近く、%4$s から %3$s». Heard as: You are at the tram / you are in the tram, near West End, 250 metres from West End.
- `stationary_on_way`: «%1$s 上で移動していません» → «%1$s で停止中». Heard as: Not moving on top of Main Street.
- `confect_name_via` (and 1 like it): «%1$s（%2$s 経由）» → «%2$s を通る%1$s». Heard as: If you go right, a small path, by way of stairs (to where is not said).
