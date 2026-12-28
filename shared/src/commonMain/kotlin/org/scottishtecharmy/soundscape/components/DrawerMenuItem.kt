package org.scottishtecharmy.soundscape.components

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import org.scottishtecharmy.soundscape.screens.markers_routes.components.DISABLED_ALPHA

@Composable
fun DrawerMenuItem(
    onClick: () -> Unit,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    /** When set, the item is dimmed and does nothing, and a screen reader gives this reason. */
    disabledReason: String? = null,
) {
    val color = MaterialTheme.colorScheme.onBackground.let {
        if (disabledReason == null) it else it.copy(alpha = DISABLED_ALPHA)
    }
    NavigationDrawerItem(
        label = {
            Text(
                text = label,
                color = color,
            )
        },
        icon = {
            Icon(
                icon,
                null,
                tint = color,
            )
        },
        selected = false,
        // NavigationDrawerItem can't be disabled, so that has to be done here
        onClick = { if (disabledReason == null) onClick() },
        modifier = if (disabledReason == null) {
            modifier
        } else {
            modifier.semantics {
                disabled()
                stateDescription = disabledReason
            }
        }
    )
}
