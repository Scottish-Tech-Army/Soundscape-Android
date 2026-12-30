package org.scottishtecharmy.soundscape.audio

import android.app.Application
import android.content.ComponentName
import android.content.Context
import android.content.IntentFilter
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.provider.Settings
import android.speech.tts.TextToSpeech
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class)
class SpeechEngineNameTest {
    private val context = ApplicationProvider.getApplicationContext<Context>()

    private fun install(engine: String, label: String, system: Boolean) {
        val packages = shadowOf(context.packageManager)
        packages.installPackage(
            PackageInfo().apply {
                packageName = engine
                applicationInfo = ApplicationInfo().apply {
                    packageName = engine
                    name = label
                    nonLocalizedLabel = label
                    flags = ApplicationInfo.FLAG_INSTALLED or
                        if (system) ApplicationInfo.FLAG_SYSTEM else 0
                }
            }
        )
        val service = ComponentName(engine, "$engine.Service")
        packages.addServiceIfNotPresent(service)
        packages.addIntentFilterForService(
            service,
            IntentFilter(TextToSpeech.Engine.INTENT_ACTION_TTS_SERVICE),
        )
    }

    @Test
    fun thePhonesOwnEngineIsNamedWhenNoneWasEverChosen() {
        install("com.example.added", "Added engine", system = false)
        install("com.example.system", "System engine", system = true)
        assertEquals("System engine", speechEngineName(context))
    }

    @Test
    fun theEngineChosenForThePhoneIsNamed() {
        install("com.example.added", "Added engine", system = false)
        install("com.example.system", "System engine", system = true)
        Settings.Secure.putString(
            context.contentResolver,
            Settings.Secure.TTS_DEFAULT_SYNTH,
            "com.example.added",
        )
        assertEquals("Added engine", speechEngineName(context))
    }

    @Test
    fun nothingIsNamedWithoutAnEngine() {
        assertNull(speechEngineName(context))
    }
}
