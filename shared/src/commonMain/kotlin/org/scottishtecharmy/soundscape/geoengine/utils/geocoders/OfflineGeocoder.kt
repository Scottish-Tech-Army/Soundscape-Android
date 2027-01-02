package org.scottishtecharmy.soundscape.geoengine.utils.geocoders

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.withContext
import org.scottishtecharmy.soundscape.components.LocationSource
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.formatDistanceAndDirection
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.nearestSettlement
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.utils.PoiRankStrategy
import org.scottishtecharmy.soundscape.geoengine.utils.bestPoiForSpeech
import org.scottishtecharmy.soundscape.geoengine.utils.address.JapaneseAddress
import org.scottishtecharmy.soundscape.geoengine.utils.confectNamesForRoad
import org.scottishtecharmy.soundscape.geoengine.utils.findLineIntersectionPoint
import org.scottishtecharmy.soundscape.geoengine.utils.getDistanceToFeature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LineString
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Point
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.utils.addressCountryCode
import org.scottishtecharmy.soundscape.utils.deferredToLocationDescription

/**
 * How far along a street its only junction or landmark can be and still have a place described as
 * "near" it. Where there's something either side, or a heading, 10 metres is the limit and
 * anything further is "between" or "until" - this is for an address with neither to fall back on.
 */
private const val NEAR_SINGLE_LANDMARK_METRES = 100.0

/**
 * The OfflineGeocoder class abstracts away the use of map tile data on the phone for geocoding and
 * reverse geocoding. If the map tiles are present on the device already, this can be used without
 * any Internet connection.
 */
class OfflineGeocoder(
    val gridState: GridState,
    val settlementGrid: GridState,
    val tileSearch: TileSearcher? = null,
    private val analyticsLogger: (String) -> Unit = {},
    private val processor: (LocationDescription) -> Unit = {},
    /**
     * Which of the [PoiRankStrategy] prototypes to use when choosing between nearby POIs. Read
     * through a lambda on each call rather than captured once, so that flipping the debug setting
     * takes effect without restarting the service.
     */
    private val poiStrategy: () -> PoiRankStrategy = { PoiRankStrategy.default },
) : SoundscapeGeocoder() {

    // Cache of the last StreetDescription built by getAddressFromLngLat(), keyed by street name
    // and the GridState generation it was built from. createDescription() walks the whole
    // street's way graph plus every nearby house-number/POI tree, which isn't cheap - a caller
    // that repeatedly queries the same street against an unchanged grid (e.g. pressing "My
    // Location" more than once while stationary) shouldn't pay that cost again.
    internal var cachedStreetDescription: StreetDescription? = null
    internal var cachedStreetGeneration: Int = -1
    // Travel mode changes which junctions a description is built from, so it has to be part of the
    // cache key - otherwise stopping the car would keep serving the driving-mode description.
    internal var cachedStreetTravelMode: Boolean = false

    internal fun getOrBuildStreetDescription(
        streetName: String,
        nearbyWay: Way,
        localizedStrings: LocalizedStrings?,
        travelMode: Boolean = false
    ): StreetDescription {
        val cached = cachedStreetDescription
        if (cached != null &&
            cachedStreetGeneration == gridState.generation &&
            cachedStreetTravelMode == travelMode &&
            cached.name == streetName &&
            cached.ways.any { it.first == nearbyWay }
        ) {
            return cached
        }

        val description = StreetDescription(streetName, gridState, travelMode)
        description.createDescription(nearbyWay, localizedStrings)
        cachedStreetDescription = description
        cachedStreetGeneration = gridState.generation
        cachedStreetTravelMode = travelMode
        return description
    }

    fun addNamesFromGrid(treeId: TreeId, names: MutableSet<String>) {
        val features = settlementGrid.getFeatureTree(treeId).getAllCollection()
        for (feature in features) {
            val mvt = feature as MvtFeature
            // Either name could be the one typed - the local one off a sign, or the one in the
            // app's language
            for (name in listOfNotNull(mvt.name, mvt.translatedName)) {
                names.add(normalizeForSearch(name))
            }
        }
    }

    fun getSettlementNames(): Set<String> {
        val names = mutableSetOf<String>()

        addNamesFromGrid(TreeId.SETTLEMENT_CITY, names)
        addNamesFromGrid(TreeId.SETTLEMENT_TOWN, names)
        addNamesFromGrid(TreeId.SETTLEMENT_VILLAGE, names)
        addNamesFromGrid(TreeId.SETTLEMENT_HAMLET, names)

        return names
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override suspend fun getAddressFromLocationName(
        locationName: String,
        nearbyLocation: LngLatAlt,
        localizedStrings: LocalizedStrings?
    ): List<LocationDescription>? {
        analyticsLogger("offlineGeocode")

        val settlementNames = withContext(gridState.treeContext) {
            getSettlementNames()
        }
        return tileSearch?.search(nearbyLocation, locationName, localizedStrings, settlementNames)
    }

    override suspend fun searchByCategory(
        category: SearchCategory,
        name: String?,
        nearbyLocation: LngLatAlt,
        localizedStrings: LocalizedStrings?
    ): List<LocationDescription> {
        analyticsLogger("offlineCategorySearch")

        // Only the offline maps are searched. Without them, the search bar says there are none,
        // rather than giving an answer from the small area loaded around the user which looks
        // like a complete one.
        return tileSearch?.searchByCategory(
            nearbyLocation,
            category.values,
            category.specificTypes,
            name,
            localizedStrings,
            CATEGORY_SEARCH_LIMIT
        ).orEmpty()
    }

    private fun getNearestPointOnFeature(
        feature: Feature,
        location: LngLatAlt
    ): LngLatAlt {
        return getDistanceToFeature(location, feature, gridState.ruler).point
    }

    override suspend fun getAddressFromLngLat(
        userGeometry: UserGeometry,
        localizedStrings: LocalizedStrings?,
        ignoreHouseNumbers: Boolean
    ): LocationDescription? = reverseGeocode(
        userGeometry,
        localizedStrings,
        ignoreHouseNumbers,
        nameNearbyFeatures = true
    )

    /**
     * The address of a location which is itself a named feature - the address row on a POI's
     * details screen, say.
     *
     * Same as [getAddressFromLngLat] but without the fallbacks which answer with the name of a
     * nearby feature. Those are what let "My Location" say "James Gale Memorial" when there's no
     * street to be had, which is the right answer for someone asking where they are - but asked
     * for the memorial's own address, the nearest named feature to it *is* it, so the address
     * comes back as a copy of the name already at the top of the screen. Excluding the feature
     * itself wouldn't help: the answer would just become whatever unrelated POI is next nearest.
     * A street, a road or the settlement is the only kind of answer that reads as an address, so
     * that's all this considers.
     */
    suspend fun getAddressForFeature(
        userGeometry: UserGeometry,
        localizedStrings: LocalizedStrings?,
        ignoreHouseNumbers: Boolean
    ): LocationDescription? = reverseGeocode(
        userGeometry,
        localizedStrings,
        ignoreHouseNumbers,
        nameNearbyFeatures = false
    )

    private suspend fun reverseGeocode(
        userGeometry: UserGeometry,
        localizedStrings: LocalizedStrings?,
        ignoreHouseNumbers: Boolean,
        nameNearbyFeatures: Boolean
    ): LocationDescription? {

        val location = userGeometry.location
        // We can only use the local geocoder for local locations
        if (!gridState.isLocationWithinGrid(location))
            return null

        analyticsLogger("offlineReverseGeocode")

        // Most buildings in Japan are numbered within their block rather than along a street, and
        // that's how anyone there would say where they are
        val blockAddress by lazy { if (ignoreHouseNumbers) null else blockAddress(location) }

        var nearbyWay = userGeometry.mapMatchedWay
        if (nearbyWay == null) {
            // We're not map matched, so find the nearest way by searching
            val ways = gridState.getFeatureTree(TreeId.ROADS)
                .getNearestCollection(
                    location,
                    50.0,
                    5,
                    userGeometry.ruler
                )
            for (way in ways) {
                if ((way as Way).name != null) {
                    nearbyWay = way
                    break
                }
            }
        }
        if (nearbyWay != null) {
            // A pavement is described as the street it runs beside, which is only known once its
            // name has been confected. Nothing guarantees that has happened by now, and without
            // it the first answer was "On Pavement next to Filton Road".
            if (nearbyWay.isSidewalkOrCrossing() && (nearbyWay.properties?.get("pavement") == null))
                confectNamesForRoad(nearbyWay, gridState, localizedStrings)
            val pavement = (nearbyWay.properties?.get("pavement") as String?)
                .takeUnless { it.isNullOrEmpty() }
            val nearbyName = pavement
                ?.let { (nearbyWay.properties?.get("pavementTranslated") as String?) ?: it }
                ?: nearbyWay.getName(null, gridState, localizedStrings)
            if (nearbyName.isNotEmpty()) {
                // The street is followed and its house numbers found by its local name, which is
                // what the other Ways of it and the house numbers' addr:street carry. nearbyName
                // may be in the app's language instead, so it's only for saying.
                val streetKey = pavement ?: nearbyWay.name ?: nearbyName
                val description = getOrBuildStreetDescription(
                    streetKey, nearbyWay, localizedStrings,
                    // A train counts as travelling, not just something moving faster than 5m/s.
                    // Travel mode exists to keep confected path names out of a junction
                    // description for somebody who has no use for them (see StreetDescription's
                    // travelMode), and a passenger has even less use for "Path that joins Fifth
                    // Avenue and Great Western Road" than a driver does. inVehicle() alone is a
                    // bare speed check, so it was false through every station dwell and every
                    // slow stretch of line, and the description fell back to the walking one.
                    //
                    // RailMatchArbiter's lock rather than probablyOnTrain(), which is itself
                    // false while a train pulls away from a platform - moving too slowly to count
                    // as a vehicle and no longer standing still either.
                    userGeometry.inVehicle() || (userGeometry.mapMatchedRailway != null)
                )
                val nearestWay = description.nearestWayOnStreet(userGeometry.location)
                if ((nearestWay != null) && !ignoreHouseNumbers) {
                    val houseNumber =
                        description.findStreetNumber(nearestWay.first, userGeometry.location)
                    if (houseNumber.number.isNotEmpty()) {
                        // We've got a street number
                        val houseFeature = MvtFeature()
                        houseFeature.properties = hashMapOf()
                        houseFeature.properties?.let { props ->
                            props["housenumber"] = houseNumber.number
                            props["street"] = nearbyName
                            props["opposite"] = houseNumber.opposite
                        }
                        houseFeature.geometry = Point(userGeometry.location)
                        return houseFeature.deferredToLocationDescription(LocationSource.OfflineGeocoder)
                            .also(processor)
                            .also { it.calloutLocation = houseNumber.location }
                    }
                }
                blockAddress?.let { return it }
                // We couldn't get a street address, so try a descriptive address instead
                val heading = userGeometry.heading()
                val result = description.describeLocation(
                    userGeometry.location,
                    heading,
                    nearestWay?.first,
                    localizedStrings
                )
                var text = ""
                val formattedBehindDistance =
                    formatDistanceAndDirection(
                        result.behind.distance, null, localizedStrings,
                        speed = userGeometry.speed
                    )
                val formattedAheadDistance =
                    formatDistanceAndDirection(
                        result.ahead.distance, null, localizedStrings,
                        speed = userGeometry.speed
                    )
                // "just before"/"just after"/"until"/"since" all place the location relative to
                // the direction of travel, and describeLocation only knows which way that is from
                // a heading - without one it fills in ahead and behind arbitrarily, so those
                // phrasings would be actively misleading. Describing a point rather than someone
                // moving along a street (an address for somewhere the user tapped) therefore only
                // uses the forms which read the same in either direction: "between", and "near"
                // in place of "just before"/"just after".
                val directional = (heading != null)
                val closest = listOf(result.ahead, result.behind)
                    .filter { it.name.isNotEmpty() }
                    .minByOrNull { it.distance }
                if (
                    directional &&
                    (result.ahead.distance < 10.0) &&
                    ((result.ahead.distance < result.behind.distance) || result.behind.name.isEmpty())
                ) {
                    // If this is a street address, then it already includes the street name. Otherwise
                    // we want to add that in.
                    text = localizedStrings?.get(
                        StringKey.StreetDescriptionRelativeBefore, nearbyName, result.ahead.name
                    ) ?: "On $nearbyName just before ${result.ahead.name}"
                } else if (directional && (result.behind.distance < 10.0)) {
                    text = localizedStrings?.get(
                        StringKey.StreetDescriptionRelativeAfter, nearbyName, result.behind.name
                    ) ?: "On $nearbyName just after ${result.behind.name}"
                } else if (!directional && (closest != null) && (closest.distance < 10.0)) {
                    text = localizedStrings?.get(
                        StringKey.StreetDescriptionRelativeNear, nearbyName, closest.name
                    ) ?: "On $nearbyName near ${closest.name}"
                } else if (
                    result.ahead.name.isNotEmpty() && result.behind.name.isNotEmpty() &&
                    // Two ends with one description place nothing: "between path to Asda and
                    // path to Asda". The forms below say how far one of them is instead.
                    !result.ahead.name.equals(result.behind.name, ignoreCase = true)
                ) {
                    text = localizedStrings?.get(
                        StringKey.StreetDescriptionBetween,
                        nearbyName,
                        result.behind.name,
                        result.ahead.name
                    ) ?: "On $nearbyName between ${result.behind.name} and ${result.ahead.name}"
                } else if (directional) {
                    if (result.ahead.name.isNotEmpty()) {
                        text = localizedStrings?.get(
                            StringKey.StreetDescriptionUntil,
                            nearbyName,
                            formattedAheadDistance,
                            result.ahead.name
                        ) ?: "On $nearbyName, $formattedAheadDistance before ${result.ahead.name}"
                    } else if (result.behind.name.isNotEmpty()) {
                        text = localizedStrings?.get(
                            StringKey.StreetDescriptionSince,
                            nearbyName,
                            formattedBehindDistance,
                            result.behind.name
                        ) ?: "On $nearbyName, $formattedBehindDistance past ${result.behind.name}"
                    }
                }
                if (text.isNotEmpty()) {
                    return LocationDescription(text, userGeometry.location)
                }
                if (!nameNearbyFeatures) {
                    // There's a named street here but not enough along it to place the location
                    // by - only one junction or landmark, and no heading to say which side of it
                    // this is. "Near" reads the same from either side, so it can still be said of
                    // something a little way along; further off than that, the street on its own
                    // is still the address. Without this the answer came from the nearest way of
                    // any kind further down, which can be a path that's closer than the street
                    // the place is on.
                    if (!directional && (closest != null) &&
                        (closest.distance < NEAR_SINGLE_LANDMARK_METRES)
                    ) {
                        text = localizedStrings?.get(
                            StringKey.StreetDescriptionRelativeNear, nearbyName, closest.name
                        ) ?: "On $nearbyName near ${closest.name}"
                        return LocationDescription(text, userGeometry.location)
                    }
                    return LocationDescription(nearbyName, userGeometry.location)
                }
            }
        }

        blockAddress?.let { return it }

        if (nameNearbyFeatures) {
            // Check if we're near a bus/tram/train stop. This is useful when travelling on public transport
            val busStopTree = gridState.getFeatureTree(TreeId.TRANSIT_STOPS)
            val nearestBusStop = busStopTree.getNearestFeature(location, gridState.ruler, 20.0)
            if (nearestBusStop != null) {
                val busStopText = (nearestBusStop as MvtFeature).getText(localizedStrings)
                val stop = getNearestPointOnFeature(nearestBusStop, location)
                return LocationDescription(
                    name = busStopText.text,
                    location = stop,
                    calloutLocation = stop
                )
            }

            // Check if we're inside a POI
            val gridPoiTree = gridState.getFeatureTree(TreeId.POIS)
            val insidePois = gridPoiTree.getContainingPolygons(location)
            insidePois.forEach { poi ->
                val mvt = poi as MvtFeature
                if (!mvt.name.isNullOrEmpty()) {
                    // Inside it, so there's no direction to speak it from
                    val featureText = mvt.getText(localizedStrings)
                    return LocationDescription(
                        name = featureText.text,
                        location = getNearestPointOnFeature(mvt, location)
                    )
                }
            }

            // See if there are any nearby named POI. The name test goes into the tree query so
            // that the 10 item cap counts named POIs: previously ten un-named neighbours could
            // hide the eleventh, named one and drop us all the way through to the road and
            // settlement fallbacks below.
            val nearbyPois = gridPoiTree.getNearestCollection(
                location,
                300.0,
                10,
                gridState.ruler,
                include = { !(it as MvtFeature).name.isNullOrEmpty() }
            )
            bestPoiForSpeech(
                nearbyPois.features,
                location,
                gridState.ruler,
                poiStrategy()
            )?.let { best ->
                val mvt = best.feature as MvtFeature
                val poi = getNearestPointOnFeature(mvt, location)
                return LocationDescription(
                    name = mvt.getText(localizedStrings).text,
                    location = poi,
                    calloutLocation = poi,
                )
            }
        }

        val nearestSettlementName = nearestSettlement(settlementGrid, location).displayName

        // Check if the location is alongside a road/path
        val nearestRoad = gridState.getNearestFeature(
            TreeId.WAYS_SELECTION,
            gridState.ruler,
            location,
            100.0
        ) as Way?
        if (nearestRoad != null) {
            // We only want 'interesting' non-generic names i.e. no "Path" or "Service"
            val confectedName = nearestRoad.getName(null, gridState, localizedStrings, true)
            // A pavement is the nearest way to anywhere just off a street, and its address is the
            // street rather than "Pavement next to" it
            val pavement = (nearestRoad.properties?.get("pavement") as String?)
                .takeUnless { it.isNullOrEmpty() }
            val roadName = pavement
                ?.let { (nearestRoad.properties?.get("pavementTranslated") as String?) ?: it }
                ?: confectedName
            if (roadName.isNotEmpty()) {
                return if (nearestSettlementName != null) {
                    LocationDescription(
                        name = roadName,
                        location = location
                    )
                } else {
                    LocationDescription(
                        name = roadName,
                        location = location,
                    )
                }
            }
        }

        if (nearestSettlementName != null) {
            return LocationDescription(
                name = nearestSettlementName,
                location = location,
            )
        }

        return null
    }

    /**
     * The address of the nearest building to [location] that's numbered within its block, as most
     * in Japan are - see JapaneseAddress. Those have no street, so they're among the house numbers
     * StreetDescription has no street for.
     */
    private fun blockAddress(location: LngLatAlt): LocationDescription? {
        // Only in Japan, the same test japaneseAddress() makes before it writes one. Block numbers
        // are tagged elsewhere too - Kuwait, Bahrain, parts of Korea and Taiwan - and a block
        // address is preferred to the street one below, so without this a building tagged that way
        // would take priority and then, being outside Japan, be described as a bare house number
        // with no street at all.
        if (addressCountryCode(location) != "JP") return null

        val houses = gridState.gridStreetNumberTreeMap["null"]
            ?.getNearestCollection(
                location,
                50.0,
                // Enough to see past a whole block of buildings across the road - the tree measures
                // everything within the distance whatever the count, so asking for more is cheap
                32,
                gridState.ruler,
                include = { house ->
                    (house as MvtFeature).blockNumber != null &&
                        (JapaneseAddress.chome(house.quarter, house.neighbourhood) != null)
                }
            )
            ?.features
            ?: return null

        // A block is bounded by the roads around it, so a building you'd have to cross a road to
        // reach is in another one - and often in another chōme. The nearest building on this side
        // of the roads is the address to give; when they're all across one - standing in the middle
        // of a junction, say - the nearest is still a better answer than none.
        val nearest = (houses.firstOrNull { house ->
            !roadBetween(location, getNearestPointOnFeature(house, location))
        } ?: houses.firstOrNull()) as MvtFeature?
            ?: return null

        val houseFeature = MvtFeature()
        houseFeature.properties = hashMapOf()
        houseFeature.housenumber = nearest.housenumber
        houseFeature.blockNumber = nearest.blockNumber
        houseFeature.quarter = nearest.quarter
        houseFeature.neighbourhood = nearest.neighbourhood
        houseFeature.suburb = nearest.suburb
        houseFeature.geometry = Point(location)
        return houseFeature.deferredToLocationDescription(LocationSource.OfflineGeocoder)
            .also(processor)
            .also { it.calloutLocation = getNearestPointOnFeature(nearest, location) }
    }

    /** Whether a road runs between [from] and [to], so that they're in different blocks. */
    private fun roadBetween(from: LngLatAlt, to: LngLatAlt): Boolean {
        val between = LineString(from, to)
        // Paths aren't block boundaries - an alley or a walkway through a block would rule out
        // every building beyond it - so this is the roads on their own, whatever WAYS_SELECTION is
        return gridState.getFeatureTree(TreeId.ROADS)
            .getNearbyLine(between, 1.0, gridState.ruler)
            .features.any { road ->
                val line = road.geometry as? LineString ?: return@any false
                findLineIntersectionPoint(between.coordinates, line.coordinates) != null
            }
    }

    companion object {
        const val TAG = "OfflineGeocoder"

        private const val CATEGORY_SEARCH_LIMIT = 10
    }
}