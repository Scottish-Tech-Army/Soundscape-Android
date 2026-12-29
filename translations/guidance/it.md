# Italian (it) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional it-IT localisation (C14). 234 of 359 shared keys still verbatim, only 8 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | «tu», consistent with Microsoft, `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

Italian is the best-preserved Microsoft baseline. The hints compose
correctly («Tocca due volte per disattivare l'audiofaro»), «è sulla
sinistra» is descriptive (C11), and the Siri phrases (`it.lproj`) match the
help text. Questions: `docs/translation-questions/questions-it.md` (Q1…Q9).

## Glossary

| English | Italian | Status | Note |
|---|---|---|---|
| Callout | notifica | `confirmed` | Microsoft. It also means a system notification, like fr. Ask once |
| Audio Beacon | audiofaro | `confirmed` | Microsoft |
| Marker | indicatore | `confirmed` | Microsoft |
| Waypoint | waypoint | `confirmed` | Microsoft, English loan (C12) |
| Intersection | incrocio | `confirmed` | Microsoft |
| Sleep / Snooze | Sospendi ; Posponi | `confirmed` | Microsoft |
| Detailed / Simplified / Essential / Silent | Dettagliato / Semplificato / Essenziale / Silenzioso | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Dettagliato / Bilanciato / Discreto / Silenzioso |
| dead end | vicolo cieco | `unconfirmed` | AI. See IT-G1 |

## Rules

### IT-G1 — «a vicolo cieco» (`agreed` defect, `unconfirmed` wording)

`confect_name_to` «%1$s a %2$s» gives «Sentiero a vicolo cieco», with no
article and the wrong preposition, which is FR-G1 again. Candidates:
«%1$s verso %2$s» with «un vicolo cieco», or «%1$s che porta a %2$s».
**2026-12-29:** now «%1$s fino {it:a %2$s}», as the gate templates already had (AI choice).

### IT-R1 — «Sei pronto!» is masculine (`unconfirmed`)

See C15. «È tutto pronto!» avoids gender.

### IT-G1 — Prepositions fuse with a name's own article (`fixed` in code, 2026-09-25)

«a La Scala», «di Il Vittoriano» should be «alla Scala», «del Vittoriano». 23
templates with a, di, da, in or su before a map name now wrap it, «{it:a %1$s}»,
and `resolveGrammarMarkers()` (C18) fuses the article. Nothing is added before
via, piazza or corso, which Italian says without an article («su Via Roma»).
**New templates must wrap map-name prepositions.** `directions_near_name` and
`directions_near_road_and_settlement` said «Vicino %1$s», without the «a» of
«vicino a»; fixed 2026-09-25 as «Vicino {it:a %1$s}» («Vicino a Via Roma»,
«Vicino alla Scala»).

## Rejected

Nothing yet.

## Open questions

1. Callout «notifica»: confused with phone notifications?
2. Waypoint: keep the English «waypoint», or «tappa» / «punto di passaggio»?
3. «Sentiero verso un vicolo cieco» / «che porta a…»? (IT-G1)
4. «È tutto pronto!» instead of «Sei pronto!»? (IT-R1)
5. Siri phrases «Soundscape dintorni / percorso / audiofaro / ferma audiofaro…»: natural?
6. Articulated prepositions are now automatic («alla Scala», «sul Corso»). Right? (IT-G1)
7. **The four detail levels** (Dettagliato / Semplificato / Essenziale / Silenzioso), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. «Paese» is both `osm_town` and `osm_village`: «Cittadina» for town? And `osm_drugstore` «Drogheria» (a grocer/spice shop): what instead, now that `osm_chemist` is «Parafarmacia» (2026-12-04)? (all-language review 2026-09-30)
9. Anything else.

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`it-IT.lproj`). **2025 → 2026 —
AI passes.** **2026-09-24 — corpus sweep** with a Microsoft comparison.
Nothing uploaded.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 2 were restored to Microsoft's wording and 4 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 2 uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 25 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_dock` → «Darsena», `osm_wrestling` → «Lotta». Uploaded live.

**2026-09-29 — Full review of all 1586 units, 21 fixes uploaded.** The Weblate log shows no human Italian edits. Unlike French, the Microsoft help text got quadrants, facing and wayfinding skills right. Fixed:
- **Meaning:**
  - `faq_supported_phones_answer`: a stale Android-only sentence, now with the iPhone/iOS 16 half (C16).
  - `faq_turn_beacon_back_on_answer`: «dopo che Soundscape lo ha disattivato». Microsoft had the user turning it off.
  - `osm_wreck` «Relitto».
  - `relative_clock_direction` «a ore %1$s»: «alle ore» is a time of day.
- **English word order in named places:** `osm_train_station_named`, `osm_subway_named`, `osm_ferry_terminal_named`, `osm_tag_ferry_terminal_named` → «Stazione ferroviaria %1$s» etc.; `osm_entrance_named_with_destination` → «%2$s {it:di %1$s} {it:da %3$s}».
- **IT-G1 templates missed by the 2026-09-25 pass:**
  - `osm_entrance_with_destination`: hard-coded «del» → «{it:di %1$s}».
  - `directions_entering_tunnel_named` → «Ingresso {it:in %1$s}».
  - `confect_name_joins` → «che collega %2$s e %3$s».
- **Grammar:**
  - `offline_maps_storage` → «salvate in %1$s, che ha %2$s liberi».
  - `offline_maps_free_space` → «liberi».
  - `offline_map_details_size_on_phone` → «sul telefono».
  - `settings_theme_contrast` → «Contrasto del tema».
  - `settings_theme_contrast_high` → «Alto».
- **Terms and markup:**
  - `annotation_description_hint`: «marcatore» → «indicatore».
  - `faq_road_names_question`: «chiama» → «annuncia» (Microsoft wording).
  - `help_text_customizing_markers_content_2`: *Modifica*.
  - `beacon_action_callout_beacon`: «Annuncia audiofaro» (Dave took the soft call).

Uploaded with `--skip-validate`; all 21 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 34 flagged, 25 applied in `89f73eba6`. Findings: `translations/review/2026-09-30-all-languages/it-findings.json`.
Most serious fixed:
- `confect_name_to_via`: Same as confect_name_to (IT-G1): «Sentiero a Via Roma tramite…» → «Sentiero che porta a Via Roma tramite…».
- `confect_name_to_dead_end`: «Sentiero {it:a vicolo cieco}» wraps a common noun in the map-name marker and gives «Sentiero a vicolo cieco» (IT-G1 defect, still unfixed).
- `confect_name_to_dead_end_via`: Same as confect_name_to_dead_end (IT-G1/C21): «Sentiero a vicolo cieco tramite…» → «Sentiero senza uscita tramite…».
Held for a person: `confect_name_to` (reviewer: candidate); `first_launch_prompt_title` (reviewer: candidate); `osm_drugstore` (reviewer: Needs a native); `osm_town` (reviewer: Needs a native).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «La ferrovia» / «La linea del tram», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 35 flagged, all applied in `93faf197b`. `home_screen_title` was only «Soundscape» → «Schermata iniziale di Soundscape» (C16). Map buttons read as their own label: «Metti la mappa a schermo intero» (+ «e modifica…»), «Esci dalla mappa a schermo intero» (was a lowercase hint fragment); `location_detail_action_beacon_from_markers` «Avvia l'audiofaro…» like «Avvia audiofaro». `tour_continue_hint` imperative after «Tocca due volte per» → infinitive. Gender-free: «quando scendi da un veicolo o ti fermi», «la direzione in cui guardi». «Scaricamento di %1$s»; Wi-Fi-only setting «Scarica le mappe solo tramite Wi-Fi»; «Nella parte inferiore dello schermo». Place types: chemist «Parafarmacia» (was «Farmacia», = pharmacy; Q8 updated), garages «Box auto» (was «Officine», = repair), cabin «Baita» (was «Capanna», = hut), walking path «Sentiero pedonale» (was «Percorso», the Route word), trade «Rivendita di materiali edili», tax «Consulenza fiscale», lift gate «Sbarra», helipad «Elisuperficie», kiln «Fornace», bunker silo «Silo a trincea», lifeguard platform «Torretta del bagnino», climbing adventure «Parco avventura», cattle grid «Griglia anti-bestiame», baby hatch «Culla per la vita»; bracketed glosses removed (read aloud). «Ti mostra» → «Ti indica»; one unnatural FAQ sentence. English link text in the three credits translated. iOS voices help: «Lettura e voce», «Contenuto letto ad alta voce», voices labelled *Avanzata* (Apple's labels). All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track` stays «Pista» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Strada sterrata» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 44 flagged, 42 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `directions_ahead_road*` (9) began «Avanti %1$s», an order to walk on → «Davanti a te %1$s» (C11).
- `markers_annotation` was Microsoft's «Annotazione», from before the English changed to "Additional notes" → «Note aggiuntive» (C14, check 2).
- `settings_voice_command_listening_prompt_description` could be heard as an order to speak → «Avvisa che l'app è in ascolto …».
- `osm_unmanaged_crossing` → «Attraversamento pedonale senza semaforo»; `osm_pylon` «Pilone» is a bridge pillar → «Traliccio»; `osm_contact_line` → «Linea elettrica aerea».

Words made consistent: home screen «schermata iniziale», service road «strada d'accesso» (Microsoft's), holding the phone flat «in piano», quotes «…», settings switches as imperatives («Abilita», «Registra»). Also changed: `menu_manage_locale` «Lingua e area geografica», `osm_water`, `osm_block`, `osm_religion`, `osm_rc_car`, `osm_dressmaker` «Sartoria», and swimming, running, motocross, climbing, paragliding, ferry terminal and estate agent names that differed for the same English.

Kept as Microsoft's: `osm_telephone`.

Left for a speaker: `relative_left_right_direction_ahead` and its left and right forms «avanti» (Microsoft's): would «davanti» be clearer? Media controls are «controlli di riproduzione» in `help_remote_page_title` (Microsoft's) and «controlli multimediali» in Settings: which one everywhere?

**2026-12-28 — motorway exits, no speaker involved.** `directions_junction_with_ref` and `directions_junction_with_ref_and_name` always follow a preposition, and had no article: «a Uscita 12» → «L’uscita …», giving «all’uscita 12». Keep the capital «L’»: the grammar code only joins a capitalised article to the preposition. AI choice, `unconfirmed`.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Punto di accesso» → «Punto di riferimento per i soccorsi»
- `osm_sun_protection` «Negozio di prodotti solari» → «Negozio di tende da sole»
- `osm_coffee` «Caffetteria» → «Negozio di caffè»
- `osm_diving` «Immersione» → «Tuffi»
- `osm_fireplace` «Caminetto» → «Negozio di caminetti e stufe»
- `osm_craft` «Negozio di artigianato» → «Negozio di materiale per hobby creativi»
- `osm_chemist` «Parafarmacia» → «Negozio di prodotti per l'igiene e la casa»
- `osm_rigger` «Addetto al montaggio di impianti di sollevamento» → «Attrezzatore di barche a vela»
- `osm_food` «Punto ristoro» → «Negozio di alimentari»
- `osm_insulation` «Isolamento» → «Impresa di isolamento termico»
- `osm_airfield` «Aviosuperficie» → «Aeroporto militare»
- `osm_transit` «Linea di trasporto pubblico» → «Linea di tram o metropolitana»
- `osm_navigationaid` «Aiuto alla navigazione» → «Aiuto alla navigazione aerea»
- `osm_training_area` «Area di addestramento» → «Area di addestramento militare»
- `osm_signal` «Segnale» → «Segnale ferroviario»
- `osm_energy` «Fornitore di energia» → «Negozio di impianti per l'energia»
- `osm_beach_resort` «Località balneare» → «Stabilimento balneare»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_public_bath` «Bagno pubblico» → «Terme pubbliche». Bagno pubblico is the everyday phrase for a public toilet, not a bathhouse.
- `osm_folly` «Folly» → «Edificio ornamentale». The English word means nothing to an Italian listener and sounds like folli (mad people).
- `osm_dormitory` «Dormitorio» → «Residenza per studenti». Dormitorio is a room with many beds or a night shelter for the homeless, not a student residence.
- `osm_music` «Negozio di musica e strumenti» → «Negozio di dischi». Says it sells instruments, which the comment gives to osm_musical_instrument; this shop sells records and CDs.
- `osm_college` «Istituto universitario» → «Istituto di formazione post-diploma». Istituto universitario says it is a university, which the comment rules out.
- `osm_horse_stile` «Passaggio per cavalli» → «Barriera scavalcabile dai cavalli». Heard as a crossing or way through for horses, and hides that there is a low barrier to step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Sorveglianza» → «Telecamera di sorveglianza»
- `osm_handicraft` «Negozio di prodotti artigianali» → «Laboratorio artigianale»
- `osm_range` «Poligono di tiro» → «Poligono di tiro militare»
- `osm_apartment` «Appartamento» → «Appartamento per vacanze»
- `osm_chalet` «Chalet» → «Casa vacanze»
- `osm_covered_pavilion` «Struttura coperta» → «Tettoia»
- `osm_multi` «Polifunzionale» → «Impianto polisportivo»
- `osm_turntable` «Piattaforma girevole» → «Piattaforma girevole ferroviaria»
- `osm_forestry` «Gestione forestale» → «Ufficio forestale»
- `osm_educational_institution` «Istituto educativo» → «Ufficio di ente educativo»
- `osm_free_flying` «Volo libero» → «Area di parapendio»
- `osm_vacant` «Locale sfitto» → «Negozio sfitto»
- `osm_terminal` «Terminal» → «Terminal aeroportuale»
- `osm_games` «Negozio di giochi» → «Negozio di giochi da tavolo»
- `osm_jeweller` «Gioielleria» → «Laboratorio orafo»
- `osm_retail` «Negozio al dettaglio» → «Edificio con negozi»
- `osm_beacon` «Segnale luminoso» → «Segnale luminoso marittimo»
- `osm_art` «Negozio d'arte» → «Negozio di opere d'arte»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Cancello Hampshire» → «Cancello di filo metallico».
- `osm_bollard` «Dissuasore» → «Paletto». Dissuasore alone is easily taken for a speed bump (dissuasore di velocità); the obstacle is a post.
- `osm_swing_gate` «Cancello a battente» → «Sbarra girevole».
- `confect_name_to_locked_gate_via` «%1$s fino a un cancello chiuso a chiave tramite %2$s» → «%1$s fino a un cancello chiuso a chiave, passando per %2$s». Tramite means by means of, so this is heard as a gate locked by means of a bridge or steps.
- `confect_name_to_no_access_gate_via` «%1$s fino a un cancello con divieto di accesso tramite %2$s» → «%1$s fino a un cancello con divieto di accesso, passando per %2$s». Tramite means by means of and attaches to the gate or the access, not to what the path passes.
- `osm_stile` «Scalino per recinzione» → «Scaletta sulla recinzione». A step for a fence is hard to understand and doesn't convey steps for climbing over it.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Rubinetto dell'acqua potabile» → «Rubinetto dell'acqua»
- `osm_works` «Stabilimento industriale» → «Fabbrica»
- `osm_stand_builder` «Allestitore di stand» → «Allestitore di stand fieristici»
- `osm_ses_station` «Stazione dei servizi di emergenza» → «Postazione della protezione civile»
- `osm_public` «Struttura pubblica» → «Edificio pubblico»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_apartments` «Appartamenti» → «Condominio»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_bus_guideway` «Percorso guidato per autobus» → «Corsia per autobus a guida vincolata»
- `osm_waste_disposal` «Smaltimento rifiuti» → «Cassonetti dei rifiuti»
- `osm_danger_area` «Area pericolosa» → «Zona militare pericolosa»
- `osm_garage` «Autorimessa» → «Garage»
- `osm_wilderness_hut` «Rifugio isolato» → «Bivacco»
- `osm_roundhouse` «Rotonda ferroviaria» → «Rimessa per locomotive»
- `osm_water_works` «Impianto idrico» → «Impianto di potabilizzazione»
- `osm_weir` «Sbarramento» → «Sbarramento fluviale»
- `osm_studio` «Studio» → «Studio radiotelevisivo o di registrazione»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_away_from_settlement`: «lontano {it:da %1$s}, %2$s dietro di te» → «allontanandoti {it:da %1$s}, %2$s dietro di te». Heard as: travelling along the M80, far from Cumbernauld, 1.3 km behind you.
- `confect_name_to`: «%1$s {it:a %2$s}» → «%1$s fino {it:a %2$s}». Heard as: a trail in or at Lennox Park.
- `confect_name_to_via` (and 2 like it): «%1$s che porta {it:a %2$s} tramite %3$s» → «%1$s fino {it:a %2$s}, passando per %3$s». Heard as: a trail by means of Steps; in the dead-end form, a trail you cannot leave by the steps.
- `relative_left_right_direction_left` (and 1 like it): «sinistra» → «a sinistra». Heard as: the bare word "left" or "right": a label or a command to turn.

**2026-12-29 — articles before roads are chosen in code (C18), no speaker involved.** A road number takes its article: «lungo la M80», «sull’A1». For a speaker: is «sull’A1» or «sulla A1» more natural?

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `relative_left_right_direction_ahead` (and 2 like it): «avanti» → «davanti». Heard as: "forward": straight ahead, or an order to walk on.
- `street_description_since` (and 2 like it): «{it:Su %1$s}, %2$s {it:da %3$s}» → «{it:Su %1$s}, %2$s dopo %3$s». Heard as: 630 metres from the park, with no sign that it has been passed.
- `directions_crossing_waterway` (and 3 like it): «Passaggio {it:sopra %1$s}» → «Stai passando {it:sopra %1$s}». Heard as: there is an overpass or underpass here.
- `directions_entering_tunnel` (and 3 like it): «Ingresso in una galleria» → «Stai entrando in un tunnel». Heard as: an entrance to a tunnel is here, or we are going in.
- `osm_tunnel`: «Galleria» → «Tunnel». Heard as: a shopping arcade or gallery.
- `street_description_intersection`: «Nei pressi dell'incrocio {it:tra %1$s}» → «Nei pressi dell'incrocio: %1$s». Heard as: near the junction between Main Street, Station Road ... (sounds cut off).

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. They also take the article: «Sul sentiero che…», «fino alla banchina», «passando per gli scalini». Street names don't change. An AI choice, `unconfirmed`.
