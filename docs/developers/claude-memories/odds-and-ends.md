---
title: Odds and ends
layout: page
parent: Claude memories
grand_parent: Information for developers
has_toc: true
---

# Odds and ends

Smaller findings that don't belong with any other page.

* TOC
{:toc}

## Knowing when Android speech has finished

Speech is made with `synthesizeToFile`, writing to a socket that the C++ audio engine reads
(`TtsAudioSource`). `UtteranceProgressListener.onDone` is never called for it: at the end, the
system goes back to write a WAV header at the start of the "file", which fails on a socket. The end
is when the socket closes. For that, `TtsEngine` has to close its own copy of the sending end once
the service has been given one.

* An empty socket isn't the end. The TTS engine can be held up partway through, and up to 2.0.127 a
  pause of about 60 ms cut the rest of the speech off.
* Never stop reading a socket and leave it open. It fills up, and the TTS engine blocks trying to
  write to it, so no later speech can start. In logcat, that shows as a `FileSynthesisRequest`
  `Connection reset by peer` error when the socket is finally closed.

`SpeechStreamTest` covers both, by taking the place of the TTS engine.

Android can also kill the TTS service to free memory. `synthesizeToFile` then returns `ERROR`
(`not bound to TTS engine` in logcat), and no listener is ever called for that speech. The failed call
makes `TextToSpeech` reconnect, which took 0.3 seconds on a Moto G62, so `SpeechRequester` tries again
for a few seconds. Speech that's still refused is dropped, so that what's queued after it can play. If
Android tells `TextToSpeech` about the kill first, it waits for Android to restart the service, often
for over 30 seconds, and speech in that time is dropped.

## Opening the email app for Contact Support

`MainActivity.contactSupport()` opens the user's email app directly, with no chooser, and fills
in the recipient, subject, body and a zipped log. Getting there ran into three Android 11+
problems, one after the other:

1. `ACTION_SEND` with `type="message/rfc822"` also matches share targets that aren't email
   (Nearby Share, Kindle, Drive). The chooser fills with the wrong apps, and some of them leave
   "To" empty.
2. An `ACTION_SENDTO`/`mailto:` *selector* failed to resolve under package visibility.
   `startActivity` threw `ActivityNotFoundException` (`result code=-91` in logcat) even with Gmail
   installed and a matching `<queries>` entry.
3. `setPackage("com.google.android.gm")` isn't enough. The Gmail package also contains a Google
   Chat `ACTION_SEND` handler, so a chooser still appeared, inside Gmail.

What works: resolve the `mailto:` activity with
`packageManager.resolveActivity(Intent(ACTION_SENDTO, "mailto:".toUri()), 0)`, then set it as the
explicit `component` of the `ACTION_SEND` intent. If what resolves is the system resolver
(`android` or `com.android.intentresolver`), fall back to a chooser instead.

This needs the `<queries>` entry for `SENDTO` with `mailto` in the manifest: without it,
`resolveActivity` returns null. To check which path ran on a phone:

```
adb logcat -d | grep "Sending support email via"
adb shell dumpsys package org.scottishtecharmy.soundscape | grep queriesIntents
```

Sharing a recording or a route uses a plain chooser, which is right for sharing in general. If
either ever needs to go to email specifically, it will hit the same problems.

## Searching Photon by type of place

A search for a type of place ("pharmacy", "chemist") uses Photon's `/reverse` endpoint with
`osm_tag` filters, not `/api`. This was measured against our Photon server (v1.2.0):

* `/api?q=…&osm_tag=…` still matches `q` against names, so it can't find a pharmacy called
  "Boots". Without `q`, `/api` needs `include=osm.<key>.<value>`, and it ranks by importance
  rather than distance.
* `/reverse` sorts by true distance. `radius` is in kilometres, and the default is only 1 km.
* `/reverse` has no `q`. To filter by name, use `query_string_filter=costa`.
* Repeated `osm_tag`s are OR'd. `osm_tag=:value` matches the value under any key, and
  `osm_tag=!building` drops the `building=school` duplicates of schools.
* Photon indexes only named features, so unnamed toilets and benches are missing. The offline tile
  search does find them.

The code is in `SearchCategories.kt`, and in `searchByCategory` in `PhotonGeocoder`, `TileSearch`
and `MultiGeocoder`.

## The docs site's screen-reader fixes

`docs/_plugins/accessibility.rb` rewrites just-the-docs' rendered HTML and JavaScript so that the
site works with a screen reader in every language:

* `lang` and `dir` on `<html>` for each polyglot language, and `<main lang>` for English pages
  shown on a translated site;
* translated skip-link, menu and breadcrumb labels (`a11y` in `_data/ui_strings.yml`);
* `aria-expanded` and `aria-current` in the navigation;
* hidden heading anchors;
* announced search result counts.

`Gemfile.lock` isn't committed, so CI builds with the latest theme. When a theme update breaks one
of the patterns, the build warns "Accessibility: theme markup for 'X' not found". Check the build
log for that after a theme change.

Any inline `<script>` in an include must use only `/* */` comments. Pages are minified onto one
line, so a `//` comment silently swallows the rest of the script ("Unexpected end of input").

## iOS CI runs on a persistent Mac

The iOS jobs run on a single self-hosted Mac that isn't reset between jobs, so `$HOME`, the Gradle
daemons and Xcode's DerivedData carry over from one run to the next. When an iOS job fails in a
way that has nothing to do with the change, suspect that leftover state before secrets or
permissions. `setup-ios-toolchain` already stops stale Gradle daemons and deletes old DerivedData,
because both have broken builds:

* A fresh daemon failed in `Configure project :app` with a bare `NullPointerException`, after
  "1 incompatible and 1 stopped Daemons could not be reused".
* A full disk failed `linkReleaseFrameworkIosArm64` with "No space left on device". The end of the
  log then showed only codesign steps and `ARCHIVE FAILED`, which looked like a signing problem.

Xcode interleaves unrelated build steps just before the real failure, so the last lines of the log
are often misleading. Download the whole failed log and search it:

```
gh run view <run-id> --log-failed > failed.log
grep -n "BUILD FAILED\|error:\|No space left" failed.log
```

## Moving tests from `app` to `shared`

Most of the unit tests in `app/src/test` exercise code that now lives in `shared/commonMain`, but
moving them to `shared/commonTest` is not just a move. Only a few files have moved so far. The
blockers:

1. **Moshi is only in `app`.** Many tests parse fixture JSON into generic GeoJSON types, or dump
   debug GeoJSON, through the Moshi adapters. `shared`'s kotlinx.serialization parser only reads a
   `FeatureCollection`. `GeoJsonParserTest` tests the Moshi adapter itself, so it stays in `app`.
2. **`MvtTileTest.kt` holds helpers that other tests use**: `offlineExtractPath`, `FileGridState`
   and `getGridStateForLocation`. They are top-level in the same package, so every test calling
   them breaks if that file moves before they are split out.
3. **`offlineExtractPath` is relative to the test's working directory**, which is `app/`. The
   extracts it points at are large and not committed. In `shared` the working directory changes,
   so moving a test that uses them is a decision about where the fixtures live, not a code change.
4. **JVM-only APIs** in the tests themselves (`java.util.Locale`, `java.io.File`,
   `javaClass.getResource`) would break the iOS build of `commonTest`.
5. `RTreeParityTest` compares `shared`'s R-tree with the JVM `rtree2` library on purpose.
6. JUnit 5's `assertEquals` with a tolerance (in `KalmanFilterTest`) has no `kotlin.test`
   equivalent, so it needs a small rewrite.
7. The ViewModel tests test ViewModels that are still in `app`, and use Mockito.

The order with the most leverage: split out the `MvtTileTest.kt` helpers and settle where the
fixtures live, which unlocks many files at once. Supporting generic GeoJSON in `shared`'s parser
would unlock the Moshi group, but that is new code, not a move.
