package org.scottishtecharmy.soundscape.screens.markers_routes.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import org.scottishtecharmy.soundscape.screens.StartsSpeechControl
import org.scottishtecharmy.soundscape.screens.talkbackHint
import org.scottishtecharmy.soundscape.ui.theme.spacing
import org.scottishtecharmy.soundscape.ui.theme.tinyPadding

/** How much of its color a disabled control keeps, the same as Material's own. */
const val DISABLED_ALPHA = 0.38f

/**
 * @param buttonTestTag when set, tags the button and - for a [startsSpeech] button, whose iOS
 * accessibility element is a native proxy rather than this Compose node - carries the tag over
 * as the proxy's accessibilityIdentifier. Prefer it to tagging via [modifier] on such buttons,
 * which VoiceOver would no longer see.
 * @param startsSpeech true when activating this button immediately starts app speech - a beacon
 * announcement, a route's first waypoint, street preview's callouts. Tells VoiceOver to stay
 * quiet for it instead of speaking the label and its activation click over the top. See
 * [StartsSpeechControl].
 * @param onLongClick optional secondary action on a long press. TalkBack offers it as "double tap
 * and hold to [onLongClickLabel]"; VoiceOver has no equivalent, so on iOS pair it with a
 * semantics custom action passed via [modifier].
 * @param onLongClickLabel what the long press does, read out by TalkBack.
 * @param disabledReason when set, the button is dimmed and does nothing, and a screen reader gives
 * this as the reason.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun IconWithTextButton(
    modifier: Modifier = Modifier,
    iconModifier: Modifier = Modifier.size(spacing.icon),
    textModifier: Modifier = Modifier,
    icon: ImageVector = Icons.Default.ChevronLeft,
    contentDescription: String? = null,
    text: String = "",
    talkbackHint: String = "",
    textStyle: TextStyle = MaterialTheme.typography.labelSmall,
    fontWeight: FontWeight = FontWeight.Bold,
    fontSize: TextUnit = 18.sp,
    color: Color = MaterialTheme.colorScheme.onSurface,
    buttonTestTag: String? = null,
    startsSpeech: Boolean = false,
    onLongClick: (() -> Unit)? = null,
    onLongClickLabel: String? = null,
    disabledReason: String? = null,
    onClick: () -> Unit
) {
    val enabled = disabledReason == null
    val contentColor = if (enabled) color else color.copy(alpha = DISABLED_ALPHA)
    val button: @Composable (Modifier) -> Unit = { buttonModifier ->
        Row(
            modifier = buttonModifier
                .then(
                    if (onLongClick != null) {
                        Modifier.combinedClickable(
                            enabled = enabled,
                            role = Role.Button,
                            onLongClick = onLongClick,
                            onLongClickLabel = onLongClickLabel,
                            onClick = onClick,
                        )
                    } else {
                        Modifier.clickable(enabled = enabled, role = Role.Button) { onClick() }
                    }
                )
                .tinyPadding()
                .then(
                    if (disabledReason == null) {
                        Modifier.talkbackHint(talkbackHint)
                    } else {
                        Modifier.semantics { stateDescription = disabledReason }
                    }
                )
                .then(if (buttonTestTag != null) Modifier.testTag(buttonTestTag) else Modifier),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = iconModifier, // Only modifies the set Icon
                imageVector = icon,
                contentDescription = contentDescription,
                tint = contentColor
            )
            if (text.isNotEmpty()) {
                Text(
                    modifier = textModifier,
                    text = text,
                    style = textStyle.copy(
                        fontWeight = fontWeight,
                        fontSize = fontSize
                    ),
                    color = contentColor
                )
            }
        }
    }

    if (startsSpeech && enabled) {
        StartsSpeechControl(
            // What Compose would otherwise have merged for the label, in the same order: the
            // icon's description first, then the visible text.
            label = listOfNotNull(contentDescription, text.ifEmpty { null }).joinToString(", "),
            hint = talkbackHint,
            identifier = buttonTestTag,
            onActivate = onClick,
            modifier = modifier,
            content = button,
        )
    } else {
        button(modifier)
    }
}
