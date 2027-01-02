# Hausa (ha) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Plural/respectful «Kun…» («Kun shirya!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Hausa.** It has been AI-only since
2026-08-21. This sweep can check structure and consistency but not
idiomaticity, because Hausa is the language here where machine translation
is least reliable. **Treat every term as a guess until a speaker has seen
it.** The template «Danna sau biyu don %1$s» composes with the hints. There
is no `ha.lproj`, so the Siri phrases stay in English. Questions:
`docs/translation-questions/questions-ha.md` (Q1…Q10).

## Glossary

| English | Hausa | Status | Note |
|---|---|---|---|
| Callout | sanarwa | `unconfirmed` | |
| Audio Beacon | Siginar Sauti | `unconfirmed` | |
| Marker | alamomi | `unconfirmed` | |
| Waypoint | matsayi | `unconfirmed` | Means "position/status", so it may not convey a route stop. See Q2 |
| Landmarks | shahararrun wurare | `unconfirmed` | "Famous places" |
| Intersection | mahaɗar hanya | `unconfirmed` | |
| Sleep / Snooze | Barci ; Hutawa | `unconfirmed` | |
| dead end | titin da babu fita | `unconfirmed` | |

## Rules

### HA-S1 — «ta juya hagu» (`unconfirmed`)

`directions_name_goes_left` «%1$s, ta juya hagu» ("…, it turned/turns left").
Check that it reads as a description, not an instruction (C11).

**2027-01-02:** three blind readers of the test farm's speech heard «ta juya hagu» as "the road
has turned left", a bend in it. Changed to «ta nufi hagu» / «ta nufi dama» ("heads left"), and
`directions_name_continues_ahead` to «tana ci gaba kai tsaye». Still AI and `unconfirmed`; the
question to a speaker stands, now about «ta nufi hagu».

## Rejected

Nothing yet.

## Open questions

1. Is the Hausa generally understandable, or does it read as machine translation?
2. Waypoint «matsayi»: does it mean a stop on a route?
3. Callout «sanarwa» and Beacon «Siginar Sauti»: natural?
4. «Titin X, ta nufi hagu»: a description, or an instruction? (HA-S1)
5. Register: respectful plural «ku» or singular «ka»? The app mixes them («Kun shirya!» vs «Yanzu kana iya jin…»).
6. The four home-screen buttons have three names each (label «Matsayi Na» / help «Inda Nake» / directions «Wurina», and so on); which? Also Snooze «Hutawa» (UI) vs «Jinkirtawa» (FAQ).
7. **The four detail levels** (Cikakke / Sauƙaƙe / Muhimmi / Shiru), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. `faq_how_to_use_beacon_answer`: the higher-pitched *ring* is «*ƙara* mai ƙarar sauti» (a loud noise; «ƙara» also means add). How to say a thin, high sound? (all-language review 2026-09-30)
9. `osm_bus_stop` «Tashar Bas»: heard as a bus station or motor park, not a roadside stop. «Wurin Tsayawar Bas»? (heard on the test farm 2027-01-02)
10. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.** **2026-09-24 — corpus sweep.**
Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 25 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_parking_space` → «Gurbin Ajiye Mota», `osm_clinic` → «Karamin Asibiti» (each had been a copy of a sibling). Uploaded live.

**2026-09-29 — full review.** 56 fixes, all consistency, wording `unconfirmed` like everything in Hausa. Beacon «alamar sauti» (27 strings; «alama» is the Marker word) → «siginar sauti», the UI term; plural «alamomin sauti» avoided with «nau'o'in siginar sauti». Route «hanya/hanyoyi» (road/way) → «tafarki/tafarkuna» in menus, voice commands and the routes help (15). English "beacon" («beacon na murya») left in 4 strings → «siginar sauti». Help button names now match the labels («Tsayar da Tafarki», «Kashe/Kunna Siginar Sauti», «Wurin da Kake Yanzu», «Wurare na Kusa», «An Gama»). `faq_tip_beacon_quiet` «zai yi shiru» → «zai ragu». Two hints lower-cased. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live. **Held:** the four home-button names (Q6); Waypoint «matsayi»/«tasha» (Q2); Snooze «Hutawa»/«Jinkirtawa» (Q6).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 68 flagged, 59 applied in `7596de275`. Findings: `translations/review/2026-09-30-all-languages/ha-findings.json`.
Most serious fixed:
- `help_text_markers_content_3`: «sanarwar sararin samaniya» says 'outer-space/sky callout' for 'spatial callout' (sararin samaniya = sky, outer space).
- `faq_holding_phone_flat_answer`: The beacon gets quieter, but «za ku lura ta yi shiru» says it goes silent (the same error was fixed in faq_tip_beacon_quiet on 2026-09-29, «zai yi shiru» → «zai ragu»).
- `faq_road_names_answer`: 'spatial audio' rendered «sautin sararin samaniya» (outer space;
Held for a person: `faq_how_to_use_beacon_answer` (reviewer: NEEDS A HUMAN).

**2026-10-01 — home-button names.** Home buttons and help unified on the Siri names: «Wurina», «Kewaye da Ni», «Gaba da Ni», «Alamomi na Kusa». The buttons, tour and help had used three different sets (C27).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «layin dogo» / «layin tram», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved.** 48 fixes in `519d68cce`, all `unconfirmed` like the rest of Hausa: hooked letters (huɗu, ƴan, Ƙanƙara, buƙatar); iOS Settings app named «Settings» (iOS has no Hausa; was «Saituna»); «wata manhaja» for "app"; «rumbun bayanai» (database); route previous/next use «siginar sauti» (bare «sigina» is the Signal style); `confect_name_joins` «%1$s tsakanin %2$s da %3$s» (was masculine «wanda ya haɗu da»); before/after callouts «daf da» / «jim kaɗan bayan» (were «… kai tsaye», the "automatically" word); negation «ba ya … ba»; entrances «%2$s ta %1$s» (genitive link; least certain); place names with the wrong sense (free flight, garden centre, sawmill, cliff, bay, garages, siren, stable, distillery, crossing, turnstile), English words (Hostel, Mosaic), and fountain/pool/motel/geyser/ferry/silo/rowing/energy split from the types they shared a word with.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 56 flagged, 52 applied, plus 4 consistency fixes found on the same read. All word choices are AI, `unconfirmed`. Most serious:
- `osm_track` «Hanyar Tsere» → «Hanya Marar Kwalta». The app speaks it for unnamed farm and forest tracks (`highway=track`), and the old word was a racing or running track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day.
- `battery_optimization_title` said "the benefit of a battery on a wall"; now «Amfani da Batir a Bayan Fage».
- The four `directions_entering_tunnel*` callouts sounded like orders, and «rami» alone is a hole: now «Ana shiga ramin ƙarƙashin ƙasa» / «Ana shiga %1$s», with `osm_tunnel` to match.
- `home_screen_title` said "the house of Soundscape"; now «Babban Allon Soundscape», and `tour_welcome` says «babban allo» like the help.
- `directions_transit_stop_with_landmark` «don» ("for the purpose of") → «kusa da».

Words made consistent: Soundscape is masculine («yana», «zai»), including the iOS permission texts; «siga» and «fitowa» are feminine («tsohuwar sigar … taka», «Sabuwar Fitowa»); "battery" is «batir» (not «baturi»); service roads «hanyoyin sabis»; the iOS app is «Settings» in `help_config_voices_content_ios` too; hooked letters («buƙata», «Ƙanƙara», «Ɗakin Kuɓuta», «Ƙofofi», «Karɓar»). "Streets" is «Tituna» (not «Titina») in the `callouts_streets_and_junctions` label, `callouts_verbosity_description` and `help_text_automatic_callouts_when_3`, which quotes the label, so change them together. "In the background" is «a bayan fage» in `ios_permission_location_always` too (was «a baya», "behind"). Tour steps «Maɓalli na gaba» (not «Maɓallin na»). Place names: `osm_toll_booth` (was "tax office"), `osm_fort` «Kagara», `osm_watering_place` (for animals), `osm_fashion`, `osm_tax` (an adviser, not the authority), and bus station and stadium split from bus stop and pitch.

Left for a speaker:
- `menu_route_next_waypoint` / `menu_route_previous_waypoint` say «Tasha», everything else «Matsayi» (Q2).
- `directions_name_goes_left` «ta juya hagu» (HA-S1): the first-run example's «ya nufi hagu» ("heads left") is a candidate.
- `route_detail_action_start_route_reverse` and the three strings like it: «a baya» may be heard as "behind" or "earlier", not "in reverse".
- `voice_cmd_speech_recognition_error_language_not_supported`: the closing «ba» was added on 2026-12-08, but the continuous «ba ya…» normally takes none.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_terminal` «Tasha» → «Tashar Filin Jirgin Sama»
- `osm_substation` «Tashar Wutar Lantarki» → «Tashar Rarraba Wutar Lantarki»
- `osm_running` «Filin Gudu» → «Hanyar Gudu»
- `settings_search_auto` «Ta Kansa» → «Atomatik»
- `osm_pitch_swimming` «Yankin Iyo» → «Wurin Iyo»
- `osm_tag_ferry_terminal` «Tashar Jirgin Ruwa» → «Tashar Jirgin Ruwan Fasinja»
- `osm_tag_ferry_terminal_named` «Tashar Jirgin Ruwa ta %1$s» → «Tashar Jirgin Ruwan Fasinja ta %1$s»
- `osm_swimming` «Wurin Ninkaya» → «Tafkin Iyo»
- `osm_motocross` «Filin Tseren Babura» → «Hanyar Motocross»
- `osm_beachvolleyball` «Filin Wasan Ƙwallon Raga a Bakin Teku» → «Filin Ƙwallon Raga na Bakin Teku»
- `osm_athletics` «Filin Wasannin Guje-guje» → «Hanyar Wasannin Guje-guje»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Wurin Shiga» → «Alamar Wurin Kiran Agaji»
- `osm_sun_protection` «Kantin Kayan Kariya daga Rana» → «Kantin Rumfunan Kare Rana»
- `osm_diving` «Nutsewa» → «Tsalle Cikin Ruwa»
- `osm_fireplace` «Murhu» → «Kantin Murhu»
- `osm_craft` «Kantin Sana'ar Hannu» → «Kantin Kayan Yin Sana'ar Hannu»
- `osm_chemist` «Shagon Magani» → «Shagon Kayan Tsafta»
- `osm_rigger` «Mai Shirya Kayan Ɗagawa» → «Mai Gyaran Igiyoyin Jirgin Ruwa»
- `osm_rc_car` «Motar Sarrafawa daga Nesa» → «Filin Tseren Motocin Rimot»
- `osm_beauty` «Shagon Kayan Kwalliya» → «Salon Kwalliya»
- `osm_food` «Wurin Sayar da Abinci» → «Kantin Kayan Abinci»
- `osm_insulation` «Kayan Hana Zafi da Sanyi» → «Mai Sanya Kayan Hana Zafi da Sanyi»
- `osm_airfield` «Filin Jirgin Sama Ƙarami» → «Filin Jirgin Saman Soja»
- `osm_transit` «Hanyar Sufuri» → «Layin Dogo na Cikin Gari»
- `osm_navigationaid` «Na'urar Taimakon Kewayawa» → «Na'urar Jagorar Jiragen Sama»
- `osm_training_area` «Wurin Horo» → «Filin Horon Soja»
- `osm_signal` «Sigina» → «Siginar Jirgin Ƙasa»
- `osm_energy` «Kamfanin Makamashi» → «Shagon Kayan Makamashi»
- `osm_beach_resort` «Otal a Bakin Teku» → «Bakin Tekun Wanka»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `stationary_on_way` «Ba a motsi a kan %1$s» → «Kuna tsaye a kan %1$s». Impersonal 'there is no movement on X' sounds like stopped traffic; the comment says it is the user who is standing still.
- `osm_kiln` «Tanda» → «Tandar Gasa Tubali». 'Tanda' alone is a cooking oven, which the comment rules out.
- `osm_traffic_cones` «Kwanon Tsaro na Hanya» → «Mazugan Tsaron Hanya». 'Kwano' is a bowl or sheet metal, not a cone.
- `osm_pastry` «Kantin Gurasa» → «Kantin Kek». 'Gurasa' is bread, which the comment assigns to the bakery; this shop sells cakes and pastries.
- `osm_garage` «Garaji» → «Garejin Ajiye Mota». Bare 'garaji' in Hausa is usually a repair workshop or motor park, and the comment rules out a repair workshop.
- `osm_apartment` «Ɗakin Zama» → «Gidan Haya na Masu Hutu». 'Ɗakin zama' is a living room, not a holiday flat.
- `osm_forestry` «Gandun Daji» → «Ofishin Gandun Daji». Names the forest reserve itself, which the comment rules out; it is a forestry office.
- `osm_floorer` «Mai Shimfiɗa Bene» → «Mai Yin Daɓe». 'Bene' is an upper storey or multi-storey building, not a floor surface ('daɓe').
- `osm_climbing_adventure` «Hawan Dutse Mai Kasada» → «Wurin Wasan Hawan Igiya». Says 'risky rock climbing'; it is an adventure park with rope walks between trees or poles.
- `osm_music` «Shagon Kayan Kiɗa» → «Shagon Faifan Waƙa». Same as the musical instrument shop; the comment says this one sells recorded music.
- `osm_outdoor` «Shagon Kayan Waje» → «Shagon Kayan Yawon Daji». 'Kayan waje' is commonly understood as foreign or imported goods, not outdoor equipment.
- `osm_kent_carriage_gap` «Ramin Ƙetarewa na Kent» → «Sandunan Hana Motoci na Kent». 'Rami' is a hole or pit, so it warns of a hole in the path; it is a row of posts that stops cars.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Sa Ido» → «Kyamarar Tsaro»
- `osm_handicraft` «Kantin Sana'ar Hannu» → «Wurin Sana'ar Hannu»
- `osm_range` «Filin Harbi» → «Filin Harbin Soja»
- `osm_chalet` «Gidan Katako na Hutu» → «Gidan Hutu»
- `osm_multi` «Amfani Iri-iri» → «Wurin Wasanni Iri-iri»
- `osm_turntable` «Faifan Juyawa» → «Dandamalin Juya Jirgin Ƙasa»
- `osm_educational_institution` «Cibiyar Ilimi» → «Ofishin Cibiyar Ilimi»
- `osm_free_flying` «Wurin Shawagi a Sama» → «Wurin Paragliding»
- `osm_vacant` «Gini Wofi» → «Shagon da Ba Kowa»
- `osm_games` «Shagon Wasanni» → «Shagon Wasannin Allo da Kati»
- `osm_jeweller` «Shagon Kayan Ado» → «Wurin Ƙera Kayan Ado»
- `osm_retail` «Kantin Sayar da Kayayyaki» → «Ginin Shaguna»
- `osm_beacon` «Alamar Sigina» → «Alamar Jiragen Ruwa»
- `osm_art` «Shagon Fasaha» → «Shagon Zane-zane»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Ƙofar Hampshire» → «Ƙofar Shingen Waya».
- `osm_swing_gate` «Ƙofa Mai Juyawa» → «Ƙofar Sanda Mai Juyawa».
- `osm_sally_port` «Ƙofar Ɓoye» → «Ƙofar Tsaro». Says 'hidden door'; it is a secure, controlled entrance.
- `osm_cattle_grid` «Shingen Shanu» → «Ragar Ƙarfe ta Hana Shanu». Says 'cattle fence'; the listener isn't told of a grid of bars in the road surface.
- `directions_name_is_currently_street_address` «%1$s yana %2$s a yanzu. Adireshin titi shi ne %3$s.» → «%1$s yana a nisan %2$s a yanzu. Adireshin titi shi ne %3$s.». 'X is 700 metres' has no word for distance, so it can be heard as a size; the comment asks for 'away' or 'distance'.
- `directions_name_is_currently` «%1$s yana %2$s a yanzu.» → «%1$s yana a nisan %2$s a yanzu.». Same fault as directions_name_is_currently_street_address: no word for distance.
- `osm_log` «Katakon Itace» → «Gungumen Itace». 'Katako' is a sawn plank; the obstacle is a tree trunk ('gungume').
- `menu_manage_locale` «Yanki» → «Harshe da Yanki». Only says 'area'; the settings group also covers language, which is what the user will look for.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_paddle_tennis` «Tanis na Paddle» → «Wasan Padel»
- `osm_public` «Wurin Jama'a» → «Ginin Jama'a»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Wurin Fashewar Nukiliya» → «Wurin Gwajin Nukiliya»
- `osm_apartments` «Gidajen Haya» → «Ginin Rukunin Gidaje»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_water_fountain` «Marmaron Ruwa» → «Famfon Ruwan Sha»
- `osm_pitch_skateboard` «Filin Wasan Sketi» → «Filin Wasan Skateboard»
- `osm_skateboard` «Wasan Sketi» → «Wasan Skateboard»
- `osm_path` «Ƙaramar Hanya» → «Hanyar Ƙafa»
- `osm_raceway` «Filin Tsere» → «Hanyar Tseren Motoci»
- `osm_roundabout` «Zagaye» → «Shataletale»
- `osm_survey_point` «Wurin Aunawa» → «Alamar Masu Auna Ƙasa»
- `osm_mast` «Ginshiƙin Eriya» → «Dogon Ginshiƙi»
- `osm_transformer_tower` «Hasumiyar Wutar Lantarki» → «Ginin Taransfoma»
- `osm_gallows` «Wurin Rataya» → «Wurin Kisa ta Hanyar Rataya»
- `osm_monitoring_station` «Tashar Sa Ido» → «Tashar Auna Muhalli»
- `osm_public_bookcase` «Shiryayyen Littattafai na Jama'a» → «Kabad ɗin Littattafai na Jama'a»
- `osm_garages` «Wuraren Ajiye Motoci» → «Garejojin Ajiye Motoci»
- `osm_camp_site` «Sansani» → «Wurin Kafa Tanti»
- `osm_safety_training` «Horar da Tsaro» → «Wurin Horon Kariya daga Haɗari»
- `osm_casino` «Wurin Caca» → «Gidan Caca»
- `osm_antiques` «Kantin Kayayyakin Gargajiya» → «Kantin Tsofaffin Kayan Tarihi»
- `osm_architect` «Ofishin Gine-gine» → «Ofishin Mai Zanen Gine-gine»
- `osm_detached` «Gida Daban» → «Gidan da Ke Shi Kaɗai»
- `osm_bunker` «Mafaka» → «Mafakar Soja»
- `osm_pet_grooming` «Wurin Kula da Dabbobin Gida» → «Wurin Gyaran Gashin Dabbobin Gida»
- `osm_kitchen` «Shagon Kayan Girki» → «Shagon Kabad ɗin Kicin»
- `osm_parquet_layer` «Mai Shimfiɗa Katakon Bene» → «Mai Shimfiɗa Daɓen Katako»
- `osm_dormitory` «Ɗakin Kwana na Ɗalibai» → «Gidan Kwanan Ɗalibai»
- `osm_bathroom_furnishing` «Shagon Kayan Wanka» → «Shagon Kayan Banɗaki»
- `osm_arts_centre` «Cibiyar Fasaha» → «Cibiyar Zane-zane da Wasan Kwaikwayo»
- `osm_gallery` «Zauren Nunin Fasaha» → «Zauren Nunin Zane-zane»
- `osm_organic` «Shagon Kayan Halitta» → «Shagon Abinci Marar Sinadari»
- `osm_kiosk` «Kanti Ƙarami» → «Rumfar Sayar da Kaya»
- `osm_planetarium` «Cibiyar Nazarin Sararin Samaniya» → «Gidan Nunin Taurari»
- `osm_services` «Wurin Hidima» → «Wurin Hutawa a Bakin Babbar Hanya»
- `osm_windmill` «Injin Iska» → «Injin Niƙa na Iska»
- `osm_watermill` «Injin Ruwa» → «Injin Niƙa na Ruwa»
- `osm_checkpoint` «Wurin Bincike» → «Shingen Bincike»
- `osm_car_sharing` «Rabon Mota» → «Wurin Motocin da Ake Amfani da Su Tare»
- `osm_boat_sharing` «Rabon Jirgin Ruwa» → «Wurin Jiragen Ruwan da Ake Amfani da Su Tare»
- `osm_water_point` «Wurin Ruwa» → «Wurin Ɗibar Ruwa»
- `osm_platform` «Dandali» → «Dandamalin Fasinjoji»
- `osm_health_food` «Abincin Lafiya» → «Shagon Abincin Lafiya»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_heading_n` (and 23 like it): «Ana nufin arewa» → «Ana nufar arewa». Heard as: North is meant / it means north.
- `confect_name_to_via` (and 4 like it): «%1$s zuwa %2$s ta %3$s» → «%1$s da ke bi ta %3$s zuwa %2$s». Heard as: A path to a gate where entering by the stairs is forbidden; a path to Main Street of the Stairs.
- `street_description_relative_before` (and 1 like it): «A kan %1$s daf da %2$s» → «A kan %1$s kaɗan kafin a kai %2$s». Heard as: Before: right beside the bridge. After: a short while later, in time.
- `distance_format_meters` (and 4 like it): «one: %1$s mita | other: %1$s mita» → «one: mita %1$s | other: mita %1$s». Heard as: Understood as the distance, but in English word order.
- `directions_approaching_name` (and 1 like it): «Ana kusanto %1$s» → «Ana kusantar %1$s». Heard as: Thornliebank is coming nearer to here.
- `callouts_audio_beacon_distance`: «Siginar sauti tana nisan %1$s a yanzu» → «Siginar sauti tana a nisan %1$s a yanzu». Heard as: The sound signal is 1.2 km distance now (a word missing).

For a speaker: waypoint «matsayi» was heard as "rank" («matsayi na farko», "in first place"). It is used throughout the app, so change it everywhere or not at all.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `relative_clock_direction`: «a ƙarfe %1$s» → «a alkiblar ƙarfe %1$s». Heard as: At five o'clock, the time of day.
- `directions_along_facing_n` (and 7 like it): «Ana fuskantar arewa ta %1$s» → «Ana fuskantar arewa a kan %1$s». Heard as: Facing the north of Main Street, or facing north via Main Street.
- `directions_away_from_settlement`: «nesa da %1$s, %2$s a bayanka» → «ana barin %1$s, %2$s a bayanku». Heard as: Travelling north-east by the M80 far from Cumbernauld, 1.3 km behind you (to a man).
- `confect_name_to_dead_end`: «%1$s zuwa titin da babu fita» → «%1$s marar fita». Heard as: A road that leads to some other street, which has no way out.
- `street_description_since` (and 1 like it): «A kan %1$s, %2$s tun daga %3$s» → «A kan %1$s, %2$s bayan an wuce %3$s». Heard as: 630 metres all the way from / ever since the park.
- `directions_towards_settlement`: «zuwa %1$s, mai nisan %2$s» → «a alkiblar %1$s, mai nisan %2$s». Heard as: Travelling north-east by the M80 to Cumbernauld, as if that were the destination.
- `directions_ahead_road`: «Gaba %1$s» → «A gaba, %1$s». Heard as: Front Haymarket.
- `action_no_route_active`: «Babu tafarkin da ake gudanarwa» → «Babu tafarkin da ake bi yanzu». Heard as: No route is being administered.
- `action_item_not_found`: «Ba a ajiye wannan a Soundscape kuma» → «Yanzu wannan ba ya cikin abubuwan da aka ajiye a Soundscape». Heard as: This is not saved in Soundscape also / again.
- `osm_restroom`: «Bandaki» → «Banɗaki». Heard as: A toilet (misspelt).
- `confect_name_next_to` (and 1 like it): «%1$s kusa da %2$s» → «%1$s a gefen %2$s». Heard as: A path near the river; a pavement near Main Street.

**2026-12-31 — `check-translations.py` findings fixed, no speaker involved.** AI choices, `unconfirmed`. `osm_stone` «Dutse» → «Babban Dutse» (a single boulder); `osm_rock` keeps «Dutse». Low confidence.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `callouts_audio_beacon_distance` «Siginar sauti tana a nisan %1$s a yanzu» → «Yanzu siginar sauti tana nisan %1$s» («tana a nisan» is ungrammatical). The four diagonal directions «Gaba hagu» … → «A gaba ta hagu», «A gaba ta dama», «A baya ta hagu», «A baya ta dama». AI, `unconfirmed`.
