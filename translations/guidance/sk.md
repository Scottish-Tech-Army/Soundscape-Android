# Slovak (sk) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «vy» (vykanie), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Slovak.** It has been AI-only since
2026-08-21. There are two `agreed` defects: the C9 dead-end case, and an
iOS-only VoiceOver template that doesn't fit the hints (SK-B1, the case
that produced rule C13). Questions: `docs/translation-questions/questions-sk.md` (Q1…Q9).

## Glossary

| English | Slovak | Status | Note |
|---|---|---|---|
| Callout | hlásenie | `unconfirmed` | Consistent |
| Audio Beacon | zvukový maják | `unconfirmed` | |
| Marker | značka | `unconfirmed` | |
| Waypoint | bod trasy | `unconfirmed` | |
| Landmarks | orientačné body | `unconfirmed` | |
| Intersection | križovatka | `unconfirmed` | |
| Sleep / Snooze | Spánok / Spí ; Drieme | `unconfirmed` | |
| Detailed / Simplified / Essential / Silent | Podrobný / Zjednodušený / Základný / Bez zvuku | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Podrobný / Vyvážený / Tichý / Bez zvuku |
| dead end | slepá ulica | `unconfirmed` word; case fixed 2026-09-24. See SK-G1 |

## Rules

### SK-G1 — «do slepá ulica» must be genitive «do slepej ulice» (`confirmed` fixed 2026-09-24)

**Fixed 2026-09-24:** `confect_name_dead_end` is now «slepej ulice», uploaded to Weblate and verified live.

Rule C9, and Slovak is on its list. One string.

### SK-B1 — VoiceOver template needs a frame for infinitives (`agreed` defect, `unconfirmed` wording)

The hints are infinitives («stlmiť zvukový maják», «vypočuť…»), which suits
Android, where TalkBack supplies the frame. The iOS template «Dvojitým
ťuknutím %1$s» ("by double-tapping …") needs a finite verb, so VoiceOver
says «Dvojitým ťuknutím stlmiť zvukový maják». Fix the **template only**
(C13): «Ak chcete %1$s, dvakrát ťuknite» or «Dvojitým ťuknutím môžete %1$s».
One string, iOS-only.

### SK-R1 — «Ste pripravení!» is plural (`unconfirmed`)

The same question as CS-R1.

### SK-C1 — Siri phrases stay in English (`agreed`)

See PL-C1.

## Rejected

Nothing yet.

## Open questions

1. VoiceOver: «Ak chcete stlmiť zvukový maják, dvakrát ťuknite» or
   «Dvojitým ťuknutím môžete stlmiť zvukový maják»? (SK-B1)
2. Callout «hlásenie»: natural?
3. «Ste pripravení!»: OK, or «Všetko je pripravené!»? (SK-R1)
4. Snooze «Drieme»: clear?
5. Is vykanie right?
6. Beacon «zvukový maják»: natural? (AI-only term, asked for confirmation)
7. **The four detail levels** (Podrobný / Zjednodušený / Základný / Bez zvuku), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. Gender-free facing callouts «Čelom na sever» (was masculine «Otočený na sever», C15; applied 2026-12-07, AI choice): natural?
9. Anything else.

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
