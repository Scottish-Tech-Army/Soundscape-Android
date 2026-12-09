# Soundscape-Android

## Committing

- Commit straight to `main`; don't create feature branches. The many `ios-*` branches in the repo
  are stale, not active work.
- `main` is rebased freely, so commit hashes for work that has already landed can change. To tell
  whether a branch's work is already on main, use `git cherry main <branch>`, not
  `git merge-base --is-ancestor`: a rebase leaves equivalent commits with different hashes.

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
