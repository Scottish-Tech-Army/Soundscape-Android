package org.scottishtecharmy.soundscape.geoengine.mvttranslation

import org.scottishtecharmy.soundscape.geoengine.TextForFeature
import org.scottishtecharmy.soundscape.geoengine.utils.ResourceMapper
import org.scottishtecharmy.soundscape.geoengine.utils.Side
import org.scottishtecharmy.soundscape.geoengine.utils.SuperCategoryId
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.streetKey
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.StringKey

private data class NaptanBoundDirection(val key: StringKey, val fallback: String)

// NaPTAN's `naptanBearing` tag is a compass letter (N/NE/E/SE/S/SW/W/NW) giving the direction of
// travel the stop serves - far more useful for a rider than the raw indicator above (which just
// describes the stop's position relative to some landmark, not which way the bus is heading).
private val naptanBearingDirections = mapOf(
    "N" to NaptanBoundDirection(StringKey.DirectionsCardinalNorthBound, "Northbound"),
    "NE" to NaptanBoundDirection(StringKey.DirectionsCardinalNorthEastBound, "Northeastbound"),
    "E" to NaptanBoundDirection(StringKey.DirectionsCardinalEastBound, "Eastbound"),
    "SE" to NaptanBoundDirection(StringKey.DirectionsCardinalSouthEastBound, "Southeastbound"),
    "S" to NaptanBoundDirection(StringKey.DirectionsCardinalSouthBound, "Southbound"),
    "SW" to NaptanBoundDirection(StringKey.DirectionsCardinalSouthWestBound, "Southwestbound"),
    "W" to NaptanBoundDirection(StringKey.DirectionsCardinalWestBound, "Westbound"),
    "NW" to NaptanBoundDirection(StringKey.DirectionsCardinalNorthWestBound, "Northwestbound"),
)

private data class NaptanBusStopName(val displayName: String, val landmark: String?)

// The words that some of NaPTAN's landmarks start with, to say where the stop is
private val naptanLandmarkPosition = Regex(
    "^(at|opp|opposite|o/s|outside|adj|adjacent|nr|near|before|after|next)\\.?\\s+(to\\s+)?",
    RegexOption.IGNORE_CASE
)

// "19", "44-66", "12a" or "No 235", which is a house number and not something anyone would recognise
private val houseNumbersOnly = Regex("(no\\.?\\s*)?\\d[\\d\\s,/&-]*[a-z]?\\.?", RegexOption.IGNORE_CASE)

/**
 * The place that a `naptanLandmark` names, or null if it doesn't name one. Around one in five of
 * Glasgow's begin with a word saying where the stop is relative to it ("at Primary School", "opp
 * Library", "o/s Church"). That can't follow the "for" that callouts put in front of a landmark, and
 * the abbreviations aren't words to a speech engine, so only the place itself is kept.
 */
internal fun naptanLandmarkName(landmark: String): String? =
    landmark.trim().replace(naptanLandmarkPosition, "").trim()
        .takeIf { it.isNotEmpty() && !houseNumbersOnly.matches(it) }

/**
 * Reformats a NaPTAN-imported bus stop's callout as "CommonName, Locality" - or "CommonName,
 * Locality Directionbound" when the stop's `naptanBearing` tag is present - e.g. "Main Street,
 * Milngavie Northeastbound". `naptanCommonName` is the identifying name people/timetables
 * actually use for a stop, which is often a nearby side-street or junction rather than the
 * literal road it sits on (`naptanStreet` - e.g. this stop's real street is "Woodburn Way", but
 * everyone knows the stop as "Main Street"), so CommonName rather than Street is what's spoken.
 * Only applies to features actually carrying NaPTAN tags (`naptanAtcoCode`) with a
 * `naptanCommonName` - otherwise the original name is returned unchanged, deliberately not
 * parsed for a fallback. `naptanLocalityName` isn't always available (e.g. missing for central
 * Glasgow stops in practice); when it's absent the locality is simply left out rather than
 * falling back to anything parsed from `name` - e.g. "Lynn Drive Westbound" instead of
 * "Lynn Drive, Milngavie Westbound".
 *
 * Also surfaces NaPTAN's optional `naptanLandmark` tag (a notable nearby feature, e.g. a shop,
 * the stop is positioned near) for the caller to append - e.g. "...Bus Stop for Marks & Spencer"
 * - skipped when it's essentially just repeating the CommonName/locality already spoken, which is
 * the common case (`naptanLandmark` is very often just a copy of `naptanCommonName`).
 */
private fun formatNaptanBusStopName(feature: MvtFeature, name: String, localized: LocalizedStrings?): NaptanBusStopName {
    val properties = feature.properties
    if (properties?.containsKey("naptanAtcoCode") != true) return NaptanBusStopName(name, null)
    val commonName = (properties["naptanCommonName"] as? String)?.trim()?.takeIf { it.isNotEmpty() }
        ?: return NaptanBusStopName(name, null)
    val locality = (properties["naptanLocalityName"] as? String)?.trim()?.takeIf { it.isNotEmpty() }

    val bound = (properties["naptanBearing"] as? String)?.let { naptanBearingDirections[it] }
    val direction = bound?.let { localized?.get(it.key) ?: it.fallback }
    val displayName = if (locality != null) {
        if (direction != null) {
            localized?.get(StringKey.DirectionsTransitStopStreetLocalityBound, commonName, locality, direction)
                ?: "$commonName, $locality $direction"
        } else {
            localized?.get(StringKey.DirectionsTransitStopStreetLocality, commonName, locality)
                ?: "$commonName, $locality"
        }
    } else if (direction != null) {
        localized?.get(StringKey.DirectionsTransitStopCommonNameBound, commonName, direction)
            ?: "$commonName $direction"
    } else {
        commonName
    }

    val landmark = (properties["naptanLandmark"] as? String)?.let { naptanLandmarkName(it) }?.takeIf {
        !it.equals(commonName, ignoreCase = true) && !it.equals(locality, ignoreCase = true)
    }
    return NaptanBusStopName(displayName, landmark)
}

open class MvtFeature : Feature() {
    /**
     * A railway or bus platform mapped as an area - OpenMapTiles puts these in the transportation
     * layer as class path, subclass platform. It's somewhere a path leads to - see
     * addPoiDestinations - so it's kept in TreeId.PLATFORMS, though not called out as a POI.
     */
    fun isPlatform(): Boolean =
        (featureType == "highway") && (featureValue == "platform") && (geometry.type == "Polygon")

    var osmId: Long = 0L
    var name: String? = null

    /**
     * The name in the app's language, where the map has one that differs from [name] - see
     * nameKeysForLanguage. [name] stays the local OSM name, because that's what other features
     * refer to it by: a house number's street, the other Ways of the same road. So anything
     * comparing names uses [name], and anything telling the user a name uses [displayName].
     */
    var translatedName: String? = null
    val displayName: String?
        get() = translatedName ?: name

    // The name streetKey was last worked out for, and its key, together so that a feature renamed
    // since never gives the old name's key
    private var nameKeyCache: Pair<String, String>? = null

    /**
     * The [streetKey] of [name], or null if it has none. A street description compares the names
     * of the Ways it meets and the roads around its houses many times over, and working out a key
     * is too much to do each time, so it's kept.
     */
    val nameStreetKey: String?
        get() {
            val current = name ?: return null
            nameKeyCache?.let { if (it.first === current) return it.second }
            val key = streetKey(current)
            nameKeyCache = Pair(current, key)
            return key
        }

    var ref: String? = null
    var housenumber: String? = null
    var street: String? = null

    /**
     * The parts of an address numbered within its block rather than along a street, as most in
     * Japan are - addr:block_number, addr:quarter, addr:neighbourhood and addr:suburb. See
     * JapaneseAddress.
     */
    var blockNumber: String? = null
    var quarter: String? = null
    var neighbourhood: String? = null
    var suburb: String? = null

    var side: Side? = null
    var streetConfidence: Boolean = false
    var featureClass: String? = null
    var featureSubClass: String? = null
    var featureType: String? = null
    var featureValue: String? = null
    var superCategory: SuperCategoryId = SuperCategoryId.UNCATEGORIZED

    /**
     * The nearest named road to this POI, associated at tile load time by
     * GridState.attachNearestWays(). It's used as a fallback "address" for POIs which have no
     * address of their own - a list full of un-named "Post Box" entries is much more useful when
     * each one says which street it's on. Null when the POI carries its own OSM address, or when
     * there's no named road close enough to it. The Way comes from the same grid as the POI, so
     * it's dropped along with everything else when the grid is rebuilt.
     */
    var nearestWay: Way? = null

    /**
     * The name of the settlement this POI is in, associated at tile load time alongside
     * [nearestWay]. Settlements aren't in the high-zoom tiles the POI itself came from - they're
     * looked up in the separate low-zoom settlement grid - which is why this is a plain name
     * rather than a feature reference.
     */
    var nearestSettlement: String? = null

    fun setProperty(key: String, value: Any) {
        (properties ?: HashMap()).also {
            it[key] = value
            properties = it
        }
    }

    fun copyProperties(other: MvtFeature) {
        osmId = other.osmId
        name = other.name
        translatedName = other.translatedName
        ref = other.ref
        housenumber = other.housenumber
        street = other.street
        blockNumber = other.blockNumber
        quarter = other.quarter
        neighbourhood = other.neighbourhood
        suburb = other.suburb
        side = other.side
        streetConfidence = other.streetConfidence
        featureClass = other.featureClass
        featureSubClass = other.featureSubClass
        featureType = other.featureType
        featureValue = other.featureValue
        superCategory = other.superCategory
        nearestWay = other.nearestWay
        nearestSettlement = other.nearestSettlement
    }

    /**
     * getText returns text describing the feature for callouts. Usually it returns a name
     * or if it doesn't have one then a localized description of the type of feature it is e.g. bike
     * parking, or style. Some types of Feature have more info e.g. bus stops and railway stations
     * name from the OSM tag rather than an actual name.
     *
     * [includeTransitTypeSuffix] controls whether a NaPTAN bus stop's name gets the generic
     * "Bus Stop" suffix appended (e.g. "Main Street, Milngavie Northeastbound Bus Stop") - wanted
     * for spoken callouts so the type is unambiguous, but redundant in a list like Places Nearby
     * where the stop is already shown/grouped as a bus stop.
     */
    fun getText(localized: LocalizedStrings?, includeTransitTypeSuffix: Boolean = true): TextForFeature {
        var generic = false
        val name = displayName
        val entranceType = properties?.get("entrance") as String?
        val featureValue = featureValue
        val isMarker = superCategory == SuperCategoryId.MARKER

        if (superCategory == SuperCategoryId.HOUSENUMBER) {
            return TextForFeature(name ?: housenumber ?: "", false)
        }

        if (isMarker) {
            // A marker saved without a note has an empty one, not none: joining that on gave
            // "Marker. Costa, ; 520 metres, West".
            val description = (properties?.get("description") as? String)?.takeIf { it.isNotBlank() }
            var text = name?.takeIf { it.isNotBlank() }
            if (description != null) {
                if (text != null)
                    text += ", $description"
                else
                    text = description
            }
            return if (text != null)
                TextForFeature(
                    localized?.get(StringKey.MarkersMarkerWithName, text) ?: "Marker. $text",
                    false
                )
            else
                TextForFeature(localized?.get(StringKey.MarkersGenericName) ?: "Marker", false)
        }

        var text = name

        // The default OSM descriptor is based on the feature class/subclass, but can be overridden
        // by more complex OSM tagging structures like transit stops.
        var osmFeatureKey: StringKey? = null

        val namedTransit = when (featureValue) {
            "bus_stop" -> Pair(StringKey.OsmBusStopNamed, StringKey.OsmBusStop)
            "station" -> Pair(StringKey.OsmTrainStationNamed, StringKey.OsmTrainStation)
            "tram_stop" -> Pair(StringKey.OsmTramStopNamed, StringKey.OsmTramStop)
            "subway" -> Pair(StringKey.OsmSubwayNamed, StringKey.OsmSubway)
            "ferry_terminal" -> Pair(StringKey.OsmFerryTerminalNamed, StringKey.OsmFerryTerminal)
            else -> null
        }
        if (namedTransit != null) {
            osmFeatureKey = namedTransit.second
            // English fallback text (used when localized == null, e.g. GPX-replay test tooling) needs
            // to match the specific transit type, not a bare "Transit" - a station/subway/ferry
            // terminal isn't a "stop", and a rider needs to know which kind of stop to look for.
            val genericFallback = when (featureValue) {
                "bus_stop" -> "Bus Stop"
                "station" -> "Train Station"
                "tram_stop" -> "Tram Stop"
                "subway" -> "Subway Station"
                "ferry_terminal" -> "Ferry Terminal"
                else -> "Transit"
            }
            val naptanName = if ((featureValue == "bus_stop") && (name != null)) {
                formatNaptanBusStopName(this, name, localized)
            } else {
                null
            }
            val displayName = naptanName?.displayName ?: name
            text = if (displayName != null) {
                if (featureValue == "bus_stop" && !includeTransitTypeSuffix)
                    displayName
                else
                    localized?.get(namedTransit.first, displayName) ?: "$displayName $genericFallback"
            } else
                localized?.get(namedTransit.second) ?: genericFallback

            naptanName?.landmark?.let { landmark ->
                text = localized?.get(StringKey.DirectionsTransitStopWithLandmark, text, landmark)
                    ?: "$text for $landmark"
            }
        }

        if (entranceType != null) {
            val entranceName = properties?.get("entrance_name") as String?
            val destinationName = text

            val entranceText =
                if (entranceType == "main")
                    localized?.get(StringKey.OsmMainEntrance) ?: "Main entrance"
                else
                    localized?.get(StringKey.OsmEntrance) ?: "Entrance"

            text = if (entranceName != null) {
                localized?.get(
                    StringKey.OsmEntranceNamedWithDestination,
                    destinationName,
                    entranceText,
                    entranceName,
                ) ?: "$destinationName $entranceText to $entranceName"
            } else {
                localized?.get(StringKey.OsmEntranceWithDestination, destinationName, entranceText)
                    ?: "$destinationName $entranceText"
            }
        }

        if ((featureClass == null) && (featureSubClass == null)) {
            return if (text == null)
                TextForFeature("", true)
            else
                TextForFeature(text, false)
        }

        val osmText = if (localized != null) {
            osmFeatureKey?.let { localized.get(it) }
                ?: specificTypeKey()?.let { localized.resolveFeatureClass(it) }
                ?: featureClass?.let { localized.resolveFeatureClass(it) }
                ?: featureSubClass?.let { localized.resolveFeatureClass(it) }
        } else {
            "OSM Feature $featureClass $featureSubClass"
        }
        var additionalText: String? = null
        if (text == null) {
            text = osmText
            generic = true
        } else {
            additionalText = osmText
        }
        val capitalizedText = text?.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase() else it.toString()
        }
        if (capitalizedText == null)
            return TextForFeature("", generic, additionalText)

        return TextForFeature(capitalizedText, generic, additionalText)
    }

    /**
     * A farmyard with no name of its own, and no place=farm within it to lend it one. It's called
     * "Farm": listed in Places Nearby, found by search, called out when walking and included in
     * Around Me and Ahead of Me. It's left out of the naming of paths, where "Path to Farm" says
     * nothing about which one. Travel mode never calls it out: that only announces landmarks with
     * real names.
     */
    fun isUnnamedFarmyard(): Boolean = (featureClass == "farmyard") && (name == null)

    /**
     * A name more specific than the class's, for the classes whose subclass says more. The
     * class names are broad - every pitch is a "Sports Field", and OpenMapTiles puts artworks,
     * galleries and arts centres all in "art_gallery" - so a skate park and a mural would
     * otherwise be called out as a Sports Field and a Gallery, and a guidepost and a tactile map
     * both as Information. The [GROUPING_CLASSES] put different kinds of place together too. Other
     * classes keep their class name first: a subclass such as a place of worship's religion isn't a
     * name for the place.
     *
     * Category search uses the same key, so that searching for "Map Board" finds exactly the
     * places that are called out as one.
     */
    fun specificTypeKey(): String? = when (featureClass) {
        // planetiler puts the pitch's sport in its subclass, sometimes several ("soccer;rugby")
        "pitch" -> featureSubClass?.substringBefore(';')?.let { sport ->
            ResourceMapper.qualifiedKey("pitch", sport) ?: sport
        }
        "art_gallery" ->
            if (featureSubClass == "artwork")
                ResourceMapper.qualifiedKey(
                    "artwork",
                    (properties?.get("artwork_type") as? String)?.substringBefore(';')
                ) ?: featureSubClass
            else
                featureSubClass
        // planetiler puts the information tag in the subclass. Values without a name of their own
        // stay "Information": a raw "office" or "terminal" would be mistaken for something else.
        "information" -> ResourceMapper.qualifiedKey("information", featureSubClass)
        // OpenMapTiles' attraction class covers viewpoints, zoos, aquariums, theme parks... and the
        // subclass says which: an unnamed viewpoint is "Viewpoint", not "Attraction". A subclass with
        // no word of its own falls back to the class.
        "attraction" -> featureSubClass
        // A platform mapped as an area is class path, subclass platform - see isPlatform. By its
        // class it would be a "Path", and a path leading onto it "Path to Path".
        "path" -> if (featureSubClass == "platform") "platform" else null
        in GROUPING_CLASSES -> featureSubClass
        else -> null
    }

    private companion object {
        /**
         * The OpenMapTiles classes which group several kinds of place, with the OSM tag's own value
         * in the subclass. Named by its class, a pub (class "beer") is an "Alcohol Shop", a charging
         * station a "Gas Station", a bookshop a "Library" and a ruin a "Castle". A subclass with no
         * name of its own falls back to the class.
         *
         * "entrance" isn't one of these, as its subclass is the kind of entrance: entrance=service
         * would become a "Road". See the class mapping in OpenMapTiles' layers/poi/class.sql.
         */
        val GROUPING_CLASSES = setOf(
            "alcohol_shop", "bar", "beer", "campsite", "car", "castle", "cemetery",
            "clothing_store", "college", "fast_food", "fuel", "golf", "grocery", "harbor",
            "hospital", "laundry", "library", "lodging", "music", "office", "park", "post",
            "school", "shop", "stadium", "swimming", "town_hall",
        )
    }
}
