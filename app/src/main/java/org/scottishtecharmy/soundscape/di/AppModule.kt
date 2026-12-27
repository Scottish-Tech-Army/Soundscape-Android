package org.scottishtecharmy.soundscape.di

import androidx.preference.PreferenceManager
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.scottishtecharmy.soundscape.SoundscapeIntents
import org.scottishtecharmy.soundscape.SoundscapeServiceConnection
import org.scottishtecharmy.soundscape.audio.AudioTour
import org.scottishtecharmy.soundscape.audio.AudioTourHost
import org.scottishtecharmy.soundscape.audio.NativeAudioEngine
import org.scottishtecharmy.soundscape.database.local.MarkersAndRoutesDatabaseProvider
import org.scottishtecharmy.soundscape.intents.IntentEventBus
import org.scottishtecharmy.soundscape.preferences.AndroidPreferencesProvider
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.screens.home.HomeViewModel
import org.scottishtecharmy.soundscape.screens.home.Navigator
import org.scottishtecharmy.soundscape.screens.onboarding.AudioOnboardingViewModel
import org.scottishtecharmy.soundscape.screens.onboarding.accessibility.AccessibilityOnboardingViewModel
import org.scottishtecharmy.soundscape.screens.onboarding.offlinestorage.OffscreenStorageOnboardingViewModel
import org.scottishtecharmy.soundscape.services.ServiceConnection
import org.scottishtecharmy.soundscape.utils.AndroidMarkersAndRoutesIo
import org.scottishtecharmy.soundscape.utils.AndroidOfflineMapExporter
import org.scottishtecharmy.soundscape.utils.AndroidOfflineMapImporter
import org.scottishtecharmy.soundscape.network.OfflineMapManager
import org.scottishtecharmy.soundscape.utils.createAndroidOfflineMapManager
import org.scottishtecharmy.soundscape.utils.MarkersAndRoutesIo
import org.scottishtecharmy.soundscape.viewmodels.SettingsViewModel

val appModule = module {

    single {
        val audioEngine = NativeAudioEngine()
        audioEngine.initialize(androidContext())
        audioEngine
    }

    single { Navigator() }

    single { MarkersAndRoutesDatabaseProvider.getInstance(androidContext()) }

    single { get<org.scottishtecharmy.soundscape.database.local.MarkersAndRoutesDatabase>().routeDao() }

    single<PreferencesProvider> {
        AndroidPreferencesProvider(PreferenceManager.getDefaultSharedPreferences(androidContext()))
    }

    single { SoundscapeServiceConnection() }
    // Expose the multiplatform ServiceConnection interface so commonMain
    // ViewModels can be constructed by Koin without going via the
    // platform-specific SoundscapeServiceConnection type.
    single<ServiceConnection> { get<SoundscapeServiceConnection>() }

    single {
        val connection = get<SoundscapeServiceConnection>()
        AudioTour(object : AudioTourHost {
            override fun isAudioEngineBusy(): Boolean =
                connection.soundscapeService?.isAudioEngineBusy() ?: false

            override fun clearTextToSpeechQueue() {
                connection.soundscapeService?.clearTextToSpeechQueue()
            }
        })
    }

    single { IntentEventBus() }
    single {
        SoundscapeIntents(
            bus = get(),
            importOfflineMap = { uri -> get<AndroidOfflineMapImporter>().importUri(uri) },
        )
    }

    // ViewModels — only the ones still injected via Koin in Android-only
    // composables. Shared per-screen ViewModels are constructed by SharedNavGraph
    // via the createXxxViewModel factories in AppCallbacks.
    viewModelOf(::HomeViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::AccessibilityOnboardingViewModel)
    viewModelOf(::AudioOnboardingViewModel)
    viewModelOf(::OffscreenStorageOnboardingViewModel)

    single<OfflineMapManager> { createAndroidOfflineMapManager(androidContext(), get()) }
    single { AndroidOfflineMapImporter(androidContext(), get()) }
    single { AndroidOfflineMapExporter(androidContext(), get()) }

    single { AndroidMarkersAndRoutesIo(androidContext()) }
    single<MarkersAndRoutesIo> { get<AndroidMarkersAndRoutesIo>() }
}
