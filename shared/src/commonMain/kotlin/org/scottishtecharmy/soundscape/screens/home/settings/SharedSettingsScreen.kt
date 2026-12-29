package org.scottishtecharmy.soundscape.screens.home.settings

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import me.zhanghai.compose.preference.Preference
import me.zhanghai.compose.preference.LocalPreferenceTheme
import me.zhanghai.compose.preference.ProvidePreferenceLocals
import me.zhanghai.compose.preference.listPreference
import me.zhanghai.compose.preference.rememberPreferenceState
import me.zhanghai.compose.preference.sliderPreference
import me.zhanghai.compose.preference.switchPreference
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.platform.testTagsAsResourceId
import org.scottishtecharmy.soundscape.screens.onboarding.audiobeacons.getBeaconResourceId
import org.scottishtecharmy.soundscape.screens.onboarding.language.Language
import org.scottishtecharmy.soundscape.screens.onboarding.language.LanguageDropDownList
import org.scottishtecharmy.soundscape.screens.onboarding.language.getAppLocale
import org.scottishtecharmy.soundscape.screens.onboarding.language.getSystemLocale
import org.scottishtecharmy.soundscape.screens.onboarding.language.indexOfBestLanguageMatch
import org.scottishtecharmy.soundscape.screens.onboarding.language.supportedLanguages as appSupportedLanguages
import org.scottishtecharmy.soundscape.geoengine.utils.PoiRankStrategy
import org.scottishtecharmy.soundscape.geoengine.DirectionMode
import org.scottishtecharmy.soundscape.platform.isDebugBuild
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.geoengine.callouts.PlacesToCallOut
import org.scottishtecharmy.soundscape.geoengine.callouts.normalized
import org.scottishtecharmy.soundscape.geoengine.callouts.toPreference
import org.scottishtecharmy.soundscape.geoengine.callouts.CalloutVerbosity
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.preferences.rememberBooleanPreferenceState
import org.scottishtecharmy.soundscape.resources.settings_record_head_tracker_input_description
import org.scottishtecharmy.soundscape.resources.settings_record_head_tracker_input
import org.scottishtecharmy.soundscape.preferences.rememberBooleanPreference
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.beacon_settings_style
import org.scottishtecharmy.soundscape.resources.beacon_settings_style_description
import org.scottishtecharmy.soundscape.resources.callout_settings_position_description
import org.scottishtecharmy.soundscape.resources.callout_settings_position_text
import org.scottishtecharmy.soundscape.resources.callouts_audio_beacon
import org.scottishtecharmy.soundscape.resources.callouts_audio_beacon_description
import org.scottishtecharmy.soundscape.resources.callouts_places_everything
import org.scottishtecharmy.soundscape.resources.callouts_places_landmarks
import org.scottishtecharmy.soundscape.resources.callouts_places_nothing
import org.scottishtecharmy.soundscape.resources.callouts_places_to_call_out
import org.scottishtecharmy.soundscape.resources.callouts_places_to_call_out_description
import org.scottishtecharmy.soundscape.resources.callouts_streets_and_junctions
import org.scottishtecharmy.soundscape.resources.callouts_streets_and_junctions_description
import org.scottishtecharmy.soundscape.resources.callouts_verbosity
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_balanced
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_detailed
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_quiet
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_silent
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_description
import org.scottishtecharmy.soundscape.resources.filter_banks
import org.scottishtecharmy.soundscape.resources.filter_food_drink
import org.scottishtecharmy.soundscape.resources.filter_groceries
import org.scottishtecharmy.soundscape.resources.filter_transit
import org.scottishtecharmy.soundscape.resources.general_alert_cancel
import org.scottishtecharmy.soundscape.resources.menu_advanced_markers_and_routes
import org.scottishtecharmy.soundscape.resources.menu_manage_accessibility
import org.scottishtecharmy.soundscape.resources.menu_manage_audio
import org.scottishtecharmy.soundscape.resources.menu_manage_callouts
import org.scottishtecharmy.soundscape.resources.menu_manage_locale
import org.scottishtecharmy.soundscape.resources.menu_manage_search
import org.scottishtecharmy.soundscape.resources.menu_media_controls
import org.scottishtecharmy.soundscape.resources.offline_map_storage_title
import org.scottishtecharmy.soundscape.resources.settings_alpha_features
import org.scottishtecharmy.soundscape.resources.settings_alpha_features_description
import org.scottishtecharmy.soundscape.resources.settings_debug_heading
import org.scottishtecharmy.soundscape.resources.settings_explanation
import org.scottishtecharmy.soundscape.resources.settings_media_controls_audio_menu
import org.scottishtecharmy.soundscape.resources.settings_media_controls_original
import org.scottishtecharmy.soundscape.resources.settings_direction_mode_clockface
import org.scottishtecharmy.soundscape.resources.settings_direction_mode_compass
import org.scottishtecharmy.soundscape.resources.settings_direction_mode_degrees
import org.scottishtecharmy.soundscape.resources.settings_direction_mode_description
import org.scottishtecharmy.soundscape.resources.settings_direction_mode_left_right
import org.scottishtecharmy.soundscape.resources.settings_direction_mode_text
import org.scottishtecharmy.soundscape.resources.settings_reset_button
import org.scottishtecharmy.soundscape.resources.settings_reset_button_hint
import org.scottishtecharmy.soundscape.resources.settings_reset_dialog_message
import org.scottishtecharmy.soundscape.resources.settings_reset_dialog_title
import org.scottishtecharmy.soundscape.resources.settings_screen_title
import org.scottishtecharmy.soundscape.resources.settings_search_auto
import org.scottishtecharmy.soundscape.resources.settings_search_offline
import org.scottishtecharmy.soundscape.resources.settings_search_results_language
import org.scottishtecharmy.soundscape.resources.settings_search_results_language_description
import org.scottishtecharmy.soundscape.resources.settings_section_media_controls
import org.scottishtecharmy.soundscape.resources.settings_section_media_controls_description
import org.scottishtecharmy.soundscape.resources.settings_section_search_network
import org.scottishtecharmy.soundscape.resources.settings_section_search_network_description
import org.scottishtecharmy.soundscape.resources.first_launch_change_language
import org.scottishtecharmy.soundscape.resources.no_language_selected
import org.scottishtecharmy.soundscape.resources.settings_section_units
import org.scottishtecharmy.soundscape.resources.settings_section_units_description
import org.scottishtecharmy.soundscape.resources.settings_show_map
import org.scottishtecharmy.soundscape.resources.settings_theme_auto
import org.scottishtecharmy.soundscape.resources.settings_travel_recording
import org.scottishtecharmy.soundscape.resources.settings_travel_recording_description
import org.scottishtecharmy.soundscape.resources.settings_units_imperial
import org.scottishtecharmy.soundscape.resources.settings_units_metric
import org.scottishtecharmy.soundscape.resources.ui_back_button_title
import org.scottishtecharmy.soundscape.resources.ui_continue
import org.scottishtecharmy.soundscape.resources.voice_settings_speaking_rate
import org.scottishtecharmy.soundscape.screens.markers_routes.components.CustomAppBar
import org.scottishtecharmy.soundscape.screens.markers_routes.components.CustomButton
import org.scottishtecharmy.soundscape.screens.talkbackHint
import org.scottishtecharmy.soundscape.ui.theme.mediumPadding
import org.scottishtecharmy.soundscape.ui.theme.smallPadding
import org.scottishtecharmy.soundscape.ui.theme.spacing
import kotlin.math.roundToInt

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SharedSettingsScreen(
    onNavigateUp: () -> Unit,
    beaconTypes: List<String>,
    preferencesProvider: PreferencesProvider? = null,
    platformAccessibilityContent: (LazyListScope.() -> Unit)? = null,
    platformStorageContent: (LazyListScope.() -> Unit)? = null,
    platformAudioContent: (LazyListScope.() -> Unit)? = null,
    platformLanguageContent: (LazyListScope.() -> Unit)? = null,
    platformDebugContent: (LazyListScope.() -> Unit)? = null,
    onNavigateToAdvancedMarkersAndRoutes: (() -> Unit)? = null,
    /**
     * If non-null, the Debug section shows a "Reset settings to defaults" button
     * that pops a confirmation dialog and invokes this callback on confirmation.
     * The platform implementation is expected to clear preferences and restart
     * the app (Android relaunches the activity, iOS exits via `exit(0)`).
     */
    onResetSettings: (() -> Unit)? = null,
    /**
     * Persists the user's per-app language choice. When non-null, the Locale
     * section renders a [LanguageDropDownMenu] reflecting the current locale.
     */
    onSetApplicationLocale: ((String?) -> Unit)? = null,
    /**
     * Beacon style audio preview. When all three are non-null the beacon style
     * row opens a dialog that asks the platform to play a temporary beacon at
     * the given style so the user can hear it before committing the choice.
     * iOS currently leaves these null; the dialog still lets the user pick a
     * style, just without an audio preview.
     *
     * - [onBeaconPreviewStart] is fired with the currently-saved style when the
     *   dialog opens.
     * - [onBeaconPreviewUpdate] is fired with the tapped style as the user
     *   moves through the list, without persisting the choice.
     * - [onBeaconPreviewStop] is fired with `(commit=true, chosen)` on OK or
     *   `(commit=false, null)` on Cancel/dismiss; persistence of the chosen
     *   style happens via the shared [PreferencesProvider] before this call.
     */
    onBeaconPreviewStart: ((String) -> Unit)? = null,
    onBeaconPreviewUpdate: ((String) -> Unit)? = null,
    onBeaconPreviewStop: ((Boolean, String?) -> Unit)? = null,
    /** The section that starts expanded, e.g. "callouts". Used by the screenshot tests. */
    initialExpandedSection: String? = null,
    modifier: Modifier = Modifier,
) {
    val showResetDialog = rememberSaveable { mutableStateOf(false) }
    if (showResetDialog.value && onResetSettings != null) {
        AlertDialog(
            // A dialog is its own window, outside the theme's testTagsAsResourceId.
            modifier = Modifier.testTagsAsResourceId(),
            onDismissRequest = { showResetDialog.value = false },
            title = { Text(stringResource(Res.string.settings_reset_dialog_title)) },
            text = { Text(stringResource(Res.string.settings_reset_dialog_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog.value = false
                        onResetSettings()
                    },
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
                    onClick = { showResetDialog.value = false },
                    modifier = Modifier.testTag("settingsResetCancel"),
                ) {
                    Text(stringResource(Res.string.general_alert_cancel))
                }
            },
        )
    }
    val expandedSection = rememberSaveable { mutableStateOf(initialExpandedSection) }
    val alphaFeatures by rememberBooleanPreference(
        preferencesProvider,
        PreferenceKeys.ALPHA_FEATURES,
        PreferenceDefaults.ALPHA_FEATURES,
    )

    val textColor = MaterialTheme.colorScheme.onBackground
    val backgroundColor = MaterialTheme.colorScheme.background
    val expandedSectionModifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant)

    // Value/description lists for shared list preferences
    val directionModeDescriptions = listOf(
        stringResource(Res.string.settings_direction_mode_compass),
        stringResource(Res.string.settings_direction_mode_clockface),
        stringResource(Res.string.settings_direction_mode_degrees),
        stringResource(Res.string.settings_direction_mode_left_right),
    )
    val directionModeValues = listOf(
        DirectionMode.COMPASS,
        DirectionMode.CLOCK_FACE,
        DirectionMode.DEGREES,
        DirectionMode.LEFT_RIGHT,
    )

    // In CalloutVerbosity.entries order, which is the order of the slider: quietest left
    val verbosityNames = listOf(
        stringResource(Res.string.callouts_verbosity_level_silent),
        stringResource(Res.string.callouts_verbosity_level_quiet),
        stringResource(Res.string.callouts_verbosity_level_balanced),
        stringResource(Res.string.callouts_verbosity_level_detailed),
    )

    // The narrowing choices use the Places Nearby folder names, so that each reads the same as the
    // folder it filters with - see PlacesToCallOut. Same order as PlacesToCallOut.entries.
    val placesDescriptions = listOf(
        stringResource(Res.string.callouts_places_everything),
        stringResource(Res.string.callouts_places_landmarks),
        stringResource(Res.string.filter_transit),
        stringResource(Res.string.filter_food_drink),
        stringResource(Res.string.filter_groceries),
        stringResource(Res.string.filter_banks),
        stringResource(Res.string.callouts_places_nothing),
    )
    val placesValues = PlacesToCallOut.entries.toList()

    val unitsDescriptions = listOf(
        stringResource(Res.string.settings_theme_auto),
        stringResource(Res.string.settings_units_imperial),
        stringResource(Res.string.settings_units_metric),
    )
    val unitsValues = listOf("Auto", "Imperial", "Metric")

    val searchLanguageDescriptions = listOf(
        stringResource(Res.string.settings_theme_auto),
        "Français", "English", "Deutsch",
    )
    val searchLanguageValues = listOf("auto", "fr", "en", "de")

    val defaultMediaControlsDescriptions = listOf(
        stringResource(Res.string.settings_media_controls_original),
        stringResource(Res.string.settings_media_controls_audio_menu),
    )
    val defaultMediaControlsValues = listOf("Original", "AudioMenu")

    val geocoderDescriptions = listOf(
        stringResource(Res.string.settings_search_auto),
        stringResource(Res.string.settings_search_offline),
    )
    val geocoderValues = listOf("Auto", "Offline")

    // Debug-only, so the labels are literals rather than Res.string entries: four throwaway
    // strings in every supported language is real translator work for a picker that exists to be
    // deleted once one of the strategies wins. Same order as PoiRankStrategy.entries.
    val poiRankDescriptions = listOf(
        "Distance only",
        "Drop street furniture",
        "Rank-weighted distance",
        "Rank first",
    )

    ProvidePreferenceLocals(flow = rememberSoundscapePreferenceFlow()) {
        // Everything else in the section only matters while callouts are on, i.e. not Silent
        val verbosity by rememberPreferenceState(
            PreferenceKeys.CALLOUT_VERBOSITY,
            PreferenceDefaults.CALLOUT_VERBOSITY,
        )
        val allowCallouts = verbosity != CalloutVerbosity.SILENT.preferenceValue

        LazyColumn(modifier = modifier.background(backgroundColor).fillMaxSize()) {
            stickyHeader {
                Surface {
                    CustomAppBar(
                        stringResource(Res.string.settings_screen_title),
                        onNavigateUp = onNavigateUp,
                        navigationButtonTitle = stringResource(Res.string.ui_back_button_title),
                    )
                }
            }

            item(key = "header_explanation") {
                Text(
                    text = stringResource(Res.string.settings_explanation),
                    color = textColor,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(spacing.small),
                )
            }

            // ── Callouts Section ─────────────────────────────────────────
            item(key = "header_callouts") {
                ExpandableSectionHeader(
                    title = stringResource(Res.string.menu_manage_callouts),
                    expanded = expandedSection.value == "callouts",
                    onToggle = {
                        expandedSection.value =
                            if (expandedSection.value == "callouts") null else "callouts"
                    },
                    textColor = textColor,
                    modifier = Modifier.testTag("settingsSectionCallouts"),
                )
            }
            if (expandedSection.value == "callouts") {
                item(key = PreferenceKeys.CALLOUT_VERBOSITY) {
                    CalloutVerbositySlider(
                        names = verbosityNames,
                        textColor = textColor,
                        modifier = expandedSectionModifier.testTag("settingsCalloutVerbosity"),
                    )
                }
                switchPreference(
                    key = PreferenceKeys.STREETS_AND_JUNCTIONS,
                    defaultValue = PreferenceDefaults.STREETS_AND_JUNCTIONS,
                    modifier = expandedSectionModifier.testTag("settingsStreetsAndJunctions"),
                    title = {
                        SettingDetails(
                            Res.string.callouts_streets_and_junctions,
                            Res.string.callouts_streets_and_junctions_description,
                            textColor
                        )
                    },
                    enabled = { allowCallouts },
                )
                item(key = PreferenceKeys.PLACES_TO_CALL_OUT) {
                    PlacesToCallOutPreference(
                        names = placesDescriptions,
                        textColor = textColor,
                        enabled = allowCallouts,
                        modifier = expandedSectionModifier.testTag("settingsPlacesToCallOut"),
                    )
                }
                switchPreference(
                    key = PreferenceKeys.DISTANCE_TO_BEACON,
                    defaultValue = PreferenceDefaults.DISTANCE_TO_BEACON,
                    modifier = expandedSectionModifier.testTag("settingsDistanceToBeacon"),
                    // Not gated on the callout level: the beacon distance is the one automatic
                    // callout Silent leaves running - it belongs to a beacon the user set - so
                    // greying its switch out at Silent would leave no way to stop it.
                    title = {
                        SettingDetails(
                            Res.string.callouts_audio_beacon,
                            Res.string.callouts_audio_beacon_description,
                            textColor
                        )
                    },
                )
// We're making the decision to always announce the distance to an intersection - don't give the
// user a choice. If we left it, it would be just another confusingly named setting. We leave the
// actual setting in so that tests can use it to disable the distance callout.
//                switchPreference(
//                    key = PreferenceKeys.DISTANCE_TO_INTERSECTION,
//                    defaultValue = PreferenceDefaults.DISTANCE_TO_INTERSECTION,
//                    modifier = expandedSectionModifier,
//                    title = {
//                        SettingDetails(
//                            Res.string.callouts_intersection_distance,
//                            Res.string.callouts_intersection_distance_description,
//                            textColor
//                        )
//                    },
//                    enabled = { allowCallouts },
//                )
                switchPreference(
                    key = PreferenceKeys.POSITION_INCLUDES_HEADING_AND_DISTANCE,
                    defaultValue = PreferenceDefaults.POSITION_INCLUDES_HEADING_AND_DISTANCE,
                    modifier = expandedSectionModifier.testTag("settingsPositionIncludesHeading"),
                    title = {
                        SettingDetails(
                            Res.string.callout_settings_position_text,
                            Res.string.callout_settings_position_description,
                            textColor
                        )
                    },
                    enabled = { allowCallouts },
                )
                listPreference(
                    key = PreferenceKeys.DIRECTION_MODE,
                    defaultValue = PreferenceDefaults.DIRECTION_MODE,
                    values = directionModeValues,
                    modifier = expandedSectionModifier.testTag("settingsDirectionMode"),
                    title = {
                        SettingTitle(Res.string.settings_direction_mode_text, textColor)
                    },
                    item = { value, currentValue, onClick ->
                        ListPreferenceItem(
                            directionModeDescriptions[directionModeValues.indexOf(
                                value
                            )],
                            value,
                            currentValue,
                            onClick,
                            directionModeValues.indexOf(value),
                            directionModeValues.size
                        )
                    },
                    summary = {
                        SettingDescriptionAndOption(
                            Res.string.settings_direction_mode_description,
                            directionModeDescriptions[directionModeValues.indexOf(it)],
                            textColor
                        )
                    },
                )
            }

            // ── Search Section ───────────────────────────────────────────
            item(key = "header_search") {
                ExpandableSectionHeader(
                    title = stringResource(Res.string.menu_manage_search),
                    expanded = expandedSection.value == "search",
                    onToggle = {
                        expandedSection.value =
                            if (expandedSection.value == "search") null else "search"
                    },
                    textColor = textColor,
                    modifier = Modifier.testTag("settingsSectionSearch"),
                )
            }
            if (expandedSection.value == "search") {
                listPreference(
                    key = PreferenceKeys.GEOCODER_MODE,
                    defaultValue = PreferenceDefaults.GEOCODER_MODE,
                    values = geocoderValues,
                    modifier = expandedSectionModifier.testTag("settingsSearchMode"),
                    title = { SettingTitle(Res.string.settings_section_search_network, textColor) },
                    item = { value, currentValue, onClick ->
                        ListPreferenceItem(
                            geocoderDescriptions[geocoderValues.indexOf(value)],
                            value,
                            currentValue,
                            onClick,
                            geocoderValues.indexOf(value),
                            geocoderValues.size
                        )
                    },
                    summary = {
                        SettingDescriptionAndOption(
                            Res.string.settings_section_search_network_description,
                            geocoderDescriptions[geocoderValues.indexOf(it)],
                            textColor
                        )
                    },
                )
                listPreference(
                    key = PreferenceKeys.SEARCH_LANGUAGE,
                    defaultValue = PreferenceDefaults.SEARCH_LANGUAGE,
                    values = searchLanguageValues,
                    modifier = expandedSectionModifier.testTag("settingsSearchLanguage"),
                    title = { SettingTitle(Res.string.settings_search_results_language, textColor) },
                    item = { value, currentValue, onClick ->
                        ListPreferenceItem(
                            searchLanguageDescriptions[searchLanguageValues.indexOf(
                                value
                            )],
                            value,
                            currentValue,
                            onClick,
                            searchLanguageValues.indexOf(value),
                            searchLanguageValues.size
                        )
                    },
                    summary = {
                        SettingDescriptionAndOption(
                            Res.string.settings_search_results_language_description,
                            searchLanguageDescriptions[searchLanguageValues.indexOf(it)],
                            textColor
                        )
                    },
                )
            }

            // ── Accessibility Section ────────────────────────────────────
            // Section header always renders. The shared "Show map" toggle is
            // included here when a PreferencesProvider is supplied; the
            // platform slot adds platform-specific items (e.g. Android theme).
            if (preferencesProvider != null || platformAccessibilityContent != null) {
                item(key = "header_accessibility") {
                    ExpandableSectionHeader(
                        title = stringResource(Res.string.menu_manage_accessibility),
                        expanded = expandedSection.value == "accessibility",
                        onToggle = {
                            expandedSection.value =
                                if (expandedSection.value == "accessibility") null else "accessibility"
                        },
                        textColor = textColor,
                        modifier = Modifier.testTag("settingsSectionAccessibility"),
                    )
                }
                if (expandedSection.value == "accessibility") {
                    if (preferencesProvider != null) {
                        item(key = "shared_show_map") {
                            val showMap = rememberBooleanPreferenceState(
                                preferencesProvider,
                                PreferenceKeys.SHOW_MAP,
                                PreferenceDefaults.SHOW_MAP,
                            )
                            me.zhanghai.compose.preference.SwitchPreference(
                                state = showMap,
                                title = {
                                    Text(
                                        text = stringResource(Res.string.settings_show_map),
                                        color = textColor,
                                    )
                                },
                                modifier = expandedSectionModifier.testTag("settingsShowMap"),
                            )
                        }
                    }
                    if (platformAccessibilityContent != null) {
                        platformAccessibilityContent()
                    }
                }
            }

            // ── Storage Section (platform-only) ──────────────────────────
            if (platformStorageContent != null) {
                item(key = "header_storage") {
                    ExpandableSectionHeader(
                        title = stringResource(Res.string.offline_map_storage_title),
                        expanded = expandedSection.value == "storage",
                        onToggle = {
                            expandedSection.value =
                                if (expandedSection.value == "storage") null else "storage"
                        },
                        textColor = textColor,
                        modifier = Modifier.testTag("settingsSectionStorage"),
                    )
                }
                if (expandedSection.value == "storage") {
                    platformStorageContent()
                }
            }

            // ── Audio Section ────────────────────────────────────────────
            item(key = "header_audio") {
                ExpandableSectionHeader(
                    title = stringResource(Res.string.menu_manage_audio),
                    expanded = expandedSection.value == "audio",
                    onToggle = {
                        expandedSection.value =
                            if (expandedSection.value == "audio") null else "audio"
                    },
                    textColor = textColor,
                    modifier = Modifier.testTag("settingsSectionAudio"),
                )
            }
            if (expandedSection.value == "audio") {
                if (beaconTypes.isNotEmpty()) {
                    item(key = "beacon_style_preview") {
                        BeaconStylePreference(
                            beaconTypes = beaconTypes,
                            preferencesProvider = preferencesProvider,
                            modifier = expandedSectionModifier.testTag("settingsBeaconStyle"),
                            textColor = textColor,
                            onPreviewStart = onBeaconPreviewStart,
                            onPreviewUpdate = onBeaconPreviewUpdate,
                            onPreviewStop = onBeaconPreviewStop,
                        )
                    }
                }

                platformAudioContent?.invoke(this)

                sliderPreference(
                    key = PreferenceKeys.SPEECH_RATE,
                    defaultValue = PreferenceDefaults.SPEECH_RATE,
                    modifier = expandedSectionModifier.testTag("settingsSpeechRate"),
                    title = {
                        Text(
                            text = stringResource(Res.string.voice_settings_speaking_rate),
                            color = textColor
                        )
                    },
                    valueRange = 0.5f..2.0f,
                    valueSteps = 10,
                    valueText = {
                        Text(
                            text = "${((it * 10).toInt() / 10.0)}x",
                            color = textColor
                        )
                    },
                )
            }

            // ── Language Section ──────────────────────────────────────────
            item(key = "header_language") {
                ExpandableSectionHeader(
                    title = stringResource(Res.string.menu_manage_locale),
                    expanded = expandedSection.value == "language",
                    onToggle = {
                        expandedSection.value =
                            if (expandedSection.value == "language") null else "language"
                    },
                    textColor = textColor,
                    modifier = Modifier.testTag("settingsSectionLanguage"),
                )
            }
            if (expandedSection.value == "language") {
                listPreference(
                    key = PreferenceKeys.MEASUREMENT_UNITS,
                    defaultValue = PreferenceDefaults.MEASUREMENT_UNITS,
                    values = unitsValues,
                    modifier = expandedSectionModifier.testTag("settingsMeasurementUnits"),
                    title = { SettingTitle(Res.string.settings_section_units, textColor) },
                    item = { value, currentValue, onClick ->
                        ListPreferenceItem(
                            unitsDescriptions[unitsValues.indexOf(value)],
                            value,
                            currentValue,
                            onClick,
                            unitsValues.indexOf(value),
                            unitsValues.size
                        )
                    },
                    summary = {
                        SettingDescriptionAndOption(
                            Res.string.settings_section_units_description,
                            unitsDescriptions[unitsValues.indexOf(it)],
                            textColor
                        )
                    },
                )

                if (onSetApplicationLocale != null) {
                    item(key = "language_picker") {
                        // Re-derive on each show, and when the language changes
                        // under it (iOS switches in place rather than restarting),
                        // so the picker reflects the current choice.
                        val selectedIndex = remember(expandedSection.value, LocalLocale.current) {
                            indexOfBestLanguageMatch(getAppLocale() ?: getSystemLocale())
                        }
                        LanguagePreference(
                            selectedLanguageIndex = selectedIndex,
                            modifier = expandedSectionModifier,
                            textColor = textColor,
                            onLanguageSelected = { language ->
                                onSetApplicationLocale("${language.code}-${language.region}")
                            },
                        )
                    }
                }

                platformLanguageContent?.invoke(this)
            }

            // ── Media Controls Section ───────────────────────────────────
            item(key = "header_media_control") {
                ExpandableSectionHeader(
                    title = stringResource(Res.string.menu_media_controls),
                    expanded = expandedSection.value == "media_controls",
                    onToggle = {
                        expandedSection.value =
                            if (expandedSection.value == "media_controls") null else "media_controls"
                    },
                    textColor = textColor,
                    modifier = Modifier.testTag("settingsSectionMediaControls"),
                )
            }
            if (expandedSection.value == "media_controls") {
                listPreference(
                    key = PreferenceKeys.MEDIA_CONTROLS_MODE,
                    defaultValue = PreferenceDefaults.MEDIA_CONTROLS_MODE,
                    values = defaultMediaControlsValues,
                    modifier = expandedSectionModifier.testTag("settingsMediaControlsMode"),
                    title = { SettingTitle(Res.string.settings_section_media_controls, textColor) },
                    item = { value, currentValue, onClick ->
                        ListPreferenceItem(
                            defaultMediaControlsDescriptions[defaultMediaControlsValues.indexOf(
                                value
                            )],
                            value,
                            currentValue,
                            onClick,
                            defaultMediaControlsValues.indexOf(value),
                            defaultMediaControlsValues.size
                        )
                    },
                    summary = {
                        SettingDescriptionAndOption(
                            Res.string.settings_section_media_controls_description,
                            defaultMediaControlsDescriptions[defaultMediaControlsValues.indexOf(it)],
                            textColor
                        )
                    },
                )
            }

            // ── Debug Section ────────────────────────────────────────────
            item(key = "header_debug") {
                ExpandableSectionHeader(
                    title = stringResource(Res.string.settings_debug_heading),
                    expanded = expandedSection.value == "debug",
                    onToggle = {
                        expandedSection.value =
                            if (expandedSection.value == "debug") null else "debug"
                    },
                    textColor = textColor,
                    modifier = Modifier.testTag("settingsSectionDebug"),
                )
            }
            if (expandedSection.value == "debug") {
                // Not in release builds: it chooses between prototypes, not something to ship
                if (isDebugBuild) {
                    listPreference(
                        key = PreferenceKeys.POI_RANK_STRATEGY,
                        defaultValue = PreferenceDefaults.POI_RANK_STRATEGY,
                        values = PoiRankStrategy.keys,
                        modifier = expandedSectionModifier.testTag("settingsPoiRankStrategy"),
                        title = {
                            Text(text = "Nearby POI ranking", color = textColor)
                        },
                        item = { value, currentValue, onClick ->
                            ListPreferenceItem(
                                poiRankDescriptions[PoiRankStrategy.keys.indexOf(value)],
                                value,
                                currentValue,
                                onClick,
                                PoiRankStrategy.keys.indexOf(value),
                                PoiRankStrategy.keys.size
                            )
                        },
                        summary = {
                            ClickableOption(
                                poiRankDescriptions[PoiRankStrategy.keys.indexOf(it)],
                                textColor
                            )
                        },
                    )
                }

                switchPreference(
                    key = PreferenceKeys.RECORD_TRAVEL,
                    defaultValue = PreferenceDefaults.RECORD_TRAVEL,
                    modifier = expandedSectionModifier.testTag("settingsRecordTravel"),
                    title = {
                        SettingDetails(
                            Res.string.settings_travel_recording,
                            Res.string.settings_travel_recording_description,
                            textColor,
                        )
                    },
                )

                switchPreference(
                    key = PreferenceKeys.ALPHA_FEATURES,
                    defaultValue = PreferenceDefaults.ALPHA_FEATURES,
                    modifier = expandedSectionModifier.testTag("settingsAlphaFeatures"),
                    title = {
                        SettingDetails(
                            Res.string.settings_alpha_features,
                            Res.string.settings_alpha_features_description,
                            textColor,
                        )
                    },
                )

                if (alphaFeatures) {
                    switchPreference(
                        key = PreferenceKeys.RECORD_HEAD_TRACKER_INPUT,
                        defaultValue = PreferenceDefaults.RECORD_HEAD_TRACKER_INPUT,
                        modifier = expandedSectionModifier.testTag("settingsRecordHeadTrackerInput"),
                        title = {
                            SettingDetails(
                                Res.string.settings_record_head_tracker_input,
                                Res.string.settings_record_head_tracker_input_description,
                                textColor,
                            )
                        },
                    )
                }

                if (onNavigateToAdvancedMarkersAndRoutes != null) {
                    item(key = "advanced_markers_and_routes") {
                        Column(modifier = expandedSectionModifier.fillMaxWidth()) {
                            CustomButton(
                                onClick = onNavigateToAdvancedMarkersAndRoutes,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.surface)
                                    .mediumPadding()
                                    .testTag("settingsAdvancedMarkersAndRoutes"),
                                shape = RoundedCornerShape(spacing.extraSmall),
                                text = stringResource(Res.string.menu_advanced_markers_and_routes),
                                textStyle = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }

                platformDebugContent?.invoke(this)

                if (onResetSettings != null) {
                    item(key = "reset_settings") {
                        Column(modifier = expandedSectionModifier.fillMaxWidth()) {
                            CustomButton(
                                onClick = { showResetDialog.value = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .smallPadding()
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
        }
    }
}

/**
 * Beacon style preference with an inline audio preview.
 *
 * Tapping the row opens a dialog that:
 *  - on open, fires [onPreviewStart] with the currently saved style so the
 *    platform can stop any running beacon and start a temporary preview
 *    beacon directly ahead of the listener;
 *  - on each option tap, swaps [selectedInDialog] and fires [onPreviewUpdate]
 *    without persisting the choice (so a Cancel cleanly reverts);
 *  - on OK, persists the selected style via [preferencesProvider] and fires
 *    [onPreviewStop] with `(true, chosen)` so the platform can restore the
 *    previously-running beacon (now using the new style);
 *  - on Cancel/dismiss, fires [onPreviewStop] with `(false, null)` so the
 *    platform reverts the engine and restores the previously-running beacon.
 *
 * Preview callbacks are optional: iOS leaves them null and gets a silent
 * picker; Android wires them through SoundscapeService.
 */
/**
 * The localized name of a beacon style. The engine and the preference store the English
 * key ("Drop", "Mallet Slow"); a key with no string resource (e.g. the "Classic" default)
 * is shown as is rather than crashing the settings screen.
 */
@Composable
private fun beaconStyleLabel(beaconType: String): String {
    val resource = runCatching { getBeaconResourceId(beaconType) }.getOrNull()
    return if (resource != null) stringResource(resource) else beaconType
}

/**
 * The app language row: title and current language in one clickable element,
 * like the library listPreference rows above it (Units), so TalkBack reads
 * them together. Tapping opens the language list as a dropdown.
 */
@Composable
private fun LanguagePreference(
    selectedLanguageIndex: Int,
    modifier: Modifier,
    textColor: androidx.compose.ui.graphics.Color,
    onLanguageSelected: (Language) -> Unit,
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val theme = LocalPreferenceTheme.current
    Box(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { expanded = true }
                .padding(theme.padding)
                .testTag("languageDropDownMenuToggleButton"),
        ) {
            SettingTitle(Res.string.first_launch_change_language, textColor)
            ClickableOption(
                appSupportedLanguages.getOrNull(selectedLanguageIndex)?.name
                    ?: stringResource(Res.string.no_language_selected),
                textColor,
            )
        }
        LanguageDropDownList(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            allLanguages = appSupportedLanguages,
            selectedLanguageIndex = selectedLanguageIndex,
            onLanguageSelected = {
                expanded = false
                onLanguageSelected(it)
            },
        )
    }
}

@Composable
private fun BeaconStylePreference(
    beaconTypes: List<String>,
    preferencesProvider: PreferencesProvider?,
    modifier: Modifier,
    textColor: androidx.compose.ui.graphics.Color,
    onPreviewStart: ((String) -> Unit)?,
    onPreviewUpdate: ((String) -> Unit)?,
    onPreviewStop: ((Boolean, String?) -> Unit)?,
) {
    val savedValueState = rememberPreferenceState(
        PreferenceKeys.BEACON_TYPE,
        PreferenceDefaults.BEACON_TYPE,
    )
    val savedValue by savedValueState

    var showDialog by rememberSaveable { mutableStateOf(false) }
    var selectedInDialog by rememberSaveable { mutableStateOf(savedValue) }

    // Match the indent of library-driven listPreference rows (e.g. Voices)
    // by wrapping the title+summary stack in the same theme.padding the
    // library applies inside its Preference composable.
    val theme = LocalPreferenceTheme.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(role = Role.Button) {
                selectedInDialog = savedValue
                showDialog = true
            },
    ) {
        Column(modifier = Modifier.padding(theme.padding)) {
            SettingDetails(
                Res.string.beacon_settings_style,
                Res.string.beacon_settings_style_description,
                textColor,
            )
            ClickableOption(beaconStyleLabel(savedValue), textColor)
        }
    }

    if (showDialog) {
        // Start the preview once when the dialog opens. Using selectedInDialog
        // (rememberSaveable) means a config-change recreate resumes on the
        // last-tapped style rather than the persisted one. The platform side
        // is idempotent so a re-fire is safe.
        DisposableEffect(Unit) {
            onPreviewStart?.invoke(selectedInDialog)
            // Explicit OK/Cancel handlers fire onPreviewStop synchronously
            // before dismissing the dialog, so we don't need to call it from
            // onDispose.
            onDispose { }
        }

        AlertDialog(
            // A dialog is its own window, outside the theme's testTagsAsResourceId.
            modifier = Modifier.testTagsAsResourceId(),
            onDismissRequest = {
                onPreviewStop?.invoke(false, null)
                showDialog = false
            },
            title = {
                Text(
                    text = stringResource(Res.string.beacon_settings_style),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            },
            text = {
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items(beaconTypes.size) { index ->
                        val value = beaconTypes[index]
                        ListPreferenceItem(
                            description = beaconStyleLabel(value),
                            value = value,
                            currentValue = selectedInDialog,
                            onClick = {
                                if (selectedInDialog != value) {
                                    selectedInDialog = value
                                    onPreviewUpdate?.invoke(value)
                                }
                            },
                            index = index,
                            listSize = beaconTypes.size,
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        preferencesProvider?.putString(PreferenceKeys.BEACON_TYPE, selectedInDialog)
                        onPreviewStop?.invoke(true, selectedInDialog)
                        showDialog = false
                    },
                    modifier = Modifier.testTag("settingsBeaconStyleConfirm"),
                ) {
                    Text(stringResource(Res.string.ui_continue))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        onPreviewStop?.invoke(false, null)
                        showDialog = false
                    },
                    modifier = Modifier.testTag("settingsBeaconStyleCancel"),
                ) {
                    Text(stringResource(Res.string.general_alert_cancel))
                }
            },
        )
    }
}

/** A slider position as an index into [CalloutVerbosity.entries]. */
private fun Float.levelIndex(): Int =
    roundToInt().coerceIn(0, CalloutVerbosity.entries.size - 1)

/**
 * The Callout Detail setting, as a slider over [CalloutVerbosity.entries] - quietest on the
 * left, so moving right is more talk.
 *
 * Built from the preference library's [Preference] row rather than its sliderPreference so that
 * the Slider's own modifier is ours to set: left alone, a screen reader reads the bare position
 * ("2 of 4"), which says nothing about what it means. [stateDescription] replaces that with the
 * level's name, and is what a screen reader then speaks as the slider is moved. Deliberately not
 * clearAndSetSemantics, which would take the slider's adjust action away with it.
 *
 * The setting itself stays a word (CalloutVerbosity.preferenceValue), since Siri, Gemini, the
 * headphone button and the callouts all read it by name; only this slider thinks in positions.
 */
@Composable
private fun CalloutVerbositySlider(
    names: List<String>,
    textColor: Color,
    modifier: Modifier = Modifier,
) {
    var stored by rememberPreferenceState(
        PreferenceKeys.CALLOUT_VERBOSITY,
        PreferenceDefaults.CALLOUT_VERBOSITY
    )
    val index = CalloutVerbosity.fromPreference(stored).ordinal
    val title = stringResource(Res.string.callouts_verbosity)
    val theme = LocalPreferenceTheme.current

    Preference(
        title = {
            SettingDetails(
                Res.string.callouts_verbosity,
                Res.string.callouts_verbosity_description,
                textColor
            )
        },
        modifier = modifier,
        summary = {
            // No line of its own describing the level: a screen reader never reads it when the
            // slider moves, so it told a sighted user something a blind one couldn't have. What
            // each level does is in the setting's own description above, read with the title.
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Follows the setting rather than holding a position of its own, so it
                    // moves when the level is changed elsewhere (Siri, the headphone button)
                    val sliderState = remember {
                        SliderState(
                            value = index.toFloat(),
                            // One stop per level, so there is nothing in between to land on
                            steps = CalloutVerbosity.entries.size - 2,
                            trackRange = 0f..(CalloutVerbosity.entries.size - 1).toFloat(),
                        )
                    }
                    sliderState.value = index.toFloat()
                    Slider(
                        state = sliderState,
                        onValueChange = { position ->
                            val level = CalloutVerbosity.entries[position.levelIndex()]
                            if (level.preferenceValue != stored) stored = level.preferenceValue
                        },
                        modifier = Modifier.weight(1f).testTag("settingsCalloutVerbositySlider").semantics {
                            contentDescription = title
                            stateDescription = names[index]
                        },
                    )
                    Box(modifier = Modifier.padding(start = theme.horizontalSpacing)) {
                        Text(text = names[index], color = textColor)
                    }
                }
            }
        },
    )
}

/**
 * Drives the Places to Call Out checkboxes from the setting, which is stored as a list of names
 * (PlacesToCallOut.preferenceValue) so that it stays readable by the callouts and by anything
 * else that has to know what was chosen.
 *
 * Everything and No Places are normalised as they are ticked - see [normalized] - so the list
 * can't end up saying two things at once.
 */
@Composable
private fun rememberPlacesToCallOutState(): MutableState<Set<PlacesToCallOut>> {
    val stored = rememberPreferenceState(
        PreferenceKeys.PLACES_TO_CALL_OUT,
        PreferenceDefaults.PLACES_TO_CALL_OUT
    )
    return remember(stored) {
        object : MutableState<Set<PlacesToCallOut>> {
            override var value: Set<PlacesToCallOut>
                get() = PlacesToCallOut.fromPreference(stored.value)
                set(newValue) {
                    val justAdded = (newValue - PlacesToCallOut.fromPreference(stored.value))
                        .firstOrNull()
                    stored.value = newValue.normalized(justAdded).toPreference()
                }

            override fun component1(): Set<PlacesToCallOut> = value
            override fun component2(): (Set<PlacesToCallOut>) -> Unit = { value = it }
        }
    }
}

/**
 * The Places to Call Out setting: a row saying what is chosen, and a dialog of kinds to tick.
 *
 * Its own dialog rather than the preference library's multiSelectListPreference, whose rows can
 * only tick or untick themselves: ticking Landmarks has to clear Everything and No Places as it
 * happens - see [normalized] - or the list sits there saying two things at once until OK is
 * pressed. The dialog shows the title alone, without the paragraph that introduces the setting on
 * the screen behind it.
 */
@Composable
private fun PlacesToCallOutPreference(
    names: List<String>,
    textColor: Color,
    enabled: Boolean,
    modifier: Modifier = Modifier,
) {
    var stored by rememberPreferenceState(
        PreferenceKeys.PLACES_TO_CALL_OUT,
        PreferenceDefaults.PLACES_TO_CALL_OUT
    )
    val chosen = PlacesToCallOut.fromPreference(stored)
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var chosenInDialog by remember { mutableStateOf(chosen) }

    Preference(
        title = {
            SettingDetails(
                Res.string.callouts_places_to_call_out,
                Res.string.callouts_places_to_call_out_description,
                textColor
            )
        },
        modifier = modifier,
        enabled = enabled,
        summary = {
            // The same row the list settings use for what is chosen - see the relative
            // directions setting - so that it reads as something to tap rather than as a line
            // of text about the setting above it.
            ClickableOption(
                PlacesToCallOut.entries.filter { it in chosen }
                    .joinToString { names[it.ordinal] },
                textColor
            )
        },
        onClick = {
            chosenInDialog = chosen
            showDialog = true
        },
    )

    if (showDialog) {
        AlertDialog(
            // A dialog is its own window, outside the theme's testTagsAsResourceId.
            modifier = Modifier.testTagsAsResourceId(),
            onDismissRequest = { showDialog = false },
            title = {
                Text(
                    text = stringResource(Res.string.callouts_places_to_call_out),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            },
            text = {
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items(PlacesToCallOut.entries.size) { index ->
                        val kind = PlacesToCallOut.entries[index]
                        val ticked = kind in chosenInDialog
                        MultiSelectPreferenceItem(
                            description = names[index],
                            checked = ticked,
                            testTag = "settingsOption-${kind.preferenceValue}",
                            onToggle = {
                                chosenInDialog = if (ticked) {
                                    (chosenInDialog - kind).normalized()
                                } else {
                                    (chosenInDialog + kind).normalized(kind)
                                }
                            },
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        stored = chosenInDialog.toPreference()
                        showDialog = false
                    },
                    modifier = Modifier.testTag("settingsPlacesToCallOutConfirm"),
                ) {
                    Text(stringResource(Res.string.ui_continue))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDialog = false },
                    modifier = Modifier.testTag("settingsPlacesToCallOutCancel"),
                ) {
                    Text(stringResource(Res.string.general_alert_cancel))
                }
            },
        )
    }
}
