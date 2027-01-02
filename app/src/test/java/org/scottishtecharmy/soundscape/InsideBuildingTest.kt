package org.scottishtecharmy.soundscape

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.geoengine.MAX_ZOOM_LEVEL
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.callouts.AutoCallout
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.utils.PointAndDistanceAndHeading
import org.scottishtecharmy.soundscape.geoengine.utils.getCentroidOfPolygon
import org.scottishtecharmy.soundscape.geoengine.utils.getDestinationCoordinate
import org.scottishtecharmy.soundscape.geoengine.utils.getDistanceToFeature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Polygon

/**
 * Inside a building the streets, junctions and places outside aren't called out (issue 560). The
 * building is Waitrose in Milngavie, which has a car park beside it.
 */
class InsideBuildingTest {
    private val milngavie = LngLatAlt(-4.31747, 55.94167)
    private val gridState = getGridStateForLocation(milngavie, MAX_ZOOM_LEVEL, 3)
    private val settlementGrid = getGridStateForLocation(milngavie, 12, 3)

    private val waitrose = shopNamed("Waitrose")
    private val middle = getCentroidOfPolygon(waitrose.geometry as Polygon)!!

    private fun shopNamed(name: String) =
        gridState.getFeatureTree(TreeId.POIS).getAllCollection().features
            .filterIsInstance<MvtFeature>()
            .single { (it.name == name) && (it.geometry is Polygon) }

    /** The building itself, its doors and the café in it */
    private val itsOwn = setOf("At Waitrose", "Waitrose Main entrance", "Waitrose Café")

    private val directions = listOf(0.0, 90.0, 180.0, 270.0)

    /** How many metres it is from the middle to the outline */
    private fun metresToOutline(bearing: Double) = (1..100).first { metre ->
        gridState.buildingContaining(
            getDestinationCoordinate(middle, bearing, metre.toDouble())
        )?.osmId != waitrose.osmId
    }

    /** What is called out about places outside the building, walking away from its middle, a metre a second */
    private fun walk(
        autoCallout: AutoCallout,
        bearing: Double,
        metres: IntRange,
        onPathInside: Boolean = false
    ) =
        metres.flatMap { metre ->
            val location = getDestinationCoordinate(middle, bearing, metre.toDouble())
            val way = gridState.getNearestFeature(
                TreeId.ROADS_AND_PATHS, gridState.ruler, location, 50.0
            ) as Way?
            autoCallout.updateLocation(
                UserGeometry(
                    location = location,
                    phoneHeading = bearing,
                    speed = 1.0,
                    mapMatchedWay = way,
                    mapMatchedLocation =
                        if (onPathInside) PointAndDistanceAndHeading(location, 0.0, bearing)
                        else way?.let { getDistanceToFeature(location, it, gridState.ruler) },
                    timestampMilliseconds = (100 + metre) * 1000L
                ),
                gridState,
                settlementGrid
            )?.positionedStrings?.map { it.text.trim() } ?: emptyList()
        }.filter { it !in itsOwn }

    @Test
    fun nothingOutsideIsCalledOutInTheBuilding() {
        for (bearing in directions) {
            val texts = walk(AutoCallout(null, null), bearing, 0 until metresToOutline(bearing))
            assertEquals("Walking $bearing degrees", emptyList<String>(), texts)
        }
    }

    /** Waitrose has no paths on the map, so this says that the user is matched to one */
    @Test
    fun aPathInTheBuildingCanBeFollowed() {
        val texts = directions.flatMap { bearing ->
            walk(AutoCallout(null, null), bearing, 0 until metresToOutline(bearing), onPathInside = true)
        }
        assertTrue("$texts", texts.any { it.startsWith("Intersection in") })
    }

    @Test
    fun calloutsReturnOnceOutside() {
        for (bearing in directions) {
            val autoCallout = AutoCallout(null, null)
            val outline = metresToOutline(bearing)
            walk(autoCallout, bearing, 0 until outline)
            val texts = walk(autoCallout, bearing, outline..outline + 30)
            assertTrue("Nothing walking $bearing degrees", texts.isNotEmpty())
        }
    }

    /** The nearest point of the shop next door is on the wall between the two */
    @Test
    fun aShopThatSharesAWallIsOutside() {
        for ((shop, nextDoor) in listOf("Aldi" to "Home Bargains", "Home Bargains" to "Aldi")) {
            val location = getCentroidOfPolygon(shopNamed(shop).geometry as Polygon)!!
            val autoCallout = AutoCallout(null, null)
            val texts = (100L..120L).flatMap { second ->
                autoCallout.updateLocation(
                    UserGeometry(
                        location = location,
                        phoneHeading = 0.0,
                        speed = 1.0,
                        timestampMilliseconds = second * 1000L
                    ),
                    gridState,
                    settlementGrid
                )?.positionedStrings?.map { it.text } ?: emptyList()
            }
            assertTrue("$texts", "At $shop" in texts)
            assertTrue("$texts", texts.none { nextDoor in it })
        }
    }

    /** On the pavement, a fix a few metres off can be in the building beside it */
    @Test
    fun aPositionJustInsideTheOutlineDoesNotCount() {
        for (bearing in directions) {
            val outline = metresToOutline(bearing)
            val texts = walk(AutoCallout(null, null), bearing, outline - 5 until outline)
            assertTrue("Nothing walking $bearing degrees", texts.isNotEmpty())
        }
    }
}
