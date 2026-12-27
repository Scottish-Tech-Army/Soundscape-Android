package org.scottishtecharmy.soundscape

import android.os.ParcelFileDescriptor
import android.os.SystemClock
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.audio.NativeAudioEngine
import java.io.IOException
import kotlin.concurrent.thread
import kotlin.math.PI
import kotlin.math.sin

/**
 * How the audio engine reads speech from the TTS engine's socket, with this test in place of the
 * TTS engine so that it can pause, or stop, partway through.
 */
@NightlyOnly
class SpeechStreamTest {

    private lateinit var audioEngine: NativeAudioEngine
    private lateinit var sockets: Array<ParcelFileDescriptor>
    private var writer: Thread? = null

    @Before
    fun setUp() {
        audioEngine = NativeAudioEngine()
        audioEngine.initialize(InstrumentationRegistry.getInstrumentation().targetContext)
        sockets = ParcelFileDescriptor.createReliableSocketPair()
    }

    @After
    fun tearDown() {
        audioEngine.destroy()
        sockets.forEach { it.close() }
        writer?.join(5000)
    }

    /** Queues speech read from [sockets], and has [write] send it, as the TTS engine would. */
    private fun speak(write: (ParcelFileDescriptor.AutoCloseOutputStream) -> Unit): Speech {
        val engineHandle = NativeAudioEngine::class.java.getDeclaredField("engineHandle")
            .apply { isAccessible = true }.getLong(audioEngine)
        val utteranceId = "${sockets[1].fd}/test"
        val handle = audioEngine.createNativeTextToSpeech(
            engineHandle, 0, 0.0, 0.0, 0.0, sockets[1].fd, utteranceId
        )
        audioEngine.textToSpeechAudioConfigCallback(utteranceId, SAMPLE_RATE, 1, 1)
        val speech = Speech(handle)
        writer = thread {
            try {
                ParcelFileDescriptor.AutoCloseOutputStream(sockets[0]).use(write)
            } catch (e: IOException) {
                speech.writeError = e
            }
            speech.writerDone = true
        }
        return speech
    }

    private inner class Speech(val handle: Long) {
        @Volatile var writeError: IOException? = null
        @Volatile var writerDone = false

        /** How long it played for, in seconds, up to a limit of [limit]. */
        fun playedFor(limit: Int): Double {
            val start = SystemClock.elapsedRealtime()
            fun elapsed() = (SystemClock.elapsedRealtime() - start) / 1000.0
            while (elapsed() < limit) {
                audioEngine.updateGeometry(0.0, 0.0, 0.0, true, false, 15.0)
                if (!audioEngine.isHandleActive(handle)) break
                Thread.sleep(20)
            }
            return elapsed()
        }
    }

    private fun tone(seconds: Int) = ByteArray(seconds * SAMPLE_RATE * 2).also { bytes ->
        for (i in 0 until bytes.size / 2) {
            val sample = (3000 * sin(2 * PI * 440 * i / SAMPLE_RATE)).toInt()
            bytes[2 * i] = sample.toByte()
            bytes[2 * i + 1] = (sample shr 8).toByte()
        }
    }

    /** A busy phone can hold the TTS engine up. The rest of what it says must still be heard. */
    @Test
    fun pauseDoesNotCutSpeechShort() {
        val speech = speak {
            it.write(tone(1))
            Thread.sleep(2000)
            // More than the socket holds, so this blocks unless it's being read
            it.write(tone(12))
        }
        val played = speech.playedFor(25)
        assertTrue("Played for $played s", played in 13.5..17.0)
        assertTrue("The TTS engine was left waiting", speech.writerDone)
        assertNull(speech.writeError)
    }

    /** Speech ends when the TTS engine closes the socket, without waiting to see if it's a pause. */
    @Test
    fun endsAsSoonAsTheEngineFinishes() {
        val played = speak { it.write(tone(2)) }.playedFor(10)
        assertTrue("Played for $played s", played in 1.5..3.0)
    }

    /** If the TTS engine stops for good, it's given up on, and isn't left blocked if it resumes. */
    @Test
    fun engineThatStopsIsGivenUpOn() {
        val speech = speak {
            it.write(tone(1))
            Thread.sleep(9000)
            it.write(tone(12))
        }
        val played = speech.playedFor(20)
        assertTrue("Played for $played s", played in 5.0..8.5)
        assertFalse(speech.writerDone)
        writer?.join(6000)
        assertTrue("The TTS engine was left waiting", speech.writerDone)
        assertNotNull(speech.writeError)
    }

    /**
     * Speech from the phone's own TTS engine plays to its end, and then ends without waiting for
     * the engine to be given up on. The pauses in it are the engine's own.
     */
    @Test
    fun realSpeechEndsWhenItIsFinished() {
        val handle = audioEngine.createTextToSpeech(
            "Intersection in 30 metres. Renfrew Lane goes left. West Nile Street continues " +
                "ahead. Bath Street goes right.",
            AudioType.STANDARD
        )
        assumeTrue("No TTS engine on this phone", handle != 0L)
        val played = Speech(handle).playedFor(30)
        val log = Runtime.getRuntime().exec(arrayOf("logcat", "-d", "-s", "AudioEngine"))
            .inputStream.bufferedReader().readLines().takeLastWhile { "created" !in it }
        assertTrue("Played for $played s", played in 4.0..20.0)
        assertTrue("$log", log.any { "TTS EOF socket" in it })
        assertFalse("$log", log.any { "Speech cut short" in it })
    }

    companion object {
        private const val SAMPLE_RATE = 24000
    }
}
