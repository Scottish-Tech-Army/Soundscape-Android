# French, Canada (fr_CA) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` (resource dir `values-fr-rCA`) |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional fr-CA localisation (C14). 170 of 359 shared keys still verbatim, **69 drifted** |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | «vous», `confirmed` (baseline) |

Read with [`_common.md`](_common.md) and [`fr.md`](fr.md).

## Status of this file

**Baseline decided 2026-09-25 (Dave): fr_CA = our French + a Canadian layer,
with Microsoft's fr-CA wherever it applies.** Before this, fr_CA had drifted
into a second, independent AI translation: 272 of 769 interface strings
differed from fr, only 8 of them because Microsoft's professional
translators had made them differ. The rule now:

1. **Interface and help strings Microsoft's fr-CA had, with the same
   English** → Microsoft's fr-CA text (iOS parity, C14), except where a
   Microsoft error was already identified.
2. **Every other interface string** → our French, plus the Canadian layer:
   - no space before ? ! ; (a space stays before : and »), as Microsoft's
     fr-CA did
   - «appli(s)» for "app(s)" (≈60 uses in Microsoft's fr-CA)
   - «dépanneur(s)» for «supérette(s)», «guichet(s) automatique(s)
     bancaire(s)» for «distributeur(s) de billets», «balado(s)» for
     «podcast(s)»
3. **POI names (`osm_*`) are left as they are.** They already carry
   Québec usage that French lacks («Dépanneur», «Stationnement», «Hôtel de
   ville», «Guichet automatique bancaire», «Centre de jardinage»).
4. **Terms follow French** (Dave): since the French reviewer's answers
   (2026-09-30) that means «annonce» (Callout), «étape» (Waypoint),
   «intersection» (FR-I1, 2026-10-19), Beacon «balise sonore» on first mention and
   «balise» after it or with an action (FR-B2, 2026-10-01), Start Audio Beacon
   «Placer la balise sonore» (FR-B3), the Simplifié / Essentiel level names
   (FR-L1, 2026-10-19), dead end «%1$s sans issue» (FR-G1) and lowercase
   compass points (FR-D1). «balise sonore» is unified even where
   Microsoft's fr-CA said «balise audio», matching what French did.
   **Two exceptions, both earlier decisions of Dave's that the French change
   did not override:** Sleep/Snooze keep Microsoft parity («Mettre en veille»,
   «Désactivé temporairement», FRCA-T1) rather than French's «pause», and the
   vehicle directions keep Microsoft's «Voyageant vers le nord» /
   «Se déplaçant vers l'est» rather than French's «Vous vous déplacez» (rule 1).
   Microsoft's capital in «vers le Nord» was an error, though, and FR-D1 fixed it.
   *(2026-12-29: Dave approved dropping Microsoft's «Vers le nord» for `directions_facing_*` and
   `directions_along_facing_*`. It is spoken when standing still but was heard as moving, so it is now
   «Face au nord», as in French.)*

**Rule for future passes:** translate fr first, then derive fr_CA by the
layer above. Don't translate fr_CA independently, or the two drift apart
again. Open French questions (FR-T1 callout, FR-T2 waypoint/landmark, FR-G1
dead end) now apply to both, and should be decided once for both.

Applied 2026-09-25: 277 + 3 units uploaded and verified live. Held back:
`faq_sleep_mode_battery_answer` and `faq_snooze_mode_battery_answer` (their
paragraph breaks differ from Microsoft's; the snooze one is re-flagged by
the English button-name fix anyway), and `confect_name_to` /
`confect_name_to_via`, which keep fr_CA's «vers» because French's «à» is
the FR-G1 defect.

## Rules

### FRCA-T1 — Sleep and Snooze statuses are both «En veille» (`confirmed` fixed 2026-09-25)

**Fixed 2026-09-25:** `sleep_snoozing` restored to Microsoft's «Désactivé temporairement» (C14 parity), which also ends the collision.

`sleep_sleeping` and `sleep_snoozing` are both «En veille». The user can't
tell whether Soundscape will wake by itself. This is the same kind of
collision as Serbian SR-T1. Microsoft had «Désactivé temporairement» for
Snooze. Something like «En veille automatique» / «En pause jusqu'au
départ» is needed.

### FRCA-G1 — «vers impasse» (`agreed` defect; «%1$s sans issue» applied 2026-10-20, wording `unconfirmed`)

**2026-10-20:** follows French FR-G1 (JMB): `confect_name_to_dead_end` «%1$s sans issue», `_via` «%1$s sans issue via %2$s». fr_CA's `osm_path` is «Sentier», so it says «Sentier sans issue». Quebec road signs also use «Cul-de-sac», so it's questionnaire Q3. `confect_name_to` keeps fr_CA's «vers».

**2026-09-30:** dead ends now have their own template (C21), which says «%1$s {fr:vers une impasse}», keeping fr_CA's «vers». French chose «menant à une impasse». The questionnaire (Q3) mentions both.

«%1$s vers %2$s» gives «Sentier vers impasse», with no article. The same fix
as FR-G1: «une impasse».

### FRCA-R1 — «Vous êtes prêt!» is masculine (`unconfirmed`)

Microsoft's «La configuration est terminée.» was neutral (C15).

### FRCA-S1 — Typography (`unconfirmed`, cosmetic)

«Vous êtes prêt!» has no space before «!». That's correct Québec usage and
differs from fr, where a thin space is used. Don't "fix" it from `fr.md`.

## Rejected

Nothing yet.

## Open questions

Numbered as on the questionnaire.

1. «annonce» (Callout), «étape» (Waypoint), «intersection» (Intersection): all
   carried over from French. Right for Quebec?
2. Beacon «balise sonore», «balise» once named or with an action: natural? Also from French, AI-only. Microsoft's fr-CA said «balise audio».
3. «Sentier sans issue» (French's choice, 2026-10-20), or «cul-de-sac»? (FRCA-G1)
4. «Tout est prêt!» instead of «Vous êtes prêt!»? (FRCA-R1)
5. Articles now added before street names («sur la rue Sainte-Catherine», «le long
   du boulevard Saint-Laurent»). Right for Quebec? (FR-G2)
6. **The four detail levels** (Détaillé / Simplifié / Essentiel / Silencieux, «Essentiel» from French FR-L1 as revised 2026-10-19): distinct by ear, in the right order?
7. **Sleep/Snooze (FRCA-T1):** keep Microsoft's «Mettre en veille» / «Sortir de veille quand je m’éloigne», or take French's «Mettre en pause» / «Reprendre au déplacement»? The French reviewer found «Reprendre quand je pars» too long; the Microsoft label is longer still.
8. Gender-free wording (C15/C28), carried over from French 2026-12-05: «Réinitialiser les réglages?», «Quand vous souhaitez arrêter la balise sonore…», «la direction à laquelle vous faites face». Natural? (French round-5 Q3 asks the same.)
9. `osm_pharmacy` and `osm_drugstore` are both «Pharmacie» (left: likely right for Quebec, but indistinguishable by ear); `osm_chemist` is now «Parapharmacie» from French. Right for Quebec?
10. `osm_bus_stop` «Arrêt de bus»: Quebec usage is «arrêt d’autobus». Change? (heard on the test farm 2027-01-02)
11. Anything else.

## Provenance

**2024-12 — Microsoft baseline** (`fr-CA.lproj`). **2025 → 2026 — AI passes**,
which moved the core terms (see the table above). **2026-09-24 — corpus
sweep.** Nothing uploaded.

**2026-09-25 — Sleep/Snooze iOS parity (Dave's decision, C14).** `sleep_snoozing` «En veille» → «Désactivé temporairement».

**2026-09-25 — Microsoft drift pass (C14): on hold.** Dave asked to re-examine fr_CA before anything is applied: 24 restores, 1 fix («de annonces» → «d'annonces») and three whole-language term questions (waypoint «cheminement», callout «annonce», beacon «audio»). Nothing uploaded.

**2026-09-25 — rebuilt on the French baseline (Dave's decision).** 277 interface strings uploaded (54 Microsoft fr-CA restores, 223 our French + Canadian layer), plus 3 «balise audio» → «balise sonore». All verified live. This supersedes the drift-pass rows that were on hold.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** The unit-symbol plurals had empty slots, now filled. `osm_dock` → «Bassin portuaire». FR-T2 is still open. Uploaded live.

**2026-09-29 — Full review of all 1586 units, 13 fixes uploaded.** Checked against the French review of the same day. 1487 units match fr apart from the Canadian layer, which is applied everywhere. Of the 99 real differences, nearly all are Microsoft fr-CA wording, kept under rule 1: «Voyageant vers le Nord» / «Vers le Nord» next to «Se déplaçant vers l'est» / «Face à l'est», «Forum Aux Questions», «Démarrer un Itinéraire», «%1$s tout près». The inconsistent direction phrasing is Microsoft's and sits with FR-S2. 12 fixes carry today's French fixes across, because fr_CA had the same defects: quadrants, facing, wayfinding skills, «rues commerçantes», «commerce devant lequel je passe?», `osm_subway_named`, the two entrance templates → «{fr:de %1$s}» (C18), «notification spatiale», «annoncée» + *Terminé*, *Réactiver le son de la balise*, «libres». `callouts_panel_title` was already Microsoft fr-CA's «Écouter mon environnement». One fix is fr_CA's own: `osm_ferry_terminal_named` «%1$s terminal de ferry» → «Terminal de traversier %1$s» (word order, and matches `osm_tag_ferry_terminal_named`). `osm_drugstore` «Pharmacie» (same as pharmacy) was left as normal Québec usage. Uploaded with `--skip-validate`; all 13 re-fetched and matched exactly.

**2026-09-30 — French reviewer's decisions carried over (Dave's request).** 119 strings. 81 were identical to the pre-change French, allowing for the Canadian layer, and took the new French plus the layer. 38 had Canadian or Microsoft wording of their own (or were new dead-end templates), and had the terms changed in place: annonce, croisement, étape (with agreement written by hand), balise sonore in full. The Siri help keeps the group word «Soundscape balise», and the stop phrase becomes «Soundscape arrête la balise sonore»: fr-CA has no phrase file of its own and falls back to fr.lproj. Not carried over: Sleep/Snooze (FRCA-T1) and the vehicle-direction wording (rule 1). The Siri catalog was regenerated from these strings, which also restores «Annonce» and «Étape suivante» there.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 22 flagged, 19 applied in `4536820a1`. Findings: `translations/review/2026-09-30-all-languages/fr_CA-findings.json`.
Most serious fixed:
- `faq_use_with_wayfinding_apps_answer`: «vous entendez des itinéraires provenant de votre application» says 'you hear routes from', not walking directions;
- `directions_generic_train`: Substituted as a way name into «{fr:de %1$s}» / «{fr:Sur %1$s}» templates;
- `directions_generic_tram`: Same defect as directions_generic_train: «le tram» gives «de le tram» inside {fr:de …} templates;
Held for a person: `first_launch_prompt_title` (reviewer: Open question).
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).
- `f4fd7a092`: `relative_degrees_direction` is a plural now, and this language's forms differ by angle (C25).

**2026-10-01 — French round-2 decisions carried over.** 41 strings: «Essentiel» → «Minimal» (7) and the relaxed «balise» rule (34), changed in place on fr_CA's own text. For the 35 that matched the old French, the result equals the new French plus the Canadian layer (checked). Not carried over: «Reprendre au déplacement» (FRCA-T1 keeps Microsoft's Sleep wording); asked as questionnaire Q7 instead. Siri catalog regenerated.

**2026-10-01 — release notes rebuilt (C26).** `docs/release-notes.fr-CA.md` still said «notification», «intersection», «point de repère» and «Essentiel». It was rebuilt from the fr notes plus the Canadian layer, with Microsoft's labels (*Renseignements supplémentaires*, *Sortir de veille quand je m’éloigne*), and «autobus»/«tramway» kept in prose.

**2026-10-20 — French round-3/4 decisions carried over (Dave's request).** 70 strings. 33 matched the old French plus the Canadian layer exactly and took the new French plus the layer; the rest were changed in place on fr_CA's own text: «intersection» (FR-I1), «Essentiel» (FR-L1), «Placer la balise sonore» and the texts quoting it (FR-B3), «%1$s sans issue» (FR-G1), and lowercase compass points (FR-D1), which also covers Microsoft's 24 «Voyageant vers le Nord» / «Vers le Nord» strings. Not carried over: French's Sleep/Snooze changes («Reprendre», «En pause à l’arrêt»), since FRCA-T1 keeps Microsoft's wording. Siri catalog regenerated; `docs/release-notes.fr-CA.md` and the questionnaire (Q1, Q2, Q3, Q6) updated to match.

**2026-12-05 — French 2026-12-04 review carried over (Dave's request), no speaker involved.** 27 strings in `b00ab9e6e`. 21 still matched the old French plus the Canadian layer and took the new French plus the layer: gender-free rewrites (asked as Q8), «Placement de la balise sonore» (FR-B3), «déplacements», «indique», English credit link text, and the place types trade, garages, chemist «Parapharmacie» (was «Pharmacie», asked as Q9), pelote basque and three bracketed glosses. Six adapted to fr_CA's own text: `osm_bowls` was English «Bowls» → «Jeu de boules sur gazon» (`osm_pitch_bowls` is «Boulingrin»), `osm_9pin` «Quilles (9 quilles)» → «Bowling à 9 quilles» like 10-pin, `osm_weir` «Barrage» (= dam) → «Déversoir», `osm_climbing_adventure` «Parcours aventure», `tour_stop_beacon` keeps Microsoft's «Arrêter l’Itinéraire», and the iOS voices help uses Apple's fr-CA labels («Lire et énoncer», before iOS 26 «Contenu prononcé»; *Améliorées* was already right). Kept as Quebec usage (rule 3): «Magasin d'alcool», «Bureau de préparation de déclarations de revenus», «Magasin de variétés», «Bourg», «Capsules de couchage», «Poste de sauveteurs», «Tour de communications», «Passage type Kent». All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track` stays «Piste» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Chemin de terre» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — `markers_annotation`, no speaker involved.** Microsoft's «Annotation» dates from before the English changed to "Additional notes" → «Notes supplémentaires», as in French and in this language's own hint. Don't restore it (C14, check 2). `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 32 flagged, 31 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_folly` «Fabrique» is heard as a factory → «Folie architecturale»; `osm_covered_pavilion` was the same as Kiosk → «Pavillon couvert»; `osm_raceway` was nearly the same as Running Track → «Circuit de course».
- `osm_kiln` was any oven → «Four à céramique»; `osm_rc_car` was the car itself → «Piste de voitures télécommandées»; `osm_contact_line` → «Caténaire»; `osm_health_food` was the food → French's «Magasin d'aliments naturels»; `osm_fire_flapper` was a whole phrase → French's «Batte anti-feu».
- Glosses in brackets, which are read aloud, removed from `osm_wayside_shrine`, `osm_baby_hatch` and `osm_multi` («Installation polyvalente»).
- `settings_voice_command_listening_prompt_description` did not say what is announced → «Annonce que l’appli écoute …».

Canadian layer applied where it was missed: no space before ? and ; (`contact_support_recording_title`, `settings_head_tracking_description_android`), «appli de messagerie» and «courriel» (`help_offline_import_description`, `help_offline_share_description`), «arrêt d’autobus» in prose (`callouts_verbosity_description`, `tour_create_marker_started`); the label `osm_bus_stop` stays «Arrêt de bus». Also changed: `location_detail_exit_full_screen_hint` (a label, so a capital), `menu_manage_locale` «Langue et région», `osm_water` «Plan d'eau», `osm_block`, `osm_religion`, `osm_jersey_barrier` «Glissière en béton», `osm_unmanaged_crossing` «Passage pour piétons sans feux», `osm_pylon`, `osm_pavillion` «Pavillon sportif», `osm_ambulance_station`, and climbing, estate agent and shoe shop names that differed for the same English.

French still has the old wording for several of these («Paramètres régionaux», «Piste de course», «Fabrique», «Four», «Pylône», «Eau»…), so the two differ until French is reviewed. «paramètres de l’appli» is Microsoft's and French's wording, and was left.

Left for a person: `terms_of_use_message` lacks the English emphasis (asterisks); legal text.

**2026-12-28 — motorway exits, no speaker involved.** `directions_junction_with_ref` and `directions_junction_with_ref_and_name` always follow a preposition, and had no article: «à Sortie 12» → «la sortie …», giving «à la sortie 12». Same as French. AI choice, `unconfirmed`.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Point d'accès» → «Point de localisation d'urgence»
- `osm_sun_protection` «Magasin de protection solaire» → «Installateur de stores et d'auvents»
- `osm_coffee` «Café» → «Boutique de café»
- `osm_diving` «Plongée» → «Plongeon»
- `osm_fireplace` «Cheminée» → «Magasin de foyers»
- `osm_craft` «Magasin d'artisanat» → «Magasin de loisirs créatifs»
- `osm_insulation` «Isolation» → «Entreprise d'isolation»
- `osm_airfield` «Aérodrome» → «Aérodrome militaire»
- `osm_transit` «Ligne de transport en commun» → «Ligne de tramway ou de métro»
- `osm_navigationaid` «Aide à la navigation» → «Aide à la navigation aérienne»
- `osm_training_area` «Zone d'entraînement» → «Zone d'entraînement militaire»
- `osm_signal` «Signal» → «Signal ferroviaire»
- `osm_energy` «Compagnie d'énergie» → «Magasin d'équipement énergétique»
- `osm_beach_resort` «Station balnéaire» → «Plage aménagée»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_dormitory` «Dortoir» → «Résidence étudiante». Dortoir is a single room with many beds, which the comment rules out.
- `osm_sally_port` «Porte de sortie sécurisée» → «Entrée sécurisée». Porte de sortie says exit, but this is a controlled entrance.
- `osm_horse_stile` «Passage pour chevaux» → «Barrière basse pour chevaux». Passage pour chevaux is heard as a horse crossing, which the comment rules out, and hides that there is a barrier to step over.
- `osm_monitoring_station` «Station de surveillance» → «Station de mesure». Station de surveillance is heard as a security post; this station measures air, weather or water.
- `osm_transformer_tower` «Pylône transformateur» → «Tour de transformateur». Pylône is a power-line pylon (osm_pylon); this is a small tall building housing a transformer.
- `osm_sport` «Équipement sportif» → «Installation sportive». Équipement sportif is heard in Quebec as sports gear, not a sports venue.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Surveillance» → «Caméra de surveillance»
- `osm_handicraft` «Boutique d'artisanat» → «Atelier d'artisanat»
- `osm_range` «Champ de tir» → «Champ de tir militaire»
- `osm_apartment` «Appartement» → «Appartement de vacances»
- `osm_covered_pavilion` «Pavillon couvert» → «Auvent»
- `osm_multi` «Installation polyvalente» → «Installation multisports»
- `osm_turntable` «Plaque tournante» → «Plaque tournante ferroviaire»
- `osm_forestry` «Foresterie» → «Bureau forestier»
- `osm_educational_institution` «Établissement d'enseignement» → «Bureau d'un organisme d'enseignement»
- `osm_free_flying` «Vol libre» → «Site de parapente»
- `osm_vacant` «Local inoccupé» → «Local commercial vacant»
- `osm_terminal` «Terminal» → «Aérogare»
- `osm_games` «Boutique de jeux» → «Boutique de jeux de société»
- `osm_jeweller` «Bijouterie» → «Atelier de bijouterie»
- `osm_retail` «Commerce de détail» → «Bâtiment de commerces»
- `osm_music` «Magasin de musique» → «Disquaire»
- `osm_beacon` «Balise» → «Balise maritime»
- `osm_art` «Boutique d'art» → «Marchand d'art»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Portillon de type Hampshire» → «Barrière en fil de fer».
- `osm_bollard` «Borne» → «Bollard». Borne is also a milestone, charging point or information terminal; bollard is the Quebec word for this obstacle.
- `osm_swing_gate` «Portail battant» → «Barrière pivotante».

**2026-12-29 — "to" says that the path arrives (C10, Dave's point), no speaker involved.** «vers» can mean only "towards". «menant à» is what French says. «vers» had been kept because «à» needs an article, which the {fr:…} marker now supplies. All `unconfirmed`. `directions_towards_settlement` does mean "towards" and is unchanged.
- `confect_name_to` «%1$s {fr:vers %2$s}» → «%1$s menant {fr:à %2$s}»
- `confect_name_to_via` «%1$s {fr:vers %2$s} via %3$s» → «%1$s menant {fr:à %2$s} via %3$s»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Robinet d'eau potable» → «Robinet d'eau»
- `osm_works` «Site industriel» → «Usine»
- `osm_stand_builder` «Constructeur de stands» → «Constructeur de stands d'exposition»
- `osm_ses_station` «Station des services d'urgence» → «Poste de la sécurité civile»
- `osm_public` «Équipement public» → «Bâtiment public»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_apartments` «Appartements» → «Immeuble d'appartements»

**2026-12-29 — map names carried over from the French review, no speaker involved.** All `unconfirmed`. Two French changes were left out on purpose: «Clinique» is the usual Quebec word for a medical centre without beds, and «Réservoir» for a body of stored water (réservoir Manicouagan).
- `osm_brewery` «Brasserie» → «Brasserie artisanale»
- `osm_pitch_cycling` «Piste cycliste» → «Piste de course cycliste»
- `osm_painter` «Peintre» → «Peintre en bâtiment»
- `osm_builder` «Constructeur» → «Entrepreneur en construction»
- `osm_kent_carriage_gap` «Passage type Kent» → «Passage pour attelages»
- `osm_kneipp_water_cure` «Cure Kneipp» → «Bassin Kneipp»
- `osm_aircraft` «Aéronef» → «Avion historique»
- `osm_station` «Station» → «Gare»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_garage` «Garage» → «Garage privé»
- `osm_barracks` «Caserne» → «Caserne militaire»
- `osm_danger_area` «Zone dangereuse» → «Zone de danger militaire»
- `osm_kindergarten` «Maternelle» → «Prématernelle»
- `osm_sewing` «Mercerie» → «Magasin d'articles de couture»
- `osm_wine` «Cave à vin» → «Magasin de vins»
- `osm_football` «Soccer» → «Soccer ou football»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_transit_stop_with_landmark` (and 10 like it): «%1$s près {fr:de %2$s}» → «%1$s, près {fr:de %2$s}». Heard as: the direction is near Book World (eastbound is lost).
- `directions_facing_n` (and 11 like it): «Vers le nord» → «Face au nord». Heard as: moving north along Main Street.
- `relative_left_right_direction_left` (and 1 like it): «Gauche» → «À gauche». Heard as: a bare label "Left" / "Right"; «Droite» can also be "straight".
- `confect_name_joins`: «%1$s qui rejoint %2$s et %3$s» → «%1$s {fr:entre %2$s} {fr:et %3$s}». Heard as: the road that meets up with "Parking area" and Station Road.
- `osm_lawyer`: «Avocat» → «Cabinet d'avocats». Heard as: a lawyer (a person), or an avocado.
- `osm_car_wash`: «Station de lavage automobile» → «Lave-auto». Heard as: a technical or European name for a car wash.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_away_from_settlement`: «en s’éloignant {fr:de %1$s}, à %2$s derrière vous» → «en vous éloignant {fr:de %1$s}, à %2$s derrière vous». Heard as: someone moving away from Cumbernauld, 1.3 km behind me.
- `osm_laundry`: «Laverie» → «Buanderie». Heard as: a laundromat, in European French.
- `confect_name_no_access_gate` (and 1 like it): «Barrière à accès interdit» → «Barrière, accès interdit». Heard as: a gate "with forbidden access".
- `action_beacon_started` (and 3 like it): «Balise sonore définie sur %1$s» → «Balise sonore placée sur %1$s». Heard as: sound beacon "defined on" the library.
