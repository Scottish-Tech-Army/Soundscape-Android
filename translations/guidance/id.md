# Indonesian (id) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` (Weblate code `id`, resource dir `values-in`, see [[compose-resources-indonesian-in-vs-id]]) |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «Anda» (497, no «kamu»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Indonesian.** It has been AI-only since
2026-08-21. It is grammatically sound: «Ketuk dua kali untuk %1$s» composes
with the hints, and «%1$s ke %2$s» is fine under C10. The problems are two
terms with the wrong sense. Questions: `docs/translation-questions/questions-id.md` (Q1…Q9).

## Glossary

| English | Indonesian | Status | Note |
|---|---|---|---|
| Callout | pemberitahuan | `unconfirmed` | 70. Also the everyday word for phone notifications. See ID-T1 |
| Audio Beacon | Suar Audio | `unconfirmed` | **«suar» is a flare or signal light**, a visual thing. See ID-T2 |
| Marker | Penanda | `unconfirmed` | |
| Waypoint | Titik Rute | `unconfirmed` | |
| Landmarks | Landmark | `unconfirmed` | English left as is. «Tengara» exists but is rarely used |
| Intersection | persimpangan | `unconfirmed` | |
| Sleep / Snooze | Tidur / Menunda | `unconfirmed` | «Sedang Menunda» = "postponing". See Q4 |
| Detailed / Simplified / Essential / Silent | Rinci / Sederhana / Esensial / Senyap | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Rinci / Seimbang / Ringkas / Senyap |
| dead end | jalan buntu | `unconfirmed` | |
| Traveling / Heading | Melaju / Berjalan | `agreed` | Correct vehicle/walking split (BG-T4) |

## Rules

### ID-T1 — Callout «pemberitahuan» vs system notifications (`unconfirmed`)

The same collision as fr/pl/bg. Alternatives: «informasi suara», «keterangan».
Ask before sweeping 70 strings.

### ID-T2 — Beacon «Suar» has a visual meaning (`unconfirmed`)

C12: a blind user is told to follow a "flare". «Suar Audio» may still be
understood, since «mercusuar» (lighthouse) is also a guiding metaphor. It
needs a native ear. There are 140 occurrences, so ask before touching it.

### ID-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

## Rejected

Nothing yet.

## Open questions

1. Callout «pemberitahuan»: confused with phone notifications? (ID-T1)
2. Beacon «Suar Audio»: does it sound right for a *sound* you follow? (ID-T2)
3. Waypoint «Titik Rute»: natural, or is «titik jalan» better? What does Google Maps say? (The 3 «titik jalan» were unified to «titik rute» on 2026-09-29.)
4. Snooze «Menunda»: clear?
5. Landmarks: keep «Landmark» or use «Tengara»?
6. Is «Anda» right?
7. **The four detail levels** (Rinci / Sederhana / Esensial / Senyap), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Ahead callout «%1$s di depan» (2026-12-08, was «Lurus %1$s», read as "straight X"; C24, AI choice): natural?
9. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-29 — full review.** 48 fixes. Help, FAQ and a few UI strings still used English "beacon", "marker" and "waypoint" (38 strings) → «suar», «penanda», «titik rute» like the rest of the UI; button names now match the labels («Nonaktifkan/Aktifkan Suara Suar», «Simpan sebagai Penanda», «Penanda Terdekat»). If ID-T2 replaces «suar», one sweep covers it all. Waypoint «titik jalan» (3) → «titik rute» (ID Q3 still asks which is natural). Home button «Sekitar Saya» → «Di Sekitar Saya», matching its help page, six help texts and Siri; `tour_around_me` follows. Three hints lower-cased / made me- verbs. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 16 flagged, 15 applied in `a541af19b`. Findings: `translations/review/2026-09-30-all-languages/id-findings.json`.
Most serious fixed:
- `osm_wreck`: A bare 'Bangkai' means a carcass or corpse.
- `osm_rowing`: 'Dayung' is the oar itself.
- `osm_farm`: 'Pertanian' is 'agriculture', the activity.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «jalur kereta» / «jalur trem», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved.** 24 fixes in `9b67e68ff`: iOS voices help quotes Apple's «Ditingkatkan», «Baca & Ucapkan», «Konten Lisan»; «%1$s di depan» (was «Lurus %1$s», C24; asked in Q8); full-screen map buttons are labels; «menampilkan» → lists/reads out for spoken text; snooze message «dalam mode tunda»; home screen «layar utama» everywhere; terms-of-use quotes and the service agreement title translated; place names: «Sepak Bola» for the three football codes, mine shaft «Lubang Tambang», bracketed glosses dropped (croquet, lifeguard posts), key cutter, apartments, dock, raceway, builders' merchant and tax adviser. Lifeguard base and lifeguard post both «Pos Penjaga Pantai». No fix: `osm_spending_area` «Area Perbelanjaan».

**2026-12-28 — `osm_track` stays «Trek» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Jalan Tanah» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 33 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- `sleep_wake_on_leave` «Bangun Saat Pergi» told the user to wake up → «Bangunkan Saat Pergi», like «Bangunkan Sekarang», also where the help quotes it.
- `directions_transit_stop_with_landmark` «untuk» ("intended for") → «dekat»: the second name is a landmark near the stop.
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` had English word order → a comma between the two names.
- `menu_manage_locale` «Lokal» means "local" → «Bahasa dan Wilayah».
- `osm_path` «Jalur» is any lane → «Jalan Setapak»; `osm_stonemason` «Tukang Batu» is a bricklayer → «Pemahat Batu»; `osm_escape_game` «Ruang Pelarian» was a room for fugitives → «Escape Room»; `osm_boatyard` was a shipyard → «Galangan Perahu».

Words made consistent: to call out «memberitahukan» (not «mengumumkan»), home screen «layar utama», service road «jalan servis», flat «mendatar», Wi-Fi. Also changed: `osm_pylon`, `osm_block`, `osm_water`, `osm_pitch_cycling`, `osm_boules`, `osm_karting`, `osm_netball`, `osm_pitch_bowls`, and athletics, motocross and climbing names that differed for the same English.

**2026-12-28 — changes from the full review undone after checking the map data, no speaker involved.** `osm_mast` is «Tiang» again. «Tiang Antena» was too narrow: in OpenStreetMap about 60% of masts are for communications, but 30% carry lights.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_variety_store` «Toko Serba Ada» → «Toko Serba Murah»
- `osm_general` «Toko Serba Ada» → «Toko Kelontong»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Titik Akses» → «Papan Lokasi Darurat»
- `osm_sun_protection` «Toko Pelindung Matahari» → «Toko Awning dan Kerai»
- `osm_coffee` «Kedai Kopi» → «Toko Biji Kopi»
- `osm_diving` «Menyelam» → «Loncat Indah»
- `osm_fireplace` «Perapian» → «Toko Perapian»
- `osm_craft` «Toko Kerajinan» → «Toko Bahan Kerajinan»
- `osm_chemist` «Toko Obat» → «Toko Perawatan Diri»
- `osm_rigger` «Teknisi Rigging» → «Bengkel Tali Kapal Layar»
- `osm_rc_car` «Mobil Kendali Jarak Jauh» → «Sirkuit Mobil Remote Control»
- `osm_beauty` «Toko Kecantikan» → «Salon Kecantikan»
- `osm_food` «Gerai Makanan» → «Toko Makanan»
- `osm_insulation` «Insulasi» → «Kontraktor Insulasi»
- `osm_airfield` «Lapangan Terbang» → «Lapangan Terbang Militer»
- `osm_transit` «Rute Transit» → «Jalur Trem atau MRT»
- `osm_navigationaid` «Alat Bantu Navigasi» → «Alat Bantu Navigasi Udara»
- `osm_training_area` «Area Latihan» → «Area Latihan Militer»
- `osm_signal` «Sinyal» → «Sinyal Kereta Api»
- `osm_energy` «Perusahaan Energi» → «Toko Peralatan Energi»
- `osm_beach_resort` «Resor Pantai» → «Pantai dengan Fasilitas»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_sally_port` «Pintu Keluar Benteng» → «Gerbang Keamanan». The current text says "fortress exit", but this is a secure, controlled entrance, often to a prison.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Pengawasan» → «Kamera CCTV»
- `osm_handicraft` «Toko Kerajinan Tangan» → «Bengkel Kerajinan Tangan»
- `osm_range` «Lapangan Tembak» → «Lapangan Tembak Militer»
- `osm_apartment` «Apartemen» → «Apartemen Liburan»
- `osm_chalet` «Chalet» → «Vila»
- `osm_covered_pavilion` «Paviliun Beratap» → «Kanopi»
- `osm_multi` «Multiguna» → «Arena Olahraga Serbaguna»
- `osm_turntable` «Meja Putar» → «Meja Putar Lokomotif»
- `osm_forestry` «Kehutanan» → «Kantor Kehutanan»
- `osm_climbing_adventure` «Taman Petualangan Panjat» → «Taman Petualangan Tali»
- `osm_educational_institution` «Institusi Pendidikan» → «Kantor Lembaga Pendidikan»
- `osm_free_flying` «Terbang Bebas» → «Lokasi Paralayang»
- `osm_vacant` «Properti Kosong» → «Toko Kosong»
- `osm_terminal` «Terminal» → «Terminal Bandara»
- `osm_games` «Toko Permainan» → «Toko Permainan Papan»
- `osm_jeweller` «Toko Perhiasan» → «Bengkel Perhiasan»
- `osm_retail` «Toko Ritel» → «Gedung Pertokoan»
- `osm_music` «Toko Musik» → «Toko Kaset dan CD»
- `osm_art` «Toko Seni» → «Toko Karya Seni»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_kent_carriage_gap` «Celah Kereta Kent» → «Celah Kereta Kuda». "Kereta" alone is heard as a train; the gap is for horse-drawn carriages.
- `osm_horse_stile` «Tangga Pagar Kuda» → «Palang Rendah Jalur Kuda».
- `osm_hampshire_gate` «Gerbang Hampshire» → «Gerbang Kawat».
- `osm_swing_gate` «Gerbang Ayun» → «Palang Putar».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_paddle_tennis` «Tenis Paddle» → «Padel»
- `osm_works` «Pabrik Industri» → «Pabrik»
- `osm_public` «Fasilitas Umum» → «Gedung Publik»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Lokasi Ledakan Nuklir» → «Lokasi Uji Coba Nuklir»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_window_blind` «Toko Tirai Jendela» → «Toko Kerai Jendela»
- `osm_kitchen` «Toko Dapur» → «Toko Kitchen Set»
- `osm_sailmaker` «Pembuat Layar» → «Pembuat Layar Kapal»
- `osm_water_point` «Titik Air» → «Tempat Pengisian Air»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `osm_road`: «Jalan» → «Jalan Tanpa Nama». Heard as: an order: walk to the playground, straight on.
- `street_description_since` (and 1 like it): «Di %1$s, %2$s sejak %3$s» → «Di %1$s, %2$s setelah %3$s». Heard as: 630 metres "since (the time of)" the park; not clear whether it has been passed.
- `confect_name_to_dead_end` (and 1 like it): «%1$s ke jalan buntu» → «%1$s yang buntu». Heard as: from Haymarket to some dead-end road.
- `osm_entrance_with_destination` (and 1 like it): «%1$s, %2$s» → «%2$s %1$s». Heard as: path to Douglas House, whose main entrance is through a tunnel.
- `osm_shelter`: «Tempat Berlindung» → «Tempat Berteduh». Heard as: a refuge from danger.
- `directions_name_is_currently_street_address`: «%1$s saat ini berjarak %2$s. Alamat jalannya adalah %3$s.» → «%1$s saat ini berjarak %2$s. Alamatnya %3$s.». Heard as: its "street address", or the address of the way there.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_name_goes_left` (and 4 like it): «%1$s, ke kiri» → «%1$s, mengarah ke kiri». Heard as: Gavin's Mill Road, go right.
- `directions_junction_with_ref` (and 1 like it): «Persimpangan %1$s» → «Persimpangan Nomor %1$s». Heard as: at a five-way junction.
- `directions_ahead_road` (and 8 like it): «%1$s di depan» → «Di depan ada %1$s». Heard as: path to the recycling bin that is ahead.
- `directions_on_road_and_settlement` (and 1 like it): «Di %1$s dan tidak jauh dari %2$s» → «Di %1$s, tidak jauh dari %2$s». Heard as: a road joining a car park, Station Road and something not far from Orchardhill.
- `confect_name_no_access_gate` (and 2 like it): «Gerbang dilarang masuk» → «Gerbang terlarang untuk umum». Heard as: path to a gate; entry by the steps is forbidden.
- `directions_along_facing_n` (and 7 like it): «Menghadap ke utara di sepanjang %1$s» → «Menghadap ke utara di %1$s». Heard as: facing north throughout the length of Main Street.
- `osm_clock`: «Jam» → «Jam Kota». Heard as: "hour": the start of a time announcement.
- `osm_lawyer` (and 2 like it): «Pengacara» → «Kantor Pengacara». Heard as: a lawyer (a person) 20 metres away.

**2026-12-31 — `check-translations.py` findings fixed, no speaker involved.** AI choices, `unconfirmed`. `osm_stone` «Batu» → «Batu Besar» (a single boulder); `osm_rock` keeps «Batu».
