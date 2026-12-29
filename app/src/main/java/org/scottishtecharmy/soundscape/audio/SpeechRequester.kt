package org.scottishtecharmy.soundscape.audio

/**
 * Hands speech to the TTS service, trying again if the service refuses it.
 *
 * Android can kill the TTS service at any time to free memory. The first call after that fails and
 * makes TextToSpeech reconnect, and calls go on failing until it has, usually within a second.
 *
 * Not thread safe: only used on TtsEngine's binder thread, which it blocks between attempts.
 */
internal class SpeechRequester(
    private val now: () -> Long,
    private val sleep: (Long) -> Unit
) {
    enum class Result { ACCEPTED, CANCELLED, REFUSED }

    // True from when speech is given up on until some is accepted. Speech requested meanwhile only
    // gets one attempt, so that a long callout isn't held up once for each of its parts.
    private var unavailable = false

    /** [attempt] returns whether the service accepted the speech, or null if it's been cancelled. */
    fun request(attempt: () -> Boolean?): Result {
        val start = now()
        while (true) {
            when (attempt()) {
                null -> return Result.CANCELLED
                true -> {
                    unavailable = false
                    return Result.ACCEPTED
                }
                false -> if (unavailable || now() - start >= RETRY_FOR_MS) {
                    unavailable = true
                    return Result.REFUSED
                }
            }
            sleep(RETRY_INTERVAL_MS)
        }
    }

    companion object {
        // Well inside QUEUE_HEAD_START_TIMEOUT in AudioEngine.cpp, which clears the whole queue
        const val RETRY_FOR_MS = 4000L
        const val RETRY_INTERVAL_MS = 100L
    }
}
