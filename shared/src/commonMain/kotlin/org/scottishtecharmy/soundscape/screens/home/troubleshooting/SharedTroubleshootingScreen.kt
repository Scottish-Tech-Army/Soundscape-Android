package org.scottishtecharmy.soundscape.screens.home.troubleshooting

import org.scottishtecharmy.soundscape.i18n.resolveGrammarMarkers
import org.scottishtecharmy.soundscape.i18n.protectName
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.platform.testTagsAsResourceId
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.general_alert_cancel
import org.scottishtecharmy.soundscape.resources.help_gps_accuracy_page_title
import org.scottishtecharmy.soundscape.resources.menu_contact_support
import org.scottishtecharmy.soundscape.resources.menu_troubleshooting
import org.scottishtecharmy.soundscape.resources.settings_reset_button
import org.scottishtecharmy.soundscape.resources.settings_reset_button_hint
import org.scottishtecharmy.soundscape.resources.settings_reset_dialog_message
import org.scottishtecharmy.soundscape.resources.settings_reset_dialog_title
import org.scottishtecharmy.soundscape.resources.troubleshooting_audio_failed
import org.scottishtecharmy.soundscape.resources.troubleshooting_audio_play
import org.scottishtecharmy.soundscape.resources.troubleshooting_audio_test_message
import org.scottishtecharmy.soundscape.resources.troubleshooting_audio_voice
import org.scottishtecharmy.soundscape.resources.troubleshooting_audio_volume
import org.scottishtecharmy.soundscape.resources.troubleshooting_audio_volume_zero
import org.scottishtecharmy.soundscape.resources.troubleshooting_check_audio
import org.scottishtecharmy.soundscape.resources.troubleshooting_permissions
import org.scottishtecharmy.soundscape.resources.ui_continue
import org.scottishtecharmy.soundscape.screens.StartsSpeechControl
import org.scottishtecharmy.soundscape.screens.home.home.ContactSupportRecordingDialog
import org.scottishtecharmy.soundscape.screens.home.home.GpsAccuracyText
import org.scottishtecharmy.soundscape.screens.markers_routes.components.CustomAppBar
import org.scottishtecharmy.soundscape.screens.markers_routes.components.CustomButton
import org.scottishtecharmy.soundscape.screens.talkbackHint
import org.scottishtecharmy.soundscape.ui.theme.spacing

/**
 * How often to read the phone's state again. Neither platform tells the app when most of these
 * change, and the user comes back here from the Settings app to see whether what they did worked.
 */
private const val REFRESH_INTERVAL_MS = 1000L

/**
 * What to look at when Soundscape isn't working: the permissions and phone settings it needs, how
 * good the GPS is and whether it can be heard, then Contact Support and resetting the settings.
 */
@Composable
fun SharedTroubleshootingScreen(
    onNavigateUp: () -> Unit,
    getSystemChecks: () -> List<SystemCheck>,
    /** Horizontal accuracy of the current position in metres. */
    locationAccuracy: Float?,
    /** The volume Soundscape plays at, 0-100. */
    getMediaVolumePercent: () -> Int,
    /** The voice or speech engine that Soundscape speaks with, or null if it isn't known. */
    getVoiceName: () -> String?,
    /** Speaks the text, or returns false if it can't be spoken. */
    onCheckAudio: suspend (String) -> Boolean,
    recordingEnabled: Boolean,
    contactSupport: (includeRecording: Boolean) -> Unit,
    onResetSettings: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val currentGetSystemChecks by rememberUpdatedState(getSystemChecks)
    val currentGetVolume by rememberUpdatedState(getMediaVolumePercent)
    var checks by remember { mutableStateOf(getSystemChecks()) }
    var volume by remember { mutableStateOf(getMediaVolumePercent()) }
    // Not watched: changing it means leaving this screen for the settings
    val voiceName = remember { getVoiceName() }
    LaunchedEffect(Unit) {
        while (true) {
            delay(REFRESH_INTERVAL_MS)
            checks = currentGetSystemChecks()
            volume = currentGetVolume()
        }
    }

    var askAboutRecording by rememberSaveable { mutableStateOf(false) }
    if (askAboutRecording) {
        ContactSupportRecordingDialog(
            onAnswer = { include ->
                askAboutRecording = false
                contactSupport(include)
            },
            onDismiss = { askAboutRecording = false },
        )
    }

    var showResetDialog by rememberSaveable { mutableStateOf(false) }
    if (showResetDialog && onResetSettings != null) {
        ResetSettingsDialog(
            onConfirm = {
                showResetDialog = false
                onResetSettings()
            },
            onDismiss = { showResetDialog = false },
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CustomAppBar(
                title = stringResource(Res.string.menu_troubleshooting),
                onNavigateUp = onNavigateUp,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(spacing.medium),
            verticalArrangement = Arrangement.spacedBy(spacing.small),
        ) {
            SectionHeading(stringResource(Res.string.troubleshooting_permissions))
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(spacing.extraSmall))
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainer),
            ) {
                checks.forEach { check -> key(check.kind) { SystemCheckRow(check) } }
            }

            SectionHeading(stringResource(Res.string.help_gps_accuracy_page_title))
            // Not announced as it changes, unlike on its help page: it would talk over the rest
            // of the screen.
            GpsAccuracyText(
                // The last fix is kept when location is turned off, however old it gets
                accuracyMetres = locationAccuracy.takeUnless { checks.any(::stopsFixes) },
                announceChanges = false,
                modifier = Modifier.testTag("troubleshootingGpsAccuracy"),
            )

            SectionHeading(stringResource(Res.string.troubleshooting_check_audio))
            CheckAudio(volume, voiceName, onCheckAudio)

            WideButton(
                text = stringResource(Res.string.menu_contact_support),
                onClick = { if (recordingEnabled) askAboutRecording = true else contactSupport(false) },
                modifier = Modifier
                    .padding(top = spacing.medium)
                    .testTag("troubleshootingContactSupport"),
            )
            if (onResetSettings != null) {
                CustomButton(
                    onClick = { showResetDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .talkbackHint(stringResource(Res.string.settings_reset_button_hint))
                        .testTag("settingsReset"),
                    buttonColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    shape = RoundedCornerShape(spacing.small),
                    text = stringResource(Res.string.settings_reset_button),
                    textStyle = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

@Composable
private fun SectionHeading(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(top = spacing.small).semantics { heading() },
    )
}

@Composable
private fun WideButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    CustomButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(spacing.small),
        text = text,
        textStyle = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
    )
}

@Composable
private fun SystemCheckRow(check: SystemCheck) {
    val problem = check.status.isProblem
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("troubleshootingCheck${check.kind.name}")
            .semantics(mergeDescendants = true) {}
            // Nothing for a tap to do when there is no problem
            .then(if (problem) Modifier.clickable { check.fix() } else Modifier)
            .padding(spacing.medium),
        horizontalArrangement = Arrangement.spacedBy(spacing.small),
    ) {
        // The text beside it says the same thing
        Icon(
            if (problem) Icons.Default.Cancel else Icons.Default.Check,
            contentDescription = null,
            tint = if (problem) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(check.kind.title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = stringResource(systemCheckDetail(check.kind, check.status)),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            systemCheckAdvice(check.status)?.let { advice ->
                Text(
                    text = stringResource(advice),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
private fun CheckAudio(
    volumePercent: Int,
    voiceName: String?,
    onCheckAudio: suspend (String) -> Boolean,
) {
    val scope = rememberCoroutineScope()
    var checking by remember { mutableStateOf(false) }
    var failed by remember { mutableStateOf(false) }
    val testMessage = stringResource(Res.string.troubleshooting_audio_test_message)
    Text(
        text = if (volumePercent > 0) {
            stringResource(Res.string.troubleshooting_audio_volume, volumePercent)
        } else {
            stringResource(Res.string.troubleshooting_audio_volume_zero)
        },
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.testTag("troubleshootingVolume"),
    )
    if (voiceName != null) {
        Text(
            text = resolveGrammarMarkers(stringResource(Res.string.troubleshooting_audio_voice, protectName(voiceName))),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.testTag("troubleshootingVoice"),
        )
    }
    val label = stringResource(Res.string.troubleshooting_audio_play)
    val play: () -> Unit = {
        if (!checking) {
            checking = true
            failed = false
            scope.launch {
                failed = !onCheckAudio(testMessage)
                checking = false
            }
        }
    }
    StartsSpeechControl(
        label = label,
        hint = "", // The usual "Double tap to activate"
        identifier = "troubleshootingCheckAudio",
        onActivate = play,
        modifier = Modifier.fillMaxWidth(),
    ) { controlModifier ->
        WideButton(
            text = label,
            onClick = play,
            modifier = controlModifier.testTag("troubleshootingCheckAudio"),
        )
    }
    if (failed) {
        Text(
            text = stringResource(Res.string.troubleshooting_audio_failed),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier
                .semantics { liveRegion = LiveRegionMode.Polite }
                .testTag("troubleshootingAudioFailed"),
        )
    }
}

@Composable
private fun ResetSettingsDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        // A dialog is its own window, outside the theme's testTagsAsResourceId.
        modifier = Modifier.testTagsAsResourceId(),
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.settings_reset_dialog_title)) },
        text = { Text(stringResource(Res.string.settings_reset_dialog_message)) },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
                modifier = Modifier.testTag("settingsResetConfirm"),
            ) {
                Text(
                    text = stringResource(Res.string.ui_continue),
                    modifier = Modifier.talkbackHint(stringResource(Res.string.settings_reset_button_hint)),
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("settingsResetCancel"),
            ) {
                Text(stringResource(Res.string.general_alert_cancel))
            }
        },
    )
}
