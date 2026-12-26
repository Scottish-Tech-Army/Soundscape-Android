package org.scottishtecharmy.soundscape.audio

import android.content.Context
import android.content.SharedPreferences
import android.content.res.Configuration
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import androidx.core.content.edit
import androidx.preference.PreferenceManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.scottishtecharmy.soundscape.MainActivity.Companion.BEACON_TYPE_DEFAULT
import org.scottishtecharmy.soundscape.MainActivity.Companion.BEACON_TYPE_KEY
import org.scottishtecharmy.soundscape.MainActivity.Companion.SPEECH_ENGINE_DEFAULT
import org.scottishtecharmy.soundscape.MainActivity.Companion.SPEECH_ENGINE_KEY
import org.scottishtecharmy.soundscape.MainActivity.Companion.SPEECH_RATE_DEFAULT
import org.scottishtecharmy.soundscape.MainActivity.Companion.SPEECH_RATE_KEY
import org.scottishtecharmy.soundscape.MainActivity.Companion.VOICE_TYPE_DEFAULT
import org.scottishtecharmy.soundscape.MainActivity.Companion.VOICE_TYPE_KEY
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.first_launch_callouts_example_3
import org.scottishtecharmy.soundscape.services.SoundscapeService
import org.scottishtecharmy.soundscape.utils.AnalyticsProvider
import org.scottishtecharmy.soundscape.utils.getCurrentLocale
import java.util.Locale

class NativeAudioEngine(val service: SoundscapeService? = null) : AudioEngine {

    @Volatile private var engineHandle: Long = 0
    private val engineMutex = Any()
    private var beaconType = BEACON_TYPE_DEFAULT

    lateinit var ttsEngine: TtsEngine

    private external fun create(assetManager: android.content.res.AssetManager): Long
    private external fun destroy(engineHandle: Long)
    private external fun createNativeBeacon(
        engineHandle: Long,
        audioType: Int,
        headingOnly: Boolean,
        latitude: Double,
        longitude: Double,
        heading: Double
    ): Long

    private external fun destroyNativeBeacon(beaconHandle: Long)
    private external fun toggleNativeBeaconMute(engineHandle: Long): Boolean
    private external fun setNativeBeaconMute(engineHandle: Long, muted: Boolean)
    external fun createNativeTextToSpeech(
        engineHandle: Long,
        mode: Int,
        latitude: Double,
        longitude: Double,
        heading: Double,
        ttsSocket: Int,
        utteranceId: String
    ): Long

    private external fun audioConfigTextToSpeech(
        engineHandle: Long,
        utteranceId: String,
        sampleRate: Int,
        format: Int,
        channelCount: Int
    )

    private external fun createNativeEarcon(
        engineHandle: Long,
        asset: String,
        mode: Int,
        latitude: Double,
        longitude: Double,
        heading: Double
    ): Long

    private external fun clearNativeTextToSpeechQueue(engineHandle: Long)
    private external fun getQueueDepth(engineHandle: Long): Long
    private external fun describeAudioStream(engineHandle: Long): String
    private external fun isHandleActive(engineHandle: Long, handle: Long): Boolean
    private external fun updateGeometry(
        engineHandle: Long,
        latitude: Double,
        longitude: Double,
        heading: Double,
        focusGained: Boolean,
        duckingAllowed: Boolean,
        proximityNear: Double
    )

    private external fun setBeaconType(engineHandle: Long, beaconType: String)
    private external fun getListOfBeacons(): Array<String>
    private external fun setHrtfEnabled(engineHandle: Long, enabled: Boolean)
    private external fun setSuppressRestart(engineHandle: Long, suppress: Boolean)
    // Debug builds only (SOUNDSCAPE_TEST_HOOKS): see simulateDisconnectForTest.
    private external fun simulateDisconnect(engineHandle: Long, delayMicros: Int)

    private var _ttsRunningStateChange = MutableStateFlow(false)
    val ttsRunningStateChange = _ttsRunningStateChange.asStateFlow()

    fun ttsRunningStateChanged(value: Boolean) {
        _ttsRunningStateChange.value = value
    }

    private val engineCoroutineScope = CoroutineScope(Dispatchers.Default)
    private var geometryUpdateJob: Job? = null // Job to manage the periodic update task
    private var isActive = true

    init {
        if (service == null) {
            geometryUpdateJob = engineCoroutineScope.launch {
                while (isActive) { // Loop while the coroutine is active
                    updateGeometry(
                        0.0, 0.0, 0.0,
                        focusGained = true,
                        duckingAllowed = true,
                        proximityNear = 15.0
                    )
                    delay(100L) // Wait for 100 milliseconds
                }
            }
        }
    }

    fun destroy() {
        isActive = false
        geometryUpdateJob?.cancel()

        engineCoroutineScope.cancel()
        sharedPreferences?.unregisterOnSharedPreferenceChangeListener(sharedPreferencesListener)
        synchronized(engineMutex)
        {
            if (engineHandle == 0L) {
                return
            }
            audioOutputLogger?.stop()
            audioOutputLogger = null
            clearBeaconEventsListener(engineHandle)
            destroy(engineHandle)
            engineHandle = 0

            logger.d { "Destroy TTS engine from NativeAudioEngine destroy" }
            ttsEngine.destroy()
        }
    }

    private var sharedPreferences: SharedPreferences? = null
    private var audioOutputLogger: AudioOutputLogger? = null
    private lateinit var sharedPreferencesListener: SharedPreferences.OnSharedPreferenceChangeListener

    fun initialize(context: Context) {
        val configLocale = getCurrentLocale()
        val configuration = Configuration(context.resources.configuration)
        configuration.setLocale(configLocale)
        val localizedContext = context.createConfigurationContext(configuration)

        // Listen for changes to shared preference settings so that we can update the audio engine
        // configuration.
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context)
        sharedPreferencesListener =
            SharedPreferences.OnSharedPreferenceChangeListener { preferences, key ->
                if (sharedPreferences == preferences) {
                    var update = false
                    if (key == SPEECH_ENGINE_KEY) {
                        // Replace the current TTS engine
                        val engineLabelAndName = preferences?.getString(
                            SPEECH_ENGINE_KEY,
                            SPEECH_ENGINE_DEFAULT
                        )

                        if (ttsEngine.getCurrentLabelAndName() != engineLabelAndName) {
                            logger.d {
                                "Destroy TTS engine due to SPEECH_ENGINE_KEY change: $engineLabelAndName vs. ${ttsEngine.getCurrentLabelAndName()}"
                            }
                            ttsEngine.destroy()

                            // Reset the current chosen voice as we've switched engine
                            preferences.edit(true) {
                                putString(
                                    VOICE_TYPE_KEY,
                                    VOICE_TYPE_DEFAULT
                                )
                            }
                            logger.d { "Create new TtsEngine for $engineLabelAndName" }
                            ttsEngine = TtsEngine(this, engineLabelAndName)
                            logger.d { "Initialize ttsEngine" }
                            ttsEngine.initialize(context)
                            update = true
                        }
                    }
                    if (key == VOICE_TYPE_KEY) {
                        update = (preferences.getString(VOICE_TYPE_KEY, VOICE_TYPE_DEFAULT)
                                != ttsEngine.getCurrentVoice())
                        if (update)
                            logger.d { "VOICE_TYPE_KEY change" }
                    }
                    if (!update && (key == SPEECH_RATE_KEY)) {
                        update = (preferences.getFloat(SPEECH_RATE_KEY, SPEECH_RATE_DEFAULT)
                                != ttsEngine.getCurrentRate())
                        if (update)
                            logger.d { "SPEECH_RATE_KEY change" }
                    }
                    if (update) {
                        if (ttsEngine.checkTextToSpeechInitialization(false)) {
                            if (ttsEngine.updateSpeech(preferences)) {
                                if (service?.requestAudioFocus() == true) {
                                    // If the voice type preference changes play some test speech
                                    clearTextToSpeechQueue()
                                    val testString =
                                        kotlinx.coroutines.runBlocking { getString(Res.string.first_launch_callouts_example_3) }
                                    createTextToSpeech(testString, AudioType.STANDARD)
                                }
                            }
                        }
                    }
                    if (key == BEACON_TYPE_KEY) {
                        updateBeaconType(preferences)
                    }
                }
            }
        sharedPreferences?.registerOnSharedPreferenceChangeListener(sharedPreferencesListener)

        synchronized(engineMutex) {
            if (engineHandle != 0L) {
                return
            }
            engineHandle = this.create(context.assets)
            audioOutputLogger = AudioOutputLogger(context.applicationContext).also { it.start() }
            logger.d { "Create TTS engine from NativeAudioEngine initialize" }
            ttsEngine = TtsEngine(
                this,
                sharedPreferences?.getString(
                    SPEECH_ENGINE_KEY,
                    SPEECH_ENGINE_DEFAULT
                )
            )
            logger.d { "Call initialize on ttsEngine" }
            ttsEngine.initialize(context)

            sharedPreferences?.let {
                updateBeaconType(it)
            }
            if (engineHandle != 0L) {
                setBeaconEventsListener(engineHandle) // Setup the listener
            } else {
                logger.e { "Failed to create native audio engine instance." }
            }
        }
    }

    /**
     * Speaks a sample in [voiceName] for the voice picker, leaving the engine on it. Either the
     * picker then stores that voice, which the preference listener finds already in place, or it
     * cancels and [restoreSpeechVoice] puts the stored one back.
     */
    fun previewSpeechVoice(voiceName: String) {
        if (!ttsEngine.checkTextToSpeechInitialization(false)) return
        ttsEngine.applyVoice(voiceName)
        if (service?.requestAudioFocus() == true) {
            clearTextToSpeechQueue()
            val testString =
                kotlinx.coroutines.runBlocking { getString(Res.string.first_launch_callouts_example_3) }
            createTextToSpeech(testString, AudioType.STANDARD)
        }
    }

    /** Puts the engine back on the stored voice, after previews the user didn't confirm. */
    fun restoreSpeechVoice() {
        val preferences = sharedPreferences ?: return
        if (!ttsEngine.checkTextToSpeechInitialization(false)) return
        clearTextToSpeechQueue()
        ttsEngine.updateSpeech(preferences)
    }

    fun textToSpeechAudioConfigCallback(
        id: String,
        sampleRateInHz: Int,
        format: Int,
        channelCount: Int
    ) {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {
                audioConfigTextToSpeech(engineHandle, id, sampleRateInHz, format, channelCount)
            }
        }
    }

    override fun createBeacon(location: LngLatAlt, headingOnly: Boolean): Long {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {
                logger.d { "Call createNativeBeacon" }
                return createNativeBeacon(
                    engineHandle,
                    AudioType.LOCALIZED.type,
                    headingOnly,
                    location.latitude,
                    location.longitude,
                    0.0
                )
            }

            return 0
        }
    }

    override fun destroyBeacon(beaconHandle: Long) {
        synchronized(engineMutex) {
            if (beaconHandle != 0L) {
                logger.d { "Call destroyNativeBeacon" }
                destroyNativeBeacon(beaconHandle)
            }
        }
    }

    override fun toggleBeaconMute(): Boolean {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {
                return toggleNativeBeaconMute(engineHandle)
            }
        }
        return false
    }

    override fun setBeaconMute(muted: Boolean) {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {
                setNativeBeaconMute(engineHandle, muted)
            }
        }
    }

    override fun createTextToSpeech(
        text: String,
        type: AudioType,
        latitude: Double,
        longitude: Double,
        heading: Double
    ): Long {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {

                if (!ttsEngine.checkTextToSpeechInitialization(true))
                    return 0

                return ttsEngine.createTextToSpeech(
                    engineHandle,
                    text,
                    type,
                    latitude,
                    longitude,
                    heading
                )
            }

            return 0
        }
    }

    override fun createEarcon(
        asset: String,
        type: AudioType,
        latitude: Double,
        longitude: Double,
        heading: Double
    ): Long {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {

                logger.d { "Call createNativeEarcon: $asset" }
                return createNativeEarcon(
                    engineHandle,
                    asset,
                    type.type,
                    latitude,
                    longitude,
                    heading
                )
            }

            return 0
        }
    }

    override fun clearTextToSpeechQueue() {
        if(engineHandle == 0L)
            return

        // Don't wait for initialization: this is called from the main thread, and until the TTS
        // engine is initialized it can't have any speech of its own to stop.
        if (ttsEngine.checkTextToSpeechInitialization(false)) {
            // Queues the stop for TtsEngine's binder thread, so it doesn't block whatever thread
            // we're called on even when the system TTS service is wedged.
            ttsEngine.stop()
        }

        // Clear the queue in the engine. This is a native call that does need the engine mutex.
        synchronized(engineMutex) {
            if (engineHandle != 0L)
                clearNativeTextToSpeechQueue(engineHandle)
        }
    }

    /** Rows for the Contact Support report: the output stream and the TTS engine in use. */
    fun describeForSupport(): List<Pair<String, String>> {
        val stream = synchronized(engineMutex) {
            if (engineHandle != 0L) describeAudioStream(engineHandle) else "no audio engine"
        }
        val tts = if (::ttsEngine.isInitialized) ttsEngine.describe()
                  else listOf("TTS engine" to "not created")
        return listOf("Audio stream" to stream) + tts
    }

    override fun getQueueDepth(): Long {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {
                return getQueueDepth(engineHandle)
            }
        }
        return 0
    }

    override fun isHandleActive(handle: Long): Boolean {
        synchronized(engineMutex) {
            if (engineHandle != 0L) {
                return isHandleActive(engineHandle, handle)
            }
        }
        return false
    }

    fun getAvailableSpeechEngines(): List<TextToSpeech.EngineInfo> {
        return ttsEngine.getAvailableEngines()
    }

    fun getAvailableSpeechLanguages(): Set<Locale> {
        return ttsEngine.getAvailableSpeechLanguages()
    }

    fun getAvailableSpeechVoices(): Set<Voice> {
        return ttsEngine.getAvailableSpeechVoices()
    }

    override fun setSpeechLanguage(language: String): Boolean {
        return ttsEngine.setSpeechLanguage(language)
    }

    fun updateBeaconType(sharedPreferences: SharedPreferences): Boolean {
        val newBeaconType = sharedPreferences.getString(
            BEACON_TYPE_KEY,
            BEACON_TYPE_DEFAULT
        ) ?: BEACON_TYPE_DEFAULT
        if (newBeaconType != beaconType) {
            setBeaconType(newBeaconType)
            logger.d { "Beacon changed from $beaconType to $newBeaconType on $this" }
            beaconType = newBeaconType
            return true
        }
        return false
    }

    override fun updateGeometry(
        listenerLatitude: Double,
        listenerLongitude: Double,
        listenerHeading: Double?,
        focusGained: Boolean,
        duckingAllowed: Boolean,
        proximityNear: Double
    ) {
        synchronized(engineMutex) {
            if (engineHandle != 0L)
                updateGeometry(
                    engineHandle,
                    listenerLatitude,
                    listenerLongitude,
                    listenerHeading ?: 50000.0,
                    focusGained,
                    duckingAllowed,
                    15.0
                )
        }
    }

    override fun setBeaconType(beaconType: String) {
        synchronized(engineMutex) {
            if (engineHandle != 0L)
                setBeaconType(engineHandle, beaconType)
        }
    }

    override fun getListOfBeaconTypes(): Array<String> {
        return getListOfBeacons()
    }

    override fun setHrtfEnabled(enabled: Boolean) {
        synchronized(engineMutex) {
            if (engineHandle != 0L)
                setHrtfEnabled(engineHandle, enabled)
        }
    }

    fun setSuppressRestart(suppress: Boolean) {
        synchronized(engineMutex) {
            if (engineHandle != 0L)
                setSuppressRestart(engineHandle, suppress)
        }
    }

    /**
     * For the instrumented audio stress tests: reports a disconnect of the output stream the way
     * Oboe does, on a native thread of its own after [delayMicros]. The native hook is compiled
     * into debug builds only; in a release build this throws UnsatisfiedLinkError.
     */
    fun simulateDisconnectForTest(delayMicros: Int = 0) {
        synchronized(engineMutex) {
            if (engineHandle != 0L)
                simulateDisconnect(engineHandle, delayMicros)
        }
    }

    /**
     * Called from JNI when all beacons have been cleared from the AudioEngine.
     */
    override fun onAllBeaconsCleared() {
        println("JNI Callback: All beacons have been cleared in AudioEngine.")
        service?.abandonAudioFocus()
    }

    /**
     * Called from JNI when the audio engine has cleared its queue because the speech at its head
     * never started. The utterance may still be held in the system TTS service, holding up all
     * of this app's speech behind it, so stop the service's speech too, as a button press does.
     * This runs on the audio engine's update thread with its lock held, so the stop is launched
     * rather than made here.
     */
    @Suppress("unused")
    fun onQueueStalled() {
        engineCoroutineScope.launch {
            val params = if (::ttsEngine.isInitialized) mapOf(
                "engine" to (ttsEngine.getCurrentLabelAndName()?.takeIf { it.isNotEmpty() }
                    ?: "system default"),
                "voice" to ttsEngine.getCurrentVoice()
            ) else null
            AnalyticsProvider.getInstance().logEvent("TTSQueueStalled", params)
            if (::ttsEngine.isInitialized && ttsEngine.checkTextToSpeechInitialization(false)) {
                ttsEngine.stop()
            }
        }
    }

    /**
     * Sets up this NativeAudioEngine instance as a listener for beacon events in the C++ AudioEngine.
     */
    private external fun setBeaconEventsListener(nativeHandle: Long)

    /**
     * Clears this NativeAudioEngine instance as a listener in the C++ AudioEngine.
     */
    private external fun clearBeaconEventsListener(nativeHandle: Long)


    companion object {
        private const val TAG = "NativeAudioEngine"
        private val logger = AppLog.tag(TAG)

        init {
            System.loadLibrary("soundscape-audio")
        }

        /**
         * Called from native code (SUPPORT_LOG in the audio engine) so that audio output events
         * such as the Oboe stream opening, disconnecting or failing to restart reach the support
         * log, which only captures Kotlin logging.
         */
        @JvmStatic
        fun nativeLog(message: String) {
            logger.i { "Native: $message" }
        }

        // Earcon asset filenames
        const val EARCON_CALIBRATION_IN_PROGRESS =
            "file:///android_asset/Sounds/calibration_in_progress.wav"
        const val EARCON_CALIBRATION_SUCCESS =
            "file:///android_asset/Sounds/calibration_success.wav"
        const val EARCON_CALLOUTS_ON = "file:///android_asset/Sounds/callouts_on.wav"
        const val EARCON_CALLOUTS_OFF = "file:///android_asset/Sounds/callouts_off.wav"
        const val EARCON_CONNECTION_SUCCESS = "file:///android_asset/Sounds/connection_success.wav"
        const val EARCON_LOW_CONFIDENCE = "file:///android_asset/Sounds/low_confidence.wav"
        const val EARCON_MODE_ENTER = "file:///android_asset/Sounds/mode_enter.wav"
        const val EARCON_MODE_EXIT = "file:///android_asset/Sounds/mode_exit.wav"
        const val EARCON_OFFLINE = "file:///android_asset/Sounds/offline.wav"
        const val EARCON_ONLINE = "file:///android_asset/Sounds/online.wav"
        const val EARCON_SENSE_LOCATION = "file:///android_asset/Sounds/sense_location.wav"
        const val EARCON_SENSE_MOBILITY = "file:///android_asset/Sounds/sense_mobility.wav"
        const val EARCON_SENSE_POI = "file:///android_asset/Sounds/sense_poi.wav"
        const val EARCON_SENSE_SAFETY = "file:///android_asset/Sounds/sense_safety.wav"
        const val EARCON_INFORMATION_ALERT = "file:///android_asset/Sounds/information_alert.wav"
    }
}