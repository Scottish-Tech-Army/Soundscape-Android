# Punjabi (pa) — translation decisions

| | |
|---|---|
| Resource directory | `values-pa` (Gurmukhi script) |
| Corpus when added | 1598 units (2026-09-30) |
| Last native-speaker input | **none yet** |
| Register | Respectful «ਤੁਸੀਂ» throughout, `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Punjabi.** The whole corpus was machine-written on
2026-09-30 in one pass, with the Hindi translation as a structural reference (Punjabi
postposition order follows Hindi's closely). **Treat every term as a guess until a
speaker has seen it.** Script is Gurmukhi (Indian Punjabi); Shahmukhi (Pakistani
Punjabi, `pa-rPK`/`pnb`) is not covered.

The a11y template `talkback_double_tap_template` is «%1$s ਦੋ ਵਾਰ ਟੈਪ ਕਰੋ», so every
`*_hint` is a purpose clause ending «…ਲਈ» («ਮਾਰਕਰ ਦਾ ਨਾਮ ਸੋਧਣ ਲਈ» → «ਮਾਰਕਰ ਦਾ ਨਾਮ
ਸੋਧਣ ਲਈ ਦੋ ਵਾਰ ਟੈਪ ਕਰੋ»), per C13.

There is no `pa.lproj`, so Siri phrases stay in English; the help and FAQ text quotes
them in English inside “ ”.

Questions: `docs/translation-questions/questions-pa.md` (Q1…Q11).

## Plurals

CLDR `pa`: `one` (n = 0..1), `other`. Compose Resources knows the locale.

## Glossary

| English | Punjabi | Status | Note |
|---|---|---|---|
| Callout | ਘੋਸ਼ਣਾ (pl. ਘੋਸ਼ਣਾਵਾਂ) | `unconfirmed` | "Announcement". AI-only term |
| Audio Beacon | ਆਡੀਓ ਬੀਕਨ / ਬੀਕਨ | `unconfirmed` | Loanword. AI-only term |
| Marker | ਮਾਰਕਰ | `unconfirmed` | Loanword |
| Route | ਰੂਟ | `unconfirmed` | Loanword; ਰਸਤਾ is used for a physical path |
| Waypoint | ਮਾਰਗ ਬਿੰਦੂ | `unconfirmed` | |
| Intersection | ਚੌਂਕ | `unconfirmed` | |
| Landmark | ਲੈਂਡਮਾਰਕ | `unconfirmed` | |
| dead end | ਬੰਦ ਗਲੀ | `unconfirmed` | |
| Sleep / Snooze | ਸਲੀਪ / ਸਨੂਜ਼ | `unconfirmed` | Loanwords, as on Android phones in Punjabi |
| Detail levels | ਵਿਸਤ੍ਰਿਤ / ਸਰਲ / ਜ਼ਰੂਰੀ / ਚੁੱਪ | `unconfirmed` | Detailed / Simplified / Essential / Silent, literal per C22 |
| Settings | ਸੈਟਿੰਗਾਂ | `unconfirmed` | |
| Location | ਟਿਕਾਣਾ | `unconfirmed` | |
| Crosswalk | ਪੈਦਲ ਲਾਂਘਾ | `unconfirmed` | |
| Clock position | «%1$s ਵਜੇ ਦੀ ਦਿਸ਼ਾ ਵਿੱਚ», hours as digits | `unconfirmed` | C20: digits read naturally here |

## Rules

### PA-S1 — street templates follow Hindi order (`unconfirmed`)

`confect_name_to` «%1$s, %2$s ਤੱਕ», `confect_name_via` «%1$s, %2$s ਰਾਹੀਂ»,
`confect_name_next_to` «%2$s ਦੇ ਨਾਲ %1$s», dead-end templates «%1$s, ਬੰਦ ਗਲੀ ਤੱਕ».
Map names are substituted undeclined, so postpositions always follow the name.

### PA-S2 — "spatial audio" is 3D ਆਵਾਜ਼, never ਸਥਾਨਕ (`agreed`, self-review 2026-09-30)

ਸਥਾਨਕ means "local". Use «3D ਆਵਾਜ਼» for spatial audio and «ਦਿਸ਼ਾ ਵਾਲੀ ਘੋਸ਼ਣਾ» for a
spatial callout. ਸਥਾਨਕ stays correct where "local" is meant (`settings_search_results_language_description`).

### PA-S3 — "hold the phone flat" is ਪੱਧਰਾ, never ਸਿੱਧਾ (`agreed`, self-review 2026-09-30)

ਸਿੱਧਾ reads as "straight/upright", the opposite orientation. Use «ਫ਼ੋਨ ਨੂੰ ਪੱਧਰਾ ਫੜੋ» /
«ਕਿ ਉਹ ਪੱਧਰਾ ਰਹੇ (ਸਕ੍ਰੀਨ ਅਸਮਾਨ ਵੱਲ)». ਸਿੱਧਾ is still right for "straight ahead".

## Rejected

Nothing yet.

## Open questions

1. Is the Punjabi generally understandable, or does it read as machine translation (or as Hindi in Gurmukhi)?
2. Callout «ਘੋਸ਼ਣਾ» and Audio Beacon «ਆਡੀਓ ਬੀਕਨ»: natural? (AI-only terms, asked for confirmation)
3. Loanwords «ਮਾਰਕਰ», «ਰੂਟ», «ਸਲੀਪ», «ਸਨੂਜ਼»: would native Punjabi words be clearer?
4. **The four detail levels** (ਵਿਸਤ੍ਰਿਤ / ਸਰਲ / ਜ਼ਰੂਰੀ / ਚੁੱਪ): distinct by ear?
5. «ਸੁਣ ਰਿਹਾ ਹਾਂ…» (`voice_cmd_listening`) gives the app a masculine "I". Acceptable, or use a passive «ਸੁਣਿਆ ਜਾ ਰਿਹਾ ਹੈ…»?
6. Hamlet «ਢਾਣੀ» (regional) or «ਛੋਟਾ ਪਿੰਡ»? Simulate Location «ਟਿਕਾਣੇ ਦੀ ਨਕਲ»: does ਨਕਲ read as "copy"?
7. "Hold the phone flat" is now «ਪੱਧਰਾ ਫੜੋ» (PA-S3): is that clear?
8. **"Ahead" + road name** (`directions_ahead_road`, C24): «%1$s ਅੱਗੇ» since 2026-09-30, name first like «%1$s ਦੇ ਨੇੜੇ» (AI choice; was «ਅੱਗੇ %1$s»). Natural by ear?
9. **Path** (`osm_path`): «ਪੈਦਲ ਰਸਤਾ» since 2026-12-29 (AI choice; was «ਰਸਤਾ», which reads as "way / the way to somewhere"). It has the same name as `osm_walking_path`, which means the same. Right, or is «ਪਗਡੰਡੀ» better?
10. Beacon style "Drop" `beacon_styles_drop` «ਬੂੰਦ» is a liquid droplet; the sound is an object dropped on a hard floor. A better short name?
11. Anything else.

## Provenance

**2026-09-30 — language added**, whole corpus AI-translated via `/add-language`.
Questionnaire published 2026-09-30.
**2026-09-30 — self-review** (`translation-review`): 22 fixes, chiefly PA-S2 and PA-S3.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 9 flagged, 7 applied in `337a8f487`. Findings: `translations/review/2026-09-30-all-languages/pa-findings.json`.
Most serious fixed:
- `settings_keep_value`: Passed to talkbackHint() (SettingsComponents.kt), so iOS reads it through talkback_double_tap_template «%1$s ਦੋ ਵਾਰ ਟੈਪ ਕਰੋ»: the bare imperative gives «ਰੱਖੋ ਦੋ ਵਾਰ ਟੈਪ ਕ
- `settings_use_value`: Same as settings_keep_value: a talkbackHint, so iOS says «ਵਰਤੋ ਦੋ ਵਾਰ ਟੈਪ ਕਰੋ».
- `osm_crypt`: «ਤਹਿਖਾਨਾ ਕਬਰਗਾਹ» puts two nouns side by side ('basement graveyard'), which isn't grammatical Punjabi.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «ਰੇਲ ਲਾਈਨ» / «ਟਰਾਮ ਲਾਈਨ», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 21 flagged, 20 applied in `768783b5a`. Six help/FAQ strings still said «ਸਿੱਧਾ ਪੱਧਰਾ» and are now «ਪੱਧਰਾ» (PA-S3). The three full-screen map buttons are spoken as labels, so they lost the «…ਲਈ» hint form. Also quoted option names, «ਸਟੀਕਤਾ» throughout the accuracy help, a grammar fix, and mistranslated OSM types (caravan, cowshed, rowing, games shop, sculpture, outdoor pitches). Held: `beacon_styles_drop` (Q10). Sheet Q7 now quotes a real string; the English it quoted had been rewritten.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 18 flagged, 17 applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_transit_stop_with_landmark` «ਲਈ» ("intended for", "for the sake of") → «ਦੇ ਨੇੜੇ»: the second name is a landmark near the stop.
- `osm_mast` «ਮਸਤੂਲ» is a ship's mast → «ਐਂਟੀਨਾ ਟਾਵਰ»; `osm_geyser` «ਗੀਜ਼ਰ» is a household water heater → «ਗਰਮ ਪਾਣੀ ਦਾ ਕੁਦਰਤੀ ਫੁਹਾਰਾ»; `osm_spring` «ਚਸ਼ਮਾ» is also a pair of glasses → «ਕੁਦਰਤੀ ਚਸ਼ਮਾ».
- `osm_trade` read as "commercial goods" → «ਉਸਾਰੀ ਸਮਾਨ ਦੀ ਦੁਕਾਨ»; `osm_tax` read as the tax authority → «ਟੈਕਸ ਸਲਾਹ ਦਫ਼ਤਰ»; `osm_outdoor` «ਆਊਟਡੋਰ ਸਮਾਨ ਦੀ ਦੁਕਾਨ»; `osm_castle` «ਕਿਲ੍ਹਾ».

Words made consistent: background is «ਬੈਕਗ੍ਰਾਊਂਡ» (not «ਪਿਛੋਕੜ», which is someone's history), service roads «ਸਰਵਿਸ ਰੋਡ», features «ਸਹੂਲਤਾਂ». Bowls, boules, BMX and running track now match their `osm_pitch_*` strings.

Left for a speaker:
- `osm_campanile` «ਘੰਟਾਘਰ» usually means a clock tower. Is there a word for a bell tower?

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_pitch_free_flying` «ਪੈਰਾਗਲਾਈਡਿੰਗ ਥਾਂ» → «ਪੈਰਾਗਲਾਈਡਿੰਗ ਦੀ ਥਾਂ»
- `osm_water_tank` «ਪਾਣੀ ਦੀ ਟੈਂਕੀ» → «ਅੱਗ ਬੁਝਾਊ ਪਾਣੀ ਦੀ ਟੈਂਕੀ»
- `osm_swimming_area` «ਤੈਰਾਕੀ ਖੇਤਰ» → «ਤੈਰਾਕੀ ਵਾਲੀ ਥਾਂ»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «ਪਹੁੰਚ ਬਿੰਦੂ» → «ਐਮਰਜੈਂਸੀ ਟਿਕਾਣਾ ਬੋਰਡ»
- `osm_sun_protection` «ਧੁੱਪ ਤੋਂ ਬਚਾਅ ਦੇ ਸਮਾਨ ਦੀ ਦੁਕਾਨ» → «ਧੁੱਪ ਰੋਕਣ ਵਾਲੇ ਪਰਦਿਆਂ ਦੀ ਦੁਕਾਨ»
- `osm_coffee` «ਕੌਫ਼ੀ ਦੀ ਦੁਕਾਨ» → «ਕੌਫ਼ੀ ਬੀਨਜ਼ ਦੀ ਦੁਕਾਨ»
- `osm_diving` «ਗੋਤਾਖੋਰੀ» → «ਡਾਈਵਿੰਗ ਬੋਰਡ»
- `osm_fireplace` «ਅੰਗੀਠੀ» → «ਅੰਗੀਠੀਆਂ ਦੀ ਦੁਕਾਨ»
- `osm_craft` «ਦਸਤਕਾਰੀ ਸਮਾਨ ਦੀ ਦੁਕਾਨ» → «ਕਲਾ ਅਤੇ ਸ਼ਿਲਪ ਸਮੱਗਰੀ ਦੀ ਦੁਕਾਨ»
- `osm_chemist` «ਕੈਮਿਸਟ ਦੀ ਦੁਕਾਨ» → «ਸਾਬਣ ਅਤੇ ਸਫ਼ਾਈ ਸਮਾਨ ਦੀ ਦੁਕਾਨ»
- `osm_rigger` «ਰਿਗਰ» → «ਬਾਦਬਾਨੀ ਰੱਸਿਆਂ ਦਾ ਕਾਰੀਗਰ»
- `osm_rc_car` «ਰਿਮੋਟ ਕੰਟਰੋਲ ਕਾਰ» → «ਰਿਮੋਟ ਕੰਟਰੋਲ ਕਾਰ ਟਰੈਕ»
- `osm_food` «ਖਾਣ-ਪੀਣ ਦੀ ਦੁਕਾਨ» → «ਖਾਣ ਵਾਲੇ ਸਮਾਨ ਦੀ ਦੁਕਾਨ»
- `osm_insulation` «ਇਨਸੂਲੇਸ਼ਨ» → «ਇਨਸੂਲੇਸ਼ਨ ਕਰਨ ਵਾਲੇ»
- `osm_airfield` «ਹਵਾਈ ਪੱਟੀ» → «ਫ਼ੌਜੀ ਹਵਾਈ ਪੱਟੀ»
- `osm_tea` «ਚਾਹ ਦੀ ਦੁਕਾਨ» → «ਚਾਹ ਪੱਤੀ ਦੀ ਦੁਕਾਨ»
- `osm_transit` «ਆਵਾਜਾਈ ਰੂਟ» → «ਟਰਾਮ ਜਾਂ ਮੈਟਰੋ ਲਾਈਨ»
- `osm_navigationaid` «ਨੇਵੀਗੇਸ਼ਨ ਸਹਾਇਕ» → «ਹਵਾਈ ਜਹਾਜ਼ਾਂ ਲਈ ਮਾਰਗ ਸੰਕੇਤ»
- `osm_training_area` «ਸਿਖਲਾਈ ਖੇਤਰ» → «ਫ਼ੌਜੀ ਸਿਖਲਾਈ ਖੇਤਰ»
- `osm_signal` «ਸਿਗਨਲ» → «ਰੇਲਵੇ ਸਿਗਨਲ»
- `osm_energy` «ਊਰਜਾ ਕੰਪਨੀ» → «ਊਰਜਾ ਉਪਕਰਣਾਂ ਦੀ ਦੁਕਾਨ»
- `osm_beach_resort` «ਬੀਚ ਰਿਜ਼ੌਰਟ» → «ਸਹੂਲਤਾਂ ਵਾਲਾ ਸਮੁੰਦਰੀ ਕੰਢਾ»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_block` «ਬਲਾਕ» → «ਰਾਹ ਰੋਕਣ ਵਾਲਾ ਬਲਾਕ». ਬਲਾਕ alone is normally a city, housing or administrative block, which the comment rules out; this is an obstacle that stops vehicles.
- `osm_barn` «ਕੋਠਾ» → «ਤੂੜੀ ਵਾਲਾ ਕੋਠਾ». ਕੋਠਾ alone means a house, room or flat roof (or a brothel), not a farm store for hay and crops.
- `osm_nursing_home` «ਨਰਸਿੰਗ ਹੋਮ» → «ਬਿਰਧ ਆਸ਼ਰਮ». In Indian usage ਨਰਸਿੰਗ ਹੋਮ is a small private hospital, not residential care for elderly people.
- `osm_kitchen` «ਰਸੋਈ ਦੇ ਸਮਾਨ ਦੀ ਦੁਕਾਨ» → «ਮਾਡਿਊਲਰ ਰਸੋਈ ਦੀ ਦੁਕਾਨ». Means a shop for kitchenware such as pots and utensils; this one plans and sells fitted kitchens.
- `osm_beacon` «ਸਿਗਨਲ ਬੱਤੀ» → «ਸਮੁੰਦਰੀ ਸੰਕੇਤ ਬੱਤੀ». ਸਿਗਨਲ ਬੱਤੀ is heard as a traffic light, while this is a light or signal that guides ships.
- `osm_register_office` «ਰਜਿਸਟਰੀ ਦਫ਼ਤਰ» → «ਜਨਮ ਅਤੇ ਵਿਆਹ ਰਜਿਸਟ੍ਰੇਸ਼ਨ ਦਫ਼ਤਰ». ਰਜਿਸਟਰੀ in Punjabi is the registration of a land or property deed, not of births, deaths and marriages.
- `osm_sally_port` «ਗੁਪਤ ਦਰਵਾਜ਼ਾ» → «ਸੁਰੱਖਿਆ ਵਾਲਾ ਦੋਹਰਾ ਗੇਟ». Means a secret door, while the feature is a secure, controlled entrance with two sets of doors.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_handicraft` «ਦਸਤਕਾਰੀ ਦੀ ਦੁਕਾਨ» → «ਦਸਤਕਾਰੀ ਵਰਕਸ਼ਾਪ»
- `osm_range` «ਫ਼ਾਇਰਿੰਗ ਰੇਂਜ» → «ਫ਼ੌਜੀ ਫ਼ਾਇਰਿੰਗ ਰੇਂਜ»
- `osm_apartment` «ਅਪਾਰਟਮੈਂਟ» → «ਛੁੱਟੀਆਂ ਲਈ ਅਪਾਰਟਮੈਂਟ»
- `osm_chalet` «ਸ਼ੈਲੇ» → «ਛੁੱਟੀਆਂ ਵਾਲਾ ਕਾਟੇਜ»
- `osm_covered_pavilion` «ਛੱਤ ਵਾਲਾ ਮੰਡਪ» → «ਥੰਮ੍ਹਾਂ ਵਾਲੀ ਛੱਤ»
- `osm_multi` «ਬਹੁ-ਵਰਤੋਂ» → «ਕਈ ਖੇਡਾਂ ਵਾਲੀ ਥਾਂ»
- `osm_turntable` «ਟਰਨਟੇਬਲ» → «ਰੇਲ ਇੰਜਣ ਘੁਮਾਉਣ ਵਾਲਾ ਚੱਕਰ»
- `osm_forestry` «ਜੰਗਲਾਤ» → «ਜੰਗਲਾਤ ਦਫ਼ਤਰ»
- `osm_climbing_adventure` «ਰੋਮਾਂਚਕ ਚੜ੍ਹਾਈ» → «ਰੱਸੀਆਂ ਵਾਲਾ ਐਡਵੈਂਚਰ ਪਾਰਕ»
- `osm_educational_institution` «ਵਿੱਦਿਅਕ ਅਦਾਰਾ» → «ਵਿੱਦਿਅਕ ਸੰਸਥਾ ਦਾ ਦਫ਼ਤਰ»
- `osm_free_flying` «ਮੁਕਤ ਉਡਾਣ» → «ਪੈਰਾਗਲਾਈਡਿੰਗ ਦੀ ਥਾਂ»
- `osm_vacant` «ਖਾਲੀ ਜਾਇਦਾਦ» → «ਖਾਲੀ ਦੁਕਾਨ»
- `osm_terminal` «ਟਰਮੀਨਲ» → «ਹਵਾਈ ਅੱਡੇ ਦਾ ਟਰਮੀਨਲ»
- `osm_games` «ਗੇਮਾਂ ਦੀ ਦੁਕਾਨ» → «ਬੋਰਡ ਗੇਮਾਂ ਦੀ ਦੁਕਾਨ»
- `osm_retail` «ਪ੍ਰਚੂਨ ਦੁਕਾਨ» → «ਦੁਕਾਨਾਂ ਵਾਲੀ ਇਮਾਰਤ»
- `osm_music` «ਸੰਗੀਤ ਦੀ ਦੁਕਾਨ» → «ਸੰਗੀਤ ਸੀਡੀ ਦੀ ਦੁਕਾਨ»
- `osm_art` «ਕਲਾ ਦੀ ਦੁਕਾਨ» → «ਕਲਾਕ੍ਰਿਤੀਆਂ ਦੀ ਦੁਕਾਨ»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_kent_carriage_gap` «ਕੈਂਟ ਕੈਰਿਜ ਗੈਪ» → «ਬੱਘੀਆਂ ਲਈ ਖੰਭਿਆਂ ਵਾਲਾ ਲਾਂਘਾ». A transliterated English name that no Punjabi listener would understand; it is a row of posts on the path.
- `osm_sump_buster` «ਸੰਪ ਬਸਟਰ» → «ਕਾਰਾਂ ਰੋਕਣ ਵਾਲਾ ਉਭਾਰ». A transliterated English name that would not be understood; it is a raised block in the road that stops cars.
- `directions_name_is_currently_street_address` «%1$s ਇਸ ਵੇਲੇ %2$s ਹੈ। ਗਲੀ ਦਾ ਪਤਾ %3$s ਹੈ।» → «%1$s ਦੀ ਮੌਜੂਦਾ ਦੂਰੀ %2$s ਹੈ। ਗਲੀ ਦਾ ਪਤਾ %3$s ਹੈ।». Says that the place is 700 metres, with no word for distance, so it can be heard as its size.
- `directions_name_is_currently` «%1$s ਇਸ ਵੇਲੇ %2$s ਹੈ।» → «%1$s ਦੀ ਮੌਜੂਦਾ ਦੂਰੀ %2$s ਹੈ।». Says that the place is 700 metres, with no word for distance, so it can be heard as its size.
- `osm_kissing_gate` «ਕਿਸਿੰਗ ਗੇਟ» → «ਇੱਕ-ਇੱਕ ਕਰਕੇ ਲੰਘਣ ਵਾਲਾ ਗੇਟ». The transliteration only suggests kissing, which the comment rules out, and does not tell the listener how the gate works.
- `osm_swing_gate` «ਝੂਲਦਾ ਗੇਟ» → «ਪਾਸੇ ਘੁੰਮਣ ਵਾਲਾ ਬੈਰੀਅਰ».

**2026-12-29 — "to" says that the path arrives (C10, Dave's point), no speaker involved.** «ਵੱਲ» can mean only "towards"; «ਤੱਕ» is "as far as". This replaces the wording in PA-S1; the word order is the same. All `unconfirmed`. `directions_towards_settlement` does mean "towards" and is unchanged.
- `confect_name_to_via` «%1$s, %2$s ਵੱਲ, %3$s ਰਾਹੀਂ» → «%1$s, %2$s ਤੱਕ, %3$s ਰਾਹੀਂ»
- `confect_name_to` «%1$s, %2$s ਵੱਲ» → «%1$s, %2$s ਤੱਕ»
- `confect_name_to_dead_end` «%1$s, ਬੰਦ ਗਲੀ ਵੱਲ» → «%1$s, ਬੰਦ ਗਲੀ ਤੱਕ»
- `confect_name_to_dead_end_via` «%1$s, ਬੰਦ ਗਲੀ ਵੱਲ, %2$s ਰਾਹੀਂ» → «%1$s, ਬੰਦ ਗਲੀ ਤੱਕ, %2$s ਰਾਹੀਂ»
- `confect_name_to_locked_gate` «%1$s, ਤਾਲਾਬੰਦ ਗੇਟ ਵੱਲ» → «%1$s, ਤਾਲਾਬੰਦ ਗੇਟ ਤੱਕ»
- `confect_name_to_locked_gate_via` «%1$s, ਤਾਲਾਬੰਦ ਗੇਟ ਵੱਲ, %2$s ਰਾਹੀਂ» → «%1$s, ਤਾਲਾਬੰਦ ਗੇਟ ਤੱਕ, %2$s ਰਾਹੀਂ»
- `confect_name_to_no_access_gate` «%1$s, ਦਾਖ਼ਲਾ ਮਨ੍ਹਾ ਵਾਲੇ ਗੇਟ ਵੱਲ» → «%1$s, ਦਾਖ਼ਲਾ ਮਨ੍ਹਾ ਵਾਲੇ ਗੇਟ ਤੱਕ»
- `confect_name_to_no_access_gate_via` «%1$s, ਦਾਖ਼ਲਾ ਮਨ੍ਹਾ ਵਾਲੇ ਗੇਟ ਵੱਲ, %2$s ਰਾਹੀਂ» → «%1$s, ਦਾਖ਼ਲਾ ਮਨ੍ਹਾ ਵਾਲੇ ਗੇਟ ਤੱਕ, %2$s ਰਾਹੀਂ»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_stand_builder` «ਸਟੈਂਡ ਬਣਾਉਣ ਵਾਲਾ» → «ਪ੍ਰਦਰਸ਼ਨੀ ਸਟਾਲ ਬਣਾਉਣ ਵਾਲਾ»
- `osm_public` «ਜਨਤਕ ਸਹੂਲਤ» → «ਜਨਤਕ ਇਮਾਰਤ»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «ਪ੍ਰਮਾਣੂ ਧਮਾਕੇ ਦੀ ਥਾਂ» → «ਪ੍ਰਮਾਣੂ ਪ੍ਰੀਖਣ ਦੀ ਥਾਂ»
- `osm_apartments` «ਅਪਾਰਟਮੈਂਟ» → «ਅਪਾਰਟਮੈਂਟ ਇਮਾਰਤ»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_entrance_named_with_destination` «%3$s ਤੋਂ %1$s %2$s» → «%1$s, %3$s ਵਾਲਾ %2$s»
- `osm_entrance_with_destination` «%1$s %2$s» → «%1$s, %2$s»
- `osm_path` «ਰਸਤਾ» → «ਪੈਦਲ ਰਸਤਾ»
- `osm_assembly_point` «ਇਕੱਠ ਦੀ ਥਾਂ» → «ਐਮਰਜੈਂਸੀ ਇਕੱਠ ਦੀ ਥਾਂ»
- `osm_water` «ਪਾਣੀ» → «ਝੀਲ ਜਾਂ ਛੱਪੜ»
- `osm_mast` «ਐਂਟੀਨਾ ਟਾਵਰ» → «ਉੱਚਾ ਖੰਭਾ»
- `osm_monitoring_station` «ਨਿਗਰਾਨੀ ਕੇਂਦਰ» → «ਵਾਤਾਵਰਨ ਨਿਗਰਾਨੀ ਕੇਂਦਰ»
- `osm_substation` «ਸਬ-ਸਟੇਸ਼ਨ» → «ਬਿਜਲੀ ਸਬ-ਸਟੇਸ਼ਨ»
- `osm_tinsmith` «ਕਲੀਗਰ ਦੀ ਦੁਕਾਨ» → «ਟੀਨ ਦੇ ਕਾਰੀਗਰ ਦੀ ਦੁਕਾਨ»
- `osm_animal_boarding` «ਪਸ਼ੂਆਂ ਦਾ ਰਹਿਣ ਘਰ» → «ਪਾਲਤੂ ਜਾਨਵਰਾਂ ਦਾ ਹੋਸਟਲ»
- `osm_garages` «ਗੈਰਾਜ» → «ਨਿੱਜੀ ਗੈਰਾਜ»
- `osm_garage` «ਗੈਰਾਜ» → «ਨਿੱਜੀ ਗੈਰਾਜ»
- `osm_builder` «ਮਿਸਤਰੀ» → «ਉਸਾਰੀ ਕੰਪਨੀ»
- `osm_bungalow` «ਬੰਗਲਾ» → «ਇੱਕ ਮੰਜ਼ਿਲਾ ਮਕਾਨ»
- `osm_climbing` «ਚੜ੍ਹਾਈ ਖੇਤਰ» → «ਕਲਾਈਂਬਿੰਗ ਦੀ ਥਾਂ»
- `osm_pitch_climbing` «ਚੜ੍ਹਾਈ ਖੇਤਰ» → «ਕਲਾਈਂਬਿੰਗ ਦੀ ਥਾਂ»
- `osm_bunker_silo` «ਬੰਕਰ ਸਾਇਲੋ» → «ਸਾਈਲੇਜ ਬੰਕਰ»
- `osm_apron` «ਜਹਾਜ਼ਾਂ ਦਾ ਐਪਰਨ» → «ਹਵਾਈ ਜਹਾਜ਼ਾਂ ਦੀ ਪਾਰਕਿੰਗ»
- `osm_hostel` «ਹੋਸਟਲ» → «ਸੈਲਾਨੀ ਹੋਸਟਲ»
- `osm_weightlifting` «ਭਾਰ ਚੁੱਕਣ ਦੀ ਥਾਂ» → «ਵੇਟਲਿਫਟਿੰਗ ਕੇਂਦਰ»
- `osm_pawnbroker` «ਗਹਿਣੇ ਰੱਖਣ ਵਾਲੀ ਦੁਕਾਨ» → «ਗਿਰਵੀ ਰੱਖਣ ਵਾਲੀ ਦੁਕਾਨ»
- `osm_hairdresser` «ਨਾਈ» → «ਹੇਅਰ ਸੈਲੂਨ»
- `osm_roundhouse` «ਰਾਊਂਡਹਾਊਸ» → «ਰੇਲ ਇੰਜਣਾਂ ਦਾ ਸ਼ੈੱਡ»
- `osm_shelter` «ਆਸਰਾ» → «ਮੀਂਹ ਤੋਂ ਬਚਾਅ ਵਾਲਾ ਸ਼ੈੱਡ»
- `osm_services` «ਸੇਵਾ ਖੇਤਰ» → «ਹਾਈਵੇ ਸਰਵਿਸ ਏਰੀਆ»
- `osm_dock` «ਗੋਦੀ» → «ਜਹਾਜ਼ਾਂ ਦੀ ਗੋਦੀ»
- `osm_health_food` «ਸਿਹਤਮੰਦ ਭੋਜਨ» → «ਸਿਹਤਮੰਦ ਭੋਜਨ ਦੀ ਦੁਕਾਨ»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_transit_stop_street_locality_bound` (and 9 like it): «%1$s, %2$s %3$s» → «%1$s, %2$s, %3$s». Heard as: Bus stop: Moor Road, Milngavie, on the north side.
- `directions_away_from_settlement`: «%1$s ਤੋਂ ਦੂਰ, %2$s ਤੁਹਾਡੇ ਪਿੱਛੇ» → «%1$s ਤੋਂ ਦੂਰ, ਜੋ ਤੁਹਾਡੇ ਤੋਂ %2$s ਪਿੱਛੇ ਹੈ». Heard as: A journey far from Cumbernauld; something unnamed is 1.3 km behind you.
- `confect_name_joins`: «%1$s, %2$s ਅਤੇ %3$s ਵਿਚਕਾਰ» → «%2$s ਅਤੇ %3$s ਵਿਚਕਾਰ %1$s». Heard as: Footpath, on between New pathway and the towpath: position garbled.
- `directions_name_goes_left` (and 4 like it): «%1$s, ਖੱਬੇ ਪਾਸੇ ਜਾਂਦੀ ਹੈ» → «%1$s, ਖੱਬੇ ਪਾਸੇ ਨੂੰ». Heard as: A footpath goes left, with a feminine verb, as if something else were going.
- `directions_along_traveling_n` (and 15 like it): «%1$s 'ਤੇ ਉੱਤਰ ਵੱਲ ਸਫ਼ਰ» → «%1$s 'ਤੇ ਉੱਤਰ ਵੱਲ ਸਫ਼ਰ ਕਰਦੇ ਹੋਏ». Heard as: On the M80 a journey towards the north-east towards Cumbernauld.

The app's own words need the oblique before a postposition («ਦਰਵਾਜ਼ਾ ਤੱਕ» → «ਦਰਵਾਜ਼ੇ ਤੱਕ»). That was left for code: see the next entry.

**2026-12-29 — the oblique of the app's own words is chosen in code (C18), no speaker involved.** 61 templates now write a name and its postposition as «{pa:%1$s|'ਤੇ}». «ਪੈਦਲ ਰਸਤਾ 'ਤੇ» → «ਪੈਦਲ ਰਸਤੇ 'ਤੇ», «ਦਰਵਾਜ਼ਾ ਤੱਕ» → «ਦਰਵਾਜ਼ੇ ਤੱਕ», «ਪੈਦਲ ਰਸਤਾ, X ਤੱਕ 'ਤੇ» → «ਪੈਦਲ ਰਸਤੇ 'ਤੇ, X ਤੱਕ». AI choices, `unconfirmed`.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `street_description_intersection`: «%1$s ਦੇ ਚੌਂਕ ਦੇ ਨੇੜੇ» → «ਇਸ ਚੌਂਕ ਦੇ ਨੇੜੇ: %1$s». Heard as: On Main Street, near the Station Road junction.
- `street_description_since` (and 1 like it): «{pa:%1$s|'ਤੇ}, {pa:%3$s|ਤੋਂ} %2$s» → «{pa:%1$s|'ਤੇ}, {pa:%3$s|ਤੋਂ} %2$s ਅੱਗੇ». Heard as: 630 metres from the park, on either side of it.
- `osm_lawyer`: «ਵਕੀਲ» → «ਵਕੀਲ ਦਾ ਦਫ਼ਤਰ». Heard as: A lawyer, a person, standing 20 metres away.
- `directions_ahead_road` (and 8 like it): «%1$s ਅੱਗੇ» → «ਅੱਗੇ: %1$s». Heard as: A footpath; go on by the steps, walking south.
- `directions_name_is_currently` (and 1 like it): «{pa:%1$s|ਦੀ} ਮੌਜੂਦਾ ਦੂਰੀ %2$s ਹੈ।» → «%1$s ਇਸ ਵੇਲੇ ਇੰਨੀ ਦੂਰ ਹੈ: %2$s।». Heard as: The library's present distance is north-west; and 'the lane's address is 12 Main Street'.
- `osm_restroom`: «ਪਖਾਨਾ» → «ਟਾਇਲਟ». Heard as: A latrine; the word also means excrement.

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The `directions_cardinal_*_bound` strings say «… ਵੱਲ ਜਾਣ ਵਾਲਾ»: «… ਜਾਣ ਲਈ» was heard as a purpose ("the stop is coming closer in order to go east"). AI, `unconfirmed`.
