package org.scottishtecharmy.soundscape

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.assertHasNoClickAction
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.scottishtecharmy.soundscape.navigation.SharedRoutes
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SharedTroubleshootingScreen
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheck
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheckKind
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.SystemCheckStatus
import org.scottishtecharmy.soundscape.screens.home.home.SharedDrawerContent
import org.scottishtecharmy.soundscape.screens.home.home.SharedHomeTopAppBar
import org.scottishtecharmy.soundscape.screens.home.home.SleepScreenState
import org.scottishtecharmy.soundscape.screens.home.home.StreetPreviewFunctions
import org.scottishtecharmy.soundscape.screens.home.home.WakeButtons
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.LocationWarningDialog
import org.scottishtecharmy.soundscape.screens.home.troubleshooting.rememberLocationWarningState
import org.scottishtecharmy.soundscape.ui.theme.SoundscapeTheme

/**
 * The test tags that the test farm gets back to Home by. Its phones run in any language, so it
 * can't find these buttons by their labels.
 */
@RunWith(RobolectricTestRunner::class)
// As in HomeScreenTextFitTest. In Chinese, so that nothing here can depend on English text.
@Config(qualifiers = "zh-rCN-w360dp-h640dp-xhdpi", sdk = [35], application = Application::class)
class TestTagsTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun show(content: @Composable () -> Unit) =
        composeRule.setContent { SoundscapeTheme { content() } }

    private fun count(tag: String) =
        composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes().size

    private fun showDrawer(tutorialRunning: Boolean, toggleTutorial: () -> Unit = {}) = show {
        SharedDrawerContent(
            onClose = {},
            onNavigate = {},
            rateSoundscape = {},
            contactSupport = {},
            offlineMaps = {},
            toggleTutorial = toggleTutorial,
            tutorialRunning = tutorialRunning,
            recordingEnabled = false,
        )
    }

    @Test
    fun streetPreviewCanBeLeft() {
        var exits = 0
        show {
            SharedHomeTopAppBar(
                onMenuClick = {},
                streetPreviewState = true,
                streetPreviewFunctions = StreetPreviewFunctions(exit = { exits++ }),
                onSleep = {},
            )
        }
        composeRule.onNodeWithTag("streetPreviewExit").assertHasClickAction().performClick()
        assertEquals(1, exits)
        assertEquals(0, count("topBarSleep"))
    }

    @Test
    fun runningTutorialHasItsOwnTag() {
        var toggles = 0
        showDrawer(tutorialRunning = true) { toggles++ }
        assertEquals(0, count("menuAudioTutorial"))
        composeRule.onNodeWithTag("menuAudioTutorialCancel").performClick()
        assertEquals(1, toggles)
    }

    @Test
    fun stoppedTutorialCannotBeCancelled() {
        showDrawer(tutorialRunning = false)
        assertEquals(1, count("menuAudioTutorial"))
        assertEquals(0, count("menuAudioTutorialCancel"))
    }

    @Test
    fun theTwoWakeButtonsAreToldApart() {
        show {
            WakeButtons(
                wakeUpNowOnClick = {},
                wakeOnLeaveOnClick = {},
                sleepScreenState = SleepScreenState.Sleeping,
            )
        }
        assertEquals(1, count("sleepWakeUpNow"))
        assertEquals(1, count("sleepWakeOnLeave"))
    }

    @Test
    fun troubleshootingIsInTheMenu() {
        var destination = ""
        show {
            SharedDrawerContent(
                onClose = {},
                onNavigate = { destination = it },
                rateSoundscape = {},
                contactSupport = {},
                offlineMaps = {},
                toggleTutorial = {},
                tutorialRunning = false,
                recordingEnabled = false,
            )
        }
        composeRule.onNodeWithTag("menuTroubleshooting").performScrollTo().performClick()
        assertEquals(SharedRoutes.TROUBLESHOOTING, destination)
    }

    private fun showTroubleshooting(
        checks: List<SystemCheck> = emptyList(),
        onCheckAudio: suspend (String) -> Boolean = { true },
        onResetSettings: () -> Unit = {},
    ) = show {
        SharedTroubleshootingScreen(
            onNavigateUp = {},
            getSystemChecks = { checks },
            locationAccuracy = 5f,
            getMediaVolumePercent = { 50 },
            getVoiceName = { "Samantha" },
            onCheckAudio = onCheckAudio,
            recordingEnabled = false,
            contactSupport = {},
            onResetSettings = onResetSettings,
        )
    }

    @Test
    fun onlyAProblemCanBeTapped() {
        var fixed = 0
        showTroubleshooting(
            listOf(
                SystemCheck(SystemCheckKind.LOCATION, SystemCheckStatus.NOT_ALLOWED) { fixed++ },
                SystemCheck(SystemCheckKind.NOTIFICATIONS, SystemCheckStatus.OK) {},
            )
        )
        composeRule.onNodeWithTag("troubleshootingCheckLOCATION").performClick()
        assertEquals(1, fixed)
        composeRule.onNodeWithTag("troubleshootingCheckNOTIFICATIONS").assertHasNoClickAction()
    }

    @Test
    fun audioThatCannotPlayIsReported() {
        showTroubleshooting(onCheckAudio = { false })
        assertEquals(0, count("troubleshootingAudioFailed"))
        composeRule.onNodeWithTag("troubleshootingCheckAudio").performScrollTo().performClick()
        assertEquals(1, count("troubleshootingAudioFailed"))
    }

    @Test
    fun theVoiceIsNamed() {
        showTroubleshooting()
        composeRule.onNodeWithTag("troubleshootingVoice").assertTextContains("Samantha", substring = true)
    }

    @Test
    fun accuracyIsNotShownOnceLocationIsOff() {
        var status by mutableStateOf(SystemCheckStatus.OK)
        composeRule.mainClock.autoAdvance = false
        show {
            SharedTroubleshootingScreen(
                onNavigateUp = {},
                getSystemChecks = { listOf(SystemCheck(SystemCheckKind.LOCATION_SERVICES, status) {}) },
                locationAccuracy = 5f,
                getMediaVolumePercent = { 50 },
                getVoiceName = { null },
                onCheckAudio = { true },
                recordingEnabled = false,
                contactSupport = {},
                onResetSettings = null,
            )
        }
        composeRule.onNodeWithTag("troubleshootingGpsAccuracy").assertTextContains("5", substring = true)
        status = SystemCheckStatus.NOT_ALLOWED
        composeRule.mainClock.advanceTimeBy(2000)
        val text = composeRule.onNodeWithTag("troubleshootingGpsAccuracy").fetchSemanticsNode()
            .config[SemanticsProperties.Text].joinToString()
        assertFalse(text, "5" in text)
    }

    /** What the app does with the warning: shown when it interrupts, until it is answered. */
    private fun showLocationWarning(
        getSystemChecks: () -> List<SystemCheck>,
        spoken: MutableList<String> = mutableListOf(),
    ) {
        composeRule.mainClock.autoAdvance = false
        show {
            val state = rememberLocationWarningState(getSystemChecks)
            state.problem?.takeIf { state.shouldInterrupt }?.let {
                LocationWarningDialog(
                    problem = it,
                    speak = { text -> spoken += text },
                    onTroubleshoot = {},
                    onDismiss = { state.answer() },
                )
            }
        }
    }

    @Test
    fun aLocationProblemInterruptsOnceAndIsSpoken() {
        val spoken = mutableListOf<String>()
        showLocationWarning(
            { listOf(SystemCheck(SystemCheckKind.LOCATION, SystemCheckStatus.NOT_ALLOWED) {}) },
            spoken,
        )
        // Left alone at first, in case the system is about to ask for the permission itself
        composeRule.mainClock.advanceTimeBy(1000)
        assertEquals(0, count("locationWarningText"))
        composeRule.mainClock.advanceTimeBy(1000)
        assertEquals(1, count("locationWarningText"))
        assertEquals(1, spoken.size)

        composeRule.onNodeWithTag("locationWarningDismiss").performClick()
        composeRule.mainClock.advanceTimeBy(10_000)
        assertEquals(0, count("locationWarningText"))
        assertEquals(1, spoken.size)
    }

    @Test
    fun theWarningGoesWhenTheProblemIsPutRight() {
        var status = SystemCheckStatus.NOT_ALLOWED
        showLocationWarning({ listOf(SystemCheck(SystemCheckKind.LOCATION_SERVICES, status) {}) })
        composeRule.mainClock.advanceTimeBy(2000)
        assertEquals(1, count("locationWarningText"))
        status = SystemCheckStatus.OK
        composeRule.mainClock.advanceTimeBy(3000)
        assertEquals(0, count("locationWarningText"))
    }

    @Test
    fun resettingSettingsHasToBeConfirmed() {
        var resets = 0
        showTroubleshooting(onResetSettings = { resets++ })
        composeRule.onNodeWithTag("settingsReset").performScrollTo().performClick()
        assertEquals(0, resets)
        composeRule.onNodeWithTag("settingsResetConfirm").performClick()
        assertEquals(1, resets)
    }
}
