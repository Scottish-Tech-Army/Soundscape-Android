package org.scottishtecharmy.soundscape.geoengine

import org.scottishtecharmy.soundscape.preferences.PreferenceDefaults
import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.audio.Earcons
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.AlongWayKind
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.utils.nextAlongWayFeature
import org.scottishtecharmy.soundscape.geoengine.utils.WayCursor
import org.scottishtecharmy.soundscape.geoengine.utils.WayContinuation
import org.scottishtecharmy.soundscape.geoengine.utils.AlongWayFeatureAhead
import org.scottishtecharmy.soundscape.geoengine.utils.forEachAlongWayFeatureAhead
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.utils.SuperCategoryId
import org.scottishtecharmy.soundscape.geoengine.utils.calculateHeadingOffset
import org.scottishtecharmy.soundscape.geoengine.utils.getDistanceAndCompassLabel
import org.scottishtecharmy.soundscape.geoengine.utils.getCompassLabelAbbreviated
import org.scottishtecharmy.soundscape.geoengine.utils.getCompassLabelFacingDirectionAlong
import org.scottishtecharmy.soundscape.geoengine.utils.getRelativeClockHourLabel
import org.scottishtecharmy.soundscape.geoengine.utils.getRelativeClockTime
import org.scottishtecharmy.soundscape.geoengine.utils.getRelativeLeftRightLabel
import org.scottishtecharmy.soundscape.geoengine.utils.normalizeHeading
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Point
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.PluralKey
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.i18n.TownName
import kotlin.math.abs
import kotlin.math.round
import kotlin.math.roundToInt

/**
 * The nearest settlement to a location, and whether it's a city.
 *
 * Cities are called out because they're large, often-merged conurbations: you can't sensibly be
 * "towards Glasgow" while already inside its urban area, so callers phrase those differently from
 * the discrete hamlet/village/town points a road passes near.
 */
data class NearestSettlement(val feature: MvtFeature?, val isCity: Boolean) {
    val name: String? get() = feature?.name
    val displayName: String? get() = feature?.displayName

    /** [displayName] as an argument for LocalizedStrings, which needs to know that it's a town's */
    val townName: TownName? get() = displayName?.let { TownName(it, isDistrict = feature?.featureType in districtTypes) }
}

private val districtTypes = setOf("suburb", "quarter", "neighbourhood", "city_block")

/**
 * The size tiers settlements are grouped into, smallest first, so that a caller which only cares
 * about larger places can say so - see [nearestSettlement]'s smallestTier.
 */
enum class SettlementTier { HAMLET, VILLAGE, TOWN, CITY }

/**
 * A settlement tier, the tree its features live in, and Nominatim's proximity for it: the
 * smaller and more local a settlement is, the closer you have to be for it to be the one worth
 * naming.
 */
private data class SettlementSearch(
    val tier: SettlementTier,
    val treeId: TreeId,
    val proximity: Double
)

// Smallest first, so nearestSettlement returns the most local settlement that's close enough.
private val settlementSearches = listOf(
    SettlementSearch(SettlementTier.HAMLET, TreeId.SETTLEMENT_HAMLET, 1000.0),
    SettlementSearch(SettlementTier.VILLAGE, TreeId.SETTLEMENT_VILLAGE, 2000.0),
    SettlementSearch(SettlementTier.TOWN, TreeId.SETTLEMENT_TOWN, 4000.0),
    SettlementSearch(SettlementTier.CITY, TreeId.SETTLEMENT_CITY, 15000.0),
)

/**
 * Finds the nearest settlement using Nominatim's proximities, so that the smaller and more local
 * a settlement is, the closer you have to be for it to be the one worth naming:
 *
 *     cities, municipalities, islands | 15 km
 *     towns, boroughs                 |  4 km
 *     villages, suburbs               |  2 km
 *     hamlets, farms, neighbourhoods  |  1 km
 *
 * Settlements live in their own low-zoom grid - the high-zoom tiles the rest of the geo engine
 * uses don't carry the "place" layer at all - so [settlementGrid] is a different GridState from
 * the one everything else is looked up in. Must be called from within its treeContext.
 *
 * @param smallestTier the smallest kind of settlement worth naming. Tiers below it are skipped
 * entirely rather than being widened out, so a caller which only wants towns gets a town within
 * 4 km or a city within 15 km, and otherwise nothing. Defaults to naming anything at all.
 */
fun nearestSettlement(
    settlementGrid: GridState,
    location: LngLatAlt,
    smallestTier: SettlementTier = SettlementTier.HAMLET
): NearestSettlement {
    val ruler = settlementGrid.ruler
    for (search in settlementSearches) {
        if (search.tier < smallestTier) continue
        val settlement = settlementGrid.getFeatureTree(search.treeId)
            .getNearestFeature(location, ruler, search.proximity) as MvtFeature?
        if (settlement?.name != null) {
            return NearestSettlement(settlement, search.tier == SettlementTier.CITY)
        }
    }
    return NearestSettlement(null, false)
}

/**
 * The values of the Directions mode setting (PreferenceKeys.DIRECTION_MODE), which says how a
 * callout gives the direction to a place.
 *
 * The direction the user is travelling or facing ("Heading north along Main Street") is always a
 * compass point, whatever the mode. The modes only decide how a place is placed relative to that:
 *
 *  COMPASS    | the default. Hear My Surroundings (Around Me, Ahead of Me, Nearby Markers, the
 *             | beacon's More Info) gives compass points - "200 metres, north" - and the
 *             | automatic callouts give left/right, as LEFT_RIGHT does.
 *  CLOCK_FACE | "at 2 o'clock", everywhere a place is given relative to the user
 *  DEGREES    | "at 45 degrees", likewise
 *  LEFT_RIGHT | "ahead left", likewise
 *
 * Before COMPASS existed the setting was "Relative directions mode", and only the automatic
 * callouts followed it. The stored values are unchanged, so a user who never chose a mode keeps
 * exactly the old behaviour, and one who did now hears that mode in Hear My Surroundings too.
 */
object DirectionMode {
    const val COMPASS = "Compass"
    const val CLOCK_FACE = "ClockFace"
    const val DEGREES = "Degrees"
    const val LEFT_RIGHT = "LeftRight"

    /**
     * The heading to give formatDistanceAndDirection for a Hear My Surroundings callout: null in
     * COMPASS mode, so that it says a compass point. Also null when there is no heading, as "on
     * your left" means nothing without one, so those always fall back to compass points.
     */
    fun hearMySurroundingsHeading(mode: String, userGeometry: UserGeometry): Double? =
        if (mode == COMPASS) null else userGeometry.heading()
}

/**
 * Distances are rounded so that they're as short as possible to read out, because every syllable
 * spoken is time the user isn't hearing the next callout:
 *
 *  small units (metres/feet) | below 100, to the nearest 5; from 100 up, to the nearest 10 so
 *                            | that there's no unit digit to read out ("110", not "114")
 *  big units (km/miles)      | below 10, to 1 decimal place; from 10 up, to a whole big unit.
 *                            | A trailing ".0" is always dropped - "1 km", never "1.0 km".
 *
 * Above [UserGeometry.BIG_UNIT_SPEED_THRESHOLD_MPS] big units are used whatever the distance -
 * see [speed].
 *
 * The iOS imperial docs are wrong, and in fact distances are all in feet and we can round in the
 * same way as metric.
 */
var metric = true

/**
 * A distance, and a direction if there is a [heading], as they are spoken: "1.2 kilometres, North
 * East". Text on screen asks for [abbreviatedUnit].
 *
 * @param abbreviatedUnit write the big unit as "km" rather than as a word. For text on screen;
 * never for speech, because voices don't agree on what to do with it. Of Google's, the Lithuanian
 * and Catalan ones say nothing at all for "km", and the Estonian, Romanian and Serbian ones read
 * it as a word of its own.
 * @param abbreviatedDirection use the abbreviated cardinal ("NW") rather than the word ("north
 * west"). For text on screen where space is tight; never for speech.
 * @param speed the user's speed in m/s, if known. Above
 * [UserGeometry.BIG_UNIT_SPEED_THRESHOLD_MPS] the distance is always given in big units
 * (kilometres/miles), as metre/foot precision is worthless at that speed. Callers with no idea of
 * the user's speed (UI showing a distance to a saved marker, say) leave it at the default and
 * always get small units for short distances.
 */
fun formatDistanceAndDirection(
    distance: Double,
    heading: Double?,
    localized: LocalizedStrings?,
    userHeading: Double? = null,
    directionMode: String = PreferenceDefaults.DIRECTION_MODE,
    forAccessibility: Boolean = false,
    speed: Double = 0.0,
    abbreviatedDirection: Boolean = false,
    abbreviatedUnit: Boolean = false,
): String {
    var units = distance
    var bigUnitDivisor = 100
    if (!metric) {
        units = (distance * 1.09361 * 3)
        bigUnitDivisor = (176 * 3)
    }

    val roundToNearest = if (units < 100) 5.0 else 10.0
    val roundedDistance = (units / roundToNearest).roundToInt() * roundToNearest

    val bigUnits = units / (bigUnitDivisor * 10.0)
    // Tenths of a big unit, which is what decides between the big unit roundings, and whether
    // there's enough distance to express in big units at all.
    val bigUnitTenths = round(bigUnits * 10)
    // Whole big units from 10 up, and any exact number of big units below that - there's nothing
    // for a decimal place to say about "1.0 km" that "1 km" doesn't.
    val bigUnitDecimals = if ((bigUnitTenths >= 100) || (bigUnitTenths % 10.0 == 0.0)) 0 else 1

    // At speed, small units are false precision and cost more to say than they're worth - unless
    // we're so close that big units would round down to nothing.
    val alwaysBigUnits =
        (speed > UserGeometry.BIG_UNIT_SPEED_THRESHOLD_MPS) && (bigUnitTenths >= 1)

    val distanceText: String
    if ((roundedDistance < 1000) && !alwaysBigUnits) {
        val wholeUnits = roundedDistance.toInt()
        val smallUnitKey = if (metric) PluralKey.DistanceMeters else PluralKey.DistanceFeet
        distanceText = localized?.getPlural(smallUnitKey, wholeUnits, wholeUnits.toString())
            ?: "$wholeUnits ${if (wholeUnits == 1) "metre" else "metres"}"
    } else {
        // A voice that doesn't say the decimal mark is given it as a word, as a screen reader is
        val markAsWord = forAccessibility ||
            (!abbreviatedUnit && (localized?.decimalMarkSpokenAsWord == true))
        val separator = decimalSeparator(localized, markAsWord)
        val formatted = formatDecimal(
            bigUnits,
            decimals = bigUnitDecimals,
            separator = separator,
            spaceFractionalDigits = markAsWord,
        )
        // Plural rules select on a whole number, but "1.4 km" isn't one, so the fraction never
        // reaches them. Which whole number stands in for it is a per-language question - French
        // and Portuguese take the singular for "1,4 kilomètre", where English takes the plural -
        // so ask the strings themselves rather than assuming.
        val quantity =
            if (bigUnitDecimals == 0) round(bigUnits).toInt()
            else localized?.fractionalPluralQuantity ?: 2
        val bigUnitKey = if (metric) {
            if (abbreviatedUnit && !forAccessibility) PluralKey.DistanceKm
            else PluralKey.DistanceKmA11y
        } else {
            PluralKey.DistanceMiles
        }
        // A unit that is spelled out has its own string for a decimal, because no whole number
        // selects the form that many languages put after one: Polish "1,4 kilometra" is neither
        // the "2 kilometry" nor the "5 kilometrów" that the plural rules can reach. The
        // abbreviation on screen doesn't inflect, so it stays with the plural.
        val fractionKey = when {
            bigUnitDecimals == 0 -> null
            bigUnitKey == PluralKey.DistanceKmA11y -> StringKey.DistanceKmFraction
            bigUnitKey == PluralKey.DistanceMiles -> StringKey.DistanceMilesFraction
            else -> null
        }
        distanceText =
            if ((fractionKey != null) && (localized != null)) localized.get(fractionKey, formatted)
            else localized?.getPlural(bigUnitKey, quantity, formatted) ?: "$formatted km"
    }

    var headingText = ""
    val listSeparator = localized?.listSeparator ?: ", "
    // Nothing is in a direction from where the user is standing: "Cowlairs Park; 0 metres, North"
    // is the bearing to whichever edge of the park happened to be nearest.
    if ((heading != null) && (roundedDistance > 0.0)) {
        if (userHeading == null) {
            if (localized != null) {
                if (abbreviatedDirection) {
                    headingText =
                        listSeparator + localized.get(getCompassLabelAbbreviated(heading.toInt()))
                } else {
                    // Spoken, so the language says the two together in its own grammar
                    return localized.get(getDistanceAndCompassLabel(heading.toInt()), distanceText)
                }
            }
        } else {
            // COMPASS gives left/right here: a caller that wants a compass point in that mode
            // passes no userHeading - see DirectionMode.
            when (directionMode) {
                DirectionMode.CLOCK_FACE -> {
                    val timeHeading = getRelativeClockTime(heading.toInt(), userHeading.toInt())
                    headingText = listSeparator +
                            (localized?.get(
                                StringKey.RelativeClockDirection,
                                localized.get(getRelativeClockHourLabel(timeHeading))
                            )
                                ?: "at $timeHeading o'clock")
                }

                DirectionMode.DEGREES -> {
                    val relativeHeading = (heading - userHeading)
                    val degrees = normalizeHeading(((relativeHeading / 5.0).roundToInt() * 5))
                    headingText = listSeparator +
                            (localized?.getPlural(PluralKey.RelativeDegreesDirection, degrees, degrees.toString())
                                ?: "at $degrees degrees")
                }

                else -> {
                    val labelKey = getRelativeLeftRightLabel((heading - userHeading).toInt())
                    headingText = listSeparator + (localized?.get(labelKey) ?: when (labelKey) {
                        StringKey.RelativeLeftRightDirectionAhead -> "Ahead"
                        StringKey.RelativeLeftRightDirectionAheadRight -> "Ahead to the right"
                        StringKey.RelativeLeftRightDirectionRight -> "Right"
                        StringKey.RelativeLeftRightDirectionBehindRight -> "Behind to the right"
                        StringKey.RelativeLeftRightDirectionBehind -> "Behind"
                        StringKey.RelativeLeftRightDirectionBehindLeft -> "Behind to the left"
                        StringKey.RelativeLeftRightDirectionLeft -> "Left"
                        StringKey.RelativeLeftRightDirectionAheadLeft -> "Ahead to the left"
                        else -> "Unknown"
                    })
                }
            }
        }
    }
    return "$distanceText$headingText"
}

internal fun decimalSeparator(localized: LocalizedStrings?, forAccessibility: Boolean): String {
    if (!forAccessibility) return localized?.get(StringKey.NumberDecimalSeparator) ?: "."
    // The spoken separator is a word between two numbers, so it needs a space either side. The
    // English string carries them (" point "), but every translation had lost them, which gave
    // "1przecinek5". So the spaces are added here rather than trusted to the strings.
    val word = localized?.get(StringKey.NumberDecimalSeparatorA11y)?.trim() ?: "point"
    return " $word "
}

internal fun formatDecimal(
    value: Double,
    decimals: Int,
    separator: String = ".",
    spaceFractionalDigits: Boolean = false,
): String {
    val factor = when (decimals) {
        0 -> 1L
        1 -> 10L
        2 -> 100L
        3 -> 1000L
        else -> 100L
    }
    val rounded = round(value * factor).toLong()
    val sign = if (rounded < 0) "-" else ""
    val absVal = abs(rounded)
    val whole = absVal / factor
    val frac = absVal % factor
    if (decimals == 0) return "$sign$whole"
    val fracStr = frac.toString().padStart(decimals, '0')
    val fracOut = if (spaceFractionalDigits) fracStr.toCharArray().joinToString(" ") else fracStr
    return "$sign$whole$separator$fracOut"
}

/**
 * How a road is named to someone travelling: its route number and its local street name together
 * where it has both, "A81 (Glasgow Road)".
 *
 * The number matters to a traveller in a way it doesn't to a pedestrian. It is how the road is
 * signposted and how it is talked about, and it is the part that stays put while the street name
 * changes along it - the A81 through Milngavie is Strathblane Road, then Glasgow Road, then Main
 * Street.
 *
 * Used both for the road being travelled along and for a road being crossed - see
 * AutoCallout.announceableCrossing, where a train passing over the A81 should say so rather than
 * naming only the street it happens to be called there.
 *
 * @param ref the road's route number, or null where it has none or shouldn't be spoken - a railway
 * line carries no road-style ref, so callers pass null for a train.
 * @param ownName the name the road actually carries in OSM ([MvtFeature.displayName]), which is
 * what the ref is worth pairing with.
 * @param describedName what [Way.getName] made of the road, used when there is no ref to pair
 * with. That may be a confected description rather than a real name, which is exactly why it is
 * kept separate from [ownName]: a road with a ref and no name of its own gets a description built
 * around the ref ("A779 that joins Tailend Moss and Old Deans Road"), and pairing *that* with the
 * ref produced "A91 (A91 that joins Mathieson Gardens and Middleflat)". Such a road is just its
 * number.
 */
fun roadNameWithRef(
    ref: String?,
    ownName: String?,
    describedName: String?,
    localized: LocalizedStrings?
): String? = when {
    ref == null -> describedName
    (ownName == null) || (ownName == ref) -> ref
    else -> localized?.get(StringKey.DirectionsRoadWithRefAndName, ref, ownName)
        ?: "$ref ($ownName)"
}

/**
 * Tracks the last railway station passed while travelling by train, so travel-mode reverse
 * geocoding can describe progress along the line as "distance since {station}" rather than just
 * naming the line - see [UserGeometry.probablyOnTrain]. A single reverse-geocode call has no
 * memory of previous ones, so this is held by the caller (AutoCallout) and passed in each time.
 */
class LastStationTracker {
    var name: String? = null
    var location: LngLatAlt? = null

    fun updateStation(newName: String, newLocation: LngLatAlt?) {
        name = newName
        location = newLocation
    }

    /**
     * Called when the ride the station was measured on has ended. A distance since a station is a
     * statement about progress along one journey, and means nothing once that journey is over -
     * see AutoCallout.buildCalloutForRoadSense, which decides when that has happened.
     */
    fun clear() {
        name = null
        location = null
    }
}

/**
 * Tracks how recently something notable (a major road junction, or a passed large POI) was last
 * announced while travelling by car/bus, so a quiet stretch with nothing major nearby can still
 * fall back to mentioning a minor road junction instead of staying silent indefinitely. A single
 * reverse-geocode call has no memory of previous ones, so this is held by the caller (AutoCallout)
 * and passed in/updated each time - see the junction selection in [travellingReverseGeocodeName]
 * and AutoCallout.buildCalloutForVehicleLandmark.
 */
class NotableVehicleEventTracker {
    private var lastEventTimestampMs: Long? = null

    fun recordEvent(timestampMilliseconds: Long) {
        lastEventTimestampMs = timestampMilliseconds
    }

    fun quietFor(timestampMilliseconds: Long, thresholdMilliseconds: Long): Boolean {
        val last = lastEventTimestampMs ?: return true
        return (timestampMilliseconds - last) > thresholdMilliseconds
    }
}

// How long nothing notable (major junction/large POI) needs to have been announced before a minor
// road junction becomes eligible for a callout too - see NotableVehicleEventTracker.
private const val MINOR_JUNCTION_QUIET_THRESHOLD_MS = 90_000L

// Highway junction "class" tiers (from the junction feature's "class" property - see
// extractHighwayJunctions), used to prefer major junctions and only fall back to minor ones after
// a quiet spell. Deliberately excludes paths/tracks/service roads and anything with no known class
// - a junction with an unrecognised or missing class is never called out.
private val majorHighwayJunctionClasses = setOf("motorway", "trunk", "primary")
private val minorHighwayJunctionClasses =
    setOf("secondary", "tertiary", "residential", "unclassified", "living_street")

// How small a settlement is worth naming alongside the road being travelled, keyed on the road's
// class (Way.featureValue - see translateProperties). A hamlet is a useful landmark on a country
// lane, but on a motorway it's a name nobody navigates by and one that's gone before it's been
// spoken - so the faster the road, the larger the settlement has to be to earn a mention. Roads
// not listed here (and railways, which have no road class) keep the default of naming anything.
private val roadClassSmallestSettlement = mapOf(
    "motorway" to SettlementTier.TOWN,
    "trunk" to SettlementTier.VILLAGE,
)

/**
 * @param text the text to actually speak.
 * @param dedupText the text to use for callout-history comparison - defaults to [text], but for
 * callouts that embed an ever-changing value (e.g. a live "distance since X") this should be the
 * same text with that value left out, so the callout can still dedup against an earlier one that
 * differs only in that value. See [PositionedString.dedupText].
 */
private data class ReverseGeocodeText(
    val text: String,
    val dedupText: String = text,
    val extraDedupText: String? = null
)

// How near a station has to be, measured along the line, to be the thing worth saying. "At" is
// symmetric - a station just behind is as much where the train is as one just ahead - while
// "approaching" only looks forward, and reaches far enough to be of use at line speed.
private const val stationAtDistanceMetres = 200.0
private const val stationApproachingDistanceMetres = 500.0

// How far along the road a junction is described as the one the vehicle is "at". Ahead reaches
// far enough to be heard before the exit at motorway speed; behind only covers the moment of
// passing, since a junction already passed is no longer where the vehicle is. With no direction of
// travel there is no telling ahead from behind, so both ways get the shorter reach.
private const val junctionAheadDistanceMetres = 500.0
private const val junctionBehindDistanceMetres = 200.0

/**
 * The nearest junction along the road from [cursor] that [eligible] accepts - see
 * AlongWayKind.HIGHWAY_JUNCTION. Followed by name or ref through other junctions, the same as the
 * transit stop lookahead, since a motorway is split into a new Way at every one of them; the
 * walk keeps to the carriageway rather than turning off down a slip road (see Way.isRamp).
 */
private fun highwayJunctionOnRoad(
    cursor: WayCursor,
    eligible: (MvtFeature) -> Boolean
): MvtFeature? {
    fun nearestFrom(from: WayCursor, maxDistance: Double): AlongWayFeatureAhead? {
        var found: AlongWayFeatureAhead? = null
        forEachAlongWayFeatureAhead(from, maxDistance, WayContinuation.SAME_ROAD) { ahead ->
            val junction = ahead.feature.feature
            if ((ahead.feature.kind == AlongWayKind.HIGHWAY_JUNCTION) &&
                (junction != null) && eligible(junction)
            ) {
                found = ahead
                false
            } else {
                true
            }
        }
        return found
    }

    val forwards = cursor.forwards
    val candidates = if (forwards == null) {
        listOfNotNull(nearestFrom(cursor, junctionBehindDistanceMetres))
    } else {
        listOfNotNull(
            nearestFrom(cursor, junctionAheadDistanceMetres),
            nearestFrom(cursor.copy(forwards = !forwards), junctionBehindDistanceMetres)
        )
    }
    return candidates.minByOrNull { it.distance }?.feature?.feature
}

/** The nearest named station within [maxDistance] along the line from [cursor], or null. */
private fun namedStationWithin(cursor: WayCursor, maxDistance: Double): AlongWayFeatureAhead? =
    nextAlongWayFeature(
        cursor, maxDistance, AlongWayKind.RAILWAY_STOP, WayContinuation.SAME_ROAD
    )?.takeIf { it.feature.name != null }

private fun travellingReverseGeocodeName(
    userGeometry: UserGeometry,
    gridState: GridState,
    settlementGrid: GridState,
    localized: LocalizedStrings?,
    lastStationTracker: LastStationTracker? = null,
    notableEventTracker: NotableVehicleEventTracker? = null,
    allowMinorJunctions: Boolean = true,
): ReverseGeocodeText? {
    val location = userGeometry.location
    if (!gridState.isLocationWithinGrid(location)) return null

    // Passing a bus/tram/train stop is announced separately - see
    // AutoCallout.buildCalloutForVehicleTransitStop - since it needs to sweep the path travelled
    // since the last location update (a point-radius check here would miss most stops, as this
    // function is only checked periodically and a stop's detection radius is easily crossed
    // between checks at driving speed).

    val probablyOnTrain = userGeometry.probablyOnTrain()

    // On a train, a station close by is the whole answer - the line and the settlement say nothing
    // a passenger wants at that moment. Measured along the rails rather than as the crow flies, so
    // "approaching" is 500m of travel rather than 500m of map, and so that a station behind can be
    // told from one ahead on a curving approach.
    if (probablyOnTrain) {
        val cursor = userGeometry.mapMatchedRailway?.let { userGeometry.cursorOn(it) }
        if (cursor != null) {
            val forwards = cursor.forwards
            // Without a direction of travel the walk goes both ways on its own, which is what
            // "either direction" wants - so this one call covers both when forwards is null.
            val nearAhead = namedStationWithin(cursor, stationAtDistanceMetres)
            val nearBehind = forwards?.let {
                namedStationWithin(cursor.copy(forwards = !it), stationAtDistanceMetres)
            }

            val at = listOfNotNull(nearAhead, nearBehind).minByOrNull { it.distance }
            if (at != null) {
                // Also what "since" counts from further down, so the two agree about which station
                // was last called at.
                lastStationTracker?.updateStation(at.feature.displayName!!, at.feature.point)
                return ReverseGeocodeText(
                    localized?.get(StringKey.DirectionsAtPoi, at.feature.displayName!!)
                        ?: "At ${at.feature.displayName}"
                )
            }

            // Only with a known direction: without one, the walk above would have reported a
            // station behind as though it were coming up.
            if (forwards != null) {
                val approaching = namedStationWithin(cursor, stationApproachingDistanceMetres)
                if (approaching != null) {
                    return ReverseGeocodeText(
                        localized?.get(StringKey.DirectionsApproachingName, approaching.feature.displayName!!)
                            ?: "Approaching ${approaching.feature.displayName}"
                    )
                }
            }
        }
    }

    // Prefer the map-matched way (the road/railway we're actually confirmed to be on) over an
    // independent nearest-feature search, which can pick the wrong road at junctions or parallel
    // carriageways. Since we're confirmed to be on it (rather than merely near it), phrase it as
    // "On X" rather than "Near X". A train is matched against the separate railway network -
    // there's no independent-search fallback for it, since a lower-confidence guess at a railway
    // line is much less useful than one for a road (you can't be "near" a railway in the way you
    // can be near a road, e.g. on a parallel street - either the matcher has locked onto the line
    // you're travelling on, or it hasn't).
    // This whole function only ever runs while in a vehicle (see AutoCallout.buildCalloutForRoadSense),
    // so the fallback search is restricted to TreeId.ROADS - a car/bus can't be on a footway/cycleway,
    // and TreeId.ROADS_AND_PATHS would otherwise let one get picked as the nearest "road".
    val nearestRoad = if (probablyOnTrain) {
        userGeometry.mapMatchedRailway
    } else {
        userGeometry.mapMatchedWay ?: gridState.getNearestFeature(
            TreeId.ROADS, gridState.ruler, location, 100.0
        ) as Way?
    }
    val roadName = nearestRoad?.getName(null, gridState, localized, true)?.takeIf { it.isNotEmpty() }

    // A numbered road keeps its identity across name changes: the A81 through Milngavie is
    // Strathblane Road, then Glasgow Road, then Main Street, but to someone travelling along it
    // that's one road, and re-announcing at each boundary is just noise. So where a road carries
    // a route number, that ref becomes both the dedup identity (see roadDedup below) and part of
    // the spoken name. Railway lines don't carry a road-style ref and have their own naming path
    // in Way.getName(), so trains are excluded.
    val roadRef = if (!probablyOnTrain) nearestRoad?.ref else null
    val spokenRoadName =
        roadNameWithRef(roadRef, nearestRoad?.displayName, roadName, localized)
    // Used in the dedup keys below in place of the spoken name, which embeds the street name and
    // so changes along an unchanged road.
    val roadIdentity = roadRef ?: roadName

    // A numbered road is identified by its ref alone: neither a change of street name nor a new
    // settlement alongside it means we've reached a different road, so neither is a reason to
    // announce it again. A road with no ref has nothing but its name to identify it, so it keeps
    // the fuller key and a genuine change of street still gets announced.
    fun roadDedup(fullKey: String): String = roadRef ?: fullKey

    // The direction of travel along a road (e.g. "Traveling north along M8") - using the
    // map-matched heading, which snaps to the road's own tangent (see UserGeometry.snappedHeading)
    // - is only meaningful for an actual road, not a railway line. Every road callout below goes
    // through roadPhrase() so they read consistently, rather than some saying "On M8" and others
    // "Traveling north along M8"; it only falls back to the bare "On M8" form when there's no
    // heading to work with (getCompassLabelFacingDirectionAlong has its own English fallback text
    // for a null localized, e.g. in tests, so this doesn't need to check for that separately).
    val travelHeadingDegrees = if (!probablyOnTrain) userGeometry.snappedHeading()?.toInt() else null
    fun roadPhrase(name: String): String =
        if (travelHeadingDegrees != null) {
            getCompassLabelFacingDirectionAlong(localized, travelHeadingDegrees, name, true, true)
        } else {
            localized?.get(StringKey.DirectionsOnRoad, name) ?: "On $name"
        }

    // The junction and settlement phrases are appended to roadPhrase(). English only needs a
    // space ("Traveling north along M8 at Junction 2"), but where both halves are whole sentences
    // (Tamil) they ran together with no pause, so the join is a string of its own.
    fun roadPhraseThen(phrase: String, inline: String): String =
        localized?.get(StringKey.DirectionsRoadThenInline, phrase, inline) ?: "$phrase $inline"

    // Check if we're at a highway junction (motorway exit, interchange etc.) on the road being
    // travelled - not relevant when travelling by train. Major junctions (motorway/trunk/primary)
    // are always eligible; minor ones only become eligible once nothing notable has been announced
    // for a while, so a quiet residential junction doesn't compete with a nearby motorway
    // interchange. Junctions with an unrecognised/missing class (this also covers paths/tracks/
    // service roads, which should never be called out) are never eligible.
    if (!probablyOnTrain && (nearestRoad != null)) {
        // The callout detail can rule minor junctions out altogether - see
        // CalloutVerbosity.travelMinorJunctions.
        val minorJunctionsEligible = allowMinorJunctions && (notableEventTracker?.quietFor(
            userGeometry.timestampMilliseconds, MINOR_JUNCTION_QUIET_THRESHOLD_MS
        ) ?: true)
        val nearestJunction = userGeometry.cursorOn(nearestRoad)?.let { cursor ->
            highwayJunctionOnRoad(cursor) { junction ->
                when (junction.properties?.get("class") as? String) {
                    in majorHighwayJunctionClasses -> true
                    in minorHighwayJunctionClasses -> minorJunctionsEligible
                    else -> false
                }
            }
        }
        if (nearestJunction != null) {
            val ref = nearestJunction.ref
            val name = nearestJunction.displayName
            val junctionText = if (ref != null) {
                if (name != null) {
                    localized?.get(StringKey.DirectionsJunctionWithRefAndName, ref, name)
                        ?: "Junction $ref, $name"
                } else {
                    localized?.get(StringKey.DirectionsJunctionWithRef, ref) ?: "Junction $ref"
                }
            } else {
                name
            }
            if (junctionText != null) {
                notableEventTracker?.recordEvent(userGeometry.timestampMilliseconds)
                // dedupText excludes the direction of travel (unlike the spoken text) - on a
                // winding road, the compass direction can shift tick to tick while the road and
                // junction stay the same, and that shouldn't be treated as a new thing to
                // announce (see the equivalent reasoning below for the plain "on road" callouts).
                if (spokenRoadName != null) {
                    return ReverseGeocodeText(
                        text = if (travelHeadingDegrees != null) {
                            roadPhraseThen(
                                roadPhrase(spokenRoadName),
                                localized?.get(StringKey.DirectionsAtJunctionInline, junctionText)
                                    ?: "at $junctionText"
                            )
                        } else {
                            localized?.get(
                                StringKey.DirectionsOnRoadAtJunction, spokenRoadName, junctionText
                            ) ?: "On $spokenRoadName at $junctionText"
                        },
                        // Unlike the callouts below, this key keeps the junction in it rather
                        // than collapsing to the road's identity - reaching a junction is a new
                        // thing to announce even though we're still on the same road.
                        dedupText = "On $roadIdentity at $junctionText",
                        // Having just been told we're at a junction on the A81, being told a few
                        // seconds later that we're still on the A81 adds nothing. So the junction
                        // callout also claims the plain road key that such a callout would use,
                        // which holds it off until the history expires. Only for a numbered road:
                        // a ref-less road's plain key varies with the settlement phrasing, so
                        // there's no single key to claim. See TrackedCallout.extraDedupText for
                        // why this is recorded separately rather than matched on.
                        extraDedupText = roadRef
                    )
                }
                return ReverseGeocodeText(
                    localized?.get(StringKey.DirectionsNearName, junctionText) ?: "Near $junctionText"
                )
            }
        }
    }

    // Check if we're inside a POI
    val gridPoiTree = gridState.getFeatureTree(TreeId.POIS)
    val insidePois = gridPoiTree.getContainingPolygons(location)
    for (poi in insidePois) {
        val mvtPoi = poi as MvtFeature
        val poiName = mvtPoi.displayName
        if (poiName != null) {
            return ReverseGeocodeText(
                localized?.get(StringKey.DirectionsAtPoi, poiName) ?: "At $poiName"
            )
        }
    }

    // Hamlet/village/town are discrete points a road passes near or through, so they're eligible
    // for the directional "towards X"/"away from X"/"near X" phrasing below. A city is a large,
    // often-merged conurbation where that phrasing would be misleading - you can't be "towards
    // Glasgow" while already inside its urban area - so it keeps the vaguer "close to" instead.
    // The road's own class sets a floor on how small a settlement can be and still be worth
    // naming - see roadClassSmallestSettlement.
    val settlement = nearestSettlement(
        settlementGrid, location,
        roadClassSmallestSettlement[nearestRoad?.featureValue] ?: SettlementTier.HAMLET
    )
    val nearestSettlementFeature = settlement.feature
    val nearestSettlementName = settlement.displayName
    val nearestSettlementIsCity = settlement.isCity

    if (spokenRoadName != null) {
        val phrase = roadPhrase(spokenRoadName)

        // Distance since the last station is only worth mentioning alongside something else worth
        // describing (a nearby settlement) - otherwise it ends up as a standalone callout that
        // fires on every location update as the distance keeps climbing, which is far too
        // frequent on its own (see real train-1/train-2.gpx replays).
        val sinceStationName = lastStationTracker?.name
        val sinceStationLocation = lastStationTracker?.location
        if (probablyOnTrain && (nearestSettlementName != null) &&
            (sinceStationName != null) && (sinceStationLocation != null)
        ) {
            // The distance climbs on every call, so it's never suppressed as a duplicate if it
            // were included in the dedup comparison - dedupText leaves it out, so this only
            // re-announces when the road/settlement/station combination actually changes.
            val distanceText = formatDistanceAndDirection(
                gridState.ruler.distance(location, sinceStationLocation), null, localized,
                speed = userGeometry.speed
            )
            return ReverseGeocodeText(
                text = localized?.get(
                    StringKey.DirectionsOnRoadAndSettlementSince,
                    spokenRoadName, settlement.townName, distanceText, sinceStationName
                ) ?: "On $spokenRoadName, close to $nearestSettlementName, $distanceText past $sinceStationName",
                // The station this is measured from is the whole key. The settlement is left out
                // for the same reason a numbered road's street name is (see roadDedup): at line
                // speed the nearest one changes almost every location update, so keying on it
                // re-announced the same stretch of the same journey over and over. The distance is
                // left out because it climbs on every call and would defeat deduping entirely. And
                // the line is left out because its name isn't stable enough to key on - the rail
                // matcher flickers onto depot sidings and adjacent lines mid-journey, and each
                // flicker would be a fresh announcement. What is left is the one thing that
                // genuinely marks progress: the last station called at. This key is never spoken,
                // so it needs no localizing.
                dedupText = "since $sinceStationName"
            )
        }

        // Trains don't get the directional towards/away from/near settlement phrasing below
        // (travelHeadingDegrees is always null for a train - see roadPhrase above), just a plain
        // settlement mention.
        if (probablyOnTrain) {
            return ReverseGeocodeText(
                text = if (nearestSettlementName != null) {
                    localized?.get(
                        StringKey.DirectionsOnRoadAndSettlement, spokenRoadName, settlement.townName
                    ) ?: "On $spokenRoadName and close to $nearestSettlementName"
                } else {
                    phrase
                },
                // The settlement is out of the key for the same reason as in the "since station"
                // case above - passing one isn't news about which line we're on. This is the form
                // used before any station has been tracked, so there's nothing else to mark
                // progress by and the line alone is the whole key. Equivalent to roadIdentity (a
                // train never carries a roadRef - see above), but expressed through spokenRoadName
                // so the compiler can see it's non-null in this branch.
                dedupText = "On $spokenRoadName"
            )
        }

        // A discrete settlement (hamlet/village/town) the road runs towards, away from, or past
        // gets phrased relative to the direction of travel; a city keeps the vaguer "close to"
        // (see nearestSettlementIsCity above). Both need a heading to work out the relative
        // bearing, so without one this falls through to the plain road/settlement mention below.
        val settlementLocation = (nearestSettlementFeature?.geometry as? Point)?.coordinates
        if ((nearestSettlementName != null) && (travelHeadingDegrees != null) &&
            (settlementLocation != null)
        ) {
            if (nearestSettlementIsCity) {
                return ReverseGeocodeText(
                    text = roadPhraseThen(
                        phrase,
                        localized?.get(StringKey.DirectionsCloseToSettlementInline, settlement.townName)
                            ?: "close to $nearestSettlementName"
                    ),
                    // The same key as every other road-and-settlement phrasing - see below.
                    dedupText = roadDedup("On $roadName and close to $nearestSettlementName")
                )
            }

            val headingOffset = calculateHeadingOffset(
                travelHeadingDegrees.toDouble(), gridState.ruler.bearing(location, settlementLocation)
            )
            val settlementPhrase = when {
                headingOffset <= 45.0 -> {
                    val distanceText = formatDistanceAndDirection(
                        gridState.ruler.distance(location, settlementLocation), null, localized,
                        speed = userGeometry.speed
                    )
                    localized?.get(
                        StringKey.DirectionsTowardsSettlement, settlement.townName, distanceText
                    ) ?: "towards $nearestSettlementName, $distanceText away"
                }
                headingOffset >= 135.0 -> {
                    val distanceText = formatDistanceAndDirection(
                        gridState.ruler.distance(location, settlementLocation), null, localized,
                        speed = userGeometry.speed
                    )
                    localized?.get(
                        StringKey.DirectionsAwayFromSettlement, settlement.townName, distanceText
                    ) ?: "away from $nearestSettlementName, $distanceText away"
                }
                else -> localized?.get(StringKey.DirectionsNearSettlementInline, settlement.townName)
                    ?: "near $nearestSettlementName"
            }
            return ReverseGeocodeText(
                text = roadPhraseThen(phrase, settlementPhrase),
                // Excludes the ever-changing distance (see the "since station" case above), the
                // direction of travel, and whether the settlement is ahead, alongside or behind.
                // On a winding road the compass direction shifts tick to tick, and in a housing
                // estate every turn swings the settlement from "towards" to "near" to "away from"
                // - each of which used to be a fresh key, so driving round a block re-announced
                // the street at every corner. Being on the same road by the same settlement is
                // the same thing to say, so all the road-and-settlement phrasings share one key,
                // and losing the heading (which drops to the plain form below) doesn't change it
                // either.
                dedupText = roadDedup("On $roadName and close to $nearestSettlementName")
            )
        }

        return ReverseGeocodeText(
            text = if (nearestSettlementName != null) {
                localized?.get(
                    StringKey.DirectionsOnRoadAndSettlement, spokenRoadName, settlement.townName
                ) ?: "On $spokenRoadName and close to $nearestSettlementName"
            } else {
                phrase
            },
            // Excludes the direction of travel (see the equivalent dedupText comments above) - on
            // a winding road, phrase's compass direction can shift tick to tick purely from the
            // road's own bends, well before the road or settlement actually changes.
            dedupText = if (nearestSettlementName != null) {
                roadDedup("On $roadName and close to $nearestSettlementName")
            } else {
                // Equivalent to roadIdentity, but expressed through roadDedup so the compiler
                // can see it's non-null in this branch (spokenRoadName already is).
                roadDedup(spokenRoadName)
            }
        )
    }

    if (nearestSettlementName != null) {
        return ReverseGeocodeText(
            localized?.get(StringKey.DirectionsNearName, settlement.townName)
                ?: "Near $nearestSettlementName"
        )
    }

    return null
}

/** Reverse geocodes a location into 1 of 4 possible states
 * - within a POI
 * - alongside a road
 * - general location
 * - unknown location.
 */
fun describeReverseGeocode(
    userGeometry: UserGeometry,
    gridState: GridState,
    settlementGrid: GridState,
    localized: LocalizedStrings?,
    lastStationTracker: LastStationTracker? = null,
    notableEventTracker: NotableVehicleEventTracker? = null,
    allowMinorJunctions: Boolean = true,
): PositionedString? {
    val description =
        travellingReverseGeocodeName(
            userGeometry, gridState, settlementGrid, localized, lastStationTracker,
            notableEventTracker, allowMinorJunctions
        ) ?: return null
    return PositionedString(
        text = description.text,
        dedupText = description.dedupText,
        extraDedupText = description.extraDedupText,
        // The location is kept for callout-history purposes (see TrackedCallout), but the audio
        // is deliberately not spatialized. Every phrasing above describes where the traveller
        // themselves is - the line they're on, the settlement they're near, how far they've come
        // since a station - so there's no feature for a bearing to point at, and the only
        // position available to point at is the traveller's own. Localizing it made the callout
        // play from wherever the vehicle was when the text was generated: harmless on foot, but
        // this callout is vehicle-only, and by the time a train's callout reaches the front of
        // the speech queue the train is a few hundred metres past that point. The source pinned
        // behind the listener, and a rear HRTF reads as quiet and dull - so a callout carrying no
        // directional information was being made harder to hear for the sake of it.
        location = userGeometry.location,
        // The original app's location earcon, which led its own "where you are" callouts.
        earcon = Earcons.SENSE_LOCATION,
        type = AudioType.STANDARD,
    )
}
