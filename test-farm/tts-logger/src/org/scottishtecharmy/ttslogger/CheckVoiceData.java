package org.scottishtecharmy.ttslogger;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import java.util.ArrayList;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TreeSet;

/**
 * Answers Android's "is your voice data installed?" with yes, for every locale. The
 * engine that really speaks is asked about each language when it's used.
 */
public class CheckVoiceData extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        TreeSet<String> voices = new TreeSet<>();
        for (Locale locale : Locale.getAvailableLocales()) {
            try {
                String language = locale.getISO3Language();
                String country = locale.getISO3Country();
                if (!language.isEmpty()) {
                    voices.add(country.isEmpty() ? language : language + "-" + country);
                }
            } catch (MissingResourceException noThreeLetterCode) {
                // can't be named in this list
            }
        }
        Intent result = new Intent();
        result.putStringArrayListExtra(
                TextToSpeech.Engine.EXTRA_AVAILABLE_VOICES, new ArrayList<>(voices));
        result.putStringArrayListExtra(
                TextToSpeech.Engine.EXTRA_UNAVAILABLE_VOICES, new ArrayList<>());
        setResult(TextToSpeech.Engine.CHECK_VOICE_DATA_PASS, result);
        finish();
    }
}
