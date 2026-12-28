@file:OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)

package org.scottishtecharmy.soundscape.geoengine.utils.geocoders

import kotlinx.coroutines.delay
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.utils.getDestinationCoordinate
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.CheapRuler
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Point
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.network.PhotonSearch
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.data.LocationType
import org.scottishtecharmy.soundscape.utils.process
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

/**
 * Minimal fake of the platform (Android/iOS) geocoder - just returns whatever it's told to, after
 * [delayMs] of the test's virtual time.
 */
private class FakePlatformGeocoder(
    private val locationNameResult: List<LocationDescription>? = null,
    private val lngLatResult: LocationDescription? = null,
    private val delayMs: Long = 0,
) : SoundscapeGeocoder() {
    override suspend fun getAddressFromLocationName(
        locationName: String,
        nearbyLocation: LngLatAlt,
        localizedStrings: LocalizedStrings?
    ): List<LocationDescription>? {
        delay(delayMs)
        return locationNameResult
    }

    override suspend fun getAddressFromLngLat(
        userGeometry: UserGeometry,
        localizedStrings: LocalizedStrings?,
        ignoreHouseNumbers: Boolean
    ): LocationDescription? {
        delay(delayMs)
        return lngLatResult
    }
}

/**
 * A platform geocoder which is itself a place search, as MKLocalSearch is on iOS. Records whether
 * it was asked, so a test can tell "returned nothing" apart from "was never consulted".
 */
private class FakePlaceSearchGeocoder(
    private val locationNameResult: List<LocationDescription>? = null,
) : SoundscapeGeocoder() {
    var searchCount = 0
        private set

    override val providesPlaceSearch = true

    override suspend fun getAddressFromLocationName(
        locationName: String,
        nearbyLocation: LngLatAlt,
        localizedStrings: LocalizedStrings?
    ): List<LocationDescription>? {
        searchCount++
        return locationNameResult
    }
}

/** Minimal fake of [PhotonSearch] - see PhotonGeocoderTest for a more thoroughly exercised copy. */
private class FusedFakePhotonSearch(
    private val searchResult: FeatureCollection? = FeatureCollection(),
    private val reverseResult: FeatureCollection? = FeatureCollection(),
    private val delayMs: Long = 0,
) : PhotonSearch {
    override suspend fun getSearchResults(
        searchString: String,
        latitude: Double?,
        longitude: Double?,
        language: String?,
        limit: UInt,
        bias: Float,
    ): FeatureCollection? {
        delay(delayMs)
        return searchResult
    }

    override suspend fun reverseGeocodeLocation(
        latitude: Double?,
        longitude: Double?,
        language: String?,
    ): FeatureCollection? {
        delay(delayMs)
        return reverseResult
    }
}

private fun fusedPhotonFeature(location: LngLatAlt, name: String): Feature {
    val feature = Feature()
    feature.geometry = Point(location)
    feature.properties = hashMapOf(
        "name" to name,
        "osm_key" to "amenity",
        "osm_value" to "cafe",
    )
    return feature
}

class FusedGeocoderTest {

    private val origin = LngLatAlt(-2.657, 51.430)

    private fun buildGridState(): GridState {
        val gridState = GridState()
        gridState.validateContext = false
        gridState.ruler = CheapRuler(origin.latitude)
        return gridState
    }

    private fun photonGeocoderReturning(
        vararg features: Feature,
        markResultsAsStreetNumber: Boolean = false,
    ): PhotonGeocoder {
        val fakeSearch = FusedFakePhotonSearch(
            searchResult = FeatureCollection().apply { features.forEach { addFeature(it) } },
            reverseResult = FeatureCollection().apply { features.forEach { addFeature(it) } },
        )
        return PhotonGeocoder(
            fakeSearch,
            processor = {
                // PhotonGeocoder itself only ever populates `featureName` (a TextForFeature) - in
                // production the `.name` field is filled in by the LocationDescription.process()
                // processor that GeoEngine wires up. Mirror that here so FusedGeocoder's use of
                // `.name` when merging results behaves as it does in production.
                it.name = it.featureName?.text ?: it.name
                if (markResultsAsStreetNumber) it.locationType = LocationType.StreetNumber
            },
        )
    }

    private fun photonGeocoderReturningNothing(delayMs: Long = 0): PhotonGeocoder =
        PhotonGeocoder(
            FusedFakePhotonSearch(searchResult = null, reverseResult = null, delayMs = delayMs)
        )

    // ---- getAddressFromLocationName -------------------------------------------------------------

    @Test
    fun getAddressFromLocationName_noPlatformGeocoder_returnsPhotonResultsOnly() = runTest {
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(buildGridState(), photonGeocoderReturning(cafe))

        val results = fused.getAddressFromLocationName("Costa", origin, null)

        assertEquals(1, results.size)
        assertEquals("Costa", results[0].featureName?.text)
    }

    @Test
    fun getAddressFromLocationName_platformResultsWithoutStreetNumber_areDropped() = runTest {
        val platformResult = LocationDescription(
            name = "Some City",
            location = origin,
            locationType = LocationType.City,
        )
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(cafe),
            FakePlatformGeocoder(locationNameResult = listOf(platformResult)),
        )

        val results = fused.getAddressFromLocationName("Costa", origin, null)

        // Only a StreetNumber-typed platform result is ever used - everything else is left to Photon.
        assertEquals(1, results.size)
        assertEquals("Costa", results[0].featureName?.text)
    }

    @Test
    fun getAddressFromLocationName_platformStreetNumber_isAddedFirst() = runTest {
        val platformResult = LocationDescription(
            name = "Name Before Rebuild",
            location = origin,
            locationType = LocationType.StreetNumber,
            description = "10 Test Street, Test City",
        )
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(),
            FakePlatformGeocoder(locationNameResult = listOf(platformResult)),
        )

        val results = fused.getAddressFromLocationName("10 Test Street", origin, null)

        assertEquals(1, results.size)
        assertSame(platformResult, results[0])
        // The query contains a number, so the name is rebuilt from the description.
        assertEquals("10 Test Street", results[0].name)
    }

    @Test
    fun getAddressFromLocationName_queryWithoutNumber_leavesPlatformStreetNameUnchanged() = runTest {
        val platformResult = LocationDescription(
            name = "Original Name",
            location = origin,
            locationType = LocationType.StreetNumber,
            description = "10 Test Street, Test City",
        )
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(),
            FakePlatformGeocoder(locationNameResult = listOf(platformResult)),
        )

        val results = fused.getAddressFromLocationName("Test Street", origin, null)

        assertEquals(1, results.size)
        assertEquals("Original Name", results[0].name)
    }

    @Test
    fun getAddressFromLocationName_nearbyPhotonStreetNumber_mergesIntoPlatformResult() = runTest {
        val platformResult = LocationDescription(
            name = "Platform House",
            location = origin,
            locationType = LocationType.StreetNumber,
        )
        // 50m away - within the 100m merge threshold.
        val photonLocation = getDestinationCoordinate(origin, 90.0, 50.0)
        val photonFeature = fusedPhotonFeature(photonLocation, "Photon House")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(photonFeature, markResultsAsStreetNumber = true),
            FakePlatformGeocoder(locationNameResult = listOf(platformResult)),
        )

        val results = fused.getAddressFromLocationName("House", origin, null)

        // The photon result is merged into the platform result in place, not appended separately.
        assertEquals(1, results.size)
        assertSame(platformResult, results[0])
        assertEquals("Photon House", results[0].name)
        assertEquals(photonLocation, results[0].location)
    }

    @Test
    fun getAddressFromLocationName_nearbyPhotonStreetNumberWithUnprocessedName_keepsPlatformName() =
        runTest {
            val platformResult = LocationDescription(
                name = "Platform House",
                location = origin,
                locationType = LocationType.StreetNumber,
            )
            // 50m away - within the 100m merge threshold.
            val photonLocation = getDestinationCoordinate(origin, 90.0, 50.0)
            val photonFeature = fusedPhotonFeature(photonLocation, "Photon House")
            // No processor wired, so photonResult.name is never populated (stays "") - PhotonGeocoder
            // itself only sets featureName, not name; see photonGeocoderReturning()'s doc comment.
            // Merging must not let that blank name overwrite the good platform-provided one.
            val unprocessedPhotonGeocoder = PhotonGeocoder(
                FusedFakePhotonSearch(
                    searchResult = FeatureCollection().apply { addFeature(photonFeature) },
                ),
                processor = { it.locationType = LocationType.StreetNumber },
            )
            val fused = FusedGeocoder(
                buildGridState(),
                unprocessedPhotonGeocoder,
                FakePlatformGeocoder(locationNameResult = listOf(platformResult)),
            )

            val results = fused.getAddressFromLocationName("House", origin, null)

            assertEquals(1, results.size)
            assertSame(platformResult, results[0])
            assertEquals("Platform House", results[0].name)
            // Location and typeDescription are still taken from the closer photon match.
            assertEquals(photonLocation, results[0].location)
        }

    @Test
    fun getAddressFromLocationName_distantPhotonStreetNumber_isKeptSeparate() = runTest {
        val platformResult = LocationDescription(
            name = "Platform House",
            location = origin,
            locationType = LocationType.StreetNumber,
        )
        // 500m away - outside the 100m merge threshold.
        val photonLocation = getDestinationCoordinate(origin, 90.0, 500.0)
        val photonFeature = fusedPhotonFeature(photonLocation, "Photon House")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(photonFeature, markResultsAsStreetNumber = true),
            FakePlatformGeocoder(locationNameResult = listOf(platformResult)),
        )

        val results = fused.getAddressFromLocationName("House", origin, null)

        assertEquals(2, results.size)
        assertSame(platformResult, results[0])
        assertEquals("Platform House", results[0].name)
        assertEquals("Photon House", results[1].featureName?.text)
    }

    private fun platformAddress(location: LngLatAlt, description: String) = LocationDescription(
        name = "As Typed",
        location = location,
        locationType = LocationType.StreetNumber,
        description = description,
    )

    @Test
    fun getAddressFromLocationName_sameAddressInTwoTowns_nearestIsFirst() = runTest {
        // The platform geocoder only has the one 269km away, and Photon has the one nearby
        val far = platformAddress(
            getDestinationCoordinate(origin, 180.0, 269000.0), "8 Test Drive, United Kingdom"
        )
        // A house as Photon has it: without a name, and named from its address as in production
        val near = Feature().apply {
            geometry = Point(getDestinationCoordinate(origin, 45.0, 420.0))
            properties = hashMapOf(
                "osm_key" to "building",
                "osm_value" to "house",
                "housenumber" to "8",
                "street" to "Test Drive",
                "city" to "Near Town",
                "countrycode" to "GB",
            )
        }
        val photonGeocoder = PhotonGeocoder(
            FusedFakePhotonSearch(FeatureCollection().apply { addFeature(near) }),
            processor = { it.process() },
        )
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoder,
            FakePlatformGeocoder(locationNameResult = listOf(far)),
        )

        // With the trailing space that a phone's keyboard leaves
        val results = fused.getAddressFromLocationName("8 Test drive ", origin, null)

        assertEquals(2, results.size)
        assertEquals("8 Test Drive", results[0].name)
        assertEquals("8 Test Drive, Near Town", results[0].description)
        assertSame(far, results[1])
    }

    @Test
    fun getAddressFromLocationName_severalPlatformAddresses_usesTheNearest() = runTest {
        val far = platformAddress(
            getDestinationCoordinate(origin, 180.0, 269000.0), "8 Test Drive, Far Town"
        )
        val near = platformAddress(
            getDestinationCoordinate(origin, 45.0, 420.0), "8 Test Drive, Near Town"
        )
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(),
            FakePlatformGeocoder(locationNameResult = listOf(far, near)),
        )

        val results = fused.getAddressFromLocationName("8 Test Drive", origin, null)

        assertEquals(1, results.size)
        assertSame(near, results[0])
    }

    @Test
    fun getAddressFromLocationName_searchNamesATown_keepsTheGeocodersOrder() = runTest {
        // Somebody who typed the far town wants the one there, not the nearest
        val far = platformAddress(
            getDestinationCoordinate(origin, 180.0, 269000.0), "8 Test Drive, Far Town"
        )
        val nearPlatform = platformAddress(
            getDestinationCoordinate(origin, 45.0, 420.0), "8 Test Drive, Near Town"
        )
        val near = fusedPhotonFeature(getDestinationCoordinate(origin, 45.0, 420.0), "8 Test Drive")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(near, markResultsAsStreetNumber = true),
            FakePlatformGeocoder(locationNameResult = listOf(far, nearPlatform)),
        )

        val results = fused.getAddressFromLocationName("8 Test Drive, Far Town", origin, null)

        assertEquals(2, results.size)
        assertSame(far, results[0])
    }

    @Test
    fun getAddressFromLocationName_nonStreetNumberPhotonResults_areAlwaysAppended() = runTest {
        val platformResult = LocationDescription(
            name = "Platform House",
            location = origin,
            locationType = LocationType.StreetNumber,
        )
        // Close by, but not classified as a StreetNumber result - should never merge.
        val photonLocation = getDestinationCoordinate(origin, 90.0, 5.0)
        val photonFeature = fusedPhotonFeature(photonLocation, "Costa")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(photonFeature, markResultsAsStreetNumber = false),
            FakePlatformGeocoder(locationNameResult = listOf(platformResult)),
        )

        val results = fused.getAddressFromLocationName("House", origin, null)

        assertEquals(2, results.size)
        assertEquals("Platform House", results[0].name)
        assertEquals("Costa", results[1].featureName?.text)
    }

    @Test
    fun getAddressFromLocationName_neitherGeocoderReturnsResults_isEmpty() = runTest {
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(),
            FakePlatformGeocoder(locationNameResult = null),
        )

        val results = fused.getAddressFromLocationName("Nowhere", origin, null)

        assertTrue(results.isEmpty())
    }

    // ---- getAddressFromLocationName: place-search platform geocoder ------------------------------

    @Test
    fun getAddressFromLocationName_placeSearchPlatform_photonIsNotMerged() = runTest {
        val applePoi = LocationDescription(
            name = "Kelvingrove Art Gallery and Museum",
            location = origin,
            locationType = LocationType.Street,
        )
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(cafe),
            FakePlaceSearchGeocoder(listOf(applePoi)),
        )

        val results = fused.getAddressFromLocationName("Kelvingrove", origin, null)

        assertEquals(1, results.size)
        assertSame(applePoi, results[0])
    }

    @Test
    fun getAddressFromLocationName_placeSearchReturnsNull_doesNotFallBackToPhoton() = runTest {
        // Falling back would defeat the point: Photon is skipped so that iOS search is Apple's
        // results alone, and an empty Apple answer is still Apple's answer.
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val placeSearch = FakePlaceSearchGeocoder(null)
        val fused = FusedGeocoder(buildGridState(), photonGeocoderReturning(cafe), placeSearch)

        val results = fused.getAddressFromLocationName("Costa", origin, null)

        assertTrue(results.isEmpty())
        assertEquals(1, placeSearch.searchCount)
    }

    @Test
    fun getAddressFromLocationName_platformWithoutPlaceSearch_stillMergesWithPhoton() = runTest {
        // The Android geocoder leaves providesPlaceSearch false, so the merge path is unchanged.
        val streetResult = LocationDescription(
            name = "1 Main Street",
            location = origin,
            locationType = LocationType.StreetNumber,
        )
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(cafe),
            FakePlatformGeocoder(listOf(streetResult)),
        )

        val results = fused.getAddressFromLocationName("Main Street", origin, null)

        assertEquals(2, results.size)
    }

    // ---- getAddressFromLngLat --------------------------------------------------------------------

    @Test
    fun getAddressFromLngLat_noPlatformGeocoder_returnsPhotonResult() = runTest {
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(buildGridState(), photonGeocoderReturning(cafe))

        val result = fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertSame(cafe, result?.feature)
    }

    @Test
    fun getAddressFromLngLat_platformStreetNumber_isPreferredOverPhoton() = runTest {
        val platformResult = LocationDescription(
            name = "Platform House",
            location = origin,
            locationType = LocationType.StreetNumber,
        )
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(cafe),
            FakePlatformGeocoder(lngLatResult = platformResult),
        )

        val result = fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertSame(platformResult, result)
    }

    @Test
    fun getAddressFromLngLat_platformNonStreetNumber_fallsBackToPhoton() = runTest {
        val platformResult = LocationDescription(
            name = "Some City",
            location = origin,
            locationType = LocationType.City,
        )
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(cafe),
            FakePlatformGeocoder(lngLatResult = platformResult),
        )

        val result = fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertSame(cafe, result?.feature)
    }

    @Test
    fun getAddressFromLngLat_platformReturnsNull_fallsBackToPhoton() = runTest {
        val cafe = fusedPhotonFeature(getDestinationCoordinate(origin, 0.0, 5.0), "Costa")
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturning(cafe),
            FakePlatformGeocoder(lngLatResult = null),
        )

        val result = fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertSame(cafe, result?.feature)
    }

    @Test
    fun getAddressFromLngLat_neitherGeocoderReturnsResult_isNull() = runTest {
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(),
            FakePlatformGeocoder(lngLatResult = null),
        )

        val result = fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertNull(result)
    }

    // ---- Timing ----------------------------------------------------------------------------------

    // The geocoders are asked at the same time, so the two together take as long as the slower of
    // them rather than the sum. runTest's clock is virtual, so these are exact.

    @Test
    fun getAddressFromLocationName_geocodersRunAtTheSameTime() = runTest {
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(delayMs = 2000),
            FakePlatformGeocoder(locationNameResult = null, delayMs = 3000),
        )

        fused.getAddressFromLocationName("Costa", origin, null)

        assertEquals(3000, currentTime)
    }

    @Test
    fun getAddressFromLngLat_geocodersRunAtTheSameTime() = runTest {
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(delayMs = 2000),
            FakePlatformGeocoder(lngLatResult = null, delayMs = 3000),
        )

        fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertEquals(3000, currentTime)
    }

    @Test
    fun getAddressFromLngLat_platformStreetNumber_doesNotWaitForPhoton() = runTest {
        // A house number from the platform geocoder is the answer whatever Photon says, so a slow
        // Photon mustn't hold it up. Waiting for it kept My Location silent until MultiGeocoder's
        // timeout, which then dropped the platform's answer too.
        val platformResult = LocationDescription(
            name = "Platform House",
            location = origin,
            locationType = LocationType.StreetNumber,
        )
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(delayMs = 60_000),
            FakePlatformGeocoder(lngLatResult = platformResult, delayMs = 200),
        )

        val result = fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertSame(platformResult, result)
        assertEquals(200, currentTime)
    }

    @Test
    fun getAddressFromLngLat_platformWithoutStreetNumber_stillWaitsForPhoton() = runTest {
        val platformResult = LocationDescription(
            name = "Some Road",
            location = origin,
            locationType = LocationType.Street,
        )
        val fused = FusedGeocoder(
            buildGridState(),
            photonGeocoderReturningNothing(delayMs = 3000),
            FakePlatformGeocoder(lngLatResult = platformResult, delayMs = 200),
        )

        fused.getAddressFromLngLat(UserGeometry(location = origin), null, false)

        assertEquals(3000, currentTime)
    }
}
