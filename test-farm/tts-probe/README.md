# TTS probe

A small Android helper that asks a text-to-speech engine on the phone to write given text
to a WAV file, without playing it. It isn't part of Soundscape. `scripts/callout-audio.py`
uses it to hear how a phone really says the app's callouts in each language: it builds
and installs the helper itself, and removes it afterwards.

The package is `org.scottishtecharmy.ttsprobe`, which doesn't contain Soundscape's
application id, so it can sit on a test farm phone without confusing Maestro.

## By hand

```
test-farm/tts-probe/build.sh
adb install -r test-farm/tts-probe/build/tts-probe.apk
U=content://org.scottishtecharmy.ttsprobe
adb shell content call --uri $U --method engines
adb shell content call --uri $U --method voices --extra engine:s:com.google.android.tts --extra lang:s:ar
adb shell content call --uri $U --method say --extra engine:s:com.google.android.tts \
    --extra lang:s:ar --extra out:s:one --extra text64:s:$(printf '%s' 'على بعد 1.6 كيلومتر' | base64 -w0)
adb shell content read --uri $U/one.wav > one.wav
```

- `engines` lists the installed engines, the default first.
- `voices` says whether the engine has the language (`available` is Android's
  `isLanguageAvailable`: negative means no) and lists its voices. A voice marked
  `notInstalled` is only spoken while the phone is online.
- `say` takes the text as base64, so that any script survives the shell. `voice` names
  one voice; otherwise the engine chooses for `lang`. The answer gives the outcome, the
  size of the file and the voice used.
- `batch` speaks many texts for one command, because each command to the phone takes over
  a second. Write a file with `content write --uri $U/batch.in`, one line for each text: a
  name, a tab and the text in base64. Then call `batch` with `in` and `out` naming the
  files, and read `$U/<out>`: for each text a line `name bytes outcome`, followed by that
  many bytes of WAV.
- Text can carry hints for the engine, to try what it makes of them: `⟦hi|15⟧` marks "15"
  as Hindi (a `LocaleSpan`) and `⟦#|15⟧` as a number (a `TtsSpan`).

Nothing is played aloud, and the phone's language and default engine are not changed.
