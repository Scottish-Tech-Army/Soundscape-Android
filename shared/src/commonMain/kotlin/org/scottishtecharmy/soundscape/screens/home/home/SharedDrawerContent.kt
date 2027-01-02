package org.scottishtecharmy.soundscape.screens.home.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Markunread
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.components.DrawerMenuItem
import org.scottishtecharmy.soundscape.navigation.SharedRoutes
import org.scottishtecharmy.soundscape.platform.appVersionName
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.menu_audio_tutorial
import org.scottishtecharmy.soundscape.resources.menu_audio_tutorial_cancel
import org.scottishtecharmy.soundscape.resources.menu_contact_support
import org.scottishtecharmy.soundscape.resources.menu_exit_app
import org.scottishtecharmy.soundscape.resources.menu_help
import org.scottishtecharmy.soundscape.resources.menu_rate
import org.scottishtecharmy.soundscape.resources.menu_troubleshooting
import org.scottishtecharmy.soundscape.resources.offline_maps_title
import org.scottishtecharmy.soundscape.resources.settings_about_app
import org.scottishtecharmy.soundscape.resources.settings_screen_title
import org.scottishtecharmy.soundscape.resources.ui_menu_close
import org.scottishtecharmy.soundscape.screens.home.OngoingActivity
import org.scottishtecharmy.soundscape.ui.theme.spacing

@Composable
fun SharedDrawerContent(
    onClose: () -> Unit,
    onNavigate: (String) -> Unit,
    rateSoundscape: () -> Unit,
    // Whether to attach the travel recording; only ever true when recordingEnabled and the user
    // agreed in ContactSupportRecordingDialog
    contactSupport: (includeRecording: Boolean) -> Unit,
    offlineMaps: () -> Unit,
    toggleTutorial: () -> Unit,
    tutorialRunning: Boolean,
    recordingEnabled: Boolean,
    exitApp: (() -> Unit)? = null,
    ongoingActivity: OngoingActivity = OngoingActivity(),
) {
    val running = remember(tutorialRunning) { mutableStateOf(tutorialRunning) }
    var askAboutRecording by remember { mutableStateOf(false) }
    if (askAboutRecording) {
        ContactSupportRecordingDialog(
            onAnswer = { include ->
                askAboutRecording = false
                contactSupport(include)
            },
            onDismiss = { askAboutRecording = false },
        )
    }

    BoxWithConstraints {
        val screenWidth = maxWidth
        ModalDrawerSheet(
            modifier = Modifier.requiredWidth(screenWidth),
            drawerContainerColor = MaterialTheme.colorScheme.background,
            drawerContentColor = MaterialTheme.colorScheme.onBackground,
        ) {
            Scaffold(
                topBar = {
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.testTag("menuDrawerBack"),
                    ) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            modifier = Modifier
                                .size(spacing.targetSize)
                                .padding(start = spacing.extraSmall),
                            contentDescription = stringResource(Res.string.ui_menu_close),
                            tint = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                },
                bottomBar = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = spacing.medium,
                                vertical = spacing.medium,
                            ),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        Text(
                            text = "v${appVersionName()}",
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                },
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState()),
                ) {
                    if (exitApp != null) {
                        DrawerMenuItem(
                            onClick = { exitApp() },
                            label = stringResource(Res.string.menu_exit_app),
                            icon = Icons.AutoMirrored.Rounded.ExitToApp,
                            modifier = Modifier.testTag("menuExitApp"),
                        )
                    }
                    DrawerMenuItem(
                        onClick = { onNavigate(SharedRoutes.SETTINGS) },
                        label = stringResource(Res.string.settings_screen_title),
                        icon = Icons.Rounded.Settings,
                        modifier = Modifier.testTag("menuSettings"),
                    )
                    DrawerMenuItem(
                        onClick = { onNavigate(SharedRoutes.HELP + "/page${Res.string.menu_help.key}") },
                        label = stringResource(Res.string.menu_help),
                        icon = Icons.AutoMirrored.Rounded.HelpOutline,
                        modifier = Modifier.testTag("menuHelpAndTutorials"),
                    )
                    DrawerMenuItem(
                        onClick = {
                            onClose()
                            toggleTutorial()
                        },
                        label = if (running.value) {
                            stringResource(Res.string.menu_audio_tutorial_cancel)
                        } else {
                            stringResource(Res.string.menu_audio_tutorial)
                        },
                        icon = Icons.Rounded.Headphones,
                        // Tagged by what a tap does, as only the label says whether it starts or cancels
                        modifier = Modifier.testTag(
                            if (running.value) "menuAudioTutorialCancel" else "menuAudioTutorial"
                        ),
                        disabledReason = ongoingActivity.startTutorialBlockedBy
                            ?.takeIf { !running.value }
                            ?.let { stringResource(it) },
                    )
                    DrawerMenuItem(
                        onClick = { rateSoundscape() },
                        label = stringResource(Res.string.menu_rate),
                        icon = Icons.Rounded.Star,
                        modifier = Modifier.testTag("menuRate"),
                    )
                    DrawerMenuItem(
                        onClick = { onNavigate(SharedRoutes.TROUBLESHOOTING) },
                        label = stringResource(Res.string.menu_troubleshooting),
                        icon = Icons.Rounded.Build,
                        modifier = Modifier.testTag("menuTroubleshooting"),
                    )
                    DrawerMenuItem(
                        onClick = {
                            if (recordingEnabled) askAboutRecording = true
                            else contactSupport(false)
                        },
                        label = stringResource(Res.string.menu_contact_support),
                        icon = Icons.Rounded.Markunread,
                        modifier = Modifier.testTag("menuContactSupport"),
                    )
                    DrawerMenuItem(
                        onClick = { offlineMaps() },
                        label = stringResource(Res.string.offline_maps_title),
                        icon = Icons.Rounded.Download,
                        modifier = Modifier.testTag("menuOfflineMaps"),
                    )
                    DrawerMenuItem(
                        onClick = { onNavigate(SharedRoutes.HELP + "/page${Res.string.settings_about_app.key}") },
                        label = stringResource(Res.string.settings_about_app),
                        icon = Icons.AutoMirrored.Rounded.HelpOutline,
                        modifier = Modifier.testTag("menuAboutSoundscape"),
                    )
                }
            }
        }
    }
}
