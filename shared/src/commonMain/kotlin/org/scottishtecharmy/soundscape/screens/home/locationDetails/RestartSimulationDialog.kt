package org.scottishtecharmy.soundscape.screens.home.locationDetails

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.platform.testTagsAsResourceId
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.general_alert_cancel
import org.scottishtecharmy.soundscape.resources.preview_alert_restart_button
import org.scottishtecharmy.soundscape.resources.preview_alert_restart_message
import org.scottishtecharmy.soundscape.resources.preview_alert_restart_title

/** Asked before a location simulation which is already running is moved somewhere else. */
@Composable
fun RestartSimulationDialog(
    onRestart: () -> Unit,
    onDismiss: () -> Unit,
) {
    val title = stringResource(Res.string.preview_alert_restart_title)
    AlertDialog(
        onDismissRequest = onDismiss,
        // A dialog is its own window, outside the theme's testTagsAsResourceId.
        modifier = Modifier.testTagsAsResourceId().semantics { paneTitle = title },
        title = { Text(text = title) },
        text = { Text(text = stringResource(Res.string.preview_alert_restart_message)) },
        confirmButton = {
            TextButton(
                onClick = onRestart,
                modifier = Modifier.testTag("restartSimulationConfirm"),
            ) {
                Text(text = stringResource(Res.string.preview_alert_restart_button))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("restartSimulationCancel"),
            ) {
                Text(text = stringResource(Res.string.general_alert_cancel))
            }
        },
    )
}
