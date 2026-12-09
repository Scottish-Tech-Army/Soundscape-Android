---
title: Translation internals
layout: page
parent: Claude memories
grand_parent: Information for developers
has_toc: true
---

# Translation internals

The details behind [Language support]({% link developers/translations.md %}): where plural forms
can't work, the iOS strings that live outside the normal loop, and the docs-site traps behind the
published questionnaires.

* TOC
{:toc}

## Plurals select on whole numbers only

Compose Resources chooses a plural form with `PluralRuleList.getCategory(Int)`, and
`pluralStringResource` / `getPluralString` take an `Int` too. CLDR's `v` operand (the number of
visible decimal digits) is therefore always 0, so **any category whose rule needs `v != 0` can
never be chosen**. That matters for distances such as "1.4 km":

* **French and Portuguese** (and Bengali, Persian, Hindi, Marathi) put `one` at `i = 0,1`, so
  "1,4 kilomètre" is singular. The code once used quantity 2 for every fraction.
  `LocalizedStrings.fractionalPluralQuantity` now names the whole number that stands in for a
  fraction, and `ComposeLocalizedStrings` returns 1 for those languages. No single constant
  works: 0 or 1 fixes French and Portuguese but breaks Russian, Croatian, Serbian and Slovene.
* **Czech and Slovak** put fractions in `many`, and **Polish and Ukrainian** in `other`, both
  behind `v != 0`. The form a decimal needs ("1,4 kilometru") has no reachable slot, so it can't
  be fixed by translation. It only affects screen-reader labels (`forAccessibility = true`):
  spoken callouts use the abbreviation, which doesn't inflect.
* **Slovene** puts `v != 0` in `few`, which *is* reachable. Returning 3 for Slovene would fix it,
  but a native speaker hasn't confirmed it yet.

Before "fixing" a plural form, check whether an `Int` can reach its category at all. It looks like
a translation bug and isn't.

**A locale Compose has no plural rules for throws.** It doesn't fall back to `other`. Compose
knows about 220 locales. For anything else the rule list is empty, and every plural lookup throws.
Egyptian Arabic (`arz`) was the one shipped language affected, so every distance callout failed
for those users. It was dropped, and a start-up migration moves an `arz` app locale to `ar-001`
(`migrateEgyptianArabicToArabic` in `MainActivity`). CLDR's parent for `arz` is the root locale, not `ar`, so without the
migration those users would get English. Check any new language against Compose's locale list.

## Indonesian is both `in` and `id`

Android's resource system and Weblate use the legacy code `in`, but modern Android and iOS report
Indonesian as `id`. Compose Resources matches the code exactly, so Indonesian users once saw the
app in English. `composeResourcesForBuild` in `shared/build.gradle.kts` duplicates `values-in` as
`values-id` at build time. Don't commit a `values-id` folder, because it would drift.

## iOS strings outside the normal loop

### Siri phrases

The App Shortcut phrases Siri listens for are in `iosApp/iosApp/<locale>.lproj/AppShortcuts.strings`.
They are resolved from the app bundle, so they are outside `strings.xml` and the translation
tools. They are hand-written, for the locales Siri supports. Other app languages have no file,
because Siri doesn't speak them and answers to the English phrases. `en-GB` falls back to `en`,
and `fr-CA` to `fr`.

Three things recite the phrases, and all three must change together:

* the phrase files themselves (keep the `<app name> <group> <choice>` shape, and keep the keys
  byte-identical to `en.lproj`);
* the Siri help page (`help_text_assistant_*_ios`);
* `PHRASE_COUPLED` in `scripts/generate-ios-siri-strings.py`, which feeds the summary the
  `ListIntent` speaks.

A translated help page naming commands that a localized Siri doesn't accept is worse than no
translation. The phrase files were a first pass, not written by native speakers, so expect
corrections.

`iosApp/iosApp/Localizable.xcstrings` is different: it is generated from `strings.xml` by running
the script in full, and is never edited by hand.

### Quoting iOS system labels

When a string quotes an iOS system label (a permission button, a row on the app's Settings page),
take Apple's own translation rather than translating it. The read-only JSON API at
[applelocalization.com](https://applelocalization.com) searches Apple's shipped strings:

```
GET /api/ios/26/search/advanced?q=<KEY>&c=key&o=equal&bundle_path=<path>&size=200
```

Its datasets cover iOS 15-18, 26 and 27. The HTML search page renders client-side, so fetching it
returns nothing useful. Keys used so far:

* Location prompt buttons: bundle `/System/Library/Frameworks/CoreLocation.framework`, keys
  `LOCATION_CLIENT_PERMISSION_WHENINUSE_BUTTON` and `LOCATION_CLIENT_PERMISSION_ALWAYS_BUTTON`.
* Rows on an app's own Settings page ("Location", "Motion & Fitness", `ALWAYS_AUTHORIZATION`):
  `/System/Library/PrivateFrameworks/AppSystemSettingsUI.framework`. These differ from the names in
  the Privacy section: German says «Ort», not «Standort».
* `PRECISE_LOCATION`: `/System/Library/PrivateFrameworks/PrivacySettingsUI.framework`.

Apple's codes: `no` is our `nb_NO`, `zh_CN` our `zh_Hans`, and Portuguese is `pt_BR` / `pt_PT`.
**iOS has no Estonian, Persian, Hausa, Icelandic, Serbian or Swahili**, so in those languages quote
the English iOS label. That follows the same rule as the Siri phrases in
`translations/guidance/_common.md`.

## The published questionnaires

The per-language questionnaires are pages on the docs site, in `docs/translation-questions/`,
listed on `/help-translate/`. They are public, so **never name a reviewer in one**. The
`translation-questionnaire` skill writes them. Several Jekyll and polyglot traps shaped the
layout:

* A file or permalink segment that is a bare language code (`de.md`, `/translation-questions/de/`)
  is silently dropped by polyglot, hence the `questions-` prefix.
* The folder is in `exclude_from_localization`, so each sheet builds once, unprefixed, in its own
  language.
* The index page lives outside that folder: pages in an excluded path disappear from the
  translated sites' sidebars.
* Each sheet needs `layout: default`, or it renders without the site around it.

A whole-corpus review pack for one language (`translations/review/<code>-full/`) stays out of
`docs/`, because anything there is published. It is split by app area, with `_numbering.tsv`
mapping each numbered string back to its key, so that a reply such as "text 412 would be better as
X" can be applied without searching the corpus by hand.
