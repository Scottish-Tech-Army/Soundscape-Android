package org.scottishtecharmy.ttslogger;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.media.AudioFormat;
import android.os.Bundle;
import android.os.Looper;
import android.speech.tts.SynthesisCallback;
import android.speech.tts.SynthesisRequest;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * The real engine: Google's, or the first other one installed. Audio is taken from
 * it as it is synthesized, so speech starts about as soon as it would without us.
 */
final class Speaker {
    enum Outcome { DONE, STOPPED, FAILED }

    private static final String PREFERRED = "com.google.android.tts";
    private static final long CONNECT_TIMEOUT_S = 5;
    private static final long AUDIO_TIMEOUT_S = 15;

    /** One message from the real engine about an utterance. */
    private static final class Event {
        enum Kind { FORMAT, AUDIO, END, ERROR }

        final Kind kind;
        final String id;
        byte[] audio;
        int rate, encoding, channels;

        Event(Kind kind, String id) {
            this.kind = kind;
            this.id = id;
        }
    }

    /** A connection to the engine, replaced if the engine goes away. */
    private static final class Connection {
        TextToSpeech tts;
        final CountDownLatch answered = new CountDownLatch(1);
        volatile boolean ok;
    }

    private final Context context;
    private final LinkedBlockingQueue<Event> events = new LinkedBlockingQueue<>();
    private final Map<Locale, String> defaultVoices = new ConcurrentHashMap<>();
    private volatile Map<String, Voice> voices = new HashMap<>();
    private volatile Connection connection;
    private int lastId;

    Speaker(Context context) {
        this.context = context;
        connection = connect();
    }

    private Connection connect() {
        Connection c = new Connection();
        String engine = null;
        for (ResolveInfo info : context.getPackageManager().queryIntentServices(
                new Intent(TextToSpeech.Engine.INTENT_ACTION_TTS_SERVICE), 0)) {
            String pkg = info.serviceInfo.packageName;
            if (pkg.equals(PREFERRED)
                    || (engine == null && !pkg.equals(context.getPackageName()))) {
                engine = pkg;
            }
        }
        if (engine == null) {
            // Not left to Android: it would fall back to the default engine, us.
            Log.e(SpeechLog.TAG, "no other text-to-speech engine is installed");
            c.answered.countDown();
            return c;
        }
        Log.i(SpeechLog.TAG, "speaking through " + engine);
        c.tts = new TextToSpeech(context, status -> {
            c.ok = status == TextToSpeech.SUCCESS;
            c.answered.countDown();
        }, engine);
        c.tts.setOnUtteranceProgressListener(new Listener());
        return c;
    }

    /**
     * The engine once connected, or null. Doesn't wait on the main thread, which is
     * where the connection is announced.
     */
    private TextToSpeech engine() {
        Connection c = connection;
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                c.answered.await(CONNECT_TIMEOUT_S, TimeUnit.SECONDS);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return c.ok ? c.tts : null;
    }

    void shutdown() {
        if (connection.tts != null) {
            connection.tts.shutdown();
        }
    }

    int isLanguageAvailable(Locale locale) {
        TextToSpeech tts = engine();
        // Still connecting: don't have Android rule the language out.
        return tts == null ? TextToSpeech.LANG_AVAILABLE : tts.isLanguageAvailable(locale);
    }

    Map<String, Voice> voices() {
        if (voices.isEmpty()) {
            TextToSpeech tts = engine();
            Set<Voice> all = tts == null ? null : tts.getVoices();
            if (all != null) {
                Map<String, Voice> byName = new HashMap<>();
                for (Voice voice : all) {
                    byName.put(voice.getName(), voice);
                }
                voices = byName;
            }
        }
        return voices;
    }

    /** The voice the engine uses for a locale; the only way to ask is to select it. */
    synchronized String defaultVoice(Locale locale) {
        String name = defaultVoices.get(locale);
        TextToSpeech tts = name == null ? engine() : null;
        if (tts != null && tts.setLanguage(locale) >= TextToSpeech.LANG_AVAILABLE
                && tts.getVoice() != null) {
            name = tts.getVoice().getName();
            defaultVoices.put(locale, name);
        }
        return name;
    }

    /** Speaks through the callback, blocking until all the audio is handed over. */
    Outcome speak(SynthesisRequest request, SynthesisCallback callback) {
        events.clear();
        String id = "u" + ++lastId;
        File discarded = new File(context.getCacheDir(), "speech.wav");
        if (!synthesize(request, discarded, id)) {
            // The engine has gone away (updated, or killed by Android): connect again.
            Log.w(SpeechLog.TAG, "reconnecting to the engine");
            shutdown();
            connection = connect();
            if (!synthesize(request, discarded, id)) {
                callback.error(TextToSpeech.ERROR_SERVICE);
                return Outcome.FAILED;
            }
        }
        try {
            return relay(id, callback);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            stop();
            return Outcome.STOPPED;
        } finally {
            discarded.delete();
        }
    }

    private synchronized boolean synthesize(SynthesisRequest request, File file, String id) {
        TextToSpeech tts = engine();
        if (tts == null) {
            return false;
        }
        Voice voice = voices().get(request.getVoiceName());
        if (voice == null || tts.setVoice(voice) != TextToSpeech.SUCCESS) {
            tts.setLanguage(LoggingTtsService.locale(
                    request.getLanguage(), request.getCountry(), request.getVariant()));
        }
        tts.setSpeechRate(request.getSpeechRate() / 100f);
        tts.setPitch(request.getPitch() / 100f);
        return tts.synthesizeToFile(request.getCharSequenceText(), new Bundle(), file, id)
                == TextToSpeech.SUCCESS;
    }

    /**
     * Passes the audio on. The callback may only be used on Android's synthesis thread,
     * which this is. Its methods stop returning SUCCESS once the app has stopped or
     * replaced the utterance (with STOPPED or plain ERROR, depending on the app).
     */
    private Outcome relay(String id, SynthesisCallback callback) throws InterruptedException {
        while (true) {
            Event event = events.poll(AUDIO_TIMEOUT_S, TimeUnit.SECONDS);
            if (event == null) {
                stop();
                callback.error(TextToSpeech.ERROR_NETWORK_TIMEOUT);
                return Outcome.FAILED;
            }
            if (!id.equals(event.id)) {
                continue; // left over from an utterance that was stopped
            }
            int status = TextToSpeech.SUCCESS;
            switch (event.kind) {
                case FORMAT:
                    status = callback.start(event.rate, event.encoding, event.channels);
                    break;
                case AUDIO:
                    int max = callback.getMaxBufferSize();
                    for (int at = 0; at < event.audio.length && status == TextToSpeech.SUCCESS;
                            at += max) {
                        status = callback.audioAvailable(
                                event.audio, at, Math.min(max, event.audio.length - at));
                    }
                    break;
                case END:
                    if (!callback.hasStarted()) { // nothing audible in the text
                        callback.start(16000, AudioFormat.ENCODING_PCM_16BIT, 1);
                    }
                    return callback.done() == TextToSpeech.SUCCESS
                            ? Outcome.DONE : Outcome.STOPPED;
                case ERROR:
                    callback.error(TextToSpeech.ERROR_SYNTHESIS);
                    return Outcome.FAILED;
            }
            if (status != TextToSpeech.SUCCESS) {
                stop();
                return Outcome.STOPPED;
            }
        }
    }

    private void stop() {
        Connection c = connection;
        if (c.ok) {
            c.tts.stop();
        }
    }

    private final class Listener extends UtteranceProgressListener {
        @Override
        public void onBeginSynthesis(String id, int rate, int encoding, int channels) {
            Event event = new Event(Event.Kind.FORMAT, id);
            event.rate = rate;
            event.encoding = encoding;
            event.channels = channels;
            events.add(event);
        }

        @Override
        public void onAudioAvailable(String id, byte[] audio) {
            Event event = new Event(Event.Kind.AUDIO, id);
            event.audio = audio;
            events.add(event);
        }

        @Override
        public void onStart(String id) {}

        @Override
        public void onDone(String id) {
            events.add(new Event(Event.Kind.END, id));
        }

        @Override
        public void onError(String id) {
            events.add(new Event(Event.Kind.ERROR, id));
        }

        @Override
        public void onStop(String id, boolean interrupted) {
            events.add(new Event(Event.Kind.ERROR, id));
        }
    }
}
