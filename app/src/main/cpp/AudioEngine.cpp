#include "AudioEngine.h"
#include "AudioBeacon.h"
#include "GeoUtils.h"
#include "Trace.h"

#include <thread>
#include <memory>
#include <mutex>
#include <android/log.h>
#include <android/asset_manager_jni.h>
#include <jni.h>
#include <cassert>

namespace soundscape {

    const BeaconDescriptor AudioEngine::msc_BeaconDescriptors[] =
            {
                    {
                            "Original",
                            2,
                            {
                                    {"file:///android_asset/Sounds/Classic_OnAxis.wav",      22.5},
                                    {"file:///android_asset/Sounds/Classic_OffAxis.wav",    180.0},
                            }
                    },
                    {
                            "Current",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Current_A+.wav",          15.0},
                                    {"file:///android_asset/Sounds/Current_A.wav",          55.0},
                                    {"file:///android_asset/Sounds/Current_B.wav",               125.0},
                                    {"file:///android_asset/Sounds/Current_Behind.wav", 180.0},
                            }
                    },
                    {
                            "Tactile",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Tactile_OnAxis.wav",      15.0},
                                    {"file:///android_asset/Sounds/Tactile_OffAxis.wav",    125.0},
                                    {"file:///android_asset/Sounds/Tactile_Behind.wav",          180.0}
                            }
                    },
                    {
                            "Flare",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Flare_A+.wav",            15.0},
                                    {"file:///android_asset/Sounds/Flare_A.wav",            55.0},
                                    {"file:///android_asset/Sounds/Flare_B.wav",                 125.0},
                                    {"file:///android_asset/Sounds/Flare_Behind.wav",   180.0}
                            }
                    },
                    {
                            "Shimmer",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Shimmer_A+.wav",          15.0},
                                    {"file:///android_asset/Sounds/Shimmer_A.wav",          55.0},
                                    {"file:///android_asset/Sounds/Shimmer_B.wav",               125.0},
                                    {"file:///android_asset/Sounds/Shimmer_Behind.wav", 180.0}
                            }
                    },
                    {
                            "Ping",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Ping_A+.wav",             15.0},
                                    {"file:///android_asset/Sounds/Ping_A.wav",             55.0},
                                    {"file:///android_asset/Sounds/Ping_B.wav",                  125.0},
                                    {"file:///android_asset/Sounds/Tactile_Behind.wav", 180.0}
                            }
                    },
                    {
                            "Drop",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Drop_A+.wav",             15.0},
                                    {"file:///android_asset/Sounds/Drop_A.wav",             55.0},
                                    {"file:///android_asset/Sounds/Drop_Behind.wav",             180.0}
                            }
                    },
                    {
                            "Signal",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Signal_A+.wav",           15.0},
                                    {"file:///android_asset/Sounds/Signal_A.wav",           55.0},
                                    {"file:///android_asset/Sounds/Drop_Behind.wav",             180.0}
                            }
                    },
                    {
                            "Signal Slow",
                            12,
                            {
                                    {"file:///android_asset/Sounds/Signal_Slow_A+.wav",      15.0},
                                    {"file:///android_asset/Sounds/Signal_Slow_A.wav",      55.0},
                                    {"file:///android_asset/Sounds/Signal_Slow_Behind.wav",      180.0}
                            }
                    },
                    {
                            "Signal Very Slow",
                            18,
                            {
                                    {"file:///android_asset/Sounds/Signal_Very_Slow_A+.wav", 15.0},
                                    {"file:///android_asset/Sounds/Signal_Very_Slow_A.wav", 55.0},
                                    {"file:///android_asset/Sounds/Signal_Very_Slow_Behind.wav", 180.0}
                            },
                    },
                    {
                            "Mallet",
                            6,
                            {
                                    {"file:///android_asset/Sounds/Mallet_A+.wav",           15.0},
                                    {"file:///android_asset/Sounds/Mallet_A.wav",           55.0},
                                    {"file:///android_asset/Sounds/Mallet_Behind.wav",           180.0}
                            }
                    },
                    {
                            "Mallet Slow",
                            12,
                            {
                                    {"file:///android_asset/Sounds/Mallet_Slow_A+.wav",      15.0},
                                    {"file:///android_asset/Sounds/Mallet_Slow_A.wav",      55.0},
                                    {"file:///android_asset/Sounds/Mallet_Slow_Behind.wav",      180.0}
                            }
                    },
                    {
                            "Mallet Very Slow",
                            18,
                            {
                                    {"file:///android_asset/Sounds/Mallet_Very_Slow_A+.wav", 15.0},
                                    {"file:///android_asset/Sounds/Mallet_Very_Slow_A.wav", 55.0},
                                    {"file:///android_asset/Sounds/Mallet_Very_Slow_Behind.wav", 180.0}
                            }
                    }
            };

    AudioEngine::AudioEngine(AAssetManager *assetManager) noexcept
            : m_pAssetManager(assetManager),
              m_BeaconTypeIndex(1) {

        SUPPORT_LOG("AudioEngine: created %p", this);

        // Create and start the audio mixer (Oboe + Steam Audio)
        m_pMixer = std::make_unique<AudioMixer>();
        if (!m_pMixer->start()) {
            SUPPORT_LOG("AudioEngine: mixer failed to start, there will be no audio output");
        }
    }

    AudioEngine::~AudioEngine() {

        TRACE("%s %p", __FUNCTION__, this);

        {
            std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);

            // Clear the queued up audio
            ClearQueue();

            // Deleting the PositionedAudio calls RemoveBeacon which removes it from m_Beacons
            while (!m_Beacons.empty()) {
                delete *m_Beacons.begin();
            }
        }

        // Stop the mixer after all sources are removed
        if (m_pMixer) {
            m_pMixer->stop();
        }

        SUPPORT_LOG("AudioEngine: destroyed %p", this);

        // We rely on clearBeaconEventsListener having been called prior to this call
        assert(m_pJvm == nullptr);
        assert(m_jBeaconListener == nullptr);
    }

    void AudioEngine::SetBeaconEventsListener(JNIEnv *env, jobject listener_obj) {
        // Store the JavaVM pointer
        if (env->GetJavaVM(&m_pJvm) != JNI_OK) {
            TRACE("AudioEngine::SetBeaconEventsListener - Failed to get JavaVM");
            m_pJvm = nullptr;
            return;
        }

        if (m_jBeaconListener != nullptr) {
            env->DeleteGlobalRef(m_jBeaconListener);
            m_jBeaconListener = nullptr;
        }
        m_jBeaconListener = env->NewGlobalRef(listener_obj);
        if (m_jBeaconListener == nullptr) {
            TRACE("AudioEngine::SetBeaconEventsListener - Failed to create global ref for listener");
            return;
        }

        jclass listener_class = env->GetObjectClass(m_jBeaconListener);
        if (listener_class == nullptr) {
            TRACE("AudioEngine::SetBeaconEventsListener - Failed to get listener class");
            env->DeleteGlobalRef(m_jBeaconListener);
            m_jBeaconListener = nullptr;
            return;
        }

        m_jMethodId_onAllBeaconsCleared = env->GetMethodID(listener_class, "onAllBeaconsCleared",
                                                           "()V");
        if (m_jMethodId_onAllBeaconsCleared == nullptr) {
            TRACE("AudioEngine::SetBeaconEventsListener - Failed to get method ID for onAllBeaconsCleared");
            env->DeleteGlobalRef(m_jBeaconListener);
            m_jBeaconListener = nullptr;
            return;
        }
        m_jMethodId_onQueueStalled = env->GetMethodID(listener_class, "onQueueStalled", "()V");
        if (m_jMethodId_onQueueStalled == nullptr) {
            // Without it a stalled queue is still cleared here, just not in the TTS service.
            env->ExceptionClear();
            TRACE("AudioEngine::SetBeaconEventsListener - Failed to get method ID for onQueueStalled");
        }
        TRACE("AudioEngine::SetBeaconEventsListener - Successfully set up listener.");
    }

    void AudioEngine::ClearBeaconEventsListener(JNIEnv *env) {
        if (m_jBeaconListener != nullptr) {
            env->DeleteGlobalRef(m_jBeaconListener);
            m_jBeaconListener = nullptr;
            m_pJvm = nullptr;
            m_jMethodId_onAllBeaconsCleared = nullptr;
            m_jMethodId_onQueueStalled = nullptr;
            TRACE("AudioEngine::ClearBeaconEventsListener - Listener cleared.");
        }
    }

    void AudioEngine::CallListener(jmethodID method, const char *name, int line) {
        if (m_pJvm == nullptr || m_jBeaconListener == nullptr || method == nullptr) {
            TRACE("%s: JNI listener not set up, cannot notify Kotlin.", name);
            return;
        }

        JNIEnv *env;
        bool didAttach = false;
        int getEnvStat = m_pJvm->GetEnv(reinterpret_cast<void **>(&env), JNI_VERSION_1_6);

        if (getEnvStat == JNI_EDETACHED) {
            if (m_pJvm->AttachCurrentThread(&env, nullptr) != 0) {
                TRACE("%s: Failed to attach current thread to JVM", name);
                return;
            }
            didAttach = true;
        } else if (getEnvStat == JNI_EVERSION) {
            TRACE("%s: JNI version not supported", name);
            return;
        } else if (getEnvStat == JNI_OK) {
            // Already attached
        }

        env->CallVoidMethod(m_jBeaconListener, method);

        if (env->ExceptionCheck()) {
            TRACE("%s: Exception occurred calling Kotlin method", name);
            env->ExceptionDescribe();
            env->ExceptionClear();
        }

        if (didAttach) {
            m_pJvm->DetachCurrentThread();
        }
        TRACE("%s from %d: Kotlin notified.", name, line);
    }

    void AudioEngine::NotifyAllBeaconsCleared(int line) {
        CallListener(m_jMethodId_onAllBeaconsCleared, "NotifyAllBeaconsCleared", line);
    }

    void AudioEngine::NotifyQueueStalled(int line) {
        CallListener(m_jMethodId_onQueueStalled, "NotifyQueueStalled", line);
    }

    void
    AudioEngine::BeaconDestroyed() {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        if (m_Beacons.empty() && m_QueuedBeacons.empty()) {
            NotifyAllBeaconsCleared(__LINE__);
        }
    }

    void
    AudioEngine::UpdateGeometry(double listenerLatitude, double listenerLongitude,
                                double listenerHeading, bool focusGained, bool duckingAllowed,
                                double proximityNear) {

        if (listenerHeading > 10000.0)
            listenerHeading = NAN;

        // Volume control via mixer
        if (m_pMixer) {
            if (focusGained) {
                m_pMixer->setSpeechVolume(1.0f);
                if (isnan(listenerHeading)) {
                    m_pMixer->setBeaconVolume(0.2f);
                } else {
                    m_pMixer->setBeaconVolume(1.0f);
                }
            } else {
                if (duckingAllowed) {
                    m_pMixer->setBeaconVolume(0.1f);
                    m_pMixer->setSpeechVolume(0.2f);
                } else {
                    m_pMixer->setBeaconVolume(0.0f);
                    m_pMixer->setSpeechVolume(0.0f);
                }
            }
        }

        // store pos for next time
        m_LastLatitude = listenerLatitude;
        m_LastLongitude = listenerLongitude;
        m_LastHeading = listenerHeading;

        {
            std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);

            bool wasEmpty = m_Beacons.empty();

            auto it = m_Beacons.begin();
            bool start_next = false;
            while (it != m_Beacons.end()) {
                if ((*it)->IsEof()) {
                    if (*m_QueuedBeacons.begin() == *it) {
                        m_QueuedBeacons.pop_front();
                        start_next = true;
                        m_QueuedBeaconPlaying = false;
                    }

                    auto id = (long long) *it;
                    delete *it;
                    it = m_Beacons.begin();
                    Eof(id);
                    continue;
                }

                (*it)->UpdateGeometry(listenerLatitude, listenerLongitude,
                                      listenerHeading, listenerLatitude, listenerLongitude,
                                      proximityNear);
                ++it;
            }
            ClearStalledQueue();
            if (!m_QueuedBeacons.empty()) {
                auto queued_beacon = *m_QueuedBeacons.begin();
                if (start_next && queued_beacon->CanStart()) {
                    m_Beacons.insert(queued_beacon);
                    queued_beacon->PlayNow();
                    m_QueuedBeaconPlaying = true;
                } else if (!m_QueuedBeaconPlaying) {
                    if (queued_beacon->CanStart()) {
                        m_Beacons.insert(queued_beacon);
                        queued_beacon->PlayNow();
                        m_QueuedBeaconPlaying = true;
                    }
                }
            }

            if (m_Beacons.empty() && !wasEmpty && m_QueuedBeacons.empty()) {
                NotifyAllBeaconsCleared(__LINE__);
            }
        }
    }

    void AudioEngine::SetBeaconType(int beaconType) {
        if (beaconType < (sizeof(msc_BeaconDescriptors) / sizeof(BeaconDescriptor))) {
            m_BeaconTypeIndex = beaconType;
            return;
        }
        TRACE("BeaconType failed, invalid type: %d", beaconType);
    }

    const BeaconDescriptor *AudioEngine::GetBeaconDescriptor() const {
        return &msc_BeaconDescriptors[m_BeaconTypeIndex];
    }

    void AudioEngine::ClearQueue() {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        TRACE("ClearQueue %zu + %zu", m_Beacons.size(), m_QueuedBeacons.size());
        for (const auto &queued_beacon: m_QueuedBeacons) {
            delete queued_beacon;
        }
        m_QueuedBeacons.clear();
        m_QueuedBeaconPlaying = false;
    }

    // Normal speech starts within about a second of being queued (1.3 s at worst in a field log).
    // The timeout only runs while the item is at the head of the queue with nothing playing.
    static constexpr auto QUEUE_HEAD_START_TIMEOUT = std::chrono::seconds(10);

    // Clears the whole queue if its head has waited too long for the TTS engine to start it. The
    // utterance may still be held in the system TTS service, which runs one queue for every app,
    // and then everything queued behind it would stall too. So rather than drop just the head,
    // this does what a button press does: clear the queue here, and have Kotlin stop the TTS
    // service's speech for this app.
    void AudioEngine::ClearStalledQueue() {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        if (m_QueuedBeaconPlaying || m_QueuedBeacons.empty()) {
            m_WaitingHeadHandle = 0;
            return;
        }
        auto head = m_QueuedBeacons.front();
        if (head->CanStart()) {
            m_WaitingHeadHandle = 0;
            return;
        }
        auto now = std::chrono::steady_clock::now();
        if (head->m_Handle != m_WaitingHeadHandle) {
            m_WaitingHeadHandle = head->m_Handle;
            m_WaitingHeadSince = now;
            return;
        }
        if (now - m_WaitingHeadSince < QUEUE_HEAD_START_TIMEOUT)
            return;

        SUPPORT_LOG("Queue start timeout: clearing %zu queued, as the TTS engine didn't begin "
                    "speech %s within %llds", m_QueuedBeacons.size(), head->m_UtteranceId.c_str(),
                    static_cast<long long>(QUEUE_HEAD_START_TIMEOUT.count()));
        m_WaitingHeadHandle = 0;
        // Nothing in the queue has started (m_QueuedBeaconPlaying is false), so none of it is in
        // m_Beacons and ClearQueue deletes it all.
        for (auto queued: m_QueuedBeacons) {
            queued->Abandon();
        }
        ClearQueue();
        if (m_Beacons.empty()) {
            NotifyAllBeaconsCleared(__LINE__);
        }
        NotifyQueueStalled(__LINE__);
    }

    unsigned int AudioEngine::GetQueueDepth() {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        return m_QueuedBeacons.size();
    }

    bool AudioEngine::IsHandleActive(uint64_t handle) {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        for (const auto &queued: m_QueuedBeacons) {
            if (queued->m_Handle == handle) return true;
        }
        for (const auto &beacon: m_Beacons) {
            if (beacon->m_Handle == handle) return true;
        }
        return false;
    }

    void AudioEngine::UpdateAudioConfig(std::string &utterance_id,
                                        int sample_rate,
                                        int audio_format,
                                        int channel_count) {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        for (const auto &queued_beacon: m_QueuedBeacons) {
            if (queued_beacon->m_UtteranceId == utterance_id) {
                queued_beacon->UpdateAudioConfig(sample_rate, audio_format, channel_count);
            }
        }
    }

    uint64_t AudioEngine::AddBeacon(PositionedAudio *beacon, bool queued) {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        if (queued) {
            if (m_QueuedBeacons.empty() && beacon->CanStart()) {
                TRACE("First beacon in queue - PlayNow");
                beacon->PlayNow();
                m_Beacons.insert(beacon);
                m_QueuedBeaconPlaying = true;
            }
            m_QueuedBeacons.push_back(beacon);
        } else {
            beacon->Mute(m_BeaconMute);
            m_Beacons.insert(beacon);
            TRACE("AddBeacon -> %zu beacons", m_Beacons.size());
        }
        return beacon->m_Handle;
    }

    void AudioEngine::RemoveBeacon(PositionedAudio *beacon) {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        m_Beacons.erase(beacon);
    }

    bool AudioEngine::ToggleBeaconMute() {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        bool mute = !m_BeaconMute;
        SetBeaconMute(mute);
        return mute;
    }

    void AudioEngine::SetBeaconMute(bool mute) {
        std::lock_guard<std::recursive_mutex> guard(m_BeaconsMutex);
        m_BeaconMute = mute;
        for (const auto &beacon: m_Beacons) {
            beacon->Mute(m_BeaconMute);
        }
    }

    void AudioEngine::Eof(long long id) {
        // This could be used to generate callbacks to the kotlin code
        // to indicate that some audio has finished.
    }

} // soundscape

extern "C"
JNIEXPORT jlong JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_create(JNIEnv *env MAYBE_UNUSED,
                                                                    jobject thiz MAYBE_UNUSED,
                                                                    jobject asset_manager) {
    AAssetManager *mgr = AAssetManager_fromJava(env, asset_manager);
    if (!mgr) {
        SUPPORT_LOG("Failed to get AAssetManager from Java");
        return 0;
    }

    auto ae = std::make_unique<soundscape::AudioEngine>(mgr);

    if (not ae) {
        SUPPORT_LOG("Failed to create audio engine");
        ae.reset(nullptr);
    }

    return reinterpret_cast<jlong>(ae.release());
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_destroy(JNIEnv *env MAYBE_UNUSED,
                                                                     jobject thiz MAYBE_UNUSED,
                                                                     jlong engine_handle) {
    auto *ae =
            reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    delete ae;
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_updateGeometry(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jdouble latitude,
        jdouble longitude,
        jdouble heading,
        jboolean focus_gained,
        jboolean ducking_allowed,
        jdouble proximity_near) {
    auto *ae =
            reinterpret_cast<soundscape::AudioEngine *>(engine_handle);

    if (ae) {
        ae->UpdateGeometry(
                latitude,
                longitude,
                heading,
                focus_gained,
                ducking_allowed,
                proximity_near);
    } else {
        TRACE("UpdateGeometry failed - no AudioEngine");
    }
}
extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_setBeaconType(JNIEnv *env MAYBE_UNUSED,
                                                                           jobject thiz MAYBE_UNUSED,
                                                                           jlong engine_handle,
                                                                           jstring beacon_type) {
    auto *ae =
            reinterpret_cast<soundscape::AudioEngine *>(engine_handle);

    if (ae) {
        const char *name = env->GetStringUTFChars(beacon_type, nullptr);
        std::string beacon_string(name);
        env->ReleaseStringUTFChars(beacon_type, name);

        int number_of_beacons = sizeof(soundscape::AudioEngine::msc_BeaconDescriptors) /
                                sizeof(soundscape::BeaconDescriptor);
        for (auto beacon = 0; beacon < number_of_beacons; ++beacon) {
            if (beacon_string == soundscape::AudioEngine::msc_BeaconDescriptors[beacon].m_Name)
                ae->SetBeaconType(beacon);
        }
    } else {
        TRACE("SetBeaconType failed - no AudioEngine");
    }
}

extern "C"
JNIEXPORT jobjectArray JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_getListOfBeacons(JNIEnv *env,
                                                                              jobject thiz MAYBE_UNUSED) {

    jobjectArray array_to_return;

    int number_of_beacons = sizeof(soundscape::AudioEngine::msc_BeaconDescriptors) /
                            sizeof(soundscape::BeaconDescriptor);
    array_to_return = (jobjectArray) env->NewObjectArray(number_of_beacons,
                                                         env->FindClass("java/lang/String"),
                                                         nullptr);
    for (auto beacon = 0; beacon < number_of_beacons; ++beacon) {
        env->SetObjectArrayElement(array_to_return, beacon, env->NewStringUTF(
                soundscape::AudioEngine::msc_BeaconDescriptors[beacon].m_Name.c_str()));
    }

    return (array_to_return);
}

extern "C"
JNIEXPORT jlong JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_createNativeBeacon(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jint audio_type,
        jboolean heading_only,
        jdouble latitude,
        jdouble longitude,
        jdouble heading) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {

        auto beacon = std::make_unique<soundscape::BeaconWithProximity>(
                ae,
                soundscape::PositioningMode(
                        static_cast<soundscape::PositioningMode::AudioType>(audio_type),
                        soundscape::PositioningMode::HEADING,
                        latitude,
                        longitude,
                        heading
                ),
                heading_only
        );
        if (not beacon) {
            SUPPORT_LOG("Failed to create audio beacon");
            beacon.reset(nullptr);
        }
        return reinterpret_cast<jlong>(beacon.release());
    }
    return 0L;
}

extern "C"
JNIEXPORT jlong JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_getQueueDepth(JNIEnv *env MAYBE_UNUSED,
                                                                           jobject thiz MAYBE_UNUSED,
                                                                           jlong engine_handle) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {

        return static_cast<jlong>(ae->GetQueueDepth());
    }
    return 0L;
}

extern "C"
JNIEXPORT jstring JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_describeAudioStream(
        JNIEnv *env,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    std::string description = "no audio engine";
    if (ae && ae->GetMixer())
        description = ae->GetMixer()->describe();
    return env->NewStringUTF(description.c_str());
}

extern "C"
JNIEXPORT jboolean JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_isHandleActive(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jlong handle) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        return ae->IsHandleActive(static_cast<uint64_t>(handle)) ? JNI_TRUE : JNI_FALSE;
    }
    return JNI_FALSE;
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_destroyNativeBeacon(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong beacon_handle) {
    auto beacon = reinterpret_cast<soundscape::BeaconWithProximity *>(beacon_handle);
    auto ae = beacon->m_HeadingBeacon.m_pEngine;
    delete beacon;
    if (ae) {
        ae->BeaconDestroyed();
    }
}

extern "C"
JNIEXPORT jboolean JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_toggleNativeBeaconMute(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        return ae->ToggleBeaconMute();
    }
    return false;
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_setNativeBeaconMute(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jboolean muted) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        ae->SetBeaconMute(muted);
    }
}

extern "C"
JNIEXPORT jlong JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_createNativeTextToSpeech(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jint mode,
        jdouble latitude,
        jdouble longitude,
        jdouble heading,
        jint tts_socket,
        jstring utterance_id) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {

        const char *id = env->GetStringUTFChars(utterance_id, nullptr);
        std::string id_string(id);
        env->ReleaseStringUTFChars(utterance_id, id);

        auto tts = std::make_unique<soundscape::TextToSpeech>(
                ae,
                soundscape::PositioningMode(
                        static_cast<soundscape::PositioningMode::AudioType>(mode),
                        soundscape::PositioningMode::HEADING,
                        latitude,
                        longitude,
                        heading),
                tts_socket,
                id_string
        );
        if (not tts) {
            SUPPORT_LOG("Failed to create text to speech");
            tts.reset(nullptr);
            return 0L;
        }
        auto handle = tts->m_Handle;
        tts.release();
        return static_cast<jlong>(handle);
    }
    return 0L;
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_clearNativeTextToSpeechQueue(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle) {

    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        ae->ClearQueue();
    }
}

extern "C"
JNIEXPORT jlong JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_createNativeEarcon(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jstring earcon_asset,
        jint mode,
        jdouble latitude,
        jdouble longitude,
        jdouble heading) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        const char *asset = env->GetStringUTFChars(earcon_asset, nullptr);
        std::string earcon_string(asset);
        env->ReleaseStringUTFChars(earcon_asset, asset);

        auto earcon = std::make_unique<soundscape::Earcon>(
                ae,
                asset,
                soundscape::PositioningMode(
                        static_cast<soundscape::PositioningMode::AudioType>(mode),
                        soundscape::PositioningMode::HEADING,
                        latitude,
                        longitude,
                        heading
                )
        );
        if (not earcon) {
            SUPPORT_LOG("Failed to create Earcon");
            earcon.reset(nullptr);
            return 0L;
        }
        auto handle = earcon->m_Handle;
        earcon.release();
        return static_cast<jlong>(handle);
    }
    return 0L;
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_setBeaconEventsListener(
        JNIEnv *env,
        jobject thiz, /* this is the NativeAudioEngine instance from Kotlin */
        jlong engine_handle) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        ae->SetBeaconEventsListener(env, thiz); // Pass 'thiz' as the listener object
    }
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_clearBeaconEventsListener(
        JNIEnv *env,
        jobject thiz, /* unused here but part of JNI signature for non-static native methods */
        jlong engine_handle) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        ae->ClearBeaconEventsListener(env);
    }
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_setHrtfEnabled(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jboolean enabled) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        ae->SetUseHrtf(enabled);
    }
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_setSuppressRestart(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jboolean suppress) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        ae->SetSuppressRestart(suppress);
    }
}

extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_audioConfigTextToSpeech(JNIEnv *env,
                                                                                     jobject thiz,
                                                                                     jlong engine_handle,
                                                                                     jstring utterance_id,
                                                                                     jint sample_rate,
                                                                                     jint format,
                                                                                     jint channel_count) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        const char *id = env->GetStringUTFChars(utterance_id, nullptr);
        std::string id_string(id);
        env->ReleaseStringUTFChars(utterance_id, id);

        ae->UpdateAudioConfig(id_string, sample_rate, format, channel_count);
    }
}

#ifdef SOUNDSCAPE_TEST_HOOKS
// Debug builds only: see AudioMixer::simulateDisconnect. A release build has no such symbol, so
// calling NativeAudioEngine.simulateDisconnectForTest there throws UnsatisfiedLinkError.
extern "C"
JNIEXPORT void JNICALL
Java_org_scottishtecharmy_soundscape_audio_NativeAudioEngine_simulateDisconnect(
        JNIEnv *env MAYBE_UNUSED,
        jobject thiz MAYBE_UNUSED,
        jlong engine_handle,
        jint delay_us) {
    auto *ae = reinterpret_cast<soundscape::AudioEngine *>(engine_handle);
    if (ae) {
        ae->SimulateDisconnect(delay_us);
    }
}
#endif
