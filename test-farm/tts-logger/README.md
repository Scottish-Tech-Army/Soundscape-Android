# TTS logger

An Android text-to-speech engine that writes down everything apps say, for comparing
Soundscape's callouts with other apps'. It isn't part of Soundscape. Each utterance is
logged and finishes at once, **without being spoken**, so several apps can be logged at
the same time without waiting for each other.

## Use

```
test-farm/tts-logger/build.sh
adb install -r test-farm/tts-logger/build/tts-logger.apk
adb shell settings get secure tts_default_synth      # note it, to put back afterwards
adb shell settings put secure tts_default_synth org.scottishtecharmy.ttslogger
```

Or choose "TTS logger" in Android's Text-to-speech output settings. Then restart the
apps to be logged: an app picks its engine when it starts. If an app has its own
voice engine setting, as Lazarillo does, choose TTS logger there instead and leave the
phone's default alone. TTS logger needs Android 11 or later.

To hear the speech as well, and have apps told it has finished at the usual time:

```
adb shell settings put global tts_logger_speak 1     # settings delete global tts_logger_speak for silence
```

This speaks through Google's engine, or the first other engine installed. It takes
effect from the next utterance.

## Files

The logs are in `Download/tts-log`, one per app and session, named after the app:

```
adb pull /sdcard/Download/tts-log
```

`lazarillo-2026-12-29_14-03-22.txt` has a heading with the app's version, then a line for
each utterance: the time, a tab and the text. `[interrupted]` means the utterance before
it was cut off by the app.

An app that has said nothing for 10 minutes starts a new file. To start one sooner, move
or delete the old one.

## Replaying a walk

`replay.py` plays a GPX recording to the phone as mock location, in real time, so apps can
be compared on the same walk without going on it. It needs the farm's location helper
(`../mock-location`) installed and allowed. Each run gets new log files; earlier ones are
moved to `Download/tts-log/earlier`. Open the apps first and check that each shows its
ongoing notification: Android freezes a background app that has none.

```
test-farm/tts-logger/replay.py SERIAL walk.gpx OUTPUT_DIR --hold 5
```

## Limits

- Only apps that use Android's text-to-speech with this engine are logged, not ones that
  play recordings or cloud voices, or that name another engine.
- **Silent, apps think speech takes no time.** One that waits for a callout to finish
  before choosing the next can say more, sooner, than it would aloud, and nothing is
  ever `[interrupted]`. To see an app's real pacing, turn speech on.
- **Speaking, several apps share one queue.** Android gives an engine one utterance at a
  time, whichever app it's from. While one app is speaking, another's utterance waits, and
  is timed from when its turn comes. If its app replaces it while it's waiting, it is
  never logged. So with speech on, log one app at a time.
- An utterance cut off in about its last half second isn't marked: Android has taken all
  its audio by then.
