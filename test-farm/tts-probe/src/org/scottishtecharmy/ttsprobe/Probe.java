package org.scottishtecharmy.ttsprobe;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.util.Base64;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.file.Files;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/** Synthesises given text to a WAV file with a named engine, without playing it. */
public class Probe extends ContentProvider {
    private TextToSpeech tts;
    private String ttsEngine;

    private synchronized TextToSpeech engine(String name) throws Exception {
        if (tts != null && name.equals(ttsEngine)) return tts;
        if (tts != null) tts.shutdown();
        final CountDownLatch ready = new CountDownLatch(1);
        final int[] status = {TextToSpeech.ERROR};
        tts = new TextToSpeech(getContext(), s -> { status[0] = s; ready.countDown(); },
                name.isEmpty() ? null : name);
        if (!ready.await(20, TimeUnit.SECONDS) || status[0] != TextToSpeech.SUCCESS) {
            tts = null;
            throw new Exception("engine init failed: " + status[0]);
        }
        ttsEngine = name;
        return tts;
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        Bundle out = new Bundle();
        try {
            String name = extras != null && extras.getString("engine") != null
                    ? extras.getString("engine") : "";
            if (method.equals("engines")) {
                TextToSpeech t = engine("");
                StringBuilder sb = new StringBuilder("default=" + t.getDefaultEngine());
                for (TextToSpeech.EngineInfo e : t.getEngines()) sb.append(" | ").append(e.name);
                out.putString("result", sb.toString());
                return out;
            }
            TextToSpeech t = engine(name);
            if (method.equals("voices")) {
                String lang = extras.getString("lang");
                StringBuilder sb = new StringBuilder();
                sb.append("available=").append(t.isLanguageAvailable(Locale.forLanguageTag(lang)));
                for (Voice v : t.getVoices()) {
                    if (!v.getLocale().getLanguage().equals(new Locale(lang).getLanguage())) continue;
                    sb.append(" | ").append(v.getName()).append(" net=")
                      .append(v.isNetworkConnectionRequired()).append(" ").append(v.getFeatures());
                }
                out.putString("result", sb.toString());
                return out;
            }
            if (method.equals("say")) {
                String lang = extras.getString("lang");
                String text = new String(Base64.decode(extras.getString("text64"), Base64.DEFAULT),
                        StandardCharsets.UTF_8);
                File f = new File(getContext().getCacheDir(), extras.getString("out") + ".wav");
                int set = t.setLanguage(Locale.forLanguageTag(lang));
                String voice = extras.getString("voice");
                if (voice != null) for (Voice v : t.getVoices()) if (v.getName().equals(voice)) t.setVoice(v);
                String how = say(t, text, f);
                Voice used = t.getVoice();
                out.putString("result", how + " setLanguage=" + set + " bytes=" + f.length()
                        + " voice=" + (used == null ? "?" : used.getName()));
                return out;
            }
            if (method.equals("batch")) {
                // The file named by "in" (written with `content write`) has a line for each
                // text: a name, a tab and the text in base64. The answer file, "out", has for
                // each a line "name bytes outcome" followed by that many bytes of WAV.
                File cache = getContext().getCacheDir();
                t.setLanguage(Locale.forLanguageTag(extras.getString("lang")));
                String voice = extras.getString("voice");
                if (voice != null) for (Voice v : t.getVoices()) if (v.getName().equals(voice)) t.setVoice(v);
                File wav = new File(cache, "batch.wav");
                int spoken = 0, lines = 0;
                try (BufferedReader in = new BufferedReader(new InputStreamReader(
                             new FileInputStream(new File(cache, extras.getString("in"))), StandardCharsets.UTF_8));
                     OutputStream answer = new FileOutputStream(new File(cache, extras.getString("out")))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        int tab = line.indexOf('\t');
                        if (tab < 0) continue;
                        lines++;
                        String text = new String(Base64.decode(line.substring(tab + 1), Base64.DEFAULT),
                                StandardCharsets.UTF_8);
                        String how = say(t, text, wav);
                        boolean ok = how.equals("ok") && wav.length() > 44;
                        if (ok) spoken++;
                        answer.write((line.substring(0, tab) + " " + (ok ? wav.length() : 0) + " "
                                + how.replace(' ', '_') + "\n").getBytes(StandardCharsets.UTF_8));
                        if (ok) Files.copy(wav.toPath(), answer);
                    }
                }
                Voice used = t.getVoice();
                out.putString("result", "spoken=" + spoken + " of=" + lines
                        + " voice=" + (used == null ? "?" : used.getName()));
                return out;
            }
            out.putString("result", "unknown method");
        } catch (Exception e) {
            out.putString("result", "failed: " + e);
        }
        return out;
    }

    /**
     * Hints for the engine, to try what it makes of them. ⟦hi|15⟧ marks "15" as Hindi (a
     * LocaleSpan), and ⟦#|15⟧ marks it as a number to be read as one (a TtsSpan).
     */
    private CharSequence marked(String text) {
        if (text.indexOf('⟦') < 0) return text;
        SpannableStringBuilder out = new SpannableStringBuilder();
        int at = 0;
        while (true) {
            int open = text.indexOf('⟦', at);
            int bar = open < 0 ? -1 : text.indexOf('|', open);
            int close = bar < 0 ? -1 : text.indexOf('⟧', bar);
            if (close < 0) break;
            out.append(text, at, open);
            String how = text.substring(open + 1, bar), inner = text.substring(bar + 1, close);
            int start = out.length();
            out.append(inner);
            Object span = how.equals("#") ? new TtsSpan.CardinalBuilder(inner).build()
                    : new LocaleSpan(Locale.forLanguageTag(how));
            out.setSpan(span, start, out.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            at = close + 1;
        }
        out.append(text, at, text.length());
        return out;
    }

    /** Writes [text] to [f] as speech, and says how that went: "ok", "error -4", "timeout". */
    private String say(TextToSpeech t, String text, File f) throws InterruptedException {
        f.delete();
        final CountDownLatch done = new CountDownLatch(1);
        final String[] how = {"timeout"};
        t.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override public void onStart(String id) {}
            @Override public void onDone(String id) { how[0] = "ok"; done.countDown(); }
            @Override public void onError(String id) { how[0] = "error"; done.countDown(); }
            @Override public void onError(String id, int code) { how[0] = "error " + code; done.countDown(); }
        });
        if (t.synthesizeToFile(marked(text), new Bundle(), f, "u") != TextToSpeech.SUCCESS) return "refused";
        done.await(60, TimeUnit.SECONDS);
        return how[0];
    }

    @Override
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        File f = new File(getContext().getCacheDir(), uri.getLastPathSegment());
        return ParcelFileDescriptor.open(f, mode.contains("w")
                ? ParcelFileDescriptor.MODE_WRITE_ONLY | ParcelFileDescriptor.MODE_CREATE
                        | ParcelFileDescriptor.MODE_TRUNCATE
                : ParcelFileDescriptor.MODE_READ_ONLY);
    }

    @Override public boolean onCreate() { return true; }
    @Override public Cursor query(Uri u, String[] p, String s, String[] a, String o) { return null; }
    @Override public String getType(Uri u) { return "audio/wav"; }
    @Override public Uri insert(Uri u, ContentValues v) { return null; }
    @Override public int delete(Uri u, String s, String[] a) { return 0; }
    @Override public int update(Uri u, ContentValues v, String s, String[] a) { return 0; }
}
