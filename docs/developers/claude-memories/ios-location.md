---
title: iOS location
layout: page
parent: Claude memories
grand_parent: Information for developers
has_toc: true
---

# iOS location

How the iPhone's location behaves in practice, what has already been measured, and how to
investigate a gap in an iPhone recording. The settings themselves, and why each was chosen, are
explained in the comments in `shared/src/iosMain/.../locationprovider/IosLocationProvider.kt`.

* TOC
{:toc}

## Location manager settings don't change the fixes

To compare activity types and accuracy settings, four `CLLocationManager`s were run at once in
one app: Fitness and OtherNavigation, each at Best and at BestForNavigation. At a desk and while
walking, all four received **byte-identical** fixes, with the same timestamps, coordinates,
accuracies and courses. CoreLocation shares one location engine among all the managers in an app,
so recording side by side can't compare these settings. Only separate passes can. Four passes
down the same street showed no clear difference between any of them.

The settings were therefore chosen for other reasons:

* **Activity type Other**, as the legacy app used. OtherNavigation is documented by Apple for
  vehicles (boats, trains, planes).
* **Accuracy Best**, not BestForNavigation. BestForNavigation delivered each fix 1-2.2 s late on
  a walk, against 0.04-0.16 s under Best, and the lag showed on the map.

For questions about iPhone GPS quality, look at the conditions (buildings, trees) and at the
course accuracy scaling below. Don't re-run this experiment or switch settings by speed.

## Course accuracy is rescaled, provisionally

CoreLocation reports course accuracy far more pessimistically than Android, so iPhone courses
mostly failed the geoengine's 45° trust gate. `COURSE_ACCURACY_SCALE = 0.5` halves it. The
comment beside it has the measurements, which come from **one** walk recorded on an iPhone and a
Pixel side by side.

Since `TravelHeadingEstimator`, the scale matters less. Replays without it give nearly the same
callouts, but 50-76% of iPhone headings then come from the fallbacks (a looser course on a matched
road, the bearing of movement) rather than the trusted course.

The scale is kept until recordings from other iPhone models arrive. With them, re-measure each
model's reported course accuracy against its actual course error, using a simultaneous Android
recording as the reference where there is one. Then keep the factor, change it, or revert it.
Changing or reverting it needs a `RECORDER_VERSION` bump (`GeoEngine.kt`). Reverting also means
restoring the raw values in the iPhone test recordings (ToFabricBazaar-iOS,
TreeCoveredWalk-iphone, iphoneTravel), which were rewritten with halved values.

## Gaps in a locked-phone recording

A recording with no fixes for a long stretch while the phone was locked usually means
authorisation, not suspension. Check the authorisation state before anything else.

The case that established this: an hour-long gap, with the phone locked, in a walk. The device log
showed the app was **not** suspended: `runningboardd` had it running and active throughout. Instead
`locationd` logged "Got location, but not sending location to client because ProvisionalIntermediation
said so" once a second, with `RegResult kCLClientRegistrationResultAllowedAlwaysProvisionally`.

Answering "Allow While Using" to `requestAlwaysAuthorization` gives *provisional* Always. Settings
shows "While Using", and background delivery is held until iOS shows its own "Change to Always
Allow?" prompt. That prompt appeared when the app came back to the foreground. Soundscape needs
real Always for walking with the phone locked, which is why main asks for it (see
`isPermissionGranted`).

What the user is told depends on the state:

| State | Warning when the app opens, and on Home | Troubleshooting screen |
|---|---|---|
| Not asked yet | nothing | says what to choose, and a tap shows the prompt |
| Denied, or Location Services off | warning | problem, and a tap opens Settings |
| While Using | warning | problem, and a tap opens Settings |
| Always, provisional or real | nothing | OK, with advice to check Settings if callouts stop when locked |
| Always, but Precise Location off | warning | problem, and a tap opens Settings |

The warning is a dialog, read out by a screen reader or spoken by Soundscape if there isn't one,
because a user who is about to pocket the phone won't look for text on the Home screen. It comes
back each time the app is opened until the problem is put right (`LocationWarning.kt`, both
platforms). Location is read again every two seconds while the app is in front, as iOS can report
a change made in Settings after the app has become active.

The app can't tell provisional Always from real Always, so never warn about it as if it were known.

Step counts can't show suspension either: `GpxRecorder` samples the pedometer only when it stores
a fix, so no fixes means no step data.

## Siri and Shortcuts launch the app headlessly

Every App Intent sets `openAppWhenRun = false` and starts the service, and with it
`IosLocationProvider`, with background updates allowed and never paused. A process launched that
way has no scene, so it never appears in the app switcher. The user can't swipe it away, and
doesn't know it is there. One user saw iOS warn that Soundscape had used location in the
background for three days after they had swiped the app away.

**On main this is still open.** A fix pauses the location and direction providers once a one-shot
intent has finished, unless the UI has been on screen or a beacon or route is active. It is on the
unmerged branch `ios-background-location-after-intents`, and wasn't taken before the public beta.
That branch also switches authorisation to When In Use, which is wrong (see above): bring over only
the intent pause. Even with that fix, two gaps would remain:

* `IosAudioEngine` never deactivates the audio session, so after a callout intent the `audio`
  background mode keeps the process alive. It idles without GPS, but doesn't exit.
* A route or beacon started by voice that then completes in the background leaves the providers
  running, because nothing checks again whether location is still needed.

## Working on iOS from Linux

* `./gradlew -PincludeIos=true :shared:compileKotlinIosArm64` compiles the iOS Kotlin on Linux. It
  can't link, and Swift needs a Mac, but it catches most mistakes in `iosMain`.
* **Device logs:** `pymobiledevice3 syslog collect --start-time <unix time> out.logarchive`
  collects the unified log over USB. 65 minutes came to about 268 MB. The prebuilt Linux
  `unifiedlog_iterator` from [mandiant/macos-UnifiedLogs](https://github.com/mandiant/macos-UnifiedLogs)
  converts it: `unifiedlog_iterator -m log-archive -i out.logarchive -o out.jsonl`. Expect about
  2.5 GB of JSON lines and plenty of harmless UTF-8 errors. Filter it with a streaming script:
  times are in nanoseconds, and messages can span lines.
* Entries from before a reboot survive in the archive, with a different `boot_uuid`, so turning
  the phone off doesn't lose the evidence.
* Useful processes: `runningboardd` ("Calculated state for app&lt;org.scottishtecharmy.soundscape...&gt;")
  for whether the app was running, and `locationd` (`#AuthContext`, `#AuthPrompt`, `#provisional`)
  for authorisation.
