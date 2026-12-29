package org.scottishtecharmy.ttslogger;

import android.media.AudioFormat;
import android.os.Process;
import android.provider.Settings;
import android.speech.tts.SynthesisCallback;
import android.speech.tts.SynthesisRequest;
import android.speech.tts.TextToSpeech;
import android.speech.tts.TextToSpeechService;
import android.speech.tts.Voice;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Writes down each utterance (see SpeechLog) and finishes it at once, silently.
 * Android runs every app's requests through onSynthesizeText one at a time, so
 * speaking them would make each app wait for the others.
 *
 * With the global setting tts_logger_speak at 1, a real engine (see Speaker)
 * synthesizes the text instead and Android plays it for the app that asked, so the app
 * sounds as usual and hears "finished speaking" at the usual time. An utterance that
 * waited behind another is then timed from when its turn came.
 *
 * Languages and voices are the real engine's either way.
 */
public class LoggingTtsService extends TextToSpeechService {
    private volatile Speaker speaker;
    private volatile String[] language = {"eng", "GBR", ""};

    @Override
    public void onCreate() {
        speaker = new Speaker(this);
        super.onCreate(); // calls onLoadLanguage
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        speaker.shutdown();
    }

    @Override
    protected void onSynthesizeText(SynthesisRequest request, SynthesisCallback callback) {
        if (request.getCallerUid() == Process.myUid()) {
            // Android fell back to the default engine, us, for our own Speaker.
            callback.error(TextToSpeech.ERROR_SERVICE);
            return;
        }
        String text = String.valueOf(request.getCharSequenceText());
        File file = text.trim().isEmpty()
                ? null : SpeechLog.said(this, request.getCallerUid(), text);
        if (Settings.Global.getInt(getContentResolver(), "tts_logger_speak", 0) != 1) {
            finishSilently(callback);
            return;
        }
        Speaker.Outcome outcome = speaker.speak(request, callback);
        if (outcome == Speaker.Outcome.STOPPED && file != null) {
            SpeechLog.line(file, "[interrupted]");
        } else if (outcome == Speaker.Outcome.FAILED) {
            Log.w(SpeechLog.TAG, "no audio for: " + text);
        }
    }

    /** A moment of silence rather than nothing, so an app saving speech gets a valid file. */
    private static void finishSilently(SynthesisCallback callback) {
        byte[] silence = new byte[640]; // 20 ms
        if (callback.start(16000, AudioFormat.ENCODING_PCM_16BIT, 1) == TextToSpeech.SUCCESS) {
            callback.audioAvailable(silence, 0, silence.length);
        }
        callback.done();
    }

    @Override
    protected void onStop() {
        // Speaker sees the stop in the callback's status. Acting on it here, on another
        // thread, could cut off the next utterance if that had already begun.
    }

    @Override
    protected int onIsLanguageAvailable(String lang, String country, String variant) {
        return speaker.isLanguageAvailable(locale(lang, country, variant));
    }

    @Override
    protected int onLoadLanguage(String lang, String country, String variant) {
        int available = onIsLanguageAvailable(lang, country, variant);
        if (available >= TextToSpeech.LANG_AVAILABLE) {
            language = new String[] {lang, country, variant};
        }
        return available;
    }

    @Override
    protected String[] onGetLanguage() {
        return language;
    }

    @Override
    public List<Voice> onGetVoices() {
        return new ArrayList<>(speaker.voices().values());
    }

    @Override
    public String onGetDefaultVoiceNameFor(String lang, String country, String variant) {
        return speaker.defaultVoice(locale(lang, country, variant));
    }

    @Override
    public int onIsValidVoiceName(String name) {
        return speaker.voices().containsKey(name) ? TextToSpeech.SUCCESS : TextToSpeech.ERROR;
    }

    @Override
    public int onLoadVoice(String name) {
        return onIsValidVoiceName(name);
    }

    static Locale locale(String lang, String country, String variant) {
        return new Locale(lang == null ? "" : lang, country == null ? "" : country,
                variant == null ? "" : variant);
    }
}
