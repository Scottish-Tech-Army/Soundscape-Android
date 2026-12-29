# Greek (el) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional el-GR localisation (C14). 215 of 359 shared keys still verbatim, 21 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | Formal plural («Είστε έτοιμοι!»), `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

A Microsoft baseline. There is no `el.lproj`, so the Siri phrases stay in
English (PL-C1). The formal plural «Είστε έτοιμοι!» is Microsoft's and
gender-neutral enough. There is one VoiceOver defect (EL-B1). Questions:
`docs/translation-questions/questions-el.md` (Q1…Q7).

## Glossary

| English | Greek | Status | Note |
|---|---|---|---|
| Callout | επεξήγηση | `confirmed` | Microsoft ("explanation"). Ask once |
| Audio Beacon | ηχητικό σήμα | `confirmed` | Microsoft |
| Marker | δείκτης | `confirmed` | Microsoft |
| Waypoint | σημείο πορείας | `confirmed` | Microsoft |
| Intersection | διασταύρωση | `confirmed` | Microsoft |
| Sleep / Snooze | αναστολή λειτουργίας ; αναβολή | `confirmed` | Microsoft |
| Detailed / Simplified / Essential / Silent | Λεπτομερές / Απλοποιημένο / Βασικό / Σιωπηλό | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Λεπτομερές / Ισορροπημένο / Ήσυχο / Σιωπηλό |
| dead end | αδιέξοδο | `unconfirmed` | AI. «%1$s προς αδιέξοδο» reads acceptably |

## Rules

### EL-B1 — «για να» needs a subjunctive (`agreed` defect, `unconfirmed` wording)

`talkback_double_tap_template` «Πατήστε δύο φορές για να %1$s» needs the
subjunctive («για να θέσετε σε σίγαση»), but 28 of the 43 hints are
imperatives («θέστε σε σίγαση», «μετακινηθείτε»). A few are already
subjunctive («σας καθοδηγήσει»), so the hints are mixed. A **template fix
alone** (C13) would be «Πατήστε δύο φορές: %1$s», which reads correctly with
imperatives but oddly with the subjunctive ones. That's the rare case where
the hints themselves need aligning, and they should become imperatives,
which also suit Android TalkBack's own phrasing. Ask first.

### EL-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

## Rejected

Nothing yet.

## Open questions

1. VoiceOver: «Πατήστε δύο φορές: θέστε σε σίγαση το ηχητικό σήμα»? (EL-B1) `settings_reset_button_hint` mixes both forms («επαναφέρετε … και να επανεκκινήσετε») and waits on this.
2. Callout «επεξήγηση»: natural for a short spoken description?
3. The four detail levels (Λεπτομερές / Απλοποιημένο / Βασικό / Σιωπηλό), renamed 2026-09-30 (C22): clear by ear? Better names for the middle two?
4. Snooze «αναβολή»: clear?
5. Clock-face directions: the hours are words since 2026-12-29 («στη μία η ώρα», «στις τρεις η ώρα»; AI choice). Natural, or plain «στις τρεις»? (C20)
6. **Junctions** (`directions_junction_with_ref*`, `directions_on_road_at_junction`, `directions_at_junction_inline`): «Στην M8 στον κόμβο 2, Robroyston» since 2026-12-04 (AI choice; was «σε Κόμβος 2»). Natural? «κόμβος» or «έξοδος» for a numbered motorway exit?
7. Anything else.

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`el-GR.lproj`). **2025 → 2026 —
AI passes.** **2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-25 — Sleep/Snooze iOS parity (Dave's decision, C14).** `sleep_snoozing` «Σε λειτουργία αναβολής» → Microsoft's «Σε αναβολή».

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 10 were restored to Microsoft's wording and 8 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 10 uploaded and verified live.

**2026-09-25 — truncation repaired (C16).** `faq_battery_impact_answer`, `faq_background_battery_impact_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 25 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `osm_platform` → «Πλατφόρμα σταθμού», `osm_dock` → «Δεξαμενή» (both had been «Αποβάθρα»), `osm_pavillion` → «Κιόσκι». Full stops removed where the English has none. Uploaded live.

**2026-09-29 — Full review of all 1586 units, 26 fixes uploaded.** The Weblate log shows no human Greek edits. The hints (EL-B1) were left for the reviewer. Fixed:
- **Microsoft's «αντιμετωπίζετε»** ('you confront') for "facing" → «κοιτάτε» in 4 help strings.
- **`faq_supported_phones_answer`:** a stale Android-only sentence, now with iOS 16 (C16).
- **`faq_battery_impact_answer`:** «Το μεγαλύτερο πρόγραμμα κατανάλωσης» → «Η μεγαλύτερη κατανάλωση».
- **English word order in 4 named-place templates:** «Σιδηροδρομικός σταθμός %1$s» etc.
- **`preview_include_unnamed_roads_title`:** «Δρόμοι χωρίς όνομα».
- **Typos:** «ένα ηχητικό σήμα», «επωφεληθώ», «Πώς», «τοποθετημένο».
- **Agreement:** «τους προσεγγίζετε».
- **`markers_marker_created`:** «Ο δείκτης δημιουργήθηκε».
- **Road templates:** «Στη %1$s» → «Στην %1$s» (4), matching `street_description_*`.
- **`menu_audio_tutorial`:** «Καθοδηγούμενος οδηγός».
- **Formatting:** *…* restored in `help_text_routes_content_how_1`; three stray capitals.

Uploaded with `--skip-validate`; all 26 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 50 flagged, 44 applied in `5a97d3d65`. Findings: `translations/review/2026-09-30-all-languages/el-findings.json`.
Most serious fixed:
- `help_text_destination_beacons_what`: "can be muted or unmuted on the home screen" became "can be on mute or not, on the home screen": it no longer says the user can do it there.
- `help_text_automatic_callouts_when_3`: Reads as if the app informs you "manually, by tapping": the tapping is the user's, not the app's.
- `faq_use_with_wayfinding_apps_answer`: Drops "turn-by-turn", so it says Soundscape is not a navigation app at all;
Held for a person: `ui_menu_hint` (reviewer: open question). The two `osm_tag_ferry_terminal*` strings were made consistent with `osm_ferry_terminal*` («Τερματικός σταθμός φέρι», dropping «μποτ») later the same day.

**2026-11-27 — unnamed train/tram line (C30), left for a speaker.** `directions_generic_train` / `directions_generic_tram` still name the vehicle: the templates carry their own article and case («Στην %1$s», «κατά μήκος της %1$s»), so no one noun fits both.

**2026-12-04 — five-string check across all languages, no speaker involved.** `settings_keep_value` / `settings_use_value` were nouns («Διατήρηση», «Χρήση»); now «διατηρήσετε» / «χρησιμοποιήσετε» to fit today's «για να» template (`0172f7236`). If EL-B1 settles on imperatives, they change with the other hints.

**2026-12-04 — full review (1697 units), no speaker involved.** 24 flagged, 22 applied in `e34969458`. Junction callouts said «σε Κόμβος 15»: the junction strings are now accusative («κόμβο %1$s») and both templates use «στον» (Q6). English glosses in brackets the screen reader read aloud are gone (`osm_stile`, `osm_horse_stile`, `osm_10pin`, `osm_9pin`), the headphones FAQ no longer calques "will do", and mistranslated OSM types are fixed (garages, trade shop, signal, orienteering, beach volleyball, builder, village green), plus two accents and four stray capitals. Held: `settings_reset_button_hint` (EL-B1, Q1); «Enhanced» in `help_config_voices_content_ios`, which needs the Greek iOS label («Βελτιωμένη»?) checked on a device.

**2026-12-28 — `osm_track`, no speaker involved.** «Πίστα» → «Χωματόδρομος». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was a racing track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 35 flagged, 32 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `osm_pitch_running` «Διάδρομος τρεξίματος» is a treadmill → «Πίστα τρεξίματος».
- `first_launch_welcome_description` «με εμπιστοσύνη» (Microsoft's) is trust in someone → «με σιγουριά». Don't restore it under C14: it fails check 4.
- `legacy_migration_complete` had a neuter adjective for masculine and feminine nouns → «έτοιμοι».
- `settings_mix_audio_description` «θα παύουν» ("will cease to exist") → «θα μπαίνουν σε παύση».
- `osm_tax` → «Φοροτεχνικό γραφείο»; `osm_lift_gate` → «Μπάρα εισόδου»; `osm_beauty` was the cosmetics shop → «Ινστιτούτο αισθητικής»; `osm_contact_line` → «Εναέρια γραμμή τροφοδοσίας».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.

Words made consistent: service road «βοηθητικός δρόμος», holding the phone flat «οριζόντια», «διαδίκτυο». Also changed: `route_beacon_progress` (no article), `osm_services` «Σταθμός εξυπηρέτησης αυτοκινητιστών», `osm_reservoir`, `osm_airfield`, `osm_games`, `osm_dormitory`, `osm_dressmaker`, `osm_water`, `osm_block`, `osm_religion`, `osm_unmanaged_crossing`, and convenience shop, swimming, paragliding and estate agent names that differed for the same English.

Kept as Microsoft's: `osm_telephone`.

Left for a speaker: `osm_dock` «Δεξαμενή» is also a tank («Προβλήτα»?); `osm_pavillion` «Κιόσκι» is a kiosk, but a sports pavilion is meant; `osm_chemist` is «Φαρμακείο», the same as the pharmacy.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Σημείο πρόσβασης» → «Σημείο αναφοράς έκτακτης ανάγκης»
- `osm_sun_protection` «Κατάστημα αντηλιακών» → «Κατάστημα τεντών»
- `osm_coffee` «Καφετέρια» → «Καφεκοπτείο»
- `osm_diving` «Καταδύσεις» → «Καταδύσεις από βατήρα»
- `osm_fireplace` «Τζάκι» → «Κατάστημα τζακιών»
- `osm_craft` «Κατάστημα χειροτεχνίας» → «Κατάστημα υλικών χειροτεχνίας»
- `osm_chemist` «Φαρμακείο» → «Κατάστημα ειδών περιποίησης»
- `osm_rigger` «Τεχνικός ανάρτησης εξοπλισμού» → «Τεχνίτης ξαρτιών ιστιοφόρων»
- `osm_insulation` «Μόνωση» → «Εταιρεία μονώσεων»
- `osm_airfield` «Μικρό αεροδρόμιο» → «Στρατιωτικό αεροδρόμιο»
- `osm_transit` «Διαδρομή συγκοινωνίας» → «Γραμμή τραμ ή μετρό»
- `osm_navigationaid` «Βοήθημα ναυσιπλοΐας» → «Βοήθημα αεροναυτιλίας»
- `osm_training_area` «Περιοχή εκπαίδευσης» → «Πεδίο στρατιωτικών ασκήσεων»
- `osm_signal` «Σηματοδότης» → «Σιδηροδρομικός σηματοδότης»
- `osm_energy` «Εταιρεία ενέργειας» → «Κατάστημα ενεργειακών συστημάτων»
- `osm_beach_resort` «Παραθαλάσσιο θέρετρο» → «Οργανωμένη παραλία»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `stationary_on_way` «Χωρίς κίνηση στην %1$s» → «Στέκεστε στην %1$s». «Χωρίς κίνηση» is the everyday phrase for "no traffic", so it describes the road, not the user standing still.
- `osm_covered_pavilion` «Σκεπαστό περίπτερο» → «Σκεπαστός χώρος». «Περίπτερο» is heard as a street kiosk that sells things; this is only a roof on posts.
- `osm_games` «Κατάστημα επιτραπέζιων και βιντεοπαιχνιδιών» → «Κατάστημα επιτραπέζιων παιχνιδιών». Adds video games, which the comment rules out and which have their own name.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Σύστημα επιτήρησης» → «Κάμερα παρακολούθησης»
- `osm_handicraft` «Κατάστημα χειροτεχνίας» → «Εργαστήριο χειροτεχνίας»
- `osm_range` «Πεδίο βολής» → «Στρατιωτικό πεδίο βολής»
- `osm_apartment` «Διαμέρισμα» → «Διαμέρισμα διακοπών»
- `osm_chalet` «Σαλέ» → «Εξοχικό σπίτι»
- `osm_multi` «Πολυχρηστική εγκατάσταση» → «Χώρος πολλαπλών αθλημάτων»
- `osm_turntable` «Περιστρεφόμενη πλατφόρμα» → «Περιστροφική πλατφόρμα τρένων»
- `osm_forestry` «Δασοπονία» → «Δασαρχείο»
- `osm_climbing_adventure` «Πάρκο αναρρίχησης» → «Πάρκο περιπέτειας»
- `osm_educational_institution` «Εκπαιδευτικό ίδρυμα» → «Γραφείο εκπαιδευτικού οργανισμού»
- `osm_free_flying` «Ελεύθερη πτήση» → «Χώρος παραπέντε»
- `osm_vacant` «Κενό ακίνητο» → «Κενό κατάστημα»
- `osm_terminal` «Τερματικός σταθμός» → «Τερματικός σταθμός αεροδρομίου»
- `osm_jeweller` «Κοσμηματοπωλείο» → «Εργαστήριο κοσμημάτων»
- `osm_retail` «Κατάστημα λιανικής» → «Κτίριο καταστημάτων»
- `osm_music` «Μουσικό κατάστημα» → «Δισκοπωλείο»
- `osm_art` «Κατάστημα τέχνης» → «Κατάστημα έργων τέχνης»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Πύλη τύπου Hampshire» → «Συρμάτινη πύλη».
- `osm_swing_gate` «Ανοιγόμενη πύλη» → «Περιστρεφόμενη μπάρα».
- `osm_horse_stile` «Σκάλα σε φράχτη για άλογα» → «Χαμηλό εμπόδιο που περνούν τα άλογα».
- `osm_cattle_grid` «Πλέγμα για αγελάδες» → «Σχάρα παρεμπόδισης ζώων». "Mesh for cows" sounds like a fence, not a grid of bars in the ground that is uneven to walk on.
- `confect_name_to_via` «%1$s προς %2$s μέσω %3$s» → «%1$s με %3$s προς %2$s». «Μέσω» needs the genitive but the word is filled in unchanged («μέσω Σκαλιά»); «με» fits the unchanged form.
- `confect_name_via` «%1$s μέσω %2$s» → «%1$s με %2$s». «Μέσω» needs the genitive but the word is filled in unchanged («μέσω Σκαλιά»); «με» fits the unchanged form.
- `confect_name_to_dead_end_via` «%1$s προς αδιέξοδο μέσω %2$s» → «%1$s με %2$s προς αδιέξοδο». «Μέσω» needs the genitive but the word is filled in unchanged («μέσω Γέφυρα»); «με» fits the unchanged form.
- `confect_name_to_locked_gate_via` «%1$s προς κλειδωμένη πύλη μέσω %2$s» → «%1$s με %2$s προς κλειδωμένη πύλη». «Μέσω» needs the genitive but the word is filled in unchanged («μέσω Γέφυρα»); «με» fits the unchanged form.
- `confect_name_to_no_access_gate_via` «%1$s προς πύλη με απαγόρευση εισόδου μέσω %2$s» → «%1$s με %2$s προς πύλη με απαγόρευση εισόδου». «Μέσω» needs the genitive but the word is filled in unchanged («μέσω Γέφυρα»); «με» fits the unchanged form.

**2026-12-29 — "to" and "via" made exact (Dave's point, C10), no speaker involved.** «με» ("with") didn't say that it is on the way. The app's own words are the same in the accusative, so they fit after «από». All `unconfirmed`.
- `confect_name_to_via` «%1$s με %3$s προς %2$s» → «%1$s προς %2$s, περνώντας από %3$s»
- `confect_name_via` «%1$s με %2$s» → «%1$s περνώντας από %2$s»
- `confect_name_to_dead_end_via` «%1$s με %2$s προς αδιέξοδο» → «%1$s προς αδιέξοδο, περνώντας από %2$s»
- `confect_name_to_locked_gate_via` «%1$s με %2$s προς κλειδωμένη πύλη» → «%1$s προς κλειδωμένη πύλη, περνώντας από %2$s»
- `confect_name_to_no_access_gate_via` «%1$s με %2$s προς πύλη με απαγόρευση εισόδου» → «%1$s προς πύλη με απαγόρευση εισόδου, περνώντας από %2$s»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_watering_place` «Σημείο ποτίσματος» → «Ποτίστρα ζώων»
- `osm_works` «Βιομηχανικές εγκαταστάσεις» → «Εργοστάσιο»
- `osm_public` «Δημόσια εγκατάσταση» → «Δημόσιο κτίριο»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Τοποθεσία πυρηνικής έκρηξης» → «Τοποθεσία πυρηνικών δοκιμών»
- `osm_apartments` «Διαμερίσματα» → «Πολυκατοικία»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_beverages` «Κατάστημα ποτών» → «Κατάστημα αναψυκτικών και ποτών»
- `osm_clinic` «Κλινική» → «Πολυϊατρείο»
- `osm_bunker` «Καταφύγιο» → «Στρατιωτικό καταφύγιο»
- `osm_repair` «Συνεργείο επισκευών» → «Κατάστημα επισκευών»
- `osm_doityourself` «Κατάστημα ειδών για το σπίτι (DIY)» → «Κατάστημα ειδών μαστορέματος»
- `osm_bunker_silo` «Σιλό αποθήκευσης (bunker)» → «Οριζόντιο σιλό ζωοτροφών»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `osm_pier` (and 1 like it): «Αποβάθρα» → «Προβλήτα». Heard as: pier: a train platform; platform: a raised deck.
- `directions_name_is_currently` (and 1 like it): «%1$s βρίσκεται αυτή τη στιγμή %2$s.» → «%1$s απέχει αυτή τη στιγμή %2$s.». Heard as: X is located at this moment 40 metres.
- `intersection_approaching_intersection_distance` (and 1 like it): «Διασταύρωση σε απόσταση %1$s» → «Διασταύρωση σε %1$s». Heard as: junction at a distance of 10 metres, with the wrong case on "metres".
- `relative_clock_direction` (and 12 like it): «στις %1$s η ώρα» → «%1$s η ώρα». Heard as: at (plural) 1 o'clock.

Left for a speaker, or for code:
- Not a wording fault: «Στην Μονοπάτι» and «Στην Δρόμος» have the wrong gender when the way has no name. It needs a marker in code (C18).

**2026-12-29 — articles before roads are chosen in code (C18), no speaker involved.** The article agrees with the road word: «Στον δρόμο που…», «Στο μονοπάτι προς…», «Στο τραμ». This closes the «Στην Μονοπάτι» point above.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_generic_tram` (and 9 like it): «τραμ» → «γραμμή του τραμ». Heard as: on the (wrong gender) tram: aboard it, or on a street called "tram".
- `directions_away_from_settlement`: «μακριά από %1$s, %2$s πίσω σας» → «απομακρύνεστε από %1$s, %2$s πίσω σας». Heard as: travelling far from Cumbernauld, 1.3 km behind you.
- `directions_entering_tunnel` (and 3 like it): «Είσοδος σε σήραγγα» → «Μπαίνετε σε σήραγγα». Heard as: entry into a tunnel, or: a tunnel entrance is here.
- `street_description_since` (and 1 like it): «{el:Στην %1$s}, %2$s από %3$s» → «{el:Στην %1$s}, %2$s μετά από %3$s». Heard as: 630 metres from the park, not whether it is ahead or behind.
- `osm_laundry`: «Πλυντήριο ρούχων» → «Κατάστημα πλυσίματος ρούχων». Heard as: a washing machine, 0.6 km away.
- `confect_name_via`: «%1$s περνώντας από %2$s» → «%1$s με διέλευση από %2$s». Heard as: path while (I am?) passing by steps, goes right.
- `callouts_nothing_to_call_out_now`: «Δεν υπάρχει τίποτα για επεξήγηση αυτή τη στιγμή» → «Δεν υπάρχει τίποτα να ανακοινωθεί αυτή τη στιγμή». Heard as: there is nothing to explain at the moment.
- `callouts_verbosity_set`: «Λεπτομέρεια επεξηγήσεων: %1$s» → «Επίπεδο λεπτομέρειας: %1$s». Heard as: detail of explanations: silent.
- `action_no_route_active`: «Δεν εκτελείται καμία διαδρομή» → «Δεν υπάρχει ενεργή διαδρομή». Heard as: no route is being executed, or: no bus service is running.
- `directions_at_poi`: «Σε %1$s» → «Βρίσκεστε σε %1$s». Heard as: in, at or to Giffnock: a cut-off sentence.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. Templates without an article: «προς κάδο ανακύκλωσης», «κοντά σε σταθμό», «μεταξύ δρόμου και…». For a speaker: would the article be better («προς τον κάδο»)? An AI choice, `unconfirmed`.
