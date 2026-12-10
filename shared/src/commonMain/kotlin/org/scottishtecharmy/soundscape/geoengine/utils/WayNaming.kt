package org.scottishtecharmy.soundscape.geoengine.utils

import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.isARailwayStation
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.BARRIER_END
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.BARRIER_START
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.GateKind
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Intersection
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.WayEnd
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.Ruler
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LineString
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.MultiPolygon
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Polygon
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.StringKey
import kotlin.math.abs

fun addSidewalk(
    currentRoad: Way,
    roadTree: FeatureTree,
    ruler: Ruler,
    strings: LocalizedStrings?,
): Boolean {

    var found = false
    if (currentRoad.isSidewalkOrCrossing()) {
        if (currentRoad.properties?.containsKey("pavement") == true)
            return true

        val line = currentRoad.geometry as LineString
        val start = line.coordinates.first()
        val end = line.coordinates.last()

        val startRoads = roadTree.getNearestCollection(
            location = start,
            distance = 20.0,
            maxCount = 25,
            ruler = ruler
        )
        val endRoads = roadTree.getNearestCollection(
            location = end,
            distance = 20.0,
            maxCount = 25,
            ruler = ruler
        )
        // Find common road that's near the start and the end of our road - ignoring any sidewalks
        var name: Any? = null
        var translatedName: String? = null
        for (road in startRoads) {
            if ((road as Way).isSidewalkOrCrossing()) continue
            name = road.name
            translatedName = road.translatedName
            if (name != null) {
                for (road2 in endRoads) {
                    if ((road2 as Way).isSidewalkOrCrossing()) continue
                    if (road2.name == name) {
                        // The distance between the pavement and the road should be similar at both ends.
                        val delta = abs(
                            ruler.distanceToLineString(
                                start,
                                road.geometry as LineString
                            ).distance -
                                    ruler.distanceToLineString(
                                        end,
                                        road2.geometry as LineString
                                    ).distance
                        )
                        if ((delta < 5.0) && (delta < currentRoad.length / 2)) {
                            found = true
                            break
                        }
                    }
                }
                if (found)
                    break
            }
        }

        if (found) {
            if (name != null) {
                val text = strings?.get(StringKey.ConfectNamePavementNextTo, name)
                    ?: "Pavement next to $name"
                currentRoad.name = text
                // The name is still made from the road's local name, since pavements are matched
                // by it, and the translated one is what's said.
                currentRoad.translatedName = translatedName?.let {
                    strings?.get(StringKey.ConfectNamePavementNextTo, it) ?: "Pavement next to $it"
                }
            } else {
                val text = strings?.get(StringKey.ConfectNamePavement)
                    ?: "Pavement"
                currentRoad.name = text
            }
        }
        (currentRoad.properties ?: HashMap()).also { properties ->
            // Set the property on the map (either the existing one or the new one)
            if (found) {
                properties["pavement"] = name.toString()
                if ((name != null) && (translatedName != null))
                    properties["pavementTranslated"] = translatedName
                else
                    properties.remove("pavementTranslated")
            } else {
                properties["pavement"] = ""
                properties.remove("pavementTranslated")
            }

            // Assign the map back to poi.properties, which is crucial if it was initially null
            currentRoad.properties = properties
        }
    }
    return found
}

/**
 * An unnamed bridge - usually the man_made=bridge outline drawn around a bridge - is something a
 * way passes over rather than somewhere it goes, and the way already says so ("Path via bridge").
 * As a destination it was "Path to Bridge", even "Motorway to Bridge", which tells nobody where
 * the way leads. A named bridge is a place in its own right and stays.
 */
private fun isUnnamedBridge(feature: Feature): Boolean =
    (feature as? MvtFeature)?.let { (it.featureClass == "bridge") && (it.name == null) } == true

// An unnamed farmyard is called "Farm", which says nothing about where a path leads
private fun isUnnamedFarmyard(feature: Feature): Boolean =
    (feature as? MvtFeature)?.isUnnamedFarmyard() == true

fun checkNearbyPoi(
    tree: FeatureTree,
    location: LngLatAlt,
    polygonPoiToCompare: Feature?,
    ruler: Ruler
): Feature? {

    // Get the nearest few features so that we can exclude polygonPoiToCompare, an unnamed
    // bridge and an unnamed farmyard. Otherwise we never find features within other Polygons like parks.
    val nearbyPois = tree.getNearestCollection(
        location = location,
        distance = 20.0,
        3,
        ruler = ruler
    )
    for (poi in nearbyPois) {
        // Return the startPoi so long as we haven't matched against the polygonEndPoi
        if ((poi != polygonPoiToCompare) && !isUnnamedBridge(poi) && !isUnnamedFarmyard(poi)) {
            return poi
        }
    }
    return null
}

/**
 * How far from a railway station a way can stop and still be the way to it. Wider than the 20m
 * other destinations are looked for within, because a station node usually sits in the middle of
 * its forecourt or booking hall rather than where the paths to it end - at Hillfoot it's 25m from
 * the foot of the steps. Only dead ends are looked at, so a path that carries on past a station
 * isn't named after it.
 */
private const val STATION_DEAD_END_METRES = 40.0

/** The junction at the far end of [wayAndDirection], as followWays returns it - see [farEndBarrier]. */
private fun farEndIntersection(wayAndDirection: Pair<Boolean, Way>): Intersection? =
    wayAndDirection.second.intersections[
        if (wayAndDirection.first) WayEnd.END.id else WayEnd.START.id
    ]

/** The nearest named railway station within [STATION_DEAD_END_METRES] of [location], if any. */
private fun stationBeside(location: LngLatAlt, gridState: GridState): Feature? =
    gridState.getFeatureTree(TreeId.TRANSIT_STOPS)
        .getNearestCollection(
            location = location,
            distance = STATION_DEAD_END_METRES,
            maxCount = 5,
            ruler = gridState.ruler
        )
        .firstOrNull { feature ->
            (feature is MvtFeature) && isARailwayStation(feature) && (feature.name != null)
        }

fun addPoiDestinations(
    way: Way,
    gridState: GridState,
    strings: LocalizedStrings?,
): Boolean {

    // We want to use the locations at the furthest extent of the way as the start and end points.
    val line = way.geometry as LineString
    var startLocation = line.coordinates.first()
    var endLocation = line.coordinates.last()

    val startIntersection = way.intersections[WayEnd.START.id]
    val endIntersection = way.intersections[WayEnd.END.id]
    val waysFromStart = mutableListOf<Pair<Boolean, Way>>()
    val waysFromEnd = mutableListOf<Pair<Boolean, Way>>()
    if (startIntersection != null) {
        way.followWays(startIntersection, waysFromStart, throughPavements = true)
        // When followWays from the start intersection will head towards the end of the line
        endLocation = if (waysFromStart.last().first)
            (waysFromStart.last().second.geometry as LineString).coordinates.last()
        else
            (waysFromStart.last().second.geometry as LineString).coordinates.first()
    }
    if (endIntersection != null) {
        way.followWays(endIntersection, waysFromEnd, throughPavements = true)
        // When followWays from the end intersection will head towards the start of the line
        startLocation = if (waysFromEnd.last().first)
            (waysFromEnd.last().second.geometry as LineString).coordinates.last()
        else
            (waysFromEnd.last().second.geometry as LineString).coordinates.first()
    }

    // An end at a gate that can't be got through stays a dead end: whatever is the other side of
    // the gate isn't where the way leads. waysFromStart heads towards the END of the line.
    val startAtGate = if (endIntersection != null)
        waysFromEnd.lastOrNull()?.let { farEndBarrier(it) } != null
    else
        way.properties?.get(BARRIER_START) != null
    val endAtGate = if (startIntersection != null)
        waysFromStart.lastOrNull()?.let { farEndBarrier(it) } != null
    else
        way.properties?.get(BARRIER_END) != null

    // Only add in destinations tag if they don't already exist
    val startDestinationAdded = startAtGate || (way.properties?.get("destination:backward") != null)
    val endDestinationAdded = endAtGate || (way.properties?.get("destination:forward") != null)

    if (startDestinationAdded && endDestinationAdded) return false

    // Does the unnamed way start or end near a Marker?
    val markerTree = gridState.markerTree
    var startPoi = markerTree?.getNearestFeature(
        location = startLocation,
        distance = 20.0,
        ruler = gridState.ruler
    )
    var endPoi = markerTree?.getNearestFeature(
        location = endLocation,
        distance = 20.0,
        ruler = gridState.ruler
    )

    // Does the unnamed way start or end near inside a POI? If we don't do this check, we can end
    // up with confusing confections inside parks where a path is described "to Park" when the
    // whole path is within the park, but one end is nearer the edge of it.
    // A platform comes first: a path that ends on one leads to the platform, though the station
    // around it may be mapped as an area too. Beside Milngavie station the short paths onto the
    // platforms were "Path to dead end" and "Path to Milngavie Station Entrance".
    val poiTree = gridState.getFeatureTree(TreeId.POIS)
    val platformTree = gridState.getFeatureTree(TreeId.PLATFORMS)
    val polygonStartPoi = platformTree.getContainingPolygons(startLocation).features.firstOrNull()
        ?: poiTree.getContainingPolygons(startLocation).features
            .firstOrNull { !isUnnamedBridge(it) && !isUnnamedFarmyard(it) }
    val polygonEndPoi = platformTree.getContainingPolygons(endLocation).features.firstOrNull()
        ?: poiTree.getContainingPolygons(endLocation).features
            .firstOrNull { !isUnnamedBridge(it) && !isUnnamedFarmyard(it) }
    if ((polygonEndPoi != null) || (polygonStartPoi != null)) {
        if (polygonEndPoi != polygonStartPoi) {
            // The way crosses across a polygon boundary
            if (startPoi == null) startPoi = polygonStartPoi
            if (endPoi == null) endPoi = polygonEndPoi
        }
    }

    // Does the unnamed way start or end near an entrance? These should take priority over other
    // types of POI as they are likely the most useful
    val entrancesTree = gridState.getFeatureTree(TreeId.ENTRANCES)
    if (startPoi == null)
        startPoi = checkNearbyPoi(entrancesTree, startLocation, polygonEndPoi, gridState.ruler)
    if (endPoi == null)
        endPoi = checkNearbyPoi(entrancesTree, endLocation, polygonStartPoi, gridState.ruler)

    // Does the unnamed way start or end near a Landmark or a place?
    val placesAndLandmarkTree = gridState.getFeatureTree(TreeId.PLACES_AND_LANDMARKS)
    if (startPoi == null)
        startPoi =
            checkNearbyPoi(placesAndLandmarkTree, startLocation, polygonEndPoi, gridState.ruler)
    if (endPoi == null)
        endPoi =
            checkNearbyPoi(placesAndLandmarkTree, endLocation, polygonStartPoi, gridState.ruler)

    val safetyTree = gridState.getFeatureTree(TreeId.SAFETY_POIS)
    if (startPoi == null) {
        startPoi = safetyTree.getContainingPolygons(startLocation).features.firstOrNull()
    }
    if (endPoi == null) {
        endPoi = safetyTree.getContainingPolygons(endLocation).features.firstOrNull()
    }

    // A way that just stops beside a railway station leads to the station: the path and steps
    // down from Milngavie Road to Hillfoot finish 25m from the station node, with nothing mapped
    // across the forecourt to the platforms, and were "Path to dead end via steps".
    val startIsDeadEnd = if (endIntersection != null)
        farEndIntersection(waysFromEnd.last()) == null
    else
        startIntersection == null
    val endIsDeadEnd = if (startIntersection != null)
        farEndIntersection(waysFromStart.last()) == null
    else
        endIntersection == null
    if ((startPoi == null) && startIsDeadEnd)
        startPoi = stationBeside(startLocation, gridState)
    if ((endPoi == null) && endIsDeadEnd)
        endPoi = stationBeside(endLocation, gridState)

    if (startAtGate) startPoi = null
    if (endAtGate) endPoi = null

    var addedDestinations = false

    if (startPoi != endPoi) {
        if (!startDestinationAdded) {
            val startName = (startPoi as MvtFeature?)?.getText(strings)?.text
            if (!startName.isNullOrEmpty()) {
                way.setProperty("destination:backward", startName)
                way.setProperty(
                    "$DESTINATION_KIND:backward",
                    startPoi.superCategory.name
                )
                addedDestinations = true
            }
        }
        if (!endDestinationAdded) {
            val endName = (endPoi as MvtFeature?)?.getText(strings)?.text
            if (!endName.isNullOrEmpty()) {
                way.setProperty("destination:forward", endName)
                way.setProperty(
                    "$DESTINATION_KIND:forward",
                    endPoi.superCategory.name
                )
                addedDestinations = true
            }
        }
    }
    return addedDestinations
}


// How close to the water the way has to be to count as running beside it. Measured against the real
// geometry around Milngavie: the path round Craigmaddie Reservoir sits 10-24m from the shore and the
// Allander Water path 11-38m from the river, while widening this starts pulling in ways that merely
// pass near a burn rather than follow it.
private const val WATER_ADJACENCY_DISTANCE_METRES = 25.0

// How much of the way has to be within that distance. This is an absolute length rather than a
// proportion because a path that follows a river for a couple of hundred metres and then turns
// inland is still "the path next to the river" - it's the length spent beside the water that makes
// the water worth naming, not how much of the path that happens to be. Calibrated against the
// riverside path at 55.931961,-4.305300, which runs 99m of its 124m within 25m of Allander Water.
private const val WATER_ADJACENCY_MIN_ALONGSIDE_METRES = 80.0

// A way shorter than the threshold above can still qualify, but then all of it has to be beside the
// water - there's no partial credit for a short way. Below this length it's not described this way
// at all: ways are split at every intersection, so a genuine riverside path arrives as several Ways,
// and for the shortest of those "next to the river" says less about where the way goes than the
// junction it joins.
private const val WATER_ADJACENCY_MIN_LENGTH_METRES = 30.0

// Sampling interval along the way. Fine enough to measure the length spent beside the water to
// within a few metres, coarse enough that even a kilometre of riverside path is ~100 distance
// calculations against a handful of candidates.
private const val WATER_ADJACENCY_SAMPLE_METRES = 10.0

/**
 * Distance from a point to the water's edge. A waterway is a LineString and measures directly; a
 * lake or reservoir is a Polygon, and it's the shore that matters, not the middle, so this measures
 * to the exterior ring. A path round a reservoir is 15m from the water but can easily be 300m from
 * its centroid, which no sane threshold would accept.
 */
private fun distanceToWaterEdge(point: LngLatAlt, water: Feature, ruler: Ruler): Double? {
    return when (val geometry = water.geometry) {
        is LineString -> ruler.distanceToLineString(point, geometry).distance
        is Polygon ->
            geometry.coordinates.minOfOrNull {
                ruler.distanceToLineString(point, LineString(it)).distance
            }
        is MultiPolygon ->
            geometry.coordinates.flatten().minOfOrNull {
                ruler.distanceToLineString(point, LineString(it)).distance
            }
        else -> null
    }
}

/**
 * Points spaced at most [WATER_ADJACENCY_SAMPLE_METRES] apart along the way, including both ends.
 * Sampling rather than using the way's own vertices matters because MVT geometry is simplified: a
 * long straight stretch beside a river can be a single segment with nothing in between to test.
 */
private fun sampleAlongLine(line: LineString, ruler: Ruler): List<LngLatAlt> {
    val samples = mutableListOf(line.coordinates.first())
    for (i in 0 until line.coordinates.size - 1) {
        val start = line.coordinates[i]
        val end = line.coordinates[i + 1]
        val segmentLength = ruler.distance(start, end)
        if (segmentLength <= 0.0) continue
        val steps = maxOf(1, (segmentLength / WATER_ADJACENCY_SAMPLE_METRES).toInt())
        val bearing = ruler.bearing(start, end)
        for (step in 1..steps) {
            samples.add(ruler.destination(start, segmentLength * step / steps, bearing))
        }
    }
    return samples
}

/**
 * "Path next to Allander Water" - the way's generic class noun joined to the water it follows.
 *
 * Composed on every call rather than assigned to way.name. The water's name is memoised in the
 * "waterside" property, so the expensive part still happens once per way per grid, and composing
 * the rest is a string join. Two reasons not to keep the finished text on the way:
 *
 * - the text depends on the LocalizedStrings passed in, so storing one caller's wording would
 *   hand it to the next caller whatever language they asked in;
 * - a name on the way is how the rest of the engine asks "is this named in OSM?" - see
 *   GridState.nearestNamedWay and StreetDescription, which use it to decide whether a way can
 *   serve as an address. A confected name is not an answer to that question.
 */
private fun nameForWaterside(way: Way, waterName: String, strings: LocalizedStrings?): String {
    val noun = way.genericClassName(strings)
    return strings?.get(StringKey.ConfectNameNextTo, noun, waterName)
        ?: "$noun next to $waterName"
}

/**
 * Names an un-named way after the river, burn or loch it follows, e.g. "Path next to Allander
 * Water" for the path at 55.931961,-4.305300, or "Path next to Craigmaddie Reservoir" for the one
 * round the reservoir at 55.948076,-4.300997. OSM leaves these paths un-named, but they're known
 * locally by the water they follow, and "Path" on its own tells a user nothing.
 *
 * Being *near* water isn't enough - a road crossing a river is near it too. The way has to run
 * alongside it for a meaningful distance: at least [WATER_ADJACENCY_MIN_ALONGSIDE_METRES] of it (or
 * all of it, if it's shorter than that) must lie within [WATER_ADJACENCY_DISTANCE_METRES] of the
 * same water. A road crossing a river is only beside it for the few metres either side of the
 * bridge, and fails. A path that follows the bank for a couple of hundred metres and then turns
 * inland still passes, because what earns the water its mention is the distance spent beside it,
 * not the proportion of the path that represents.
 *
 * Candidates are grouped by name before testing, because one body of water is many features: a
 * river is split into a chain of LineStrings, and a loch spanning the grid arrives as several
 * tile-clipped polygons. Testing each fragment separately would let a path fail against every
 * fragment of the very river it runs along. Where more than one water qualifies, the one the way
 * follows furthest wins.
 *
 * Returns the confected name, or null if the way doesn't follow any water.
 */
fun addWaterAdjacency(
    way: Way,
    gridState: GridState,
    strings: LocalizedStrings?,
): String? {

    // Memoised like addSidewalk's "pavement" property, so the rtree searches below happen at most
    // once per way per grid however often the way is described. The water's name is memoised rather
    // than the finished text, because the text depends on the LocalizedStrings passed in and the
    // same way can be described by callers holding different ones.
    val memo = way.properties?.get("waterside") as? String
    if (memo != null) {
        if (memo.isEmpty()) return null
        return nameForWaterside(way, memo, strings)
    }

    val line = way.geometry as? LineString
    if ((line == null) || (line.coordinates.size < 2)) return null

    val ruler = gridState.ruler

    // A way carrying a route number is already identified by it, so "A81 next to River Kelvin"
    // would add noise rather than context - the same reasoning getName() uses to treat a ref as a
    // non-generic name.
    val wayLength = ruler.lineLength(line)
    if ((way.ref != null) || (wayLength < WATER_ADJACENCY_MIN_LENGTH_METRES)) {
        way.setProperty("waterside", "")
        return null
    }

    val samples = sampleAlongLine(line, ruler)

    // Gather the water to test against with a single search from the way's midpoint, wide enough to
    // reach anything the exact test below could accept: no point of the way is more than half the
    // way's length from its midpoint, so nothing within the adjacency distance of the way can fall
    // outside this circle. Searching once from the middle rather than per sample point keeps this
    // to one pruned rtree search per tree without having to argue about probe spacing, and the
    // candidates it over-collects are discarded by the measurement that follows. FeatureTree's own
    // getNearbyLine now handles LineString entries too (see entryNearLine) and would be a tighter
    // fit here, but this search is deliberately per-name rather than per-feature, so switching it
    // over isn't a straight swap.
    val midpoint = ruler.along(line, wayLength / 2)
    val searchRadius = (wayLength / 2) + WATER_ADJACENCY_DISTANCE_METRES
    val candidatesByName = mutableMapOf<String, MutableList<Feature>>()
    // What to call each of those waters - the name in the app's language, where there is one.
    // Grouped by local name, since that's the one all the pieces of the same water share.
    val displayNames = mutableMapOf<String, String>()
    for (treeId in listOf(TreeId.NAMED_WATERWAYS, TreeId.NAMED_WATER_POLYGONS)) {
        val nearby = gridState.getFeatureTree(treeId).getNearbyCollection(
            location = midpoint,
            distance = searchRadius,
            ruler = ruler
        )
        for (feature in nearby) {
            val water = feature as? MvtFeature ?: continue
            val name = water.name ?: continue
            candidatesByName.getOrPut(name) { mutableListOf() }.add(feature)
            displayNames.getOrPut(name) { water.displayName ?: name }
        }
    }

    val required = minOf(WATER_ADJACENCY_MIN_ALONGSIDE_METRES, wayLength)
    var bestName: String? = null
    var bestAlongside = 0.0
    var bestMeanDistance = Double.MAX_VALUE
    for ((name, features) in candidatesByName) {
        val distances = samples.map { sample ->
            features.mapNotNull { distanceToWaterEdge(sample, it, ruler) }.minOrNull()
                ?: Double.MAX_VALUE
        }

        // The length of the way spent beside this water. A step counts only when both of its ends
        // are close, so a single sample that happens to fall near the water - the moment a road
        // crosses a river, say - contributes nothing.
        var alongside = 0.0
        for (index in 0 until samples.size - 1) {
            if ((distances[index] < WATER_ADJACENCY_DISTANCE_METRES) &&
                (distances[index + 1] < WATER_ADJACENCY_DISTANCE_METRES)
            ) {
                alongside += ruler.distance(samples[index], samples[index + 1])
            }
        }
        // The half-metre slack matters only for a way shorter than the alongside threshold, where
        // "required" is the way's own length and the summed sample steps can fall a hair short of
        // it through floating point.
        if (alongside + 0.5 < required) continue

        // Where several waters qualify, the one the way follows furthest wins, and the closer of
        // two it follows equally far - a path along a river bank that also clips the corner of a
        // pond is named after the river.
        val mean = distances.average()
        if ((alongside > bestAlongside) ||
            ((alongside == bestAlongside) && (mean < bestMeanDistance))
        ) {
            bestAlongside = alongside
            bestMeanDistance = mean
            bestName = name
        }
    }

    if (bestName == null) {
        way.setProperty("waterside", "")
        return null
    }

    val waterName = displayNames[bestName] ?: bestName
    val text = nameForWaterside(way, waterName, strings)
    way.setProperty("waterside", waterName)
    return text
}

/**
 * Confects a name for an un-named way, in descending order of how specifically the result
 * identifies it: the road a pavement runs beside, then the water the way follows, then the POIs at
 * either end. Water comes before POI destinations because a path that hugs a river for its whole
 * length is better described by the river than by whatever happens to sit at its two ends.
 *
 * Returns the name it confected, or null if it only added destination tags (which getName() folds
 * into the description itself) or found nothing to say.
 */
fun confectNamesForRoad(
    road: Way,
    gridState: GridState,
    strings: LocalizedStrings?,
): String? {

    // rtree searches take time and so we should avoid them where possible.

    val roadTree = gridState.getFeatureTree(TreeId.WAYS_SELECTION)
    // A named cycle-only path is still named as the pavement of the road it runs beside
    if ((road.name == null) || road.isCycleOnlyPath()) {

        if (addSidewalk(road, roadTree, gridState.ruler, strings)) {
            return road.name
        }

        addWaterAdjacency(road, gridState, strings)?.let { return it }

        addPoiDestinations(road, gridState, strings)
    }
    return null
}

/**
 * Recorded alongside each "destination:forward/backward" tag: what kind of thing the destination
 * is - [DESTINATION_KIND_ROAD] for a named road, otherwise the name of the POI's SuperCategoryId.
 * The destination itself is only a name, and whether a path leads to a street or a park or a shop
 * is what decides if it's worth announcing - see intersectionMeetsRoadTier.
 */
const val DESTINATION_KIND = "destination-kind"

/** The "dead-end:*" value of a way that just ends - see also [GateKind] for one ending at a gate */
const val DEAD_END = "dead-end"

/**
 * Appended to a GateKind tag in "dead-end:*" when the way to the gate is under
 * [SHORT_GATE_APPROACH_METRES], and is described as just the gate.
 */
const val GATE_ONLY_SUFFIX = "-only"
const val SHORT_GATE_APPROACH_METRES = 20.0

/**
 * The gate at the far end of [wayAndDirection], as followWays returns it - forwards means it was
 * entered at its START, so the far end is its END.
 */
fun farEndBarrier(wayAndDirection: Pair<Boolean, Way>): GateKind? =
    GateKind.fromTag(
        wayAndDirection.second.properties?.get(
            if (wayAndDirection.first) BARRIER_END else BARRIER_START
        )
    )
const val DESTINATION_KIND_ROAD = "road"

fun setDestinationTag(
    way: Way,
    forwards: Boolean,
    tagValue: String,
    deadEnd: Boolean = false,
    brunnelOrStepsValue: String
) {

    if (tagValue.isNotEmpty()) {
        val direction = if (forwards) "backward" else "forward"
        way.setProperty("${if (deadEnd) "dead-end" else "destination"}:$direction", tagValue)
        if (!deadEnd)
            way.setProperty("$DESTINATION_KIND:$direction", DESTINATION_KIND_ROAD)
    }
    if (brunnelOrStepsValue.isNotEmpty())
        way.setProperty("passes:${if (forwards) "backward" else "forward"}", brunnelOrStepsValue)
}

fun traverseIntersectionsConfectingNames(
    gridIntersections: HashMap<LngLatAlt, Intersection>,
    intersectionAccumulator: HashMap<LngLatAlt, Intersection> = hashMapOf()
) {
    // Go through every intersection and for any which have at least one named way, add
    // "destination tag" on it's un-named ways to indicate that they arrive there.
    for (intersection in gridIntersections) {
        // Add intersection to accumulator map
        intersectionAccumulator[intersection.key] = intersection.value

        // TODO: Perhaps we could use an intersection name here if there is more than one
        //  named way? e.g. Path to junction of Moor Road and Buchanan Street

        // Does the intersection have any named members? Not a pavement: a driveway crossing Bears
        // Way, the cycle path beside Milngavie Road at Hillfoot, was "Service to Bears Way" - the
        // cycle path is the road's pavement, not where the driveway goes.
        var namedRoadToUse: String? = null
        for (road in intersection.value.members) {
            if (road.isSidewalkOrCrossing()) continue
            if (namedRoadToUse == null) {
                // Only ever said ("Path to X"), so in the app's language where there is one
                namedRoadToUse = road.displayName
            }
        }
        // We've got a named road at this junction, so use if for any un-named roads
        for (road in intersection.value.members) {
            // Skip if the road is named
            if (road.name == null) {

                // We don't confect names for sidewalks or crossings as those will be named from the
                // adjacent road.
                if (road.isSidewalkOrCrossing())
                    continue

                val ways = mutableListOf<Pair<Boolean, Way>>()
                // Break out when the next way has a name
                road.followWays(intersection.value, ways, throughPavements = true) { way, _ ->
                    (way.name != null)
                }

                // followWays returns the chain ordered outwards from the named road, so the
                // bridge/steps/tunnel a way passes through on its way to that road are those at or
                // before it in the list. Accumulating as we walk back out means only the ways which
                // still have the steps ahead of them are described "via steps" - the way on the far
                // side has already been over them, and "Path to Moor Road via steps" there just
                // describes ground the user has covered. Where there's more than one, the last one
                // accumulated wins, which is the one nearest the way being tagged.
                var brunnelOrStepsValue = ""
                for (way in ways) {
                    if (way.second.featureSubClass == "steps") {
                        brunnelOrStepsValue = "steps"
                    } else if (way.second.properties?.get("brunnel") != null) {
                        brunnelOrStepsValue = way.second.properties?.get("brunnel").toString()
                    }

                    setDestinationTag(
                        way.second,
                        way.first,
                        namedRoadToUse ?: "",
                        false,
                        brunnelOrStepsValue
                    )
                }
            }
        }
        // Check for dead ends
        for (road in intersection.value.members) {
            val ways = mutableListOf<Pair<Boolean, Way>>()
            road.followWays(intersection.value, ways, throughPavements = true)
            val way = ways.last()
            if ((way.first and (way.second.intersections[WayEnd.END.id] == null)) or
                (!way.first and (way.second.intersections[WayEnd.START.id] == null))
            ) {
                // A dead end at a gate that can't be got through is described as that gate, and a
                // way that's barely more than the approach to it as just the gate
                val deadEnd = farEndBarrier(way)?.let { gate ->
                    if (ways.sumOf { it.second.length } < SHORT_GATE_APPROACH_METRES)
                        gate.tag + GATE_ONLY_SUFFIX
                    else
                        gate.tag
                } ?: DEAD_END
                for (eachWay in ways) {
                    // We currently label all roads, even named ones, with Dead End
                    setDestinationTag(eachWay.second, !eachWay.first, deadEnd, true, "")
                }
            }
        }
    }
}

/** Marks a path [markUntaggedPavements] decided is really a road's pavement. */
const val INFERRED_PAVEMENT = "pavement:inferred"

/** How far from a road's centre-line a path can run and still be its pavement. */
private const val inferredPavementMaxOffsetMetres = 12.0

/** Closer than this, a path is on the road rather than beside it. */
private const val inferredPavementMinOffsetMetres = 1.5

/** How much the path's offset from the road can vary along it - it has to run alongside. */
private const val inferredPavementOffsetToleranceMetres = 4.0

/** How far the path's direction can be from the road's. */
private const val inferredPavementMaxAngleDegrees = 25.0

/** Whether two ways are on the same level: the same layer, and both or neither a bridge or tunnel. */
private fun sameLevel(a: Way, b: Way): Boolean =
    ((a.properties?.get("layer")?.toString() ?: "0") == (b.properties?.get("layer")?.toString() ?: "0")) &&
        (a.properties?.get("brunnel") == b.properties?.get("brunnel"))

/**
 * Marks the unnamed footways, paths and shared-use cycleways which are really a road's pavement,
 * though they carry no `footway=sidewalk` tag, so that [Way.isSidewalkOrCrossing] treats them as
 * one - and [addSidewalk] names them "Pavement next to <road>" - exactly as it does a tagged pavement.
 *
 * Plenty of places map pavements as separate ways without saying what they are. The paths along
 * Akulaan in Ede are plain `highway=footway`, run its length ten metres from the centre-line, and
 * were described as "Path to Akulaan" - a path somewhere else, rather than the pavement of the
 * road the user is walking along.
 *
 * Each Way here runs between two junctions, so a pavement is judged a stretch at a time. A stretch
 * counts when its start, middle and end all lie beside one and the same named road, at much the
 * same distance from it, running the same way. A path which merely meets a road, crosses it, or
 * strays near it for part of its length fails one of those.
 */
fun markUntaggedPavements(paths: FeatureCollection, roadTree: FeatureTree, ruler: Ruler): Int {
    var marked = 0
    for (feature in paths) {
        val path = feature as? Way ?: continue
        if (path.featureType != "highway") continue
        // A shared-use cycleway beside a road is its pavement as much as a footway is
        if (path.featureValue !in setOf("footway", "path", "cycleway")) continue
        if ((path.name != null) || (path.properties?.get("footway") != null)) continue
        if (path.isSidewalkOrCrossing()) continue
        val line = path.geometry as LineString
        val length = path.length
        if (length < 2 * inferredPavementMinOffsetMetres) continue

        val samples = listOf(
            line.coordinates.first(),
            ruler.along(line, length / 2),
            line.coordinates.last(),
        )
        val middleHeading = ruler.distanceToLineString(samples[1], line).heading

        // The named roads near the middle of the path are the only ones it could be beside.
        val nearMiddle = roadTree.getNearestCollection(
            location = samples[1],
            distance = inferredPavementMaxOffsetMetres,
            maxCount = 10,
            ruler = ruler
        )
        // The roads near each sample, for measuring the offset to whichever candidate is tried
        // below. The same for every candidate, so searched once - and only once a candidate gets
        // that far. The middle sample's are nearMiddle's.
        val nearSamples by lazy {
            listOf(
                roadTree.getNearestCollection(
                    location = samples[0],
                    distance = inferredPavementMaxOffsetMetres,
                    maxCount = 10,
                    ruler = ruler
                ),
                nearMiddle,
                roadTree.getNearestCollection(
                    location = samples[2],
                    distance = inferredPavementMaxOffsetMetres,
                    maxCount = 10,
                    ruler = ruler
                ),
            )
        }
        val beside = nearMiddle.firstOrNull { candidate ->
            val road = candidate as Way
            val name = road.name ?: return@firstOrNull false
            if (road.isSidewalkOrCrossing() || road.isPath()) return@firstOrNull false
            // A road nobody can walk along has no pavement, and a path on another level - the
            // underpass beneath the Clydeside Expressway at Finnieston - only passes by.
            if (road.properties?.get("foot") == "no") return@firstOrNull false
            if (!sameLevel(path, road)) return@firstOrNull false
            // The road can be in several pieces, so each sample is measured to the nearest piece
            // carrying the same name.
            val offsets = samples.zip(nearSamples) { sample, nearby ->
                nearby.mapNotNull { other ->
                    val otherRoad = other as Way
                    if (otherRoad.name != name) null
                    else ruler.distanceToLineString(sample, otherRoad.geometry as LineString)
                }.minByOrNull { it.distance }
            }
            if (offsets.any { it == null }) return@firstOrNull false
            val distances = offsets.map { it!!.distance }
            if (distances.any {
                    (it < inferredPavementMinOffsetMetres) || (it > inferredPavementMaxOffsetMetres)
                }
            ) return@firstOrNull false
            if (distances.max() - distances.min() > inferredPavementOffsetToleranceMetres) {
                return@firstOrNull false
            }
            calculateSmallestAngleBetweenLines(middleHeading, offsets[1]!!.heading) <=
                inferredPavementMaxAngleDegrees
        }
        if (beside != null) {
            val properties = path.properties ?: HashMap<String, Any?>().also { path.properties = it }
            properties[INFERRED_PAVEMENT] = "yes"
            marked++
        }
    }
    return marked
}
