package org.scottishtecharmy.soundscape.i18n

interface LocalizedStrings {
    fun get(key: StringKey, vararg args: Any?): String
    fun getOrNull(key: StringKey, vararg args: Any?): String?

    /**
     * The string as the translator wrote it, with its placeholders and grammar markers, or null
     * if there is none. [isDescribedPlace] recognises a text that a template wrote by it.
     */
    fun template(key: StringKey): String? = null

    /**
     * Resolves a string whose wording depends on how many of something it describes, e.g. "1
     * mile" against "5 miles".
     *
     * [quantity] only selects the wording and is separate from [args] - the number the user
     * actually sees is passed in as an argument like any other, because it isn't always a whole
     * number. For the ones that aren't, ask [fractionalPluralQuantity] what to select on.
     */
    fun getPlural(key: PluralKey, quantity: Int, vararg args: Any?): String

    /**
     * The quantity to pass to [getPlural] for an amount that isn't a whole number, e.g. the "1.4"
     * of "1.4 km".
     *
     * Plural resources can only select on a whole number, so the fraction never reaches CLDR's
     * `v` operand and we have to name an integer that lands in the category the real value would.
     * 2 is right for most languages, but not for the ones whose `one` covers an integer part of 0
     * or 1: French and Portuguese take the singular, "1,4 kilomètre" and "1,4 quilómetro".
     */
    val fractionalPluralQuantity: Int get() = 2

    /**
     * Whether a spoken decimal has its mark written as a word, "1 kablelis 2", as a screen reader
     * is given it. For a language whose voices don't say the mark: Google's Lithuanian voice
     * reads "0,8" as "nulis aštuoni", zero eight.
     */
    val decimalMarkSpokenAsWord: Boolean get() = false

    /**
     * What goes between two parts of a phrase that are joined in code, such as the distance and
     * the direction of "15 metres, South East", or the names in a spoken list. It is the
     * language's own comma with the space that follows it: ", " in English, "، " in Persian and
     * Arabic, "、" in Japanese.
     */
    val listSeparator: String get() = ", "

    /**
     * What joins a place's name to where it is, "Hynds Travel; 15 metres, North". It was a full
     * stop, but a name that ends in a number then reads as an ordinal in the many languages that
     * write "1st" as "1.": Google's German voice said "Marker erster" for "Marker 1. 1,2 km". Its
     * Hindi voice also read the number after the full stop in English. A semicolon gives the same
     * pause in every voice that was tried, and a colon does too, but a comma runs into a decimal
     * comma and a dash is read as a range, "1 bis 1,2".
     *
     * Greek is the exception: its question mark is written ";", so every name would be a
     * question, "Postbox? 70 metres, south". It gets the colon.
     */
    val nameThenWhere: String get() = NAME_THEN_WHERE

    fun resolveFeatureClass(key: String): String?
}

/** [LocalizedStrings.nameThenWhere] for every language but Greek, and where there are no strings. */
const val NAME_THEN_WHERE = "; "

/** [LocalizedStrings.nameThenWhere] for Greek. */
const val NAME_THEN_WHERE_GREEK = ": "

/**
 * Turns the `list_separator` string, which holds only the comma because resource files don't keep
 * a trailing space reliably, into the text to put between two parts. The full-width commas of
 * Chinese and Japanese carry their own spacing, so they get no space.
 */
fun listSeparatorFromMark(mark: String): String {
    val trimmed = mark.trim()
    return when {
        trimmed.isEmpty() -> ", "
        trimmed.last() in "、，" -> trimmed
        else -> "$trimmed "
    }
}

/**
 * "A, B and C": every road but the last joined with [separator], then [lastEntry], which is
 * last_entry_in_list already filled in with the last road (" and C").
 *
 * The English string starts with a space, but about half the translations had lost it, which gave
 * "Bdan C" on screen. So the space is added here rather than trusted to the strings.
 */
fun joinRoadNames(
    roads: List<String>,
    lastEntry: String?,
    separator: String = ", ",
): String = when {
    roads.isEmpty() -> ""
    roads.size == 1 || lastEntry == null -> roads.first()
    else -> roads.dropLast(1).joinToString(separator) + " " + lastEntry.trimStart()
}

/**
 * Keys for strings that decline with a quantity, kept apart from [StringKey] because they resolve
 * to a different kind of resource (`<plurals>` rather than `<string>`) and need the extra
 * quantity argument to resolve at all.
 */
enum class PluralKey {
    DistanceMeters,
    DistanceFeet,
    DistanceKm,
    DistanceMiles,
    DistanceKmA11y,
    BytesFormatB,
    BytesFormatBA11y,
    BytesFormatKb,
    BytesFormatKbA11y,
    BytesFormatMb,
    BytesFormatMbA11y,
    BytesFormatGb,
    BytesFormatGbA11y,
    BytesFormatTb,
    BytesFormatTbA11y,
    RelativeDegreesDirection,
}

enum class StringKey {
    ConfectNameTo,
    ConfectNameToVia,
    ConfectNameVia,
    ConfectNameJoins,
    ConfectNameToDeadEnd,
    ConfectNameToDeadEndVia,
    ConfectNameToLockedGate,
    ConfectNameToLockedGateVia,
    ConfectNameLockedGate,
    ConfectNameToNoAccessGate,
    ConfectNameToNoAccessGateVia,
    ConfectNameViaSteps,
    ConfectNameViaTunnel,
    ConfectNameViaBridge,
    ConfectNameToViaSteps,
    ConfectNameToViaTunnel,
    ConfectNameToViaBridge,
    ConfectNameToDeadEndViaSteps,
    ConfectNameToDeadEndViaTunnel,
    ConfectNameToDeadEndViaBridge,
    ConfectNameToLockedGateViaSteps,
    ConfectNameToLockedGateViaTunnel,
    ConfectNameToLockedGateViaBridge,
    ConfectNameToNoAccessGateViaSteps,
    ConfectNameToNoAccessGateViaTunnel,
    ConfectNameToNoAccessGateViaBridge,
    ConfectNameNoAccessGate,
    ConfectNamePavementNextTo,
    ConfectNamePavement,
    ConfectNameNextTo,
    CalloutsAudioBeacon,
    CalloutsAudioBeaconDistance,
    CalloutsNoBeaconActive,
    DirectionsNameIsCurrently,
    DirectionsNameIsCurrentlyStreetAddress,
    DirectionsAtPoi,
    DirectionsAheadRoad,
    DirectionsAheadRoadHeadingN,
    DirectionsAheadRoadHeadingNE,
    DirectionsAheadRoadHeadingE,
    DirectionsAheadRoadHeadingSE,
    DirectionsAheadRoadHeadingS,
    DirectionsAheadRoadHeadingSW,
    DirectionsAheadRoadHeadingW,
    DirectionsAheadRoadHeadingNW,
    IntersectionApproachingIntersection,
    IntersectionApproachingIntersectionDistance,
    DirectionsNameGoesLeft,
    DirectionsNameGoesRight,
    DirectionsNameContinuesAhead,
    NumberDecimalSeparator,
    NumberDecimalSeparatorA11y,
    ListSeparator,
    LastEntryInList,
    RelativeClockDirection,
    RelativeClockHour1,
    RelativeClockHour2,
    RelativeClockHour3,
    RelativeClockHour4,
    RelativeClockHour5,
    RelativeClockHour6,
    RelativeClockHour7,
    RelativeClockHour8,
    RelativeClockHour9,
    RelativeClockHour10,
    RelativeClockHour11,
    RelativeClockHour12,
    RelativeLeftRightDirectionAhead,
    RelativeLeftRightDirectionAheadRight,
    RelativeLeftRightDirectionRight,
    RelativeLeftRightDirectionBehindRight,
    RelativeLeftRightDirectionBehind,
    RelativeLeftRightDirectionBehindLeft,
    RelativeLeftRightDirectionLeft,
    RelativeLeftRightDirectionAheadLeft,
    DistanceAndCompassNorth,
    DistanceAndCompassNorthEast,
    DistanceAndCompassEast,
    DistanceAndCompassSouthEast,
    DistanceAndCompassSouth,
    DistanceAndCompassSouthWest,
    DistanceAndCompassWest,
    DistanceAndCompassNorthWest,
    DistanceKmFraction,
    DistanceMilesFraction,
    DirectionsCardinalNorth,
    DirectionsCardinalNorthEast,
    DirectionsCardinalEast,
    DirectionsCardinalSouthEast,
    DirectionsCardinalSouth,
    DirectionsCardinalSouthWest,
    DirectionsCardinalWest,
    DirectionsCardinalNorthWest,
    // Abbreviated cardinals ("NW"). Shown where space is tight - the beacon card on the
    // home screen - while speech always gets the spelled-out form above.
    DirectionsCardinalNorthAbb,
    DirectionsCardinalNorthEastAbb,
    DirectionsCardinalEastAbb,
    DirectionsCardinalSouthEastAbb,
    DirectionsCardinalSouthAbb,
    DirectionsCardinalSouthWestAbb,
    DirectionsCardinalWestAbb,
    DirectionsCardinalNorthWestAbb,
    DirectionsCardinalNorthBound,
    DirectionsCardinalNorthEastBound,
    DirectionsCardinalEastBound,
    DirectionsCardinalSouthEastBound,
    DirectionsCardinalSouthBound,
    DirectionsCardinalSouthWestBound,
    DirectionsCardinalWestBound,
    DirectionsCardinalNorthWestBound,
    MarkersMarkerWithName,
    MarkersGenericName,
    OsmBusStopNamed,
    OsmBusStop,
    OsmTrainStationNamed,
    OsmTrainStation,
    OsmTramStopNamed,
    OsmTramStop,
    OsmSubwayNamed,
    OsmSubway,
    OsmFerryTerminalNamed,
    OsmFerryTerminal,
    OsmMainEntrance,
    OsmEntrance,
    OsmEntranceNamedWithDestination,
    OsmEntranceWithDestination,
    DirectionsNearName,
    DirectionsApproachingName,
    DirectionsApproachingTransitStop,
    DirectionsStreetSettlement,
    DirectionsNearRoadAndSettlement,
    DirectionsTransitStopNearSettlement,
    DirectionsTransitStopNearPoi,
    DirectionsTransitStopStreetLocality,
    DirectionsTransitStopStreetLocalityBound,
    DirectionsTransitStopCommonNameBound,
    DirectionsTransitStopWithLandmark,
    DirectionsJunctionWithRef,
    DirectionsJunctionWithRefAndName,
    DirectionsRoadWithRefAndName,
    DirectionsOnRoad,
    DirectionsOnRoadAndSettlement,
    DirectionsOnRoadAtJunction,
    DirectionsAtJunctionInline,
    DirectionsRoadThenInline,
    DirectionsOnRoadAndSettlementSince,
    DirectionsTowardsSettlement,
    DirectionsAwayFromSettlement,
    DirectionsNearSettlementInline,
    DirectionsCloseToSettlementInline,
    DirectionsGenericTrain,
    DirectionsGenericTram,
    DirectionsCrossingWaterway,
    DirectionsCrossingRailwayGeneric,
    DirectionsGoingUnderRailway,
    DirectionsGoingUnderRailwayGeneric,
    DirectionsEnteringTunnel,
    DirectionsEnteringTunnelNamed,
    DirectionsEnteringTunnelVehicle,
    DirectionsEnteringTunnelNamedVehicle,
    StreetDescriptionIntersection,
    StreetDescriptionRelativeBefore,
    StreetDescriptionRelativeAfter,
    StreetDescriptionRelativeNear,
    StreetDescriptionBetween,
    StreetDescriptionUntil,
    StreetDescriptionSince,

    // Compass facing directions (stationary)
    DirectionsFacingN,
    DirectionsFacingNE,
    DirectionsFacingE,
    DirectionsFacingSE,
    DirectionsFacingS,
    DirectionsFacingSW,
    DirectionsFacingW,
    DirectionsFacingNW,

    // Compass heading directions (walking)
    DirectionsHeadingN,
    DirectionsHeadingNE,
    DirectionsHeadingE,
    DirectionsHeadingSE,
    DirectionsHeadingS,
    DirectionsHeadingSW,
    DirectionsHeadingW,
    DirectionsHeadingNW,

    // Compass traveling directions (vehicle)
    DirectionsTravelingN,
    DirectionsTravelingNE,
    DirectionsTravelingE,
    DirectionsTravelingSE,
    DirectionsTravelingS,
    DirectionsTravelingSW,
    DirectionsTravelingW,
    DirectionsTravelingNW,

    // Compass facing along road (stationary)
    DirectionsAlongFacingN,
    DirectionsAlongFacingNE,
    DirectionsAlongFacingE,
    DirectionsAlongFacingSE,
    DirectionsAlongFacingS,
    DirectionsAlongFacingSW,
    DirectionsAlongFacingW,
    DirectionsAlongFacingNW,

    // Compass heading along road (walking)
    DirectionsAlongHeadingN,
    DirectionsAlongHeadingNE,
    DirectionsAlongHeadingE,
    DirectionsAlongHeadingSE,
    DirectionsAlongHeadingS,
    DirectionsAlongHeadingSW,
    DirectionsAlongHeadingW,
    DirectionsAlongHeadingNW,

    // Compass traveling along road (vehicle)
    DirectionsAlongTravelingN,
    DirectionsAlongTravelingNE,
    DirectionsAlongTravelingE,
    DirectionsAlongTravelingSE,
    DirectionsAlongTravelingS,
    DirectionsAlongTravelingSW,
    DirectionsAlongTravelingW,
    DirectionsAlongTravelingNW,

    // Callout UI strings
    GeneralErrorFindLocationError,
    StationaryOnWay,
    CalloutsNothingToCallOutNow,
    CalloutsNoNearbyMarkers,

    // Assistant (Siri / voice shortcut) confirmations and errors, spoken by the
    // assistant rather than by Soundscape's own audio engine.
    ActionRouteStarted,
    ActionRouteStopped,
    ActionBeaconStarted,
    ActionBeaconStopped,
    ActionNoSuchRoute,
    ActionNoSuchMarker,
    ActionItemNotFound,
    ActionNoMarkersSaved,
    ActionNoLocation,
    ActionNoMapData,
    ActionNoRouteActive,
    ActionAtRouteStart,
    ActionAtRouteEnd,
    ActionNoOtherWaypoints,
    ActionServiceNotRunning,
    /** The name given to a place that nothing could name - see GeoEngine.getLocationDescription. */
    UnknownLocation,
    CalloutDetailSet,
    ActionNoSuchCalloutDetail,
    CalloutDetailSilent,
    CalloutDetailQuiet,
    CalloutDetailBalanced,
    CalloutDetailDetailed,
    MenuNoRoutes,

    // Left behind by the voice-control removal in 75c0bc59 and still translated, so the
    // list actions reuse them rather than adding new copy for the same sentences.
    VoiceCmdRoutesList,
    VoiceCmdMarkersList,
}
