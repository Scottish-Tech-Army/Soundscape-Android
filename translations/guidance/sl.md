# Slovenian (sl) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «vi» (vikanje, plural agreement «Pripravljeni ste!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Slovenian.** It has been AI-only since
2026-08-23. Things that already work:
- The VoiceOver template «Dvakrat tapnite za %1$s» with verbal-noun hints
  («utišanje zvočnega svetilnika») composes correctly.
- Traveling/Heading are «Vožnja»/«Hoja», the correct vehicle/walking split.
- Formal Slovenian takes plural agreement, so «Pripravljeni ste!» is correct
  and gender-neutral.

Questions: `docs/translation-questions/questions-sl.md` (Q1…Q8).

## Glossary

| English | Slovenian | Status | Note |
|---|---|---|---|
| Callout | zvočno obvestilo | `unconfirmed` | **«obvestilo» is Android's word for a system notification.** See SL-T1 |
| Audio Beacon | zvočni svetilnik | `unconfirmed` | «svetilnik» = lighthouse, a visual image (C12). See Q2 |
| Marker | oznaka | `unconfirmed` | |
| Waypoint | točka poti | `unconfirmed` | |
| Landmarks | znamenitosti | `unconfirmed` | |
| Intersection | križišče | `unconfirmed` | |
| Sleep / Snooze | Spanje / V spanju ; V dremežu | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Podrobno / Poenostavljeno / Osnovno / Brez zvoka | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Podrobno / Uravnoteženo / Tiho / Brez zvoka |
| dead end | slepa ulica | `unconfirmed` word; case fixed 2026-09-24. See SL-G1 |

## Rules

### SL-G1 — «do slepa ulica» must be genitive «do slepe ulice» (`confirmed` fixed 2026-09-24)

**Fixed 2026-09-24:** `confect_name_dead_end` is now «slepe ulice», uploaded to Weblate and verified live.

Rule C9, and Slovenian is on its list. One string.

### SL-G2 — The app's own words are declined in code (`fixed` in code, 2026-12-29)

«Na Pešpot» was heard as "onto the footpath". Templates name the case, «Na {sl-loc:%1$s}», and
`GrammarCases.kt` declines the app's own words («Na pešpoti do perona»). Map names stay as they are.
**New spoken templates with a place or way after a preposition must use the marker** (C18).

### SL-T1 — Callout «zvočno obvestilo» collides with notifications (`unconfirmed`)

The same issue as fr/pl/bg/id. Croatian and Serbian use «najava»
(announcement). The Slovenian equivalent would be «napoved». Ask before
sweeping.

### SL-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

## Rejected

Nothing yet.

## Open questions

1. Callout: «zvočno obvestilo» or «napoved»? (SL-T1)
2. Beacon «zvočni svetilnik»: odd for a sound?
3. Waypoint «točka poti»: natural?
4. Snooze «V dremežu»: clear?
5. Is vikanje right?
6. **The four detail levels** (Podrobno / Poenostavljeno / Osnovno / Brez zvoka), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
7. Clock-face directions «na %1$s. uri»: does the TTS read «3.» as «tretji»? Words («na tretji uri»), or «ob treh»? (all-language review 2026-09-30, C20)
8. Anything else.

## Provenance

**2026-08-23 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-24 — dead-end case fix applied.** `confect_name_dead_end` → «slepe ulice» (the C9 batch fix across ru, cs, sk, hr, sr, sl, pl and is).

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Byte `*_a11y` plurals: the «two»/«few» forms had no number; `%1$s` restored. `osm_bowls` → «Balinanje na travi» (boules keeps «Balinanje»). Uploaded live.

**2026-09-29 — Stale beacon FAQ fixed (C16).** `faq_how_to_use_beacon_answer` had been translated from an older English. Three passages were replaced to match the current source:
- the sailboat-tacking sentence, now "you may still need to make navigation choices along the way to work around obstacles";
- "turn the phone slowly", now "slowly turn in a circle";
- "the lighthouse metaphor … has natural implications", now "This design has a few natural results".

The extra *…* pair around the "tacks" word went with the sentence. The rest of the text was left unchanged. The new wording is `unconfirmed`. Found by a cross-language check after the bg/hr reviews. Uploaded and verified live.

**2026-09-29 — European batch review.** 16 hints were infinitives, imperatives or 2pl verbs instead of the verbal noun (accusative) that follows «za» («dodati», «Preklopi», «izvedeti o…», «odpreti meni» → «dodajanje», «preklop», «informacije o…», «odpiranje menija»); `places_nearby_selection_description` «izbira» → accusative «izbiro». Help texts named the stop button «Ustavi pot» (label «Zaustavi pot», 3 strings) and the mute pair «izklopi/vklopi zvok svetilnika» (labels «Utišaj/Odtišaj svetilnik», 2 strings). 21 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 52 flagged, 42 applied in `527387cee`. Findings: `translations/review/2026-09-30-all-languages/sl-findings.json`.
Most serious fixed:
- `directions_name_goes_left`: Template says the road «zavije levo» ("turns left"), while the onboarding example of the same callout (first_launch_callouts_example_3) says «poteka levo».
- `directions_name_goes_right`: Same as directions_name_goes_left: match first_launch_callouts_example_4 «poteka desno» (C11).
- `osm_casino`: «Igralnica» is also osm_gambling, so casino and gambling venue sound the same;

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «železniški progi» / «tramvajski progi», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — five-string check across all languages, no speaker involved.** `settings_keep_value` / `settings_use_value` follow "Double tap to" but had been left as commands; now the hint form (`0172f7236`).

**2026-12-04 — full review (1697 units), no speaker involved.** 15 flagged, all applied in `17a551320`. OSM mistranslations: sailmaker «Jadrar» (a sailor) → «Izdelovalec jader», mast «Jambor» (a ship's mast) → «Antenski drog», debris «Ruševine» (same word as ruins) → «Drobir», navigation aid → «Navigacijska oznaka», plumber → «Vodoinštalater», karting/motocross track words that don't exist, bowling green with English "bowls" left in, «Ledeno drsališče», «Videonadzor». Restored the quotes around the marker name in `universal_links_marker_share_message`. Visual «prikaži» for things read aloud: `voice_cmd_not_recognized` → «bo navedel», and the spoken commands `voice_cmd_list_routes` / `voice_cmd_list_markers` → «Naštej poti» / «Naštej oznake» (users now say these). `callouts_nothing_to_call_out_now` lost a nonstandard «za + infinitive». All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track` stays «Steza» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Kolovoz» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 56 flagged, 55 applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_ahead_road` and its eight `_heading_*` strings: «Naravnost %1$s» sounds like the instruction "straight on!" (C11) → «Pred vami %1$s».
- `directions_transit_stop_with_landmark` «za» ("intended for", or "behind") → «blizu»: the second name is a landmark near the stop.
- `faq_how_to_use_beacon_answer` said "imagine the lighthouse as a lighthouse", because «svetilnik» is both → «Zvočni svetilnik je kot pravi svetilnik na obali, le da je za vaša ušesa.»
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` had English word order → a comma between the two names, which needs no case.
- `callouts_streets_and_junctions_description` said "the road you are walking on", which excludes vehicles → «po kateri greste». The tutorial's «avtobusno postajo» (a bus station) → «avtobusno postajališče».
- The three full-screen map buttons are spoken as labels → «Prikaži zemljevid čez cel zaslon», «Zapri celozaslonski zemljevid».
- Split from words they shared: `osm_fountain` «Fontana» (a well is «Vodnjak»), `osm_beacon` «Navigacijski signal», `osm_confectionery` «Trgovina s sladkarijami», `osm_variety_store` «Trgovina z raznovrstnim blagom».

Words made consistent: «domači zaslon», service roads «dovozne ceste», «kontrolniki za predstavnost», start «Zaženi», «aplikacija Soundscape» instead of declining the name, »…« quotation marks, motorcycles «motorna kolesa» (not «motorji», engines), «bejzbol». Also changed: `osm_water_fountain`, `osm_trade`, `osm_tax`, `osm_pylon`, `osm_bollard`, `osm_cabin`, `osm_cliff`, `osm_vacant`, `osm_health_food`.

Left for a speaker:
- `osm_path` is «Pešpot» since 2026-12-29 (AI choice; «Pot» is also the word for Routes, and «Steza» is `osm_track`). Is it the natural word for an unnamed path?
- «Pred vami Glavna ulica»: natural by ear?

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_newsagent` «Trafika» → «Prodajalna časopisov»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Dostopna točka» → «Reševalna točka»
- `osm_sun_protection` «Trgovina z zaščito pred soncem» → «Izdelava senčil»
- `osm_coffee` «Kavarna» → «Trgovina s kavo»
- `osm_diving` «Potapljanje» → «Skoki v vodo»
- `osm_fireplace` «Kamin» → «Trgovina s kamini»
- `osm_craft` «Trgovina z ročnimi izdelki» → «Trgovina z ustvarjalnim materialom»
- `osm_rigger` «Riger» → «Izdelovalec ladijskega vrvja»
- `osm_rc_car` «Radijsko vodeni avtomobil» → «Proga za radijsko vodene avtomobile»
- `osm_food` «Ponudnik hrane» → «Živilska trgovina»
- `osm_insulation` «Izolacija» → «Izolacijska dela»
- `osm_airfield` «Vzletišče» → «Vojaško letališče»
- `osm_transit` «Linija javnega prevoza» → «Proga tramvaja ali podzemne železnice»
- `osm_navigationaid` «Navigacijska oznaka» → «Navigacijska naprava za letala»
- `osm_training_area` «Vadbeno območje» → «Vojaško vadbišče»
- `osm_signal` «Signal» → «Železniški signal»
- `osm_energy` «Energetsko podjetje» → «Trgovina z energetsko opremo»
- `osm_beach_resort` «Plažno letovišče» → «Urejena plaža»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_waste_disposal` «Odlagališče odpadkov» → «Zabojniki za odpadke». "Odlagališče odpadkov" is a landfill site; this is a place with large bins for household rubbish.
- `osm_apartment` «Stanovanje» → «Apartma». "Stanovanje" is somebody's home; a flat rented by holidaymakers is "apartma".
- `osm_greengrocer` «Zelenjadnica» → «Sadje in zelenjava». "Zelenjadnica" is a vegetable plant, not a shop; greengrocers are signed "Sadje in zelenjava".
- `osm_stile` «Prestopnica» → «Prelaz čez ograjo». "Prestopnica" is a female offender, so it isn't understood as a stile.
- `osm_horse_stile` «Prehod za konje» → «Prestopna ovira za konje». "Prehod za konje" sounds like a horse crossing on a road, which the comment rules out; this is a low barrier to step over.
- `osm_kent_carriage_gap` «Kentska vrzel za vozičke» → «Stebrički s prehodom za kočije». "Vozički" are prams, trolleys or wheelchairs; these posts let horse-drawn carriages through.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Videonadzor» → «Nadzorna kamera»
- `osm_handicraft` «Trgovina z ročnimi izdelki» → «Rokodelska delavnica»
- `osm_range` «Strelišče» → «Vojaško strelišče»
- `osm_chalet` «Brunarica» → «Počitniška hiša»
- `osm_covered_pavilion` «Pokrit paviljon» → «Nadstrešek»
- `osm_multi` «Večnamensko» → «Večnamenski športni prostor»
- `osm_turntable` «Obračalna plošča» → «Železniška obračalna plošča»
- `osm_forestry` «Gozdarstvo» → «Gozdarska pisarna»
- `osm_climbing_adventure` «Pustolovsko plezanje» → «Pustolovski park»
- `osm_educational_institution` «Izobraževalna ustanova» → «Pisarna izobraževalne organizacije»
- `osm_free_flying` «Prosto letenje» → «Vzletišče za jadralna padala»
- `osm_vacant` «Prazna nepremičnina» → «Prazna trgovina»
- `osm_terminal` «Terminal» → «Letališki terminal»
- `osm_games` «Trgovina z igrami» → «Trgovina z družabnimi igrami»
- `osm_retail` «Trgovina na drobno» → «Trgovska stavba»
- `osm_music` «Glasbena trgovina» → «Trgovina s ploščami»
- `osm_art` «Umetniška trgovina» → «Trgovina z umetninami»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_swing_gate` «Krilna vrata» → «Vrtljiva zapora».
- `osm_sally_port` «Izpadna vrata» → «Varovan vhod». "Izpadna vrata" is not understandable, and sounds like a door that falls out; this is a secure, controlled entrance.
- `directions_crossing_waterway` «Nadvoz nad %1$s» → «Zdaj ste nad %1$s». "Nadvoz" is a road flyover, so it is wrong over a river or on foot, and it names a structure instead of saying where the user is.
- `directions_crossing_railway_generic` «Nadvoz nad železnico» → «Zdaj ste nad železnico». "Nadvoz" is a road flyover, wrong for someone on a footbridge; keep it in step with directions_crossing_waterway.
- `directions_going_under_railway` «Podvoz pod %1$s» → «Zdaj ste pod %1$s». "Podvoz" is a road underpass, which doesn't suit a train passenger or walker; keep it symmetrical with directions_crossing_waterway.
- `directions_going_under_railway_generic` «Podvoz pod železnico» → «Zdaj ste pod železnico». "Podvoz" names a road underpass instead of saying where the user is; keep it symmetrical with directions_crossing_railway_generic.
- `directions_name_is_currently_street_address` «%1$s je trenutno %2$s. Naslov je %3$s.» → «%1$s: trenutna oddaljenost %2$s. Naslov je %3$s.». "X is currently 700 metres" sounds like the size of the place; the comment asks for a word such as "distance".
- `directions_name_is_currently` «%1$s je trenutno %2$s.» → «%1$s: trenutna oddaljenost %2$s.». Same as directions_name_is_currently_street_address: it sounds like a size, not how far away the place is.
- `confect_name_to_via` «%1$s do %2$s prek %3$s» → «%1$s do %2$s, vmes %3$s». "Prek" needs a genitive, so the unchanged words give "prek stopnice", "prek most", and it can also mean "over the top of".
- `confect_name_via` «%1$s prek %2$s» → «%1$s, vmes %2$s». "Prek" needs a genitive, so the unchanged words give "prek stopnice", "prek predor".
- `confect_name_to_dead_end_via` «%1$s do slepe ulice prek %2$s» → «%1$s do slepe ulice, vmes %2$s». "Prek" needs a genitive that the unchanged word can't take ("prek stopnice").
- `confect_name_to_locked_gate_via` «%1$s do zaklenjenih vrat prek %2$s» → «%1$s do zaklenjenih vrat, vmes %2$s». "Prek" needs a genitive that the unchanged word can't take ("prek most").
- `confect_name_to_no_access_gate_via` «%1$s do vrat s prepovedjo prehoda prek %2$s» → «%1$s do vrat s prepovedjo prehoda, vmes %2$s». "Prek" needs a genitive that the unchanged word can't take ("prek most").
- `osm_debris` «Drobir» → «Razsut material». "Drobir" heard alone is small change (coins); this is loose rubble blocking the way.
- `osm_hampshire_gate` «Hampshirska vrata» → «Žična vrata».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Industrijski obrat» → «Tovarna»
- `osm_ses_station` «Postaja reševalne službe» → «Postaja civilne zaščite»
- `osm_public` «Javni objekt» → «Javna stavba»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Mesto jedrske eksplozije» → «Mesto jedrskega poskusa»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_path` «Pot» → «Pešpot»
- `osm_parking_entrance` «Vhod na parkirišče» → «Vhod v parkirno hišo»
- `osm_mast` «Antenski drog» → «Visok drog»
- `osm_cabin` «Počitniška hišica» → «Lesena hišica»
- `osm_antiques` «Antikvariat» → «Starinarnica»
- `osm_amusement_arcade` «Igralna dvorana» → «Dvorana z arkadnimi igrami»
- `osm_clinic` «Klinika» → «Zdravstveni dom»
- `osm_telecommunication` «Trgovina s telekomunikacijsko opremo» → «Telekomunikacijsko podjetje»
- `osm_doityourself` «Trgovina za domača dela» → «Trgovina za domače mojstre»
- `osm_unmanaged_crossing` «Neurejen prehod za pešce» → «Prehod za pešce brez semaforja»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_name_continues_ahead`: «%1$s, nadaljuje naravnost» → «%1$s, nadaljuje se naravnost». Heard as: Main Street, he/she/it continues (something) straight on.
- `directions_junction_with_ref` (and 3 like it): «Priključek %1$s» → «priključka %1$s». Heard as: at 'Junction 5' (a nominative dropped into the sentence).

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_to_dead_end` (and 1 like it): «%1$s do slepe ulice» → «%1$s brez izhoda». Heard as: A road that takes you to some other street, which is a dead end.
- `directions_name_goes_left` (and 3 like it): «%1$s, poteka levo» → «%1$s, gre levo». Heard as: Stewart Street runs along on the left.
- `directions_towards_settlement`: «proti %1$s, oddaljeno %2$s» → «proti %1$s, še %2$s». Heard as: towards Cumbernauld, something is 1.6 km away.
- `directions_approaching_name`: «Bližanje %1$s» → «Približujete se postaji %1$s». Heard as: 'The approaching of Thornliebank': unclear who approaches what.
- `osm_clock`: «Ura» → «Javna ura». Heard as: Hour, time or clock: could be the start of a time announcement.
- `osm_ticket`: «Blagajna za vstopnice» → «Prodaja vstopnic in vozovnic». Heard as: Box office for admission tickets, as at a theatre.
- `osm_shelter`: «Zavetje» → «Zavetje pred dežjem». Heard as: Refuge, a haven (mostly abstract).
- `relative_degrees_direction`: «one: pri %1$s stopinjah | two: pri %1$s stopinjah | few: pri %1$s stopinjah | other: pri %1$s stopinjah» → «one: pod kotom %1$s stopinj | two: pod kotom %1$s stopinj | few: pod kotom %1$s stopinj | other: pod kotom %1$s stopinj». Heard as: 15 metres, at 140 degrees, like an oven temperature.
- `action_route_started`: «Zaganjam %1$s» → «Začenjam pot %1$s». Heard as: Launching 'To the library' (as with a program or engine).
