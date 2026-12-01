package org.scottishtecharmy.soundscape.geoengine

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.scottishtecharmy.soundscape.database.local.dao.RouteDao
import org.scottishtecharmy.soundscape.geoengine.callouts.AutoCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.CalloutPoiSelection
import org.scottishtecharmy.soundscape.geoengine.callouts.CalloutVerbosity
import org.scottishtecharmy.soundscape.geoengine.callouts.PlacesToCallOut
import org.scottishtecharmy.soundscape.geoengine.callouts.toPreference
import org.scottishtecharmy.soundscape.geoengine.callouts.readCalloutVerbosity
import org.scottishtecharmy.soundscape.geoengine.callouts.buildAheadOfMeCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildBeaconCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildBeaconMoreInfoCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildNoBeaconCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildMyLocationCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildNearbyMarkersCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildWhatsAroundMeCallout
import org.scottishtecharmy.soundscape.geoengine.filters.MapMatchFilter
import org.scottishtecharmy.soundscape.geoengine.filters.RailMatchArbiter
import org.scottishtecharmy.soundscape.geoengine.filters.HeadingHold
import org.scottishtecharmy.soundscape.geoengine.filters.OnFootDetector
import org.scottishtecharmy.soundscape.geoengine.filters.StationaryDetector
import org.scottishtecharmy.soundscape.geoengine.filters.StepTracker
import org.scottishtecharmy.soundscape.geoengine.filters.TravelHeadingEstimator
import org.scottishtecharmy.soundscape.geoengine.filters.TrackedCallout
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.nameKeysForLanguage
import org.scottishtecharmy.soundscape.geoengine.utils.FeatureTree
import org.scottishtecharmy.soundscape.geoengine.utils.PoiRankStrategy
import org.scottishtecharmy.soundscape.geoengine.utils.SuperCategoryId
import org.scottishtecharmy.soundscape.geoengine.utils.extrapolatePositionForward
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.MultiGeocoder
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.PhotonGeocoder
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.SearchCategories
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.SoundscapeGeocoder
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.TileSearch
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.formatCoordinate
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.parseCoordinateSearch
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.CheapRuler
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.createCheapRuler
import org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Point
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.locationprovider.DeviceDirection
import org.scottishtecharmy.soundscape.locationprovider.DirectionProvider
import org.scottishtecharmy.soundscape.locationprovider.StepProvider
import org.scottishtecharmy.soundscape.locationprovider.HeadHeading
import org.scottishtecharmy.soundscape.locationprovider.HeadTrackingProvider
import org.scottishtecharmy.soundscape.locationprovider.LocationProvider
import org.scottishtecharmy.soundscape.locationprovider.MAXIMUM_TRUSTED_COURSE_ACCURACY_DEGREES
import org.scottishtecharmy.soundscape.locationprovider.SoundscapeLocation
import org.scottishtecharmy.soundscape.locationprovider.isAccuracyUsable
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.locationprovider.phoneHeldFlat
import org.scottishtecharmy.soundscape.network.PhotonSearch
import org.scottishtecharmy.soundscape.network.VectorTileClient
import org.scottishtecharmy.soundscape.platform.currentTimeMillis
import org.scottishtecharmy.soundscape.platform.getDefaultCountryCode
import org.scottishtecharmy.soundscape.platform.getDefaultLanguage
import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesListener
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.onboarding.language.getAppLocale
import org.scottishtecharmy.soundscape.screens.onboarding.language.getSystemLocale
import org.scottishtecharmy.soundscape.screens.onboarding.language.supportedLanguages
import org.scottishtecharmy.soundscape.utils.Analytics
import org.scottishtecharmy.soundscape.utils.process
import kotlin.concurrent.Volatile
import kotlin.math.abs
import kotlin.time.measureTime


fun getPhotonLanguage(preferencesProvider: PreferencesProvider?): String? {

    var lang: String? = getDefaultLanguage()
    if (preferencesProvider != null) {
        val languageMode = preferencesProvider.getString(
            PreferenceKeys.SEARCH_LANGUAGE,
            PreferenceDefaults.SEARCH_LANGUAGE
        )
        when (languageMode) {
            "auto" -> {}
            else -> lang = languageMode
        }
    }

    when (lang) {
        "en", "fr", "de" -> {}
        else -> lang = null
    }
    return lang
}

/**
 * The tile keys of the name translation that features are called by - see
 * MvtFeature.translatedName. That's the app's own language, or the phone's where the app hasn't
 * been set to one. Where it's a language the app has no strings for, the app is in English, so
 * the names are too.
 */
fun getNameTranslationKeys(): List<String> {
    val locale = getAppLocale() ?: getSystemLocale()
    return if (supportedLanguages.any { it.code == locale.language }) {
        nameKeysForLanguage(locale.language, locale.region)
    } else {
        nameKeysForLanguage("en", null)
    }
}

@OptIn(ExperimentalCoroutinesApi::class, DelicateCoroutinesApi::class)
class GeoEngine {
    private val logger = AppLog.tag(TAG)

    private val coroutineScope = CoroutineScope(Job())

    private var locationMonitoringJob: Job? = null
    // Warns in the support log when location fixes stop arriving - see CalloutActivityLog
    private var fixGapJob: Job? = null
    private var audioEngineUpdateJob: Job? = null
    private var markerMonitoringJob: Job? = null

    val gridState = ProtomapsGridState()
    val settlementGrid = ProtomapsGridState(zoomLevel = 12, gridSize = 3, gridState.treeContext)

    internal lateinit var locationProvider: LocationProvider
    private lateinit var directionProvider: DirectionProvider
    private var headTrackingProvider: HeadTrackingProvider? = null
    private var mapMatchFilter = MapMatchFilter()
    private var railMapMatchFilter = MapMatchFilter(networkTree = TreeId.TRANSIT)
    // The two matchers can't see each other, so something has to weigh a confident railway match
    // against the road match before believing the user is on a train - see RailMatchArbiter.
    private var railMatchArbiter = RailMatchArbiter()
    // RailMatchArbiter's verdict from the most recent location update.
    private var arbitratedRailway: Way? = null
    // Whether the user has actually gone anywhere lately, which instantaneous speed cannot say -
    // see StationaryDetector. Driven below, ahead of the matchers, since the arbiter reads it.
    private var stationaryDetector = StationaryDetector()
    private var userStationary = false
    // Whether the user has walked away from a vehicle - see OnFootDetector. Driven alongside
    // stationaryDetector, from the same stream and the same course flag.
    private var onFootDetector = OnFootDetector()
    // Whether the pedometer has counted steps in the last few seconds - see StepTracker. Read
    // ahead of both detectors above, which take it as evidence.
    private val stepTracker = StepTracker()
    // The last trusted travel heading, kept through a pause - see HeadingHold. Updated once per
    // location update below, read by every UserGeometry built.
    private var headingHold = HeadingHold()
    // Which way the user is travelling when the GPS course alone can't say - see
    // TravelHeadingEstimator. Fed every accepted fix below.
    private var travelHeadingEstimator = TravelHeadingEstimator()

    // Running total of the time fixes have been arriving too inaccurate to place, and the
    // bookkeeping behind it - see UserGeometry.unobservedMillis and
    // AutoCallout.discountUninformativeTime.
    private var unobservedMillis = 0L
    private var lastUsableFixMillis: Long? = null
    private var blindSinceLastUsableFix = false

    // Support-log lines saying why the automatic callouts did or didn't speak - see
    // CalloutActivityLog.
    private val calloutActivityLog = CalloutActivityLog(
        log = { line -> logger.i { line } },
        warn = { line -> logger.w { line } },
        describeSettings = {
            if (::preferencesProvider.isInitialized) {
                "${readCalloutVerbosity(preferencesProvider).preferenceValue}; places " +
                    PlacesToCallOut.read(preferencesProvider).toPreference()
            } else ""
        },
    )

    private fun rawAccuracyMetres(location: SoundscapeLocation): Double? =
        if (location.hasAccuracy) location.accuracy.toDouble() else null

    fun setHeadTrackingProvider(provider: HeadTrackingProvider?) {
        headTrackingProvider = provider
    }

    private lateinit var localizedStrings: LocalizedStrings
    private lateinit var preferencesProvider: PreferencesProvider

    /** The Relative Direction setting: how a callout says where something is relative to you. */
    fun relativeDirectionMode(): String =
        if (::preferencesProvider.isInitialized) {
            preferencesProvider.getString(
                PreferenceKeys.RELATIVE_DIRECTION,
                PreferenceDefaults.RELATIVE_DIRECTION
            )
        } else {
            PreferenceDefaults.RELATIVE_DIRECTION
        }

    /** Whether manual callouts (Around Me, Ahead of Me, etc.) use relative directions. */
    fun useRelativeDirectionsForManualCallouts(): Boolean =
        if (::preferencesProvider.isInitialized) {
            preferencesProvider.getBoolean(
                PreferenceKeys.RELATIVE_DIRECTION_MANUAL_CALLOUTS,
                PreferenceDefaults.RELATIVE_DIRECTION_MANUAL_CALLOUTS
            )
        } else {
            PreferenceDefaults.RELATIVE_DIRECTION_MANUAL_CALLOUTS
        }

    lateinit var geocoder: SoundscapeGeocoder
    private lateinit var multiGeocoder: MultiGeocoder
    lateinit var tileSearch: TileSearch

    var appInForeground = false

    private lateinit var autoCallout: AutoCallout

    private val streetPreview = StreetPreview()

    var phoneHeldFlat = false
    var lastPhoneHeading: Double? = null

    var beaconLocation: LngLatAlt? = null
    fun updateBeaconLocation(location: LngLatAlt?) {
        beaconLocation = location
    }

    var ruler = CheapRuler(0.0)

    private lateinit var analytics: Analytics
    private lateinit var listener: GeoEngineListener
    private var hasNetwork: () -> Boolean = { false }

    private fun speedFromLocation(location: SoundscapeLocation?): Double {
        var speed = 0.0
        if (location?.hasSpeed == true) {
            if (location.hasSpeedAccuracy) {
                val lowestSpeed = location.speed - location.speedAccuracyMetersPerSecond
                if (lowestSpeed > 0.1) {
                    speed = location.speed.toDouble()
                }
            } else {
                speed = location.speed.toDouble()
            }
        }
        return speed
    }

    private fun createUserGeometry(
        location: SoundscapeLocation?,
        orientation: DeviceDirection?,
        headingMode: UserGeometry.HeadingMode,
        mapMatchFilter: MapMatchFilter? = null,
        headHeading: Double? = null,
    ): UserGeometry {

        var latLng = LngLatAlt(0.0, 0.0)
        var errorDistance = 0.0
        var errorHeading = 0.0
        if (location != null) {
            latLng = LngLatAlt(location.longitude, location.latitude)
            errorDistance = if (location.hasAccuracy) location.accuracy.toDouble() else 0.0
            errorHeading =
                if (location.hasBearingAccuracy) location.bearingAccuracyDegrees.toDouble() else 0.0
        }
        if (ruler.needsReplacing(latLng.latitude))
            ruler = CheapRuler(latLng.latitude)

        phoneHeldFlat = phoneHeldFlat(orientation)
        lastPhoneHeading = orientation?.headingDegrees?.toDouble()
        val phoneHeading =
            if (appInForeground or phoneHeldFlat)
                lastPhoneHeading
            else
                null

        // The road heading comes from the engine's own matcher, not the mapMatchFilter parameter:
        // the audio engine's geometry passes none, and its travel heading should agree with the
        // callouts' one.
        val travelHeading = location?.let {
            travelHeadingEstimator.estimate(
                bearing = if (it.hasBearing) it.bearing.toDouble() else null,
                bearingAccuracy =
                    if (it.hasBearingAccuracy) it.bearingAccuracyDegrees.toDouble() else null,
                roadHeading = this.mapMatchFilter.matchedLocation?.heading,
                ruler = ruler,
                nowMilliseconds = currentTimeMillis(),
            )
        }

        val speed = speedFromLocation(location)

        // See extrapolatePositionForward - keeps spatialized audio from snapping to a new azimuth
        // every time a fresh fix lands, by projecting this fix forward using its speed/heading.
        if (location != null) {
            latLng = extrapolatePositionForward(
                latLng, ruler, speed, travelHeading, location.timestampMilliseconds, currentTimeMillis()
            )
        }

        return UserGeometry(
            location = latLng,
            errorDistance = errorDistance,
            errorHeading = errorHeading,
            phoneHeading = phoneHeading,
            fovDistance = 50.0,
            speed = speed,
            headingMode = headingMode,
            ruler = ruler,
            travelHeading = travelHeading,
            headHeading = headHeading,
            mapMatchedWay = mapMatchFilter?.matchedWay,
            mapMatchedLocation = mapMatchFilter?.matchedLocation,
            // Decided by RailMatchArbiter when the filters ran, since it needs to compare the two
            // matchers against each other rather than trust the railway one on its own.
            mapMatchedRailway = arbitratedRailway,
            currentBeacon = beaconLocation,
            inStreetPreview = streetPreview.running,
            timestampMilliseconds = currentTimeMillis(),
            heldHeading = headingHold.heading(latLng, ruler, currentTimeMillis()),
            unobservedMillis = unobservedMillis,
            // Also decided when the filters ran, and for the same reason: a UserGeometry is one
            // location update, and whether the user has gone anywhere is a question about the last
            // minute of them. See StationaryDetector.
            stationary = userStationary,
            stationaryMillis = stationaryDetector.stationaryMillis,
            onFootAfterVehicle = onFootDetector.isOnFoot,
            stepping = stepTracker.isStepping,
        )
    }

    private fun getCurrentUserGeometry(
        headingMode: UserGeometry.HeadingMode
    ): UserGeometry {
        return createUserGeometry(
            location = locationProvider.filteredLocationFlow.value,
            orientation = directionProvider.orientationFlow.value,
            headingMode = headingMode,
            mapMatchFilter = mapMatchFilter
        )
    }

    private var recordTravel = false
    var locationRecorder: LocationRecorder? = null

    /**
     * The phone's pedometer, read once per location update. Null, or a provider with nothing to
     * report, leaves everything as it was without steps - see StepTracker.
     */
    var stepProvider: StepProvider? = null

    // Whether any location has yet made it past the accuracy gate in startMonitoringLocation - see
    // isAccuracyUsable for why the first fix is let through however inaccurate it is.
    private var haveUsableLocation = false

    fun updateRecordingState(recordState: Boolean) {
        recordTravel = recordState
    }

    private lateinit var preferencesListener: PreferencesListener

    /**
     * Whether [start] has run, and [stop] hasn't since. Much of the engine's state is lateinit and
     * only set by [start], but it can be asked things when it isn't running: on Android the service
     * doesn't start it while it snoozes for wake on leave, yet the UI can be bound to it then, and
     * the service can be stopped before it ever started it. So [stop] does nothing, and the
     * lookups and callouts answer with nothing, rather than reading that state.
     */
    @Volatile
    private var started = false

    @OptIn(ExperimentalCoroutinesApi::class)
    fun start(
        newLocationProvider: LocationProvider,
        newDirectionProvider: DirectionProvider,
        listener: GeoEngineListener,
        localizedStrings: LocalizedStrings,
        preferencesProvider: PreferencesProvider,
        analytics: Analytics,
        tileClient: VectorTileClient,
        routeDao: RouteDao,
        offlineExtractPath: String,
        hasNetwork: () -> Boolean,
        photonSearch: PhotonSearch,
        platformGeocoder: SoundscapeGeocoder?,
        streetPreviewEnabled: Boolean,
    ) {
        this.listener = listener
        this.localizedStrings = localizedStrings
        this.preferencesProvider = preferencesProvider
        PlacesToCallOut.migrate(preferencesProvider)
        CalloutVerbosity.migrate(preferencesProvider)
        this.analytics = analytics
        this.hasNetwork = hasNetwork

        recordTravel = preferencesProvider.getBoolean(
            PreferenceKeys.RECORD_TRAVEL,
            PreferenceDefaults.RECORD_TRAVEL
        )
        updateMeasurementUnits(preferencesProvider)

        preferencesListener = PreferencesListener { key ->
            logSettingChanged(key, preferencesProvider)
            if (key == PreferenceKeys.RECORD_TRAVEL) {
                logger.d { "RECORD_TRAVEL changed" }
                recordTravel = preferencesProvider.getBoolean(
                    PreferenceKeys.RECORD_TRAVEL,
                    PreferenceDefaults.RECORD_TRAVEL
                )
            } else if (key == PreferenceKeys.MEASUREMENT_UNITS) {
                updateMeasurementUnits(preferencesProvider)
            } else if ((key == PreferenceKeys.CALLOUT_VERBOSITY) ||
                (key == PreferenceKeys.PLACES_TO_CALL_OUT)
            ) {
                // TreeId.SELECTED_SUPER_CATEGORIES holds what these two settings allow, so it
                // has to be built again - but only it: the tiles, ways and intersections behind
                // it are unchanged.
                gridState.updatePoiSelection(calloutPoiSelection())
            }
        }
        preferencesProvider.addListener(preferencesListener)

        val analyticsAdapter = GridStateAnalytics { name ->
            analytics.logCostlyEvent(name, null)
        }
        gridState.tileClient = tileClient
        settlementGrid.tileClient = tileClient
        gridState.analytics = analyticsAdapter
        settlementGrid.analytics = analyticsAdapter
        val nameKeys = getNameTranslationKeys()
        gridState.nameKeys = nameKeys
        settlementGrid.nameKeys = nameKeys
        gridState.start(offlineExtractPath)
        settlementGrid.start(offlineExtractPath)
        // The high-zoom tiles gridState is built from don't carry the "place" layer, so it can't
        // see settlements at all - give it a way to ask the low-zoom grid, which it has no other
        // reference to. Used when associating POIs with an address at tile load time.
        gridState.settlementNameProvider = { location ->
            nearestSettlement(settlementGrid, location).displayName
        }
        tileSearch = TileSearch(offlineExtractPath, gridState, settlementGrid)

        autoCallout = AutoCallout(localizedStrings, preferencesProvider)

        val photonGeocoder = PhotonGeocoder(
            photonSearch = photonSearch,
            languageProvider = { getPhotonLanguage(preferencesProvider) },
            analyticsLogger = { name -> analytics.logEvent(name, null) },
            processor = { it.process(localizedStrings) }
        )
        val analyticsLoggerFn = { name: String -> analytics.logEvent(name, null) }
        val processorFn: (LocationDescription) -> Unit = { it.process(localizedStrings) }
        multiGeocoder = MultiGeocoder(
            gridState = gridState,
            settlementState = settlementGrid,
            tileSearch = tileSearch,
            photonGeocoder = photonGeocoder,
            platformGeocoder = platformGeocoder,
            analyticsLogger = analyticsLoggerFn,
            processor = processorFn,
            hasNetwork = hasNetwork,
            geocoderMode = {
                preferencesProvider.getString(
                    PreferenceKeys.GEOCODER_MODE,
                    PreferenceDefaults.GEOCODER_MODE
                )
            },
            poiStrategy = {
                PoiRankStrategy.fromPreference(
                    preferencesProvider.getString(
                        PreferenceKeys.POI_RANK_STRATEGY,
                        PreferenceDefaults.POI_RANK_STRATEGY
                    )
                )
            },
            categoryMatcher = { SearchCategories.matcher() }
        )
        geocoder = multiGeocoder
        locationProvider = newLocationProvider
        directionProvider = newDirectionProvider

        startMonitoringLocation()

        if (streetPreviewEnabled)
            streetPreview.start()

        markerMonitoringJob?.cancel()
        markerMonitoringJob = coroutineScope.launch {
            routeDao.getAllMarkersFlow().collect { markers ->
                val featureCollection = FeatureCollection()
                for (marker in markers) {
                    val geoFeature = MvtFeature()
                    geoFeature.geometry =
                        Point(marker.longitude, marker.latitude)
                    val properties: HashMap<String, Any?> = hashMapOf()
                    geoFeature.name = marker.name
                    properties["description"] = marker.fullAddress
                    geoFeature.superCategory = SuperCategoryId.MARKER
                    geoFeature.properties = properties
                    featureCollection.addFeature(geoFeature)
                }
                runBlocking {
                    withContext(gridState.treeContext) {
                        gridState.markerTree = FeatureTree(featureCollection)
                        logger.d { "Marker tree size ${featureCollection.features.size}" }
                    }
                }
            }
        }
        started = true
    }

    fun stop() {
        if (!started) return
        started = false
        streetPreview.stop()

        locationMonitoringJob?.cancel()
        fixGapJob?.cancel()
        audioEngineUpdateJob?.cancel()
        markerMonitoringJob?.cancel()

        settlementGrid.stop()
        gridState.stop()
        locationProvider.destroy()
        directionProvider.destroy()
        preferencesProvider.removeListener(preferencesListener)
    }

    /**
     * Called when the on-disk offline map extracts have changed (a download completed, or an
     * extract was deleted) so that both grids pick up the change on their next location update
     * instead of only opportunistically the next time the user crosses a grid boundary.
     */
    fun refreshOfflineMaps() {
        if (!started) return
        gridState.refreshOfflineMaps()
        settlementGrid.refreshOfflineMaps()
        tileSearch.refreshOfflineMaps()
    }

    /** What the walking POI callouts may announce - see [CalloutPoiSelection]. */
    fun calloutPoiSelection() = CalloutPoiSelection.read(preferencesProvider)

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun startMonitoringLocation() {
        logger.d { "startTileGridService" }
        calloutActivityLog.reset(currentTimeMillis())
        fixGapJob?.cancel()
        fixGapJob = coroutineScope.launch {
            while (true) {
                delay(5_000L)
                if (streetPreview.running)
                    calloutActivityLog.holdGapCheck(currentTimeMillis())
                else
                    calloutActivityLog.checkForGap(currentTimeMillis())
            }
        }
        locationMonitoringJob?.cancel()
        locationMonitoringJob = coroutineScope.launch {
            locationProvider.filteredLocationFlow.collect { newLocation ->

                newLocation?.let { location ->

                    // GPS point recording is a data-capture concern, not an audio one - it must not
                    // be skipped just because a callout (e.g. from "My Location") is being spoken,
                    // otherwise repeatedly triggering callouts silently drops recorded track points.
                    // It also deliberately runs ahead of the accuracy gate below and records every
                    // fix, including the ones the geoengine goes on to reject: a recording made in
                    // a tunnel is only useful for diagnosing what happened there if the bad fixes
                    // are actually in it.
                    //
                    // The unfiltered fix, not the filtered one this flow carries. Recordings exist
                    // to be replayed, and only the raw stream can reconstruct both of the streams
                    // below: the Kalman filter is reproducible from a raw fix, but nothing
                    // recovers a raw fix from a smoothed one, and the smoothed position is the one
                    // thing StationaryDetector and MapMatchFilter must not be given (see the
                    // unfilteredLocation block below). Recording the filtered stream is what
                    // recorder v1 did - see GpxRecorder.RECORDER_VERSION and GpxLocationStream.
                    if (recordTravel) {
                        // Both flows are written together by every provider, raw first, so the
                        // raw counterpart of this fix is already in place. Falling back to the
                        // filtered fix only matters for a provider that publishes one flow and
                        // not the other, where a smoothed point still beats no recording at all.
                        locationRecorder?.storeLocation(
                            locationProvider.locationFlow.value ?: location
                        )
                    }

                    // A fix too inaccurate to say which street the user is on is worse than no fix
                    // at all - map matching, callouts and the grid all take a location at face
                    // value - so hold the last good one instead. See isAccuracyUsable. The very
                    // first fix is taken whatever it reports, since a rough position beats none at
                    // all. This deliberately doesn't gate the flows themselves: the map dot and the
                    // audio engine still follow the raw fix.
                    if (!isAccuracyUsable(location) && haveUsableLocation) {
                        // Fixes are arriving, they just can't be placed. That's the geoengine
                        // going blind rather than idle, and the two mean opposite things to the
                        // callout sticky windows - see AutoCallout.discountUninformativeTime.
                        blindSinceLastUsableFix = true
                        // Not evidence of anything, but a minute of these has to end a stationary
                        // verdict - a train losing GPS as it pulls out of a station.
                        userStationary = stationaryDetector.noteUnusableFix(currentTimeMillis())
                        calloutActivityLog.unusableFix(
                            currentTimeMillis(),
                            rawAccuracyMetres(locationProvider.locationFlow.value ?: location)
                        )
                        return@let
                    }
                    haveUsableLocation = true

                    val nowMillis = currentTimeMillis()
                    if (blindSinceLastUsableFix) {
                        lastUsableFixMillis?.let { unobservedMillis += nowMillis - it }
                        blindSinceLastUsableFix = false
                    }
                    lastUsableFixMillis = nowMillis

                    analytics.crashSetCustomKey("latitude", newLocation.latitude.toString())
                    analytics.crashSetCustomKey("longitude", newLocation.longitude.toString())

                    // The settlement grid goes first: gridState's load-time POI address pass
                    // asks it which settlement each POI is in, so it has to already hold the
                    // settlements covering this location by the time gridState rebuilds.
                    settlementGrid.locationUpdate(
                        LngLatAlt(location.longitude, location.latitude),
                        calloutPoiSelection(),
                        localizedStrings
                    )
                    val updated = gridState.locationUpdate(
                        LngLatAlt(location.longitude, location.latitude),
                        calloutPoiSelection(),
                        localizedStrings
                    )

                    runBlocking {
                        withContext(gridState.treeContext) {
                            locationProvider.locationFlow.value?.let { unfilteredLocation ->
                                val unfilteredSpeed = speedFromLocation(unfilteredLocation)

                                travelHeadingEstimator.addFix(
                                    LngLatAlt(
                                        unfilteredLocation.longitude,
                                        unfilteredLocation.latitude
                                    ),
                                    nowMillis
                                )

                                // Ahead of both matchers, because RailMatchArbiter reads the
                                // verdict below. MvtTileTest.testMovingGrid mirrors this ordering
                                // by hand - if the two drift apart the replays stop reflecting
                                // what the app does, silently.
                                //
                                // The unfiltered flow, deliberately: the same stream the matchers
                                // are fed, and the one the detector's thresholds were measured on.
                                // The Kalman-filtered position has had exactly the jitter the
                                // detector measures smoothed out of it.
                                //
                                // The course flag is the GPS course and nothing else - not the
                                // phone's compass, not the head tracker. Someone standing still
                                // holding the phone up to read the screen has a rock-steady
                                // compass heading and has gone nowhere. Stricter than the
                                // travelHeading gate below, which trusts an ungated bearing: a
                                // bearing with no accuracy beside it is fine to steer audio with,
                                // but says nothing about whether the user is moving.
                                val courseIsTrustworthy = unfilteredLocation.hasBearing &&
                                    unfilteredLocation.hasBearingAccuracy &&
                                    (unfilteredLocation.bearingAccuracyDegrees <
                                        MAXIMUM_TRUSTED_COURSE_ACCURACY_DEGREES)
                                val stepping = stepTracker.update(
                                    stepProvider?.snapshot(),
                                    nowMillis
                                )
                                userStationary = stationaryDetector.update(
                                    LngLatAlt(
                                        unfilteredLocation.longitude,
                                        unfilteredLocation.latitude
                                    ),
                                    if (unfilteredLocation.hasAccuracy)
                                        unfilteredLocation.accuracy.toDouble()
                                    else
                                        null,
                                    courseIsTrustworthy,
                                    nowMillis,
                                    stepping,
                                )
                                onFootDetector.update(
                                    unfilteredSpeed,
                                    courseIsTrustworthy,
                                    nowMillis,
                                    stepping,
                                )

                                val mapMatchTime = measureTime {
                                    mapMatchFilter.filter(
                                        LngLatAlt(
                                            unfilteredLocation.longitude,
                                            unfilteredLocation.latitude
                                        ),
                                        gridState,
                                        FeatureCollection(),
                                        false,
                                        localizedStrings,
                                        unfilteredSpeed > UserGeometry.VEHICLE_SPEED_THRESHOLD_MPS
                                    )
                                }
                                val matchedWay = mapMatchFilter.matchedWay
                                logger.d { "MapMatch: $mapMatchTime to get ${matchedWay?.getName(strings = localizedStrings)}" }

                                railMapMatchFilter.filter(
                                    LngLatAlt(
                                        unfilteredLocation.longitude,
                                        unfilteredLocation.latitude
                                    ),
                                    gridState,
                                    FeatureCollection(),
                                    false,
                                    localizedStrings
                                )

                                // Both matchers have now run for this location, so the railway
                                // match can be weighed against the road one. The speed goes with
                                // them: a ride can only end somewhere the train has slowed enough
                                // to be got off at.
                                arbitratedRailway = railMatchArbiter.update(
                                    mapMatchFilter, railMapMatchFilter, unfilteredSpeed,
                                    userStationary, stepping
                                )
                            }
                        }
                    }

                    if (updated) {
                        analytics.logCostlyEvent("gridUpdated", null)
                        listener.tileGridUpdated()
                    }

                    // Built once and used for both: the hold has to be fed on every location
                    // update, not only the ones the callouts get to run on, or a busy audio engine
                    // would let a fresh heading go unrecorded.
                    val calloutGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto)
                    headingHold.update(
                        calloutGeometry,
                        location.takeIf {
                            it.hasBearing && it.hasBearingAccuracy &&
                                (it.bearingAccuracyDegrees <
                                    TravelHeadingEstimator.MAXIMUM_ROAD_COURSE_ACCURACY_DEGREES)
                        }?.bearing?.toDouble()
                    )

                    calloutActivityLog.fix(
                        currentTimeMillis(),
                        userStationary,
                        calloutGeometry.inVehicle(),
                        // False until the detector has any evidence - see StationaryDetector
                        stationaryDecided = stationaryDetector.hasVerdict,
                        // The raw fix's, as the detector judges that one
                        accuracyMetres = rawAccuracyMetres(
                            locationProvider.locationFlow.value ?: location
                        ),
                    )
                    val audioEngineBusy = listener.isAudioEngineBusy() && !streetPreview.running
                    if (!audioEngineBusy && !listener.menuActive) {
                        val callout =
                            autoCallout.updateLocation(
                                calloutGeometry,
                                gridState,
                                settlementGrid
                            )
                        if (callout != null) {
                            calloutActivityLog.callout()
                            listener.speakCallout(callout, false)
                        }
                    } else {
                        calloutActivityLog.skipped(audioEngineBusy)
                    }
                }
            }
        }

        audioEngineUpdateJob?.cancel()
        audioEngineUpdateJob = coroutineScope.launch {
            var lastGeometry: UserGeometry? = null
            while (true) {
                val geometry = withTimeoutOrNull(100) {
                    val headFlow =
                        headTrackingProvider?.headHeadingFlow ?: flowOf<HeadHeading?>(null)
                    combine(
                        directionProvider.orientationFlow,
                        locationProvider.filteredLocationFlow,
                        headFlow,
                    ) { orientation: DeviceDirection?, location: SoundscapeLocation?, head: HeadHeading? ->

                        createUserGeometry(
                            location = location,
                            orientation = orientation,
                            headingMode = UserGeometry.HeadingMode.CourseAuto,
                            headHeading = head?.degrees,
                        )

                    }.collect { geometry ->
                        lastGeometry = geometry
                        listener.updateAudioEngineGeometry(geometry)
                        checkStreetPreviewBestChoice(
                            listener.getStreetPreviewChoices(),
                            geometry.phoneHeading
                        )
                    }
                }
                if (geometry == null) {
                    lastGeometry?.let { last ->
                        if (appInForeground or phoneHeldFlat)
                            last.phoneHeading = lastPhoneHeading
                        else
                            last.phoneHeading = null

                        listener.updateAudioEngineGeometry(last)
                        checkStreetPreviewBestChoice(
                            listener.getStreetPreviewChoices(),
                            last.phoneHeading
                        )
                    }
                }
            }
        }
    }

    fun myLocation(): TrackedCallout? {
        if (!started) return null
        analytics.logEvent("myLocation", null)
        return buildMyLocationCallout(
            userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto),
            hasValidLocation = locationProvider.hasValidLocation(),
            geocoder = geocoder,
            localizedStrings = localizedStrings,
            gridState = gridState,
        )
    }

    /**
     * Whether a search would be made offline with no offline map of where the user is, so that
     * all it can find is their markers.
     */
    fun searchIsOfflineWithoutMaps(): Boolean =
        started && multiGeocoder.searchesOffline() &&
            !tileSearch.hasOfflineMapAt(getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto).location)

    /**
     * Logs a change to one of the user-facing settings, from wherever it was made - the Settings
     * screen, the headphone buttons, the audio menu or an assistant. Internal state that also
     * lives in preferences (first launch, sort orders, sleep, ...) isn't on the list.
     */
    private fun logSettingChanged(key: String, preferencesProvider: PreferencesProvider) {
        val value = when (key) {
            in BOOLEAN_SETTINGS -> preferencesProvider.getBoolean(key, false).toString()
            in STRING_SETTINGS -> preferencesProvider.getString(key, "")
            else -> return
        }
        logger.i { "Setting changed: $key = $value" }
        analytics.logEvent("settingChanged", mapOf("setting" to key, "value" to value))
    }

    suspend fun searchResult(searchString: String): List<LocationDescription>? {
        if (!started) return null
        return withContext(org.scottishtecharmy.soundscape.platform.ioDispatcher) {
            val userLocation = getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto).location
            val coordinates = parseCoordinateSearch(searchString, userLocation)
            if (coordinates.isNotEmpty()) {
                val results = coordinates.map { coordinateSearchResult(it) }
                analytics.logEvent(
                    "search",
                    mapOf("type" to "coordinate", "results" to results.size)
                )
                return@withContext results
            }

            val results = geocoder.getAddressFromLocationName(
                searchString,
                userLocation,
                localizedStrings
            )
            analytics.logEvent(
                "search",
                mapOf(
                    "type" to "text",
                    "offline" to multiGeocoder.searchesOffline().toString(),
                    "results" to (results?.size ?: 0),
                )
            )
            return@withContext results
        }
    }

    /**
     * A search result for a coordinate that was searched for. It's named by the coordinate itself,
     * so that when both ways round of a pair of numbers are listed they can be told apart, and
     * described by the address there when the geocoder knows it.
     */
    private suspend fun coordinateSearchResult(location: LngLatAlt): LocationDescription {
        val geocode = withContext(gridState.treeContext) {
            geocoder.getAddressFromLngLat(UserGeometry(location), localizedStrings, false)
        }
        val address = geocode?.takeIf {
            location.createCheapRuler().distance(it.location, location) <
                COORDINATE_ADDRESS_RANGE_METERS
        }?.name
        return LocationDescription(
            name = formatCoordinate(location),
            location = location,
            description = address,
        )
    }

    fun whatsAroundMe(): TrackedCallout? {
        if (!started) return null
        analytics.logEvent("whatsAroundMe", null)
        return buildWhatsAroundMeCallout(
            userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto),
            hasValidLocation = locationProvider.hasValidLocation(),
            localizedStrings = localizedStrings,
            gridState = gridState,
            useRelativeDirections = useRelativeDirectionsForManualCallouts(),
            relativeDirectionMode = relativeDirectionMode(),
        )
    }

    fun aheadOfMe(): TrackedCallout? {
        if (!started) return null
        analytics.logEvent("aheadOfMe", null)
        return buildAheadOfMeCallout(
            userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.HeadAuto),
            hasValidLocation = locationProvider.hasValidLocation(),
            localizedStrings = localizedStrings,
            gridState = gridState,
            useRelativeDirections = useRelativeDirectionsForManualCallouts(),
            relativeDirectionMode = relativeDirectionMode(),
        )
    }

    /**
     * The beacon's distance on demand, for the "Call out Beacon" action on the home screen's
     * beacon card. Unlike the automatic updates this ignores the DISTANCE_TO_BEACON preference
     * and the update throttle - the user just asked for it.
     */
    fun calloutBeacon(): TrackedCallout? {
        if (!started) return null
        analytics.logEvent("calloutBeacon", null)
        val userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto)
        return buildBeaconCallout(
            userGeometry = userGeometry,
            localizedStrings = localizedStrings,
        ) ?: buildNoBeaconCallout(userGeometry, localizedStrings)
    }

    /**
     * The beacon's name, distance, direction and - when the offline geocoder knows it - street
     * address, for the "More Info" action on the home screen's beacon card and the audio menu.
     * [beaconName] is null when nothing is playing, which says "No beacon active".
     */
    suspend fun beaconMoreInfo(beaconName: String?): TrackedCallout? {
        if (!started) return null
        analytics.logEvent("beaconMoreInfo", null)
        val userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto)
        val beacon = userGeometry.currentBeacon
        if (beaconName == null || beacon == null) {
            return buildNoBeaconCallout(userGeometry, localizedStrings)
        }
        return buildBeaconMoreInfoCallout(
            userGeometry = userGeometry,
            localizedStrings = localizedStrings,
            beaconName = beaconName,
            address = getOfflineAddress(beacon),
            useRelativeDirections = useRelativeDirectionsForManualCallouts(),
            relativeDirectionMode = relativeDirectionMode(),
        )
    }

    fun nearbyMarkers(): TrackedCallout? {
        if (!started) return null
        analytics.logEvent("nearbyMarkers", null)
        return buildNearbyMarkersCallout(
            userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.CourseAuto),
            hasValidLocation = locationProvider.hasValidLocation(),
            localizedStrings = localizedStrings,
            gridState = gridState,
            useRelativeDirections = useRelativeDirectionsForManualCallouts(),
            relativeDirectionMode = relativeDirectionMode(),
        )
    }

    var lastGoTime = 0L
    private var bestChoiceAnnouncementPending = false

    private fun checkStreetPreviewBestChoice(
        choices: List<StreetPreviewChoice>,
        phoneHeading: Double?
    ) {
        if (streetPreview.running && choices.isNotEmpty() && phoneHeading != null) {
            val now = currentTimeMillis()
            if (now - lastGoTime > 2000) {
                val newBest = streetPreview.updateBestChoice(choices, phoneHeading)
                if (newBest != null) {
                    listener.updateStreetPreviewBestChoice(newBest)
                    bestChoiceAnnouncementPending = true
                }
            }

            if (bestChoiceAnnouncementPending && !listener.isAudioEngineBusy()) {
                val currentBest = listener.getStreetPreviewBestChoice()
                if (currentBest != null) {
                    listener.announceStreetPreviewBestChoice(currentBest)
                    bestChoiceAnnouncementPending = false
                }
            }
        }
    }

    fun recomputeStreetPreviewBestChoice() {
        streetPreview.resetBestChoice()
        bestChoiceAnnouncementPending = false
        lastGoTime = currentTimeMillis()
        checkStreetPreviewBestChoice(listener.getStreetPreviewChoices(), lastPhoneHeading)
    }

    fun streetPreviewGo(): List<StreetPreviewChoice> {
        return streetPreviewGoInternal()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun streetPreviewGoWander() {

        CoroutineScope(Job()).launch(gridState.treeContext) {
            val userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.Phone)
            val choices = streetPreview.getDirectionChoices(gridState, userGeometry.location, localizedStrings)
            var heading = 0.0
            if (choices.isNotEmpty()) {
                val lastHeading = streetPreview.getLastHeading()
                heading = choices.random().heading
                if (!lastHeading.isNaN()) {
                    val trimmedChoices = mutableListOf<StreetPreviewChoice>()
                    for (choice in choices) {
                        if ((choice.heading != lastHeading) && (!choice.heading.isNaN())) {
                            trimmedChoices.add(choice)
                            if (abs(choice.heading - lastHeading) > 140.0) {
                                trimmedChoices.add(choice)
                                trimmedChoices.add(choice)
                                trimmedChoices.add(choice)
                            }
                        }
                    }
                    if (trimmedChoices.isNotEmpty()) {
                        heading = trimmedChoices.random().heading
                    }
                }
            }
            userGeometry.phoneHeading = heading
            analytics.logEvent("streetPreviewGo", null)
            streetPreview.go(userGeometry, gridState, locationProvider, localizedStrings)
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun streetPreviewGoInternal(): List<StreetPreviewChoice> {
        val results = runBlocking {
            withContext(gridState.treeContext) {
                val userGeometry = getCurrentUserGeometry(UserGeometry.HeadingMode.Phone)
                analytics.logEvent("streetPreviewGo", null)
                val newLocation = streetPreview.go(userGeometry, gridState, locationProvider, localizedStrings)
                if (newLocation != null) {
                    streetPreview.getDirectionChoices(gridState, newLocation, localizedStrings)
                } else {
                    streetPreview.getDirectionChoices(gridState, userGeometry.location, localizedStrings)
                }
            }
        }
        return results
    }

    /**
     * The offline geocoder's full address for a point, including a house number where the tile
     * data supports deriving one. This is the suspend counterpart of [getLocationDescription],
     * which wraps the same work in runBlocking and so can't be called from a composition.
     *
     * Deliberately the offline geocoder rather than whichever one [MultiGeocoder] would pick: it's
     * used for places which are already in the loaded grid, where going to the network would be
     * both slower and less relevant, and it keeps working with no signal.
     *
     * getAddressForFeature rather than getAddressFromLngLat: the caller is describing somewhere
     * which already has a name, so an answer of "the nearest named feature" would just hand back
     * that same name.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    suspend fun getOfflineAddress(location: LngLatAlt): LocationDescription? {
        if (!started) return null
        return withContext(gridState.treeContext) {
            multiGeocoder.offlineGeocoder.getAddressForFeature(
                UserGeometry(location),
                localizedStrings,
                ignoreHouseNumbers = false
            )
        }
    }

    /**
     * A name or address for [location], from the network geocoders when they answer in time and
     * otherwise from the offline one - see [MultiGeocoder.getAddressFromLngLat] for how long the
     * network is waited for. When nothing can name the place it is called "Unknown location".
     *
     * Blocking, so never to be called on the main thread.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    fun getLocationDescription(location: LngLatAlt): LocationDescription {
        // Not even "Unknown location": the strings it would be looked up in are set by start()
        if (!started) return LocationDescription("", location)

        // An answer which is somewhere else isn't a description of this location
        fun LocationDescription?.ifNearby(): LocationDescription? =
            this?.takeIf { ruler.distance(it.location, location) < 50.0 }

        val geocode = runBlocking {
            multiGeocoder.getAddressFromLngLat(UserGeometry(location), localizedStrings, false) {
                it.ifNearby()
            }
        }
        if (geocode != null) {
            geocode.location = location
            return geocode
        }
        return LocationDescription(
            name = localizedStrings.get(StringKey.UnknownLocation),
            location = location
        )
    }

    companion object {
        private const val TAG = "GeoEngine"

        // How near a searched-for coordinate the geocoded address must be to describe it
        private const val COORDINATE_ADDRESS_RANGE_METERS = 200.0
    }
}

fun updateMeasurementUnits(preferencesProvider: PreferencesProvider) {
    val unitsString = preferencesProvider.getString(
        PreferenceKeys.MEASUREMENT_UNITS,
        PreferenceDefaults.MEASUREMENT_UNITS
    )
    if (unitsString == "Auto") {
        val country = getDefaultCountryCode()
        val imperialCountries = listOf("US", "LR", "MM")
        metric = !imperialCountries.contains(country.uppercase())
    } else
        metric = (unitsString == "Metric")
}

private val BOOLEAN_SETTINGS = setOf(
    PreferenceKeys.STREETS_AND_JUNCTIONS,
    PreferenceKeys.DISTANCE_TO_BEACON,
    PreferenceKeys.DISTANCE_TO_INTERSECTION,
    PreferenceKeys.POSITION_INCLUDES_HEADING_AND_DISTANCE,
    PreferenceKeys.RELATIVE_DIRECTION_MANUAL_CALLOUTS,
    PreferenceKeys.MIX_AUDIO,
    PreferenceKeys.HEAD_TRACKING_ENABLED,
    PreferenceKeys.RECORD_TRAVEL,
)

private val STRING_SETTINGS = setOf(
    PreferenceKeys.CALLOUT_VERBOSITY,
    PreferenceKeys.PLACES_TO_CALL_OUT,
    PreferenceKeys.RELATIVE_DIRECTION,
    PreferenceKeys.BEACON_TYPE,
    PreferenceKeys.MEASUREMENT_UNITS,
    PreferenceKeys.SEARCH_LANGUAGE,
    PreferenceKeys.GEOCODER_MODE,
    PreferenceKeys.MEDIA_CONTROLS_MODE,
)
