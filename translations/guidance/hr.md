# Croatian (hr) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «Vi» («Spremni ste!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Croatian.** It has been AI-only since
2026-08-21. The VoiceOver template «Dvaput dodirnite da biste %1$s» with
conditional participle hints («utišali») composes correctly. There is one
`agreed` case defect (C9) and one TTS-audible defect (HR-G2). Questions:
`docs/translation-questions/questions-hr.md` (Q1…Q10).

## Glossary

| English | Croatian | Status | Note |
|---|---|---|---|
| Callout | najava | `unconfirmed` | Consistent |
| Audio Beacon | zvučni svjetionik | `unconfirmed` | «svjetionik» = lighthouse, a visual image (C12). See Q2 |
| Marker | oznaka | `unconfirmed` | |
| Waypoint | putna točka | `unconfirmed` | |
| Landmarks | znamenitosti | `unconfirmed` | "Sights", narrower than landmark |
| Intersection | raskrižje | `unconfirmed` | |
| Sleep / Snooze | Mirovanje / U mirovanju ; Odgođeno | `unconfirmed` | «Odgođeno» = "postponed". See Q4 |
| Detailed / Simplified / Essential / Silent | Detaljno / Pojednostavljeno / Osnovno / Bez zvuka | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Detaljno / Uravnoteženo / Tiho / Bez zvuka |
| dead end | slijepa ulica | `unconfirmed` word; case fixed 2026-09-24. See HR-G1 |

## Rules

### HR-G1 — «do slijepa ulica» must be genitive «do slijepe ulice» (`confirmed` fixed 2026-09-24)

**2026-12-28:** both dead-end strings now say that the way itself ends, so no case is needed. See the last entry in this file.

**Fixed 2026-09-24:** `confect_name_dead_end` is now «slijepe ulice», uploaded to Weblate and verified live.

Rule C9, and Croatian is on its list. One string.

### HR-G2 — Gender slashes in first-person FAQ questions (`agreed` defect, wording applied 2026-09-30, `unconfirmed`)

Some FAQ questions are phrased in the *user's* voice, with slashed
participles: `faq_when_to_use_soundscape_question` «Kada bih trebao/la
koristiti Soundscape?», `faq_sleep_mode_battery_question`
«…kako bih smanjio/la…», plus four more (`faq_section_what_is_soundscape`,
`faq_when_to_use_soundscape_answer`, `faq_supported_headsets_question`,
`faq_snooze_mode_battery_question`). A screen reader reads the slash aloud.
This is the same problem as Icelandic IS-G3.

Rephrase impersonally («Kada koristiti Soundscape?», «Kako smanjiti…»),
which is also more natural for FAQ headings. Serbian's equivalents avoid the
slash by using the masculine only («смањио»), which is a different trade-off.

### HR-B1 — Hints are conditional participles (`agreed`, fixed 2026-09-29)

«Dvaput dodirnite da biste %1$s» needs «utišali», «uredili», «dodali», never an imperative («Prikaži») or the informal present («urediš»). Check any new hint.

### HR-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

### HR-G3 — Map names after «cestom» / «Na» (`agreed` defect, fix `unconfirmed`)

24 `directions_along_*` strings say «…cestom %1$s» ("by road X"), which doubles
the street word for names like «Savska cesta», and every «Na %1$s» template
leaves the name undeclined («Na Ilica»). Croatian names carry «ulica», «cesta» or
«trg» at either end and decline with their adjective, so a resolver can't fix
it. Candidate fix is C17's label form; asked as questionnaire Q7.

## Rejected

Nothing yet.

## Open questions

1. Callout «najava»: natural?
2. Beacon «zvučni svjetionik»: odd for a sound?
3. FAQ headings are now gender-free: «Kada koristiti Soundscape?», «Trebaju li mi slušalice?», «Kako štedjeti bateriju?». Natural? (HR-G2)
4. Snooze «Odgođeno»: clear?
5. Landmarks «znamenitosti»: too touristy?
6. Is «Vi» right?
7. Map names after «cestom» / «Na» (HR-G3): «cestom Savska cesta» doubles the
   street word, and «Na Ilica» is undeclined. Would a label form («…, ulica:
   Ilica») sound better? Not fixable in code: the street word sits at either end
   of the name and the adjective declines with it. See C17.
8. **The four detail levels** (Detaljno / Pojednostavljeno / Osnovno / Bez zvuka), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
9. `menu_audio_tutorial` «Vođeni vodič» is a tautology ("guided guide"). Rename? Also touches `tour_welcome`, `tour_cancel`, `menu_audio_tutorial_cancel` (flagged 2026-12-07).
10. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-24 — dead-end case fix applied.** `confect_name_dead_end` → «slijepe ulice» (the C9 batch fix across ru, cs, sk, hr, sr, sl, pl and is).

**2026-09-25 — truncation repaired (C16).** `faq_battery_impact_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Byte `*_a11y` plurals: the «few» form had no number; `%1$s` restored. `osm_helipad` → «Sletište za helikoptere» (it had been «Heliodrom», same as heliport). Uploaded live.

**2026-09-29 — Full review of all 1586 units, 23 fixes uploaded.** There are no human Croatian edits in Weblate, and HR-G2 (the FAQ slashes) was left for Q3. Fixed:
- **`faq_how_to_use_beacon_answer`:** translated from an older English with a sailboat-tacking sentence (C16). Now matches the current English.
- **8 hints (HR-B1).**
- **Beacon «far» → «svjetionik»** (4, including the wrong button name in `tour_start_beacon`).
- **Waypoint «točka rute» → «putna točka»** (4).
- **Help text now uses the real button or screen names:** *Oko mene*, *Pojedinosti o lokaciji*, *Trenutačna lokacija*, *Uključi zvuk svjetionika*.
- **Term and register:** «zanimljivoj točki», and «prolaziš» → «prolazite».

Uploaded with `--skip-validate`; all 23 re-fetched and matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 31 flagged, 10 applied in `11d1b69a1`. Findings: `translations/review/2026-09-30-all-languages/hr-findings.json`.
Most serious fixed:
- `legacy_migration_description`: «prethodne verzije Soundscape» leaves the app name undeclined;
- `legacy_migration_failed`: Undeclined «verzija Soundscape» (should be «Soundscapea»), and «u Postavke, Pomoć» puts the screen name in the wrong case after «u»;
- `osm_pet`: «Trgovina kućnim ljubimcima» means a shop that sells pets;
Held for a person: `faq_section_what_is_soundscape` (reviewer: unconfirmed); `faq_when_to_use_soundscape_question` (reviewer: unconfirmed); `faq_supported_headsets_question` (reviewer: unconfirmed); `faq_sleep_mode_battery_question` (reviewer: unconfirmed); `faq_snooze_mode_battery_question` (reviewer: unconfirmed).
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).

**2026-09-30 — HR-G2 wording applied, on Dave's request.** The five FAQ questions with «trebao/la» / «smanjio/la» were rephrased impersonally: `faq_section_what_is_soundscape` «…i kako ga koristiti?», `faq_when_to_use_soundscape_question` «Kada koristiti Soundscape?», `faq_supported_headsets_question` «Koje slušalice koristiti uz Soundscape?», and the two battery questions «Kako koristiti način rada Mirovanje/Odgoda za smanjenje utjecaja…». Q3 on the sheet now asks whether the new wording is natural. Still open: the six slashes inside the first-person testimonials in `faq_when_to_use_soundscape_answer`, which need a gender picked per quote.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «pruzi» / «tramvajskoj pruzi», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-07 — full review (1697 units), no speaker involved.** 21 fixes in `81827ef8d`: junction callouts in the genitive after «kod» («kod čvora 15»); iOS voices help uses Apple's «Poboljšano», «Čitanje i govorenje», «Pročitani sadržaj»; the lighthouse tautology in `faq_how_to_use_beacon_answer`; share-message quotes restored; `confect_name_joins` → «između» (C10); «na zaslonu *Postavke*» (C28); Serbian «atelje» → «atelijer», English «bowls» → «boćanje na travi»; place types that shared a word split (motorsport, works, transformer tower, confectionery). Held: «Vođeni vodič» (asked in Q9); `osm_skating` «Klizalište za rolanje» kept because «Klizalište» is `osm_ice_rink`.

**2026-12-28 — `osm_track` stays «Staza» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Zemljani put» was tried the same day and undone: Dave wants this word replaced only where it is misleading. It is the same word as Path, which is accepted.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 52 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- `directions_transit_stop_with_landmark` «za» read as "intended for" → «blizu».
- `directions_name_goes_left/_right` «skreće» says the road turns → «ide», as in the help.
- `relative_left_right_direction_ahead*` «Naprijed» is the command "forward!" (C11) → «Sprijeda».
- Help on holding the phone flat: «vodoravno» can mean landscape → «vodoravno, zaslonom prema gore».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.
- `osm_apartment` «Apartman» is a holiday let → «Stan»; `osm_chemist` «Ljekarna» is a pharmacy → «Drogerija»; `osm_sinkhole` «Ponor» → «Vrtača»; `osm_busway` was a bus lane.

Words made consistent: permission «dozvola», note «bilješka», details «Pojedinosti», service road «pristupna cesta», start a beacon «postavi», «trenutačn-», closing quote ”, Wi-Fi. Headphone buttons are now Croatian in the help: *prethodno*, *sljedeće*, *pokreni/pauziraj* (were English). Also changed: `menu_manage_locale` «Jezik i regija», "four quadrants" → «smjera», `faq_why_not_every_business_question`, `osm_block`, `osm_water`, `osm_variety_store`, `osm_observatory` «Zvjezdarnica», and running track, climbing and paragliding names that differed for the same English.

**2026-12-28 — changes from the full review undone after checking the map data, no speaker involved.** `osm_paddle_tennis` is «Padel tenis» again. The English note says padel, and in OpenStreetMap most courts tagged `sport=paddle_tennis` are padel courts: about 91% of the 1,180 are outside the US and Canada, where real paddle tennis is rare. Don't change it to paddle tennis. `osm_mast` is «Stup» again. «Antenski stup» was too narrow: in OpenStreetMap about 60% of masts are for communications, but 30% carry lights.

**2026-12-28 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. All the new wording is `unconfirmed`. Changed:
- `confect_name_to_dead_end` and `_via`: «%1$s bez izlaza». «do slijepe ulice» was heard as leading into another street. This replaces the wording in HR-G1, so the genitive is no longer needed.
- `stationary_on_way` «Stojite na»: «Ne krećete se na» was heard as "you are not going to".
- `directions_along_facing_*` «duž ceste»; `directions_away_from_settlement` «dalje od»; `callouts_nothing_to_call_out_now` «nema ničega za najavu».

Not changed: «preko» in the `_via` strings has the wrong case with the app's own words, and is heard as "over" a tunnel. «uključuje» was suggested, but it may sound like a list of contents, so ask a speaker.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Pristupna točka» → «Oznaka lokacije za hitne službe»
- `osm_sun_protection` «Trgovina za zaštitu od sunca» → «Izrada tendi i sjenila»
- `osm_diving` «Ronjenje» → «Skokovi u vodu»
- `osm_fireplace` «Kamin» → «Trgovina kaminima»
- `osm_rigger` «Montažer» → «Radionica brodske opute»
- `osm_rc_car` «Automobil na daljinsko upravljanje» → «Staza za RC automobile»
- `osm_beauty` «Trgovina proizvodima za ljepotu» → «Kozmetički salon»
- `osm_food` «Prodajno mjesto hrane» → «Trgovina hranom»
- `osm_insulation` «Izolacija» → «Izolater»
- `osm_airfield` «Uzletište» → «Vojno uzletište»
- `osm_transit` «Linija javnog prijevoza» → «Tramvajska ili metro linija»
- `osm_navigationaid` «Navigacijsko pomagalo» → «Navigacijska oznaka za zrakoplove»
- `osm_training_area` «Poligon za obuku» → «Vojni poligon»
- `osm_signal` «Signal» → «Željeznički signal»
- `osm_energy` «Energetska tvrtka» → «Trgovina energetskom opremom»
- `osm_beach_resort` «Plažno ljetovalište» → «Uređena plaža»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_kiln` «Peć za pečenje» → «Peć za opeku i vapno». "Peć za pečenje" is an oven for baking or roasting food, which the comment rules out.
- `osm_waste_disposal` «Odlagalište otpada» → «Kontejneri za otpad». "Odlagalište otpada" is a landfill, not the bins where people bring household rubbish.
- `osm_apartment` «Stan» → «Apartman». "Stan" is a private home; the corrected comment describes a holiday let, which is exactly what "apartman" means in Croatian.
- `osm_swing_gate` «Vrata na otvaranje» → «Zakretna rampa». "Vrata na otvaranje" means a door that opens, but this is a bar across the road that turns sideways.
- `osm_horse_stile` «Prijelaz za konje» → «Niska prepreka na stazi za konje». "Prijelaz za konje" is a road crossing for horses, which the comment rules out; it is a low barrier to step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Videonadzor» → «Nadzorna kamera»
- `osm_handicraft` «Trgovina ručnim radovima» → «Radionica rukotvorina»
- `osm_range` «Streljana» → «Vojno strelište»
- `osm_chalet` «Planinska kućica» → «Kuća za odmor»
- `osm_covered_pavilion` «Natkriveni paviljon» → «Natkriveni prostor»
- `osm_multi` «Višenamjensko» → «Višenamjenski sportski prostor»
- `osm_turntable` «Okretna platforma» → «Željeznička okretnica»
- `osm_forestry` «Šumarstvo» → «Šumarija»
- `osm_climbing_adventure` «Pustolovno penjanje» → «Adrenalinski park»
- `osm_educational_institution` «Obrazovna ustanova» → «Ured obrazovne ustanove»
- `osm_free_flying` «Slobodno letenje» → «Mjesto za paragliding»
- `osm_vacant` «Prazan prostor» → «Prazan poslovni prostor»
- `osm_terminal` «Terminal» → «Terminal zračne luke»
- `osm_games` «Trgovina igrama» → «Trgovina društvenim igrama»
- `osm_jeweller` «Zlatarnica» → «Zlatarska radionica»
- `osm_retail` «Prodavaonica» → «Zgrada s trgovinama»
- `osm_music` «Trgovina glazbom» → «Prodavaonica ploča i CD-ova»
- `osm_beacon` «Signalna oznaka» → «Pomorska signalna oznaka»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire vrata» → «Žičana vrata».
- `osm_sally_port` «Obrambeni prolaz» → «Osigurani ulaz». "Obrambeni prolaz" ("defensive passage") does not convey a secure, controlled entrance to a prison or fortress.
- `directions_name_is_currently_street_address` «%1$s je trenutačno %2$s. Adresa je %3$s.» → «%1$s, trenutačna udaljenost: %2$s. Adresa je %3$s.». "X je trenutačno 700 metara" states a measurement of the place, not how far away it is.
- `directions_name_is_currently` «%1$s je trenutačno %2$s.» → «%1$s, trenutačna udaljenost: %2$s.». "X je trenutačno 700 metara" states a measurement of the place, not how far away it is.
- `confect_name_to_via` «%1$s do %2$s preko %3$s» → «%1$s do %2$s, usput %3$s». "preko" says "over the top of" (wrong for a tunnel) and needs a genitive that the filled-in word lacks; hr.md holds this for a speaker.
- `confect_name_via` «%1$s preko %2$s» → «%1$s, usput %2$s». "preko" says "over the top of" (wrong for a tunnel) and needs a genitive that the filled-in word lacks; hr.md holds this for a speaker.
- `confect_name_to_dead_end_via` «%1$s bez izlaza preko %2$s» → «%1$s bez izlaza, usput %2$s». "preko" says "over the top of" (wrong for a tunnel) and needs a genitive that the filled-in word lacks; hr.md holds this for a speaker.
- `confect_name_to_locked_gate_via` «%1$s do zaključanih vrata preko %2$s» → «%1$s do zaključanih vrata, usput %2$s». "preko" says "over the top of" (wrong for a tunnel) and needs a genitive that the filled-in word lacks; hr.md holds this for a speaker.
- `confect_name_to_no_access_gate_via` «%1$s do vrata sa zabranom prolaza preko %2$s» → «%1$s do vrata sa zabranom prolaza, usput %2$s». "preko" says "over the top of" (wrong for a tunnel) and needs a genitive that the filled-in word lacks; hr.md holds this for a speaker.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_stand_builder` «Izrada štandova» → «Izrada sajamskih štandova»
- `osm_ses_station` «Postaja hitne službe» → «Postaja civilne zaštite»
- `osm_public` «Javni objekt» → «Javna zgrada»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Mjesto nuklearne eksplozije» → «Mjesto nuklearnog pokusa»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_monitoring_station` «Motriteljska stanica» → «Mjerna postaja»
- `osm_trade` «Obrtnička trgovina» → «Trgovina za obrtnike»
- `osm_metal_construction` «Metalne konstrukcije» → «Radionica za obradu metala»
- `osm_antiques` «Antikvarijat» → «Trgovina antikvitetima»
- `osm_amusement_arcade` «Igraonica s automatima» → «Igraonica s videoigrama»
- `osm_adult_gaming_centre` «Salon s automatima» → «Automat klub»
- `osm_basket_maker` «Košaraš» → «Izrada košara»
- `osm_clinic` «Klinika» → «Poliklinika»
- `osm_bowls` «Kuglanje na travi» → «Boćanje na travi»
- `osm_payment_centre` «Platno mjesto» → «Uplatno mjesto»
- `osm_telecommunication` «Trgovina telekomunikacijskom opremom» → «Telekomunikacijska tvrtka»
- `osm_tax` «Ured za porezno savjetovanje» → «Ured za porezna pitanja»
- `osm_seafood` «Trgovina morskim plodovima» → «Ribarnica»
- `osm_sport` «Sportski teren» → «Sportski objekt»

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `osm_clock`: «Sat» → «Javni sat». Heard as: A clock, or an hour.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. «Na stazi između…», «do dječjeg igrališta». Along a way without a name, «cestom» gives way to the word itself: «prema sjeveru stazom». The label «usput Most» keeps the nominative. An AI choice, `unconfirmed`.
