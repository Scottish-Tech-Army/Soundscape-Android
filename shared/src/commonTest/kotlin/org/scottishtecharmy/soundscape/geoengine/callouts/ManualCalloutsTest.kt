@file:OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)

package org.scottishtecharmy.soundscape.geoengine.callouts

import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.audio.Earcons
import org.scottishtecharmy.soundscape.geoengine.DirectionMode
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.utils.FeatureTree
import org.scottishtecharmy.soundscape.geoengine.utils.SuperCategoryId
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.SoundscapeGeocoder
import org.scottishtecharmy.soundscape.geoengine.utils.getDestinationCoordinate
import org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Point
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.PluralKey
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Minimal [LocalizedStrings] stub that encodes exactly which [StringKey] (and arguments) was
 * resolved, so tests can assert on the precise callout that was built without pulling in the real
 * Compose string-resource bundle. Mirrors the equivalent fake used by the MVT-tile-backed tests in
 * app/src/test (see IntersectionsTestMvt.kt's FakeLocalizedStrings).
 */
private class FakeLocalizedStrings : LocalizedStrings {
    override fun get(key: StringKey, vararg args: Any?): String =
        "$key(${args.joinToString(", ")})"

    override fun getOrNull(key: StringKey, vararg args: Any?): String? = get(key, *args)

    override fun getPlural(key: PluralKey, quantity: Int, vararg args: Any?): String =
        "$key(${args.joinToString(", ")})"

    override fun resolveFeatureClass(key: String): String? = null
}

private class FakeGeocoder(private val result: LocationDescription?) : SoundscapeGeocoder() {
    override suspend fun getAddressFromLngLat(
        userGeometry: UserGeometry,
        localizedStrings: LocalizedStrings?,
        ignoreHouseNumbers: Boolean
    ): LocationDescription? = result
}

private fun landmark(name: String, location: LngLatAlt): MvtFeature =
    MvtFeature().apply {
        this.name = name
        geometry = Point(location)
    }

private fun marker(name: String, location: LngLatAlt): MvtFeature =
    MvtFeature().apply {
        this.name = name
        superCategory = SuperCategoryId.MARKER
        geometry = Point(location)
    }

class ManualCalloutsTest {

    private val strings = FakeLocalizedStrings()

    // ---- a marker's text -----------------------------------------------------------------

    /** A marker saved without a note has an empty one, which used to be joined on: "Costa, ". */
    @Test
    fun markerWithAnEmptyNoteIsJustItsName() {
        val costa = marker("Costa", LngLatAlt(0.0, 0.0))
        costa.setProperty("description", "")
        assertEquals("MarkersMarkerWithName(Costa)", costa.getText(strings).text)
        costa.setProperty("description", "  ")
        assertEquals("MarkersMarkerWithName(Costa)", costa.getText(strings).text)
        costa.setProperty("description", "by the door")
        assertEquals("MarkersMarkerWithName(Costa, by the door)", costa.getText(strings).text)
    }

    // ---- buildMyLocationCallout ----------------------------------------------------------

    @Test
    fun myLocation_invalidLocation_returnsLocationError() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))
        val callout = buildMyLocationCallout(
            userGeometry = userGeometry,
            hasValidLocation = false,
            geocoder = SoundscapeGeocoder(),
            localizedStrings = strings,
            gridState = GridState(),
        )
        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.GeneralErrorFindLocationError), callout.positionedStrings[0].text)
    }

    @Test
    fun myLocation_geocoderResult_returnsFacingDirectionThenAddressName() {
        val location = LngLatAlt(-2.657, 51.430)
        val userGeometry = UserGeometry(location = location, phoneHeading = 90.0)
        val geocoded = LocationDescription(name = "1 Main Street", location = location)

        val callout = buildMyLocationCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            geocoder = FakeGeocoder(geocoded),
            localizedStrings = strings,
            gridState = GridState(),
        )

        assertNotNull(callout)
        assertEquals(2, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.DirectionsFacingE), callout.positionedStrings[0].text)
        assertEquals("1 Main Street", callout.positionedStrings[1].text)
    }

    @Test
    fun myLocation_noGeocoder_orientationAndRoadName_returnsFacingDirectionAlongRoad() {
        val userGeometry = UserGeometry(
            location = LngLatAlt(-2.657, 51.430),
            phoneHeading = 90.0,
            mapMatchedWay = Way().apply { name = "Test Road" },
        )

        val callout = buildMyLocationCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            geocoder = FakeGeocoder(null),
            localizedStrings = strings,
            gridState = GridState(),
        )

        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(
            strings.get(StringKey.DirectionsAlongFacingE, "Test Road"),
            callout.positionedStrings[0].text
        )
    }

    @Test
    fun myLocation_noGeocoder_orientationOnly_returnsFacingDirection() {
        val userGeometry = UserGeometry(
            location = LngLatAlt(-2.657, 51.430),
            phoneHeading = 90.0,
        )

        val callout = buildMyLocationCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            geocoder = FakeGeocoder(null),
            localizedStrings = strings,
            gridState = GridState(),
        )

        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.DirectionsFacingE), callout.positionedStrings[0].text)
    }

    @Test
    fun myLocation_noGeocoder_roadNameOnly_returnsStationaryOnWay() {
        val userGeometry = UserGeometry(
            location = LngLatAlt(-2.657, 51.430),
            mapMatchedWay = Way().apply { name = "Test Road" },
        )

        val callout = buildMyLocationCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            geocoder = FakeGeocoder(null),
            localizedStrings = strings,
            gridState = GridState(),
        )

        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(
            strings.get(StringKey.StationaryOnWay, "Test Road"),
            callout.positionedStrings[0].text
        )
    }

    @Test
    fun myLocation_noGeocoder_neitherOrientationNorRoad_returnsLocationError() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))

        val callout = buildMyLocationCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            geocoder = FakeGeocoder(null),
            localizedStrings = strings,
            gridState = GridState(),
        )

        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.GeneralErrorFindLocationError), callout.positionedStrings[0].text)
    }

    // ---- buildWhatsAroundMeCallout ---------------------------------------------------------

    @Test
    fun whatsAroundMe_invalidLocation_returnsLocationError() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))
        val callout = buildWhatsAroundMeCallout(
            userGeometry = userGeometry,
            hasValidLocation = false,
            localizedStrings = strings,
            gridState = GridState(),
        )
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.GeneralErrorFindLocationError), callout.positionedStrings[0].text)
    }

    @Test
    fun whatsAroundMe_fourDirections_returnsOneLandmarkPerDirectionInSouthWestNorthEastOrder() {
        val origin = LngLatAlt(-2.657, 51.430)
        val north = getDestinationCoordinate(origin, 0.0, 100.0)
        val east = getDestinationCoordinate(origin, 90.0, 100.0)
        val south = getDestinationCoordinate(origin, 180.0, 100.0)
        val west = getDestinationCoordinate(origin, 270.0, 100.0)

        val collection = FeatureCollection().apply {
            addFeature(landmark("North Point", north))
            addFeature(landmark("East Point", east))
            addFeature(landmark("South Point", south))
            addFeature(landmark("West Point", west))
        }

        val gridState = GridState()
        gridState.featureTrees[TreeId.PLACES_AND_LANDMARKS.id] = FeatureTree(collection)

        val userGeometry = UserGeometry(location = origin, phoneHeading = 0.0)

        val callout = buildWhatsAroundMeCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
        )

        assertEquals(4, callout.positionedStrings.size)
        // Individual direction segments (behind/left/ahead/right) are indexed south, west, north,
        // east when heading is due north - see getIndividualDirectionSegments.
        assertTrue(callout.positionedStrings[0].text.startsWith("South Point; "))
        assertTrue(callout.positionedStrings[1].text.startsWith("West Point; "))
        assertTrue(callout.positionedStrings[2].text.startsWith("North Point; "))
        assertTrue(callout.positionedStrings[3].text.startsWith("East Point; "))
        for (positionedString in callout.positionedStrings) {
            assertEquals(Earcons.SENSE_POI, positionedString.earcon)
            assertEquals(AudioType.LOCALIZED, positionedString.type)
        }
    }

    // ---- buildAheadOfMeCallout --------------------------------------------------------------

    @Test
    fun aheadOfMe_invalidLocation_returnsLocationError() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))
        val callout = buildAheadOfMeCallout(
            userGeometry = userGeometry,
            hasValidLocation = false,
            localizedStrings = strings,
            gridState = GridState(),
        )
        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.GeneralErrorFindLocationError), callout.positionedStrings[0].text)
    }

    @Test
    fun aheadOfMe_featureAheadIncluded_featureBehindExcluded() {
        val origin = LngLatAlt(-2.657, 51.430)
        val ahead = getDestinationCoordinate(origin, 0.0, 200.0)
        val behind = getDestinationCoordinate(origin, 180.0, 200.0)

        val collection = FeatureCollection().apply {
            addFeature(landmark("Ahead Landmark", ahead))
            addFeature(landmark("Behind Landmark", behind))
        }

        val gridState = GridState()
        gridState.featureTrees[TreeId.PLACES_AND_LANDMARKS.id] = FeatureTree(collection)

        val userGeometry = UserGeometry(location = origin, phoneHeading = 0.0)

        val callout = buildAheadOfMeCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
        )

        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertTrue(callout.positionedStrings[0].text.startsWith("Ahead Landmark; "))
        assertEquals(Earcons.SENSE_POI, callout.positionedStrings[0].earcon)
        assertEquals(AudioType.LOCALIZED, callout.positionedStrings[0].type)
    }

    @Test
    fun aheadOfMe_noFeaturesInRange_returnsNothingToCallOutNow() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430), phoneHeading = 0.0)

        val callout = buildAheadOfMeCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = GridState(),
        )

        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(
            strings.get(StringKey.CalloutsNothingToCallOutNow),
            callout.positionedStrings[0].text
        )
    }

    // ---- buildNearbyMarkersCallout -----------------------------------------------------------

    @Test
    fun nearbyMarkers_invalidLocation_returnsLocationError() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))
        val callout = buildNearbyMarkersCallout(
            userGeometry = userGeometry,
            hasValidLocation = false,
            localizedStrings = strings,
            gridState = GridState(),
        )
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.GeneralErrorFindLocationError), callout.positionedStrings[0].text)
    }

    @Test
    fun nearbyMarkers_noMarkerTree_returnsNoNearbyMarkers() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))
        val gridState = GridState()
        assertNull(gridState.markerTree)

        val callout = buildNearbyMarkersCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
        )

        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.CalloutsNoNearbyMarkers), callout.positionedStrings[0].text)
    }

    @Test
    fun nearbyMarkers_markersPresent_returnsMarkerCallouts() {
        val origin = LngLatAlt(-2.657, 51.430)
        val near = getDestinationCoordinate(origin, 0.0, 50.0)
        val far = getDestinationCoordinate(origin, 90.0, 150.0)

        val collection = FeatureCollection().apply {
            addFeature(marker("Near Marker", near))
            addFeature(marker("Far Marker", far))
        }

        val gridState = GridState()
        gridState.markerTree = FeatureTree(collection)

        val userGeometry = UserGeometry(location = origin)

        val callout = buildNearbyMarkersCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
        )

        assertEquals(2, callout.positionedStrings.size)
        // Nearest marker first.
        assertTrue(
            callout.positionedStrings[0].text.startsWith(
                strings.get(StringKey.MarkersMarkerWithName, "Near Marker")
            )
        )
        assertTrue(
            callout.positionedStrings[1].text.startsWith(
                strings.get(StringKey.MarkersMarkerWithName, "Far Marker")
            )
        )
        for (positionedString in callout.positionedStrings) {
            assertEquals(Earcons.SENSE_POI, positionedString.earcon)
            assertEquals(AudioType.LOCALIZED, positionedString.type)
        }
    }

    // ---- buildBeaconMoreInfoCallout ------------------------------------------------------

    @Test
    fun beaconMoreInfo_noBeacon_returnsNull() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))
        assertNull(buildBeaconMoreInfoCallout(userGeometry, strings, "Library", null))
    }

    @Test
    fun beaconMoreInfo_withAddress_namesTheStreetAndIsSpokenFromTheBeacon() {
        val origin = LngLatAlt(-2.657, 51.430)
        val beacon = getDestinationCoordinate(origin, 0.0, 100.0)
        val userGeometry = UserGeometry(location = origin, currentBeacon = beacon)
        val address = LocationDescription(
            name = "Library",
            description = "1 Main Street",
            location = beacon,
        )

        val callout = buildBeaconMoreInfoCallout(userGeometry, strings, "Library", address)

        assertNotNull(callout)
        assertEquals(1, callout.positionedStrings.size)
        val spoken = callout.positionedStrings[0]
        assertTrue(spoken.text.startsWith("${StringKey.DirectionsNameIsCurrentlyStreetAddress}(Library, "))
        assertTrue(spoken.text.contains("${StringKey.DirectionsCardinalNorth}"))
        assertTrue(spoken.text.endsWith(", 1 Main Street)"))
        assertEquals(beacon, spoken.location)
        assertEquals(AudioType.LOCALIZED, spoken.type)
    }

    @Test
    fun beaconMoreInfo_noAddress_leavesTheStreetOut() {
        val origin = LngLatAlt(-2.657, 51.430)
        val beacon = getDestinationCoordinate(origin, 90.0, 100.0)
        val userGeometry = UserGeometry(location = origin, currentBeacon = beacon)

        val callout = buildBeaconMoreInfoCallout(userGeometry, strings, "Library", null)

        assertNotNull(callout)
        assertTrue(
            callout.positionedStrings[0].text
                .startsWith("${StringKey.DirectionsNameIsCurrently}(Library, ")
        )
    }

    @Test
    fun noBeacon_saysNoBeaconActive() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430))
        val callout = buildNoBeaconCallout(userGeometry, strings)
        assertEquals(1, callout.positionedStrings.size)
        assertEquals(strings.get(StringKey.CalloutsNoBeaconActive), callout.positionedStrings[0].text)
        assertEquals(AudioType.STANDARD, callout.positionedStrings[0].type)
    }

    // ---- Directions mode -----------------------------------------------------------------
    // Hear My Surroundings gives compass points in the default mode, and the chosen mode
    // otherwise. Facing east throughout, so that north is on the left, not ahead.

    private fun aroundMeNorthText(directionMode: String): String {
        val origin = LngLatAlt(-2.657, 51.430)
        val collection = FeatureCollection().apply {
            addFeature(landmark("North Point", getDestinationCoordinate(origin, 0.0, 100.0)))
        }
        val gridState = GridState()
        gridState.featureTrees[TreeId.PLACES_AND_LANDMARKS.id] = FeatureTree(collection)
        val callout = buildWhatsAroundMeCallout(
            userGeometry = UserGeometry(location = origin, phoneHeading = 90.0),
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
            directionMode = directionMode,
        )
        assertEquals(1, callout.positionedStrings.size)
        return callout.positionedStrings[0].text
    }

    @Test
    fun aroundMe_defaultMode_givesCompassPoints() {
        val origin = LngLatAlt(-2.657, 51.430)
        val collection = FeatureCollection().apply {
            addFeature(landmark("North Point", getDestinationCoordinate(origin, 0.0, 100.0)))
        }
        val gridState = GridState()
        gridState.featureTrees[TreeId.PLACES_AND_LANDMARKS.id] = FeatureTree(collection)
        val callout = buildWhatsAroundMeCallout(
            userGeometry = UserGeometry(location = origin, phoneHeading = 90.0),
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
        )
        assertTrue(callout.positionedStrings[0].text.endsWith(", DirectionsCardinalNorth()"))
    }

    @Test
    fun aroundMe_compassMode_givesCompassPoints() {
        assertTrue(aroundMeNorthText(DirectionMode.COMPASS).endsWith(", DirectionsCardinalNorth()"))
    }

    @Test
    fun aroundMe_leftRightMode_givesLeftRight() {
        assertTrue(
            aroundMeNorthText(DirectionMode.LEFT_RIGHT)
                .endsWith(", RelativeLeftRightDirectionLeft()")
        )
    }

    @Test
    fun aroundMe_clockFaceMode_givesClockPosition() {
        assertTrue(
            aroundMeNorthText(DirectionMode.CLOCK_FACE).contains(", RelativeClockDirection(")
        )
    }

    @Test
    fun aheadOfMe_degreesMode_givesDegrees() {
        val origin = LngLatAlt(-2.657, 51.430)
        val collection = FeatureCollection().apply {
            addFeature(landmark("East Point", getDestinationCoordinate(origin, 90.0, 200.0)))
        }
        val gridState = GridState()
        gridState.featureTrees[TreeId.PLACES_AND_LANDMARKS.id] = FeatureTree(collection)
        val callout = buildAheadOfMeCallout(
            userGeometry = UserGeometry(location = origin, phoneHeading = 90.0),
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
            directionMode = DirectionMode.DEGREES,
        )
        assertNotNull(callout)
        assertTrue(callout.positionedStrings[0].text.endsWith(", RelativeDegreesDirection(0)"))
    }

    /** "On your left" means nothing without a heading, so that falls back to a compass point. */
    @Test
    fun aheadOfMe_noHeading_leftRightMode_fallsBackToCompassPoints() {
        val origin = LngLatAlt(-2.657, 51.430)
        val collection = FeatureCollection().apply {
            addFeature(landmark("East Point", getDestinationCoordinate(origin, 90.0, 200.0)))
        }
        val gridState = GridState()
        gridState.featureTrees[TreeId.PLACES_AND_LANDMARKS.id] = FeatureTree(collection)
        val callout = buildAheadOfMeCallout(
            userGeometry = UserGeometry(location = origin),
            hasValidLocation = true,
            localizedStrings = strings,
            gridState = gridState,
            directionMode = DirectionMode.LEFT_RIGHT,
        )
        assertNotNull(callout)
        assertTrue(callout.positionedStrings[0].text.endsWith(", DirectionsCardinalEast()"))
    }

    @Test
    fun nearbyMarkers_leftRightMode_givesLeftRight() {
        val origin = LngLatAlt(-2.657, 51.430)
        val gridState = GridState()
        gridState.markerTree = FeatureTree(FeatureCollection().apply {
            addFeature(marker("North Marker", getDestinationCoordinate(origin, 0.0, 50.0)))
        })
        val userGeometry = UserGeometry(location = origin, phoneHeading = 90.0)

        val compass = buildNearbyMarkersCallout(
            userGeometry, true, strings, gridState, DirectionMode.COMPASS
        )
        assertTrue(compass.positionedStrings[0].text.endsWith(", DirectionsCardinalNorth()"))

        val leftRight = buildNearbyMarkersCallout(
            userGeometry, true, strings, gridState, DirectionMode.LEFT_RIGHT
        )
        assertTrue(
            leftRight.positionedStrings[0].text.endsWith(", RelativeLeftRightDirectionLeft()")
        )
    }

    @Test
    fun beaconMoreInfo_followsDirectionsMode() {
        val origin = LngLatAlt(-2.657, 51.430)
        val beacon = getDestinationCoordinate(origin, 0.0, 100.0)
        val userGeometry =
            UserGeometry(location = origin, phoneHeading = 90.0, currentBeacon = beacon)

        val compass = buildBeaconMoreInfoCallout(userGeometry, strings, "Library", null)
        assertNotNull(compass)
        assertTrue(compass.positionedStrings[0].text.contains("DirectionsCardinalNorth()"))

        val leftRight = buildBeaconMoreInfoCallout(
            userGeometry, strings, "Library", null, DirectionMode.LEFT_RIGHT
        )
        assertNotNull(leftRight)
        assertTrue(
            leftRight.positionedStrings[0].text.contains("RelativeLeftRightDirectionLeft()")
        )
    }

    /** The direction of travel is always a compass point - My Location has no mode to follow. */
    @Test
    fun myLocation_facingDirectionIsAlwaysACompassPoint() {
        val userGeometry = UserGeometry(location = LngLatAlt(-2.657, 51.430), phoneHeading = 90.0)
        val callout = buildMyLocationCallout(
            userGeometry = userGeometry,
            hasValidLocation = true,
            geocoder = FakeGeocoder(null),
            localizedStrings = strings,
            gridState = GridState(),
        )
        assertNotNull(callout)
        assertEquals(strings.get(StringKey.DirectionsFacingE), callout.positionedStrings[0].text)
    }
}
