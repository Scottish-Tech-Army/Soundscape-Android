---
title: Maestro traps
layout: page
parent: Claude memories
grand_parent: Information for developers
has_toc: true
---

# Maestro traps

Problems found while writing and running the [Maestro UI tests]({% link developers/maestro-tests.md %}),
which are easy to mistake for a broken app or a broken flow. Read that page first: this one only
adds the traps.

* TOC
{:toc}

## Elements a flow can't see

### Dialogs and popups need their own `testTagsAsResourceId`

Maestro finds Compose elements by `testTag`, which reaches UI Automator as a resource id only
under a `testTagsAsResourceId = true` semantics modifier. A `Popup`, `AlertDialog` or `Dialog`
renders in a window of its own with its own semantics tree, so the modifier set on the screen
never reaches it. Every tag inside is then invisible (`adb shell uiautomator dump` shows
`resource-id=""`), even though the dialog looks fine. Add `Modifier.testTagsAsResourceId()`
(`shared/.../platform/TestTagsAsResourceId.kt`) to the dialog's own modifier. Any new dialog
or `DropdownMenu` needs it.

An `optional: true` tap on a dialog element can hide this: the flow passes whether or not the
element was ever found.

### Matching a label only works in one language

The test farm's random tapping can change the app's language, and then a flow that looks for
"Exit location simulation" never finds it. Give every control a `testTag` and match on that. When
one control does two things, tag it by what a tap will do: the menu's guided tutorial item is
`menuAudioTutorial`, or `menuAudioTutorialCancel` while the tutorial runs. A flow still needs the
English label as a fallback until every release that the farm tests has the tag.

### `clearAndSetSemantics` hides the tags beneath it

`clearAndSetSemantics` on a parent removes its descendants' `testTag`s from the semantics tree,
not just from what TalkBack announces. It is used on purpose to merge a control's icon and labels
into one announcement for screen-reader users, so don't remove it. Put the tag on a wrapper
*outside* it instead, so that the merged control can be tapped as one element.

## Taps that land somewhere else

### A map under a swipe eats it

A rendered map under a swipe takes the gesture as a pan, so the screen underneath doesn't scroll.
That is why the suite keeps the map switched off, and turns it on only inside the flow that tests
it.

### A tap near the bottom can be the home gesture

On gesture navigation, a tap on an element very low on the screen can land in the system's
bottom gesture strip. Android takes it as "go home". The app doesn't crash: its task is sent to
the back and the launcher shows, so the next step fails in a confusing way. Confirm it with:

```
adb logcat -d | grep -i "QuickstepLaunchHome\|LAUNCHER_TASKBAR_HOME_BUTTON_TAP"
```

Scroll the element clear of the edge before tapping it. This happens even when no scrolling was
needed to find the element, so nudge it explicitly for that tap. Don't nudge after every find:
that overscrolls short lists.

### Waiting on something that scrolled away

A `WaitForScreen` anchor should be fixed or sticky chrome (an app bar button), not scrollable
content. A section header can be far off screen when the user comes back from deep in a later
section.

### Navigation that doesn't return where you expect

These were observed rather than traced in the code. Check again if a flow relies on them.

* Dismissing the system share sheet with Back lands on Home, not on the screen that opened it.
* Saving a marker edit returns to Home. Deleting a marker only closes the dialog, leaving a stale
  Location Details screen behind it.
* With no email or store app (plain AOSP emulator images), Rate and Contact Support show a "No
  apps can perform this action" sheet that can take several Back presses to clear. Repeat Back
  until Home is visible rather than pressing a fixed number of times.
* The free-text search only runs on the keyboard's search action, so `inputText` must be followed
  by `pressKey: Enter`.

## CI failures that aren't UI failures

The first flow (Onboarding) sometimes fails on the emulator because adbd restarts just as Maestro
launches the app. `rf()` in `.github/workflows/run-maestro-tests.yaml` retries a flow once if its
JUnit report matches one of the known messages. There have been three wordings so far: "Unable to
launch app", "device offline", and a bare "Unknown error". Maestro's JUnit writer reduces a
`DeviceServerDiedException` to "Unknown error". The real text is only in the per-flow `maestro.log`
inside the `maestro-reports-*` artifact:

```
gh run download <run-id> -n maestro-reports-<matrix> -R Scottish-Tech-Army/Soundscape-Android
```

If a first flow fails in a new way, read `maestro.log` before treating it as a UI regression. The
retry only applies to a failure on a flow's first command, so it can't repeat a stateful flow's
changes.

## Running several devices at once

* Concurrent Maestro runs share `~/.cache/maestro` and prune each other's run folders. A long run
  can then hang at exit until its flow times out. Give each device its own `XDG_CACHE_HOME` and
  `XDG_STATE_HOME`.
* `launchApp` with `permissions: all` finds the APK through `pm list packages -f | grep <appId>`
  and takes the first match. Any other installed package whose name contains the app id (the test
  instrumentation APK, or a `-PdebugAppIdSuffix` build) can be listed first. Maestro then reads
  that APK's manifest and grants nothing, and Onboarding sticks on the permissions screen.
  Uninstall such packages from test devices.
* Local runs need an emulator image that allows `adb root`: a plain `default` (AOSP) system image,
  not a Google Play one.
