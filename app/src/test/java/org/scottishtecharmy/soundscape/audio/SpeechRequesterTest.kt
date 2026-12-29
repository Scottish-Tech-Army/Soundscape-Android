package org.scottishtecharmy.soundscape.audio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.audio.SpeechRequester.Result

class SpeechRequesterTest {
    private var time = 0L
    private var attempts = 0
    private val requester = SpeechRequester({ time }, { time += it })

    /** Requests speech from a service that accepts it from [availableAt] on. */
    private fun request(availableAt: Long): Result {
        attempts = 0
        return requester.request {
            attempts++
            time >= availableAt
        }
    }

    @Test
    fun acceptedSpeechIsOnlyRequestedOnce() {
        assertEquals(Result.ACCEPTED, request(availableAt = 0))
        assertEquals(1, attempts)
        assertEquals(0L, time)
    }

    /** The test farm's Moto took 0.3 s to reconnect after Android killed its TTS service. */
    @Test
    fun speechIsRequestedAgainWhileTheServiceReconnects() {
        assertEquals(Result.ACCEPTED, request(availableAt = 290))
        assertEquals(300L, time)
    }

    @Test
    fun speechIsDroppedBeforeTheAudioQueueTimesOut() {
        assertEquals(Result.REFUSED, request(availableAt = Long.MAX_VALUE))
        assertTrue("Took $time ms", time in 3000L..5000L)
    }

    @Test
    fun onlyTheFirstPartOfACalloutWaits() {
        request(availableAt = Long.MAX_VALUE)
        val firstDropped = time
        assertEquals(Result.REFUSED, request(availableAt = Long.MAX_VALUE))
        assertEquals(1, attempts)
        assertEquals(firstDropped, time)

        // Once the service is back, the next failure is waited for again
        assertEquals(Result.ACCEPTED, request(availableAt = 0))
        assertEquals(Result.ACCEPTED, request(availableAt = time + 500))
    }

    @Test
    fun cancelledSpeechIsNotRequestedAgain() {
        attempts = 0
        val result = requester.request { if (++attempts < 3) false else null }
        assertEquals(Result.CANCELLED, result)
        assertEquals(3, attempts)
    }
}
