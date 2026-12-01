package org.scottishtecharmy.soundscape.preferences

/**
 * Platform-neutral key/value preferences lookup. Android backs this with
 * `SharedPreferences`; iOS will back it with `NSUserDefaults`.
 *
 * Pass `null` to callers that don't need any preferences — they'll fall back to
 * their built-in defaults.
 */
interface PreferencesProvider {
    fun getBoolean(key: String, default: Boolean): Boolean
    fun getString(key: String, default: String): String
    fun getFloat(key: String, default: Float): Float

    fun putBoolean(key: String, value: Boolean)
    fun putString(key: String, value: String)

    /**
     * Clear every key, restoring defaults on next read. Used by the "Reset
     * settings to defaults" action; on Android the host then recreates the
     * activity, on iOS the change takes effect on next launch.
     */
    fun clearAll()

    fun addListener(listener: PreferencesListener)
    fun removeListener(listener: PreferencesListener)
}

fun interface PreferencesListener {
    fun onPreferenceChanged(key: String)
}

object PreferenceKeys {
    /**
     * The old "Allow Callouts" switch, replaced by the Silent callout detail. Only read to
     * carry it over once - see CalloutVerbosity.migrate. Still written by the iOS LegacyMigrator.
     */
    const val LEGACY_ALLOW_CALLOUTS = "AllowCallouts"
    /**
     * The "Streets and Junctions" switch: intersection callouts while walking, and the road-sense
     * callout while travelling. Stored under the key of the old "Mobility" switch, which gated
     * both of those too, so turning that off carries over.
     */
    const val STREETS_AND_JUNCTIONS = org.scottishtecharmy.soundscape.geoengine.MOBILITY_KEY

    /**
     * Which places are called out - see PlacesToCallOut. Stored as its preferenceValue.
     */
    const val PLACES_TO_CALL_OUT = "PlacesToCallOut"

    /**
     * The old "Places and Landmarks" switch, replaced by PLACES_TO_CALL_OUT. Only read to set that
     * once - see PlacesToCallOut.migrate. Still written by the iOS LegacyMigrator.
     */
    const val LEGACY_PLACES_AND_LANDMARKS =
        org.scottishtecharmy.soundscape.geoengine.PLACES_AND_LANDMARKS_KEY
    const val DISTANCE_TO_BEACON = "DistanceToBeacon"

    /**
     * How much the walking auto callouts say - see CalloutVerbosity for what each level sets.
     * Stored as CalloutVerbosity.preferenceValue.
     */
    const val CALLOUT_VERBOSITY = "CalloutVerbosity"

    /**
     * Whether an intersection callout says how far away the junction is, as well as that there is
     * one. Part of Mobility, but separable: the distance is the whole point for somebody
     * navigating an unfamiliar street, and just more words for somebody who knows the route.
     */
    const val DISTANCE_TO_INTERSECTION = "DistanceToIntersection"
    const val POSITION_INCLUDES_HEADING_AND_DISTANCE = "PositionTextDescription"
    const val RELATIVE_DIRECTION = "RelativeDirectionMode"
    /**
     * Whether manual callouts (Around Me, Ahead of Me, Nearby Markers, Beacon Info) use relative
     * directions based on the user's heading instead of compass directions. Off by default to
     * preserve the existing compass-plus-spatial-audio behaviour.
     */
    const val RELATIVE_DIRECTION_MANUAL_CALLOUTS = "RelativeDirectionManualCallouts"

    const val BEACON_TYPE = "BeaconType"
    const val SPEECH_RATE = "SpeechRate"
    const val SELECTED_TTS_VOICE_ID = "SelectedTtsVoiceId"

    const val RECORD_TRAVEL = "RecordTravel"
    const val MEASUREMENT_UNITS = "MeasurementUnits"
    const val SEARCH_LANGUAGE = "SearchLanguage"
    const val SELECTED_STORAGE = "SelectedStorage"
    const val GEOCODER_MODE = "GeocoderMode"
    const val MIX_AUDIO = "MixAudio"
    const val MEDIA_CONTROLS_MODE = "MediaControlsMode"
    const val FIRST_LAUNCH = "FirstLaunch"
    const val SHOW_MAP = "ShowMap"
    const val LAST_NEW_RELEASE = "LastNewRelease"
    const val MARKERS_SORT_BY_NAME = "MarkersSortByName"
    const val MARKERS_SORT_ASCENDING = "MarkersSortAscending"
    const val ROUTES_SORT_BY_NAME = "RoutesSortByName"
    const val ROUTES_SORT_ASCENDING = "RoutesSortAscending"
    const val HEAD_TRACKING_ENABLED = "HeadTrackingEnabled"

    /**
     * Debug option that reveals features still being tested and not yet finished. Each such
     * feature hides its settings, and stays switched off, unless this is on.
     */
    const val ALPHA_FEATURES = "AlphaFeatures"

    /**
     * Debug-only: which PoiRankStrategy to use when choosing between nearby POIs. Held as a string
     * rather than the enum so that an unrecognised value degrades to the default instead of
     * throwing, and so that it round-trips through the plain string preference store.
     */
    const val POI_RANK_STRATEGY = "PoiRankStrategy"

    /**
     * Identifier of the map app the user chose to always open locations in from Location
     * Details - an Android package name, or an iOS app key from IosMapApps. Empty means ask.
     */
    const val PREFERRED_MAP_APP = "PreferredMapApp"

    /**
     * Address of the WitMotion head tracker last connected to (Android only), so that it can be
     * found again with the screen off - see BleImuClient.scanForSensor. Empty if none.
     */
    const val WITMOTION_ADDRESS = "WitMotionAddress"

    /**
     * Debug option (alpha): adds everything the head tracker is given to travel recordings, so a
     * walk can be replayed exactly - see HeadTrackerInputLog. Off by default because with a
     * WitMotion it makes recordings about 20 MB an hour larger.
     */
    const val RECORD_HEAD_TRACKER_INPUT = "RecordHeadTrackerInput"
}

object PreferenceDefaults {
    const val STREETS_AND_JUNCTIONS = true
    const val PLACES_TO_CALL_OUT = "Everything"
    const val DISTANCE_TO_BEACON = true
    const val CALLOUT_VERBOSITY = "Detailed"
    const val DISTANCE_TO_INTERSECTION = true
    const val POSITION_INCLUDES_HEADING_AND_DISTANCE = false
    // Left/right rather than clock positions: the clock convention is taught in orientation and
    // mobility training in some countries but is unfamiliar in others, and in Swahili the hour
    // count itself differs (saa tatu is 9 o'clock).
    const val RELATIVE_DIRECTION = "LeftRight"
    const val RELATIVE_DIRECTION_MANUAL_CALLOUTS = false

    const val BEACON_TYPE = "Classic"
    const val SPEECH_RATE = 1.0f
    const val SELECTED_TTS_VOICE_ID = ""

    const val RECORD_TRAVEL = false
    const val MEASUREMENT_UNITS = "Auto"
    const val SEARCH_LANGUAGE = "auto"
    const val SELECTED_STORAGE = ""
    const val GEOCODER_MODE = "Auto"
    const val MIX_AUDIO = false
    const val MEDIA_CONTROLS_MODE = "Original"
    const val FIRST_LAUNCH = true
    const val SHOW_MAP = true
    const val LANGUAGE_SUPPORTED_PROMPTED = false
    const val LAST_NEW_RELEASE = ""
    const val MARKERS_SORT_BY_NAME = false  // distance by default
    const val MARKERS_SORT_ASCENDING = true
    const val HEAD_TRACKING_ENABLED = false
    const val ALPHA_FEATURES = false
    const val POI_RANK_STRATEGY = "off"
    const val PREFERRED_MAP_APP = ""
    const val RECORD_HEAD_TRACKER_INPUT = false
}
