package org.scottishtecharmy.soundscape.audio

import android.content.Context
import android.content.SharedPreferences
import android.media.AudioFormat
import android.os.Build
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.os.SystemClock
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import androidx.preference.PreferenceManager
import org.scottishtecharmy.soundscape.MainActivity
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.utils.AnalyticsProvider
import org.scottishtecharmy.soundscape.utils.getCurrentLocale
import java.io.IOException
import java.util.Collections
import java.util.Locale
import java.util.concurrent.Executors

class TtsEngine(
    val audioEngine: NativeAudioEngine,
    val engineLabelAndName: String?
) :
    TextToSpeech.OnInitListener {

    private var ttsSockets =
        Collections.synchronizedMap(HashMap<String, Array<ParcelFileDescriptor>>())
    private var currentUtteranceId: String? = null
    private var textToSpeechInitialized: Boolean = false
    private var utteranceIncrementingCount: Int = 0

    private lateinit var textToSpeech: TextToSpeech
    private var textToSpeechVoiceType = MainActivity.VOICE_TYPE_DEFAULT
    private var textToSpeechRate = 0.1f

    private var sharedPreferences: SharedPreferences? = null
    private var context: Context? = null

    // stop(), synthesizeToFile() and shutdown() are blocking binder calls into the system TTS
    // service, and TextToSpeech serializes them behind one internal lock. When the service wedges
    // - seen in the field with stop() never returning - every caller piles up behind that lock, and
    // callers on the main thread (onboarding buttons, Service.onDestroy) ANR. So those calls are
    // only ever made here, on one thread, in the order they were requested.
    private val binderExecutor = Executors.newSingleThreadExecutor { runnable ->
        Thread(runnable, "TtsBinder")
    }
    private val binderQueueLock = Any()
    // True while the last call queued on binderExecutor is a stop(), so that callouts repeatedly
    // clearing the queue while the service is wedged don't pile up redundant stops behind it
    private var lastQueuedIsStop = false
    private val speechRequester = SpeechRequester(SystemClock::elapsedRealtime, Thread::sleep)

    fun getCurrentLabelAndName(): String? {
        return engineLabelAndName
    }

    fun getCurrentVoice(): String {
        return textToSpeechVoiceType
    }

    // For the Contact Support report: the last language asked for and what the engine said
    @Volatile private var speechLanguage = "not set"
    @Volatile private var initFailedStatus: Int? = null

    /**
     * What this engine is actually using, as rows for the Contact Support report. Read from the
     * state kept as it is set rather than by asking the TTS service, which can block.
     */
    fun describe(): List<Pair<String, String>> = listOf(
        "TTS engine" to (engineLabelAndName?.takeIf { it.isNotEmpty() } ?: "system default"),
        "TTS state" to when {
            textToSpeechInitialized -> "initialised"
            initFailedStatus != null -> "failed to initialise (status $initFailedStatus)"
            else -> "not initialised yet"
        },
        "TTS language" to speechLanguage,
        "TTS voice" to textToSpeechVoiceType,
        "Speech rate" to textToSpeechRate.toString(),
    )

    fun getCurrentRate(): Float {
        return textToSpeechRate
    }

    fun destroy() {
        logger.d { "Destroy $engineLabelAndName TTS engine" }

        stop()
        textToSpeech.setOnUtteranceProgressListener(null)
        val tts = textToSpeech
        synchronized(binderQueueLock) {
            if (!binderExecutor.isShutdown) {
                binderExecutor.execute { tts.shutdown() }
                binderExecutor.shutdown()
            }
        }
    }

    fun initialize(context: Context) {
        this.context = context
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context)

        audioEngine.ttsRunningStateChanged(false)

        logger.d { "Open TTS engine: $engineLabelAndName" }
        textToSpeech = if (engineLabelAndName.isNullOrEmpty())
            TextToSpeech(context, this)
        else {
            val analytics = AnalyticsProvider.getInstance()
            val params = mapOf(
                "engine" to engineLabelAndName,
                "voice" to textToSpeechVoiceType
            )
            analytics.logEvent("TTSEngine", params)
            // And set a custom key so that any crashes we get we know which TTS engine is in use
            analytics.crashSetCustomKey("TTSEngine", "$engineLabelAndName - $textToSpeechVoiceType")
            TextToSpeech(context, this, engineLabelAndName.substringAfter(":::"))
        }
        logger.d { "initialize returning" }
    }

    fun checkTextToSpeechInitialization(block: Boolean): Boolean {
        var timeout = 2000
        while (!textToSpeechInitialized) {
            if (!block || (timeout <= 0))
                return false
            Thread.sleep(100)
            timeout -= 100
            logger.d { "$timeout" }
        }

        return true
    }

    private fun clearOutUtteranceSockets(utteranceId: String) {
        synchronized(ttsSockets) {
            val sockets = ttsSockets[utteranceId]
            if (sockets != null) {
                logger.d { "Closing socket pair $utteranceId" }
                sockets[0].closeWithError("Finished")
                sockets[1].close()
            } else {
                logger.d { "No socket pair $utteranceId" }
            }
            ttsSockets.remove(utteranceId)
        }
    }

    fun updateSpeech(sharedPreferences: SharedPreferences): Boolean {

        var change = false

        // Check for change in voice type preference
        val voiceType = sharedPreferences.getString(
            MainActivity.VOICE_TYPE_KEY,
            MainActivity.VOICE_TYPE_DEFAULT
        ) ?: MainActivity.VOICE_TYPE_DEFAULT
        if (applyVoice(voiceType)) change = true
        // Check for change in rate preference
        val rate = sharedPreferences.getFloat(
            MainActivity.SPEECH_RATE_KEY,
            MainActivity.SPEECH_RATE_DEFAULT
        )
        if (rate != textToSpeechRate) {
            textToSpeech.setSpeechRate(rate)
            logger.d { "Speech rate changed from $textToSpeechRate to $rate on $this" }
            textToSpeechRate = rate
            change = change.or(true)
        }
        return change
    }

    /**
     * Puts the engine on the voice called [voiceName], or for [MainActivity.VOICE_TYPE_DEFAULT]
     * (Auto in the voice picker) on the engine's default voice for the app's language. Returns
     * whether the voice changed. A voice that's no longer installed leaves the current one alone.
     *
     * Used both for the stored preference and for previews in the picker, which leave the engine
     * on a voice that isn't the stored one until updateSpeech puts it back.
     */
    fun applyVoice(voiceName: String): Boolean {
        if (voiceName == textToSpeechVoiceType) return false
        if (voiceName == MainActivity.VOICE_TYPE_DEFAULT) {
            // setLanguage() also moves the engine onto its default voice for the language, which
            // is what Auto means - and why it follows the app into a new language, as onInit sets
            // the language afresh each time the engine starts.
            setSpeechLanguage(getCurrentLocale().toLanguageTag())
        } else {
            // textToSpeech.voices is a platform getter (getVoices()) that is re-invoked on every
            // access and can return null, so capture it once rather than checking and iterating
            // separately (which crashed when the second read returned null).
            val voice = textToSpeech.voices?.firstOrNull { it?.name == voiceName } ?: return false
            textToSpeech.voice = voice
        }
        logger.d { "Voice changed from $textToSpeechVoiceType to $voiceName on $this" }
        textToSpeechVoiceType = voiceName
        return true
    }

    fun setSpeechLanguage(language: String): Boolean {
        logger.d { "setSpeechLanguage to \"$language\"" }
        val result = textToSpeech.setLanguage(Locale.forLanguageTag(language))
        speechLanguage = "$language: " + when (result) {
            TextToSpeech.LANG_AVAILABLE -> "available"
            TextToSpeech.LANG_COUNTRY_AVAILABLE -> "available (country)"
            TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE -> "available (country and variant)"
            TextToSpeech.LANG_MISSING_DATA -> "missing data"
            TextToSpeech.LANG_NOT_SUPPORTED -> "not supported"
            else -> "result $result"
        }
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            logger.e { "The Language not supported!" }
            return false
        }
        return true
    }

    private fun searchForFallbackEngine(languageCode: String) {
        val ctx = context ?: return
        val defaultEngine = textToSpeech.defaultEngine
        val engines = textToSpeech.engines.filter { it.name != defaultEngine }

        if (engines.isEmpty()) {
            logger.w { "No alternative TTS engines available for fallback" }
            return
        }

        logger.d {
            "Default engine '$defaultEngine' doesn't support '$languageCode', searching ${engines.size} alternative engine(s)"
        }
        tryNextEngine(ctx, languageCode, engines, 0)
    }

    private fun tryNextEngine(
        context: Context,
        languageCode: String,
        engines: List<TextToSpeech.EngineInfo>,
        index: Int
    ) {
        if (index >= engines.size) {
            logger.w { "No installed TTS engine supports language '$languageCode'" }
            return
        }

        val engineInfo = engines[index]
        logger.d { "Trying engine '${engineInfo.label}' (${engineInfo.name}) for '$languageCode'" }

        @Suppress("DEPRECATION")
        val locale = Locale(languageCode)
        var tempTts: TextToSpeech? = null
        tempTts = TextToSpeech(context, { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = try {
                    tempTts?.isLanguageAvailable(locale) ?: TextToSpeech.LANG_NOT_SUPPORTED
                } catch (_: Exception) {
                    TextToSpeech.LANG_NOT_SUPPORTED
                }

                if (result >= TextToSpeech.LANG_AVAILABLE) {
                    val labelAndName = "${engineInfo.label}:::${engineInfo.name}"
                    logger.d { "Fallback engine found: $labelAndName supports '$languageCode'" }
                    tempTts?.shutdown()
                    sharedPreferences?.edit()?.apply {
                        putString(MainActivity.SPEECH_ENGINE_KEY, labelAndName)
                        apply()
                    }
                } else {
                    logger.d {
                        "Engine '${engineInfo.label}' does not support '$languageCode', trying next"
                    }
                    tempTts?.shutdown()
                    tryNextEngine(context, languageCode, engines, index + 1)
                }
            } else {
                logger.d { "Engine '${engineInfo.label}' failed to initialize, trying next" }
                tempTts?.shutdown()
                tryNextEngine(context, languageCode, engines, index + 1)
            }
        }, engineInfo.name)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {

            logger.d { "Android version " + Build.VERSION.SDK_INT }

            // Get the current locale and initialize the text to speech engine with it
            val languageCode = getCurrentLocale().toLanguageTag()
            val languageSupported = setSpeechLanguage(languageCode)

            // If the language isn't supported, and we're using the default engine,
            // search for an alternative engine that supports this language
            if (!languageSupported && engineLabelAndName.isNullOrEmpty()) {
                searchForFallbackEngine(languageCode)
            }

            sharedPreferences?.let {
                updateSpeech(it)
            }
            textToSpeech.setOnUtteranceProgressListener(object : UtteranceProgressListener() {

                override fun onDone(utteranceId: String) {
                    // Never called: the service finishes by going back to write a header at the
                    // start of the file, which fails on a socket. See FileSynthesisCallback.done().
                    logger.e { "OnDone $utteranceId" }
                }

                @Deprecated(
                    message = "Deprecated function, but needs overridden until it actually goes.",
                    replaceWith = ReplaceWith("")
                )
                override fun onError(utteranceId: String) {
                    logger.e { "OnError deprecated $utteranceId" }
                    clearOutUtteranceSockets(utteranceId)
                }

                override fun onStart(utteranceId: String) {
                    logger.d { "OnStart $utteranceId" }
                    currentUtteranceId?.let {
                        clearOutUtteranceSockets(it)
                    }
                    currentUtteranceId = utteranceId
                }

                override fun onError(utteranceId: String?, errorCode: Int) {
                    // This path is triggered when shutting down the AudioEngine with multiple
                    // speech queued.
                    logger.d { "OnError $utteranceId" }
                    utteranceId?.let {
                        clearOutUtteranceSockets(it)
                    }
                }

                override fun onBeginSynthesis(
                    utteranceId: String?,
                    sampleRateInHz: Int,
                    audioFormat: Int,
                    channelCount: Int
                ) {
                    logger.d {
                        "OnBeginSynthesis $utteranceId: $sampleRateInHz, $audioFormat, $channelCount"
                    }

                    utteranceId?.let { id ->
                        val format = when (audioFormat) {
                            AudioFormat.ENCODING_PCM_8BIT -> 0
                            AudioFormat.ENCODING_PCM_16BIT -> 1
                            AudioFormat.ENCODING_PCM_FLOAT -> 2
                            else -> 1
                        }

                        logger.d { "Configure TTS audio for $utteranceId" }
                        audioEngine.textToSpeechAudioConfigCallback(
                            id,
                            sampleRateInHz,
                            format,
                            channelCount
                        )
                    }
                }
            })
            // Tell the flow listeners that the TextToSpeech is ready
            logger.d { "textToSpeechInitialized" }
            textToSpeechInitialized = true
            audioEngine.ttsRunningStateChanged(true)
        } else {
            initFailedStatus = status
            logger.w {
                "onInit failed with status $status, $engineLabelAndName, $textToSpeechVoiceType"
            }
            val params = mapOf(
                "onInit status" to status,
                "engine" to engineLabelAndName,
                "voice" to textToSpeechVoiceType
            )
            AnalyticsProvider.getInstance().logEvent("TTSonInit_error", params)
        }
    }

    fun getAvailableEngines(): List<TextToSpeech.EngineInfo> {
        try {
            if (textToSpeechInitialized)
                return textToSpeech.engines
        } catch (e: Exception) {
            AnalyticsProvider.getInstance().logEvent("getAvailableEngines_error", null)
            logger.e { "getAvailableEngines: $e" }
        }
        return emptyList()
    }

    fun getAvailableSpeechLanguages(): Set<Locale> {
        try {
            if (textToSpeechInitialized)
                // getAvailableLanguages() is a platform getter that can return null, so fall back
                // to an empty set rather than returning null from a non-null-typed function.
                return textToSpeech.availableLanguages ?: emptySet()
        } catch (e: Exception) {
            AnalyticsProvider.getInstance().logEvent("getAvailableSpeechLanguages_error", null)
            logger.e { "getAvailableSpeechVoices: $e" }
        }
        return emptySet()
    }

    fun getAvailableSpeechVoices(): Set<Voice> {
        try {
            if (textToSpeechInitialized)
                // getVoices() is a platform getter that can return null, so fall back to an
                // empty set rather than returning null from a non-null-typed function.
                return textToSpeech.voices ?: emptySet()
        } catch (e: Exception) {
            AnalyticsProvider.getInstance().logEvent("getAvailableSpeechVoices_error", null)
            logger.e { "getAvailableSpeechVoices: $e" }
        }
        return emptySet()
    }

    fun stop() {
        synchronized(binderQueueLock) {
            if (!lastQueuedIsStop && !binderExecutor.isShutdown) {
                lastQueuedIsStop = true
                binderExecutor.execute { textToSpeech.stop() }
            }
        }
        currentUtteranceId = null

        // Close all of the previously queued sockets to terminate their playback. This is done
        // here rather than on binderExecutor so that it only hits the utterances queued so far,
        // and so that their playback ends now even if the queued stop() is held up.
        synchronized(ttsSockets) {
            for (ttsSocketPair in ttsSockets) {
                logger.d { "Close socket pair for " + ttsSocketPair.value[1].fd.toString() }
                ttsSocketPair.value[0].closeWithError("Finished")
                ttsSocketPair.value[1].close()
            }
            ttsSockets.clear()
        }
    }

    fun createTextToSpeech(
        engineHandle: Long,
        text: String,
        type: AudioType,
        latitude: Double,
        longitude: Double,
        heading: Double
    ): Long {
        val ttsSocketPair = ParcelFileDescriptor.createReliableSocketPair()
        val ttsSocket = ttsSocketPair[0]

        val params = Bundle()
        // We use the file descriptor as part of the utterance id as that's easy to track
        // in the C++ code. However, because file descriptors get reused we qualify the
        // utteranceId with an incrementing count.
        utteranceIncrementingCount += 1
        val utteranceId = ttsSocketPair[1].fd.toString() + "/" + utteranceIncrementingCount
        params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
        ttsSockets[utteranceId] = ttsSocketPair
        val ttsHandle = audioEngine.createNativeTextToSpeech(
            engineHandle,
            type.type,
            latitude,
            longitude,
            heading,
            ttsSocketPair[1].fd,
            utteranceId
        )
        val queued = synchronized(binderQueueLock) {
            if (binderExecutor.isShutdown) {
                false
            } else {
                lastQueuedIsStop = false
                binderExecutor.execute {
                    requestSpeech(text, params, utteranceId, ttsSocket)
                }
                true
            }
        }
        // The engine is being destroyed, so nothing will ever write to the socket. Closing it ends
        // the native source's wait for audio, as it does in stop().
        if (!queued) clearOutUtteranceSockets(utteranceId)
        return ttsHandle
    }

    /** Has the TTS service speak into [ttsSocket]. Only called on [binderExecutor]. */
    private fun requestSpeech(
        text: String,
        params: Bundle,
        utteranceId: String,
        ttsSocket: ParcelFileDescriptor
    ) {
        var attempts = 0
        val result = speechRequester.request {
            // Skip it if a stop() has already closed its socket while it was queued. The service is
            // handed a duplicate, because a stop() can still close the socket at any point from
            // here on and passing a closed one to the service throws.
            val socket = synchronized(ttsSockets) {
                try {
                    if (ttsSockets.containsKey(utteranceId)) ttsSocket.dup() else null
                } catch (e: IOException) {
                    logger.e { "Couldn't duplicate socket for $utteranceId: $e" }
                    null
                }
            }
            attempts++
            socket?.use {
                textToSpeech.synthesizeToFile(text, params, it, utteranceId) ==
                    TextToSpeech.SUCCESS
            }
        }
        if (result == SpeechRequester.Result.REFUSED) {
            logger.w { "Speech dropped: the TTS service refused $utteranceId ($attempts attempts)" }
            // The audio engine is still waiting for this to begin. With its socket closed, saying
            // that it has makes it end straight away, and the audio queued after it can play.
            clearOutUtteranceSockets(utteranceId)
            audioEngine.textToSpeechAudioConfigCallback(utteranceId, 24000, 1, 1)
            return
        }
        if (result == SpeechRequester.Result.ACCEPTED && attempts > 1) {
            logger.w { "The TTS service accepted $utteranceId after $attempts attempts" }
        }
        // The service has its own copy now, and closes that at the end of the speech. Close ours,
        // so that the native source sees the socket close and knows that it has all of the speech,
        // rather than having to guess from a pause.
        synchronized(ttsSockets) { ttsSocket.close() }
    }

    companion object {
        private const val TAG = "TTS"
        private val logger = AppLog.tag(TAG)
    }
}
