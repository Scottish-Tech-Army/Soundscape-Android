#include "AudioMixer.h"
#include "Trace.h"
#include <cstring>
#include <algorithm>
#include <cmath>
#include <cstdint>
#include <cstdarg>
#include <cstdio>
#ifdef SOUNDSCAPE_TEST_HOOKS
#include <thread>
#include <unistd.h>
#endif

namespace soundscape {

    AudioMixer::AudioMixer() {
        m_MonoBuf.resize(FRAME_SIZE);
        m_StereoBuf.resize(FRAME_SIZE * 2);
    }

    AudioMixer::~AudioMixer() {
        stop();
    }

    bool AudioMixer::openStream() {
        oboe::AudioStreamBuilder builder;
        builder.setDirection(oboe::Direction::Output)
                ->setPerformanceMode(oboe::PerformanceMode::None)
                ->setSharingMode(oboe::SharingMode::Shared)
                ->setFormat(oboe::AudioFormat::Float)
                ->setChannelCount(oboe::ChannelCount::Stereo)
                ->setSampleRate(48000)
                ->setFramesPerDataCallback(FRAME_SIZE)
                ->setUsage(oboe::Usage::Media)
                ->setContentType(oboe::ContentType::Music)
                ->setDataCallback(this)
                ->setErrorCallback(m_ErrorForwarder);

        auto result = builder.openStream(m_Stream);
        if (result != oboe::Result::OK) {
            SUPPORT_LOG("AudioMixer: failed to open stream: %s", oboe::convertToText(result));
            setDescription("failed to open: %s, no audio output", oboe::convertToText(result));
            return false;
        }

        int rate = m_Stream->getSampleRate();
        SUPPORT_LOG("AudioMixer: stream opened (deviceId=%d, api=%s, rate=%d, channels=%d, "
                    "sharing=%s, framesPerCallback=%d, bufferCapacity=%d)",
                    m_Stream->getDeviceId(), oboe::convertToText(m_Stream->getAudioApi()),
                    rate, m_Stream->getChannelCount(),
                    oboe::convertToText(m_Stream->getSharingMode()),
                    m_Stream->getFramesPerCallback(), m_Stream->getBufferCapacityInFrames());
        setDescription("deviceId=%d, api=%s, rate=%d, channels=%d, sharing=%s, "
                       "framesPerCallback=%d, bufferCapacity=%d",
                       m_Stream->getDeviceId(), oboe::convertToText(m_Stream->getAudioApi()),
                       rate, m_Stream->getChannelCount(),
                       oboe::convertToText(m_Stream->getSharingMode()),
                       m_Stream->getFramesPerCallback(), m_Stream->getBufferCapacityInFrames());

        auto spatializer = std::make_unique<SteamAudioSpatializer>(rate, FRAME_SIZE);
        bool spatializerOk = spatializer->isInitialized();
        {
            // One critical section, so that a source added or removed on the game thread sees
            // either the old spatializer and effect ids or the new ones, never a mix.
            std::lock_guard<std::mutex> guard(m_SourcesMutex);
            int prevRate = m_SampleRate.exchange(rate);
            bool rateChanged = (rate != prevRate);
            if (rateChanged && m_Restarts.load() > 0)
                SUPPORT_LOG("AudioMixer: sample rate changed %d -> %d on restart", prevRate, rate);
            m_Spatializer = spatializerOk ? std::move(spatializer) : nullptr;
            // Re-register existing sources (none on the first start). If the spatializer
            // failed, their effect ids belonged to the old one, so drop them.
            for (auto &ms: m_Sources) {
                if (rateChanged)
                    ms.source->setDeviceSampleRate(rate);
                ms.effectId = (ms.source->needsSpatialize && m_Spatializer)
                              ? m_Spatializer->createSourceEffect()
                              : -1;
            }
        }
        if (!spatializerOk) {
            SUPPORT_LOG("AudioMixer: spatializer init failed");
            setDescription("spatializer init failed, no audio output");
            m_Stream->close();
            m_Stream.reset();
            return false;
        }

        m_MonoBuf.resize(m_Stream->getBufferCapacityInFrames());
        m_StereoBuf.resize(m_Stream->getBufferCapacityInFrames() * 2);

        return true;
    }

    bool AudioMixer::startStream() {
        // Start the stream
        auto result = m_Stream->requestStart();
        if (result != oboe::Result::OK) {
            SUPPORT_LOG("AudioMixer: failed to start stream: %s", oboe::convertToText(result));
            setDescription("failed to start: %s, no audio output", oboe::convertToText(result));
            m_Stream->close();
            m_Stream.reset();
            return false;
        }
        SUPPORT_LOG("AudioMixer: stream started");
        return true;
    }

    bool AudioMixer::start() {
        std::lock_guard<std::mutex> guard(m_StreamMutex);
        m_Stopped = false;
        m_ErrorForwarder = std::make_shared<StreamErrorForwarder>(this);
        if (!openStream())
            return false;

        return startStream();
    }

    void AudioMixer::stop() {
        // Detach first, without m_StreamMutex: it waits for an error callback that is restarting
        // the stream, and that restart takes m_StreamMutex.
        std::shared_ptr<StreamErrorForwarder> forwarder;
        {
            std::lock_guard<std::mutex> streamGuard(m_StreamMutex);
            forwarder = m_ErrorForwarder;
        }
        if (forwarder)
            forwarder->detach();

        std::lock_guard<std::mutex> streamGuard(m_StreamMutex);
        if (m_Stopped)
            return;
        m_Stopped = true;
        m_RestartPending.store(false);

        if (m_Stream) {
            m_Stream->requestStop();
            m_Stream->close();
            m_Stream.reset();
        }

        // Clean up spatializer effects
        {
            std::lock_guard<std::mutex> guard(m_SourcesMutex);
            for (auto &ms: m_Sources) {
                if (ms.effectId >= 0 && m_Spatializer) {
                    m_Spatializer->removeSourceEffect(ms.effectId);
                }
            }
            m_Sources.clear();
            m_Spatializer.reset();
        }

        SUPPORT_LOG("AudioMixer: stopped");
    }

    void AudioMixer::addSource(AudioSourceBase *source) {
        MixerSource ms;
        ms.source = source;

        // Under the lock: a restart replaces m_Spatializer and m_SampleRate on another thread.
        // This also keeps SteamAudioSpatializer::m_Effects, which has no lock of its own, from
        // changing while onAudioReady looks effects up in it.
        std::lock_guard<std::mutex> guard(m_SourcesMutex);
        source->setDeviceSampleRate(m_SampleRate);
        if (source->needsSpatialize && m_Spatializer) {
            ms.effectId = m_Spatializer->createSourceEffect();
        }
        m_Sources.push_back(ms);
    }

    void AudioMixer::removeSource(AudioSourceBase *source) {
        // Under the lock: a restart replaces m_Spatializer on another thread.
        std::lock_guard<std::mutex> guard(m_SourcesMutex);
        for (auto it = m_Sources.begin(); it != m_Sources.end(); ++it) {
            if (it->source == source) {
                if (it->effectId >= 0 && m_Spatializer)
                    m_Spatializer->removeSourceEffect(it->effectId);
                m_Sources.erase(it);
                break;
            }
        }
    }

    bool AudioMixer::restart() {
        if (m_Stopped)
            return false;
        SUPPORT_LOG("AudioMixer: restarting after disconnect");
        m_Restarts.fetch_add(1);
        // Stream is already closed by Oboe before onErrorAfterClose fires; just drop the handle.
        m_Stream.reset();

        // openStream re-registers the existing sources with the new spatializer.
        if (!openStream())
            return false;

        // Allow the audio sink (e.g. Bluetooth A2DP) to stabilise before
        // mixing real audio. ~400 ms of silence at the device sample rate.
        m_WarmupFrames.store(m_SampleRate * 4 / 10);

        // Start the stream
        return startStream();
    }

    void AudioMixer::setDescription(const char *format, ...) {
        char buffer[256];
        va_list args;
        va_start(args, format);
        vsnprintf(buffer, sizeof(buffer), format, args);
        va_end(args);
        std::lock_guard<std::mutex> guard(m_DescriptionMutex);
        m_Description = buffer;
    }

    std::string AudioMixer::describe() {
        std::string result;
        {
            std::lock_guard<std::mutex> guard(m_DescriptionMutex);
            result = m_Description;
        }
        int restarts = m_Restarts.load();
        if (restarts > 0)
            result += ", restarted " + std::to_string(restarts) + "x";
        if (m_RestartPending.load())
            result += ", restart pending (deferred while SCO is active)";
        return result;
    }

    void AudioMixer::onErrorAfterClose(oboe::AudioStream *stream, oboe::Result result) {
        SUPPORT_LOG("AudioMixer: onErrorAfterClose: %s", oboe::convertToText(result));
        if (result == oboe::Result::ErrorDisconnected) {
            std::lock_guard<std::mutex> guard(m_StreamMutex);
            if (stream != m_Stream.get()) {
                // Already replaced by a restart, or closed by stop(): restarting would drop the
                // current stream.
                SUPPORT_LOG("AudioMixer: disconnect of a stream no longer in use, ignored");
                return;
            }
            if (m_SuppressRestart.load()) {
                SUPPORT_LOG("AudioMixer: restart suppressed (SCO active), deferring");
                m_RestartPending.store(true);
            } else if (!restart()) {
                SUPPORT_LOG("AudioMixer: restart failed, no audio output until the engine is recreated");
            }
        } else {
            SUPPORT_LOG("AudioMixer: stream closed by error, not restarting, no audio output");
            setDescription("closed by error %s, not restarted, no audio output",
                           oboe::convertToText(result));
        }
    }

    void StreamErrorForwarder::detach() {
        std::lock_guard<std::mutex> guard(m_Mutex);
        m_Mixer = nullptr;
    }

    void StreamErrorForwarder::onErrorAfterClose(oboe::AudioStream *stream, oboe::Result result) {
        std::lock_guard<std::mutex> guard(m_Mutex);
        if (m_Mixer)
            m_Mixer->onErrorAfterClose(stream, result);
        else
            SUPPORT_LOG("AudioMixer: onErrorAfterClose after the mixer stopped: %s",
                        oboe::convertToText(result));
    }

#ifdef SOUNDSCAPE_TEST_HOOKS
    void AudioMixer::simulateDisconnect(int delayUs) {
        std::shared_ptr<oboe::AudioStream> stream;
        {
            std::lock_guard<std::mutex> guard(m_StreamMutex);
            stream = m_Stream;
        }
        if (!stream)
            return;

        // The same steps as Oboe's error thread (oboe_aaudio_error_thread_proc_common in
        // AudioStreamAAudio.cpp): a detached thread holding only the stream calls the stream's
        // own error callback, so this exercises whatever the mixer registered with the builder.
        std::thread([stream, delayUs]() {
            if (delayUs > 0)
                usleep(delayUs);
            auto *callback = stream->getErrorCallback();
            if (!callback)
                return;
            auto error = oboe::Result::ErrorDisconnected;
            if (callback->onError(stream.get(), error))
                return;
            stream->requestStop();
            callback->onErrorBeforeClose(stream.get(), error);
            stream->close();
            callback->onErrorAfterClose(stream.get(), error);
        }).detach();
    }
#endif

    void AudioMixer::setSuppressRestart(bool suppress) {
        SUPPORT_LOG("AudioMixer: setSuppressRestart(%s)", suppress ? "true" : "false");
        m_SuppressRestart.store(suppress);
        if (suppress)
            return;
        std::lock_guard<std::mutex> guard(m_StreamMutex);
        if (m_RestartPending.exchange(false)) {
            SUPPORT_LOG("AudioMixer: executing deferred restart");
            if (!restart())
                SUPPORT_LOG("AudioMixer: deferred restart failed, no audio output until the engine is recreated");
        }
    }

    oboe::DataCallbackResult AudioMixer::onAudioReady(
            oboe::AudioStream *stream, void *audioData, int32_t numFrames) {

        auto *output = static_cast<float *>(audioData);

        // Clear output
        memset(output, 0, numFrames * 2 * sizeof(float));

        // After a restart, output silence to let the audio sink stabilise.
        int warmup = m_WarmupFrames.load();
        if (warmup > 0) {
            m_WarmupFrames.store(std::max(0, warmup - numFrames));
            return oboe::DataCallbackResult::Continue;
        }

        std::lock_guard<std::mutex> guard(m_SourcesMutex);

        float beaconVol = m_BeaconVolume.load();
        float speechVol = m_SpeechVolume.load();

        // Determine which source types are actively producing audio.
        bool hasSpeech = false;
        bool hasActiveProximityBeacon = false;
        for (auto &ms: m_Sources) {
            auto *src = ms.source;
            if (!src->isAudible()) continue;
            if (src->category == AudioCategory::SPEECH)
                hasSpeech = true;
            else if (src->isProximityBeacon)
                hasActiveProximityBeacon = true;
        }

        if (hasSpeech) {
            // Duck beacons under speech and avoid clipping.
            beaconVol /= 4;
            speechVol *= 3.0f / 4.0f;
        }
        if (hasActiveProximityBeacon) {
            // Both beacons play simultaneously. No need to adjust levels as proximity beacon isn't
            // close to full scale.
        }
        // Otherwise (proximity silent, no speech): main beacon at full volume.
        for (auto &ms: m_Sources) {
            auto *src = ms.source;

            if (src->isFinished() || src->muted.load()) {
                continue;
            }

            // Read mono audio from source
            int framesRead = src->readPcm(m_MonoBuf.data(), numFrames);
            if (framesRead <= 0) {
                continue;
            }

            // Pad with silence if needed
            if (framesRead < numFrames) {
                memset(m_MonoBuf.data() + framesRead, 0,
                       (numFrames - framesRead) * sizeof(float));
            }

            // Get volume for this source's category
            float vol = (src->category == AudioCategory::BEACON) ? beaconVol : speechVol;
            if (src->needsSpatialize && ms.effectId >= 0 && m_Spatializer && m_UseHrtf.load()) {
                // Spatialize: mono -> stereo HRTF
                float az = src->azimuth.load();
                float el = src->elevation.load();

                m_Spatializer->spatialize(ms.effectId, m_MonoBuf.data(),
                                          m_StereoBuf.data(), numFrames, az, el);

                // Reduce volume for rear-facing sounds
                float cosAz = cosf(az);
                if (cosAz < 0.0) {
                    float rearFactor = 1.0f + (0.5f * cosAz);
                    vol *= rearFactor;
                }

                // Mix into output with volume
                for (int i = 0; i < numFrames * 2; i++) {
                    output[i] += m_StereoBuf[i] * vol;
                }
            } else if (src->needsSpatialize && !m_UseHrtf.load()) {

                // Stereo pan over full 360°: sin(az) gives a smooth, periodic response with
                // no jumps. 0=center, +π/2=right, π=center(behind), -π/2=left.
                float az = src->azimuth.load();
                float pan = sinf(az);
                float panAngle = (pan + 1.0f) * (float) M_PI_4;

                // Reduce volume for rear-facing sounds
                float cosAz = cosf(az);
                float rearFactor = 1.0;
                if (cosAz < 0.0) {
                    rearFactor = 1.0f + (0.5f * cosAz);
                }

                float attVol = vol * rearFactor;
                float leftGain = cosf(panAngle) * attVol;
                float rightGain = sinf(panAngle) * attVol;
                for (int i = 0; i < numFrames; i++) {
                    output[i * 2] += m_MonoBuf[i] * leftGain;
                    output[i * 2 + 1] += m_MonoBuf[i] * rightGain;
                }
            } else {
                // Non-spatialized: duplicate mono to stereo
                for (int i = 0; i < numFrames; i++) {
                    float s = m_MonoBuf[i] * vol;
                    output[i * 2] += s;
                    output[i * 2 + 1] += s;
                }
            }
        }

        // Clamp output to [-1, 1]
        for (int i = 0; i < numFrames * 2; i++) {
            output[i] = std::clamp(output[i], -1.0f, 1.0f);
        }

        return oboe::DataCallbackResult::Continue;
    }

} // soundscape
