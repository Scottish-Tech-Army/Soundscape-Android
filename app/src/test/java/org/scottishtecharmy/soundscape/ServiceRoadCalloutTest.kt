package org.scottishtecharmy.soundscape

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.geoengine.MAX_ZOOM_LEVEL
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.callouts.AutoCallout
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Intersection
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.utils.getDestinationCoordinate
import org.scottishtecharmy.soundscape.geoengine.utils.getDistanceToFeature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt

/**
 * A service road which leaves a street only to come back to it, such as the loop past a row of
 * shops, isn't called out on that street (issue 447).
 */
class ServiceRoadCalloutTest {
    private val gridState =
        getGridStateForLocation(LngLatAlt(-4.31747, 55.94167), MAX_ZOOM_LEVEL, 3)

    private fun arms(junction: Intersection, way: Way): List<String> {
        val towardsUser = way.heading(junction)
        val location = getDestinationCoordinate(junction.location, towardsUser, 20.0)
        return AutoCallout(null, null).buildCalloutForIntersections(
            UserGeometry(
                location = location,
                phoneHeading = (towardsUser + 180.0) % 360.0,
                speed = 1.0,
                mapMatchedWay = way,
                mapMatchedLocation = getDistanceToFeature(location, way, gridState.ruler),
                timestampMilliseconds = 1000L
            ),
            gridState
        )?.positionedStrings?.drop(1)?.map { it.text.trim() } ?: emptyList()
    }

    /** The arms called out on each way up to each junction, with the name of the way */
    private val approaches: List<Pair<String, List<String>>> =
        gridState.getFeatureTree(TreeId.INTERSECTIONS).getAllCollection().features
            .filterIsInstance<Intersection>()
            .flatMap { junction ->
                junction.members.mapNotNull { way -> way.name?.let { it to arms(junction, way) } }
            }

    @Test
    fun aServiceRoadBackToTheSameRoadIsNotCalledOut() {
        assertTrue("Only ${approaches.size} approaches", approaches.size > 100)
        assertEquals(
            emptyList<String>(),
            approaches.flatMap { (road, arms) ->
                arms.filter { it.startsWith("Service to $road goes") }
            }
        )
    }

    @Test
    fun otherServiceRoadsStillAre() {
        val arms = approaches.filter { it.first == "Stewart Street" }.flatMap { it.second }
        assertTrue("$arms", "Service to Stewart Street (South) Car Park goes right" in arms)
    }
}
