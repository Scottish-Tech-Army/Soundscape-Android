package org.scottishtecharmy.soundscape.screens.home.home

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.geoengine.formatDistanceAndDirection
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.help_gps_accuracy_current
import org.scottishtecharmy.soundscape.resources.help_gps_accuracy_good
import org.scottishtecharmy.soundscape.resources.help_gps_accuracy_ok
import org.scottishtecharmy.soundscape.resources.help_gps_accuracy_poor
import org.scottishtecharmy.soundscape.resources.help_gps_accuracy_waiting

/**
 * The phone's current GPS accuracy, as a line of text which updates as the fix changes.
 *
 * The thresholds are the ones the original Soundscape documentation quoted - 10 metres (30 feet)
 * or better is good, up to 20 metres (60 feet) is ok, worse than that is poor - and are applied to
 * the raw metres, while the figure itself is formatted in whatever units the user has chosen.
 *
 * With [announceChanges] it is a polite live region, so a screen reader reads new values while the
 * page is open without interrupting whatever it is saying.
 */
@Composable
internal fun GpsAccuracyText(
    accuracyMetres: Float?,
    announceChanges: Boolean,
    modifier: Modifier = Modifier,
) {
    val quality = when {
        accuracyMetres == null -> null
        accuracyMetres <= 10f -> stringResource(Res.string.help_gps_accuracy_good)
        accuracyMetres <= 20f -> stringResource(Res.string.help_gps_accuracy_ok)
        else -> stringResource(Res.string.help_gps_accuracy_poor)
    }
    val waiting = stringResource(Res.string.help_gps_accuracy_waiting)
    val formatted = remember(accuracyMetres) {
        accuracyMetres?.let {
            formatDistanceAndDirection(
                it.toDouble(), null, ComposeLocalizedStrings(), abbreviatedUnit = true
            )
        }
    }
    val text = if ((formatted != null) && (quality != null)) {
        stringResource(Res.string.help_gps_accuracy_current, formatted, quality)
    } else {
        waiting
    }
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = if (announceChanges) {
            modifier.semantics { liveRegion = LiveRegionMode.Polite }
        } else {
            modifier
        },
    )
}
