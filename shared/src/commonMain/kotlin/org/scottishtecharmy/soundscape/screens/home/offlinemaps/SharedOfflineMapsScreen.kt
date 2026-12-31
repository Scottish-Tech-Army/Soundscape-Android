package org.scottishtecharmy.soundscape.screens.home.offlinemaps

import org.scottishtecharmy.soundscape.i18n.protectName
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Arrangement.SpaceBetween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FileOpen
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.CollectionInfo
import androidx.compose.ui.semantics.CollectionItemInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.collectionInfo
import androidx.compose.ui.semantics.collectionItemInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import kotlinx.coroutines.flow.StateFlow
import org.jetbrains.compose.resources.stringResource
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.i18n.resolveGrammarMarkers
import org.scottishtecharmy.soundscape.network.DownloadStateCommon
import org.scottishtecharmy.soundscape.network.ExtractFileResult
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.general_alert_cancel
import org.scottishtecharmy.soundscape.resources.offline_map_details_title
import org.scottishtecharmy.soundscape.resources.offline_maps_already_downloaded
import org.scottishtecharmy.soundscape.resources.offline_maps_caching
import org.scottishtecharmy.soundscape.resources.offline_maps_downloading
import org.scottishtecharmy.soundscape.resources.offline_maps_extract_damaged
import org.scottishtecharmy.soundscape.resources.offline_maps_extract_outdated
import org.scottishtecharmy.soundscape.resources.offline_maps_export_done
import org.scottishtecharmy.soundscape.resources.offline_maps_export_failed
import org.scottishtecharmy.soundscape.resources.offline_maps_exporting
import org.scottishtecharmy.soundscape.resources.offline_maps_import
import org.scottishtecharmy.soundscape.resources.offline_maps_import_done
import org.scottishtecharmy.soundscape.resources.offline_maps_import_failed
import org.scottishtecharmy.soundscape.resources.offline_maps_import_not_a_map
import org.scottishtecharmy.soundscape.resources.offline_maps_importing
import org.scottishtecharmy.soundscape.resources.offline_maps_loading_manifest
import org.scottishtecharmy.soundscape.resources.offline_maps_manifest_failed
import org.scottishtecharmy.soundscape.resources.offline_maps_nearby
import org.scottishtecharmy.soundscape.resources.offline_maps_storage
import org.scottishtecharmy.soundscape.resources.offline_maps_title
import org.scottishtecharmy.soundscape.resources.ui_back_button_title
import org.scottishtecharmy.soundscape.screens.markers_routes.components.FlexibleAppBar
import org.scottishtecharmy.soundscape.screens.markers_routes.components.IconWithTextButton
import org.scottishtecharmy.soundscape.screens.talkbackHidden
import org.scottishtecharmy.soundscape.screens.talkbackLive
import org.scottishtecharmy.soundscape.ui.theme.mediumPadding
import org.scottishtecharmy.soundscape.ui.theme.spacing
import org.scottishtecharmy.soundscape.utils.logicalExtractName

@Composable
fun SharedOfflineMapsScreen(
    uiState: OfflineMapsUiState,
    downloadState: StateFlow<DownloadStateCommon>,
    onBack: () -> Unit,
    onDownload: (String, Feature) -> Unit,
    onDelete: (Feature) -> Unit,
    onCancelDownload: () -> Unit,
    preferencesProvider: org.scottishtecharmy.soundscape.preferences.PreferencesProvider? = null,
    fileResult: ExtractFileResult? = null,
    onImport: (() -> Unit)? = null,
    onShare: ((Feature) -> Unit)? = null,
    onSaveCopy: ((Feature) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val progress = remember { mutableIntStateOf(0) }
    val progressForBar = remember { mutableIntStateOf(0) }
    val downloading = remember { mutableStateOf(false) }
    val caching = remember { mutableStateOf(false) }
    var userMessage by remember { mutableStateOf("") }

    LaunchedEffect(downloadState) {
        downloadState.collect { state ->
            when (state) {
                is DownloadStateCommon.Idle -> {
                    downloading.value = false
                    caching.value = false
                }

                is DownloadStateCommon.Caching -> {
                    caching.value = true
                    downloading.value = true
                    progress.intValue = 0
                    progressForBar.intValue = 0
                }

                is DownloadStateCommon.Downloading -> {
                    if (caching.value) caching.value = false
                    if (progressForBar.intValue != state.progress / 10) {
                        progressForBar.intValue = state.progress / 10
                    }
                    if (progress.intValue != state.progress) {
                        progress.intValue = state.progress
                    }
                    if (!downloading.value) downloading.value = true
                }

                is DownloadStateCommon.Success -> {
                    downloading.value = false
                    caching.value = false
                }

                is DownloadStateCommon.Error -> {
                    downloading.value = false
                    caching.value = false
                }

                is DownloadStateCommon.Canceled -> {
                    downloading.value = false
                    caching.value = false
                }
            }
        }
    }

    OfflineMapsScreenContent(
        uiState = uiState,
        progressPrecise = progress.intValue,
        progressForBar = progressForBar.intValue,
        downloading = downloading.value,
        caching = caching.value,
        onBack = onBack,
        onDownload = onDownload,
        onDelete = onDelete,
        onCancelDownload = onCancelDownload,
        preferencesProvider = preferencesProvider,
        fileResult = fileResult,
        onImport = onImport,
        onShare = onShare,
        onSaveCopy = onSaveCopy,
        modifier = modifier,
    )
}

@Composable
fun OfflineMapsScreenContent(
    uiState: OfflineMapsUiState,
    progressPrecise: Int,
    progressForBar: Int,
    downloading: Boolean,
    caching: Boolean,
    onBack: () -> Unit,
    onDownload: (String, Feature) -> Unit,
    onDelete: (Feature) -> Unit,
    onCancelDownload: () -> Unit,
    preferencesProvider: org.scottishtecharmy.soundscape.preferences.PreferencesProvider? = null,
    fileResult: ExtractFileResult? = null,
    onImport: (() -> Unit)? = null,
    onShare: ((Feature) -> Unit)? = null,
    onSaveCopy: ((Feature) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val extractDetailsFeature = remember { mutableStateOf<Feature?>(null) }
    val localExtractDetails = remember { mutableStateOf(false) }

    // Saving a copy starts once the user has chosen where, with the details still open. Go back
    // to the list, which shows the progress and then the result.
    // The result is a key too, as a small copy can finish before the progress is ever shown.
    LaunchedEffect(downloading, fileResult) {
        if (downloading || fileResult != null) extractDetailsFeature.value = null
    }

    // An imported map can be given its proper name while its details are open. They would then be
    // for a map that is no longer there, so go back to the list.
    LaunchedEffect(uiState.downloadedExtracts) {
        fun Feature.logicalName() =
            (properties?.get("filename") as? String)?.let { logicalExtractName(it) }

        val open = extractDetailsFeature.value
        if (open != null && localExtractDetails.value &&
            uiState.downloadedExtracts?.features
                ?.none { it.logicalName() == open.logicalName() } == true
        ) {
            extractDetailsFeature.value = null
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            FlexibleAppBar(
                title = if (extractDetailsFeature.value != null)
                    stringResource(Res.string.offline_map_details_title)
                else
                    stringResource(Res.string.offline_maps_title),
                leftSide = {
                    IconWithTextButton(
                        text = if (downloading) stringResource(Res.string.general_alert_cancel)
                        else stringResource(Res.string.ui_back_button_title),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.testTag("appBarLeft"),
                    ) {
                        when {
                            extractDetailsFeature.value != null -> extractDetailsFeature.value =
                                null

                            downloading -> onCancelDownload()
                            else -> onBack()
                        }
                    }
                },
            )
        },
    ) { padding ->
        val extract = extractDetailsFeature.value
        when {
            extract != null -> {
                SharedOfflineMapExtractDetails(
                    extract = extract,
                    downloadExtract = { name, feature ->
                        onDownload(name, feature)
                        extractDetailsFeature.value = null
                    },
                    deleteExtract = { feature ->
                        onDelete(feature)
                        extractDetailsFeature.value = null
                    },
                    shareExtract = onShare,
                    saveCopyOfExtract = onSaveCopy,
                    local = localExtractDetails.value,
                    userLocation = uiState.userLocation,
                    userHeading = uiState.userHeading,
                    markerLocation = uiState.markerLocation,
                    preferencesProvider = preferencesProvider,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .background(MaterialTheme.colorScheme.surface),
                )
            }

            downloading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .background(MaterialTheme.colorScheme.surface),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = if (fileResult is ExtractFileResult.Importing) {
                            stringResource(Res.string.offline_maps_importing)
                        } else if (fileResult is ExtractFileResult.Exporting) {
                            resolveGrammarMarkers(stringResource(Res.string.offline_maps_exporting, protectName(fileResult.name)))
                        } else resolveGrammarMarkers(
                            stringResource(
                                if (caching) Res.string.offline_maps_caching
                                else Res.string.offline_maps_downloading,
                                uiState.downloadingExtractName,
                            )
                        ),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.talkbackLive(),
                    )
                    LinearProgressIndicator(
                        progress = { progressForBar.toFloat() / 100.0f },
                        modifier = Modifier.padding(spacing.medium),
                    )
                    Text(
                        text = "${progressPrecise / 10.0}%",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.talkbackHidden(),
                    )
                }
            }

            else -> {
                OfflineMapsList(
                    uiState = uiState,
                    fileResult = fileResult,
                    onImport = onImport,
                    onSelectDownloaded = { feature ->
                        extractDetailsFeature.value = feature
                        localExtractDetails.value = true
                    },
                    onSelectNearby = { feature ->
                        extractDetailsFeature.value = feature
                        localExtractDetails.value = false
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .background(MaterialTheme.colorScheme.surface),
                )
            }
        }
    }
}

@Composable
private fun OfflineMapsList(
    uiState: OfflineMapsUiState,
    fileResult: ExtractFileResult?,
    onImport: (() -> Unit)?,
    onSelectDownloaded: (Feature) -> Unit,
    onSelectNearby: (Feature) -> Unit,
    modifier: Modifier = Modifier,
) {
    // The import button is at the bottom of the list and its result at the top. Bring the result on
    // screen, where a screen reader announces it.
    val scrollState = rememberScrollState()
    LaunchedEffect(fileResult) {
        if (fileResult != null) scrollState.scrollTo(0)
    }
    Column(
        modifier = modifier.verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(spacing.tiny),
    ) {
        for (storage in uiState.storages) {
            if (storage.path == uiState.currentPath) {
                Text(
                    text = resolveGrammarMarkers(
                        stringResource(
                            Res.string.offline_maps_storage,
                            storage.description,
                            storage.availableString,
                        )
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .mediumPadding(),
                )
            }
        }

        // The outcome of the last import or saved copy, spoken as it appears.
        val fileMessage = when (fileResult) {
            is ExtractFileResult.Imported ->
                resolveGrammarMarkers(stringResource(Res.string.offline_maps_import_done, protectName(fileResult.name)))
            ExtractFileResult.NotAnExtract ->
                stringResource(Res.string.offline_maps_import_not_a_map)
            ExtractFileResult.ImportFailed -> stringResource(Res.string.offline_maps_import_failed)
            is ExtractFileResult.Exported ->
                resolveGrammarMarkers(stringResource(Res.string.offline_maps_export_done, protectName(fileResult.name)))
            ExtractFileResult.ExportFailed -> stringResource(Res.string.offline_maps_export_failed)
            ExtractFileResult.Importing, is ExtractFileResult.Exporting, null -> null
        }
        if (fileMessage != null) {
            Text(
                text = fileMessage,
                style = MaterialTheme.typography.bodyLarge,
                color = if (
                    fileResult is ExtractFileResult.Imported ||
                    fileResult is ExtractFileResult.Exported
                )
                    MaterialTheme.colorScheme.onSurface
                else MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .fillMaxWidth()
                    .talkbackLive()
                    .mediumPadding(),
            )
        }

        val downloaded = uiState.downloadedExtracts
        if (downloaded != null && downloaded.features.isNotEmpty()) {
            SectionHeader(
                text = stringResource(Res.string.offline_maps_already_downloaded),
                testTag = "offlineMapsDownloadedHeading",
            )
            Column(
                modifier = Modifier.semantics {
                    collectionInfo = CollectionInfo(
                        rowCount = downloaded.features.size,
                        columnCount = 1,
                    )
                },
            ) {
                for ((index, extract) in downloaded.features.withIndex()) {
                    OfflineExtractRow(
                        extract = extract,
                        row = index,
                        testTag = "offlineMapDownloaded-${extract.logicalName()}",
                        onSelect = { onSelectDownloaded(extract) },
                    )
                }
            }
        }
        HorizontalDivider(modifier = Modifier.padding(spacing.small))
        SectionHeader(
            text = stringResource(Res.string.offline_maps_nearby),
            testTag = "offlineMapsNearbyHeading",
        )
        when (val state = uiState.nearbyExtractsState) {
            is NearbyExtractsState.Loading -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .mediumPadding(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(spacing.small),
                ) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    )
                    Text(
                        text = stringResource(Res.string.offline_maps_loading_manifest),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.talkbackLive(),
                    )
                }
            }

            is NearbyExtractsState.Error -> {
                Text(
                    text = stringResource(Res.string.offline_maps_manifest_failed),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .talkbackLive()
                        .mediumPadding(),
                )
            }

            is NearbyExtractsState.Loaded -> {
                val nearby = state.nearbyExtracts
                Column(
                    modifier = Modifier.semantics {
                        collectionInfo = CollectionInfo(
                            rowCount = nearby.features.size,
                            columnCount = 1,
                        )
                    },
                ) {
                    for ((index, extract) in nearby.features.withIndex()) {
                        OfflineExtractRow(
                            extract = extract,
                            row = index,
                            testTag = "offlineMapNearby-${extract.logicalName()}",
                            onSelect = { onSelectNearby(extract) },
                        )
                    }
                }
            }
        }
        // For anyone who can't reach the extract server: install a map file someone else
        // downloaded and passed on.
        if (onImport != null) {
            HorizontalDivider(modifier = Modifier.padding(spacing.small))
            IconWithTextButton(
                icon = Icons.Rounded.FileOpen,
                text = stringResource(Res.string.offline_maps_import),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .defaultMinSize(minHeight = spacing.targetSize)
                    .testTag("offlineMapsImport"),
                onClick = onImport,
            )
        }
    }
}

@Composable
private fun SectionHeader(text: String, testTag: String) {
    Row(
        modifier = Modifier
            .testTag(testTag)
            .fillMaxWidth()
            .defaultMinSize(minHeight = spacing.targetSize),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = SpaceBetween,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .padding(spacing.tiny)
                .semantics { heading() },
        )
    }
}

/** The extract's filename without its build prefix, e.g. "glasgow-gb", for a test tag */
private fun Feature.logicalName(): String =
    logicalExtractName(properties?.get("filename")?.toString().orEmpty())

@Composable
private fun OfflineExtractRow(
    extract: Feature,
    row: Int,
    testTag: String,
    onSelect: () -> Unit,
) {
    val details = remember(extract) { ExtractDetails(extract) }
    val size = extract.properties?.get("extract-size-string") ?: return
    val sizeA11y = (extract.properties?.get("extract-size-a11y-string") ?: size).toString()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .semantics { collectionItemInfo = CollectionItemInfo(row, 0, 0, 0) }
            .clickable(role = Role.Button) { onSelect() }
            .testTag(testTag)
            .padding(spacing.extraSmall),
        horizontalArrangement = SpaceBetween,
    ) {
        Column(
            modifier = Modifier
                .padding(spacing.small)
                .align(Alignment.CenterVertically)
                .weight(1f),
        ) {
            Text(
                text = details.localName,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (details.alternateName.isNotEmpty()) {
                Text(
                    text = details.alternateName,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            // VoiceOver reads the row's texts as one, but only the first five of them. This makes
            // five with the names, one of the statuses below and the size.
            extractTypeText(extract)?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            // Flag damaged downloaded extracts. The "usable" property is only set for
            // downloaded extracts (by OfflineMapManager.downloadedExtractsFc), so nearby/available
            // extracts are never flagged. A damaged extract can't be used by the map (it would
            // crash MapLibre) and needs re-downloading.
            val usable = extract.properties?.get("usable") as? Boolean
            // Flag downloaded extracts which the server has a newer build of with tile contents
            // the app uses (see isExtractOutdated). Not shown on a damaged extract, which has the
            // more urgent status above.
            val outdated = extract.properties?.get("outdated") as? Boolean
            if (usable != false && outdated == true) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(spacing.medium),
                    )
                    Text(
                        text = stringResource(Res.string.offline_maps_extract_outdated),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(start = spacing.tiny),
                    )
                }
            }
            if (usable == false) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(spacing.medium),
                    )
                    Text(
                        text = stringResource(Res.string.offline_maps_extract_damaged),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(start = spacing.tiny),
                    )
                }
            }
        }
        Text(
            text = size.toString(),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .semantics { contentDescription = sizeA11y },
        )
    }
}
