# Soundscape-Android

## Repository gotchas

- `app/src/.gitignore` ignores the whole `app/src/debug/` source set. A new file there needs
  `git add -f`, then a check that it is in `git show --stat`.
- Never commit the extract provider URL: CI reads it from the `EXTRACT_PROVIDER_URL` secret and
  local builds from `extractProviderUrl` in `local.properties`. Gitignored skills may contain it;
  don't copy it out of them. Check with `git grep --cached workers.dev` before committing.

## Matching the original iOS app

When a change is about matching the original Microsoft Soundscape, read the legacy Swift source,
not `allIosStrings.xml`. It lives in a sibling checkout of Soundscape-iOS, at
`../Soundscape-iOS/apps/ios/GuideDogs/`.

- The string dump shows which strings existed, not how they were used. Guessing from key names has
  gone wrong before: "More Info" on the beacon panel is a VoiceOver announcement, not a details
  screen (`Helpers/Beacon/BeaconActionHandler.swift`), and the distance label is abbreviated on
  screen but spelled out for speech
  (`Helpers/Location/Location Detail/Label/LocationDetailLocalizedLabel.swift`).
- Grep the legacy repo for the key with dots, not underscores (`beacon.action.callout_beacon`),
  then read the enum or view controller that uses it.
- Translations for Microsoft-origin keys are in that repo's
  `Assets/Localization/*.lproj/Localizable.strings`. They are the target wording for the 15 baseline
  languages; see `translations/guidance/_common.md`, C14.

## iOS settings storage

The iOS Settings store (`SoundscapePreferenceFlow.ios.kt`, `toPreferenceValueOrNull`) reads any
stored integer 0 or 1 as a Boolean. That is how phones recover where older builds saved every
Settings boolean as an integer. The app has no whole-number settings, so this is safe today. If one
is added (a count, a stepped slider), it would read back as a Boolean whenever it is 0 or 1 and crash
its control. Store it as a Float or a String instead, or revisit the coercion.

## Strings and translations

- Translations are edited in the repo, through the translate / translation-review skills, and
  committed on main. Weblate only mirrors the repo and collects suggestions: never upload to it.
- Never put an ASCII `"` in `composeResources` strings, escaped or bare: Compose Resources shows
  `\"` literally. Use the language's typographic quotes.
- `iosApp/iosApp/Localizable.xcstrings` changes only by running
  `scripts/generate-ios-siri-strings.py` in full, never by hand. The spoken Siri phrases in
  `iosApp/iosApp/<locale>.lproj/AppShortcuts.strings` are hand-written, and must change together
  with the Siri help page and the script's `PHRASE_COUPLED`.
- Help text must not name Gemini (or any Android assistant): Google hasn't released Gemini support
  for app functions.
- Compose Resources picks a plural form from an `Int`, so CLDR categories that need visible
  decimals can never be chosen. Check that a category is reachable before "fixing" a plural form.
  A language Compose has no plural rules for throws on every plural, so check new languages
  against its locale list. See [Language support](docs/developers/translations.md).

## Building and dependencies

- Oboe is vendored as prebuilts with `prefab` off; update it with `scripts/update-oboe.sh`, never
  by adding the Gradle dependency back.
- The map uses maplibre-compose's OpenGL runtime: a Vulkan renderer can't draw on phones without
  Vulkan. See [Map rendering](docs/developers/claude-memories/map-rendering.md).
- Check a dependency bump with a build that touches the iOS targets too
  (`./gradlew -PincludeIos=true :shared:compileKotlinIosArm64` on Linux): Kotlin KLIB ABI
  mismatches only show up there, never in an Android-only build.
- Gradle doesn't treat the pmtiles test fixtures as inputs: after swapping them, run tests with
  `--rerun` or it reports the old results.
- Tile data changes belong in `planetiler-openmaptiles` layer Java, not in the `openmaptiles`
  mapping and regenerated `Tables.java`. Junction callouts missing a road's `ref` are a tile gap
  (check the extract), not an app bug to work around.

## Detailed notes

`docs/developers/claude-memories/` holds the project's detailed working knowledge, published on the
docs site under "Claude memories". Read the relevant page before changing that area, and update it
(rather than a private memory) when you learn something new about it that other machines and
contributors should know. Write it as developer documentation, not as a session diary.

## Map display

Before changing how a map is shown, resized or made full screen, read
[Map rendering](docs/developers/claude-memories/map-rendering.md): the map must stay at one place in the
composition and only be created once its size is known.

## Callout behaviour already decided

The travel-mode user is a blind passenger, never the driver: a second of callout latency in a
vehicle is an awareness gap, not a safety problem, so prefer saying the right road over saying it
sooner.

These have been decided; don't propose changing them without new evidence such as a user report:

- Travel-mode junction callouts say "at Junction 17" from up to 500 m ahead, not "approaching".
- Walking "Ahead Road" / "Ahead Track" callouts for unnamed ways stay.
- No earcon when the headphone Callout Detail cycle changes level; the level is spoken.
- A beacon mute lasts across waypoint changes; a newly started beacon or route is always unmuted.
- Repeated junction callouts are skipped only where every arm is a footpath, never on roads.
- Mountain bike trails are never named: "Mountain bike trail", "Track to mountain bike trail".
- Platforms are path destinations ("Path to Platform"), not POIs. Pavements are never
  destinations.
- Junction choice: measured from the user, not from their point on the road; unnamed vehicle roads
  don't score. Before and after any change to junction choice, replay the short junction clips
  (`MvtTileTest.testJunctionClips`), then all the GPX recordings.

## Not to reopen unprompted

- Android UI responsiveness compared with iPhone: closed.
- Crashes on a "Pixel 8 Pro / Android 14" missing API-34 members: an API-33 framework reporting
  SDK 34 (a spoofed device). A workaround was written and reverted; revisit only if it appears on
  many devices.

## Working in this repo (Claude)

- Never wait with `until ! pgrep -f '<pattern>'`: the pattern is in the waiting shell's own
  command line, so it never ends. Wait on a PID, or run the job in the background.
- Don't use fork subagents to split batch work (e.g. translation review batches): they inherit the
  whole conversation, follow the loaded skill's own instructions and overwrite each other's files.
  Use fresh agents with a narrow brief.

