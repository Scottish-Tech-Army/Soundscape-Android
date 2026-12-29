# Catalan (ca) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Informal «tu» («Ja estàs a punt!», «T'acostes…»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Catalan.** It has been AI-only since
2026-08-23. The hints compose with «Fes doble toc per %1$s». There is no
`ca.lproj`, so the Siri phrases stay in English. Questions:
`docs/translation-questions/questions-ca.md` (Q1…Q9).

## Glossary

| English | Catalan | Status | Note |
|---|---|---|---|
| Callout | avís de veu | `unconfirmed` | |
| Audio Beacon | balisa sonora | `unconfirmed` | |
| Marker | marcador | `unconfirmed` | |
| Waypoint | punt de ruta | `unconfirmed` | |
| Intersection | cruïlla | `unconfirmed` | |
| Sleep / Snooze | Repòs ; En espera | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Detallat / Simplificat / Essencial / Silenciós | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Detallat / Equilibrat / Discret / Silenciós |
| dead end | carrer sense sortida | `unconfirmed` | See CA-G1 |

## Rules

### CA-G1 — «a carrer sense sortida» (`agreed` defect, `unconfirmed` wording)

«%1$s a %2$s» gives «Camí a carrer sense sortida», with no article and the
wrong preposition (FR-G1 again). Candidate: «%1$s cap a %2$s» + «un carrer
sense sortida».

### CA-S1 — «gira a l'esquerra» (`unconfirmed`)

`directions_name_goes_left` «%1$s, gira a l'esquerra» ("…, turns left", road
as subject). Catalan imperative «gira!» is identical, so the listener may
hear an instruction (C11, like PTBR-S1). «va cap a l'esquerra» avoids it.

### CA-R1 — «Benvingut!» is masculine (`unconfirmed`)

`first_launch_welcome_title`. «Et donem la benvinguda!» is the usual neutral
form (C15 applies to the same pattern).

### CA-R2 — The FAQ is in «vós», the rest in «tu» (`agreed` defect, fix waits on Q4)

24 long strings use «vós» («Podeu…», «la vostra destinació»): 21 FAQ answers,
`settings_section_media_controls_description`, `settings_head_tracking_description`,
`offline_map_storage_description`, `accessibility_screen_reader_enabled` and
`new_version_info_details`. Everything else, hints included, uses «tu». On 2026-12-08, 11 non-FAQ strings that had drifted to «vós» (confirmation dialogs, battery and microphone settings, `accessibility_screen_reader_disabled`, `copyright_notices`) were converted to «tu». Once Q4
is answered, convert the minority to match.

## Rejected

Nothing yet.

## Open questions

1. «Carrer Major, gira a l'esquerra»: does it sound like an instruction? (CA-S1)
2. Dead end is now «Camí, sense sortida» (was «Camí a carrer sense sortida»); natural? And «Camí a Moor Road»? (CA-G1)
3. «Et donem la benvinguda!» instead of «Benvingut!»? (CA-R1)
4. Is «tu» right? The FAQ currently uses «vós» (CA-R2).
5. Callout «avís de veu»: natural?
6. Beacon «balisa sonora»: natural? (AI-only term, asked for confirmation)
7. **The four detail levels** (Detallat / Simplificat / Essencial / Silenciós), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Gender-free facing callouts «De cara al nord» (was masculine «Orientat cap al nord», C15; applied 2026-12-08, AI choice): natural?
9. Anything else.

## Provenance

**2026-08-23 → 2026-09-24 — AI passes only.** **2026-09-24 — corpus sweep.**
Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-29 — European batch review.** 3 hints drifted from «Fes doble toc per %1$s» («Mostra…», «restableix…») → infinitives; `annotation_description_hint` «ajudar-vos» → «ajudar-te». 4 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live. **Held:** 24 long strings (21 FAQ answers, `settings_section_media_controls_description`, `settings_head_tracking_description`, `offline_map_storage_description`, `accessibility_screen_reader_enabled`, `new_version_info_details`) are in «vós» while the rest of the app is «tu» (CA-R2, Q4).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 33 flagged, 18 applied in `016b5b435`. Findings: `translations/review/2026-09-30-all-languages/ca-findings.json`.
Most serious fixed:
- `directions_name_goes_left`: «gira a l'esquerra» sounds exactly like the imperative "turn left!", so a blind user may hear a turn instruction the app never gives (C11, CA-S1).
- `directions_name_goes_right`: Same as goes_left: «gira a la dreta» is heard as the instruction "turn right!" (C11, CA-S1).
- `confect_name_to_dead_end`: «Camí a carrer sense sortida» has no article and the wrong preposition, and it calls every dead-end way a «carrer» (CA-G1).
Held for a person: `first_launch_welcome_title` (reviewer: open question).
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).
- `c85663f73`: `help_text_remote_control_how` now names the real Around Me button, following the English fix.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «la via del tren» / «la via del tramvia», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved.** 49 fixes in `efbd37d76`: 16 facing callouts «Orientat» → gender-free «De cara al» (C15, asked in Q8), «per a tu mateix» → «per a tu»; 11 non-FAQ «vós» strings → «tu» (CA-R2); junction callouts «la sortida %1$s» after «a»; iOS voices help quotes Apple's «Millorada», «Lectura i veu»; terms-of-use quotes; full-screen map buttons are labels; «enumerarà» for the spoken command list; place names: bank «Oficina bancària» (was «Banc», = bench), lawn bowls «Boles sobre gespa» and its pitch («bitlles» is skittles), cattle grid «Pas canadenc», bunker silo «Sitja horitzontal», toboggan «Pista de trineus», chemist «Drogueria», builders' merchant, running track, dormitory, apartments. `osm_fuel` now equals `osm_gas_station` «Estació de servei»: same place.

**2026-12-28 — `osm_track` stays «Pista» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Pista de terra» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 33 flagged, 32 applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_ahead_road` and its eight `_heading_*` strings: «Endavant %1$s» sounds like "go ahead!" (C11) → «Al davant, %1$s». `directions_name_continues_ahead` «continua endavant» is also a command → «va recte endavant», matching «va cap a l'esquerra».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` had English word order ("Supermercat entrada principal") → «%2$s de %1$s».
- `directions_transit_stop_with_landmark` «per a» ("intended for", "for the sake of") → «prop de»: the second name is a landmark near the stop.
- `ios_permission_motion` «estàs orientat» was masculine for the user (C15) → «cap on mires».

Words made consistent: download «descarregar» (not «baixar»), «pantalla principal» (not «pantalla d'inici»), «Quant a Soundscape», «Ves» without the accent (2016 spelling reform), «criquet». Split from words they shared: `osm_spring` «Font natural» (a fountain is «Font»), `osm_helipad` «Helisuperfície». Also changed: `osm_firepit` «Lloc per fer foc», `osm_outdoor`, `osm_gas`, `osm_realtor`, `osm_beachvolleyball`. The «vós» strings (CA-R2) were left for Q4.

Left for a speaker:
- `osm_road` «Via» is also the railway track («la via del tren»). Would «Carrer» or «Carretera» be clearer for an unnamed road?
- «Al davant, Carrer Major»: natural by ear?

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Punt d'accés» → «Punt de localització d'emergència»
- `osm_sun_protection` «Botiga de protecció solar» → «Botiga de tendals»
- `osm_coffee` «Cafeteria» → «Botiga de cafè»
- `osm_diving` «Busseig» → «Salts de trampolí»
- `osm_fireplace` «Llar de foc» → «Botiga de llars de foc»
- `osm_craft` «Botiga d'artesania» → «Botiga de manualitats»
- `osm_rigger` «Muntador d'estructures» → «Taller d'eixàrcies»
- `osm_rc_car` «Cotxe teledirigit» → «Circuit de cotxes teledirigits»
- `osm_insulation` «Aïllament» → «Empresa d'aïllaments»
- `osm_airfield` «Camp d'aviació» → «Aeròdrom militar»
- `osm_transit` «Ruta de transport públic» → «Via de tramvia o metro»
- `osm_navigationaid` «Ajuda a la navegació» → «Ajuda a la navegació aèria»
- `osm_training_area` «Zona d'entrenament» → «Zona d'entrenament militar»
- `osm_signal` «Senyal» → «Senyal ferroviari»
- `osm_energy` «Companyia energètica» → «Botiga d'equips energètics»
- `osm_beach_resort` «Complex turístic de platja» → «Platja amb serveis»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_covered_pavilion` «Pavelló cobert» → «Porxo». «Pavelló» is the everyday word for a sports hall, which the comment rules out; this is an open roof on posts.
- `osm_highway_ramp` «Rampa d'accés» → «Ramal d'autopista». «Rampa d'accés» is what a wheelchair access ramp is called, which the comment rules out (rarely if ever heard).
- `osm_forestry` «Explotació forestal» → «Oficina forestal». Means a forest worked for timber, but the comment says it is an office and not the forest itself.
- `osm_sailmaker` «Veler» → «Taller de veles de vaixell». «Veler» is the everyday word for a sailing boat, so a listener hears a boat instead of a sail workshop.
- `osm_horse_stile` «Pas per a cavalls» → «Tanca baixa amb pas per a cavalls». "Crossing for horses" is heard as a road crossing, which the comment rules out, and hides that there is a low barrier to step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Vigilància» → «Càmera de vigilància»
- `osm_handicraft` «Botiga d'artesania» → «Taller d'artesania»
- `osm_range` «Camp de tir» → «Camp de tir militar»
- `osm_apartment` «Apartament» → «Apartament turístic»
- `osm_chalet` «Xalet» → «Casa de vacances»
- `osm_turntable` «Plataforma giratòria» → «Plataforma giratòria ferroviària»
- `osm_climbing_adventure` «Aventura d'escalada» → «Parc d'aventura»
- `osm_educational_institution` «Institució educativa» → «Oficina d'institució educativa»
- `osm_free_flying` «Vol lliure» → «Zona de parapent»
- `osm_terminal` «Terminal» → «Terminal d'aeroport»
- `osm_games` «Botiga de jocs» → «Botiga de jocs de taula»
- `osm_jeweller` «Joieria» → «Taller de joieria»
- `osm_retail` «Botiga de venda al detall» → «Edifici de botigues»
- `osm_music` «Botiga de música» → «Botiga de discos»
- `osm_beacon` «Balisa» → «Balisa marítima»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_block` «Bloc» → «Bloc de formigó». «Bloc» alone is commonly heard as a block of flats, which the comment rules out.
- `osm_hampshire_gate` «Porta Hampshire» → «Porta de filferro».
- `osm_swing_gate` «Porta batent» → «Barrera giratòria».
- `stationary_on_way` «Sense moviment a %1$s» → «Sense moure't a %1$s». Sounds like there is no activity or traffic on the road; it should say that the user isn't moving.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Instal·lació industrial» → «Fàbrica»
- `osm_stand_builder` «Constructor d'estands» → «Constructor d'estands per a fires»
- `osm_ses_station` «Estació de serveis d'emergència» → «Base de protecció civil»
- `osm_public` «Equipament públic» → «Edifici públic»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Lloc d'explosió nuclear» → «Lloc de proves nuclears»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_trunk` «Via ràpida» → «Carretera principal»
- `osm_assembly_point` «Punt de trobada» → «Punt de trobada d'emergència»
- `osm_fountain` «Font» → «Font ornamental»
- `osm_metal_construction` «Construcció metàl·lica» → «Taller de construccions metàl·liques»
- `osm_swingerclub` «Club liberal» → «Club d'intercanvi de parelles»
- `osm_water_works` «Estació de tractament d'aigua» → «Planta potabilitzadora»
- `osm_gallery` «Galeria» → «Galeria d'art»
- `osm_college` «Centre d'educació superior» → «Centre de formació professional»
- `osm_studio` «Estudi» → «Estudi audiovisual»
- `osm_shelter` «Refugi» → «Aixopluc»
- `osm_contact_line` «Línia de contacte» → «Catenària»
- `osm_pavillion` «Pavelló» → «Vestidors»
- `osm_sport` «Esport» → «Instal·lació esportiva»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `confect_name_joins`: «%1$s que uneix %2$s i %3$s» → «%1$s entre %2$s i %3$s». Heard as: At 'Path' that joins New pathway and the towpath: as if Path were a proper name.

**2026-12-29 — articles before roads are chosen in code (C18), no speaker involved.** Prepositions before a name are now written «{ca:a %1$s}», «{ca:de %1$s}», «{ca:per %1$s}»: «al carrer Major», «per l'M80», «d'Olot», «Camí a l'andana». For a speaker: are «l'M80» and «l'N-340» right, or «la»?

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `stationary_on_way`: «Sense moure't {ca:a %1$s}» → «Ets {ca:a %1$s}, sense moure't». Heard as: Without moving (yourself) to Main Street; or a dangling 'without you moving, at Main Street'.
- `osm_road`: «Via» → «Carretera». Heard as: A railway track, or some unspecified way, that is a dead end and goes left.
- `street_description_intersection`: «A prop de la cruïlla {ca:de %1$s}» → «A prop de la cruïlla: %1$s». Heard as: Near the junction of Main Street, and then an unrelated Station Road.
- `street_description_since` (and 1 like it): «{ca:A %1$s}, %2$s des {ca:de %3$s}» → «{ca:A %1$s}, %2$s després {ca:de %3$s}». Heard as: 630 metres starting from the park: a measurement, not that the park has been passed.
