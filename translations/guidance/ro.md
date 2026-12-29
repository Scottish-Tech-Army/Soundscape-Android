# Romanian (ro) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Informal «tu» (only 1 «dumneavoastră»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Romanian.** It has been AI-only since
2026-02-08. Things that already work:
- The hints are «a»-infinitives that compose with «Atinge de două ori pentru
  %1$s».
- `confect_name_to` «%1$s până la %2$s» needs no ending on the name.
- «spre stânga» is descriptive (C11). It was «continuă la stânga» until 2026-12-29, when a blind reader heard an order.
- There is no `ro.lproj`, so the Siri phrases stay in English (PL-C1).

Questions: `docs/translation-questions/questions-ro.md` (Q1…Q7).

## Glossary

| English | Romanian | Status | Note |
|---|---|---|---|
| Callout | anunț | `unconfirmed` | |
| Audio Beacon | baliză audio | `unconfirmed` | |
| Marker | marcaj | `unconfirmed` | |
| Waypoint | punct de traseu | `unconfirmed` | |
| Landmarks | repere | `unconfirmed` | |
| Intersection | intersecție | `unconfirmed` | |
| Sleep / Snooze | Repaus ; Amânare | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Detaliat / Simplificat / Esențial / Silențios | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Detaliat / Echilibrat / Discret / Silențios |
| dead end | fundătură | `unconfirmed` | |

## Rules

### RO-R1 — «tu» and a masculine default (`unconfirmed`)

The app is informal («Atinge», «Ești pregătit!»). Formal «dumneavoastră» is
more usual in Romanian software, so ask. «Ești pregătit!» is masculine
(C15). «Totul este gata!» avoids gender.

## Rejected

Nothing yet.

## Open questions

1. Register: «tu» or «dumneavoastră»? (RO-R1)
2. «Totul este gata!» instead of «Ești pregătit!»? (RO-R1)
3. Callout «anunț»: natural?
4. Snooze «În amânare»: clear?
5. Beacon «baliză audio»: natural?
6. **The four detail levels** (Detaliat / Simplificat / Esențial / Silențios), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
7. Anything else.

## Provenance

**2026-02-08 → 2026-09-24 — AI passes only.** **2026-09-24 — corpus sweep.**
Nothing uploaded.

**2026-09-25 — truncation repaired (C16).** `faq_turn_beacon_back_on_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Beacon style names translated (Dave's decision).** All 13 `beacon_styles_*` had been left in English. They are now translated, following the English translator notes and the es/it/fr/pt pattern: Actual, Original, Scânteie (flare, a bright burst), Licărire (shimmer, a softer flare), Tactil, Clinchet (ping, a short high ring), Cădere (drop), Semnal, Ciocănel (a xylophone mallet), with «(lent)» / «(foarte lent)» in lowercase. `unconfirmed`, so check with a native speaker, especially Scânteie and Clinchet. Also on 2026-09-28 during the Weblate checks pass: `osm_religion` → «Religie» (it had been a copy of place of worship), loading indicator → «Se încarcă» without «…». Uploaded live.

**2026-09-29 — European batch review.** 10 hints were imperatives («Schimbă», «Afișează», «Restrânge», «deschide meniul», «resetați…») → «a» + infinitive; `annotation_description_hint` «vă… recunoașteți» → «te… recunoști» (register «tu»). 11 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 72 flagged, 69 applied in `9067e59c1`. Findings: `translations/review/2026-09-30-all-languages/ro-findings.json`.
Most serious fixed:
- `first_launch_permissions_title`: Ungrammatical: a genitive/dative «aplicației» needs the articled head noun «Permisiunile».
- `faq_controlling_what_you_hear_answer`: «a relua» is transitive;
- `faq_tip_turning_beacon_off`: "If the beacon is muted" became "if the beacon is switched off";
Held for a person: `first_launch_prompt_title` (reviewer: open question).
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).
- `f4fd7a092`: `relative_degrees_direction` is a plural now, and this language's forms differ by angle (C25).

**2026-10-01 — home-button names.** Nearby Markers button «Marcaje\naproape» → «Marcaje din\napropiere» (C27).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «calea ferată» / «linia de tramvai», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved.** 30 fixes in `31ed08b75`: iOS voices help quotes Apple's «Îmbunătățită» («Vocile de tip *Îmbunătățită*»), «Citire și enunțare», «Conținut enunțat»; credit link text translated; agreement fixes (delete-marker message, damaged-map status «Deteriorată»); gender-free «Sigur vrei să continui?» and «ești cu fața» (C15); battery «aproape descărcată»; «ieși din casă»; place names: brewery «Fabrică de bere», antenna mast, speed camera «Radar de viteză», bollard, horse stile «Trecere pentru cai», toboggan «Pârtie de sănius», bracketed glosses dropped, and cabin/cowshed/helipad/adult gaming centre/works split from the types they shared a word with.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 19 flagged, 17 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_track` «Pistă» → «Drum de pământ». The app speaks it for unnamed farm and forest tracks (`highway=track`), and the old word was a racing or running track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day.
- `osm_fountain` «Fântână» is a water well → «Fântână arteziană»; `osm_cliff` «Faleză» is also a seaside promenade → «Stâncă abruptă»; `osm_leather` read as "skin shop" → «Magazin de articole din piele».
- Split from words they shared: `osm_bench` «Băncuță» (a bank is «Bancă»), `osm_bay` «Golf marin» (the sport is «Golf»).
- `accessibility_screen_reader_enabled` / `_disabled`: «sau pur și simplu să continui» had no verb to depend on → «sau poți pur și simplu să continui».
- `callouts_streets_and_junctions_description` said "the street you are walking on", which excludes vehicles → «strada pe care te afli».

Also changed: `osm_tax` «Birou de consultanță fiscală» (an adviser, not the authority), `osm_water_works` «Stație de tratare a apei», `osm_bathroom_furnishing` «Magazin de obiecte sanitare», `osm_horseshoes` «Aruncarea potcoavei», `osm_biergarten` «Berărie în aer liber», `osm_escape_game` «Escape room», `osm_multi` «Spațiu multifuncțional», `osm_motocross` spelled «motocros».

Left for a speaker:
- `directions_ahead_road` and the eight `directions_ahead_road_heading_*` strings: «Înainte %1$s» may be heard as "before X". «În față, %1$s» would match the relative directions. **Changed to that on 2026-12-29** (AI choice, after a blind review).
- `first_launch_prompt_title` «Ești pregătit!» is masculine (RO-R1).

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_pitch_free_flying` «Loc de parapantă» → «Zonă de parapantă»
- `osm_realtor` «Agent imobiliar» → «Agenție imobiliară»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Punct de acces» → «Punct de localizare pentru urgențe»
- `osm_sun_protection` «Magazin de protecție solară» → «Montaj de copertine și jaluzele»
- `osm_coffee` «Cafenea» → «Magazin de cafea»
- `osm_diving` «Scufundări» → «Sărituri în apă»
- `osm_fireplace` «Șemineu» → «Magazin de șeminee»
- `osm_craft` «Magazin de artizanat» → «Magazin de materiale pentru hobby»
- `osm_rigger` «Legător de sarcină» → «Atelier de greement»
- `osm_food` «Unitate alimentară» → «Magazin de alimente»
- `osm_insulation` «Izolații» → «Firmă de izolații»
- `osm_airfield` «Aerodrom» → «Aerodrom militar»
- `osm_transit` «Rută de transport public» → «Linie de tramvai sau metrou»
- `osm_navigationaid` «Ajutor de navigație» → «Echipament de navigație aeriană»
- `osm_training_area` «Teren de antrenament» → «Teren de instrucție militară»
- `osm_signal` «Semnal» → «Semnal feroviar»
- `osm_energy` «Companie de energie» → «Magazin de echipamente energetice»
- `osm_beach_resort` «Stațiune turistică de litoral» → «Plajă amenajată»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_sally_port` «Poartă de ieșire» → «Poartă securizată». «Poartă de ieșire» means exit gate; this is a secure, controlled entrance.
- `osm_horse_stile` «Trecere pentru cai» → «Pârleaz pentru cai». «Trecere pentru cai» sounds like a road crossing, which the comment rules out; it is a low barrier to step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Supraveghere» → «Cameră de supraveghere»
- `osm_handicraft` «Magazin de artizanat» → «Atelier de artizanat»
- `osm_range` «Poligon de tragere» → «Poligon de tragere militar»
- `osm_apartment` «Apartament» → «Apartament de vacanță»
- `osm_chalet` «Cabană» → «Casă de vacanță»
- `osm_covered_pavilion` «Pavilion acoperit» → «Copertină»
- `osm_multi` «Spațiu multifuncțional» → «Bază sportivă multifuncțională»
- `osm_turntable` «Placă turnantă» → «Placă turnantă feroviară»
- `osm_forestry` «Silvicultură» → «Ocol silvic»
- `osm_climbing_adventure` «Aventură de escaladă» → «Parc de aventură»
- `osm_educational_institution` «Instituție de învățământ» → «Biroul unei organizații educaționale»
- `osm_free_flying` «Zbor liber» → «Zonă de parapantă»
- `osm_vacant` «Spațiu liber» → «Spațiu comercial gol»
- `osm_terminal` «Terminal» → «Terminal de aeroport»
- `osm_games` «Magazin de jocuri» → «Magazin de jocuri de societate»
- `osm_jeweller` «Bijuterie» → «Atelier de bijuterii»
- `osm_retail` «Magazin cu amănuntul» → «Clădire cu magazine»
- `osm_music` «Magazin de muzică» → «Magazin de discuri»
- `osm_art` «Magazin de artă» → «Magazin de opere de artă»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Poartă Hampshire» → «Poartă din sârmă».
- `stationary_on_way` «Fără deplasare pe %1$s» → «Te-ai oprit pe %1$s». «Fără deplasare pe» can be heard as no travel or no traffic on the road; it should say that the user is standing still.
- `confect_name_to_via` «%1$s spre %2$s prin %3$s» → «%1$s spre %2$s, cu %3$s». «prin scări» and «prin pod» are not idiomatic («prin» means through the inside of); «cu» fits steps, tunnel and bridge unchanged.
- `confect_name_via` «%1$s prin %2$s» → «%1$s cu %2$s». «prin scări» and «prin pod» are not idiomatic («prin» means through the inside of); «cu» fits steps, tunnel and bridge unchanged.
- `confect_name_to_dead_end_via` «%1$s spre fundătură prin %2$s» → «%1$s spre fundătură, cu %2$s». Same «prin scări» / «prin pod» fault as confect_name_via; change them together.
- `confect_name_to_locked_gate_via` «%1$s spre poartă încuiată prin %2$s» → «%1$s spre poartă încuiată, cu %2$s». Same «prin scări» / «prin pod» fault as confect_name_via; change them together.
- `confect_name_to_no_access_gate_via` «%1$s spre poartă cu acces interzis prin %2$s» → «%1$s spre poartă cu acces interzis, cu %2$s». Same «prin scări» / «prin pod» fault as confect_name_via; change them together.
- `osm_swing_gate` «Poartă batantă» → «Barieră pivotantă».

**2026-12-29 — "to" and "via" made exact (Dave's point, C10), no speaker involved.** «cu» ("with") didn't say that it is on the way; «pe drum:» does, and leaves the word unchanged. All `unconfirmed`.
- `confect_name_to_via` «%1$s spre %2$s, cu %3$s» → «%1$s spre %2$s, pe drum: %3$s»
- `confect_name_via` «%1$s cu %2$s» → «%1$s, pe drum: %2$s»
- `confect_name_to_dead_end_via` «%1$s spre fundătură, cu %2$s» → «%1$s spre fundătură, pe drum: %2$s»
- `confect_name_to_locked_gate_via` «%1$s spre poartă încuiată, cu %2$s» → «%1$s spre poartă încuiată, pe drum: %2$s»
- `confect_name_to_no_access_gate_via` «%1$s spre poartă cu acces interzis, cu %2$s» → «%1$s spre poartă cu acces interzis, pe drum: %2$s»

**2026-12-29 — "to" says that the path arrives (C10, Dave's point), no speaker involved.** «spre» can mean only "towards"; «până la» is "as far as". All `unconfirmed`. `directions_towards_settlement` does mean "towards" and is unchanged.
- `confect_name_to_via` «%1$s spre %2$s, pe drum: %3$s» → «%1$s până la %2$s, pe drum: %3$s»
- `confect_name_to` «%1$s spre %2$s» → «%1$s până la %2$s»
- `confect_name_to_dead_end` «%1$s spre fundătură» → «%1$s până la o fundătură»
- `confect_name_to_dead_end_via` «%1$s spre fundătură, pe drum: %2$s» → «%1$s până la o fundătură, pe drum: %2$s»
- `confect_name_to_locked_gate` «%1$s spre poartă încuiată» → «%1$s până la o poartă încuiată»
- `confect_name_to_locked_gate_via` «%1$s spre poartă încuiată, pe drum: %2$s» → «%1$s până la o poartă încuiată, pe drum: %2$s»
- `confect_name_to_no_access_gate` «%1$s spre poartă cu acces interzis» → «%1$s până la o poartă cu acces interzis»
- `confect_name_to_no_access_gate_via` «%1$s spre poartă cu acces interzis, pe drum: %2$s» → «%1$s până la o poartă cu acces interzis, pe drum: %2$s»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_9pin` «Popice cu 9 birili» → «Popice»
- `osm_stand_builder` «Constructor de standuri» → «Constructor de standuri expoziționale»
- `osm_public` «Obiectiv public» → «Clădire publică»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Loc de explozie nucleară» → «Loc de teste nucleare»
- `osm_apartments` «Apartamente» → «Bloc de apartamente»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_entrance_with_destination` «%1$s %2$s» → «%1$s, %2$s»
- `osm_entrance_named_with_destination` «%1$s %2$s dinspre %3$s» → «%1$s, %2$s dinspre %3$s»
- `osm_highway_ramp` «Rampă de autostradă» → «Bretea de autostradă»
- `osm_water` «Apă» → «Întindere de apă»
- `osm_pylon` «Pilon» → «Stâlp de înaltă tensiune»
- `osm_bird_hide` «Observator de păsări» → «Punct de observare a păsărilor»
- `osm_wildlife_hide` «Observator de animale sălbatice» → «Punct de observare a animalelor sălbatice»
- `osm_kiln` «Cuptor» → «Cuptor pentru var sau ceramică»
- `osm_tinsmith` «Tinichigerie» → «Atelier de obiecte din tablă»
- `osm_amusement_arcade` «Salon de jocuri» → «Sală de jocuri arcade»
- `osm_toboggan` «Pârtie de sănius» → «Pârtie de săniuș»
- `osm_confectionery` «Cofetărie» → «Magazin de dulciuri»
- `osm_bunker_silo` «Siloz buncăr» → «Siloz orizontal»
- `osm_lifeguard_base` «Post de salvare» → «Post de salvamar»
- `osm_lifeguard_place` «Post de salvare» → «Post de salvamar»
- `osm_rescue_station` «Stație de salvare» → «Centru de intervenție și salvare»
- `osm_skating` «Patinoar» → «Pistă de patinaj»
- `osm_college` «Colegiu» → «Școală postliceală»
- `osm_shrine` «Altar» → «Sanctuar»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_name_goes_left` (and 2 like it): «%1$s, continuă la stânga» → «%1$s, spre stânga». Heard as: A road as far as a dead end. Continue left!.
- `directions_ahead_road` (and 8 like it): «Înainte %1$s» → «În față, %1$s». Heard as: Forward, footpath as far as the recycling bin (an order), or 'before X'.
- `confect_name_joins`: «%1$s care leagă %2$s și %3$s» → «%1$s între %2$s și %3$s». Heard as: On the way that links parking and Station Road and near Orchardhill.
- `action_route_started`: «Pornesc %1$s» → «Pornesc ruta %1$s». Heard as: I am setting off, To the library.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_approaching_name` (and 1 like it): «Apropiere de %1$s» → «Te apropii de %1$s». Heard as: Closeness to Thornliebank.
- `street_description_since` (and 1 like it): «Pe %1$s, %2$s de la %3$s» → «Pe %1$s, la %2$s după %3$s». Heard as: On the tram line and near West End, 250 metres starting from West End.
- `directions_on_road_and_settlement` (and 1 like it): «Pe %1$s și aproape de %2$s» → «Pe %1$s, aproape de %2$s». Heard as: …links parking and Station Road and near Orchardhill.
- `directions_away_from_settlement`: «îndepărtându-te de %1$s, la %2$s în urma ta» → «cu %1$s la %2$s în urma ta». Heard as: Movement north-east on the M80, you moving away from Cumbernauld, 1.3 km behind you.
- `directions_facing_n` (and 15 like it): «Orientare spre nord» → «Ești cu fața spre nord». Heard as: Orientation towards the north on Main Street: me, or the street itself.
- `osm_pier`: «Ponton» → «Debarcader». Heard as: A floating pontoon.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. A noun that something describes takes the article («Pe cărarea între…», «până la locul de joacă»), and a bare one doesn't («până la peron»). The label «pe drum: Pod» keeps the plain form. An AI choice, `unconfirmed`.
