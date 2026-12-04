# Bengali (bn) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Last native-speaker input | **none yet** |
| Register | Formal «আপনি» («আপনি প্রস্তুত!»), `unconfirmed` |

Read with [`_common.md`](_common.md).

## Status of this file

**No native speaker has reviewed Bengali.** It has been AI-only since
2026-08-21. Structurally sound: the VoiceOver hints are «-তে» infinitives
that compose correctly with «%1$s ডাবল ট্যাপ করুন», and `confect_name_to`
«%2$s পর্যন্ত %1$s» avoids the C10 misreading. The open items are term
choices. Questions: `docs/translation-questions/questions-bn.md` (Q1…Q10).

## Glossary

| English | Bengali | Status | Note |
|---|---|---|---|
| Callout | কলআউট (66) / ঘোষণা (33) | `unconfirmed` | **Split corpus**. Even the settings disagree: «ঘোষণা চালু করুন» vs «কলআউট বিবরণ». See BN-T1 |
| Audio Beacon | অডিও বীকন | `unconfirmed` | Loanword (C12) |
| Marker | মার্কার | `unconfirmed` | |
| Waypoint | ওয়েপয়েন্ট | `unconfirmed` | Loanword. See Q3 |
| Landmarks | ল্যান্ডমার্ক | `unconfirmed` | |
| Intersection | মোড় | `unconfirmed` | |
| Sleep / Snooze | ঘুম / স্নুজ | `unconfirmed` | «ঘুম» is a noun on a button. See Q4 |
| Detailed / Simplified / Essential / Silent | বিস্তারিত / সরলীকৃত / প্রয়োজনীয় / নীরব | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was বিস্তারিত / ভারসাম্যপূর্ণ / শান্ত / নীরব |
| dead end | শেষ প্রান্ত | `unconfirmed` | "Far end", which may not mean a dead-end street. «কানাগলি» is the usual word. See BN-T2 |

## Rules

### BN-T1 — Pick one word for Callout (`unconfirmed`)

The corpus uses two words for the same concept (C12). Whichever wins, sweep
the other: about 33 or 66 strings, including verb forms (C3).

### BN-T2 — «শেষ প্রান্ত» for dead end (`unconfirmed`)

This lands in `confect_name_to` as «শেষ প্রান্ত পর্যন্ত পথ», which reads as
"path up to the far end". «কানাগলি» (a blind alley) is the usual term. Ask.

### BN-C1 — Siri phrases stay in English (`agreed`)

There is no `bn.lproj`. See PL-C1.

### BN-B1 — Hint form (`agreed`, fixed 2026-09-29)

Hints are «-তে» infinitives to fit «%1$s ডাবল ট্যাপ করুন»; never «…করুন» imperatives. Check any new hint.

## Rejected

Nothing yet.

## Open questions

1. Callout: «কলআউট» or «ঘোষণা»? (BN-T1)
2. Beacon «অডিও বীকন»: understood?
3. Waypoint: «ওয়েপয়েন্ট» or a Bengali word?
4. Sleep/Snooze: «ঘুম» / «স্নুজ»: natural as button and status labels?
5. Dead end: «শেষ প্রান্ত» or «কানাগলি»? (BN-T2)
6. Is «আপনি» right?
7. **The four detail levels** (বিস্তারিত / সরলীকৃত / প্রয়োজনীয় / নীরব), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
8. **"Ahead" + road name** (`directions_ahead_road`, C24): «%1$s সামনে» since 2026-09-30, name first like «%1$s-এর কাছে» (AI choice; was «সামনে %1$s»). Natural by ear?
9. **Water: «জল» or «পানি»?** The corpus is mostly «জল» (West Bengal: «পানীয় জল», «জলাধার», and `osm_water_fountain` since 2026-12-04), but `osm_water_point` is «পানির কল» (Bangladesh). No variety has been chosen. Which, and should it be one throughout?
10. Anything else.

## Provenance

**2026-08-21 → 2026-09-24 — AI passes only.**
**2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` already gave the iOS menu path in English, so it now reads Accessibility > Read & Speak > Voices, with the "(In iOS versions prior to 26…)" note translated. Uploaded and validated.

**2026-09-29 — Full review of all 1586 units.** 12 fixes uploaded. 5 hints had drifted to «…করুন» imperatives and now use the «-তে» infinitive required by «%1$s ডাবল ট্যাপ করুন» (BN-B1). Help text now uses the real labels «আমার চারপাশ» and «কাছাকাছি স্থান». Uploaded with `--skip-validate` and re-fetched: all matched exactly.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 23 flagged, 20 applied in `f2e2a5ea8`. Findings: `translations/review/2026-09-30-all-languages/bn-findings.json`.
Most serious fixed:
- `help_text_ahead_of_me_how`: The last clause «আপনি প্রায় সবগুলোই আপনার সামনে থাকা বেশ কয়েকটি আগ্রহের স্থান» is garbled ('you almost all of them several points of interest in front of you').
- `osm_gas_station`: «গ্যাস স্টেশন» usually means a CNG or gas-cylinder station in Bengali.
- `settings_keep_value`: This is a TalkBack hint (SettingsComponents.kt passes it to talkbackHint), so it follows 'Double tap to'.

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «রেললাইন» / «ট্রামলাইন», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — five-string check across all languages, no speaker involved.** The three full-screen map buttons are spoken as labels, but had the «-তে» hint form; now commands («…করুন», «…বের হন») (`0172f7236`).

**2026-12-04 — full review (1697 units), no speaker involved.** 12 flagged, 11 applied in `17fd06c95`: a spoken reply that said the command list would be «দেখাবে» (shown), now «শোনাবে»; «নিজের ভাষা» (own language) for your own Siri wording; and mistranslated or misspelt OSM types (trade shop, tax office, builder, stonemason, dyke, sport venue, drinking fountain, perfumery, «দূরবিন»). `osm_water_fountain` now uses «জল», like most of the corpus, which raised Q9. Held: `open_in_app_change`, which TalkBack reads after "Double tap and hold to" (needs «-তে») but iOS uses as an action name (needs a label); one string can't do both, in any language.
