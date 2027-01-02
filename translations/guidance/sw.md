# Swahili (sw) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Singular «wewe» («Uko tayari!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Swahili.** It has been AI-only since
2026-08-21. As with Hausa, idiomaticity can't be judged here. Things that
already work:
- «Uko tayari!» is gender-neutral, because Swahili doesn't mark gender.
- Traveling/Heading are «Unasafiri»/«Unatembea», the correct vehicle/walking
  split.
- «Kituo» for Waypoint is the same "stop" word Ukrainian chose (C1).
- The «ku»-infinitive hints compose with «Gusa mara mbili %1$s».
- There is no `sw.lproj`, so the Siri phrases stay in English.

Questions: `docs/translation-questions/questions-sw.md` (Q1…Q7).

## Glossary

| English | Swahili | Status | Note |
|---|---|---|---|
| Callout | tangazo la sauti | `unconfirmed` | |
| Audio Beacon | beacon ya sauti | `unconfirmed` | **The English word "beacon" left untranslated** in 114 places. See SW-T1 |
| Marker | alama | `unconfirmed` | |
| Waypoint | kituo | `unconfirmed` | |
| Landmarks | vivutio | `unconfirmed` | "Attractions", narrower than landmark |
| Intersection | makutano | `unconfirmed` | |
| Sleep / Snooze | Lala ; Sinzia | `unconfirmed` | |
| dead end | mwisho wa barabara | `unconfirmed` | "End of the road" |

## Rules

### SW-T1 — "beacon" is untranslated (`unconfirmed`)

«Beacon ya Sauti» keeps the English noun. That may be fine if Swahili
speakers know it (C12), or a native word such as «mwongozo wa sauti» (sound
guide) may be clearer. There are 114 occurrences, so ask first.

## Rejected

Nothing yet.

## Open questions

1. Beacon: keep «beacon», or a Swahili word? (SW-T1)
2. Is the Swahili generally natural, or does it read as machine translation?
3. Callout «tangazo la sauti»: natural?
4. Landmarks «vivutio»: too touristy?
5. **The four detail levels** (Kwa Kina / Rahisi / Muhimu / Kimya), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
6. Clock-face directions «katika saa %1$s»: Swahili time counts from 6 a.m., so «saa tatu» (hour 3) is 9 o'clock and a position meant as the right may be heard as the left. How should they be said, or should Swahili users use Left/Right? (all-language review 2026-09-30, `_common.md` C20)
7. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.** **2026-09-24 — corpus sweep.**
Nothing uploaded.

**2026-09-25 — truncation repaired (C16).** `help_config_voices_content` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_station` → «Stesheni» (it had been «Kituo», the same as Waypoint), `osm_path` → «Kijia» (it had been «Njia», same as Routes), `osm_dock` → «Godi». Uploaded live.

**2026-09-29 — Stale beacon FAQ fixed (C16).** `faq_how_to_use_beacon_answer` had been translated from an older English. Three passages were replaced to match the current source:
- the sailboat-tacking sentence, now "you may still need to make navigation choices along the way to work around obstacles";
- "turn the phone slowly", now "slowly turn in a circle";
- "the lighthouse metaphor … has natural implications", now "This design has a few natural results".

The extra *…* pair around the "tacks" word went with the sentence. The rest of the text was left unchanged. The new wording is `unconfirmed`. Found by a cross-language check after the bg/hr reviews. Uploaded and verified live.

**2026-09-29 — full review.** 29 fixes. Around Me button «Pande Zangu» → «Karibu Nami», the name used in 12 help and tour strings. Voices «Sauti» collided with the Audio section «Sauti» → «Aina za Sauti» (the Android help already said so; iOS help updated). Beacon «mwongozo wa sauti» / «Kiashiria» (5 strings) → «beacon ya sauti» like everywhere else (SW-T1 still asks whether to replace «beacon»). Help button names now match the labels («Zima/Washa Sauti ya Beacon», «Taarifa za Mahali», «Imekamilika»). 11 hints → ku-infinitives. Four crossing callouts «Inapita» ("it passes") → «Unapita». Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 27 flagged, 25 applied in `8f0a0ed45`. Findings: `translations/review/2026-09-30-all-languages/sw-findings.json`.
Most serious fixed:
- `help_text_nearby_markers_when`: 'mahali ulipo alama unazozifahamu' says 'where you are markers you know' (ulipo = where YOU are);
- `faq_use_with_wayfinding_apps_answer`: 'mahali panapoenda sawa na kile kilichopo' is garbled ('the place where it goes, same as what is in');
- `first_launch_prompt_message`: 'upande unaoelekea' means 'the direction you are facing', not 'the direction of your destination';

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «reli» / «njia ya tramu», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved.** 43 fixes in `40a79b462`, all `unconfirmed`: iOS app names back to English (Settings, Shortcuts; iOS has no Swahili; were «Mipangilio», «Njia za Mkato»); full-screen map buttons are labels; visual wording → «huorodhesha»/«itaorodhesha»; «Huo ndio mwisho» (class agreement); `confect_name_joins` «%1$s, kiungo kati ya %2$s na %3$s» (class-neutral; «inayounganisha» only fits N-class); home screen «skrini ya mwanzo» everywhere; minor paths «vijia» (not Routes «njia»); background «Chinichini»; example café «Kafe»; «Mipangilio ya Juu ya Alama na Njia»; «palipo muhimu kwako»; `action_item_not_found` (was «no longer being saved»); place names: English words translated (Tatuu, Gofu, Tiara, Sataranji, swinger), misspellings («Biliadi», «Boya la Uokoaji», «Viunzi», «ya Mbao»), wrong senses (garages, art installation, lock gate, golf green, cycling, DIY), builders' merchant, and fountain/drinking fountain/geyser/castle/recreation ground/ridge/apartment/variety store split from the types they shared a word with. No fix: `osm_paragliding` «Parasela» (not a recognised word; needs a speaker).

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 29 flagged, 28 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_track` «Njia ya Mbio» → «Barabara ya Vumbi». The app speaks it for unnamed farm and forest tracks (`highway=track`), and the old word was a racing or running track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day.
- The five `distance_format_*` strings (metres, km, spoken km, feet, miles) put the number first; Swahili puts the unit first, as the help already did: «mita 12», «km 2».
- `osm_pitch_bowls` / `osm_bowls` «Mabakuli» are dishes for food; the game is now «Bowls».
- `street_description_since` / `directions_on_road_and_settlement_since`: «tangu» is "since" in time → «kutoka».
- The theme strings said «Nyepesi» (light in weight) → «Meupe» / «Meusi».
- `directions_transit_stop_with_landmark` «kwa ajili ya» ("for the sake of") → «karibu na».

Also changed: `osm_garage` «Banda la Kuegesha Gari» («Karakana» is a workshop), `osm_apartments` «Jengo la Fleti», `osm_tax` «Ofisi ya Ushauri wa Kodi» (an adviser, not the authority), `osm_rc_car` «Magari ya Rimoti», `osm_kiosk` «Kioski» (a hut is «Kibanda»), stadium and running track split from sports field and raceway, `ios_permission_motion` «unaoelekea», `tour_finish`. Sports made consistent: rugby «Raga», volleyball «Mpira wa Wavu», chess «Sataranji».

Left for a speaker: `menu_media_controls` «Vidhibiti vya Sauti» reads as volume or voice controls, while the help says «vitufe vya midia». «Vidhibiti vya Midia» is a candidate; every label and help page that quotes it would have to change together.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_terminal` «Kituo cha Usafiri» → «Jengo la Abiria la Uwanja wa Ndege»
- `osm_motocross` «Uwanja wa Mbio za Motokrosi» → «Njia ya Motocross»
- `osm_pitch_athletics` «Njia ya Riadha» → «Uwanja wa Riadha»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Njia ya Kuingilia» → «Kibao cha Mahali pa Dharura»
- `osm_sun_protection` «Duka la Vifaa vya Kujikinga na Jua» → «Fundi wa Turubai na Blaindi»
- `osm_diving` «Kupiga Mbizi» → «Mahali pa Kurukia Majini»
- `osm_fireplace` «Jiko la Moto» → «Duka la Majiko»
- `osm_craft` «Duka la Kazi za Mikono» → «Duka la Vifaa vya Kazi za Mikono»
- `osm_chemist` «Duka la Dawa» → «Duka la Vipodozi na Vifaa vya Usafi»
- `osm_rigger` «Fundi wa Kamba na Mifumo ya Kunyanyua» → «Fundi wa Kamba za Mashua za Tanga»
- `osm_rc_car` «Magari ya Rimoti» → «Uwanja wa Magari ya Rimoti»
- `osm_beauty` «Duka la Urembo» → «Saluni ya Urembo»
- `osm_food` «Kituo cha Chakula» → «Duka la Vyakula»
- `osm_insulation` «Vifaa vya Kuhami Joto» → «Fundi wa Kuhami Joto»
- `osm_airfield` «Uwanja wa Ndege Mdogo» → «Uwanja wa Ndege wa Kijeshi»
- `osm_transit` «Njia ya Usafiri wa Umma» → «Njia ya Tramu au Metro»
- `osm_navigationaid` «Kifaa cha Urambazaji» → «Kifaa cha Kuongozea Ndege»
- `osm_training_area` «Eneo la Mafunzo» → «Eneo la Mafunzo ya Kijeshi»
- `osm_signal` «Ishara» → «Ishara ya Reli»
- `osm_energy` «Kampuni ya Nishati» → «Duka la Vifaa vya Nishati»
- `osm_beach_resort` «Mapumziko ya Ufukweni» → «Ufuo wenye Huduma»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_climbing_adventure` «Matukio ya Kupanda Miamba» → «Bustani ya Michezo ya Kamba». Says 'rock climbing events', but it is an adventure park with rope walks between trees or poles.
- `osm_forestry` «Misitu» → «Ofisi ya Misitu». Says 'forests', but the comment says it is a forestry office and not the forest itself.
- `osm_horse_stile` «Njia ya Kuvukia Farasi» → «Kizuizi cha Kuvukia Farasi». Sounds like a horse crossing, which the comment rules out; it is a low barrier that horses step over.
- `osm_sally_port` «Mlango wa Siri wa Ngome» → «Lango la Ulinzi lenye Milango Miwili». Says 'secret door of a fort', but it is a guarded, controlled entrance to a prison or fortress.
- `osm_kent_carriage_gap` «Pengo la Kent» → «Nguzo za Kupitisha Magari ya Farasi». 'Gap of Kent' means nothing to a listener; it is a row of posts that lets horse-drawn carriages through.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Ufuatiliaji» → «Kamera ya Usalama»
- `osm_handicraft` «Duka la Kazi za Mikono» → «Karakana ya Kazi za Mikono»
- `osm_range` «Uwanja wa Mazoezi ya Kupiga Risasi» → «Uwanja wa Kijeshi wa Kupiga Risasi»
- `osm_apartment` «Fleti» → «Fleti ya Likizo»
- `osm_chalet` «Nyumba ya Mbao ya Likizo» → «Nyumba ya Likizo»
- `osm_multi` «Matumizi Mchanganyiko» → «Uwanja wa Michezo Mbalimbali»
- `osm_turntable` «Jukwaa la Kuzungusha» → «Jukwaa la Kugeuzia Treni»
- `osm_educational_institution` «Taasisi ya Elimu» → «Ofisi ya Taasisi ya Elimu»
- `osm_free_flying` «Kuruka Bila Injini» → «Eneo la Paragliding»
- `osm_vacant` «Jengo Lisilokaliwa» → «Duka Lisilotumika»
- `osm_games` «Duka la Michezo» → «Duka la Michezo ya Mezani»
- `osm_jeweller` «Duka la Vito» → «Karakana ya Vito»
- `osm_retail` «Duka la Rejareja» → «Jengo la Maduka»
- `osm_music` «Duka la Muziki» → «Duka la Kanda na CD»
- `osm_beacon` «Kiashiria cha Urambazaji» → «Kiashiria cha Meli»
- `osm_art` «Duka la Sanaa» → «Duka la Kazi za Sanaa»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Lango la Hampshire» → «Lango la Waya».
- `osm_swing_gate` «Lango Linalofunguka» → «Kizuizi cha Kufunguka Pembeni».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_public` «Kituo cha Umma» → «Jengo la Umma»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Eneo la Mlipuko wa Nyuklia» → «Eneo la Majaribio ya Nyuklia»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_entrance_with_destination` «%1$s %2$s» → «%2$s wa %1$s»
- `osm_entrance_named_with_destination` «%1$s %2$s kutoka %3$s» → «%2$s wa %1$s kutoka %3$s»
- `osm_pylon` «Nguzo Ndefu» → «Mnara wa Nyaya za Umeme»
- `osm_cannon` «Mzinga» → «Mzinga wa Kivita»
- `osm_pastry` «Duka la Keki na Mikate» → «Duka la Keki»
- `osm_camp_site` «Kambi» → «Eneo la Kupiga Kambi»
- `osm_raceway` «Uwanja wa Mbio» → «Uwanja wa Mbio za Magari»
- `osm_toys` «Duka la Michezo ya Watoto» → «Duka la Vitu vya Kuchezea»
- `osm_architect` «Ofisi ya Mbunifu» → «Ofisi ya Mbunifu Majengo»
- `osm_upholsterer` «Fundi wa Samani» → «Fundi wa Makochi»
- `osm_greenhouse` «Chafu» → «Kitalu Nyumba»
- `osm_darts` «Mchezo wa Mishale» → «Mchezo wa Vishale»
- `osm_lifeguard_base` «Kituo cha Waokoaji» → «Kituo cha Waokoaji wa Majini»
- `osm_organic` «Duka la Vyakula vya Asili» → «Duka la Vyakula vya Kilimo Hai»
- `osm_aircraft` «Ndege» → «Ndege ya Kihistoria»
- `osm_cliff` «Genge» → «Genge la Mwamba»
- `osm_health_food` «Chakula cha Afya» → «Duka la Vyakula vya Afya»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_away_from_settlement`: «mbali na %1$s, %2$s nyuma yako» → «ukitoka %1$s, %2$s nyuma yako». Heard as: Far from Cumbernauld, 1.3 km behind you.
- `confect_name_to_no_access_gate_via` (and 1 like it): «%1$s hadi lango lenye marufuku ya kuingia kupitia %2$s» → «%1$s kupitia %2$s hadi lango lenye marufuku ya kuingia». Heard as: A path to a gate where entering by way of the steps is banned.
- `directions_name_goes_left` (and 2 like it): «%1$s, inaelekea kushoto» → «%1$s, kuelekea kushoto». Heard as: A path to Main Street; "it" (perhaps the street, or the river) heads left.
- `street_description_relative_before` (and 1 like it): «Kwenye %1$s kabla kidogo ya %2$s» → «Kwenye %1$s, kidogo kabla ya %2$s». Heard as: On Rupert Street "before a little of" St John's Bridge.

For a speaker, before anything else: clock directions «katika saa 3» can be heard as a time of day, or as the opposite side, because Swahili hours are counted from sunrise (question 6).

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_to_dead_end` (and 1 like it): «%1$s hadi mwisho wa barabara» → «%1$s bila njia ya kutokea». Heard as: A road to the end of the road; Haymarket as far as the end of the road.
- `confect_name_pavement_next_to` (and 2 like it): «Njia ya miguu karibu na %1$s» → «Njia ya miguu kando ya %1$s». Heard as: A footpath somewhere near Main Street; a path near the river.
- `directions_name_is_currently` (and 1 like it): «%1$s kwa sasa iko %2$s.» → «%1$s kwa sasa iko umbali wa %2$s.». Heard as: The library is at present 40 metres; the address of the road is 12 Main Street.
- `directions_on_road_and_settlement` (and 2 like it): «Kwenye %1$s na si mbali na %2$s» → «Kwenye %1$s, si mbali na %2$s». Heard as: A link between a parking area and Station Road and not far from Orchardhill, with the three places run together.
- `relative_degrees_direction`: «one: katika digrii %1$s | other: katika digrii %1$s» → «one: mwelekeo wa digrii %1$s | other: mwelekeo wa digrii %1$s». Heard as: In degrees 30, perhaps a temperature.
- `directions_at_poi`: «Kwenye %1$s» → «Uko %1$s». Heard as: On Giffnock, as if on a road or surface.
- `osm_car_wash`: «Kuosha Magari» → «Sehemu ya Kuosha Magari». Heard as: Washing cars, an activity.
- `osm_clock`: «Saa» → «Saa ya Umma». Heard as: Hour, time or watch, as if the time is about to be told.
- `osm_shelter`: «Banda la Kujikinga» → «Banda la Kujikinga na Mvua». Heard as: A shed for protecting yourself, from what is unclear.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `action_no_route_active` «Hakuna njia inayoendeshwa» → «Hakuna njia inayotumika»: «inayoendeshwa» is "being driven". AI, `unconfirmed`.
