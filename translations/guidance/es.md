# Spanish (es) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 translated units (2026-09-24) |
| Last native-speaker input | 2026-10-13 (JJ, on the rewritten help and FAQ, via Dave) |
| Reporter platform | GitHub issues, Weblate comments — Android and general |
| Register | Informal «tú» everywhere, no exceptions (Dave's call, 2026-09-24 — see ES-R1) |

Read with [`_common.md`](_common.md).

---

## Status of this file

Unlike `pl.md`, this is **not** a fresh AI pass reacting to nothing. JJ
Gatchalian, a native Spanish speaker and assistive-technology instructor who
also maintains translations for Soundscape Community, did real work on this
corpus directly in Weblate through May 2026 (GitHub issue #881 and four
related issues), converting large parts of the UI from formal to informal
register and fixing specific strings. He marked his own fixes **Approved** in
Weblate, which exempts them from being overwritten by later AI translation
passes.

This file was built by reading that thread (not a fresh review) and sweeping
the *current* corpus to check how completely his decisions actually landed —
they didn't, entirely: see ES-R1. Nothing here has been re-confirmed by JJ
since May; treat `confirmed` as "confirmed then, unswept since" rather than
"confirmed today."

---

## Glossary

| English | Spanish | Status | Why |
|---|---|---|---|
| Callout | aviso | `confirmed` | 40 occurrences, consistent |
| Audio Beacon | señal (de audio) | `confirmed` | 77 occurrences, consistent |
| Marker | marcador | `confirmed` | 84 occurrences, consistent |
| Detailed / Simplified / Essential / Silent | Detallado / Simplificado / Esencial / Silencioso | `confirmed` | English renamed 2026-09-30 (C22), retranslated from «Equilibrado» / «Discreto». Confirmed 2026-10-24 by a native speaker via JJ: «Esencial» sounded formal at first, but fits the level's purpose and its synonyms were worse |
| Waypoint | punto de ruta | `confirmed` | 24 occurrences, consistent. **One deliberate exception:** `routes_no_routes_hint_1` says «puntos de referencia» (ES-M1) |
| Sleep Mode | modo de suspensión | `confirmed` | 8 occurrences; lowercase mid-sentence is correct Spanish style, not a drift from the English title case |
| Snooze Mode | modo de aplazamiento | `confirmed` | 5 occurrences, consistent |
| Manage Callouts | Administrar avisos | `confirmed` | From JJ's FAQ edit (issue #892 attachment) |
| Headphones | auriculares | `confirmed` | JJ 2026-10-13: *"most Latin Americans should be able to understand it through context. We shouldn't use the word "audífonos" because that could mean "hearing aids" in Spain Spanish."* 14 uses in 12 strings, consistent. «audífonos» appears once, correctly, in `osm_hearing_aids` («Tienda de audífonos») |

---

## Rules

### ES-R1 — Informal «tú» everywhere, no exceptions (`confirmed` by JJ, 2026-09-24)

**JJ, #881 (2026-09-24):** *"thanks for making the entire text informal. I liked your decision because the default Android Spain Spanish hints are written with informal Spanish."* The original rationale follows.

JJ's stated plan (issue #881, opening comment): convert the app from formal to
informal/friendly pronouns and conjugations "to match the more friendly tone
of the English." He later carved out one exception in issue #892: FAQ
answers should **stay formal**, in his own words *"so that I could tell which
version of Soundscape I use since I contribute to both projects"* — i.e. a
bookkeeping reason specific to him personally, not a claim about what's
better for users.

**2026-09-24: Dave overruled that exception.** His reasoning for keeping FAQ
formal isn't a consideration for this project — the whole app is informal,
full stop. This supersedes the two-register version of this rule that an
earlier pass of this file recorded.

- **Everything: informal «tú»** («puedes», «tu», «pulsa»). No `faq_*`/`help_*`
  carve-out.

**A 2026-09-24 sweep of the live 1522-unit corpus found two kinds of drift
from this rule, now both fixed with concrete rewrites in
`/tmp/translation-review/es-findings.json` (95 units total, `high` confidence —
this is regular tú-conjugation, not a term decision):**

1. **26 general-UI strings** (onboarding, errors, hints, settings
   descriptions, the About screen, release notes) were still formal «usted» —
   e.g. `talkback_double_tap_template` ("Pulse dos veces para%1$s", the
   template every TalkBack hint is built from — highest-leverage single fix,
   since every hint currently reads formal-verb + informal-object mid-sentence:
   "Pulse dos veces para moverte"), `routes_no_routes_hint_1` ("Cree una ruta
   para usted..."), `legacy_migration_title`, `new_version_info_details`, and
   others. Likely added or touched by an AI pass after JJ's May sweep, since
   they read exactly like the "before" state he described.
2. **69 `faq_*`/`help_*` strings** were formal, matching JJ's now-overruled
   exception — the bulk of this sweep. Converted to «tú» throughout: possessives
   (su → tu), object pronouns (le → te), and verb conjugations across every
   mood these FAQ answers use (imperative, present, future, subjunctive).
   `faq_supported_phones_answer` and `help_offline_page_title` were checked
   and left alone — their apparent "usted" markers turned out to be
   third-person references to Soundscape itself ("Soundscape **está**
   disponible..."), not the reader. `help_text_remote_control_how` similarly
   needed no change: its button-by-button descriptions are impersonal
   ("Reproducir/Pausa: Activa o desactiva...", describing what the button
   does, not addressing the reader) and read the same in either register.

The **`help_text_assistant_*` cluster (9 strings, the Gemini/Siri voice-command
help)** was already informal before this sweep, despite living under `help_*`
— it just happened to already match where the rule ended up. No longer an
inconsistency to flag; left as-is.

### ES-R2 — The informal "tap" verb is «Pulsa», not «Toca» (`confirmed` by JJ, 2026-09-24)

**JJ, #881:** *"it was a good thing you chose 'pulsa' to match the Microsoft heritage. Toca will still be the default in Android because that's what TalkBack uses, and we can't change that. It doesn't matter if iOS doesn't match Android as long as everyone can understand."* So iOS VoiceOver (our template) says «Pulsa» and Android TalkBack (its own frame, C13) says «Toca». That divergence is **expected**, so don't "align" it.

JJ's messages about this are genuinely ambiguous on their own: he discusses
matching Android's own TalkBack Spanish ("Toca dos veces para", informal
"touch") but also says *"The friendly conjugation that I'll end up using is
'Pulsa'"* ("press", matching the original Microsoft Soundscape heritage
wording). Taken alone, it's unclear which verb he settled on.

The live corpus resolves it: every already-informal string that needed this
verb uses **«Pulsa»** (`tour_around_me`, `tour_ahead`: *"Pulsa
\"...\"."*), never «Toca». Treating `talkback_double_tap_template`'s fix
(ES-R1, "Pulse" → "Pulsa") as consistent with this existing choice rather
than introducing a third verb.

---

### ES-N1 — One Spanish for Spain and Latin America: avoid words that change meaning (`agreed`)

We ship one `es`. It follows the es-ES baseline (see Baseline below), but Latin American
users get it too, because there is no `es_419`. **JJ, 2026-10-13 (via Dave), on the
rewritten help and FAQ:** *"some of the AI translation looks specific to Spain Spanish and
not a generic form. For example, the verb "pararse" in Spain Spanish, meaning to hault, as
in when you stop moving, may be confusing for Latin American speakers. Even Duolingo uses
that word's Latin American meaning "to stand up" … we could rephrase that verb with
something like "dejar de moverse"."*

- **Never reflexive «pararse» / «parado» for "stop moving" or "standing still"**
  (`agreed`). Use «dejar de moverse», «no moverse» or «detenerse». The 2026-10-13 sweep
  found one use, `faq_why_does_beacon_disappear_answer` («Cuando te paras» → «Cuando
  dejas de moverte»). The sibling strings already avoid it: «Cuando no te muevas», «Si no
  te estás moviendo», «Cuando te detengas un rato», «Sin movimiento».
- Not affected: the noun «parada» (bus stop, 23 uses), and non-reflexive «parar» for
  "stop speaking" in `help_text_assistant_how_ios`.
- **The wider rule (`agreed`, 2026-10-24):** where a word means different things in Spain
  and Latin America, pick wording both understand. Where Spain's word is only *marked*, not
  misleading, it stays. That covers the inherited place names «Aparcamiento» (7),
  «Aseo(s)» (2), «Gasolinera» (2), «Ayuntamiento», and «móvil» in `osm_mobile_phone` and
  `faq_mobile_data_use_question` (ES-M1). JJ (2026-10-24) on «Aparcamiento»: many Latin
  American speakers don't know it, and «Estacionamiento» (Microsoft's word) is understood
  on both sides but sounds formal in Spain, *"a catch 22"*; the context helps; the other
  words are clear in context. **Dave chose to change nothing.** Don't flag these as
  findings. The search synonyms already accept both sides («estacionamiento», «baño»,
  «bencinera», «celulares»).
- **JJ's own example of the approach (2026-10-13):** «auriculares», not «audífonos», for
  headphones. Spain's word wins here because the Latin American word means something
  else in Spain (hearing aids), while «auriculares» is understood everywhere. So the test
  is "does either side misread it", not "whose word is it".
- A separate `es_419` is not planned: Dave raised it 2026-10-13 as one of two options and
  has not chosen.

### ES-N2 — "A place that matters to you" is «un lugar que te interese» (`agreed`, JJ 2026-10-13)

**JJ:** *"the translation "un lugar que te importe" or "te importa" … sounds a bit too
emotional for this context although they get what it means, kind of like when you care
about someone. The way that Microsoft translated it was more like "un lugar que te
interese" … That translation is a bit rougher, but it has more of the right tone."* A
native speaker JJ consulted said the same. `tour_create_marker_started` already says
«cualquier lugar que te interese»; `help_text_markers_content_1` said «que te importe»
and is the one fix. No «importar» of this kind elsewhere (the other hits are "import a
route").

### ES-G2 — Articles before map names (`fixed` in code, 2026-09-25)

Templates put a raw map name after a preposition: «por Avenida de Mayo», «cerca de
El Corte Inglés». 51 templates now wrap it, «{es:por %1$s}», and
`resolveGrammarMarkers()` (C18) adds the article: «por la avenida de Mayo», «al
pasaje Carabelas», «cerca del Hospital Italiano», «en la 2a Calle Poniente», and a
name's own «El» contracts («del Corte Inglés»). Streets named after a person alone
(«Juan B. Justo», most of Buenos Aires) take no article and are left as they are.
**New templates must wrap map-name prepositions.**

### ES-D1 — Web pages use the app's Sleep/Snooze words (`fixed` 2026-10-01, JJ)

**JJ, 2026-10-01:** *"the release notes for Soundscape in Spanish uses the term "reposo" for Snooze Mode rather than the app's term "aplazamiento". The word "reposo" is confusing because it could mean "sleep" or "snooze" depending on the context. "Reposo" sort of means "rest" in English, and if you think about it, a rest could be either sleeping or just taking a break without actually fully sleeping. I think the web release notes should use the same terms from Microsoft to avoid confusion."*

`docs/release-notes.es.md` (machine-translated) says «modo de reposo» and «despertar al salir». The app says Sleep = «modo de suspensión» (button *Suspender*, status «Suspendiendo»), Snooze = «modo de aplazamiento» (status «Posponiendo»), and the button between them is *Reactivar al salir*. All are Microsoft's and `confirmed` in the glossary above. **«reposo» is never used** for either mode, on any page. The English notes caused part of this (C26): they call the feature "wake on leave" in lowercase and never mention snooze, so the translation had nothing to anchor to.

Applied 2026-10-01, after the English was fixed (C26), to the bullet and the section:

> * ***Reactivar al salir.*** Cuando suspendes Soundscape, el nuevo botón *Reactivar al salir* lo pone en modo de aplazamiento, y se reactiva solo cuando sales del lugar.
>
> ### Modo de suspensión
>
> El modo de suspensión tiene un nuevo botón, ***Reactivar al salir***. Al elegirlo, Soundscape pasa al modo de aplazamiento: se queda en silencio hasta que abandonas la zona y entonces se reactiva solo, algo útil cuando llegas a algún sitio y quieres silencio hasta que vuelvas a salir.

## Rejected

- **«puntos de ruta» in `routes_no_routes_hint_1`** and **«Ahora no» for
  Not now** (2026-09-30). Both attractive for glossary consistency and
  everyday idiom. JJ kept the inherited wording on purpose, see ES-M1.

- **«Te damos la bienvenida» for Welcome** (2026-09-25). It's attractive:
  it's gender-neutral (C15), and it's close to Microsoft's VoiceOver label
  «Le damos la bienvenida». JJ rejected it after asking native speakers, as
  less "fun and snappy" than «¡Bienvenido!», whose masculine form most
  speakers don't mind. See ES-W1.
- **«¡Todo listo!» for "You're ready!"** (2026-09-25). Microsoft's phrase,
  and gender-neutral, but JJ says it means "all done", not "you're ready".

Nothing yet — no feedback in this thread was proposed and then turned down.

---

## ES-M1 — Keep inherited Microsoft wording unless the meaning is wrong (`confirmed`, JJ 2026-09-30)

JJ's answer to the three questions in `questions-es.md` rests on one principle. In his
words: *"I chose to preserve as much of Microsoft's original text and do as
little as possible to change anything if it didn't affect the meaning"* and
*"I didn't want to fix Microsoft's text, they could have done that for a
reason."* He calls it an *"if it ain't broke, don't fix it"* case.

**How to apply:** a review pass may flag inherited text for a wrong
*meaning*, broken grammar or ES-R1 register. It must not flag it for
idiom preference alone («Ahora no» sounds more usual to us). This fits the
Soundscape Community baseline (Dave, 2026-09-25), which is JJ's continuation
of Microsoft's text.

- **Q1 `routes_no_routes_hint_1`: «…como puntos de referencia…» stays.** JJ
  kept Microsoft's wording and thinks Microsoft *"wanted to try to explain to
  beginners that they could use personal landmarks to set up a route."* It is
  a deliberate one-string exception. The Waypoint term everywhere else stays
  «punto de ruta», and «punto de referencia» stays Landmark. Don't "fix" this
  string to match the glossary, and don't copy it to other strings either.
- **Q2 `legacy_migration_not_now`: «No ahora» stays.** JJ checked Spanish
  forums, which accept both forms. He prefers «No ahora» because *"it warns
  screen reader users with the negative word first, especially if they might
  miss it when they crank up the speed."* For a new negative button, put
  the negation first (same reasoning). This was the only "Not now" button when
  swept on 2026-09-30.
- **Q3 `help_text_markers_content_3`: «podrás usarla de la manera habitual»
  (`agreed`).** Here ES-M1 gives way, because the meaning was wrong. «actuar»
  is intransitive, so «podrá actuar» said the beacon would "act". JJ: *"the
  phrase 'podrás usarla' may be a better solution … So let's go with the AI."*
  That wording was already live on 2026-09-30. The `*Marcadores cercanos*`
  markup is still missing.

## Open questions for the reporter

`docs/translation-questions/questions-es.md` asks Q1, `osm_highway` vs `osm_motorway` (both «Autopista»;
the 2026-12-08 review suggested «Vía principal» but held it for a speaker), and Q2, "anything else".

Still waiting for a human: `osm_signal` («Señal» is also the Beacon term), and a device
check of the iOS 26 menu names in `help_config_voices_content_ios`.

*Earlier rounds, all closed:* **Q1 (2026-09-30 round), the detail levels**,
confirmed 2026-10-24 by a native speaker via JJ: «Esencial» sounded too formal to
her at first, but in context (only the callouts that matter for a mental map) it's
right, and none of its synonyms worked as well. No string changes. **Spain-only
place words (ES-N1)**, answered by JJ 2026-10-24 and closed by Dave choosing to change
nothing (see ES-N1). **Q1 «Pulsa»**, confirmed (ES-R2). **Q2, the FAQ
button name** (`faq_snooze_mode_battery_answer`): JJ explained that
Microsoft's FAQ said «Reactivar cuando salga» because Microsoft's iOS button
had a *separate VoiceOver label*, `sleep_wake_up_when_i_leave` ("Wake Up When
I Leave"), while sighted users saw `sleep_ui_wake_on_leave` ("Wake On\nLeave").
That's true of Microsoft's app and of Soundscape Community. **It isn't true
of ours:** `SharedSleepScreen.kt` puts `sleep_wake_on_leave` on the button as
plain text, so VoiceOver and TalkBack both read «Reactivar al salir». The
English FAQ was corrected to match (2026-09-25), and the Spanish FAQ should
say «Reactivar al salir» (`agreed`, to be done when Weblate flags the string).

---

## ES-G1 — Dead end: «Sendero hacia un callejón sin salida» (`confirmed`, JJ 2026-09-25)

JJ: *"For the first case about dead ends, let's go with the AI. A
capitalization in the middle doesn't follow the conventional Spanish
rules."* `confect_name_dead_end` → «un callejón sin salida» (lowercase, with
the article). `confect_name_to` / `_to_via` → «%1$s hacia %2$s» / «%1$s
hacia %2$s vía %3$s». «hacia» also reads naturally with the map names that
fill the same slot («Sendero hacia Calle Mayor»).

## ES-W1 — «¡Bienvenido!» stays masculine; «¡Ya estás listo!» (`confirmed`, JJ 2026-09-25)

A deliberate exception to C15. In JJ's words: *"I think I wrote
'Bienvenido' because it sounds catchier to native speakers … 'Te damos la
bienvenida' isn't as fun and snappy. Although the shorter 'bienvenido' is
masculine, and the user could be female, most native speakers wouldn't
really care."* He also updated Soundscape Community's audio label to
«Bienvenido» to match the visual one. `first_launch_welcome_title` and
`tour_welcome` keep «Bienvenido».

`first_launch_prompt_title` becomes **«¡Ya estás listo!»**. The English
changed from "You're all set!" to "You're ready!", and the AI then produced
«¡Ya está listo!» without converting it to «tú». «Todo listo» was rejected,
because it means "all done" rather than "you're ready".

## ES-R1 exception: the Terms of Use screen is formal

The legal screen (`terms_of_use_message`, `terms_of_use_medical_safety_disclaimer`,
and the rest of `terms_of_use_*`) is formal «usted», in both our app and
JJ's Soundscape Community translation (e.g. «Confirma que Soundscape…»,
«Tenga cuidado…»). It was kept formal when the truncated disclaimer was
restored on 2026-09-25. Legal text in formal register is normal, and it
matches the Community baseline. Don't convert it to «tú» without asking Dave.

## Baseline: Soundscape Community, not Microsoft

**Dave's decision (2026-09-25):** Spanish follows JJ's Soundscape Community
translation (`github.com/soundscape-community/soundscape`,
`apps/ios/GuideDogs/Assets/Localization/es-ES.lproj/Localizable.strings`),
which JJ has maintained since Microsoft's release (latest commit
2026-07-24). It **replaces Microsoft's es-ES as the reference under C14**.
Use `es-ES` for our `es`, not `es-419`: JJ keeps the Latin American file
formal on purpose, and ES-R1 is informal.

Compared 2026-09-25 against our live corpus. 210 shared strings were already
identical. 13 differed audibly, and all 13 were improvements, including
formal leftovers ES-R1 had missed (`first_launch_welcome_description`
«Navegue», `first_launch_headphones_message_1` «desea … tómelos»,
`first_launch_callouts_message` «le ayuda … se encuentra … va») and
`general_error_add_marker_error` «Vuelve a intentarlo». **All 13 uploaded and
verified live.** JJ's «Métrica (metros)» replaces our «Métrico». 136 strings
couldn't be compared because our English has diverged from the Community's.
None of the 13 conflicted with ES-R1 (no case of Community-formal over
our-«tú»). If one ever does, ES-R1 wins.

## Provenance

**2025-08-27 → 2025-09-22 — Luis Carlos, legacy `android-app` component.**
Seven Weblate commits: FAQ answers, help text and hints, in the formal
register. Superseded by JJ's work and ES-R1, but it was human input.

**2026-09-24 — JJ, GitHub #881 (comment 5821176033).** Confirmed ES-R1 (informal
everywhere) and ES-R2 («Pulsa» on iOS, with «Toca» expected from Android
TalkBack). Said «sobre de» was a Microsoft error that he had also fixed in
Soundscape Community, and explained Microsoft's separate VoiceOver label for
the Wake On Leave button (see the closed Q2). For context, he maintains a
**formal** Latin American Spanish translation in Soundscape Community, both to
match Microsoft's usual style (Soundscape, Seeing AI, Teams) and to avoid
clashing with Android's Latin American hints. That concerns a different
project and a different locale, so it doesn't reopen ES-R1 for our `es`. If
this project ever adds `es_419`, that's where his reasoning applies.

**2024-07 → 2024-09 — Microsoft baseline.** The oldest ~360 strings were
copied from Microsoft's professional es-ES localisation of the iOS app (see
`_common.md` C14). That baseline was formal «usted», which is what JJ's May
2026 pass converted away from. So ES-R1's informal rule deliberately
overrides the professional baseline, and that should be defended rather than
"restored" by anyone who compares against Microsoft's files.

**2026-05-06 to 2026-05-13 — native speaker, GitHub issues #881, #885, #889,
#891, #892.** JJ Gatchalian (native Spanish speaker, also a Soundscape
Community translator) did an extensive live-Weblate revision pass: converted
much of the UI from formal to informal register, fixed the double "to to" in
TalkBack hints (#885), lowercased hint first letters and removed trailing
periods to match VoiceOver/iOS convention (#889), and submitted two English +
Spanish text documents with FAQ corrections (attached to #881 and #892). He
explicitly decided FAQ text stays formal, as a way to distinguish this
project's translation from Soundscape Community's (#892). He marked his
direct Weblate edits Approved so they survive later AI passes.

**2026-09-24 — corpus sweep, no speaker involved (this session, first pass).**
Re-read the full issue thread plus its two attached edit documents, then
swept the live `es` corpus (1522 units) against the two-register rule those
issues describe (informal UI, formal FAQ). Found the rule holds in `tour_*`
and most `*_hint` strings but not in a 22-unit cluster of onboarding/error/
migration/settings strings that read like the "before" state JJ described —
likely added or touched after his May pass. Also found a 9-unit cluster
(`help_text_assistant_*`) that's informal inside what should be formal FAQ
territory. Wrote concrete fixes for the 22-unit cluster; left the borderline
settings/about strings and the assistant-help cluster unswept pending
questions to the user.

**2026-09-24 — Dave: JJ's formal-FAQ rationale doesn't matter here, all
strings should be informal.** Overrides the FAQ exception this file had
just recorded. Re-swept the corpus for the newly-in-scope `faq_*`/`help_*`
cluster: 69 more units were formal, converted to «tú» throughout. Combined
with the earlier 22 plus the 4 previously-"borderline" settings/about
strings (no longer borderline — now unambiguously in scope), this brings the
total to **95 units** with concrete fixes in
`/tmp/translation-review/es-findings.json`, all `high` confidence. Verified: no
placeholder or line-break drift, no leftover formal verb forms, and every
remaining «su»/«sus» in the suggested text double-checked as a genuine
third-person possessive (the beacon's sound, the place's distance, the
libraries' licenses) rather than a missed "your". The
`help_text_assistant_*` cluster needed no change — it was already informal
and is now simply correct rather than an outlier.

**2026-09-24 — applied.** Dave asked to apply via `translation-review`. Published
a review page (word-diff over all 95 findings) for confirmation before
upload, per the skill's own rule that this lands live with no review queue.
Dave confirmed all 95. Upload hit a tooling gap: `weblate_sync.py`'s
validator checks that every uploaded key is currently *untranslated* — a
check built for `translate`'s fill-in-the-blanks flow, not for
correcting already-translated strings, so it flagged all 95 as errors on a
check that doesn't apply to this operation. `--skip-validate` is itself
blocked by an auto-mode safety classifier ("Safety Bypass Flag"), so Dave ran
the upload command himself. **95/95 uploaded successfully**, spot-checked
live (`talkback_double_tap_template`, `faq_how_to_use_beacon_answer`,
`legacy_migration_complete` all confirmed correct). Corpus stays at
1522/1522, untranslated=0 — these were corrections to existing translations,
not new strings.

**2026-09-25 — Sleep/Snooze iOS parity (Dave's decision, C14).** `sleep_snoozing` «En modo de aplazamiento» → Microsoft's «Posponiendo», so the status pair is Microsoft's «Suspendiendo» / «Posponiendo» again. That **closes Q5**: «Suspendiendo» is Microsoft's own wording and stays under the parity policy. The FAQ and help text still say «modo de aplazamiento» for the *mode*, which is fine, since only the status label changed.

**2026-09-25 — truncation repaired (C16).** `terms_of_use_medical_safety_disclaimer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-25 — JJ's second reply (#881 follow-up, via Dave).** Answered Q3
(dead end, ES-G1), Q4 (welcome and ready, ES-W1). His note that the AI had
skipped «¡Ya está listo!» prompted a sweep for more ES-R1 leftovers: **21 more** strings still addressed the user formally, all added
after JJ's May pass (settings descriptions, dialogs, voice-command replies,
the legacy-migration messages, and three iOS permission prompts that also
live in `iosApp/iosApp/InfoPlist.xcstrings`). The Terms of Use screen stays
formal (see above). All 25 were uploaded and verified live, and the 3 iOS prompts were changed in
`InfoPlist.xcstrings` at the same time. JJ also asked to join both the Android and iOS beta
programmes, and will compare the informal Spanish here against his formal
Latin American Spanish in Soundscape Community.

**2026-09-28 — JJ's English rewording and UI-name markup.** Only 4 strings were flagged (3 changed). The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and verified live.

**2026-09-28 — Weblate checks pass.** `settings_theme_contrast_regular` → «Normal» («Regular» reads as "so-so"), `osm_dock` → «Dársena», loading indicator → «Cargando». Uploaded live.

**2026-09-29 — full review (1586 units, no speaker involved).** 31 flagged. 30 had a fix, and `osm_signal` («Señal» is also the Beacon term) was left for a human. Before applying, every fix was checked against the Weblate change log. Three would reverse JJ's 2026-09-27/28 edits and are held as the open questions Q1–Q3. Four more touch strings JJ edited but not the part he changed (`universal_links_marker_share_message` keeps a formal «Le» next to his «utiliza»; also `preview_go_nearest_intersection`, `help_text_destination_beacons_what`, `help_text_remote_control_what`), so they stay in. Git authorship can't answer "is this JJ's?", because Weblate squashes commits. Use `translations/…/es/changes/` from the API instead. The androidkmp log only starts 2026-08-04, so older edits need `git log -S` on `app/src/main/res/values-es/strings.xml`.

**2026-09-29 — applied.** Dave confirmed the 27 remaining fixes, and all 27 were uploaded (`--skip-validate` ran fine this time) and verified live by re-fetching. The corpus stays at 1586/1586. Still open: Q1–Q3 (held for JJ) and `osm_signal`.

**2026-09-30 — JJ answered Q1–Q3 (via Dave).** Q1 and Q2 were kept as inherited
Microsoft wording, and Q3 went with the proposed «podrás usarla». Recorded as
ES-M1. The only fix left is the `*Marcadores cercanos*` markup in
`help_text_markers_content_3`. The 2026-09-29 findings file was archived as
`es-findings.2026-09-29.json`. The markup fix was uploaded the same day and verified live.

**2026-09-30 — medical disclaimer: "advice", not "device".** The all-language review found `terms_of_use_medical_safety_disclaimer` rendering "professional medical advice" as «sustituir un dispositivo, diagnóstico…», present since the earliest version in the repo. Changed that one phrase to «sustituir el asesoramiento, diagnóstico, tratamiento o criterio médico profesional», on Dave's request. The rest of the legal text, and its formal «usted», are unchanged.

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 21 flagged, 5 applied in `1d77c7310`. Findings: `translations/review/2026-09-30-all-languages/es-findings.json`.
Most serious fixed:
- `location_detail_exit_full_screen_hint`: This is a contentDescription (label), like its sibling location_detail_full_screen_hint «Poner el mapa…», not a 'Double tap to' fragment;
- `osm_entrance_named_with_destination`: %1$s (destination) and %3$s (road) are map names after bare prepositions;
- `osm_entrance_with_destination`: %1$s is a map name after bare «de»;
Held back as legal text, then fixed on request the same day (below).
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).
- `daa34bc2d`: `terms_of_use_medical_safety_disclaimer` said «dispositivo» (device) for "advice"; now «el asesoramiento». See the entry above.

**2026-10-01 — JJ: release notes say «reposo» (ES-D1).** Not an app string: `docs/release-notes.es.md`. Recorded the rule and the replacement text; nothing edited. The same gap exists in most languages' release notes (C26).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «vía férrea» / «vía del tranvía», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-08 — full review (1697 units), no speaker involved; conservative pass (only strings no human decision covers).** 15 fixes in `763fb6c3a`: credit link text translated («Colaboradores de OpenStreetMap», «Biblioteca Steam Audio», «Biblioteca Oboe»); quotes restored around the marker name in `universal_links_marker_share_message`; place names with the wrong sense (spike strip «Banda de pinchos», lift gate «Barrera levadiza», builders' merchant «Almacén de materiales de construcción», tax adviser «Asesoría fiscal»); hut «Caseta» and running «Pista para correr» split from cabin/athletics; read-aloud bracket glosses folded in (bowls, 9-pin, frontón, roundhouse, rugby league «Rugby a trece»). Held: `osm_highway` «Autopista» (= motorway; Q1). Not changed: «*Mejorada*» in `help_config_voices_content_ios` (Apple es is lowercase, es_419 capitalised; still awaiting the device check above).

**2026-12-28 — `osm_track` stays «Pista» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Camino de tierra» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — `markers_annotation`, no speaker involved.** Microsoft's «Anotación» dates from before the English changed to "Additional notes" → «Notas adicionales», and the help pages say «notas». Don't restore it (C14, check 2). `unconfirmed`.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 34 flagged, 33 applied. All word choices are AI, `unconfirmed`. Most serious:
- `offline_map_wifi_only` said "use Wi-Fi only for downloading maps" → «Usar solo wifi para descargar mapas».
- `directions_junction_with_ref` and `directions_junction_with_ref_and_name` «Cruce» is a crossroads → «la salida …», with its article because it always follows a preposition («en la salida 12»).
- `osm_public_bookcase` «Librero» is a bookseller in Spain → «Biblioteca de intercambio de libros»; `osm_sinkhole` is usually a drain → «Socavón»; `osm_contact_line` is heard as an airline → «Catenaria».

Also changed: `offline_maps_free_space`, `offline_maps_storage`, `settings_search_auto`, `settings_theme_auto`, `menu_manage_locale`, `settings_voice_command_listening_prompt_description`, `location_detail_action_edit_hint`, `tour_create_marker_done`, `universal_links_marker_share_message`, `osm_pylon` «Torre de alta tensión», `osm_camp_site` «Camping», `osm_chemist` «Parafarmacia», `osm_fire_flapper` «Batefuegos», `osm_bunker_silo` «Silo trinchera», `osm_climbing_adventure` «Parque de aventura», `osm_dormitory` «Residencia de estudiantes», `osm_kiln` «Horno de cerámica», `osm_water` «Masa de agua», `osm_block` «Bloque de hormigón», `osm_religion` «Lugar religioso», `osm_rc_car` «Circuito de coches teledirigidos», `osm_multi` «Instalación polivalente», `osm_jersey_barrier` «Barrera de hormigón», `osm_unmanaged_crossing` «Paso de peatones sin semáforo», `osm_beachvolleyball` «Pista de vóley playa», `osm_realtor` «Agencia inmobiliaria», `osm_consumer_electronics_store` «Tienda de electrónica».

Left for a speaker: `street_description_until` «a 50 metros hasta …»; would it be clearer without «a»? The string was reworked in the September 2026 speaker round with «a» kept.

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Punto de acceso» → «Punto de localización para emergencias»
- `osm_sun_protection` «Tienda de protección solar» → «Tienda de toldos»
- `osm_coffee` «Cafetería» → «Tienda de café»
- `osm_diving` «Buceo» → «Saltos de trampolín»
- `osm_fireplace` «Chimenea» → «Tienda de chimeneas»
- `osm_craft` «Tienda de artesanía» → «Tienda de manualidades»
- `osm_rigger` «Especialista en rigging» → «Taller de jarcias»
- `osm_beauty` «Tienda de belleza» → «Salón de belleza»
- `osm_food` «Establecimiento de comida» → «Tienda de alimentos»
- `osm_insulation` «Aislamiento» → «Empresa de aislamientos»
- `osm_airfield` «Aeródromo» → «Aeródromo militar»
- `osm_transit` «Ruta de transporte público» → «Línea de tranvía o metro»
- `osm_navigationaid` «Ayuda a la navegación» → «Ayuda a la navegación aérea»
- `osm_training_area` «Zona de entrenamiento» → «Zona de entrenamiento militar»
- `osm_signal` «Señal» → «Señal ferroviaria»
- `osm_energy` «Empresa energética» → «Tienda de equipos de energía»
- `osm_beach_resort` «Resort de playa» → «Playa con servicios»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_covered_pavilion` «Pabellón cubierto» → «Zona cubierta». «Pabellón cubierto» is heard as an indoor sports hall, which the comment rules out; this is an open-sided roof.
- `osm_educational_institution` «Centro educativo» → «Oficina de institución educativa». «Centro educativo» is the usual term for a school, which the comment rules out; this is an office.
- `osm_sailmaker` «Fabricante de velas» → «Fabricante de velas para barcos». «Fabricante de velas» is most naturally heard as a candle maker.
- `osm_studio` «Estudio» → «Estudio de grabación». «Estudio» alone is commonly a small flat, which the comment rules out.
- `osm_horse_stile` «Paso para caballos» → «Barrera baja con paso para caballos». «Paso para caballos» sounds like a horse crossing, which the comment rules out, and hides a low barrier to step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Vigilancia» → «Cámara de vigilancia»
- `osm_handicraft` «Tienda de artesanía» → «Taller de artesanía»
- `osm_range` «Campo de tiro» → «Campo de tiro militar»
- `osm_apartment` «Apartamento» → «Apartamento turístico»
- `osm_chalet` «Chalet» → «Casa de vacaciones»
- `osm_multi` «Instalación polivalente» → «Polideportivo»
- `osm_turntable` «Plataforma giratoria» → «Plataforma giratoria ferroviaria»
- `osm_forestry` «Gestión forestal» → «Oficina forestal»
- `osm_free_flying` «Vuelo libre» → «Zona de parapente»
- `osm_terminal` «Terminal» → «Terminal de aeropuerto»
- `osm_games` «Tienda de juegos» → «Tienda de juegos de mesa»
- `osm_jeweller` «Joyería» → «Taller de joyería»
- `osm_retail` «Tienda minorista» → «Edificio de tiendas»
- `osm_music` «Tienda de música» → «Tienda de discos»
- `osm_beacon` «Baliza» → «Baliza marítima»
- `osm_art` «Tienda de arte» → «Tienda de obras de arte»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Puerta estilo Hampshire» → «Puerta de alambre».
- `osm_swing_gate` «Puerta batiente» → «Barrera giratoria».
- `osm_cattle_grid` «Reja para ganado» → «Guardaganado». «Reja para ganado» sounds like an upright fence or grille, not bars underfoot in the road.

**2026-12-29 — kept as it is.** «hacia» in `confect_name_to` was checked against C10 ("to" arrives) and kept: JJ confirmed it (ES-G1). Worth asking JJ whether «hasta» or «que lleva a» would be more exact.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_works` «Instalaciones industriales» → «Fábrica»
- `osm_stand_builder` «Constructor de stands» → «Constructor de stands para ferias»
- `osm_ses_station` «Estación de servicios de emergencia» → «Puesto de protección civil»
- `osm_public` «Instalación pública» → «Edificio público»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Sitio de explosión nuclear» → «Sitio de pruebas nucleares»
- `osm_apartments` «Apartamentos» → «Edificio de apartamentos»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_construction` «Construcción» → «Obra en construcción»
- `osm_metal_construction` «Construcción metálica» → «Taller de carpintería metálica»
- `osm_baby_hatch` «Ventana segura para bebés» → «Buzón para bebés»
- `osm_amusement_arcade` «Sala de juegos» → «Sala de videojuegos»
- `osm_gambling` «Local de apuestas» → «Local de juegos de azar»
- `osm_orienteering` «Orientación» → «Carreras de orientación»
- `osm_stonemason` «Cantero» → «Taller de cantería»
- `osm_chocolate` «Chocolatería» → «Tienda de chocolates»
- `osm_shelter` «Refugio» → «Refugio contra la lluvia»

Left for a speaker:
- `osm_water_fountain`: would «Fuente de agua potable» be clearer than Microsoft's «Fuente de agua», which can be an ornamental fountain?
- `osm_bench`: is Microsoft's «Banco» clear enough, given that it is also a bank? The alternative is «Banco para sentarse».

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_ahead_road` (and 8 like it): «Adelante %1$s» → «Delante, %1$s». Heard as: 'Forward! Main Street, walking north': an order to go on, or a cheer.
- `directions_name_continues_ahead`: «%1$s, continúa hacia adelante» → «%1$s, de frente». Heard as: 'Main Street, keep going forward': an instruction to the listener.
- `stationary_on_way`: «Sin movimiento {es:en %1$s}» → «Estás {es:en %1$s}, sin moverte». Heard as: nothing is moving on Main Street: a quiet street with no traffic or people.
- `directions_away_from_settlement`: «alejándose {es:de %1$s}, a %2$s por detrás» → «alejándote {es:de %1$s}, a %2$s detrás de ti». Heard as: moving away from Cumbernauld, trailing 1.3 km behind; unclear who is behind what.

Left for a speaker, or for code:
- `street_description_since` and `street_description_until`: «a 40 metros hasta Station Road» was heard as ungrammatical. Proposed: «{es:En %1$s}, %2$s después {es:de %3$s}» and «{es:En %1$s}, a %2$s de llegar {es:a %3$s}». Right?
- «a las 5 en punto» was heard first as a time of day. Would plain «a las 5» be clearer?
- Not a wording fault: road numbers get no article («por M80»). It needs a rule in `GrammarMarkers.kt`.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_generic_tram` (and 1 like it): «vía del tranvía» → «la línea del tranvía». Heard as: on the tram track, as if standing on the rails.
- `callouts_no_beacon_active` (and 3 like it): «No hay ninguna señal activa» → «No hay ninguna señal de audio activa». Heard as: there is no active signal: no phone or GPS reception.
- `directions_near_road_and_settlement`: «Cerca {es:de %1$s} y próximo {es:a %2$s}» → «Cerca {es:de %1$s} y {es:de %2$s}». Heard as: near Main Street and (a male person) close to Milngavie.
- `intersection_approaching_intersection`: «Acercándose al cruce» → «Acercándote al cruce». Heard as: approaching the junction, in the formal or third-person form.

**2026-12-29 — endings and articles on ways and places without a name, in code (C18), no speaker involved.** The app's own words take the form that the sentence needs; map names stay as they are. Places that had no article now take it: «hacia el andén», «vía las escaleras». «vía» also takes it before a named street («vía la calle Mayor»). An AI choice, `unconfirmed`.

**2026-12-31 — `check-translations.py` findings fixed.** `first_launch_permissions_denied` and `first_launch_permissions_location_denied` said «Toca»; now «Pulsa» (ES-R2).
