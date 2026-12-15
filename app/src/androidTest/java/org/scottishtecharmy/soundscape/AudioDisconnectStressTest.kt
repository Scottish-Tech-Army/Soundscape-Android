package org.scottishtecharmy.soundscape

import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.audio.NativeAudioEngine
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import kotlin.concurrent.thread
import kotlin.random.Random

/**
 * Stress tests for the audio mixer's handling of an output device disconnect (headphones
 * unplugged, Bluetooth dropping), which Oboe reports on a detached thread of its own.
 *
 * No shell command makes AAudio disconnect a stream, so the tests use a debug-only native hook,
 * [NativeAudioEngine.simulateDisconnectForTest], that calls the stream's error callback in the
 * same steps as Oboe's error thread. They need a debug build of the app.
 *
 * A use-after-free only crashes some of the time, so a pass is strong evidence only under a
 * memory sanitizer (HWASan on an arm64 phone, ASan on an emulator).
 */
class AudioDisconnectStressTest {

    private fun newEngine(): NativeAudioEngine {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        return NativeAudioEngine().also { it.initialize(context) }
    }

    private fun streamDescription(engine: NativeAudioEngine): String =
        engine.describeForSupport().first { it.first == "Audio stream" }.second

    private fun isStreamOpen(engine: NativeAudioEngine) =
        streamDescription(engine).startsWith("deviceId=")

    /** Skips the test where there is no audio output at all, rather than passing vacuously. */
    private fun assumeStreamOpen(engine: NativeAudioEngine) {
        val description = streamDescription(engine)
        if (!description.startsWith("deviceId=")) {
            engine.destroy()
            assumeTrue("No audio output stream: $description", false)
        }
    }

    private fun waitFor(timeoutMs: Long = 3000, condition: () -> Boolean): Boolean {
        val end = System.currentTimeMillis() + timeoutMs
        while (System.currentTimeMillis() < end) {
            if (condition()) return true
            Thread.sleep(10)
        }
        return condition()
    }

    /**
     * The two Play Console crashes on 2.0.120: the disconnect thread ran after the engine, and
     * with it the mixer, had been destroyed. The random delays put the callback before, during
     * and after the destroy.
     */
    @Test
    fun disconnectWhileEngineIsDestroyed() {
        val random = Random(120)
        repeat(ITERATIONS) { i ->
            val engine = newEngine()
            if (i == 0) assumeStreamOpen(engine)
            engine.createBeacon(LngLatAlt(1.0, 0.0), true)
            engine.simulateDisconnectForTest(random.nextInt(0, 3000))
            Thread.sleep(random.nextLong(0, 3))
            engine.destroy()
        }
        // Let the last disconnect threads finish while the process is still being watched.
        Thread.sleep(100)
    }

    @Test
    fun disconnectRestartsTheStream() {
        val engine = newEngine()
        assumeStreamOpen(engine)
        engine.createBeacon(LngLatAlt(1.0, 0.0), true)
        for (n in 1..5) {
            engine.simulateDisconnectForTest()
            assertTrue(
                "Stream not restarted after disconnect $n: ${streamDescription(engine)}",
                waitFor { isStreamOpen(engine) && streamDescription(engine).contains("restarted ${n}x") }
            )
        }
        engine.destroy()
    }

    /** During a Bluetooth call (SCO) the restart is deferred until the call ends. */
    @Test
    fun disconnectWhileRestartIsSuppressed() {
        val engine = newEngine()
        assumeStreamOpen(engine)
        engine.setSuppressRestart(true)
        engine.simulateDisconnectForTest()
        assertTrue(
            "Restart not deferred: ${streamDescription(engine)}",
            waitFor { streamDescription(engine).contains("restart pending") }
        )
        assertFalse(streamDescription(engine).contains("restarted"))

        engine.setSuppressRestart(false)
        val description = streamDescription(engine)
        assertTrue("Deferred restart didn't run: $description", description.contains("restarted 1x"))
        assertFalse(description.contains("restart pending"))
        assertTrue(isStreamOpen(engine))
        engine.destroy()
    }

    /**
     * Restarts on the disconnect thread racing deferred restarts on the JNI thread, and beacons
     * being added and removed while the spatializer is replaced.
     */
    @Test
    fun disconnectsDuringBeaconAndSuppressChanges() {
        val engine = newEngine()
        assumeStreamOpen(engine)
        val end = System.currentTimeMillis() + STRESS_MILLIS
        val failures = mutableListOf<Throwable>()

        fun worker(body: (Random) -> Unit) = thread {
            val random = Random(Thread.currentThread().id)
            try {
                while (System.currentTimeMillis() < end) body(random)
            } catch (t: Throwable) {
                synchronized(failures) { failures.add(t) }
            }
        }

        val workers = listOf(
            worker { random ->
                engine.simulateDisconnectForTest(random.nextInt(0, 2000))
                Thread.sleep(random.nextLong(1, 20))
            },
            worker { random ->
                engine.setSuppressRestart(random.nextBoolean())
                Thread.sleep(random.nextLong(0, 10))
            },
            worker { random ->
                val beacon = engine.createBeacon(LngLatAlt(random.nextDouble(), 0.0), true)
                Thread.sleep(random.nextLong(0, 5))
                engine.destroyBeacon(beacon)
            },
        )
        workers.forEach { it.join() }
        assertTrue("Worker failed: $failures", failures.isEmpty())

        // Whatever state the race left, ending suppression must leave a running stream.
        engine.setSuppressRestart(false)
        assertTrue(
            "No stream after the stress run: ${streamDescription(engine)}",
            waitFor { isStreamOpen(engine) && !streamDescription(engine).contains("restart pending") }
        )
        engine.destroy()
        Thread.sleep(100)
    }

    companion object {
        const val ITERATIONS = 40
        const val STRESS_MILLIS = 3000L
    }
}
