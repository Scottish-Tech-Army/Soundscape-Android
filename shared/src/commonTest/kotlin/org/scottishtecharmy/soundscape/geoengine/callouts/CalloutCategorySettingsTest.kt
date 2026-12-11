@file:OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)

package org.scottishtecharmy.soundscape.geoengine.callouts

import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.MOBILITY_KEY
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.utils.FeatureTree
import org.scottishtecharmy.soundscape.geoengine.utils.PointAndDistanceAndHeading
import org.scottishtecharmy.soundscape.geoengine.utils.getDestinationCoordinate
import org.scottishtecharmy.soundscape.geoengine.utils.SuperCategoryId
import org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LineString
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Point
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesListener
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** In-memory [PreferencesProvider] holding only what a test sets on it. */
private class FakePreferences : PreferencesProvider {
    private val booleans = mutableMapOf<String, Boolean>()
    private val strings = mutableMapOf<String, String>()

    override fun getBoolean(key: String, default: Boolean): Boolean = booleans[key] ?: default
    override fun getString(key: String, default: String): String = strings[key] ?: default
    override fun getFloat(key: String, default: Float): Float = default

    override fun putBoolean(key: String, value: Boolean) { booleans[key] = value }
    override fun putString(key: String, value: String) { strings[key] = value }

    override fun clearAll() { booleans.clear(); strings.clear() }

    override fun addListener(listener: PreferencesListener) {}
    override fun removeListener(listener: PreferencesListener) {}
}

/**
 * The "Mobility" and "Places and Landmarks" callout settings each cover more than one thing, as
 * they do on iOS - see CalloutSettingsCellView.swift, where one switch sets three senses. These
 * cover the parts of that which aren't simply "a super-category goes in the tree".
 */
class CalloutCategorySettingsTest {

    /**
     * A user standing on a named road, travelling along it - the minimum needed for
     * buildCalloutForIntersections to produce its "Ahead <road>" callout. No intersection is
     * required: the road on its own is enough to tell a callout from no callout, which is all
     * these two tests are separating.
     */
    private fun aheadOnARoad(): Pair<UserGeometry, GridState> {
        val userGeometry = UserGeometry(
            location = LngLatAlt(-2.657, 51.430),
            phoneHeading = 0.0,
            mapMatchedWay = Way().apply { name = "Some Road" },
            mapMatchedLocation = PointAndDistanceAndHeading(heading = 0.0),
        )
        return userGeometry to GridState().apply { validateContext = false }
    }

    @Test
    fun intersectionCalloutIsMadeWhenMobilityIsOn() {
        val (userGeometry, gridState) = aheadOnARoad()
        val preferences = FakePreferences().apply { putBoolean(MOBILITY_KEY, true) }

        val callout = AutoCallout(null, preferences)
            .buildCalloutForIntersections(userGeometry, gridState)

        assertNotNull(callout)
        assertEquals("Ahead Some Road", callout.positionedStrings[0].text)
    }

    /**
     * Turning Mobility off silences the intersection callouts, which is what makes that setting's
     * description ("Intersection and transportation information") true. It was inherited from iOS
     * along with the wording, where the same switch sets intersectionSenseEnabled.
     */
    @Test
    fun intersectionCalloutIsSilencedWhenMobilityIsOff() {
        val (userGeometry, gridState) = aheadOnARoad()
        val preferences = FakePreferences().apply { putBoolean(MOBILITY_KEY, false) }

        assertNull(
            AutoCallout(null, preferences)
                .buildCalloutForIntersections(userGeometry, gridState)
        )
    }

    /** No preferences at all - every test that builds an AutoCallout directly - keeps them on. */
    @Test
    fun intersectionCalloutIsMadeWithNoPreferencesAtAll() {
        val (userGeometry, gridState) = aheadOnARoad()

        assertNotNull(
            AutoCallout(null, null).buildCalloutForIntersections(userGeometry, gridState)
        )
    }

    /**
     * A guidepost or a notice board is an information POI: not a kind of place anybody ticks in
     * Places to Call Out, but part of how you get about, so it is selected while the level says
     * anything at all. Without this they were classified at tile load time and then never
     * reached a callout - TreeId.INFORMATION_POIS had no reader.
     */
    @Test
    fun informationPoisAreSelectedAlongWithPlacesAndLandmarks() {
        val selected = classify(CalloutPoiSelection.EVERYTHING)

        assertTrue(
            selected.any { it.name == "Guidepost" },
            "Expected the information POI to be selected, got ${selected.map { it.name }}"
        )
        assertTrue(selected.any { it.name == "Post Office" })
        assertTrue(selected.any { it.name == "Kelvingrove Park" })
        assertTrue(selected.any { it.name == "Lift" })
    }

    /**
     * A kind ticked in Places to Call Out narrows the tree to it, and to the getting-about POIs
     * which aren't on that list.
     */
    @Test
    fun onlyTheChosenKindsAreSelected() {
        val selected = classify(
            CalloutPoiSelection(CalloutVerbosity.DETAILED, setOf(PlacesToCallOut.LANDMARKS))
        )

        assertTrue(selected.any { it.name == "Kelvingrove Park" })
        assertTrue(selected.any { it.name == "Lift" })
        assertTrue(selected.none { it.name == "Post Office" })
    }

    /** Quiet has its own answer - landmarks - and the ticked kinds have no say in it. */
    @Test
    fun quietSelectsLandmarksWhateverIsTicked() {
        val selected = classify(
            CalloutPoiSelection(CalloutVerbosity.QUIET, setOf(PlacesToCallOut.EVERYTHING))
        )

        assertEquals(listOf("Kelvingrove Park"), selected.map { it.name })
    }

    /**
     * Changing a setting rebuilds this one tree from the POIs the grid already holds, rather
     * than the grid - no tiles are read, no ways or intersections rebuilt.
     */
    @Test
    fun theSelectionCanBeRebuiltWithoutTheGrid() {
        val grid = GridState().apply { validateContext = false }
        grid.featureTrees[TreeId.POIS.id] = FeatureTree(
            FeatureCollection().apply {
                addFeature(poi("Post Office", SuperCategoryId.PLACE))
                addFeature(poi("Kelvingrove Park", SuperCategoryId.LANDMARK))
            }
        )

        grid.updatePoiSelection(CalloutPoiSelection.EVERYTHING)
        assertEquals(2, grid.featureTrees[TreeId.SELECTED_SUPER_CATEGORIES.id].getAllCollection().features.size)

        grid.updatePoiSelection(
            CalloutPoiSelection(CalloutVerbosity.QUIET, setOf(PlacesToCallOut.EVERYTHING))
        )
        val selected = grid.featureTrees[TreeId.SELECTED_SUPER_CATEGORIES.id]
            .getAllCollection().features.map { (it as MvtFeature).name }
        assertEquals(listOf("Kelvingrove Park"), selected)
    }

    @Test
    fun silentSelectsNothing() {
        assertTrue(
            classify(
                CalloutPoiSelection(CalloutVerbosity.SILENT, setOf(PlacesToCallOut.EVERYTHING))
            ).isEmpty()
        )
    }

    /**
     * Travel mode does not get it for free. buildCalloutForVehicleLandmark reads
     * TreeId.LANDMARK_POIS directly rather than the tree the setting selects into, so until it
     * checked the preference itself a user with places turned off was still told about every park
     * and hospital they drove past. iOS runs its in-vehicle landmarks through the same sense check
     * as the walking ones - see filterAnnounceablePOIs in AutoCalloutGenerator.swift.
     */
    @Test
    fun vehicleLandmarkIsAnnouncedWithLandmarksOnly() {
        val preferences = FakePreferences().apply {
            putString(PreferenceKeys.PLACES_TO_CALL_OUT, setOf(PlacesToCallOut.LANDMARKS).toPreference())
        }

        val callout = AutoCallout(null, preferences).updateLocation(
            vehicleFix(1000L), landmarkGrid(), GridState()
        )

        assertNotNull(callout)
        assertTrue(
            callout.positionedStrings.any { it.text.contains("Kelvingrove Park") },
            "Expected the landmark named, got ${callout.positionedStrings.map { it.text }}"
        )
    }

    @Test
    fun vehicleLandmarkIsSilencedWithNoPlaces() {
        val preferences = FakePreferences().apply {
            putString(PreferenceKeys.PLACES_TO_CALL_OUT, setOf(PlacesToCallOut.NOTHING).toPreference())
        }

        assertNull(
            AutoCallout(null, preferences).updateLocation(
                vehicleFix(1000L), landmarkGrid(), GridState()
            )
        )
    }

    /**
     * The Mobility guard in buildCalloutForRoadSense sits *below* that function's vehicle
     * bookkeeping, not at the top of it: lastVehicleTimestampMs is recorded there on every update
     * and read by callouts this setting has nothing to do with, so it has to keep being updated
     * whether or not road sense itself is allowed to speak.
     *
     * What that buys is the sticky window - a vehicle stopping at a red light shouldn't
     * immediately expose pedestrian-style POI callouts. Here the vehicle fix is taken with
     * Mobility off, so if the guard had been placed above the bookkeeping the window would never
     * arm and the walking fix a second later would call the shop out.
     */
    @Test
    fun theVehicleStickyWindowStillArmsWhenMobilityIsOff() {
        val preferences = FakePreferences().apply { putBoolean(MOBILITY_KEY, false) }

        // A walking fix on its own names the shop - so the fixture can produce a callout, and the
        // silence below is the sticky window rather than an empty grid.
        val alone = AutoCallout(null, preferences).updateLocation(
            walkingFix(2000L), poiGrid(), GridState()
        )
        assertNotNull(alone)
        assertTrue(
            alone.positionedStrings.any { it.text.contains("Corner Shop") },
            "Expected the shop named, got ${alone.positionedStrings.map { it.text }}"
        )

        // The same walking fix a second after a vehicle fix is silent.
        val autoCallout = AutoCallout(null, preferences)
        val grid = poiGrid()
        autoCallout.updateLocation(vehicleFix(1000L), grid, GridState())
        assertNull(autoCallout.updateLocation(walkingFix(2000L), grid, GridState()))
    }

    /** Whether the shop is named at [walkingAt], having been in a vehicle at 1s. */
    private fun shopNamedAfterVehicle(walkingAt: UserGeometry, before: UserGeometry? = null): Boolean {
        val autoCallout = AutoCallout(null, FakePreferences())
        val grid = poiGrid()
        autoCallout.updateLocation(vehicleFix(1000L), grid, GridState())
        before?.let { autoCallout.updateLocation(it, grid, GridState()) }
        return autoCallout.updateLocation(walkingAt, grid, GridState())
            ?.positionedStrings?.any { it.text.contains("Corner Shop") } == true
    }

    @Test
    fun walkingAwayFromAVehicleEndsTheStickyWindowEarly() {
        assertTrue(shopNamedAfterVehicle(walkingFix(21_000L, onFoot = true)))
        assertFalse(shopNamedAfterVehicle(walkingFix(21_000L)))
    }

    /**
     * Sitting still no longer stops the clock in a bus or a car, so somebody who stays put hears
     * about where they are after the same minute as anybody else.
     */
    @Test
    fun aVehicleThatHasNotMovedIsHeldForJustTheStickyWindow() {
        val still = { timestamp: Long, millis: Long ->
            UserGeometry(
                location = userLocation,
                phoneHeading = 0.0,
                timestampMilliseconds = timestamp,
                stationary = true,
                stationaryMillis = millis,
            )
        }
        assertFalse(shopNamedAfterVehicle(still(59_000L, 28_000L), still(40_000L, 9_000L)))
        assertTrue(shopNamedAfterVehicle(still(62_000L, 31_000L), still(40_000L, 9_000L)))
    }

    /** A train is another matter: its dwells run to minutes, and the clock still stops for them. */
    @Test
    fun aTrainIsStillHeldWhileItStandsAtAPlatform() {
        val autoCallout = AutoCallout(null, FakePreferences())
        // The platform is beside the line, so walking up it is still within reach of the railway.
        val railway = railwayAt(10.0)
        val grid = poiGrid(railway)
        autoCallout.updateLocation(
            UserGeometry(
                location = userLocation,
                phoneHeading = 0.0,
                speed = 15.0,
                mapMatchedRailway = railway,
                timestampMilliseconds = 1000L,
            ),
            grid,
            GridState()
        )
        // Rail lock lost and walking, seen as walking away, but too soon after the ride to go by.
        assertNull(
            autoCallout.updateLocation(walkingFix(21_000L, onFoot = true), grid, GridState())
        )
        // Fifty seconds standing still pushes both windows back by as much.
        val stood = UserGeometry(
            location = userLocation,
            phoneHeading = 0.0,
            timestampMilliseconds = 51_000L,
            stationary = true,
            stationaryMillis = 50_000L,
        )
        assertNull(autoCallout.updateLocation(stood, grid, GridState()))
        assertNull(autoCallout.updateLocation(walkingFix(100_000L), grid, GridState()))
    }

    /**
     * Off the lock, walking, and nowhere near any line: the passenger has left the station, and is
     * told about it straight away rather than once the train window has run out.
     */
    @Test
    fun aPassengerWhoHasWalkedClearOfTheRailwayIsNotHeld() {
        val autoCallout = AutoCallout(null, FakePreferences())
        val railway = railwayAt(100.0)
        val grid = poiGrid(railway)
        autoCallout.updateLocation(
            UserGeometry(
                location = userLocation,
                phoneHeading = 0.0,
                speed = 15.0,
                mapMatchedRailway = railway,
                timestampMilliseconds = 1000L,
            ),
            grid,
            GridState()
        )
        assertNotNull(
            autoCallout.updateLocation(walkingFix(21_000L, onFoot = true), grid, GridState())
        )
    }

    /** A railway running north-south [metres] east of [userLocation]. */
    private fun railwayAt(metres: Double) = Way().apply {
        name = "Some Line"
        val abreast = getDestinationCoordinate(userLocation, 90.0, metres)
        geometry = LineString(
            getDestinationCoordinate(abreast, 0.0, 200.0),
            getDestinationCoordinate(abreast, 180.0, 200.0)
        )
    }

    private val userLocation = LngLatAlt(-2.657, 51.430)

    private fun walkingFix(timestamp: Long, onFoot: Boolean = false) = UserGeometry(
        location = userLocation,
        phoneHeading = 0.0,
        speed = 1.0,
        timestampMilliseconds = timestamp,
        onFootAfterVehicle = onFoot,
    )

    private fun vehicleFix(timestamp: Long) = UserGeometry(
        location = userLocation,
        phoneHeading = 0.0,
        speed = 15.0,
        timestampMilliseconds = timestamp,
    )

    /** A grid holding one named landmark, 20m north of [userLocation] - a landmark being passed. */
    private fun landmarkGrid(): GridState {
        val grid = GridState().apply { validateContext = false }
        val park = poi("Kelvingrove Park", SuperCategoryId.LANDMARK).apply {
            geometry = Point(getDestinationCoordinate(userLocation, 0.0, 20.0))
        }
        grid.featureTrees[TreeId.LANDMARK_POIS.id] =
            FeatureTree(FeatureCollection().apply { addFeature(park) })
        return grid
    }

    /** A grid holding one named farmyard, a place POI, 20m north of [userLocation]. */
    private fun farmGrid(): GridState {
        val grid = GridState().apply { validateContext = false }
        val farm = poi("Kettlehill Farm", SuperCategoryId.PLACE).apply {
            featureClass = "farmyard"
            geometry = Point(getDestinationCoordinate(userLocation, 0.0, 20.0))
        }
        grid.featureTrees[TreeId.PLACE_POIS.id] =
            FeatureTree(FeatureCollection().apply { addFeature(farm) })
        return grid
    }

    private fun farmCalloutOn(roadClass: String?): List<String> {
        val fix = UserGeometry(
            location = userLocation,
            phoneHeading = 0.0,
            speed = 15.0,
            timestampMilliseconds = 1000L,
            mapMatchedWay = roadClass?.let { Way().apply { featureValue = it } },
        )
        return AutoCallout(null, FakePreferences()).updateLocation(fix, farmGrid(), GridState())
            ?.positionedStrings?.map { it.text } ?: emptyList()
    }

    /**
     * A named farm is a landmark from a car on a smaller road, but not on a motorway or trunk
     * road, which pass them too fast and too far away, nor where the road isn't known.
     */
    @Test
    fun aNamedFarmIsAVehicleLandmarkOnSmallerRoadsOnly() {
        assertTrue(farmCalloutOn("secondary").any { it.contains("Kettlehill Farm") })
        for (roadClass in listOf("motorway", "trunk", null)) {
            val spoken = farmCalloutOn(roadClass)
            assertTrue(spoken.none { it.contains("Kettlehill Farm") }, "$roadClass: $spoken")
        }
    }

    /** A grid holding one named place POI, 5m north of [userLocation] and well within range. */
    private fun poiGrid(railway: Way? = null): GridState {
        val grid = GridState().apply { validateContext = false }
        if (railway != null)
            grid.featureTrees[TreeId.TRANSIT.id] =
                FeatureTree(FeatureCollection().apply { addFeature(railway) })
        val shop = poi("Corner Shop", SuperCategoryId.PLACE).apply {
            geometry = Point(getDestinationCoordinate(userLocation, 0.0, 5.0))
        }
        grid.featureTrees[TreeId.SELECTED_SUPER_CATEGORIES.id] =
            FeatureTree(FeatureCollection().apply { addFeature(shop) })
        return grid
    }

    /**
     * Runs [GridState.classifyPois] over one POI of each category under test, returning what it
     * put in the tree the walking callouts read.
     */
    private fun classify(selection: CalloutPoiSelection): List<MvtFeature> {
        val collections = Array(TreeId.MAX_COLLECTION_ID.id) { FeatureCollection() }
        collections[TreeId.POIS.id] = FeatureCollection().apply {
            addFeature(poi("Post Office", SuperCategoryId.PLACE))
            addFeature(poi("Kelvingrove Park", SuperCategoryId.LANDMARK))
            addFeature(poi("Guidepost", SuperCategoryId.INFORMATION))
            addFeature(poi("Lift", SuperCategoryId.MOBILITY))
        }
        GridState().classifyPois(collections, selection)
        return collections[TreeId.SELECTED_SUPER_CATEGORIES.id].features.map { it as MvtFeature }
    }

    private fun poi(poiName: String, category: SuperCategoryId) = MvtFeature().apply {
        name = poiName
        superCategory = category
        geometry = Point(LngLatAlt(-2.657, 51.430))
    }
}
