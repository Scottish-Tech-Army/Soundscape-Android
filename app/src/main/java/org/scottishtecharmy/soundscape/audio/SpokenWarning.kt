package org.scottishtecharmy.soundscape.audio

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.provider.Settings
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.preference.PreferenceManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.scottishtecharmy.soundscape.MainActivity
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.utils.getCurrentLocale
import java.util.concurrent.atomic.AtomicBoolean

private val logger = AppLog.tag("SpokenWarning")

private const val UTTERANCE_ID = "warning"

/** The speech engine chosen in Soundscape's settings, as a package name, or null for the phone's. */
private fun chosenEngine(context: Context): String? =
    PreferenceManager.getDefaultSharedPreferences(context)
        .getString(MainActivity.SPEECH_ENGINE_KEY, MainActivity.SPEECH_ENGINE_DEFAULT)
        ?.substringAfter(":::", "")
        ?.takeIf { it.isNotEmpty() }

/**
 * The engine Android speaks with when the phone's owner has never chosen one, which leaves the
 * setting empty: a system one if there is one, then by priority, as TextToSpeech itself picks.
 */
private fun highestRankedEngine(context: Context): String? =
    context.packageManager
        .queryIntentServices(Intent(TextToSpeech.Engine.INTENT_ACTION_TTS_SERVICE), 0)
        .maxWithOrNull(
            compareBy(
                { it.serviceInfo.applicationInfo.flags and ApplicationInfo.FLAG_SYSTEM != 0 },
                { it.priority },
            )
        )
        ?.serviceInfo?.packageName

/** What the user would call the speech engine that Soundscape speaks with, or null if there is none. */
fun speechEngineName(context: Context): String? {
    val engine = chosenEngine(context)
        ?: Settings.Secure.getString(context.contentResolver, Settings.Secure.TTS_DEFAULT_SYNTH)
        ?: highestRankedEngine(context)
        ?: return null
    return runCatching {
        val packageManager = context.packageManager
        packageManager.getApplicationLabel(packageManager.getApplicationInfo(engine, 0)).toString()
    }.getOrDefault(engine)
}

/**
 * Speaks [text] with a speech engine of its own, started for this and shut down afterwards.
 *
 * SoundscapeService does all the other speaking, but it doesn't run without location permission,
 * and that is what the user has to be told about.
 */
fun speakWarning(context: Context, text: String) {
    val appContext = context.applicationContext
    val attributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_ASSISTANCE_NAVIGATION_GUIDANCE)
        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
        .build()
    val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    val focus = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
        .setAudioAttributes(attributes)
        .build()
    if (audioManager.requestAudioFocus(focus) != AudioManager.AUDIOFOCUS_REQUEST_GRANTED) {
        logger.w { "Not speaking the warning: no audio focus" }
        return
    }

    var tts: TextToSpeech? = null
    val finished = AtomicBoolean(false)
    fun finish() {
        if (finished.getAndSet(true)) return
        audioManager.abandonAudioFocusRequest(focus)
        tts?.shutdown()
    }

    fun start(engine: TextToSpeech) {
        val preferences = PreferenceManager.getDefaultSharedPreferences(appContext)
        engine.setAudioAttributes(attributes)
        engine.language = getCurrentLocale()
        val voiceName =
            preferences.getString(MainActivity.VOICE_TYPE_KEY, MainActivity.VOICE_TYPE_DEFAULT)
        engine.voices?.firstOrNull { it?.name == voiceName }?.let { engine.voice = it }
        engine.setSpeechRate(
            preferences.getFloat(MainActivity.SPEECH_RATE_KEY, MainActivity.SPEECH_RATE_DEFAULT)
        )
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {}
            override fun onDone(utteranceId: String?) = finish()
            override fun onStop(utteranceId: String?, interrupted: Boolean) = finish()

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) = finish()
        })
        if (engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, UTTERANCE_ID) != TextToSpeech.SUCCESS) {
            logger.e { "The speech engine refused the warning" }
            finish()
        }
    }

    tts = TextToSpeech(
        appContext,
        { status ->
            // Off the main thread, as each call to the engine can block. Launched rather than run
            // here because this can be called before the constructor has returned.
            CoroutineScope(Dispatchers.Main).launch {
                val engine = tts
                if (status == TextToSpeech.SUCCESS && engine != null) {
                    launch(Dispatchers.IO) { start(engine) }
                } else {
                    logger.e { "The speech engine didn't start, status $status" }
                    finish()
                }
            }
        },
        chosenEngine(appContext),
    )
}
