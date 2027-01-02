# Hungarian (hu) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1598 units (2026-10-01) |
| Last native-speaker input | 2026-10-01 (questionnaire answers, Q1–Q5) |
| Register | Formal «Ön» everywhere (Dave's call on the reviewer's recommendation, 2026-10-01). See HU-R1 |

Read with [`_common.md`](_common.md).

## Status of this file

**One native speaker answered the questionnaire on 2026-10-01** (Budapest
native; answers to Q1–Q5, nothing for Q6). Until then it was AI-only from
2026-08-21. Their answers confirmed the a/az rules and the detail-level
names, picked new words for Beacon and Callout, and leaned towards «Ön»
for the register. The VoiceOver template «Duplán koppintva: %1$s» with verbal-noun
hints is already the colon frame that C13 recommends. There is no
`hu.lproj`, so the Siri phrases stay in English. Questions:
`docs/translation-questions/questions-hu.md` (Q1…Q4).

## Glossary

| English | Hungarian | Status | Note |
|---|---|---|---|
| Callout | bemondás | `agreed` | Was «bejelentés» / «közlés» / «bemondás» mixed. HU-T2 |
| Audio Beacon | irányjelző hang | `agreed` | Was «hangjelző». HU-T1 |
| Marker | jelölő | `unconfirmed` | |
| Waypoint | útvonalpont | `unconfirmed` | |
| Landmarks | nevezetességek | `unconfirmed` | "Sights" |
| Intersection | kereszteződés | `unconfirmed` | |
| Sleep / Snooze | Alvás ; Szundikálás | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Részletes / Egyszerűsített / Alapvető / Néma | `confirmed` (2026-10-01, Q5: "These sound good to me.") | English renamed 2026-09-30 (C22), names retranslated to match. Was Részletes / Kiegyensúlyozott / Csendes / Néma |
| dead end | zsákutca | `unconfirmed` | |

## Rules

### HU-A1 — «a(z)» is resolved in code (`confirmed`, 2026-10-01)

47 strings write the article as «a(z)», because a/az depends on the name
that is filled in, and screen readers read the brackets out. Since
2026-09-25 `resolveGrammarMarkers()` (C18) picks «a» or «az» from the
substituted text, so translators should **keep writing «a(z)»**. Don't
restructure strings to avoid it, and don't pick one form. The letter-name
rule (az M7, az SZTE, a BKV) and the number rule (az 1, az 5, az 1000, a 12,
a 100) were put to the reviewer as Q1: *"The rules here look good to me,
can't think of anything else."* Their one note on route numbers is HU-G3.

### HU-G1 — Road templates said the street type twice (`fixed` in code, 2026-09-25)

35 templates wrote «a(z) %1$s úton» (one «vonalon»), but Hungarian street names
already end in their type, so callouts said «az Andrássy út úton», «a Váci utca
úton». The templates now write «a(z) %1$s{úton}» and `resolveGrammarMarkers()`
(C18) puts the name's own street word into the case: «az Andrássy úton», «a Váci
utcán», «a Deák téren», «a Hősök terén», «a Dunakeszi alagútban». The word list
was measured against the Budapest extract and covers 95% of its 16,094 street
names; the rest (route numbers, Slovak names) keep « úton». **New road templates
must use `{úton}`**, never a literal «úton» after a name.

### HU-G2 — «-ig» on a name is resolved in code (`fixed` in code, 2026-09-25)

`street_description_until` wrote «a(z) %3$s-ig», giving «a Váci utca-ig» where
Hungarian writes «a Váci utcáig». It now writes «a(z) %3$s{-ig}» (C18): a final a/e
lengthens, other letters take «ig», numbers and abbreviations keep «-ig» («az
M7-ig»). Use `{-ig}` for any new "as far as X" template.

### HU-G3 — A bare route number takes «-es» before «úton» (`fixed` in code, 2026-10-01)

Reviewer, Q1: *"'az M7 úton' (az emhét úton) would sound more naturally as
'az M7-es úton' (az emhetes úton)."* Hungarian names a road by its number
with the adjectival suffix (az M7-es, a 8-as főút, az M0-s), so a name
without a street word must not just get « úton» appended. This is the
fallback branch of `{úton}` in `GrammarMarkers.kt` (HU-G1), so **no
translation changes**: when the name ends in a digit the code now writes
«M7-es úton» (`hungarianNumberSuffix()`). The suffix follows the last spoken number word (vowel
harmony):

| ends in | said | suffix |
|---|---|---|
| 1, 2, 4, 7, 9 | egy, kettő, négy, hét, kilenc | -es |
| 3, 8 | három, nyolc | -as |
| 5 | öt | -ös |
| 6 | hat | -os |
| 10, 40, 50, 70, 90 | tíz, negyven, ötven, hetven, kilencven | -es |
| 20, 30, 60, 80 | húsz, harminc, hatvan, nyolcvan | -as |
| 100 (and x00) | száz | -as |
| 1000 (and x000) | ezer | -es |
| 0 alone (M0) | nulla | -s |

The last non-zero digit decides (M35 → -ös, M70 → -es, 300 → -as). Only the
digit-final case was raised; names like «M7-es» that OSM already writes with
the suffix must not get it twice. `{-ig}` stays as it is («az M7-ig»).

### HU-R1 — Formal «Ön» everywhere (`agreed`, Dave 2026-10-01)

The UI says «Készen állsz!» (te), while the help and FAQ pages use «Ön»; at
least 66 units carry clear «te» forms (`tour_*` 16, `first_launch_*` 9,
`voice_cmd_*` 5, settings, hints, and 4 help strings that slipped into «te»:
`help_gps_accuracy_description`, `help_config_voices_content`,
`help_config_voices_content_ios`, `help_offline_troubleshooting_description`).
This is the same split Spanish had (ES-R1).

Reviewer, Q2: *"It's a very tricky question. I'd say if the target audience
is adults, especially seniors, they might find the informal tone
(tegeződés) inappropriate. It really depends on the person's preference.
For example, I, as a 41-year-old born and raised in Budapest, would prefer
the informal tone in mobile applications. On the other hand, the formal
tone (magázódás) may result slightly longer sentences. If I had to make a
decision, I'd say use the formal tone (magázódás). Nobody will find it
offending, for sure."*

Dave took the recommendation: **«Ön» everywhere**. Applied 2026-10-01 to 95
strings: verbs (koppints → koppintson, hallhatod → hallhatja), possessives
(célod → célja, telefonod → telefonja), pronouns («előtted» → «Ön előtt»,
«általad» → «Ön által»), «Üdvözlünk» → «Üdvözöljük», «Kérlek» → «Kérjük».
New strings must use «Ön» forms; short labels and hints stay verbal nouns,
which have no register.

Three deliberate «te» exceptions, where the user isn't the one addressed:
- `universal_links_marker_share_message` («Megosztottam veled…») is sent by
  the user to a friend.
- `voice_cmd_start_route` and `voice_cmd_start_beacon_at_marker_with_name`
  («Indítsd el…») are phrases the user says *to the app*.

«Lásd a *…* súgótémakört» is the usual cross-reference wording and stays.

### HU-T1 — Beacon is «irányjelző hang» (`agreed`, 2026-10-01)

Reviewer, Q3: *"I'd use 'irányjelző hang' -- 'Most hallhatod az irányjelző
hangot a célod felől.'"* Replaces «hangjelző», which in everyday Hungarian is
a buzzer or horn. 77 units, all in the audio-beacon sense (C12's other Beacon
meanings don't occur in Hungarian).

- Declension goes on «hang»: hangot, hangok, hangokat, hangtól, hangra,
  hangnak, hangból, hangja.
- **The article changes**: «a hangjelző» → «az irányjelző hang», including
  before a starred UI name («az *Irányjelző hang indítása* gombra»).
- **Never shorten to «irányjelző»** on its own: that is a car's indicator.
- Drop «hallható» (audible) in front of it: «hallható irányjelző hang» says
  "sound" twice. The same goes for «a hangjelző hangja» → «az irányjelző
  hang»; five strings were reworded by hand for this.
- `tour_beacon_demo` uses the reviewer's own sentence, with «felől»
  instead of «irányából szól».
- `voice_cmd_start_beacon_at_marker_with_name` is a phrase the user says to
  the in-app recogniser, so the change alters what they say. That's
  intended: it should match the button.
- The one existing «irányjelzés» (`faq_why_does_beacon_disappear_answer`)
  became «iránymutatás», so the sentence doesn't call the beacon an
  «irányjelzés» right after naming it «irányjelző hang».

### HU-T2 — Callout is «bemondás», one word everywhere (`agreed`, 2026-10-01)

Reviewer, Q4: *"I'd use either 'bemondás' or 'hangbemondás' everywhere."*
We took «bemondás»: it's shorter, the corpus already used the verb
«bemondja» for "call out" (12 units), and the settings labels are heard
often. The corpus mixed three words for one concept (C12 split corpus):
«bejelentés» (15 units), «közlés» (30) and «bemondás».

- Nouns: bemondás, -t, -ok, -okat, -okkal, -a, -akor, -aiban, -ait; «közlési
  előzmények» → «bemondási előzmények»; «hangközlései» → «bemondásai».
- Verbs (rewrite, not a noun swap): bejelent → bemond, bejelentse →
  bemondja, bejelenteni → bemondani, «Jelentse be» → «Mondja be». 5 units.
- **Exception, keep:** `settings_voice_command_listening_prompt` «Figyelés
  bejelentése» ("Announce listening") is a cue that the microphone is open,
  not a callout.
- Not callouts, ignore in sweeps: «távközlési» (telecoms), «tömegközlekedés».
- UI names quoted in help text («*Bemondások kezelése*», «*Bemondások
  részletessége*») change together with the labels.

## Rejected

- **«hangbemondás» as the Callout term** (2026-10-01). The reviewer offered
  it as an equal alternative to «bemondás»; it's longer and adds nothing in
  an app where everything is audio. Not wrong, just not the pick.
- **«értesítés» for Callout.** It clashes with the phone's own
  notifications. Ruled out before the questionnaire.
- **«irányjelző» alone for Beacon.** Car indicator (HU-T1).

## Open questions

1. Road numbers (HU-G3): is «az M7-es úton» right for every road class, or
   do motorways want «autópályán» rather than «úton»?
2. Register switch (HU-R1): do the AI-converted «Ön» UI strings sound
   natural? «Készen áll!» on its own can read as "something is ready";
   also «Üdvözöljük!», «Biztos benne?», `tour_create_marker_done`.
3. "Ahead" + road name (`directions_ahead_road`, C24): «Ön előtt: %1$s» since 2026-12-04 (was «Előre %1$s», which reads as a direction of motion or a command). AI choice: natural?
4. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.** **2026-09-24 — corpus sweep.**
Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-29 — European batch review.** 6 hints were «te» verb forms or capitalised («megtekintsd», «kilépj», «válassz», «zárd be…», «Térkép…») → verbal nouns like the rest. Help: «Hely részletei» → «Helyszín adatai» (3), «Közösségi közlekedés» → «Tömegközlekedés» (1). 10 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 49 flagged, 45 applied in `ac6f12f08`. Findings: `translations/review/2026-09-30-all-languages/hu-findings.json`.
Most serious fixed:
- `callouts_verbosity_description`: Wrong article before vowel-initial level names: «A Egyszerűsített», «A Alapvető» must be «Az …» (this string is not run through resolveGrammarMarkers as «a(z)», so it is
- `help_text_automatic_callouts_how_1`: Wrong article: «a *előző*» must be «az *előző*» (vowel-initial word).
- `faq_holding_phone_flat_answer`: Conjugation error: definite object «a telefont» needs the definite form «elteheti», not «eltehet».

**2026-10-01 — questionnaire answers from a native speaker (Q1–Q5).**
Confirmed HU-A1 and the detail-level names; new terms HU-T1 (Beacon) and
HU-T2 (Callout); HU-G3 (route-number suffix, code); HU-R1 «Ön» decided by
Dave. Applied the same day: 186 strings (77 Beacon, 41 Callout, 95 register,
with overlaps). HU-G3 done in code the same day.

**2026-10-01 — release notes.** `docs/release-notes.hu.md` moved to «irányjelző hang» and «bemondás» (C26); its sleep passage now quotes *Felébredés távozáskor*.

**2026-10-01 — home-button names.** Home buttons renamed to the names the tour, help and Siri use: «Saját\nhelyzetem», «Körülöttem», «Előttem» (were «Saját helyzet», «Magam körül», «Előre nézve»). The tour told users to tap «Körülöttem». Release notes too (C27).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «vasútvonal» / «villamosvonal», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 37 flagged, all applied in `5842000de`. `osm_shared_space` «Osztott tér» meant divided space → «Közös használatú tér»; rugby league/union «Rögbi liga/unió» → «Tizenhármas/Tizenötös rögbi»; tenpin «Tekézés» (the nine-pin word) → «Bowling»; chemist «Patika» (= pharmacy) → «Drogéria»; soccer «Foci» → «Labdarúgás» like football; audio guide was English → «Hangos ismertető»; «Általános hely/bolt» for plain Place/Shop → «Hely»/«Bolt»; plus taxi waiting area, seafood, consumer electronics, Kent carriage gap (bracket read aloud). `directions_on_road_and_settlement_since` used temporal «óta» for a distance → «%4$s után %3$s»; «A hallgatás leállt» (the silence stopped) → «A figyelés leállt»; `confect_name_to_no_access_gate_via` attached the no-access clause to the via road; `directions_ahead_road` «Előre» → «Ön előtt:» (asked as Q3). Ten shop names written as one word («Vasárubolt», «Divatárubolt» …). The three full-screen map labels were lowercase hints → capitalised verbal-noun labels; quotes restored in the share message and terms of use; «fülhallgató» → «fejhallgató»; «megjelenítéséhez» (visual) dropped from the units setting; English «library» in the credits translated. All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track`, no speaker involved.** «Pálya» → «Földút». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was a sports or racing track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 39 flagged, 38 applied. All word choices are AI, `unconfirmed`. Most serious:
- `street_description_since` «óta» is about time → «után».
- `confect_name_to_dead_end` and `confect_name_to_dead_end_via` said the path leads towards the dead end → «%1$s, zsákutca».
- `behavior_scavenger_hunt_callout_next_flag` and `legacy_migration_progress` had a slash that is read aloud or skipped → «összesen».
- `osm_spending_area` was a shopping area → «Rövid tartózkodásra szolgáló terület»; `osm_sump_buster` said it protects vehicles → «Alacsony járműveket megállító akadály»; `osm_rescue_station` was an ambulance station → «Műszaki mentőbázis».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.

Also changed: `route_waypoint_progress`, `markers_no_markers_hint_1`, `settings_voice_command_listening_prompt_description`, `annotation_description_hint`, `tour_create_marker_done`, `callouts_verbosity_description`, `help_text_automatic_callouts_when_2`, `notification_text`, `universal_links_marker_share_message`, `osm_ambulance_station` «Mentőállomás», `osm_rc_car` «Távirányítós autók pályája», `osm_shelter` «Esőbeálló», `osm_monitoring_station` «Mérőállomás», `osm_motor` «Gépjárműbolt», `osm_toilets` «Nyilvános WC», `osm_water` «Vízfelület», `osm_block` «Betontömb», `osm_religion` «Vallási hely», `osm_multi` «Többfunkciós sportlétesítmény», `osm_pylon` «Távvezetékoszlop», `osm_unmanaged_crossing` «Jelzőlámpa nélküli gyalogátkelőhely», `osm_pavillion` «Sportpavilon», `osm_variety_store` «Bazár», `osm_pitch_beachvolleyball` «Strandröplabdapálya», `osm_motocross` «Motokrosszpálya», `osm_climbing` «Mászóhely», `osm_pitch_free_flying` «Siklóernyőzőhely», `osm_consumer_electronics_store` «Elektronikai bolt».

Left for a speaker: `contact_support_recording_title` «utazás rögzítése» is the act of recording; is «útvonalfelvétel» or «utazási felvétel» better for the recording itself?

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_convenience_store` «Vegyesbolt» → «Kisbolt»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Hozzáférési pont» → «Mentési pont»
- `osm_sun_protection` «Napvédő termékek boltja» → «Árnyékolástechnika»
- `osm_coffee` «Kávézó» → «Kávébolt»
- `osm_diving` «Merülés» → «Műugrás»
- `osm_fireplace` «Kandalló» → «Kandallóbolt»
- `osm_insulation` «Szigetelés» → «Épületszigetelő»
- `osm_airfield` «Kisrepülőtér» → «Katonai repülőtér»
- `osm_transit` «Tömegközlekedési útvonal» → «Villamos- vagy metróvonal»
- `osm_navigationaid` «Hajózási jelzőeszköz» → «Légi navigációs berendezés»
- `osm_training_area` «Gyakorlóterület» → «Katonai gyakorlótér»
- `osm_signal` «Jelzőberendezés» → «Vasúti jelző»
- `osm_energy` «Energiaszolgáltató» → «Energetikai szaküzlet»
- `osm_beach_resort` «Strandüdülő» → «Strandfürdő»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_beverages` «Italbolt» → «Italkereskedés». Italbolt is a common Hungarian word for a cheap bar or pub, not a shop selling bottled drinks.
- `osm_games` «Társasjáték- és videojáték-bolt» → «Társasjátékbolt». Names video games, which the comment rules out (they are osm_video_games).
- `osm_chalet` «Hegyi faház» → «Nyaralóház». Says a wooden house in the mountains; the tag is any rented holiday cottage.
- `osm_apartment` «Lakás» → «Apartman». Lakás is somebody's home; Apartman is the word for a flat rented to holidaymakers.
- `osm_horse_stile` «Lóátjáró» → «Átléphető alacsony korlát». Says a crossing for horses, which the comment rules out; it is a low barrier to step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Megfigyelés» → «Térfigyelő kamera»
- `osm_handicraft` «Kézműves bolt» → «Kézműves műhely»
- `osm_range` «Lőtér» → «Katonai lőtér»
- `osm_covered_pavilion` «Fedett pavilon» → «Védőtető»
- `osm_turntable` «Fordítókorong» → «Vasúti fordítókorong»
- `osm_educational_institution` «Oktatási intézmény» → «Oktatási szervezet irodája»
- `osm_free_flying` «Szabadrepülés» → «Siklóernyőzőhely»
- `osm_vacant` «Üres ingatlan» → «Üres üzlethelyiség»
- `osm_terminal` «Közlekedési terminál» → «Repülőtéri terminál»
- `osm_jeweller` «Ékszerbolt» → «Ékszerészműhely»
- `osm_retail` «Kiskereskedés» → «Üzletház»
- `osm_music` «Zeneműbolt» → «Lemezbolt»
- `osm_beacon` «Jelzőfény» → «Hajózási jelzőfény»
- `osm_art` «Művészeti bolt» → «Műkereskedés»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire-kapu» → «Drótkapu».
- `osm_swing_gate` «Lengőkapu» → «Elforduló sorompó».
- `osm_cattle_grid` «Terelőrács» → «Marharács». Terelőrács (a diverting grid) doesn't say what it is; the listener needs to know it is a cattle grid underfoot.
- `osm_cycle_barrier` «Kerékpáros korlát» → «Kerékpáros akadály». Korlát is a railing or handrail; the feature is an obstacle that restricts bicycles.
- `osm_motorcycle_barrier` «Motorkerékpár-korlát» → «Motorkerékpár-akadály». Korlát is a railing or handrail; the feature is an obstacle that keeps motorcycles out.

**2026-12-29 — "to" says that the path arrives (C10, Dave's point), no speaker involved.** «felé» means "towards"; «-ig» is "as far as", with the ending from the {-ig} marker. All `unconfirmed`. `directions_towards_settlement` does mean "towards" and is unchanged.
- `confect_name_to` «%1$s a(z) %2$s felé» → «%1$s a(z) %2$s{-ig}»
- `confect_name_to_via` «%1$s a(z) %2$s felé, %3$s érintésével» → «%1$s a(z) %2$s{-ig}, %3$s érintésével»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Ivóvízcsap» → «Vízcsap»
- `osm_works` «Ipari üzem» → «Gyár»
- `osm_stand_builder` «Standépítő» → «Kiállítási standépítő»
- `osm_public` «Közintézmény» → «Középület»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Nukleáris robbantás helyszíne» → «Nukleáris kísérlet helyszíne»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_bowls` «Bowls» → «Gyepbowling»
- `osm_entrance_named_with_destination` «%1$s, %2$s, innen: %3$s» → «%1$s, %2$s a(z) %3$s felől»
- `osm_fire_flapper` «Tűzcsapó» → «Szikracsapó»
- `osm_survey_point` «Felmérési pont» → «Földmérési pont»
- `osm_mast` «Antennaárboc» → «Magas oszlop»
- `osm_croquet` «Krokett» → «Krokettpálya»
- `osm_clinic` «Klinika» → «Rendelőintézet»
- `osm_tax` «Adótanácsadó iroda» → «Adóügyi iroda»
- `osm_painter` «Festő» → «Szobafestő»
- `osm_trophy` «Trófeabolt» → «Kupa- és érembolt»
- `osm_bunker_silo` «Takarmánysiló» → «Falközi siló»
- `osm_wreck` «Roncs» → «Hajóroncs»
- `osm_castle` «Vár» → «Vár vagy kastély»
- `osm_sinkhole` «Víznyelő» → «Talajbeszakadás»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `confect_name_joins`: «%1$s, amely összeköti a(z) %2$s és a(z) %3$s utakat» → «%2$s és %3$s közötti %1$s». Heard as: collapsed sentence: "The Path, which connects the roads A and B, on road"; also calls a car park a road.
- `directions_name_is_currently` (and 1 like it): «%1$s jelenleg %2$s.» → «%1$s távolsága jelenleg %2$s.». Heard as: the library is currently 40 metres, as if that were its size.
- `stationary_on_way`: «Nem mozog a(z) %1$s{úton}» → «Ön egy helyben áll a(z) %1$s{úton}». Heard as: it / he / something is not moving on Main Street, perhaps stuck or broken.
- `confect_name_via` (and 2 like it): «%1$s, %2$s érintésével» → «%1$s, útközben %2$s». Heard as: a path "touching" a staircase, tunnel or bridge, perhaps only passing beside it.
- `directions_cardinal_north_bound` (and 9 like it): «északra tartó» → «északi irány». Heard as: "Milngavie heading to the north": the town or road seems to be going north; a word is missing at the end.
- `directions_crossing_waterway` (and 3 like it): «%1$s feletti áthaladás» → «Áthaladás a(z) %1$s felett». Heard as: "the over-Allander-Water passage": the name of a crossing or an unfinished sentence, not what I am doing.

Left for a speaker, or for code:
- "Via" is now «útközben Lépcső» ("on the way: steps"). It replaces «érintésével», which was heard as "touching". Natural?

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_entering_tunnel_vehicle` (and 2 like it): «Belépés egy alagútba» → «Behaladás egy alagútba». Heard as: stepping into a tunnel; for the named form, "Enter here: Clyde Tunnel", a sign or a login prompt.
- `street_description_since` (and 1 like it): «A(z) %1$s{úton}, a(z) %3$s után %2$s» → «A(z) %1$s{úton}, %2$s távolságra a(z) %3$s után». Heard as: after the park, 630 metres: a loose length that could be something still to come.
- `directions_away_from_settlement`: «eltávolodva ettől: %1$s, %2$s Ön mögött» → «%1$s felől, %2$s távolságra Ön mögött». Heard as: moving away from this: Cumbernauld, 1.3 km behind you.
- `directions_junction_with_ref` (and 1 like it): «Csomópont: %1$s» → «%1$s. számú csomópont». Heard as: a form field read out: "here: Junction: 5"; near two separate junctions.
- `street_description_intersection`: «A(z) %1$s kereszteződése közelében» → «Kereszteződés a közelben: %1$s». Heard as: near Main Street's Station Road junction, or a list that breaks off.
- `confect_name_to` (and 1 like it): «%1$s a(z) %2$s{-ig}» → «%2$s{-ig} vezető %1$s». Heard as: directly "the Path as far as New pathway" after.
- `confect_name_to_locked_gate` (and 3 like it): «%1$s bezárt kapuhoz» → «%1$s, bezárt kapuhoz vezet». Heard as: path to-a-closed-gate, with the verb missing; passage "touching the stairs" is what is forbidden.
- `callouts_audio_beacon_distance`: «Az irányjelző hang jelenleg %1$s távolságra van» → «Az irányjelző hang helye jelenleg %1$s távolságra van». Heard as: the sound itself is 1.2 km away.
- `osm_clock`: «Óra» → «Köztéri óra». Heard as: "hour", "o'clock" or "lesson", like a time with the number missing.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** «beállítva itt:» → «beállítva ide:» in the two beacon-set callouts: «itt» is "here, where you stand", said of a place 380 m away. AI, `unconfirmed`.
