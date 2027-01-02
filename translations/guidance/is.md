# Icelandic (is) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units, 769 excluding `osm_*` (2026-09-24) |
| Last native-speaker input | 2025-10-21 (Þorkell Steindal, direct Weblate edits to the legacy `android-app` component) |
| Reporter platform | Weblate, legacy Android app |
| Register | «þú», the only real option in Icelandic. Not a question |

Read with [`_common.md`](_common.md).

---

## Status of this file

Icelandic is between the French and Spanish cases. **One native speaker has
worked on it**: Þorkell Jóhann Steindal (keli@sjonstodin.is; Sjónstöðin is
Iceland's national centre for blind and visually impaired people). He made
five translation commits to the *legacy* `app/src/main/res/values-is` between
2025-09-05 and 2025-10-21, about 390 lines in total. That was before the KMP
migration. His strings were carried into `androidkmp`, then corrected and
extended by AI passes.

His work reads as a fast first pass. It had frequent typos («tvisvr», «pukt»,
«fjalægð», «leið lokiðleið lokið»), all of which have since been fixed, and
nearly everything in lowercase (see IS-S1). His **term choices** are the
valuable part. They still ship, consistently, and are the one thing here a
native speaker actually chose. They are marked `confirmed` in the Spanish
file's sense: "confirmed then, not re-checked since." Everything else is
`unconfirmed`.

The questions for reviewers are in `docs/translation-questions/questions-is.md`, numbered
Q1…Q10 to match the Open questions below.

---

## Glossary

| English | Icelandic | Status | Why |
|---|---|---|---|
| Audio Beacon | hljóðviti | `confirmed` | Þorkell's choice. 71 occurrences, consistent |
| Marker | merki | `confirmed` | Þorkell's choice. 77 occurrences |
| Waypoint | leiðarpunktur | `confirmed` | Þorkell's choice («næsti leiðarpunktur»). 26 occurrences |
| Callout | tilkynning | `confirmed` | Þorkell's choice. 38 occurrences. But Android's Icelandic UI also uses «tilkynningar» for system notifications, the same collision flagged for fr/pl. See Q1 |
| Callouts panel | lýsing á umhverfi | `confirmed` | Þorkell's `callouts_panel_title` |
| Landmarks | kennileiti | `confirmed` | Þorkell's «staðir og kennileiti» |
| Intersection | gatnamót | `confirmed` | Þorkell's choice. 22 occurrences |
| Junction (motorway, with ref) | vegamót | `unconfirmed` | `directions_junction_with_ref` «Vegamót %1$s». AI pass |
| Sleep | dvali (fara í dvala / í dvala) | `confirmed` | Þorkell's choice |
| Snooze | lúr («Í lúra-ham») | `unconfirmed` | Þorkell wrote «Dvala eða Lúra» once in the FAQ, but «Í lúra-ham» is AI-built. See IS-T1 / Q3 |
| Callout Detail | Nákvæmni tilkynninga | `unconfirmed` | AI pass, 2026-09-23 |
| Detailed / Simplified / Essential / Silent | Ítarlegt / Einfaldað / Nauðsynlegt / Þögult | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Ítarlegt / Jafnvægi / Hljóðlátt / Þögult |
| dead end | blindgata | `unconfirmed` | The word is fine. Case fixed 2026-09-24 («blindgötu»). See IS-G1 |

---

## Rules

### IS-G1 — `confect_name_dead_end` must be in the genitive (`confirmed` fixed 2026-09-24)

**Fixed 2026-09-24:** `confect_name_dead_end` is now «blindgötu», uploaded to Weblate and verified live.

The same defect as PL-G1 and rule C9 in `_common.md`: `confect_name_dead_end`
is only ever the `%2$s` of `confect_name_to` «%1$s til %2$s» and
`confect_name_to_via` «%1$s til %2$s um %3$s» (see `WayGenerator.kt`). «til»
governs the **genitive**, and the string is nominative, so the app says
«Stígur til **blindgata**». It should be «til **blindgötu**». Icelandic was
missing from C9's list, so add it there.

The fix is one string, and the grammar is not a matter of opinion. The
reviewers should still see it (Q6), in case they prefer a different
construction altogether.

**2026-12-29:** «til blindgötu» was heard as leading to some other street, so the template is now
«%1$s, blindgata» (AI choice, `unconfirmed`), in the nominative.

### IS-G2 — Street and place names arrive in the nominative (`unconfirmed`, inventory only)

This is the same issue as PL-G1's open side, but much wider in Icelandic,
because Icelandic street names inflect and speakers hear it immediately. Every
template that puts a map name after a preposition gets it wrong:
`directions_on_road` «Á %1$s» → «Á **Laugavegur**» (should be «Á Laugavegi»,
dative), `directions_near_name` «nærri %1$s», `directions_towards_settlement`
«í átt að %1$s», `directions_along_*` «eftir %1$s», `confect_name_to` «til
%1$s», and more.

No string edit can inflect a runtime name. The options are restructuring the
templates so the name stands alone («Gata: Laugavegur» / «Laugavegur, þú ert
hér»), or accepting it. Ask how much it grates before touching the roughly 40
templates involved. See Q5.

### IS-G3 — The user's gender: three conventions in one corpus (`unconfirmed`)

The corpus handles adjectives that agree with «þú» three different ways:

- **slash forms**: «Þú ert tilbúin/n!» (`first_launch_prompt_title`,
  `first_launch_prompt_message`, `tour_create_marker_done`) and «Velkomin/n»
  (`tour_welcome`). **A speech synthesiser reads the slash aloud**, or reads
  «tilbúin» and then a stray «n». This is the worst option for this app's
  users
- **feminine/plural only**: `first_launch_welcome_title` «Velkomin!»
- **masculine only**: `faq_markers_function_answer` «…sem þú bættir við sjálfur»

The fix is probably to rephrase all of these so they don't agree («Allt er
tilbúið!», «Velkomið í…» / «Gott að sjá þig»), rather than picking a gender.
That wording needs a speaker. See Q4.

### IS-S1 — Labels start with a capital, like English (`agreed`, fixed 2026-09-25)

147 strings started lowercase where the English is capitalised, a carry-over from
the first pass («hætta við», «lokið», «upphaf leiðar», even full sentences like
«illa gengur að finna staðsetningu.»). The maintainer confirmed this was a
mistake, and all 147 were capitalised on Weblate on 2026-09-25. **New strings
start with a capital wherever the English does.**

Exceptions, deliberately left lowercase:
- `directions_cardinal_*` («norður», «suðaustur»…): the app only ever appends
  them after a comma («Kaffihús, 50 m, norður»), and Icelandic doesn't
  capitalise compass points mid-sentence.
- Hint strings (`*_hint`, `*_acc_hint`), which are lowercase in English too
  because they follow «Tvíbankaðu til að…».

### IS-T1 — Snooze is «Í lúra-ham» (`unconfirmed`)

«lúra» is the verb (to doze), so «lúra-hamur» is an unusual compound. «lúr»
(a nap) might give «Lúrhamur», or the reviewers may prefer to describe what
it does, since it wakes automatically when you move off. Five strings. See Q3.

### IS-T2 — Two different verbs for "double tap" (`unconfirmed`)

`talkback_double_tap_template` is «Tvíbankaðu til að %1$s», and
`faq_controlling_what_you_hear_answer` also says «Tvíbankaðu skjánum með tveimur
fingrum». *(Corrected 2026-09-25: an earlier note said seventeen strings use
«Ýttu tvisvar»; none do. The seventeen are plain «Ýttu á…», "press".)*
«tvíbanka» is not a common verb, so «Ýttu tvisvar til að %1$s» is the candidate,
but ask first. See Q8.

(The missing space in this template was fixed in Weblate on 2026-09-24, see
FR-B1 in `fr.md`. The local file catches up on the next Weblate merge.)

### IS-C1 — Siri command phrases stay in English (`agreed`)

There is no `is.lproj/AppShortcuts.strings`, and Siri does not support
Icelandic as a language at all, so `help_text_assistant_*_ios` has to quote
the English phrases (`*"Soundscape surroundings"*`). Do not translate them,
for the same reasons as PL-C1.

---

## Rejected

Nothing yet. Record anything turned down here with the evidence that made it
attractive (rule C8).

---

## Open questions for the next native-speaker round

These are the questions in `docs/translation-questions/questions-is.md`, in the same order.

1. **Callout «tilkynning»:** does it get confused with phone notifications?
   (glossary)
2. **Waypoint «leiðarpunktur»:** still right? (glossary; checking an earlier choice)
3. **Snooze name.** (IS-T1)
4. **Gender:** how to rephrase «tilbúin/n», «Velkomin/n». (IS-G3)
5. **Street names in the nominative** («Á Laugavegur»): how bad is it? (IS-G2)
6. **«Stígur, blindgata»**, since 2026-12-29 (was «til blindgötu»): natural? (IS-G1)
7. **The four detail levels** (Ítarlegt / Einfaldað / Nauðsynlegt / Þögult), renamed 2026-09-30 (C22), now all
   adjectives: distinct by ear? Better names for the middle two?
8. **«Tvíbankaðu» or «Ýttu tvisvar»?** (IS-T2)
9. **Siri phrases stay English:** OK? (IS-C1)
10. **«Framundan %1$s» and «Þú snýrð í norður»** (2026-12-08, AI choices; were «Áfram %1$s», read as a cheer, and «Stefnir í…», the heading verb): natural?
11. **Anything else.**

*Settled 2026-09-25: labels start with a capital (IS-S1).*

---

## Provenance

**2025-09-05 → 2025-10-21 — native speaker, legacy `android-app` component.**
Þorkell Steindal (Sjónstöðin) translated about 390 lines directly in Weblate
(commits `0e774f7d2`, `88372a500`, `c64fe8d03`, `dcf37fd87`, `e63fb8885`).
He chose the core terminology recorded above as `confirmed`.

**2026-04 → 2026-09 — KMP migration and AI passes.** Strings were carried into
`androidkmp` and completed and corrected by AI passes. The two "Anonymous"
commits (`63225c826`, `db573314c`) are mechanical: the plural conversion and
quote escaping.

**2026-09-24 — corpus sweep, no speaker involved.** Built this file and the
question sheet. Found IS-G1 by checking `WayGenerator.kt`, and IS-G3 by
looking for slashes, which a speech synthesiser reads aloud. Checked that
Þorkell's terms still ship and that his typos are gone. Nothing uploaded.

**2026-09-24 — dead-end case fix applied.** `confect_name_dead_end` → «blindgötu» (the C9 batch fix across ru, cs, sk, hr, sr, sl, pl and is).

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 25 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Home-screen buttons showed a literal `\n`; they now have real line breaks and match the help text: «Mín\nstaðsetning», «Í kringum\nmig», «Fyrir\nframan mig», «Nálæg\nmerki». `osm_gambling` → «Fjárhættuspilastaður», `osm_dock` → «Skipakví», rugby → «Rugbývöllur (rugby league)» / «(rugby union)». Signal was «Merki», the same as Markers: beacon style → «Boð» (hægt / mjög hægt), `osm_signal` → «Merkjaljós». Uploaded live.

**2026-09-29 — European batch review.** 4 hints capitalised or imperative («Fara», «Gera», «Stækka», «veldu») → lower-case infinitives. Help: «Ljúka leið» → «Stöðva leið» (2), «Þagga hljóðvita» → «Slökkva á hljóðvita». Rewritten in full (C16): `faq_supported_phones_answer` (was the old Android-only answer), and three shortened first-pass texts `faq_how_close_to_destination_answer`, `help_text_nearby_markers_when`, `help_text_around_me_when`, which had dropped the button names and that the beacon turns off. New wording `unconfirmed`. 10 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 79 flagged, 72 applied in `e7805f737`. Findings: `translations/review/2026-09-30-all-languages/is-findings.json`.
Most serious fixed:
- `osm_intersection`: Typo «Gatnamot» (missing ó) in a label spoken in callouts;
- `route_detail_action_start_route`: «Upphaf leiðar» is the noun "start of the route", not the action "Start Route";
- `route_detail_action_start_route_reverse`: Same as route_detail_action_start_route: noun «Upphaf leiðar» instead of the action
Held for a person: `terms_of_use_medical_safety_disclaimer` (legal text); `terms_of_use_message` (legal text).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «járnbrautinni» / «sporvagnsleiðinni», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved.** 66 fixes in `9b1944dc6`: invented Icelandic iOS names (iOS-stillingunum, Aðgengi, Raddir, Talað efni, Stillingum/Stillingar in the two iOS permission rows) → Apple's English (iOS has no Icelandic); «Framundan %1$s» (was «Áfram», a cheer) and the 8 facing callouts «Þú snýrð í…» (were «Stefnir», the heading verb), both asked in Q10; distance callouts «að»/«frá» (were temporal «þar til»/«síðan»); dative «Merkjum og leiðum eytt», «sem leiðarpunkti», «Lítið hlið»; gender-free «þú ferð út úr ökutæki» (IS-G3); the truncated callouts-example line (C16); FAQ "every business I pass"; contrast «Birtuskil»; «Hætt við niðurhal»; tutorial names the screen «Upplýsingar um staðsetningu»; credit link text; place names: English words translated (bobsleigh, kitesurfing, darts «pílukast», curling «Krulla»), non-words replaced (notary «Lögbókandi», pottery «Leirkerasmiðja», dormitory «Heimavist»), fire flapper «Slökkviklappa», reservoir «Uppistöðulón», guest house «Gistiheimili», «Orrustustaður», «Príla», and highway/pastry/monument/weir/lifeguard post/plant/motor/convenience store split from the types they shared a word with. Held: `terms_of_use_medical_safety_disclaimer` (legal; it also switches to «þið»). No fix: `osm_bowls` «Bowls».

**2026-12-28 — `osm_track`, no speaker involved.** «Braut» → «Slóði». The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road"; the old word was a racing or railway track. Don't change it back: the English comment used to describe a racing track, and was corrected the same day. It must not share a word with Routes (`routes_title`). AI choice, `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 38 flagged, 37 applied. All word choices are AI, `unconfirmed`. Most serious:
- The 8 `directions_heading_*` callouts (walking) were «Á leið í …», identical to `directions_traveling_*` (vehicle) → «Þú stefnir í …», as `directions_along_heading_*` already said.
- `osm_tax` «Skattstofa» is the tax authority → «Skattaráðgjöf»; `osm_block` «Kubbur» is a toy block → «Steypuklumpur»; `osm_turntable` «Snúningsplata» → «Snúningspallur»; `osm_spikes` «Dekkjagaddar» are tyre studs → «Naglamotta»; `osm_pylon` → «Háspennumastur».
- Place types that shared a word: `osm_cliff` (= rock) → «Þverhnípi», `osm_water_point` (= well) → «Vatnspóstur», `osm_dressmaker` (= tailor) → «Saumastofa».
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.
- `settings_voice_command_listening_prompt_description` did not say what is announced → «Segir frá því að forritið sé að hlusta …».

Also changed: `menu_manage_locale` «Tungumál og svæði», `help_config_voices_content_ios` (two menu names ran together), `voice_cmd_starting_route` «Ræsi leið %1$s», `voice_cmd_speech_recognition_error_client`, `osm_religion`, `osm_rc_car`, `osm_climbing_adventure` «Klifurgarður», `osm_jersey_barrier` «Steyptur vegatálmi», `osm_unmanaged_crossing` «Gangbraut án umferðarljósa», `osm_beauty` «Snyrtistofa», `osm_pavillion` «Íþróttaskáli», and athletics, motocross, swimming, clothing and coffee shop names that differed for the same English. The bracketed rugby glosses of 2026-09-28 are read aloud → «Rugbývöllur» (union), «Völlur fyrir rugby league».

Left for a speaker: `osm_digester` «Rotþró» is a septic tank; is there a usual word for a sewage works digester?

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_airfield` «Flugvöllur» → «Herflugvöllur»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Aðgangsstaður» → «Skilti með neyðarstaðsetningu»
- `osm_sun_protection` «Sólarvarnaverslun» → «Markísu- og gardínugerð»
- `osm_coffee` «Kaffihús» → «Kaffibúð»
- `osm_diving` «Köfunarsvæði» → «Dýfingasvæði»
- `osm_fireplace` «Arinn» → «Arinverslun»
- `osm_craft` «Handverksbúð» → «Föndurbúð»
- `osm_chemist` «Lyfjabúð» → «Hreinlætisvöruverslun»
- `osm_food` «Matstaður» → «Matarbúð»
- `osm_insulation` «Einangrun» → «Einangrunarþjónusta»
- `osm_transit` «Almenningssamgönguleið» → «Sporvagna- eða neðanjarðarlestarlína»
- `osm_navigationaid` «Siglingaleiðsögutæki» → «Flugleiðsögubúnaður»
- `osm_training_area` «Æfingasvæði» → «Heræfingasvæði»
- `osm_signal` «Merkjaljós» → «Járnbrautarmerki»
- `osm_energy` «Orkufyrirtæki» → «Orkubúnaðarverslun»
- `osm_beach_resort` «Orlofsstaður við strönd» → «Baðströnd»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_terminal` «Samgöngustöð» → «Flugstöð». «Samgöngustöð» is a general transport hub; an airport terminal is «flugstöð».
- `osm_bird_hide` «Fuglakofi» → «Fuglaskoðunarskýli». «Fuglakofi» is a hut for birds, not a hut from which people watch them.
- `osm_roundhouse` «Hringhús» → «Eimreiðaskemma». «Hringhús» is just a round house, which the comment rules out; this is a building where locomotives are kept and repaired.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Eftirlit» → «Eftirlitsmyndavél»
- `osm_handicraft` «Handverksbúð» → «Handverksverkstæði»
- `osm_range` «Skotæfingasvæði» → «Skotæfingasvæði hersins»
- `osm_apartment` «Íbúð» → «Orlofsíbúð»
- `osm_chalet` «Fjallabústaður» → «Orlofshús»
- `osm_multi` «Fjölnota» → «Fjölnota íþróttasvæði»
- `osm_turntable` «Snúningspallur» → «Snúningspallur fyrir lestir»
- `osm_forestry` «Skógrækt» → «Skrifstofa skógræktar»
- `osm_educational_institution` «Menntastofnun» → «Skrifstofa menntastofnunar»
- `osm_free_flying` «Frjálst flug» → «Svifvængjasvæði»
- `osm_vacant` «Autt húsnæði» → «Tóm verslun»
- `osm_games` «Leikjabúð» → «Spilabúð»
- `osm_jeweller` «Skartgripaverslun» → «Gullsmiður»
- `osm_retail` «Smásöluverslun» → «Verslunarhús»
- `osm_music` «Tónlistarbúð» → «Plötubúð»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_kent_carriage_gap` «Kent-vagnagap» → «Stauraröð». «Gap» in Icelandic is a gaping mouth or void, so this word-for-word copy is not understood; the feature is a row of posts.
- `osm_horse_stile` «Hestastigi» → «Lág hindrun á reiðstíg».
- `osm_debris` «Rusl» → «Laust grjót og brak». «Rusl» is litter; this is rubble or loose material that obstructs the way.
- `osm_hampshire_gate` «Hampshire-hlið» → «Vírhlið».
- `osm_swing_gate` «Hlið sem sveiflast» → «Slá sem opnast til hliðar».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Iðnaðarverksmiðja» → «Verksmiðja»
- `osm_stand_builder` «Básasmiður» → «Sýningarbásasmiður»
- `osm_public` «Opinbert rými» → «Almenningsbygging»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_apartments` «Íbúðir» → «Fjölbýlishús»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_farm_auxiliary` «Bæjarbygging» → «Útihús»
- `osm_video_games` «Leikjavöruverslun» → «Tölvuleikjabúð»
- `osm_transformer_tower` «Rafmagnsturn» → «Spennistöð»
- `osm_water_works` «Vatnsveita» → «Vatnshreinsistöð»
- `osm_assembly_point` «Samkomusvæði» → «Söfnunarsvæði í neyð»
- `osm_plasterer` «Pússari» → «Múrari»
- `osm_orienteering` «Rötunarsvæði» → «Rathlaupasvæði»
- `osm_lock_gate` «Slusshlið» → «Skipastigahlið»
- `osm_bunker_silo` «Bunkersíló» → «Votheysgryfja»
- `osm_milestone` «Áfangasteinn» → «Vegalengdarmerki»

Left for a speaker:
- `osm_river` «Á»: «Á» is the correct everyday word but is a single sound that may be misheard alone, while «fljót» means a large river; only a speaker can weigh this.

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_crossing_waterway` (and 3 like it): «Farið yfir %1$s» → «Þú ferð yfir %1$s». Heard as: Go across the railway (an instruction).
- `directions_along_facing_n` (and 7 like it): «Þú snýrð í norður eftir %1$s» → «Þú ert á %1$s og snýrð í norður». Heard as: You turn north along Main Street.
- `directions_along_traveling_n` (and 7 like it): «Ferðast í norður eftir %1$s» → «Á leið í norður eftir %1$s». Heard as: To travel north along the M80 (nobody named; could be an instruction).
- `confect_name_to_dead_end` (and 1 like it): «%1$s til blindgötu» → «%1$s, blindgata». Heard as: Haymarket to a cul-de-sac: a way leading to some other street that is a dead end.
- `directions_cardinal_north_bound` (and 9 like it): «Norður» → «í norðurátt». Heard as: A stop called Avenel Road South-east.
- `stationary_on_way`: «Kyrrstaða á %1$s» → «Þú ert kyrr á %1$s». Heard as: A standstill on Main Street, like stopped traffic.
- `intersection_approaching_intersection_distance` (and 1 like it): «Gatnamót í %1$s fjarlægð» → «Gatnamót framundan, %1$s». Heard as: A junction 10 metres away, with a plain grammar mistake.
- `relative_left_right_direction_ahead_left` (and 3 like it): «Framan til vinstri» → «Fyrir framan til vinstri». Heard as: In the rear part of the place, on the right.
- `osm_train_station` (and 1 like it): «Lestastöð» → «Lestarstöð». Heard as: Train station, slightly mispronounced.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_name_is_currently` (and 1 like it): «%1$s er núna %2$s.» → «%1$s: fjarlægðin er núna %2$s.». Heard as: Milngavie Library is now 40 metres (in size).
- `directions_near_name`: «Nærri %1$s» → «Í grennd við %1$s». Heard as: Near, junction 5 (wrong case).
- `directions_name_goes_left` (and 2 like it): «%1$s til vinstri» → «%1$s, til vinstri». Heard as: A path to Main Street to the left; the direction sticks to the destination.
- `street_description_relative_before`: «Á %1$s rétt fyrir %2$s» → «Á %1$s, rétt áður en komið er að %2$s». Heard as: Just before, in time; or cut off.
- `relative_degrees_direction`: «one: á %1$s gráðum | other: á %1$s gráðum» → «one: stefna %1$s gráða | other: stefna %1$s gráður». Heard as: At 140 degrees, like an oven.
- `osm_lawyer`: «Lögmaður» → «Lögmannsstofa». Heard as: A lawyer (a person) 20 metres north.
- `osm_park`: «Grænt svæði» → «Almenningsgarður». Heard as: Some green area.
- `action_no_route_active`: «Engin leið er í spilun» → «Engin leið er í gangi». Heard as: No route is being played back, like a video.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. «Á stíg sem tengir…», «til bílastæðis», «um tröppur». An AI choice, `unconfirmed`.

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** «%2$s í burtu» → «fjarlægð %2$s» in the two beacon-set callouts: «í burtu» needs the accusative («64 kílómetra»), which a filled-in distance can't take. AI, `unconfirmed`.
