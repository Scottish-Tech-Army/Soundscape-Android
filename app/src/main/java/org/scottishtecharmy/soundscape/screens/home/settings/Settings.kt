package org.scottishtecharmy.soundscape.screens.home.settings

import org.scottishtecharmy.soundscape.i18n.resolveGrammarMarkers
import org.scottishtecharmy.soundscape.i18n.protectName
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.testTag
import me.zhanghai.compose.preference.listPreference
import me.zhanghai.compose.preference.switchPreference
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.scottishtecharmy.soundscape.MainActivity
import org.scottishtecharmy.soundscape.locationprovider.HeadTrackerState
import org.scottishtecharmy.soundscape.locationprovider.HeadTrackingStatus
import org.scottishtecharmy.soundscape.navigation.SharedRoutes
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.preferences.rememberBooleanPreference
import org.scottishtecharmy.soundscape.resources.*
import org.scottishtecharmy.soundscape.screens.onboarding.offlinestorage.StorageDropDownMenu
import org.scottishtecharmy.soundscape.ui.theme.smallPadding
import org.scottishtecharmy.soundscape.ui.theme.spacing
import org.scottishtecharmy.soundscape.utils.StorageUtils
import org.scottishtecharmy.soundscape.viewmodels.SettingsViewModel

@Composable
fun Settings(
    navController: NavHostController,
    uiState: SettingsViewModel.SettingsUiState,
    modifier: Modifier = Modifier,
    storages: List<StorageUtils.StorageSpace>,
    onStorageSelected: (String) -> Unit,
    selectedStorageIndex: Int,
    headTrackerState: HeadTrackerState? = null,
    onVoicePreview: ((String) -> Unit)? = null,
    onVoicePreviewCancel: (() -> Unit)? = null,
    onSetApplicationLocale: ((String?) -> Unit)? = null,
    onBeaconPreviewStart: ((String) -> Unit)? = null,
    onBeaconPreviewUpdate: ((String) -> Unit)? = null,
    onBeaconPreviewStop: ((Boolean, String?) -> Unit)? = null,
    previewExpandedSection: String? = null,
) {
    val beaconValues = uiState.beaconValues
    val beaconDescriptions = uiState.beaconDescriptions.map { stringResource(it) }

    val textColor = MaterialTheme.colorScheme.onBackground
    val expandedSectionModifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)

    // Android-only value lists
    val themeContrastDescriptions = listOf(
        stringResource(Res.string.settings_theme_contrast_regular),
        stringResource(Res.string.settings_theme_contrast_medium),
        stringResource(Res.string.settings_theme_contrast_high),
    )
    val themeContrastValues = listOf("Regular", "Medium", "High")

    val themeLightnessDescriptions = listOf(
        stringResource(Res.string.settings_theme_auto),
        stringResource(Res.string.settings_theme_light),
        stringResource(Res.string.settings_theme_dark),
    )
    val themeLightnessValues = listOf("Auto", "Light", "Dark")

    val preferencesProvider: PreferencesProvider = koinInject()
    val alphaFeatures by rememberBooleanPreference(
        preferencesProvider,
        PreferenceKeys.ALPHA_FEATURES,
        PreferenceDefaults.ALPHA_FEATURES,
    )
    val headTrackingEnabled by rememberBooleanPreference(
        preferencesProvider,
        PreferenceKeys.HEAD_TRACKING_ENABLED,
        PreferenceDefaults.HEAD_TRACKING_ENABLED,
    )
    val headTrackerStatus = headTrackerStatusText(headTrackerState)

    SharedSettingsScreen(
        onNavigateUp = { navController.navigateUp() },
        beaconTypes = beaconValues,
        preferencesProvider = preferencesProvider,
        onNavigateToAdvancedMarkersAndRoutes = {
            navController.navigate(SharedRoutes.ADVANCED_MARKERS_AND_ROUTES_SETTINGS)
        },
        onSetApplicationLocale = onSetApplicationLocale,
        onBeaconPreviewStart = onBeaconPreviewStart,
        onBeaconPreviewUpdate = onBeaconPreviewUpdate,
        onBeaconPreviewStop = onBeaconPreviewStop,
        modifier = modifier,

        platformAccessibilityContent = {
            listPreference(
                key = MainActivity.THEME_LIGHTNESS_KEY,
                defaultValue = MainActivity.THEME_LIGHTNESS_DEFAULT,
                values = themeLightnessValues,
                modifier = expandedSectionModifier.testTag("settingsThemeLightness"),
                title = {
                    Text(
                        text = stringResource(Res.string.settings_theme_light_dark),
                        color = textColor
                    )
                },
                item = { value, currentValue, onClick ->
                    ListPreferenceItem(
                        themeLightnessDescriptions[themeLightnessValues.indexOf(value)],
                        value,
                        currentValue,
                        onClick,
                        themeLightnessValues.indexOf(value),
                        themeLightnessValues.size
                    )
                },
                summary = {
                    ClickableOption(
                        themeLightnessDescriptions[themeLightnessValues.indexOf(
                            it
                        )], textColor
                    )
                },
            )
            listPreference(
                key = MainActivity.THEME_CONTRAST_KEY,
                defaultValue = MainActivity.THEME_CONTRAST_DEFAULT,
                values = themeContrastValues,
                modifier = expandedSectionModifier.testTag("settingsThemeContrast"),
                title = {
                    Text(
                        text = stringResource(Res.string.settings_theme_contrast),
                        color = textColor
                    )
                },
                item = { value, currentValue, onClick ->
                    ListPreferenceItem(
                        themeContrastDescriptions[themeContrastValues.indexOf(value)],
                        value,
                        currentValue,
                        onClick,
                        themeContrastValues.indexOf(value),
                        themeContrastValues.size
                    )
                },
                summary = {
                    ClickableOption(
                        themeContrastDescriptions[themeContrastValues.indexOf(it)],
                        textColor
                    )
                },
            )
        },

        platformStorageContent = {
            item {
                Column(modifier = expandedSectionModifier.fillMaxWidth()) {
                    Text(
                        text = stringResource(Res.string.offline_map_storage_description),
                        color = textColor,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(spacing.small),
                    )
                    StorageDropDownMenu(
                        storages = storages,
                        onStorageSelected = onStorageSelected,
                        selectedStorageIndex = selectedStorageIndex,
                        modifier = Modifier.smallPadding(),
                        backgroundColor = MaterialTheme.colorScheme.surface,
                    )
                }
            }
        },

        platformAudioContent = {
            listPreference(
                key = MainActivity.SPEECH_ENGINE_KEY,
                defaultValue = MainActivity.SPEECH_ENGINE_DEFAULT,
                values = uiState.engineTypes,
                modifier = expandedSectionModifier.testTag("settingsSpeechEngine"),
                title = { Text(text = stringResource(Res.string.voice_engine), color = textColor) },
                item = { value, currentValue, onClick ->
                    ListPreferenceItem(
                        value.substringBefore(":::"),
                        value,
                        currentValue,
                        onClick,
                        uiState.engineTypes.indexOf(value),
                        uiState.engineTypes.size
                    )
                },
                summary = { ClickableOption(it.substringBefore(":::"), textColor) },
            )
            item(key = MainActivity.VOICE_TYPE_KEY) {
                VoicesPreference(
                    voices = uiState.voiceOptions,
                    preferenceKey = MainActivity.VOICE_TYPE_KEY,
                    autoValue = MainActivity.VOICE_TYPE_DEFAULT,
                    onPreviewVoice = { onVoicePreview?.invoke(it) },
                    onCancelPreviews = { onVoicePreviewCancel?.invoke() },
                    textColor = textColor,
                    modifier = expandedSectionModifier,
                )
            }
            // Alpha: not yet finished on Android, so only shown with the alpha test features on
            if (alphaFeatures) {
                switchPreference(
                    key = PreferenceKeys.HEAD_TRACKING_ENABLED,
                    defaultValue = PreferenceDefaults.HEAD_TRACKING_ENABLED,
                    modifier = expandedSectionModifier.testTag("settingsHeadTracking"),
                    title = {
                        SettingDetails(
                            Res.string.settings_head_tracking,
                            Res.string.settings_head_tracking_description_android,
                            textColor,
                        )
                    },
                )
                if (headTrackingEnabled && headTrackerStatus != null) {
                    item(key = "head_tracker_status") {
                        Text(
                            text = headTrackerStatus,
                            color = textColor,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = expandedSectionModifier
                                .fillMaxWidth()
                                .padding(spacing.small)
                                .testTag("settingsHeadTrackerStatus"),
                        )
                    }
                }
            }
        },
    )
}

/**
 * What the status line under the head tracking switch says: the spoken announcements' wording
 * while searching and connected, so that it reads the same as what the user has heard, and one
 * sentence once calibrated rather than the two that are spoken. Null while head tracking isn't
 * running.
 */
@Composable
private fun headTrackerStatusText(state: HeadTrackerState?): String? {
    if (state == null) return null
    val name = state.deviceName ?: ""
    val battery = state.batteryPercent
    return when (state.status) {
        HeadTrackingStatus.Disconnected -> stringResource(Res.string.head_tracker_status_searching)
        HeadTrackingStatus.Connected -> if (battery != null) {
            resolveGrammarMarkers(stringResource(Res.string.head_tracker_connected_battery, protectName(name), battery))
        } else {
            resolveGrammarMarkers(stringResource(Res.string.head_tracker_connected, protectName(name)))
        }
        HeadTrackingStatus.Calibrated -> if (battery != null) {
            resolveGrammarMarkers(stringResource(Res.string.head_tracker_status_calibrated_battery, protectName(name), battery))
        } else {
            resolveGrammarMarkers(stringResource(Res.string.head_tracker_status_calibrated, protectName(name)))
        }
        HeadTrackingStatus.Inactive, HeadTrackingStatus.Unavailable -> null
    }
}
