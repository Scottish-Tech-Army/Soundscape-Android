package org.scottishtecharmy.soundscape.screens.home.troubleshooting

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.platform.testTagsAsResourceId
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.home_location_problem_button
import org.scottishtecharmy.soundscape.resources.legacy_migration_not_now
import org.scottishtecharmy.soundscape.resources.location_warning_approximate
import org.scottishtecharmy.soundscape.resources.location_warning_not_allowed
import org.scottishtecharmy.soundscape.resources.location_warning_not_always
import org.scottishtecharmy.soundscape.resources.location_warning_services_off
import org.scottishtecharmy.soundscape.screens.onboarding.accessibility.isScreenReaderEnabled

/**
 * How often to read the state of location again while the app is in front. Turning location off
 * from the phone's quick settings doesn't pause the app, and iOS can report a change made in its
 * Settings app a moment after the user is back.
 */
private const val REFRESH_INTERVAL_MS = 2000L

/**
 * How long the app has to have been in front before the warning interrupts. Opening the app can
 * bring up the system's own permission prompt, which covers it, and the user should answer that
 * first.
 */
private const val SETTLE_MS = 1500L

/**
 * The reason Soundscape can't do its job because of location, or null. Not having asked yet isn't
 * one, as the system's prompt is still to come.
 */
fun locationProblem(checks: List<SystemCheck>): SystemCheck? = checks.firstOrNull {
    (it.kind == SystemCheckKind.LOCATION || it.kind == SystemCheckKind.LOCATION_SERVICES) &&
        it.status.isProblem && it.status != SystemCheckStatus.NOT_ASKED
}

/** What a [locationProblem] means for the user. It is spoken, so it has to make sense by itself. */
fun locationWarningText(problem: SystemCheck): StringResource = when {
    problem.kind == SystemCheckKind.LOCATION_SERVICES -> Res.string.location_warning_services_off
    problem.status == SystemCheckStatus.APPROXIMATE_ONLY -> Res.string.location_warning_approximate
    problem.status == SystemCheckStatus.NOT_ALWAYS -> Res.string.location_warning_not_always
    else -> Res.string.location_warning_not_allowed
}

@Stable
class LocationWarningState {
    var problem by mutableStateOf<SystemCheck?>(null)
        internal set
    internal var settled by mutableStateOf(false)
    private var answered by mutableStateOf(false)

    /** Whether to interrupt the user, which happens once each time the app is opened. */
    val shouldInterrupt: Boolean get() = problem != null && settled && !answered

    fun answer() {
        answered = true
    }

    internal fun appOpened() {
        answered = false
    }
}

/**
 * Watches for a [locationProblem] for as long as the app is in front. Remember it outside the
 * NavHost, so that moving between screens doesn't count as opening the app again.
 */
@Composable
fun rememberLocationWarningState(getSystemChecks: () -> List<SystemCheck>): LocationWarningState {
    val state = remember { LocationWarningState() }
    val currentGetSystemChecks by rememberUpdatedState(getSystemChecks)
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    LaunchedEffect(lifecycle) {
        launch {
            // Started rather than resumed: a permission prompt pauses the app, but answering one
            // isn't opening the app again
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                state.appOpened()
                awaitCancellation()
            }
        }
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            launch {
                try {
                    delay(SETTLE_MS)
                    state.settled = true
                    awaitCancellation()
                } finally {
                    state.settled = false
                }
            }
            while (true) {
                state.problem = locationProblem(currentGetSystemChecks())
                delay(REFRESH_INTERVAL_MS)
            }
        }
    }
    return state
}

/**
 * Interrupts the user to say that Soundscape won't work, and why. Someone who is about to put their
 * phone in a bag and start walking won't look around the home screen for a warning, so it has to be
 * heard: a screen reader reads a dialog out as it opens, and without one the app [speak]s it.
 */
@Composable
fun LocationWarningDialog(
    problem: SystemCheck,
    speak: (String) -> Unit,
    onTroubleshoot: () -> Unit,
    onDismiss: () -> Unit,
) {
    val warning = stringResource(locationWarningText(problem))
    val currentSpeak by rememberUpdatedState(speak)
    LaunchedEffect(warning) {
        if (!isScreenReaderEnabled()) currentSpeak(warning)
    }
    AlertDialog(
        // A dialog is its own window, outside the theme's testTagsAsResourceId.
        modifier = Modifier.testTagsAsResourceId(),
        onDismissRequest = onDismiss,
        // All of it in one piece, with no title above it, because a screen reader may only read
        // the first thing in a dialog by itself
        text = {
            Text(
                text = warning,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.testTag("locationWarningText"),
            )
        },
        confirmButton = {
            TextButton(
                onClick = onTroubleshoot,
                modifier = Modifier.testTag("locationWarningTroubleshoot"),
            ) {
                Text(stringResource(Res.string.home_location_problem_button))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("locationWarningDismiss"),
            ) {
                Text(stringResource(Res.string.legacy_migration_not_now))
            }
        },
    )
}
