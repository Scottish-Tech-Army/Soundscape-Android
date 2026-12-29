---
title: Test farm
layout: page
parent: Information for developers
has_toc: false
---

# Test farm

The test farm runs long-term tests of **release builds** on physical phones
plugged into a developer's PC. It complements CI: the
[Maestro UI tests]({% link developers/maestro-tests.md %}) in CI run once per
change on emulators, while the farm keeps real phones exercising the app for
days at a time and upgrades them as new releases are built.

The farm is a single Python script, `test-farm/farm.py`. The setup steps and
every config option are in
[`test-farm/README.md`](https://github.com/Scottish-Tech-Army/Soundscape-Android/blob/main/test-farm/README.md).

## What it does

Each Android phone loops through a **cycle**:

1. If a newer release has been built, it installs it over the existing app and
   data (`adb install -r`), then runs `test-farm/flows/PostUpgrade.yaml` to
   check that the app starts and the suite's markers and route survived the
   upgrade.
2. Once for each release on each phone, it sets the phone up with the Maestro
   suite, in `maestro/Master.yaml` order. After `Onboarding.yaml` it pushes an
   offline map and runs `test-farm/flows/FarmSettings.yaml`, which sets search
   to Offline. The suite runs with the map off, as in CI; `ShowMap.yaml` then
   turns it on for roaming.
3. The roaming flows in `test-farm/flows/roam/`, shuffled, while the phone
   walks a GPX track: callouts, beacons on nearby places and search results,
   playing a route, the markers, the menus' screens, sleep and wake. They
   look around without asserting what's nearby, because that changes as the
   phone walks. They bring the app to the front rather than restarting it,
   so one process runs for hours across rounds and cycles.
4. A `monkey` soak: random input inside the app, logged with its seed so a
   failure can be reproduced. Then `Restore.yaml` puts back the search mode,
   the map setting and any markers or route it deleted, without restarting
   the app. The phone is only set up again if that fails.
5. It collects crashes and ANRs (from Android's dropbox), logcat, memory (PSS),
   battery and the app process's uptime.

Throughout, it follows the app's log live and saves it as `app.log` in the
cycle's folder. It records an `audio_stall` event, with the log lines that led up
to it, whenever the audio engine clears its queue because the TTS engine never
started its speech, cuts speech short because the engine stopped partway
through it, or drops speech because Android had closed the engine and it didn't
come back in time. The app recovers by itself, so this doesn't fail the cycle;
the summary page counts them for each phone.

Results go into `test-farm/farm.db`, with a summary page at
`test-farm/report.html` that refreshes every minute.

iPhones are **observed, not driven**. Maestro can't control a physical iPhone,
because its iOS driver needs Xcode on a Mac. Instead the farm uses
[pymobiledevice3](https://github.com/doronz88/pymobiledevice3) to:
- replay a GPX walk;
- record TestFlight upgrades, and app restarts when the app wasn't running;
- collect Soundscape crash and hang reports, battery level and a Soundscape
  syslog.

## How it differs from CI

| | CI | Test farm |
|---|---|---|
| Devices | Emulators | Physical phones, including an AOSP phone without Play services |
| Build | Debug | The release APK from the `Tag and build release` workflow |
| Upgrades | Not tested | Each release is installed over the previous one, keeping the data |
| Map data | Glasgow extract pushed as root | The current extract from the manifest, pushed without root, with search set to Offline and Wi-Fi turned off |
| Location | `adb emu geo fix` | A replayed GPX walk with speed and bearing, held at CI's Edinburgh point while the suite runs |
| Map | Off (Onboarding turns it off) | On |
| Duration | One run | Continuous |

## Making release builds testable

The farm doesn't use any debug-only hooks:

- **Logging:** release builds only send Kotlin warnings and errors to logcat.
  `adb shell setprop log.tag.Soundscape VERBOSE` makes the app send everything,
  once it's restarted, until the phone reboots. It works on any phone with adb,
  not just the farm's. The log includes the user's location.
- **Analytics:** setting `firebase.test.lab` makes `MainActivity` use dummy
  analytics, as it does in Firebase Test Lab.
- **Location:** a small mock location helper app (`test-farm/mock-location/`,
  not part of Soundscape) sets every fix, including speed and bearing.
  Soundscape only takes its direction from travel when a fix says the user is
  moving. Without speed and bearing it uses the phone's compass, and on a desk
  that points nowhere useful.
- **Maestro:** `testTagsAsResourceId` is set for every build type, so the same
  flows work on release builds.

## Things that will catch you out

- Phones need **Screen lock: None**. Maestro can't get past a PIN, and the farm
  reports a locked phone instead of testing it.
- Phones must be in **English** for now. Releases before the Settings and
  search result testTags are driven by English labels.
- Remove any Play Store or debug copy of Soundscape first. The farm only tests a
  build it installed itself, and reports anything else as blocked.
- Keep phones off USB hubs that lose disconnects. One here kept a ghost iPhone
  connection that hung `usbmuxd`.
