#pragma once

#include <oboe/Oboe.h>
#include <vector>
#include <mutex>
#include <atomic>
#include <string>
#include <unordered_map>

#include "AudioSourceBase.h"
#include "SteamAudioSpatializer.h"

namespace soundscape {

    class AudioMixer;

    // Oboe reports a disconnect on a detached thread that holds only the stream, so the mixer
    // can be destroyed (the service stopping) before onErrorAfterClose runs. The stream holds this
    // forwarder by shared_ptr, so it outlives the stream, and once detach() has returned no
    // callback reaches the mixer.
    class StreamErrorForwarder : public oboe::AudioStreamErrorCallback {
    public:
        explicit StreamErrorForwarder(AudioMixer *mixer) : m_Mixer(mixer) {}

        // Waits for a callback already in progress, so the mixer can be destroyed afterwards.
        void detach();

        // Called by Oboe on its error thread.
        void onErrorAfterClose(oboe::AudioStream *stream, oboe::Result result) override;

    private:
        std::mutex m_Mutex;
        AudioMixer *m_Mixer;
    };

    class AudioMixer : public oboe::AudioStreamDataCallback {
    public:
        AudioMixer();

        ~AudioMixer();

        bool start();

        void stop();

        int getSampleRate() const { return m_SampleRate; }

        // Source management (called from game thread)
        void addSource(AudioSourceBase *source);

        void removeSource(AudioSourceBase *source);

        // Volume control (called from game thread)
        void setBeaconVolume(float vol) { m_BeaconVolume.store(vol); }

        void setSpeechVolume(float vol) { m_SpeechVolume.store(vol); }

        // Spatialization mode (called from game thread)
        void setUseHrtf(bool use) { m_UseHrtf.store(use); }

        // Suppress restart during SCO transitions
        void setSuppressRestart(bool suppress);

        // The output stream's current state, for the Contact Support report: how it was opened,
        // or why there's no output, and how often it has been restarted.
        std::string describe();

        // Oboe callbacks
        oboe::DataCallbackResult onAudioReady(
                oboe::AudioStream *stream, void *audioData, int32_t numFrames) override;

        // Called by StreamErrorForwarder.
        void onErrorAfterClose(oboe::AudioStream *stream, oboe::Result result);

#ifdef SOUNDSCAPE_TEST_HOOKS
        // Debug builds only, for the instrumented stress tests: reports a disconnect of the
        // current stream the way Oboe does, on a detached thread after delayUs.
        void simulateDisconnect(int delayUs);
#endif

    private:
        bool openStream();      // open, init spatializer and get ready to playback
        bool startStream();     // start the stream
        bool restart();         // m_StreamMutex must be held

        static constexpr int FRAME_SIZE = 1024;

        std::atomic<int> m_SampleRate{48000};  // written under m_SourcesMutex
        // Guards m_Stream and m_Spatializer replacement: a restart runs on Oboe's error thread or
        // the JNI thread (deferred SCO restart), and stop() on the thread destroying the engine.
        std::mutex m_StreamMutex;
        std::shared_ptr<oboe::AudioStream> m_Stream;
        std::shared_ptr<StreamErrorForwarder> m_ErrorForwarder;
        bool m_Stopped = false;  // guarded by m_StreamMutex

        std::unique_ptr<SteamAudioSpatializer> m_Spatializer;

        struct MixerSource {
            AudioSourceBase *source;
            int effectId = -1;  // Steam Audio binaural effect ID
        };

        std::mutex m_SourcesMutex;
        std::vector<MixerSource> m_Sources;

        std::atomic<float> m_BeaconVolume{1.0f};
        std::atomic<float> m_SpeechVolume{1.0f};
        std::atomic<bool> m_UseHrtf{true};
        std::atomic<bool> m_SuppressRestart{false};
        std::atomic<bool> m_RestartPending{false};
        std::atomic<int> m_WarmupFrames{0};

        // Scratch buffers (allocated once, reused per callback)
        void setDescription(const char *format, ...);

        std::mutex m_DescriptionMutex;
        std::string m_Description{"not opened"};
        std::atomic<int> m_Restarts{0};

        std::vector<float> m_MonoBuf;
        std::vector<float> m_StereoBuf;
    };

} // soundscape
