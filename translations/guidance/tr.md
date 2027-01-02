# Turkish (tr) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | 2026-02-17 (Toro Inoue, ~36 lines) and 2026-08-21 (Oğuz Ersen, 1 line), both via Weblate |
| Register | Formal «siz» («Hazırsınız!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

Turkish has two small human contributions (Toro Inoue added the language in
2026-02, and Oğuz Ersen is an active Turkish Weblate translator). The rest
is AI. The corpus has **the most serious structural problem found in any
language**: suffixes hard-coded onto placeholders (TR-G1). The authored Siri
phrases (`tr.lproj`) match the help text. Questions:
`docs/translation-questions/questions-tr.md` (Q1…Q10).

## Glossary

| English | Turkish | Status | Note |
|---|---|---|---|
| Callout | anons | `unconfirmed` | |
| Audio Beacon | Sesli İşaret | `unconfirmed` | |
| Marker | Kayıtlı Nokta | `unconfirmed` | "Saved point". A nice descriptive choice |
| Waypoint | Ara Nokta | `unconfirmed` | |
| Landmarks | Simge Yapılar | `unconfirmed` | |
| Intersection | kavşak | `unconfirmed` | |
| Sleep / Snooze | Uyku Modu ; Erteleme Modu | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Ayrıntılı / Sadeleştirilmiş / Temel / Sessiz | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Ayrıntılı / Dengeli / Sakin / Sessiz |
| dead end | çıkmaz sokak | `unconfirmed` | |

## Rules

### TR-G1 — Suffixes on placeholders are resolved in code (`fixed`, 2026-09-25)

18 strings attached a fixed case suffix to a substituted name or number
(«%1$s'de», «%2$s'e yakın», «%3$s'ın %2$s. ara noktasında»). Turkish
suffixes follow the vowel harmony and final sound of the word they attach
to, so a fixed form was wrong for about half of all names («İstanbul'de»,
«3'ın»).

On 2026-09-25 all 18 were rewritten on Weblate into archiphoneme markers,
'{DA} '{DAn} '{A} '{I} '{In}, which `resolveGrammarMarkers()` (C18) resolves
once the name is known. **New strings must use the markers**, never a
fixed suffix:

| Case | Write | Becomes |
|---|---|---|
| Locative | `%1$s'{DA}` | 'de 'da 'te 'ta, 'nde 'nda |
| Ablative | `%1$s'{DAn}` | 'den 'dan 'ten 'tan, 'nden 'ndan |
| Dative | `%1$s'{A}` | 'e 'a 'ye 'ya, 'ne 'na |
| Accusative | `%1$s'{I}` | 'ı 'i 'u 'ü, 'yı…, 'nı… |
| Genitive | `%1$s'{In}` | 'ın 'in 'un 'ün, 'nın… |

Known limits, for the reviewer to judge:
- Place names ending in a possessive («Atatürk Caddesi», «Moda Parkı»,
  «Havalimanı») take the extra n. They're recognised by a list of common
  generic nouns plus the -sı/-si ending, so an unusual one («Eminönü») gets
  the plain form.
- Loanwords with front-vowel suffixes («Kemal'e», «saat'e») follow the
  spelling instead, so they'd get «Kemal'a».
- Non-Turkish names go by spelling («Moor Road'a»).
- The apostrophe is kept even where TDK would drop it for an institution
  name. It isn't heard.

`confect_name_to` was «%1$s'{DAn} %2$s'{A}», "from X to Y" (C10). Since 2026-12-28
it is «%2$s'{A} giden %1$s», the same construction as `_via` (wording
`unconfirmed`, open question 2).

### TR-B1 — Mixed hint forms (`agreed` defect, `fixed` 2026-09-29, wording `unconfirmed`)

The template «%1$s için çift dokunun» needs a «-mek/-mak» verbal noun before
«için», and 21 of the 43 hints have one («ilerlemek»). The others are
imperatives («sesli işareti sessize al»), which give «…sessize al için çift
dokunun». This is the rare case where the **hints** should change, to the
«-mek» form. That form likely also suits Android TalkBack's Turkish frame, but ask a
TalkBack user to confirm before sweeping, since the hints feed both
platforms (C13).

**Swept 2026-09-29** at the maintainer's request. All 21 imperative hints are
now «-mek/-mak» forms, so the 43 hints are consistent. **Correction:** the
sweep was justified at the time by saying `talkback_double_tap_template` is the
Android TalkBack frame. It isn't: it is iOS-only, and Android TalkBack wraps
the hint in its own Turkish phrasing (C13). The «-mek» form is still the one
that fits «… için çift dokunun» on iOS, and probably TalkBack's Turkish frame
too, but that part is unconfirmed. **New hints must use the «-mek» form.**
Open question 3 still asks a speaker, ideally a TalkBack user, how it sounds.

### TR-C1 — Siri phrases are Turkish and live outside Weblate (`agreed`)

The same coupling as FR-C1.

## Rejected

Nothing yet.

## Open questions

1. The automatic suffixes (TR-G1): do they sound right, especially after
   «Caddesi»-type names, numbers and abbreviations?
2. «Moor Road'a giden patika» for "path to Moor Road"? (TR-G1, C10)
3. VoiceOver: «sesli işareti sessize almak için çift dokunun»? (TR-B1)
4. Beacon «Sesli İşaret»: natural?
5. Siri phrases: natural?
6. Callout «anons»: natural? (AI-only term, asked for confirmation)
7. Motorway junctions: «5. Kavşak» reads as "the 5th junction". Better «5 numaralı kavşak» or «Kavşak 5»? Also: is «Vapur İskelesi» or «Feribot İskelesi» right for a ferry terminal, what is a *rigger* (a craft trade) in Turkish, and what is an ice stock (Eisstock) rink? `osm_ice_stock` «Buz Topu Sporu» says "ice ball sport", but the game has no ball (held by the 2026-12-04 review).
8. **The four detail levels** (Ayrıntılı / Sadeleştirilmiş / Temel / Sessiz), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
9. **"Ahead" + road name** (`directions_ahead_road`, C24): «İleride %1$s» since 2026-09-30 (C24; was «düz», AI choice). Natural, or «%1$s ileride»?
10. Anything else.

## Provenance

**2026-02-09 — Toro Inoue** added Turkish and made small edits. **2026-08-21
— Oğuz Ersen**, one line. **2026 — AI passes.** **2026-09-24 — corpus
sweep.**

**2026-09-25 — truncation repaired (C16).** `faq_why_does_beacon_disappear_answer`, `faq_turn_beacon_back_on_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-25 — TR-G1 resolved in code.** All 18 suffixed templates rewritten to
'{DA}/'{DAn}/'{A}/'{I}/'{In} markers, uploaded and verified live, together with
the resolver in `GrammarMarkers.kt`.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `help_text_automatic_callouts_when_2` had lost its bold heading; restored as «**Belirli bir konuma yürürken:**». Beacon styles translated (Dave's decision, as for Romanian): Parıltı, Işıltı, Dokunsal, Çınlama, Düşüş, Sinyal, Tokmak, all `unconfirmed`. Uploaded live.

**2026-09-29 — full review.** 34 fixes, live strings re-checked before upload, uploaded with `--skip-validate` and verified live. Meaning: `directions_approaching_name` «%1$s yaklaşıyor» (the place approaching you) → «%1$s'{A} yaklaşılıyor»; `faq_sleep_mode_battery_question` «Sessiz Mod» → «Uyku Modu»; `help_text_my_location_when` "facing" as «ilerlediğinizi» → «baktığınızı»; `faq_battery_impact_answer` («Pilinizin en çok tükenen kısmı», «Kullanımda olmadığınız»); `faq_tip_beacon_quiet` «susar» → «kısılır»; `tour_start_beacon` past tense «sekmesindeydiniz»; `faq_holding_phone_flat_answer` «tam hacme» → «tam ses düzeyine»; `general_error_add_marker_error` dropped "later"; `first_launch_headphones_message_1` «şimdi alın» → «şimdi takın». Also a typo, a lost `*…*`, and two help texts renamed to the real labels («İşaretin Sesini Aç», «Tamam»). 21 hints swept to «-mek» (TR-B1). **Held:** `osm_rigger` still English; `directions_junction_with_ref` «%1$s. Kavşak» turns a junction ref into an ordinal; ferry terminal «Vapur İskelesi» vs «Feribot İskelesi».

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 48 flagged, 40 applied in `60ae9f0d0`. Findings: `translations/review/2026-09-30-all-languages/tr-findings.json`.
Most serious fixed:
- `confect_name_to_via`: Same C10 from-to reading as confect_name_to ('from the path to Moor Road via steps');
- `confect_name_to_dead_end`: «Patika'dan çıkmaz sokak'a» = 'from the path to the dead-end street': the from-to reading of C10, and it puts an apostrophe+marker on a common noun.
- `confect_name_to_dead_end_via`: Same as confect_name_to_dead_end: from-to reading and a marker on a common noun.
Held for a person: `confect_name_to` (reviewer: open question).
Also changed the same day:
- `ecf310fc7`: `relative_clock_direction` changed so it no longer sounds like a time of day (C20).
- `1094f4f7a`: "ahead" became the template `directions_ahead_road`; Turkish is «İleride %1$s» instead of «düz» (C24).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «demiryolu» / «tramvay hattı», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 22 flagged, 21 applied in `b4fa96d41`. Three home buttons split one word with a line break («Konu\nmum», «Etra\nfımda», «Önüm\nde»), so TalkBack read two words; now whole words like their Siri names, written straight to the XML because `apply` requires the line break (C27; missed by the 2026-10-01 check). OSM false friends and mistranslations: pavilion «Spor Pavyonu» (a «pavyon» is a nightclub) → «Spor Kulübü Binası», drugstore «Eczane» (a pharmacy) → «Kişisel Bakım Mağazası», kiln «Fırın» (a bakery) → «Seramik Fırını», spikes «Lastik Dişleri» (tread) → «Lastik Patlatıcı», shrine «Türbe» (a mausoleum) → «Kutsal Yer», plus trade shop, service area «Dinlenme Tesisi», swing gate, covered pavilion, 9-pin. English "contributors"/"library" in three copyright link texts translated. Precise Location «Kesin Konum» → iOS's «Tam Konum»; landmark «Referans Noktası» → «Simge Yapı» (glossary); feet «Ayak» → «Fit»; «Kaydedilmiş kayıtlı noktanız yok» doubled "saved"; the listening-prompt setting description read as an order. All AI choices, `unconfirmed`. Held: `osm_ice_stock` (added to Q7).

**2026-12-28 — `osm_track`, no speaker involved.** «Pist» → «Toprak yol». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was a racing track or a runway. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 51 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- `contact_support_recording_exclude` «Ekleme» also means "adding" → «Kaydı dahil etme».
- `location_detail_full_screen_hint`, `_exit_full_screen_hint` and `_full_screen_for_edit_hint` are button names, not hints, whatever their keys say → «Haritayı tam ekran yap» and so on. **They are exempt from the «-mek» rule (TR-B1).**
- `relative_left_right_direction_*` were bare nouns («Sol») → «Solda», «Önde», since they are spoken after a place name.
- Help on holding the phone flat: «yatay» is landscape → «ekranı yukarı bakacak şekilde düz».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.
- `osm_chemist` «Eczane» is a pharmacy → «Kişisel Bakım Mağazası»; `osm_fountain` «Çeşme» is a drinking tap → «Fıskiye»; `osm_wreck` «Enkaz» is rubble → «Gemi Enkazı»; `osm_boatyard` was a shipyard; Cowshed and Stable, Fort and Castle, Heliport and Helipad each shared a name.

Words made consistent: «ana menü» (was also «Üst Menü»), «çevrimiçi/çevrimdışı», «Konum Servisleri», «konuşma tanıma», Wi-Fi. Also changed: `voice_engine` «Metin Okuma Motoru», `menu_manage_locale` «Dil ve Bölge», "four quadrants" → «dört yöndeki», the example sentence after the voice command list, `osm_telephone`, `osm_health_food`, `osm_block`, `osm_water`, and running track, toy shop and electronics names that differed for the same English.

**2026-12-28 — changes from the full review undone after checking the map data, no speaker involved.** `osm_paddle_tennis` is «Padel» again. The English note says padel, and in OpenStreetMap most courts tagged `sport=paddle_tennis` are padel courts: about 91% of the 1,180 are outside the US and Canada, where real paddle tennis is rare. Don't change it to paddle tennis. `osm_mast` is «Direk» again. «Anten Direği» was too narrow: in OpenStreetMap about 60% of masts are for communications, but 30% carry lights.

**2026-12-28 — "from path to" corrected, no speaker involved.** `confect_name_to` no longer read as a journey starting at the path (TR-G1, C10). Earlier notes that hold `confect_name_to` for a person are out of date; the question sheet now asks about the new wording.

**2026-12-28 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. All the new wording is `unconfirmed`. Changed:
- `street_description_since`, `directions_on_road_and_settlement_since`: «-ı %2$s geçtiniz». «-dan bu yana» and «-dan beri» are only for time.
- `action_no_route_active` «Etkin rota yok»: «çalan» was heard as ringing or playing music.
- `action_beacon_started` and the two `behavior_scavenger_hunt_callout_next_flag…` strings: «için», because «üzerinde» put the beacon on top of the building.

Not changed: «5. Kavşak» is still a question on the sheet, but the blind reader did hear it as "the fifth junction". «Barınak» was heard as an animal shelter; no replacement is certain, so ask a speaker.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_wilderness_hut` «Dağ Kulübesi» → «Dağ Sığınağı»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Erişim Noktası» → «Acil Durum Konum Tabelası»
- `osm_sun_protection` «Güneş Koruma Dükkanı» → «Tenteci»
- `osm_coffee` «Kahve Dükkanı» → «Kahve Çekirdeği Dükkanı»
- `osm_diving` «Dalış» → «Suya Atlama»
- `osm_fireplace` «Şömine» → «Şömine Mağazası»
- `osm_craft` «El Sanatları Dükkanı» → «Hobi Malzemeleri Dükkanı»
- `osm_rigger` «Rigger» → «Yelkenli Arma Ustası»
- `osm_rc_car` «Uzaktan Kumandalı Araba» → «Model Araba Pisti»
- `osm_food` «Yiyecek Satış Noktası» → «Gıda Mağazası»
- `osm_insulation` «Yalıtım» → «Yalıtım Firması»
- `osm_airfield` «Küçük Havaalanı» → «Askeri Havaalanı»
- `osm_transit` «Toplu Taşıma Rotası» → «Tramvay veya Metro Hattı»
- `osm_navigationaid` «Seyir Yardımcısı» → «Uçak Seyrüsefer Yardımcısı»
- `osm_training_area` «Eğitim Alanı» → «Askeri Eğitim Alanı»
- `osm_signal` «Sinyal» → «Demiryolu Sinyali»
- `osm_energy` «Enerji Şirketi» → «Enerji Ekipmanları Mağazası»
- `osm_beach_resort` «Sahil Tatil Köyü» → «Plaj Tesisi»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_kent_carriage_gap` «Kent Araba Geçidi» → «At Arabası Geçidi». 'Kent' means city and 'araba' means car in Turkish, so it is heard as 'city car passage', the opposite of a gap that stops cars.
- `osm_horse_stile` «At Geçidi» → «Alçak At Bariyeri». It says 'horse crossing', which the comment rules out; it is a low barrier to step over.
- `osm_social_facility` «Sosyal Tesis» → «Sosyal Hizmet Merkezi». In Turkish a 'sosyal tesis' is a leisure facility or restaurant run by a council or institution, not a provider of social services.
- `osm_vacant` «Boş Alan» → «Boş Dükkan». It means 'empty area' or 'open space', not a shop that is empty and closed.
- `osm_reservoir` «Rezervuar» → «Baraj Gölü». In everyday Turkish 'rezervuar' is a toilet cistern.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Gözetleme» → «Güvenlik Kamerası»
- `osm_handicraft` «El Sanatları Dükkanı» → «El Sanatları Atölyesi»
- `osm_range` «Atış Poligonu» → «Askeri Atış Poligonu»
- `osm_apartment` «Daire» → «Tatil Dairesi»
- `osm_chalet` «Dağ Evi» → «Tatil Evi»
- `osm_covered_pavilion` «Üstü Kapalı Çardak» → «Sundurma»
- `osm_multi` «Çok Amaçlı Alan» → «Çok Amaçlı Spor Alanı»
- `osm_turntable` «Döner Platform» → «Lokomotif Döner Platformu»
- `osm_forestry` «Ormancılık» → «Ormancılık Ofisi»
- `osm_climbing_adventure` «Macera Tırmanışı» → «Macera Parkı»
- `osm_educational_institution` «Eğitim Kurumu» → «Eğitim Kurumu Ofisi»
- `osm_free_flying` «Serbest Uçuş Alanı» → «Yamaç Paraşütü Alanı»
- `osm_terminal` «Terminal» → «Havalimanı Terminali»
- `osm_games` «Oyun Dükkanı» → «Kutu Oyunu Dükkanı»
- `osm_jeweller` «Kuyumcu» → «Kuyumcu Atölyesi»
- `osm_retail` «Perakende Dükkanı» → «Mağaza Binası»
- `osm_music` «Müzik Dükkanı» → «Plak ve CD Dükkanı»
- `osm_beacon` «İşaret Feneri» → «Deniz İşaret Feneri»
- `osm_art` «Sanat Dükkanı» → «Sanat Eserleri Dükkanı»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshire Kapısı» → «Tel Çit Kapısı».
- `osm_swing_gate` «Menteşeli Kapı» → «Yana Açılan Bariyer».
- `osm_sally_port` «Kale Çıkış Kapısı» → «Çift Kapılı Güvenlik Girişi». It says 'castle exit gate', but it is a secure entrance that may also be at a prison.
- `osm_cattle_grid` «Hayvan Izgarası» → «Hayvan Engelleme Izgarası». 'Izgara' is also a grill, so it can be heard as an animal grill, and it doesn't say that the grid stops animals.
- `directions_name_is_currently_street_address` «%1$s şu anda %2$s. Sokak adresi: %3$s.» → «%1$s, şu anki uzaklık: %2$s. Sokak adresi: %3$s.». Same fault as directions_name_is_currently: the distance isn't said to be a distance away.
- `directions_name_is_currently` «%1$s şu anda %2$s.» → «%1$s, şu anki uzaklık: %2$s.». 'X is currently 700 metres' doesn't say that this is how far away it is, as the comment asks.
- `confect_name_to_via` «%3$s üzerinden %2$s'{A} giden %1$s» → «%2$s'{A} giden, %3$s içeren %1$s». 'Üzerinden' also means 'over the top of', which the comment rules out, so 'Tünel üzerinden' puts the path above the tunnel.
- `confect_name_via` «%2$s üzerinden %1$s» → «%2$s içeren %1$s». 'Üzerinden' also means 'over the top of', which the comment rules out, so 'Tünel üzerinden' puts the path above the tunnel.
- `confect_name_to_dead_end_via` «%2$s üzerinden çıkmaza giden %1$s» → «Çıkmaza giden, %2$s içeren %1$s». 'Üzerinden' also means 'over the top of', which the comment rules out, so 'Tünel üzerinden' puts the path above the tunnel.
- `confect_name_to_locked_gate_via` «%2$s üzerinden kilitli kapıya giden %1$s» → «Kilitli kapıya giden, %2$s içeren %1$s». 'Üzerinden' also means 'over the top of', which the comment rules out, so 'Tünel üzerinden' puts the path above the tunnel.
- `confect_name_to_no_access_gate_via` «%2$s üzerinden girişi yasak kapıya giden %1$s» → «Girişi yasak kapıya giden, %2$s içeren %1$s». 'Üzerinden' also means 'over the top of', which the comment rules out, so 'Tünel üzerinden' puts the path above the tunnel.
- `osm_kissing_gate` «Turnike Kapı» → «Yaya Çit Kapısı». 'Turnstile gate' names a different barrier and is easily confused with osm_turnstile 'Turnike'.

**2026-12-29 — "to" and "via" made exact (Dave's point, C10), no speaker involved.** «içeren» ("containing") didn't say that it is on the way. The ending comes from the {DAn} marker. All `unconfirmed`.
- `confect_name_to_via` «%2$s'{A} giden, %3$s içeren %1$s» → «%3$s'{DAn} geçerek %2$s'{A} giden %1$s»
- `confect_name_via` «%2$s içeren %1$s» → «%2$s'{DAn} geçen %1$s»
- `confect_name_to_dead_end_via` «Çıkmaza giden, %2$s içeren %1$s» → «%2$s'{DAn} geçerek çıkmaza giden %1$s»
- `confect_name_to_locked_gate_via` «Kilitli kapıya giden, %2$s içeren %1$s» → «%2$s'{DAn} geçerek kilitli kapıya giden %1$s»
- `confect_name_to_no_access_gate_via` «Girişi yasak kapıya giden, %2$s içeren %1$s» → «%2$s'{DAn} geçerek girişi yasak kapıya giden %1$s»

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Sanayi Tesisi» → «Fabrika»
- `osm_ses_station` «Acil Yardım İstasyonu» → «Afet ve Acil Durum İstasyonu»
- `osm_public` «Kamu Tesisi» → «Kamu Binası»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Nükleer Patlama Alanı» → «Nükleer Deneme Alanı»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_adult_gaming_centre` «Yetişkin Oyun Merkezi» → «Kumar Makineleri Salonu»
- `osm_marketplace` «Çarşı» → «Pazar Yeri»
- `osm_waste_disposal` «Atık Bertarafı» → «Çöp Konteyneri»
- `osm_fishing` «Balıkçılık» → «Balık Tutma Yeri»
- `osm_cycling` «Bisiklet» → «Bisiklet Sporu»
- `osm_bowls` «Çim Topu» → «Çim Bovlingi»
- `osm_model` «Model Dükkanı» → «Maket Dükkanı»
- `osm_trophy` «Kupa Dükkanı» → «Kupa ve Madalya Dükkanı»
- `osm_tax` «Vergi Danışmanlık Bürosu» → «Vergi Bürosu»

Left for a speaker:
- `osm_shelter` «Barınak»: It can be heard as an animal shelter, but no replacement is certain and tr.md records this as a question for a speaker.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_ahead_road_heading_n` (and 23 like it): «İleride %1$s, kuzeye yöneliniyor» → «İleride %1$s, kuzeye ilerliyorsunuz». Heard as: a turn towards the west is being made, by nobody in particular (me? the road?).
- `directions_crossing_waterway`: «%1$s üzerinden geçiliyor» → «%1$s üstünden geçiliyor». Heard as: we are going by way of the B762 (instead of over it).
- `street_description_intersection`: «%1$s kavşağı yakınında» → «%1$s yollarının kavşağı yakınında». Heard as: Main Street, near the Station Road junction (I am on Main Street).
- `osm_clock`: «Saat» → «Meydan Saati». Heard as: time/hour: a time announcement that was cut off.
- `callouts_audio_beacon_distance` (and 1 like it): «İşaret şu anda %1$s uzaklıkta» → «Sesli işaret şu anda %1$s uzaklıkta». Heard as: some sign, signal or mark is 1.2 km away.
- `stationary_on_way`: «%1$s üzerinde hareketsiz» → «%1$s üzerinde duruyorsunuz». Heard as: something motionless on Main Street, like an object or an unconscious person.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `directions_towards_settlement` «%1$s yönünde, %2$s uzaklıkta» → «%2$s uzaklıktaki %1$s yönünde», so that the distance belongs to the town. AI, `unconfirmed`.
