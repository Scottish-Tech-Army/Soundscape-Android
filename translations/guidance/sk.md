# Slovak (sk) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | 2026-12-09 (questionnaire answers Q1–Q9, via Dave) |
| Register | Formal «vy» (vykanie), `confirmed` 2026-12-09 |

Read with [`_common.md`](_common.md).

## Status of this file

Slovak was AI-only from 2026-08-21 until **2026-12-09**, when a native speaker
answered the first questionnaire (Q1–Q9). The current sheet, `docs/translation-questions/questions-sk.md` (Q1…Q4), asks what is still open.
Their answers settled the main terms (callout, beacon, snooze, facing), the
register and the iOS template. The detail level names are still open (Q7).
Fixes from that round: `/tmp/translation-review/sk-findings.json`, 111 strings,
applied the same day in `deefdfef0`.

## Glossary

| English | Slovak | Status | Note |
|---|---|---|---|
| Callout | oznámenie | `agreed` 2026-12-09 | Was «hlásenie». See SK-T1 |
| Audio Beacon | zvukový navádzač (short: navádzač) | `agreed` 2026-12-09 | Was «zvukový maják». See SK-T2. «Maják» stays for `osm_lighthouse` |
| Marker | značka | `unconfirmed` | |
| Waypoint | bod trasy | `unconfirmed` | |
| Landmarks | orientačné body | `unconfirmed` | |
| Intersection | križovatka | `unconfirmed` | |
| Sleep / Snooze | Spánok / Spí ; Stíšené | `agreed` 2026-12-09 (Snooze); Sleep `unconfirmed` | Snooze was «Drieme». See SK-T3 |
| Detailed / Simplified / Essential / Silent | Podrobný / Zjednodušený / Základný / Bez zvuku | `unconfirmed`, middle two need new names (SK-T5) | English renamed 2026-09-30 (C22), names retranslated to match. Was Podrobný / Vyvážený / Tichý / Bez zvuku |
| Facing (north) | Smerom na (sever) | `agreed` 2026-12-09 | Was «Čelom na», before that masculine «Otočený na». See SK-T4 |
| Crosswalk | priechod pre chodcov | `agreed` 2026-12-09 (Dave: keep the official term) | Reporter asked for «prechod», rejected. See Rejected |
| dead end | slepá ulica | `unconfirmed` word; case fixed 2026-09-24. See SK-G1 |

## Rules

### SK-G1 — «do slepá ulica» must be genitive «do slepej ulice» (`confirmed` fixed 2026-09-24)

**2026-12-28:** both dead-end strings now say that the way itself ends, so no case is needed. See the last entry in this file.

**Fixed 2026-09-24:** `confect_name_dead_end` is now «slepej ulice», uploaded to Weblate and verified live.

Rule C9, and Slovak is on its list. One string.

### SK-B1 — VoiceOver template needs a frame for infinitives (`agreed` 2026-12-09)

**Reporter (Q1):** *"«Ak chcete stlmiť zvukový navádzač, dvakrát ťuknite» (or «Dvojitým ťuknutím môžete stlmiť zvukový navádzač») works much better. The current wording with the infinitive sounds unnatural in Slovak."*
Decision: `talkback_double_tap_template` → «Ak chcete %1$s, dvakrát ťuknite», the reporter's first choice. The original analysis follows.

The hints are infinitives («stlmiť zvukový maják», «vypočuť…»), which suits
Android, where TalkBack supplies the frame. The iOS template «Dvojitým
ťuknutím %1$s» ("by double-tapping …") needs a finite verb, so VoiceOver
says «Dvojitým ťuknutím stlmiť zvukový maják». Fix the **template only**
(C13): «Ak chcete %1$s, dvakrát ťuknite» or «Dvojitým ťuknutím môžete %1$s».
One string, iOS-only.

### SK-R1 — Don't give the user a gender, not even the plural (`agreed` 2026-12-09)

**Reporter (Q3):** *"«Všetko je pripravené!» is definitely better. It fits the end of the initial setup naturally and avoids assuming the user's gender."*
`first_launch_prompt_title` → «Všetko je pripravené!». Sweep: the message beneath it began with the same «Ste pripravení», now «Všetko je pripravené na vašu prvú prechádzku…». `ios_permission_motion` «smeru, ktorým ste otočení» → «ktorým sa pozeráte». Phrase things around the situation («všetko je…») or use a finite verb, not an adjective or participle that agrees with «vy». Things («značky a trasy sú pripravené») are fine.

### SK-R2 — Vykanie (`confirmed` 2026-12-09)

**Reporter (Q5):** *"Using the polite/formal form (vykanie) is completely fine and is the standard, respectful tone for apps in Slovak."*

### SK-T1 — Callout is «oznámenie» (`agreed` 2026-12-09)

**Reporter (Q2):** *"«Hlásenie» sounds too official and bureaucratic, like a train station announcement. «Upozornenie» / «Automatické upozornenia» or «Oznámenie» / «Automatické oznamovanie» would sound much more natural in an app."*
Chose **«oznámenie»**: «Upozornenia» is already Android's word for notifications (`first_launch_permissions_notification`), so a setting called «Automatické upozornenia» would sound like push notifications. Kept the plural noun («Automatické oznámenia») rather than «Automatické oznamovanie», so the setting, the help page title and every *…* reference to them stay the same word. Both nouns are neuter -ie, so the endings swap one for one (hlásení → oznámení, hláseniami → oznámeniami). 27 strings, including `siri_type_callout` (rerun `scripts/generate-ios-siri-strings.py` after applying).
**Not changed:** the verb «ohlasovať / ohlásiť» («Soundscape ohlasuje ulice», *Miesta na ohlasovanie*, *Ohlásiť navádzač*). The reporter didn't mention it. Asked.

### SK-T2 — Audio Beacon is «zvukový navádzač» (`agreed` 2026-12-09)

**Reporter (Q6):** *"Instead of «Zvukový maják», I strongly recommend «Zvukový navádzač». It is much clearer, more direct, and immediately tells the user that it guides them by sound."*
Both are masculine inanimate, so the adjectives don't change. The forms: maják/navádzač, majáka/navádzača, majáku → **navádzaču** after «k» (dative), **navádzači** after «o» (locative), majáky/navádzače. 73 strings, including the iOS Siri shortcut titles (rerun the Siri generator). Must stay «maják»: `osm_lighthouse` (a real lighthouse), `osm_beacon` «Navigačný maják» (a physical navigation beacon), and the FAQ's lighthouse metaphor («Predstavte si navádzač ako maják pre vaše uši»). Collision: the verb «navádzať» (`location_detail_action_beacon_hint` «navádzať vás zvukom») now sits beside the noun, which only helps.

### SK-T3 — Snooze is «Stíšené» (`agreed` 2026-12-09)

**Reporter (Q4):** *"Instead of «Drieme», I would use «Stíšené» (or «Dočasne stíšené»). In Slovak, «Drieme» sounds too vague, whereas «Stíšené» clearly works like a 'Do Not Disturb' mode."*
`sleep_snoozing` → «Stíšené». The message `sleep_sleeping_wake_on_leave_message` used «drieme» and «Driemanie», now rewritten around «je stíšená» (agrees with «aplikácia»). «Prebudiť pri odchode» and the «Spí / Spánok» terms for Sleep stay as they are. The reporter didn't comment on them.
Collision, accepted: «stíšiť» also appears in the help as "make quieter" (`help_callouts_quiet_heading` «Ako Soundscape stíšiť»). That heading covers the detail levels, not snooze, but it's the same verb.

### SK-T4 — Facing is «Smerom na …» (`agreed` 2026-12-09)

**Reporter (Q8):** *"«Smerom na sever» (or «Mierite na sever») sounds much more natural than «Čelom na sever» (which feels a bit stiff or military) while still completely avoiding the masculine gender of «Otočený na sever»."*
The 16 `directions_facing_*` and `directions_along_facing_*` strings. The help/FAQ phrase «stojíte čelom k miestu» is a full sentence, not the callout, and isn't gendered. Left alone.

### SK-T5 — Simplified vs Essential are too close by ear (`unconfirmed`)

**Reporter (Q7):** *"«Podrobný» and «Bez zvuku» are clear, but «Zjednodušený» and «Základný» are very close in meaning when listening quickly in street noise. A clearer distinction between the two middle levels would help."*
They didn't suggest names. Nothing changed. Asked with candidates. If the names change, they appear in 7 strings: the two names plus `help_text_automatic_callouts_when_2`, `help_text_automatic_callouts_how_1`, `help_text_remote_control_original`, `callouts_verbosity_description` and `action_no_such_callout_detail`.

### SK-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

## Rejected

### «prechod pre chodcov» for Crosswalk (`rejected` 2026-12-09)

**Reporter (Q9):** *"In the app/examples, I noticed «priechod pre chodcov» for pedestrian crossing. In Slovak, the proper and standard term is «prechod pre chodcov» (without the «i»)."*
Not applied. «Priechod pre chodcov» is the term in the Slovak road traffic act (zákon 8/2009 Z. z.) and in codified Slovak: «priechod» is the place, «prechod» is the act of crossing. «Prechod pre chodcov» is the everyday form, and it's close to Czech «přechod pro chodce». Strings affected if this is ever reversed: `osm_crossing`, `osm_unmanaged_crossing`, `help_text_markers_content_1` («alebo priechod»). The `directions_crossing_*` «Prechod nad …» strings are the act of crossing and are right as they are. **Dave, 2026-12-09: keep the official term.** Not asked back.

## Open questions

Q1–Q6 and Q8 of the first questionnaire were answered 2026-12-09 (above). Still open:

1. **Detail levels (SK-T5):** which pair would you use for Simplified / Essential: «Stredný» / «Základný», «Zjednodušený» / «Len to hlavné», or «Bežný» / «Minimálny»? Or your own?
2. **Callout verb (SK-T1):** with the noun now «oznámenie», should «Soundscape ohlasuje ulice…», *Miesta na ohlasovanie* and *Ohlásiť navádzač* become «oznamuje / Miesta na oznamovanie / Oznámiť navádzač», or is «ohlasovať» fine as a verb?
3. **Snooze:** «Stíšené» on the button, but the message still says Soundscape «sa automaticky prebudí» (wakes up). Is that mix OK, or should it be «sa automaticky znova zapne» (and the button «Zapnúť pri odchode»)?
4. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-24 — dead-end case fix applied.** `confect_name_dead_end` → «slepej ulice» (the C9 batch fix across ru, cs, sk, hr, sr, sl, pl and is).

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Byte `*_a11y` plurals: the «few» form had no number; `%1$s` restored. `osm_helipad` → «Pristávacia plocha pre vrtuľníky» (it had been «Heliport», same as heliport), `osm_rc_car` → «Auto na diaľkové ovládanie». Uploaded live.

**2026-09-29 — European batch review.** `location_detail_title_default` «Podrobnosti o polohe» → «Podrobnosti o mieste», so the screen title matches the three help texts and the tour that name it (and cs «Podrobnosti o místě»). Hints left alone: SK-B1 still open. 1 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 46 flagged, 25 applied in `b1415a6eb`. Findings: `translations/review/2026-09-30-all-languages/sk-findings.json`.
Most serious fixed:
- `help_text_section_title_when`: «použil(a)» puts a bracketed ending in a help heading that TalkBack reads aloud;
- `universal_links_marker_share_message`: «Zdieľal(a)» forces a bracketed gender form (C15);
- `faq_section_what_is_soundscape`: «ako by som ho mal používať» is masculine-only for the reader asking;
Held for a person: `talkback_double_tap_template` (reviewer: candidate).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «železničnej trati» / «električkovej trati», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-07 — full review (1697 units), no speaker involved.** 44 fixes in `4295da99e`: junction callouts declined after «pri» («pri križovatke 15»); 16 facing callouts «Otočený» → gender-free «Čelom na» (C15, asked in Q8); iOS voices help uses Apple's «Vylepšené», «Čítanie a rozprávanie», «Predčítanie obsahu», with the read-aloud «(Enhanced)» gloss gone; «Lokalizačné služby» → «Polohové služby»; «míňajú» ("spend") → «ich míňate» in the vehicle help; «v časti *Nastavenia*» before bare labels (C28); `confect_name_joins` → «medzi» (C10); shop names that named a factory or tea room (dairy, cheese, tea), pools («Bazén»), key cutter, water tank, 9-pin «Kolky», rugby league, ambulance station. Swimming and swimming pool share «Bazén», ice skating and ice rink share «Klzisko»: same places.

**2026-12-09 — first native-speaker input (questionnaire Q1–Q9).** Agreed: callout «oznámenie» (SK-T1), beacon «zvukový navádzač» (SK-T2), snooze «Stíšené» (SK-T3), facing «Smerom na» (SK-T4), template «Ak chcete %1$s, dvakrát ťuknite» (SK-B1), «Všetko je pripravené!» (SK-R1). Vykanie confirmed (SK-R2). Crosswalk «prechod» rejected: Dave chose to keep the official «priechod». Detail level names still open (SK-T5). 111 fixes in `/tmp/translation-review/sk-findings.json`, applied the same day in `deefdfef0`.

**2026-12-28 — `osm_track` is «Cestička», the same word as Path (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". The word before the review was misleading or unclear, and «Poľná cesta» was tried the same day and undone: Dave prefers Path to a forest or field road. The shared word is deliberate.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 44 flagged, 43 applied. All word choices are AI, `unconfirmed`. Most serious:
- `osm_spending_area` was a shopping area → «Miesto na krátku zastávku»; `osm_sump_buster` was a ditch barrier → «Prekážka pre nízke vozidlá»; `osm_toll_booth` was a motorway gantry → «Mýtna búdka»; `osm_hut` «Búda» is often a dog kennel → «Chatka».
- `callouts_verbosity_description` and `help_text_automatic_callouts_when_2`: minor paths were «chodníky», the word used for a pavement → «menšie cestičky», as Path is «Cestička»; both now say «účelové cesty» for service roads.
- `route_detail_action_start_route_hint`, `route_detail_action_start_route_reverse_hint`, `route_detail_action_stop_route_hint` and `action_no_route_active` spoke of playback, as if a route were a recording → «spustiť túto trasu» and so on.
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.

Also changed: `settings_direction_mode_left_right`, `location_detail_action_preview_hint`, `search_button_current_location_accessibility_hint`, `first_launch_permissions_location`, `faq_why_not_every_business_question`, `menu_manage_locale`, `settings_voice_command_listening_prompt_description`, `settings_head_tracking_description`, `offline_map_wifi_only`, `tour_continue_hint`, `universal_links_marker_share_message`, `osm_sally_port` «Zabezpečený vchod», `osm_speed_camera` «Rýchlostný radar», `osm_carpenter` «Stolárstvo», `osm_toboggan` «Sánkarská dráha», `osm_folly` «Okrasná stavba», `osm_bunker_silo` «Silážny žľab», `osm_spikes` «Hroty proti vozidlám», `osm_kiln` «Keramická pec», `osm_water` «Vodná plocha», `osm_block` «Betónový blok», `osm_pylon` «Stožiar vysokého napätia», `osm_sport` «Športové zariadenie», `osm_pavillion` «Športový pavilón», `osm_rc_car` «Dráha pre autá na diaľkové ovládanie», `osm_beachvolleyball` «Ihrisko na plážový volejbal», `osm_motocross` «Motokrosová trať», `osm_climbing` «Miesto na lezenie», `osm_pitch_free_flying` «Miesto na paragliding», `osm_pitch_swimming` «Miesto na kúpanie», `osm_swimming_area` «Miesto na kúpanie».

Left for a speaker: `osm_fire_flapper` «Hasičská plácačka»; is «tlmica» the usual name of the tool?

**2026-12-28 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. All the new wording is `unconfirmed`. Changed:
- `confect_name_to_dead_end` and `_via`: «%1$s, slepá ulica». «do slepej ulice» was heard as leading into another street. This replaces the wording in SK-G1, so the genitive is no longer needed.
- `directions_near_name` «Blízko pri %1$s»: «pri» takes the same case as the junction strings («križovatke 5»).

Not changed: «do» with the app's own place words («do Poštová schránka»), and «značka» for Marker, which can be heard as a road sign.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_airfield` «Letisko» → «Vojenské letisko»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Prístupový bod» → «Bod záchrany»
- `osm_sun_protection` «Obchod s produktmi na ochranu pred slnkom» → «Tieniaca technika»
- `osm_coffee` «Kaviareň» → «Obchod s kávou»
- `osm_diving` «Potápanie» → «Skoky do vody»
- `osm_fireplace` «Krb» → «Obchod s krbmi»
- `osm_craft` «Obchod s remeselníckymi potrebami» → «Obchod s výtvarnými potrebami»
- `osm_rigger` «Viazač bremien» → «Dielňa lodného lanovia»
- `osm_food` «Predajňa jedla» → «Potraviny»
- `osm_insulation` «Izolácie» → «Firma na izolácie»
- `osm_transit` «Trasa verejnej dopravy» → «Trať električky alebo metra»
- `osm_navigationaid` «Navigačná pomôcka» → «Letecké navigačné zariadenie»
- `osm_training_area` «Cvičný priestor» → «Vojenský výcvikový priestor»
- `osm_signal` «Signalizačné zariadenie» → «Železničné návestidlo»
- `osm_energy` «Energetická spoločnosť» → «Obchod s energetickými zariadeniami»
- `osm_beach_resort` «Plážový rezort» → «Pláž s vybavením»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_busway` «Autobusový pruh» → «Cesta pre autobusy». 'Autobusový pruh' is a bus lane on an ordinary road, which the comment rules out.
- `osm_terminal` «Dopravný terminál» → «Letiskový terminál». 'Dopravný terminál' in Slovak is a bus and rail interchange, not an airport terminal.
- `osm_amusement_arcade` «Herňa s hracími automatmi» → «Herňa s videohrami». 'Hracie automaty' are slot machines, so this names a gambling hall, which the comment rules out.
- `osm_social_facility` «Sociálne zariadenie» → «Zariadenie sociálnych služieb». 'Sociálne zariadenie' is a common Slovak expression for toilets, so a listener would expect a WC.
- `osm_music` «Hudobniny» → «Obchod s CD a platňami». 'Hudobniny' are sheet music and instruments; this shop sells records and CDs, and instruments have their own name.
- `osm_swing_gate` «Otváracia bránka» → «Otočná závora». 'Otváracia bránka' is a small gate for people; this is a bar that turns sideways to let vehicles through.
- `osm_hampshire_gate` «Hampshirská bránka» → «Drôtená bránka». 'Hampshirská bránka' means nothing to a Slovak listener; this is an unhookable piece of wire fence.
- `osm_kent_carriage_gap` «Kentská medzera» → «Stĺpiky proti autám». 'Kentská medzera' ('Kentish gap') means nothing to a Slovak listener; it is a row of posts that stops cars.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Monitorovacie zariadenie» → «Bezpečnostná kamera»
- `osm_handicraft` «Obchod s remeselníckymi výrobkami» → «Remeselná dielňa»
- `osm_range` «Strelnica» → «Vojenská strelnica»
- `osm_apartment` «Byt» → «Apartmán»
- `osm_covered_pavilion` «Krytý altánok» → «Zastrešená plocha»
- `osm_turntable` «Točňa» → «Železničná točňa»
- `osm_forestry` «Lesníctvo» → «Lesná správa»
- `osm_climbing_adventure` «Lezecký park» → «Lanový park»
- `osm_educational_institution` «Vzdelávacia inštitúcia» → «Kancelária vzdelávacej organizácie»
- `osm_free_flying` «Bezmotorové lietanie» → «Miesto na paragliding»
- `osm_vacant` «Neobsadené priestory» → «Prázdny obchod»
- `osm_games` «Obchod s hrami» → «Obchod so spoločenskými hrami»
- `osm_jeweller` «Klenotníctvo» → «Zlatnícka dielňa»
- `osm_retail` «Maloobchodná predajňa» → «Budova s obchodmi»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `directions_name_is_currently_street_address` «%1$s je momentálne %2$s. Adresa je %3$s.» → «%1$s, momentálna vzdialenosť %2$s. Adresa je %3$s.». 'Je momentálne 700 metrov' never says 'away', so with a distance alone it sounds like a size; the label form matches the app's other distance callouts.
- `directions_name_is_currently` «%1$s je momentálne %2$s.» → «%1$s, momentálna vzdialenosť %2$s.». 'Je momentálne 700 metrov' never says 'away', so with a distance alone it sounds like a size; same fix as the version with an address.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Priemyselný závod» → «Továreň»
- `osm_ses_station` «Stanica záchrannej služby» → «Stanica civilnej ochrany»
- `osm_public` «Verejné zariadenie» → «Verejná budova»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Miesto jadrového výbuchu» → «Miesto jadrového testu»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_kiln` «Keramická pec» → «Vypaľovacia pec»
- `osm_water_tank` «Nádrž na vodu» → «Požiarna nádrž»
- `osm_waste_disposal` «Miesto na likvidáciu odpadu» → «Kontajnery na odpad»
- `osm_bobsleigh` «Bob» → «Bobová dráha»
- `osm_clinic` «Klinika» → «Poliklinika»
- `osm_painter` «Maliar» → «Maliar a natierač»
- `osm_trophy` «Obchod s trofejami» → «Obchod s pohármi a medailami»
- `osm_transportation` «Dopravné zariadenie» → «Budova verejnej dopravy»
- `osm_college` «Vysoká škola» → «Vyššia odborná škola»

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_crossing_waterway` (and 3 like it): «Prechod nad %1$s» → «Prechádzate ponad %1$s». Heard as: there is a footbridge or a pedestrian underpass here, not that I am passing over or under now.
- `confect_name_to_via`: «%1$s do %2$s cez %3$s» → «%1$s do %2$s, cez %3$s». Heard as: a path going inside the postbox or recycling bin, in broken Slovak; or a main entrance reached through the tunnel.
- `stationary_on_way`: «Bez pohybu na %1$s» → «Stojíte na %1$s». Heard as: no movement on Main Street, perhaps traffic at a standstill.
- `callouts_verbosity_set` (and 1 like it): «Podrobnosť oznámení: %1$s» → «Podrobnosť oznámení: režim %1$s». Heard as: level of detail: basic, with an ending that matches nothing heard.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. «Na cestičke medzi…», «do nástupišťa», «tesne za cestičkou». An AI choice, `unconfirmed`.
