# Czech (cs) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «vy» (vykání), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Czech.** It has been AI-only since
2026-08-21. It is good work structurally:
- The hints are second-person future forms («ztlumíte»), which fit «Dvojitým
  klepnutím %1$s» (C13).
- Traveling/Heading are «Jízda»/«Chůze», which is exactly the vehicle/walking
  split (see `bg.md` BG-T4).
- «%1$s, vede doleva» is descriptive (C11).

One `agreed` defect. Questions: `docs/translation-questions/questions-cs.md` (Q1…Q9).

## Glossary

| English | Czech | Status | Note |
|---|---|---|---|
| Callout | hlášení | `unconfirmed` | Consistent |
| Audio Beacon | zvukový maják | `unconfirmed` | |
| Marker | značka | `unconfirmed` | |
| Waypoint | trasový bod | `unconfirmed` | Ask what Czech map apps (Mapy.cz, Google Maps) call it (C1). See Q2 |
| Landmarks | orientační body | `unconfirmed` | |
| Intersection | křižovatka | `unconfirmed` | |
| Sleep / Snooze | Spánek / Spí ; Dřímá | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Podrobný / Zjednodušený / Základní / Bez zvuku | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Podrobný / Vyvážený / Tichý / Bez zvuku |
| dead end | slepá ulice | `unconfirmed` word; case fixed 2026-09-24. See CS-G1 |

## Rules

### CS-G1 — «do slepá ulice» must be genitive «do slepé ulice» (`confirmed` fixed 2026-09-24)

**2026-12-28:** both dead-end strings now say that the way itself ends, so no case is needed. See the last entry in this file.

**Fixed 2026-09-24:** `confect_name_dead_end` is now «slepé ulice», uploaded to Weblate and verified live.

Rule C9, and Czech is on its list. One string.

### CS-R1 — «Jste připraveni!» is plural (`unconfirmed`)

In vykání, adjectives and participles take the *singular* with the
addressee's real gender («Jste připravený/připravená»). The plural
«připraveni» addresses a group. Apps often use it as a gender-neutral dodge,
and it avoids slashes. Ask whether it sounds acceptable, or whether a
rephrase («Vše je připraveno!») is better.

### CS-C1 — Siri phrases stay in English (`agreed`)

There is no `cs.lproj`. See PL-C1.

## Rejected

Nothing yet.

## Open questions

1. Callout «hlášení»: natural?
2. Waypoint «trasový bod»: what do Czech map apps call a stop along a route?
3. «Jste připraveni!»: OK, or «Vše je připraveno!»? (CS-R1)
4. Snooze «Dřímá»: clear?
5. Is vykání right?
6. Beacon «zvukový maják»: natural? (AI-only term, asked for confirmation)
7. **The four detail levels** (Podrobný / Zjednodušený / Základní / Bez zvuku), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Motorway junctions (C9): «Na M8 u sjezdu 2, Robroyston» since 2026-12-05 (was «u Sjezd 2», nominative after «u»). AI choice: natural? «sjezd» or «exit»/«křižovatka»?
9. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-24 — dead-end case fix applied.** `confect_name_dead_end` → «slepé ulice» (the C9 batch fix across ru, cs, sk, hr, sr, sl, pl and is).

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 27 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** Byte `*_a11y` plurals: the «few» form had no number (read as «kilobajty» for 2–4 kB); `%1$s` restored. `osm_rigger` → «Vazač břemen», `osm_rc_car` → «Auto na dálkové ovládání», full stop added to `settings_reset_button_hint`. Uploaded live.

**2026-09-29 — European batch review.** 13 hints were infinitives or nouns instead of the 2pl future the template needs («přidat»/«Zobrazit»/«výběr»/«sbalit» → «přidáte»/«zobrazíte»/«vyberete»/«sbalíte»…). `faq_controlling_what_you_hear_answer` and `faq_turn_beacon_back_on_answer` named the unmute button «zapnout maják»; now «Zrušit ztlumení majáku», its label. 15 uploaded. Live strings re-checked before upload; uploaded with `--skip-validate` and verified live.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 32 flagged, 26 applied in `6c9839a56`. Findings: `translations/review/2026-09-30-all-languages/cs-findings.json`.
Most serious fixed:
- `directions_generic_train`: Goes into the 'Na %1$s' / 'Jízda … po %1$s' templates, which gives 'Na vlaku' (on the roof of the train) and 'po vlaku' (after the train).
- `directions_generic_tram`: Same as directions_generic_train: 'Na tramvaji' means on top of the tram.
- `faq_holding_phone_flat_answer`: The reflexive is missing: 'všimnete si, že ztiší' reads as 'that it silences [something]'.
Also changed the same day:
- `c85663f73`: `help_text_remote_control_how` now names the real Around Me button, following the English fix.

**2026-12-05 — full review (1697 units), no speaker involved.** 23 flagged, all applied in `a5bf4834b`. Junction strings only follow «u», so genitive «sjezdu %1$s» (asked as Q8); quotes restored around the marker name in the share message; `voice_cmd_not_recognized` «zobrazí» (visual) → «vyjmenuje»; beacon FAQ «maják jako maják» (tautology, C2) → «jako maják na pobřeží, jen pro uši». iOS voices help: «Vylepšená verze», «Čtení a mluvení» (Apple's labels). Place types that shared a word: pylon «Stožár vedení» (= mast), arcade «Zábavní herna» (= gambling «herna»), scuba «Přístrojové potápění», variety store, SES station «Stanice civilní ochrany» (= ambulance station), electrical «Elektroinstalační materiál»; «Hasicí tlumice» (not a word) → «plácačka», «Fast food» → «Rychlé občerstvení», «Klíčová služba» → «Výroba klíčů», construction «Staveniště» (same as construction site, as the English means the same), tea shop, water tank, wilderness hut «Útulna», sailing «Jachting», rugby league, bunker silo, trade «Stavebniny». All AI choices, `unconfirmed`.

**2026-12-28 — `osm_track` is «Pěšina», the same word as Path (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". The word before the review was misleading or unclear, and «Polní cesta» was tried the same day and undone: Dave prefers Path to a forest or field road. The shared word is deliberate.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 32 flagged, all applied. All word choices are AI, `unconfirmed`. Most serious:
- `route_reverse_name` «pozpátku» is walking backwards → «v opačném pořadí», as on the button.
- `osm_entrance_with_destination` and `osm_entrance_named_with_destination` ran the place name and the entrance together → a comma between them.
- `osm_path` «Cesta» is any road → «Pěšina»; `osm_unmanaged_crossing` «Nezabezpečený přechod» → «Přechod bez semaforů».
- Terms of use: «že aplikace Soundscape není navržena», because the app name alone is masculine.

Words made consistent: menu «nabídka» (was also «menu»), service road «účelová komunikace», delete «odstranit» (was also «smazat»), «mohu» not «můžu». Also changed: `callouts_streets_and_junctions_description` (now covers vehicles), "four quadrants" → «čtyřech směrech», `osm_convenience` «Večerka», `osm_block`, `osm_water`, `osm_ice_stock` «Lední metaná», `osm_observatory` «Hvězdárna», and swimming, climbing, paragliding, beach volleyball, toy shop and ferry terminal names that differed for the same English.

**2026-12-28 — changes from the full review undone after checking the map data, no speaker involved.** `osm_paddle_tennis` is «Padel» again. The English note says padel, and in OpenStreetMap most courts tagged `sport=paddle_tennis` are padel courts: about 91% of the 1,180 are outside the US and Canada, where real paddle tennis is rare. Don't change it to paddle tennis.

**2026-12-28 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. All the new wording is `unconfirmed`. Changed:
- `confect_name_to_dead_end` and `_via`: «%1$s, slepá ulice». «do slepé ulice» was heard as leading into another street. This replaces the wording in CS-G1, so the genitive is no longer needed.
- Passing over and under: «Pod vámi %1$s» / «Nad vámi %1$s». «Nadjezd» and «Podjezd» are structures.
- `stationary_on_way` «Stojíte na»; `directions_name_is_currently…` «vzdálenost nyní»; `osm_ticket` «Prodej lístků»; `intersection_approaching_intersection_distance` «Křižovatka za %1$s».

Not changed: «do» with the app's own place words («do Poštovní schránka»), and «značka» for Marker, which can be heard as a road sign.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_chalet` «Horská chata» → «Prázdninová chata»
- `offline_maps_extract_damaged` «Poškozeno – smazat a stáhnout znovu» → «Poškozeno – odstranit a stáhnout znovu»
- `offline_map_details_delete` «Smazat offline mapu» → «Odstranit offline mapu»
- `advanced_markers_and_routes_clear_all_button` «Smazat všechny značky a trasy» → «Odstranit všechny značky a trasy»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Přístupový bod» → «Bod záchrany»
- `osm_sun_protection` «Obchod s ochranou proti slunci» → «Stínicí technika»
- `osm_coffee` «Kavárna» → «Obchod s kávou»
- `osm_diving` «Potápění» → «Skoky do vody»
- `osm_fireplace` «Krb» → «Obchod s krby»
- `osm_craft` «Řemeslné potřeby» → «Výtvarné potřeby»
- `osm_rigger` «Vazač břemen» → «Výroba takeláže»
- `osm_rc_car` «Auto na dálkové ovládání» → «Dráha pro RC modely aut»
- `osm_insulation` «Izolace» → «Zateplování budov»
- `osm_airfield` «Přistávací plocha» → «Vojenské letiště»
- `osm_transit` «Linka veřejné dopravy» → «Trať tramvaje nebo metra»
- `osm_navigationaid` «Plavební znak» → «Letecké navigační zařízení»
- `osm_training_area` «Cvičná oblast» → «Vojenský výcvikový prostor»
- `osm_signal` «Signalizační zařízení» → «Železniční návěstidlo»
- `osm_energy` «Energetická společnost» → «Obchod s energetickou technikou»
- `osm_beach_resort` «Plážový resort» → «Pláž s vybavením»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_swing_gate` «Otevírací branka» → «Otočná závora». "Otevírací branka" is a small gate that opens, for people; this is a pole that turns sideways to let vehicles through.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Sledovací systém» → «Bezpečnostní kamera»
- `osm_handicraft` «Obchod s ručními pracemi» → «Rukodělná dílna»
- `osm_range` «Střelnice» → «Vojenská střelnice»
- `osm_apartment` «Byt» → «Apartmán»
- `osm_covered_pavilion` «Krytý altán» → «Zastřešení»
- `osm_multi` «Víceúčelové zařízení» → «Víceúčelové sportoviště»
- `osm_turntable` «Točna» → «Železniční točna»
- `osm_forestry` «Lesnictví» → «Lesní správa»
- `osm_climbing_adventure` «Lezecký park» → «Lanový park»
- `osm_educational_institution` «Vzdělávací instituce» → «Kancelář vzdělávací organizace»
- `osm_free_flying` «Bezmotorové létání» → «Místo pro paragliding»
- `osm_vacant` «Volné prostory» → «Prázdný obchod»
- `osm_terminal` «Terminál» → «Letištní terminál»
- `osm_games` «Obchod s hrami» → «Obchod s deskovými hrami»
- `osm_jeweller` «Klenotnictví» → «Zlatnická dílna»
- `osm_retail` «Maloobchod» → «Budova s obchody»
- `osm_music` «Hudebniny» → «Obchod s deskami a CD»
- `osm_beacon` «Signální maják» → «Námořní signální maják»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Hampshirská branka» → «Drátěná branka».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Vodní kohoutek» → «Vodovodní kohoutek»
- `osm_works` «Průmyslový závod» → «Továrna»
- `osm_stand_builder` «Výrobce stánků» → «Stavba veletržních stánků»
- `osm_public` «Veřejné zařízení» → «Veřejná budova»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Místo jaderného výbuchu» → «Místo jaderných testů»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_snow_net` «Protisněhová zábrana» → «Protilavinová zábrana»
- `osm_cheese` «Sýrárna» → «Obchod se sýry»
- `osm_cosmetics` «Kosmetika» → «Obchod s kosmetikou»
- `osm_trophy` «Obchod s trofejemi» → «Obchod s poháry a medailemi»
- `osm_transportation` «Dopravní zařízení» → «Budova veřejné dopravy»
- `osm_skating` «Kluziště» → «Bruslařská plocha»
- `osm_seafood` «Obchod s mořskými plody» → «Obchod s rybami a mořskými plody»
- `osm_pumping_station` «Čerpací stanice vody» → «Přečerpávací stanice»
- `osm_castle` «Hrad» → «Hrad nebo zámek»
- `osm_rescue_station` «Záchranná stanice» → «Stanice záchranářů»

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `confect_name_via` (and 4 like it): «%1$s přes %2$s» → «%1$s, cestou %2$s». Heard as: a path over the top of a tunnel, or across some stairs; the main entrance is beyond the tunnel.
- `street_description_since` (and 1 like it): «Na %1$s, %2$s od %3$s» → «Na %1$s, %2$s za %3$s». Heard as: 630 metres from the park, with no hint that it has been passed.
- `directions_towards_settlement` (and 1 like it): «směrem k %1$s, %2$s daleko» → «směr %1$s, vzdálenost %2$s». Heard as: towards Cumbernauld, 1.6 km far away / fleeing from Cumbernauld.
- `relative_degrees_direction`: «one: na %1$s stupních | few: na %1$s stupních | many: na %1$s stupních | other: na %1$s stupních» → «one: ve směru %1$s stupně | few: ve směru %1$s stupňů | many: ve směru %1$s stupně | other: ve směru %1$s stupňů». Heard as: on 140 degrees, like an oven setting or a temperature.
- `callouts_verbosity_set` (and 1 like it): «Podrobnost hlášení: %1$s» → «Podrobnost hlášení: režim %1$s». Heard as: "level of detail: simplified", with a masculine ending that matches nothing.
- `directions_heading_n` (and 15 like it): «Chůze na sever» → «Jdete na sever». Heard as: "a walk to the north", like the name of an activity.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. «Na pěšině spojující…», «do poštovní schránky», «těsně za pěšinou». The label «, cestou Most» keeps the nominative. An AI choice, `unconfirmed`.
