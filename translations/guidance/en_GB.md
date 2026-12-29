# English, UK (en_GB) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` (resource dir `values-en-rGB`) |
| Corpus at last sweep | 1522 units, 249 differing from the US source (2026-09-24) |
| Baseline | Microsoft's en-GB iOS localisation (C14). 232 of 358 shared keys still verbatim, only 2 drifted |
| Last human input | 2026-09-25 (maintainer, a UK English speaker: EN-T1, EN-T2, EN-T3) and 2026-05 (JJ Gatchalian: VoiceOver hint casing, as in `es.md`) and 2026-04 (Luke Duncan: navigating-screen text) |
| Register | — |

Read with [`_common.md`](_common.md).

## Status of this file

en_GB is a spelling-and-vocabulary layer over the US source: «Metres»,
«favourite», «Travelling», «Public Transport», «Pavement». It's in good
shape, with only «program» ×2 and «license» ×3 remaining, and all three
«license» hits are GitHub URLs, which are correct. The one real question is
vocabulary Microsoft itself left American (EN-T1), now settled. Questions:
`docs/translation-questions/questions-en_GB.md` (Q1…Q2).

## Rules

### EN-T1 — Keep «intersection» (`confirmed`, 2026-09-25)

28 × «intersection», 5 × «junction». Microsoft's en-GB also kept
«intersection» (46 vs 1). Confirmed by a UK English speaker: "A junction is
really roads only, and a path meeting a road wouldn't normally be called a
junction." Soundscape's crossings are often path-meets-road, so «intersection»
is the right general word. Don't sweep to «junction».

### EN-T2 — Shop words follow UK usage per case (`confirmed`, 2026-09-25)

There is no general «store» → «shop» swap. The UK words are:
- **grocery store** stays: "there's no such thing as a grocery shop"
  (`groceries_places_nearby_description` «see a list of nearby grocery stores»);
- **supermarket** for a large one, **corner shop** for a small one, and
  **grocer's / greengrocer** for a fruit-and-vegetable shop
  (`osm_greengrocer` «Greengrocer» and `osm_supermarket` «Supermarket» already
  match);
- «App Store» / «Play Store» and the verb «store» stay.

«Convenience Store» stays (`osm_convenience_store`, and `filter_groceries`
«Groceries and Convenience Stores»): decided 2026-09-25. It is the OSM
`shop=convenience` category, which covers chain convenience stores as well as
corner shops, so the wider term is right.

### EN-T3 — «pavement», never «sidewalk»; «transit» is fine (`confirmed`, 2026-09-25)

"Sidewalk should never be used, it should always be pavement." A sweep found
no «sidewalk» in `values-en-rGB`, and both US strings containing it
(`confect_name_pavement`, `confect_name_pavement_next_to`) have GB overrides
saying «Pavement». New US strings with "sidewalk" need a GB override.
«transit» (9 uses) is acceptable in UK English and stays.

### EN-S1 — Title Case drift (`unconfirmed`, cosmetic)

A few strings were capitalised differently from the US source (`beacon_settings_style`
«Audio Beacon Styles» vs «Audio beacon styles»; `settings_collapse_section`
«Collapse section» vs «collapse section»). The lowercase first letter in hint
strings is deliberate: it's JJ's VoiceOver convention (#889). Don't "fix" it.

### EN-T4 — «Highway» and «Highway Ramp» are unreachable (`confirmed`, 2026-09-29)

`osm_highway` and `osm_highway_ramp` are keyed on the OSM values `highway` and
`highway_ramp` in `ResourceMapper.kt`. But the lookup key is always an
OpenMapTiles class or subclass (`motorway`, `trunk`, `primary`, …, `path`), and
"highway" is only ever the feature *type*. Slip roads come through as a flag on
an ordinary class. So neither string is ever spoken. They're probably Microsoft
leftovers. Dave (UK speaker) decided to leave «Highway» as it is. «Slip Road»
was uploaded anyway, because it's correct and harmless. Don't spend review time
on either.

## Rejected

Nothing yet.

## Open questions

Numbered as on the questionnaire.

1. Anything else that reads as American to a UK ear?
2. Anything else.

*Settled 2026-09-25: «intersection» stays (EN-T1); shop words per case, with
«grocery store» kept (EN-T2); «pavement» always, «transit» fine (EN-T3).*

## Provenance

**2024-12 — Microsoft baseline** (`en-GB.lproj`).
**2026-04 — Luke Duncan**, navigating-screen text.
**2026-05 — JJ Gatchalian**, hint casing and trailing periods (VoiceOver
convention, #889).
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 0 were restored to Microsoft's wording and 2 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). Nothing to upload.

**2026-09-25 — questionnaire answered by a UK English speaker.** Q1: keep
«intersection» (EN-T1). Q2: «grocery store» stays; supermarket / corner shop /
grocer's by size and kind (EN-T2). Q3: «pavement» always, «transit» fine
(EN-T3). Nothing to upload: the corpus already matches.

**2026-09-28 — JJ's English rewording and UI-name markup.** Only 4 strings were flagged (4 changed). The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and verified live.

**2026-09-28 — Weblate checks pass.** Loading indicator → «Loading». Uploaded live.

**2026-09-29 — full review (1586 units, 268 overridden).** 6 flagged, and 5 were uploaded and verified live:
the typo «mamber» (JJ, 2026-09-27, when he copied his English rewording across), `faq_supported_phones_answer` (a stale 2025
Android-only override now back to the US text, which covers iOS), `help_text_markers_content_2` «grocery
shop» → «grocery store» (EN-T2), `osm_highway_ramp` → «Slip Road», and `osm_window_construction` →
«Window Fitter» (the slash was read aloud). `osm_highway` was left as it is (EN-T4).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 44 flagged, 40 applied in `d672abe75`. Findings: `translations/review/2026-09-30-all-languages/en_GB-findings.json`.
Most serious fixed:
- `osm_stone`: Keyed on the bare value "stone" (natural=stone, historic=stone): usually a notable boulder or erratic.
- `help_text_automatic_callouts_when_3`: UI names are wrapped as *"Name"* where the source (and sibling help strings such as help_text_ahead_of_me_what) use plain *Name*;
- `help_text_my_location_what`: UI names are wrapped as *"Name"* where the source (and sibling help strings such as help_text_ahead_of_me_what) use plain *Name*;
Also changed the same day:
- `c85663f73`: `help_text_remote_control_how` now names the real Around Me button, following the English fix.

**2026-12-08 — full review (1697 units), no speaker involved.** 3 fixes in `f0994cf00`: «Homeware Shop» (US «Houseware»); «Underground Station» (Title Case); `tour_welcome` quotes the menu item «Cancel guided tutorial» (the US source had been corrected, en_GB lagged).

**2026-12-28 — full review, no speaker involved.** Read by `/translation-review`: the units that differ from the US source and every `osm_*` name; the rest searched for American words; 17 flagged, 16 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_tax` "Tax Office" suggests HMRC; an office giving tax advice is meant → «Tax Adviser's Office».
- `osm_beach_resort` "Seaside Resort" is a whole town → «Beach Resort»; `osm_trade` → «Builders' Merchant», as its note says; `osm_raceway` → «Racing Circuit»; `osm_water_fountain` → «Drinking Fountain».

Also changed: `osm_health_food` «Health Food Shop», `osm_surveillance` «Surveillance System», `osm_multi` «Multi-use Sports Facility», `osm_religion` «Religious Site», `osm_sport` «Sports Venue», `osm_rc_car` «Remote-Control Car Track», `osm_block` «Concrete Block», `osm_pavillion` «Sports Pavilion», `osm_toys` «Toy Shop», `osm_subway_named`, `menu_manage_locale`.

Left for a person: `osm_water_tap` «Drinking Water Tap» promises that the water is safe. The note says potable; does OpenStreetMap use the tag for other taps too?

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Access Point» → «Emergency Location Sign»
- `osm_sun_protection` «Sun Protection Shop» → «Awning and Blind Fitter»
- `osm_coffee` «Coffee Shop» → «Coffee Bean Shop»
- `osm_diving` «Diving» → «Diving Boards»
- `osm_fireplace` «Fireplace» → «Fireplace Shop»
- `osm_craft` «Craft Shop» → «Craft Supplies Shop»
- `osm_chemist` «Chemist» → «Toiletries Shop»
- `osm_rigger` «Rigger» → «Sailing Boat Rigger»
- `osm_beauty` «Beauty Shop» → «Beauty Salon»
- `osm_food` «Food Outlet» → «Food Shop»
- `osm_insulation` «Insulation» → «Insulation Installer»
- `osm_airfield` «Airfield» → «Military Airfield»
- `osm_tea` «Tea Shop» → «Loose Tea Shop»
- `osm_transit` «Transit Route» → «Tram or Underground Line»
- `osm_navigationaid` «Navigation Aid» → «Aircraft Navigation Aid»
- `osm_training_area` «Training Area» → «Military Training Area»
- `osm_signal` «Signal» → «Railway Signal»
- `osm_energy` «Energy Company» → «Energy Equipment Shop»

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Surveillance System» → «CCTV Camera»
- `osm_handicraft` «Craft Shop» → «Craft Workshop»
- `osm_range` «Firing Range» → «Military Firing Range»
- `osm_apartment` «Flat» → «Holiday Flat»
- `osm_chalet` «Chalet» → «Holiday Cottage»
- `osm_covered_pavilion` «Covered Pavilion» → «Canopy»
- `osm_multi` «Multi-use Sports Facility» → «Multi-Sport Venue»
- `osm_turntable` «Turntable» → «Railway Turntable»
- `osm_forestry` «Forestry» → «Forestry Office»
- `osm_climbing_adventure` «Climbing Adventure» → «High Ropes Course»
- `osm_educational_institution` «Educational Institution» → «Educational Organisation Office»
- `osm_free_flying` «Free Flight» → «Paragliding Site»
- `osm_vacant` «Vacant Property» → «Vacant Shop»
- `osm_terminal` «Terminal» → «Airport Terminal»
- `osm_games` «Games Shop» → «Board Game Shop»
- `osm_jeweller` «Jewellery Shop» → «Jewellery Workshop»
- `osm_retail` «Retail Shop» → «Retail Building»
- `osm_music` «Music Shop» → «Record Shop»
- `osm_beacon` «Beacon» → «Shipping Beacon»
- `osm_art` «Art Shop» → «Art Dealer»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire Gate» → «Wire Fence Gate».
- `osm_swing_gate` «Swing Gate» → «Swing Barrier».

**2026-12-29 — review of the strings changed since `upstream/main`, approved by Dave.** The nine marked * were wrong in the US English too, which changed with them. The question about `osm_water_tap` is settled: OpenStreetMap uses the tag for any public tap, and about 10% are marked as not drinkable, so the name must not promise that the water is safe.
- `osm_water_tap` «Drinking Water Tap» → «Water Tap» *
- `osm_car_sharing` «Car Sharing» → «Car Club Bay»
- `osm_shoemaker` «Shoemaker» → «Cobbler»
- `osm_public` «Public Facility» → «Public Building» *
- `osm_paddle_tennis` «Paddle Tennis» → «Padel» *
- `osm_9pin` «9-Pin» → «Ninepin Bowling» *
- `osm_watering_place` «Watering Place» → «Animal Watering Place» *
- `osm_variety_store` «Variety Shop» → «Discount Shop»
- `osm_grave_yard` «Graveyard» → «Cemetery» *
- `osm_dyke` «Dyke» → «Flood Bank»
- `osm_field_hockey` «Field Hockey» → «Hockey»
- `osm_horse_racing` «Horse Racing Track» → «Racecourse»
- `osm_confectionery` «Confectionery Shop» → «Sweet Shop»
- `osm_tobacco` «Tobacco Shop» → «Tobacconist»
- `osm_kindergarten` «Nursery» → «Nursery School»
- `osm_works` «Industrial Works» → «Factory» *
- `osm_stand_builder` «Stand Builder» → «Exhibition Stand Builder» *
- `osm_frame` «Frame Shop» → «Picture Framer»
- `osm_ses_station` «Emergency Service Station» → «State Emergency Service Station» *
- `osm_bicycle_rental` «Bicycle Hire» → «Cycle Hire»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `street_description_since` (and 2 like it): «On %1$s, %2$s since %3$s» → «On %1$s, %2$s past %3$s». Heard as: it has been 630 metres since the park, as if distance were time.
- `relative_left_right_direction_behind_right` (and 3 like it): «Behind right» → «Behind to the right». Heard as: 'behind right' is easily taken for 'right behind', which is directly behind.
- `directions_generic_tram` (and 1 like it): «tram» → «the tram». Heard as: 'on tram', a clipped phrase.

The US English had the same faults and changed with it. The nine strings were acknowledged as not stale in the other languages, because the meaning is the same.

Road numbers need an article in UK English only («along the M80», but US «along I-80»), and so do railway lines, rivers and tunnels. That was left for code: see the next entry.

**2026-12-29 — articles are chosen in code (C18), asked for by Dave.** «Travelling north along the M80», «On the Busby Railway», «Passing over the River Kelvin», «On a path», «On the path to Lennox Park». Only in UK English, because US English says "along I-80". Street names never take one, and "Way", "Bridge" and "River" don't trigger it because they are often part of a street name. «Ahead %1$s» stays telegraphic.
