# German (de) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional de-DE iOS localisation (C14). 218 of 359 shared keys still verbatim, 20 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | Formal «Sie», consistent with Microsoft, `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

German started from Microsoft's professional translation, and its core
terms are all still Microsoft's. Those are marked `confirmed` in the C14
sense: a professional choice users have heard for years. Everything
Microsoft never had (callout detail, confected way names, voice commands,
travel mode, ~410 keys) is AI. The 20 drifted strings look like
improvements: they fix Microsoft errors such as «Endpunkt» for "Done" and
«Wie verwenden ich». The Siri phrases (`de.lproj`) match the help text.
Questions: `docs/translation-questions/questions-de.md` (Q1…Q6).

## Glossary

| English | German | Status | Note |
|---|---|---|---|
| Callout | Hinweis | `confirmed` | Microsoft |
| Audio Beacon | Audiobeacon | `confirmed` | Microsoft. An anglicism, but established |
| Marker | Markierung | `confirmed` | Microsoft |
| Waypoint | Wegpunkt | `confirmed` | Microsoft |
| Intersection | Kreuzung | `confirmed` | Microsoft |
| Sleep / Snooze | Ruhemodus / Standbymodus | `confirmed` | Microsoft. Button restored to «Ruhemodus aktivieren» 2026-09-25 (C14 parity) |
| Traveling / Heading | Nach Norden fahrend / Richtung Norden | `confirmed` | Microsoft. Matches the vehicle/walking split |
| Detailed / Simplified / Essential / Silent | Ausführlich / Vereinfacht / Wesentlich / Stumm | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Ausführlich / Ausgewogen / Leise / Stumm |
| Landmarks | Orientierungspunkte | `unconfirmed` | AI |
| dead end | Sackgasse | `unconfirmed` | AI. See DE-G1 |
| Location (row on an app’s own iOS Settings page) | Ort | `confirmed` | Apple’s label, not «Standort», which is the Privacy-section name. Dave checked on a German iPhone, 2026-11-23. Used in `first_launch_permissions_location_denied` |

## Rules

### DE-B1 — VoiceOver: «um» needs a zu-infinitive (`agreed` defect, `unconfirmed` wording)

`talkback_double_tap_template` is «Doppeltippen, um %1$s», but ~37 of the
43 hints are bare infinitives («Audiobeacon stummschalten»). VoiceOver says
«Doppeltippen, um Audiobeacon stummschalten», which is ungrammatical. Fix the
**template only** (C13): «Doppeltippen: %1$s» or «%1$s – doppeltippen».
Microsoft's hints were full sentences («Doppeltippen, um das Audiobeacon
stummzuschalten»), so this appeared when we split the hints into fragments
(`de8a39bab`).

### DE-G1 — «nach Sackgasse» had no article (`agreed` defect, `fixed` 2026-12-28, wording `unconfirmed`)

`confect_name_to` «%1$s nach %2$s» + «Sackgasse» gives «Fußweg nach
Sackgasse». This is the French FR-G1 problem. «nach» also suits place names
better than street names. Candidates: «%1$s zur %2$s» / «%1$s Richtung
%2$s» with «Sackgasse», or a dead-end string that carries its own article
(«einer Sackgasse»).

Now «%1$s bis %2$s», «%1$s via %3$s bis %2$s» and «%1$s, Sackgasse». «Richtung» and
«mit» were tried on 2026-12-28 and rejected by Dave on 2026-12-29: "towards" and "with"
are not what the callout says (C10). Not «über»: «Pfad über Tunnel» sounds like going over
the top of the tunnel.

### DE-C1 — Siri phrases are German and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

«Endpunkt» for "Done" (Microsoft's original `first_launch_prompt_button`).
It's a mistranslation, now «Fertig». Don't restore it when comparing against
Microsoft's files.

## Open questions

1. VoiceOver: «Doppeltippen: Audiobeacon stummschalten» or «Audiobeacon
   stummschalten – doppeltippen»? (DE-B1)
2. «Pfad bis Moor Road», «Pfad via Tunnel bis Moor Road»: natural by ear? (DE-G1)
3. The four detail levels (Ausführlich / Vereinfacht / Wesentlich / Stumm), renamed 2026-09-30 (C22): clear by ear?
   Better names for the middle two?
4. Siri phrases «Soundscape Umgebung / Route / Beacon / stoppe Beacon…»: natural?
5. Tunnel callouts in a vehicle (C29): «Einfahrt in einen Tunnel» / «Einfahrt in %1$s» since 2026-12-04 (was «… wird betreten», a walking verb). The named form has no article («Einfahrt in Gotthardtunnel»). AI choice: natural?
6. Anything else.

*Settled 2026-12-08: old Q5 (the «Mark.⏎in Nähe» button) was resolved on 2026-10-01 under C27: the button reads «Markierungen⏎in der Nähe». Removed and renumbered.*

## Provenance

**2024-07 → 2024-09 — Microsoft baseline**, copied from `de-DE.lproj`.
**2025 → 2026-09 — AI passes**, plus Weblate bulk operations ("Anonymous").
**2026-09-24 — corpus sweep** including a comparison against Microsoft's
file. Nothing uploaded.

**2026-09-25 — Sleep/Snooze iOS parity (Dave's decision, C14).** `sleep_sleep` «Ruhemodus» → Microsoft's «Ruhemodus aktivieren». This closes Q4.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 11 were restored to Microsoft's wording and 6 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 11 uploaded and verified live.

**2026-09-28 — JJ's English rewording (30 FAQ/help strings).** Existing German edited to follow the new English rather than retranslated: 24 changed, 6 already matched. `settings_help_section_home_screen_buttons` is «Standort‑ und Erkundungsschaltflächen», matching `faq_holding_phone_flat_answer`. `help_config_voices_content_ios` keeps «Gesprochene Inhalte» and drops JJ's "(In iOS versions prior to 26…)" note, because German iOS 26 guides still use that name (`unconfirmed`: check on a German iOS 26 device). Uploaded and verified live.

**2026-09-28 — UI-name markup.** The 4 strings flagged again by 2842d5a00 were updated. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and verified live.

**2026-09-28 — Weblate checks pass.** Loading indicator → «Wird geladen». Full stops removed from 10 descriptions/hints whose English has none. Uploaded live.

**2026-09-29 — full review (1586 units).** 21 flagged, and 20 were uploaded and verified live.
Help/FAQ now name the Sleep button *„Ruhemodus aktivieren“* (6 strings), matching the 2026-09-25 C14
restore. Microsoft itself had mixed «Ruhemodus» and «Ruhemodus aktivieren». Also fixed: «Oberseite zum Himmel»
→ «Bildschirm nach oben», missing «aus», «wenn Sie sich … entfernt sind», «dieser» → «dieses»
(Audiobeacon), `confect_name_joins` «verbindet» → «zwischen» (keeps it a name inside callouts), lost
`*„…“*` in the routes help, «Bildschirm „Startbildschirm“». Also the word order in 4 named
stations/terminals («Bahnhof %1$s»), and 3 slashes read aloud. Held: Q5 («Mark.» label).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 33 flagged, 28 applied in `b6cd77f7e`. Findings: `translations/review/2026-09-30-all-languages/de-findings.json`.
Most serious fixed:
- `directions_on_road_and_settlement_since`: «seit» is temporal ("since a time");
- `street_description_since`: Same as the train variant: «125 m seit 32nd Street» uses temporal «seit» for a distance;
- `settings_voice_command_listening_prompt`: "Announce listening" means say that the app is now listening;
Held for a person: `talkback_double_tap_template` (reviewer: open question); `confect_name_to_dead_end` (reviewer: open question); `confect_name_to_dead_end_via` (reviewer: Q2).
Also changed the same day:
- `ecf310fc7`: `relative_clock_direction` changed so it no longer sounds like a time of day (C20).

**2026-10-01 — home-button names.** Nearby Markers button «Mark.\nin Nähe» → «Markierungen\nin der Nähe», the name everywhere else (C27).

**2026-11-23 — iOS Always-location instructions (`e465ada77`).** `first_launch_permissions_location_always` and `_denied` quote Apple’s own iOS labels, taken from Apple’s shipped iOS files via applelocalization.com: «Beim Verwenden der App erlauben», «In „Immer erlauben“ ändern», «Ort», «Immer», «Genauer Standort». «Ort» was confirmed on a device the same day. The other labels are Apple’s text and have not been checked on a device.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «der Bahnstrecke» / «der Straßenbahnstrecke», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 31 flagged; 27 applied in `165454f7b`. Vehicle tunnel callouts «wird betreten» (walking) → «Einfahrt in einen Tunnel» / «Einfahrt in %1$s» (asked as Q6). `callouts_verbosity_description` «Wirtschaftswege» (farm tracks) → «Zufahrtsstraßen», «bleiben erhalten» → «funktionieren weiterhin». Place types that shared a word: `osm_highway` «Autobahn» (= motorway) → «Fernstraße», beauty «Kosmetikstudio», amusement arcade «Videospielhalle», craft «Bastelladen», key cutter «Schlüsselnachfertigung», memorial «Gedenkstätte», parking space «Stellplatz»; trade → «Baustoffhandel», reservoir «Speicherbecken», free flying «Gleitschirmfluggelände»; five bracketed glosses removed (read aloud), sally port no longer English. «einer externen Bluetooth-IMU», «an Ihre Umgebung»; «ankündigen» → «ansagen», «Fahrtrichtung» → «Bewegungsrichtung», «anzeigt» → «auflistet». English link text in the three credits translated («OpenStreetMap-Mitwirkende»), and the OSM credit no longer says OSM supplies audio data. iOS voices help: «Lesen & Sprechen», Apple's iOS 26 label. Not applied: lowercasing four «Den/Eine …» hints (DE-B1 is fixed in the template, not the hints) and `osm_residential_street` «Anliegerstraße» (the usual German OSM term). All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track` is «Pfad», the same word as Path (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". The word before the review was misleading or unclear, and «Feldweg» was tried the same day and undone: Dave prefers Path to a forest or field road. The shared word is deliberate.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 23 flagged, 23 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `terms_of_use_message` «den Bedingungen der %1$s» is ungrammatical with our «Servicevertrag»; Microsoft's article fitted its own agreement's name → «unterliegt dem %1$s». Don't restore it (C14, check 3).
- `first_launch_welcome_description` «Sichere Navigation» (Microsoft's) promises safe navigation; the English says "with confidence" → «Selbstbewusst navigieren mit dem räumlichen Audio von Soundscape». Don't restore it (C14, check 4).
- `settings_voice_command_listening_prompt_description` did not say what is announced → «Sagt an, dass die App zuhört, …».
- `osm_pylon` «Pylon» is a traffic cone or a bridge tower → «Strommast»; `osm_rc_car` was the car itself → «Bahn für ferngesteuerte Autos».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.

Also changed: `menu_manage_locale` «Sprache und Region», `voice_engine` «Text-in-Sprache-Engine» (as in Android's «Text-in-Sprache-Ausgabe»), `osm_block`, `osm_religion`, `osm_sport` «Sportanlage», `osm_pavillion` «Sportheim», `osm_jersey_barrier` «Betonschutzwand», `osm_unmanaged_crossing` «Fußgängerüberweg ohne Ampel», `osm_dressmaker` «Damenschneiderei» (was the same as Tailor), and beach volleyball, athletics, running, swimming, climbing, paragliding and toy shop names that differed for the same English.

**2026-12-28 — 8 faults found by blind review (one agent read only the translation, another compared it with the English), no speaker involved.** DE-G1 fixed, in `confect_name_to`, `confect_name_to_dead_end` and the `_via` strings. `osm_entrance_named_with_destination` lost its «von» («Haupteingang von X» is the main entrance *of* X). `osm_recycling_bin` «Recyclingtonne» (a household bin) → «Recyclingcontainer». `relative_left_right_direction_ahead_left`/`_right` «voraus links» → «vorne links», to match «hinten links».

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_fountain` «Brunnen» → «Springbrunnen»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Zugangspunkt» → «Rettungspunkt»
- `osm_diving` «Tauchplatz» → «Wasserspringen»
- `osm_fireplace` «Kamin» → «Kaminstudio»
- `osm_rigger` «Rigger» → «Bootsrigger»
- `osm_food` «Lebensmittelbetrieb» → «Lebensmittelgeschäft»
- `osm_insulation` «Dämmung» → «Fachbetrieb für Dämmung»
- `osm_airfield` «Flugplatz» → «Militärflugplatz»
- `osm_transit` «ÖPNV‑Route» → «Straßen- oder U-Bahn-Strecke»
- `osm_navigationaid` «Navigationshilfe» → «Flugnavigationsanlage»
- `osm_training_area` «Übungsplatz» → «Truppenübungsplatz»
- `osm_signal` «Signal» → «Eisenbahnsignal»
- `osm_energy` «Energieversorger» → «Geschäft für Energietechnik»
- `osm_beach_resort` «Strandresort» → «Strandbad»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_apartment` «Wohnung» → «Ferienwohnung». «Wohnung» is an ordinary home; this is a flat that holidaymakers rent.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Überwachung» → «Überwachungskamera»
- `osm_handicraft` «Kunsthandwerksladen» → «Kunsthandwerkstatt»
- `osm_range` «Schießplatz» → «Militärischer Schießplatz»
- `osm_chalet` «Chalet» → «Ferienhaus»
- `osm_covered_pavilion` «Überdachter Pavillon» → «Überdachung»
- `osm_multi` «Mehrzweckanlage» → «Mehrzwecksportanlage»
- `osm_turntable` «Drehscheibe» → «Eisenbahndrehscheibe»
- `osm_forestry` «Forstwirtschaft» → «Forstamt»
- `osm_climbing_adventure` «Kletteranlage» → «Hochseilgarten»
- `osm_educational_institution` «Bildungseinrichtung» → «Büro einer Bildungseinrichtung»
- `osm_free_flying` «Gleitschirmfluggelände» → «Gleitschirmstartplatz»
- `osm_vacant` «Leerstehendes Objekt» → «Leerstehendes Geschäft»
- `osm_terminal` «Terminal» → «Flughafenterminal»
- `osm_games` «Spieleladen» → «Brettspielladen»
- `osm_jeweller` «Juwelier» → «Goldschmiede»
- `osm_retail` «Einzelhandelsgeschäft» → «Ladengebäude»
- `osm_music` «Musikgeschäft» → «Plattenladen»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire-Gatter» → «Drahtgatter».
- `osm_kent_carriage_gap` «Kent-Durchlass» → «Kutschendurchlass». «Kent-Durchlass» means nothing to a German listener and does not say that it is a gap for carriages.
- `osm_swing_gate` «Schwenktor» → «Drehschranke».
- `osm_sally_port` «Ausfallpforte» → «Sicherheitsschleuse». «Ausfallpforte» is an obscure term for medieval fortresses only; the comment describes a controlled entrance with two sets of doors, also at prisons.

**2026-12-29 — "to" and "via" made exact (Dave's point, C10), no speaker involved.** «Richtung» means "towards" and «mit» "with". «bis» says the path arrives and needs no article; «via» puts the steps or tunnel on the way and suits a tunnel, where «über» sounds like going over the top. All `unconfirmed`.
- `confect_name_to_via` «%1$s mit %3$s Richtung %2$s» → «%1$s via %3$s bis %2$s»
- `confect_name_via` «%1$s mit %2$s» → «%1$s via %2$s»
- `confect_name_to_dead_end_via` «%1$s mit %2$s, Sackgasse» → «%1$s via %2$s, Sackgasse»
- `confect_name_to_locked_gate_via` «%1$s mit %2$s zu verschlossenem Tor» → «%1$s via %2$s zu verschlossenem Tor»
- `confect_name_to_no_access_gate_via` «%1$s mit %2$s zu Tor mit Zutrittsverbot» → «%1$s via %2$s zu Tor mit Zutrittsverbot»
- `confect_name_to` «%1$s Richtung %2$s» → «%1$s bis %2$s»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Trinkwasserhahn» → «Wasserhahn»
- `osm_paddle_tennis` «Paddle-Tennis» → «Padel»
- `osm_works` «Industriebetrieb» → «Fabrik»
- `osm_ses_station` «Rettungsdienststation» → «Katastrophenschutzstation»
- `osm_public` «Öffentliche Einrichtung» → «Öffentliches Gebäude»

**2026-12-29 — changed strings reviewed since the last upstream merge, no speaker involved.** Names that meant something other than their comment, or could be heard as something else. In English, `osm_nuclear_explosion_site` is now "Nuclear Test Site" and `osm_apartments` "Apartment Building". All `unconfirmed`.
- `osm_clinic` «Klinik» → «Ärztezentrum»
- `osm_veterinary` «Tierklinik» → «Tierarztpraxis»
- `osm_sun_protection` «Sonnenschutzgeschäft» → «Fachbetrieb für Markisen und Jalousien»
- `osm_milestone` «Meilenstein» → «Kilometerstein»
- `osm_waste_disposal` «Müllentsorgung» → «Müllcontainer»
- `osm_wayside_shrine` «Wegkapelle» → «Bildstock»
- `osm_castle` «Burg» → «Burg oder Schloss»
- `osm_painter` «Maler» → «Malerbetrieb»
- `osm_convenience_store` «Convenience-Shop» → «Minimarkt»
- `osm_transportation` «Verkehrsanlage» → «Gebäude für den öffentlichen Verkehr»
- `osm_bus_guideway` «Geführte Busspur» → «Spurbusstrecke»
- `osm_apartments` «Wohnungen» → «Mehrfamilienhaus»
- `osm_nuclear_explosion_site` «Ort einer Nuklearexplosion» → «Atomtestgelände»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_health_food` «Naturkostladen» → «Reformhaus»
- `osm_parking_entrance` «Parkplatzeinfahrt» → «Parkhauseinfahrt»
- `osm_station` «Station» → «Bahnhof»
- `osm_observatory` «Sternwarte» → «Observatorium»
- `osm_college` «Hochschule» → «Fachschule»

Left for a speaker:
- `osm_platform` «Bahnsteig»: «Bahnsteig» is wrong at a bus platform, but the alternative is long to hear.
- `osm_folly` «Folly»: Only a speaker can say whether «Folly» or «Zierbau» is understood.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_away_from_settlement`: «weg von %1$s, %2$s hinter Ihnen» → «aus Richtung %1$s, %2$s hinter Ihnen». Heard as: On M80, driving north-east, away from Cumbernauld, but unclear what is 1.3 km behind me.
- `street_description_relative_after`: «Auf %1$s, kurz nach %2$s» → «Auf %1$s, kurz hinter %2$s». Heard as: On trail between New pathway and the towpath, shortly after trail after/to New pathway.

**2026-12-31 — `check-translations.py` findings fixed, no speaker involved.** AI choices, `unconfirmed`. `osm_tax` «Steuerberater» → «Steuerbüro»; `osm_tax_advisor` keeps «Steuerberater».
