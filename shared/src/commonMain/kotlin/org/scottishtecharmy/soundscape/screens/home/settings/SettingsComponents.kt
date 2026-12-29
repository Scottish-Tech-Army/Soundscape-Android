package org.scottishtecharmy.soundscape.screens.home.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.platform.testTagsAsResourceId
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.settings_collapse_section
import org.scottishtecharmy.soundscape.resources.settings_collapsed
import org.scottishtecharmy.soundscape.resources.settings_expand_section
import org.scottishtecharmy.soundscape.resources.settings_expanded
import org.scottishtecharmy.soundscape.resources.settings_keep_value
import org.scottishtecharmy.soundscape.resources.settings_use_value
import org.scottishtecharmy.soundscape.screens.activationHint
import org.scottishtecharmy.soundscape.screens.talkbackHint
import org.scottishtecharmy.soundscape.ui.theme.extraSmallPadding
import org.scottishtecharmy.soundscape.ui.theme.spacing

@Composable
fun ListPreferenceItem(
    description: String,
    value: Any,
    currentValue: Any,
    onClick: () -> Unit,
    index: Int,
    listSize: Int,
) {
    Row(
        modifier = Modifier
            // The choices are shown in a dialog, outside the theme's testTagsAsResourceId.
            .testTagsAsResourceId()
            .testTag("settingsOption-$value")
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .extraSmallPadding()
            .defaultMinSize(minHeight = spacing.targetSize)
            .clickable(role = Role.RadioButton) { onClick() }
            .talkbackHint(
                if (value == currentValue) stringResource(Res.string.settings_keep_value)
                else stringResource(Res.string.settings_use_value)
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = description,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.align(Alignment.CenterVertically).weight(1f),
        )
        Icon(
            modifier = Modifier.align(Alignment.CenterVertically).width(spacing.targetSize),
            imageVector = if (value == currentValue) Icons.Filled.CheckBox
            else Icons.Filled.CheckBoxOutlineBlank,
            tint = MaterialTheme.colorScheme.onSurface,
            contentDescription = "",
        )
    }
}

/**
 * A row in a dialog where more than one thing can be chosen. Unlike [ListPreferenceItem] the
 * choice takes effect as it is tapped rather than on OK, because choosing one can change the
 * others - see PlacesToCallOut.normalized - and a screen reader user has no way of noticing a
 * tick disappearing somewhere else in the list unless it has already happened.
 */
@Composable
fun MultiSelectPreferenceItem(
    description: String,
    checked: Boolean,
    testTag: String,
    onToggle: () -> Unit,
) {
    Row(
        modifier = Modifier
            .testTag(testTag)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .extraSmallPadding()
            .defaultMinSize(minHeight = spacing.targetSize)
            .toggleable(value = checked, role = Role.Checkbox) { onToggle() },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = description,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.align(Alignment.CenterVertically).weight(1f),
        )
        Icon(
            modifier = Modifier.align(Alignment.CenterVertically).width(spacing.targetSize),
            imageVector = if (checked) Icons.Filled.CheckBox
            else Icons.Filled.CheckBoxOutlineBlank,
            tint = MaterialTheme.colorScheme.onSurface,
            contentDescription = "",
        )
    }
}

@Composable
fun ExpandableSectionHeader(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    textColor: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                role = Role.Button,
                onClickLabel = activationHint(
                    if (expanded) stringResource(Res.string.settings_collapse_section)
                    else stringResource(Res.string.settings_expand_section)
                ),
            ) { onToggle() }
            .extraSmallPadding()
            .defaultMinSize(minHeight = spacing.targetSize),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            color = textColor,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.semantics { heading() }.weight(1f),
        )
        Icon(
            imageVector = if (expanded) Icons.Filled.KeyboardArrowDown
            else Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = if (expanded) stringResource(Res.string.settings_expanded) else stringResource(
                Res.string.settings_collapsed
            ),
            tint = textColor,
        )
    }
}

@Composable
fun SettingDetails(title: StringResource, description: StringResource, textColor: Color) {
    Column {
        Text(
            text = stringResource(title),
            color = textColor,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(spacing.extraSmall),
        )
        Text(
            text = stringResource(description),
            color = textColor,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(spacing.extraSmall),
        )
    }
}

/**
 * A setting's name on its own, for one whose choices are made in a dialog: the preference
 * library shows the same title in the row and in the dialog, and a paragraph explaining the
 * setting is worth reading on the way in but only stands between the user and the options once
 * the dialog is open. The description goes below it, with the chosen value - see
 * [SettingDescriptionAndOption].
 */
@Composable
fun SettingTitle(title: StringResource, textColor: Color) {
    Text(
        text = stringResource(title),
        color = textColor,
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier.padding(spacing.extraSmall),
    )
}

/** What a setting means, and what it is set to - see [SettingTitle]. */
@Composable
fun SettingDescriptionAndOption(description: StringResource, option: String, textColor: Color) {
    Column {
        Text(
            text = stringResource(description),
            color = textColor,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(spacing.extraSmall),
        )
        ClickableOption(option, textColor)
    }
}

@Composable
fun ClickableOption(text: String, textColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(spacing.small),
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f),
        )
        Icon(
            Icons.Default.Edit,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
        )
    }
}
