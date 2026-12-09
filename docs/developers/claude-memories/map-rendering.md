---
title: Map rendering
layout: page
parent: Claude memories
grand_parent: Information for developers
has_toc: true
---

# Map rendering

The map on the home screen, the full screen map and the maps on other screens are all drawn by
[maplibre-compose](https://github.com/maplibre/maplibre-compose), which since 0.15 runs MapLibre
Native through its C API (MapLibre Native FFI) rather than through the MapLibre Android SDK. This
page collects what isn't obvious from the code: how the map is kept on screen, the Android surface
bugs that shaped it, and how to investigate native MapLibre crashes.

* TOC
{:toc}

## Which renderer

`app/build.gradle.kts` pulls in `maplibre-compose` with the **OpenGL** runtime
(`maplibre-compose-runtime-opengl-android`). Keep it that way unless you are deliberately
dropping older phones. A Vulkan renderer has no OpenGL fallback, so a phone without Vulkan
support can't draw the map at all. Low-end Android Go phones are the usual examples, and they are
among the phones our users have. This happened once already with the old MapLibre Android SDK. Its
plain `android-sdk` artifact quietly became the Vulkan build at 13.0. That build added a required
`android.hardware.vulkan.version` feature to the merged manifest, and Play stopped offering the
beta to those phones.

When changing MapLibre versions or artifacts, check the merged manifest for new `uses-feature`
entries. Check the APK's native libraries too, to confirm you got the renderer you intended.

## One map, created once at its final size

`FullScreenableMap` (`shared/.../screens/home/home/FullScreenableMap.kt`) is the map a screen
shows either in its place or filling the screen. Two rules come from bugs on real phones, and are
explained in its KDoc:

1. **The map stays in one place in the composition.** A screen calls `Content()` from the same
   place whether or not it is full screen. Going full screen leaves out the content around the map
   and gives the map a modifier that fills the space, so the map is only resized. Composing it
   anywhere else, whether as a second map or by moving it with `movableContentOf`, detaches its
   Android view. That throws away the surface and everything on the GPU. On a Samsung A54 it left
   the screen blank for about 270 ms, and the labels took up to 2 s to settle. Resizing in place
   costs a single glitched frame.
2. **The map is only created once its size is known.** `SharedHomeContent` measures the slot the
   map will fill (`mapSlotHeight`) and doesn't compose the map until it has (`mapSized`). See
   [Stale crop after a resize](#stale-crop-after-a-resize) for why.

`SharedHomeContent` also uses `Modifier.remeasureOnChange(fullscreen)` on its root. Going full
screen removes the bottom bar, and the `Scaffold` reports that as a padding change while it is
being measured. Content with no other reason to remeasure only sees the change a frame later, so
for that frame the map filled the old space.

## Android surface bugs

On Android the map draws into a `SurfaceView`. Both bugs below were in how that surface was
created, not in MapLibre's rendering. When a map comes up blank or cropped, check the surface
first.

### No surface on a static screen

On a phone without a compass (a Cubot J10), pressing the full screen map button gave a blank map.
It happened every time with a finger, but only sometimes with an instant `adb shell input tap`.

A `SurfaceView` only creates its surface during a pre-draw pass. MapLibre's view is attached
partway through the frame that composes the map, after that frame's pre-draw has gone by. It gets
its surface on the next frame, but a static screen may never draw one. Phones with a compass
never showed the bug, because heading updates keep redrawing the user symbol. A finger press also
often hid it, because the button's ripple was still animating. Turning the screen off and on, or
anything that called `invalidate()`, brought the map back straight away.

The fix is `RedrawUntilSurfacesCreated()` in `shared/src/androidMain/.../PlatformMapContainer.kt`.
It invalidates the view on each frame, for up to 60 frames, while any visible `SurfaceView` has no
valid surface.

### Stale crop after a resize

On a Samsung A54 (Android 16), the full screen map once showed at its previous inline size in the
top-left corner, with black around it. A Cubot on Android 11 was unaffected.

When a map is created at one size and resized a frame later, the `SurfaceView` sets its layer crop
twice in quick succession. The creation transaction is attached to the next frame, but the resize
is applied immediately, so the older crop can land last. It only matters where the crop is set on
the UI thread. That happens on builds with `Flags.clipSurfaceviews()` off, as on this Samsung;
with it on, the render thread sets the crop and the order is right.

The first fix tried was a 1 px resize for one frame after every size change, applied on every
phone. It was rejected in favour of removing the trigger. The map now never moves in the
composition, and is never created before its size is known. Prefer that kind of fix over a
universal workaround for this family of bug.

### Diagnosing surface problems

* `adb shell dumpsys activity top` shows the map view's flags: `VFED..CL.` once the map is
  initialised, `V.ED.....` when it never got a surface. In code, check `holder.surface.isValid`.
* `adb shell dumpsys SurfaceFlinger` lists each layer's `geomBufferSize` (the buffer) and
  `geomLayerBounds` (the crop). A crop smaller than the buffer is the stale-crop bug.
* Samsung builds log `SurfaceView` internals: `adb logcat --pid <pid>` shows `Changes:
  creating=.. size=..`, `pST:` (performSurfaceTransaction) and `registerCallbackForPendingTransactions`.
  `adb logcat -b events | grep surfaceview_` shows surface destroy, create and resize events.
* To read hidden `SurfaceView` fields by reflection in a debug build, run
  `adb shell settings put global hidden_api_policy 1`, and delete the setting afterwards.
* To time a transition: run `screenrecord` and `logcat --pid` around an `input tap`, then extract
  the frames at 60 fps with ffmpeg. Compare the SurfaceFlinger buffer and crop after each step.
* Reproduce tap-related bugs with a held press (`adb shell input swipe x y x y 120`). An instant
  `input tap` under-reports them.

## Testing on your own phone

A debug build normally replaces the Play release, wiping its markers and routes. To install
alongside it instead, build with `-PdebugAppIdSuffix=.something` (see `app/build.gradle.kts`).
Firebase then needs a client for the new package name in a local
`app/src/debug/google-services.json`.

On slow phones, a cold debug build can hit an ANR in `startForegroundService` before the app is
compiled. To avoid it, compile the app ahead of time with
`adb shell cmd package compile -m speed -f <package>`.

To skip onboarding on a fresh debug install, add `<boolean name="FirstLaunch" value="false" />`
to `<package>_preferences.xml` using `run-as`.

## Native crashes

### Symbolicating MapLibre frames

MapLibre's native library ships stripped, so Crashlytics and Play Console can't symbolicate its
frames, and "nearest exported symbol" guesses are wrong. The app's own native code is
symbolicated, through `ndk { debugSymbolLevel = "FULL" }` in the release build type.

Through maplibre-compose 0.13 the library was the Android SDK's `libmaplibre.so`. Its symbols are
published with each release: GitHub tag `android-v<version>`, asset
`debug-symbols-maplibre-android-opengl-release-android-v<version>.tar.gz`. Check that the BuildId
matches the crash (`llvm-readelf -n`), then run `llvm-addr2line -f -C -i -e libmaplibre.so
0x<offset>` for each frame. The NDK's LLVM tools are under `<ndk>/toolchains/llvm/prebuilt/*/bin/`.

Since 0.15 the library is `libmaplibre-native-c.so` (MapLibre Native FFI). **No debug symbols are
published for it.** The `maplibre-native-ffi` release asset
`maplibre-native-c-android-arm64-egl.tar.gz` (tag `core/v<version>`) holds the same stripped
`.so`. It also holds the static archives `libmaplibre-native-c.a` (with a full symbol table) and
`libmln_ffi_platform.a`. To symbolicate, relink a shared library from those archives with the
NDK's `clang++`:

* `-shared`, a version script exporting `mln_*`, and `-u mln_plugin_register_v1`
* `--whole-archive` for the archives
* `-static-libstdc++ -lEGL -lGLESv3 -landroid -llog -lz`

The result has a different BuildId and isn't byte-identical, but its functions come in the same
order with small offsets. To match them up, hash the first dozen instructions of each function,
with branch, `adrp`, `add :lo12:` and load-immediate operands masked. Then take the candidate
nearest the running offset. Done this way, about 16,000 of 20,000 functions were matched, with
every exported name that could be checked correct. Only functions under about 48 bytes stay
unnamed.

### Corrupt offline extracts

`std::runtime_error: unknown compression method`, followed by `std::terminate` and SIGABRT, comes
from MapLibre's PMTiles source. It fails to inflate a tile on a worker thread that has no
`try`/`catch`. The cause is a damaged `.pmtiles` extract, usually a download that was cut short.

The app therefore validates every extract with `isPmtilesUsable()` (`shared/.../utils/ExtractPaths.kt`)
before handing it to MapLibre, and before publishing a finished download (`OfflineMapManager`).
Checking the front of the file isn't enough. MapLibre also reads the leaf directories and tile
data at the tail, which is where a truncated download is damaged. The check therefore also
confirms that every section the header declares fits within the file. It then decompresses the
physically last tile, which catches a file of the right length with a damaged tail.
`PmtilesValidationTest` covers both cases.
