# Estonian (et) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | 2026-01-21 (Priit Jõerüüt, Weblate, ~30 lines, including «Helimajakas») |
| Register | **Mixed** «sina» / «teie». See ET-R1 |

Read with [`_common.md`](_common.md).

## Status of this file

Priit Jõerüüt added Estonian in Weblate (2025-11-08) and made a few edits,
including Beacon = «Helimajakas», which is `confirmed`. Everything else is
AI. The hints are «da»-infinitives («summutada helimajakas») that compose
correctly with «Topeltkoputa, et %1$s». There is no `et.lproj`, so the Siri
phrases stay in English. Questions: `docs/translation-questions/questions-et.md` (Q1…Q10).

## Glossary

| English | Estonian | Status | Note |
|---|---|---|---|
| Audio Beacon | helimajakas | `confirmed` | Priit Jõerüüt |
| Callout | häälteade | `unconfirmed` | |
| Marker | marker | `unconfirmed` | |
| Waypoint | teekonnapunkt | `unconfirmed` | |
| Intersection | ristmik | `unconfirmed` | |
| Sleep / Snooze | Unerežiim ; Uinak | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Üksikasjalik / Lihtsustatud / Põhiline / Hääletu | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Üksikasjalik / Tasakaalustatud / Vaikne / Hääletu |
| dead end | ummiktee | `unconfirmed` | See ET-G1 |

## Rules

### ET-R1 — Mixed register (`unconfirmed`)

«sina/sa/sinu» in errors, hints, the tutorial and the assistant help;
«teie/Olete» in the welcome, the iOS permission prompts and parts of the
help. Pick one and sweep. Estonian apps are commonly informal, but ask.

### ET-G1 — «kuni» reads as "up until" (`unconfirmed`)

`confect_name_to` «%1$s kuni %2$s» gives «Rada kuni ummiktee», a range
("path up to the dead end"), close to the C10 misreading. «%2$s viiv %1$s»
("path leading to…") may be better, but «viiv» then needs the name in the
illative. Ask.
**2026-12-29:** a dead end is now «%1$s, mis lõpeb tupikuga» (AI choice), and an ordinary word after
«kuni» takes the ending in code («Rada peronini», C18). «kuni» stays before names.

### ET-S1 — «Liigub põhja suunas» has no subject (`unconfirmed`)

The same as RU-S1. Traveling (in a vehicle) is third person without a
subject, while Heading «Kõnnib…» is also third person. «Sõidate põhja
suunas» / «Kõnnite…» would address the user.
**2026-12-29:** a blind reader heard somebody else moving, so they are now «Sõidad…» in a vehicle and
«Liigud…» on foot. The «sina» follows the spoken replies; ET-R1 is still open.

## Rejected

Nothing yet.

### ET-G2 — Road templates named the road type before the name (`fixed` in code, 2026-09-25)

11 templates wrote «Teel %1$s» / «Tänaval %1$s» ("on the road X"), a label that
avoids inflecting the name but reads backwards, and doubles the type for names
that carry one: «Teel Pärnu maantee», «Tänaval Metsa». They now write «{Teel
%1$s}» / «{Tänaval %1$s}», and `resolveGrammarMarkers()` (C18) produces «Pärnu
maanteel», «Kalda põigul», «Metsa tänaval». Estonian map data drops «tänav» from
street names, so a single capitalised word is treated as a «tänav» street.
Measured on the Tallinn extract: 93% of 5,765 names covered; the rest keep the
label. **New road templates must use the wrapped form.**

## Open questions

1. Register: «sina» or «teie»? The app currently mixes them. (ET-R1)
2. «Rada, mis lõpeb tupikuga», since 2026-12-29: natural? (ET-G1)
3. «Sõidad põhja suunas», since 2026-12-29: natural, or «Sõidate…»? (ET-S1)
4. Callout «häälteade»: natural?
5. Snooze «Uinak»: clear?
6. Street names are now inflected («Pärnu maanteel», «Metsa tänaval») instead of «Teel X». Right? Especially: is every single-word name a «tänav»? (ET-G2) Since 2026-12-07 the 24 «along %1$s» callouts use it too («Sõidad põhja suunas Pärnu maanteel», was «mööda %1$s»).
7. **The four detail levels** (Üksikasjalik / Lihtsustatud / Põhiline / Hääletu), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Clock-face directions: «kella kolme suunas» since 2026-12-29 (was «kell 3», heard as a time). Right? (all-language review 2026-09-30, C20)
9. Marker «marker»: also a felt-tip pen. «tähis»? (heard on the test farm 2027-01-02)
10. Anything else.

## Provenance

**2025-11-08 → 2026-01-21 — Priit Jõerüüt** (Weblate). **2026 — AI passes.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_field_hockey` → «Rohuhoki», `osm_dock` → «Dokk». Uploaded live.

**2026-09-29 — Stale beacon FAQ fixed (C16).** `faq_how_to_use_beacon_answer` had been translated from an older English. Three passages were replaced to match the current source:
- the sailboat-tacking sentence, now "you may still need to make navigation choices along the way to work around obstacles";
- "turn the phone slowly", now "slowly turn in a circle";
- "the lighthouse metaphor … has natural implications", now "This design has a few natural results".

The extra *…* pair around the "tacks" word went with the sentence. The rest of the text was left unchanged. The new wording is `unconfirmed`. Found by a cross-language check after the bg/hr reviews. Uploaded and verified live.

**2026-09-29 — European batch review.** 9 hints were imperatives or 3sg («lisa», «muuda», «Kuva», «muudab», «ahenda», «laienda») → da-infinitives. `help_text_destination_beacons_how_3` «Vaigista helimajakas» → «Summuta helimajakas», the label. 10 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 38 flagged, 21 applied in `f15461772`. Findings: `translations/review/2026-09-30-all-languages/et-findings.json`.
Most serious fixed:
- `directions_cardinal_north_west`: «Loe» is the imperative 'read!', not a compass point;
- `faq_controlling_what_you_hear_answer`: The gesture is a two-finger DOUBLE tap;
- `ui_action_button_my_location_acc_hint`: «kuulata oma praegust asukohta» means 'to listen to your current location';

**2026-10-01 — home-button names.** Nearby Markers button «Lähedal\nmarkerid» → «Lähedal asuvad\nmarkerid» (C27).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «raudtee» / «trammitee», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-07 — full review (1697 units), no speaker involved.** 54 fixes in `109f0ec7d`: 24 «along %1$s» callouts → «{teel %1$s}» (ET-G2 marker; «mööda» needed the partitive); junction callouts «ristmiku %1$s» before «juures»; «Nimetud teed» (= named) → «Nimeta teed»; the "since" train callout regained «{Teel %1$s}»; import progress «Imporditud %1$s, kokku %2$s» (no read-aloud slash); iOS menu and app names back to English (iOS has no Estonian); full-screen map buttons are labels; place names: hamlet «Väike küla» (alevik is bigger than küla), rock «Rahn», hut «Onn», aerodrome «Aerodroom», rowing «Sõudmine», cliff diving «Kaljuhüpped», animal boarding «Loomahotell», drinking water «Joogikraan», «Ragbi», «Kurling», «Verstapost». No confident fix: `osm_fire_flapper` «Tulelöök», `osm_rigger` «Rigger».

**2026-12-28 — `osm_track` stays «Rada» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Põllutee» was tried the same day and undone: Dave wants this word replaced only where it is misleading. It is the same word as Path, which is accepted.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 30 flagged, 28 applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_transit_stop_with_landmark` «(%2$s jaoks)» said the stop is for the use of the shop → «%1$s, %2$s lähedal».
- `route_waypoint_progress` had a slash that is read aloud → «teekonnapunkt %2$s, kokku %3$s».
- `osm_services` was a car repair station → «Teeäärne teenindusala»; `osm_sally_port` was an exit → «Turvavärav»; `osm_kissing_gate` was word for word → «Jalgvärav»; `osm_tax` can be the tax authority → «Maksunõustamisbüroo»; `osm_pylon` → «Elektrimast».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.
- `settings_voice_command_listening_prompt_description` did not say what is announced → «Ütleb enne kõnetuvastuse algust, et rakendus kuulab.»

Words made consistent: «häälkäsklus»/«käsklus» (not «häälkäsk»/«käsk»), «avakuva» (not «avaleht»), «Wi-Fi». Also changed: `menu_manage_locale` «Keel ja piirkond», `universal_links_marker_share_message` (stray space), `osm_beauty` «Ilusalong», `osm_surveillance` «Valvesüsteem», `osm_water` «Veekogu», `osm_block`, `osm_religion`, `osm_sport`, `osm_rc_car`, `osm_climbing_adventure` «Seikluspark», `osm_multi`, `osm_pavillion`, and athletics and paragliding names that differed for the same English.

Left for a speaker: `osm_chemist` is «Apteek», the same as the pharmacy; is there a word for a shop without prescriptions? `osm_fire_flapper` «Tulelöök» names no tool: «Tuleluud»?

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Ligipääsupunkt» → «Hädaabi asukohatähis»
- `osm_sun_protection` «Päikesekaitsevahendite pood» → «Markiiside ja ruloode valmistaja»
- `osm_coffee` «Kohvik» → «Kohvipood»
- `osm_diving` «Sukeldumine» → «Vettehüpped»
- `osm_fireplace` «Kamin» → «Kaminapood»
- `osm_chemist` «Apteek» → «Drogerii»
- `osm_rigger` «Rigger» → «Taglasemeister»
- `osm_food` «Toidukoht» → «Toidupood»
- `osm_insulation` «Soojustus» → «Soojustusettevõte»
- `osm_airfield` «Lennuväli» → «Sõjaväelennuväli»
- `osm_transit` «Ühistranspordimarsruut» → «Trammi- või metrooliin»
- `osm_navigationaid` «Navigatsioonimärk» → «Lennunavigatsiooniseade»
- `osm_training_area` «Väljaõppeala» → «Sõjaväe harjutusväli»
- `osm_signal` «Signaal» → «Raudteesignaal»
- `osm_energy` «Energiaettevõte» → «Energiaseadmete pood»
- `osm_beach_resort` «Rannakuurort» → «Supelrand»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_fire_flapper` «Tulelöök» → «Tulekustutusluud». «Tulelöök» ('fire strike') names no tool and is not understandable; this is a broom-like beater for grass fires.
- `osm_amusement_arcade` «Mänguautomaadisaal» → «Videomängusaal». «Mänguautomaadid» is the usual word for slot machines, so this sounds like the gambling hall the comment rules out.
- `osm_vacant` «Tühi kinnistu» → «Tühi äripind». «Kinnistu» is a registered plot of land, so this sounds like an empty plot rather than an empty shop.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Valvesüsteem» → «Valvekaamera»
- `osm_handicraft` «Käsitööpood» → «Käsitöökoda»
- `osm_range` «Lasketiir» → «Sõjaväe lasketiir»
- `osm_apartment` «Korter» → «Külaliskorter»
- `osm_chalet` «Suvemaja» → «Puhkemaja»
- `osm_covered_pavilion` «Kaetud paviljon» → «Varikatus»
- `osm_multi` «Mitmeotstarbeline väljak» → «Mitme spordiala väljak»
- `osm_turntable` «Pöördlaud» → «Raudtee pöördesild»
- `osm_forestry` «Metsandus» → «Metskond»
- `osm_educational_institution` «Haridusasutus» → «Haridusasutuse kontor»
- `osm_free_flying` «Vabalend» → «Paraplaaniala»
- `osm_terminal` «Terminal» → «Lennujaama terminal»
- `osm_games` «Mängupood» → «Lauamängupood»
- `osm_jeweller` «Juveelipood» → «Kullassepatöökoda»
- `osm_retail` «Kauplus» → «Kaubandushoone»
- `osm_music` «Muusikapood» → «Plaadipood»
- `osm_beacon` «Majakas» → «Tulepaak»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire'i värav» → «Traatvärav».
- `osm_swing_gate` «Hingedega värav» → «Pööratav tõkkepuu».
- `directions_name_is_currently_street_address` «%1$s on praegu %2$s. Aadress on %3$s.» → «%1$s, kaugus praegu %2$s. Aadress on %3$s.». «X on praegu 700 meetrit» says the place is 700 metres, not that it is that far away; a distance label also works with the direction added.
- `directions_name_is_currently` «%1$s on praegu %2$s.» → «%1$s, kaugus praegu %2$s.». «X on praegu 700 meetrit» says the place is 700 metres, not that it is that far away; keep it the same as the version with an address.
- `confect_name_to_via` «%1$s kuni %2$s (%3$s kaudu)» → «%1$s kuni %2$s, vahepeal %3$s». Wrong case, not gender: «kaudu» needs the genitive but the word is filled in unchanged («Trepp kaudu», «Sild kaudu»); «vahepeal» takes the plain form.
- `confect_name_via` «%1$s %2$s kaudu» → «%1$s, vahepeal %2$s». Wrong case, not gender: «kaudu» needs the genitive but the word is filled in unchanged («Rada Sild kaudu»); «vahepeal» takes the plain form.
- `confect_name_to_dead_end_via` «%1$s kuni ummiktee (%2$s kaudu)» → «%1$s kuni ummiktee, vahepeal %2$s». Wrong case, not gender: «kaudu» needs the genitive but the word is filled in unchanged; «vahepeal» takes the plain form.
- `confect_name_to_locked_gate_via` «%1$s lukustatud väravani (%2$s kaudu)» → «%1$s lukustatud väravani, vahepeal %2$s». Wrong case, not gender: «kaudu» needs the genitive but the word is filled in unchanged; «vahepeal» takes the plain form.
- `confect_name_to_no_access_gate_via` «%1$s läbipääsukeeluga väravani (%2$s kaudu)» → «%1$s läbipääsukeeluga väravani, vahepeal %2$s». Wrong case, not gender: «kaudu» needs the genitive but the word is filled in unchanged; «vahepeal» takes the plain form.
- `osm_stile` «Ronimisaste» → «Taratrepp». «Ronimisaste» sounds like a climbing grade; iD has «taratrepp», steps over a fence.
- `osm_log` «Palk» → «Palktõke». «Palk» alone is also the everyday word for wages, and does not say that the path is blocked; compare «Kett-tõke».

**2026-12-29 — "to" and "via" made exact (Dave's point, C10), no speaker involved.** «vahepeal» can also mean "meanwhile"; «teepeal» is "on the way". All `unconfirmed`.
- `confect_name_to_via` «%1$s kuni %2$s, vahepeal %3$s» → «%1$s kuni %2$s, teepeal %3$s»
- `confect_name_via` «%1$s, vahepeal %2$s» → «%1$s, teepeal %2$s»
- `confect_name_to_dead_end_via` «%1$s kuni ummiktee, vahepeal %2$s» → «%1$s kuni ummiktee, teepeal %2$s»
- `confect_name_to_locked_gate_via` «%1$s lukustatud väravani, vahepeal %2$s» → «%1$s lukustatud väravani, teepeal %2$s»
- `confect_name_to_no_access_gate_via` «%1$s läbipääsukeeluga väravani, vahepeal %2$s» → «%1$s läbipääsukeeluga väravani, teepeal %2$s»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_9pin` «Kägel» → «Keegel»
- `osm_works` «Tööstusettevõte» → «Tehas»
- `osm_stand_builder` «Stendiehitaja» → «Messistendide ehitaja»
- `osm_public` «Avalik rajatis» → «Avalik hoone»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Tuumaplahvatuse koht» → «Tuumakatsetuse koht»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_pitch_cycling` «Jalgrattarada» → «Jalgrattaspordi rada»
- `osm_bus_guideway` «Bussijuhttee» → «Juhtrööpaga bussitee»
- `osm_glaziery` «Klaasipood» → «Klaasitöökoda»
- `osm_ice_stock` «Jääkurling» → «Jääkeegel»
- `osm_bowls` «Bowls» → «Murukeegel»
- `osm_adult_gaming_centre` «Mängusaal» → «Hasartmängusaal»
- `osm_upholsterer` «Tapetseerimistöökoda» → «Polsterdustöökoda»
- `osm_doors` «Usteopood» → «Uksepood»
- `osm_bunker_silo` «Punkersiilo» → «Silohoidla»
- `osm_ridge` «Hari» → «Mäehari»
- `osm_town` «Alev» → «Väikelinn»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_heading_n` (and 31 like it): «Kõnnib põhja suunas» → «Liigud põhja suunas». Heard as: he, she or it is walking (or moving) north: somebody else, not me.
- `directions_ahead_road` (and 8 like it): «Otse %1$s» → «Otse ees %1$s». Heard as: go straight along Main Street.
- `intersection_approaching_intersection_distance` (and 4 like it): «Ristmik %1$s kaugusel» → «Ristmikuni on %1$s». Heard as: a junction 10 metres away, with a wrong case ending.
- `confect_name_to_dead_end` (and 1 like it): «%1$s kuni ummiktee» → «%1$s, mis lõpeb tupikuga». Heard as: a road that goes as far as some other, dead-end street.
- `directions_entering_tunnel_named` (and 1 like it): «Sisenemine kohta %1$s» → «Sisened tunnelisse %1$s». Heard as: entering, about Clyde Tunnel.
- `stationary_on_way`: «Ei liigu {teel %1$s}» → «Seisad paigal {teel %1$s}». Heard as: someone or something is not moving on, or not travelling along, Main Street.
- `directions_transit_stop_street_locality_bound` (and 1 like it): «%1$s, %2$s %3$s» → «%1$s, %2$s, %3$s». Heard as: a bus stop towards a place called Milngavie Põhja (Milngavie North).
- `relative_clock_direction` (and 12 like it): «kell %1$s» → «kella %1$s suunas». Heard as: at five o'clock, possibly a time of day (for a post box, a collection time).

`street_description_*` and `directions_*` with an unnamed way: the way now takes the ending («Rajal, mis ühendab…»), not a label in front («Tänaval Rada…»). The case after «pärast», «enne», «vahel» and «lähedal» is still the nominative.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_on_road_and_settlement` (and 1 like it): «{Teel %1$s} ja %2$s lähedal» → «{Teel %1$s}, %2$s lähedal». Heard as: a road joining the car park, Station Road and Orchardhill.
- `street_description_since`: «{Tänaval %1$s}, %2$s alates %3$s» → «{Tänaval %1$s}, %2$s tagasi oli %3$s». Heard as: 630 metres starting from Cumbernauld Community Park.
- `directions_crossing_waterway` (and 3 like it): «Läheb %1$s pealt üle» → «Liigud %1$s pealt üle». Heard as: it (the path, the bridge or someone) goes over Allander Water.
- `street_description_intersection`: «Ristmiku %1$s lähedal» → «Ristmiku lähedal: %1$s». Heard as: of the junction Main Street, near Station Road.
- `intersection_approaching_intersection` (and 2 like it): «Lähenemine ristmikule» → «Lähened ristmikule». Heard as: "Entry into a tunnel", like a sign or a heading.
- `osm_clock`: «Kell» → «Avalik kell». Heard as: clock, bell, or the start of a time announcement.

**2027-01-02 — heard on the test farm's phones, no speaker involved.** The five `_via` strings say «teel on %2$s» ("on the way there is …"): «teepeal» is not a word, and «tee peal» means on top of the road. The filled-in word stays in the nominative. `estonianDescription` in `GrammarMarkers.kt` matches the new wording. AI, `unconfirmed`.
