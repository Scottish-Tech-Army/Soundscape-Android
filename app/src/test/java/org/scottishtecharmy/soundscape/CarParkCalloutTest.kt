package org.scottishtecharmy.soundscape

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.geoengine.MAX_ZOOM_LEVEL
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.callouts.AutoCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.IntersectionDescription
import org.scottishtecharmy.soundscape.geoengine.callouts.RoadTier
import org.scottishtecharmy.soundscape.geoengine.callouts.addIntersectionCalloutFromDescription
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Intersection
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Way
import org.scottishtecharmy.soundscape.geoengine.utils.getDestinationCoordinate
import org.scottishtecharmy.soundscape.geoengine.utils.getDistanceToFeature
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt

/**
 * The lanes of a car park aren't described, only the ways out of it (issue 461). The car parks are
 * the ones in Milngavie, and each of their junctions is walked up to along each of its arms.
 */
class CarParkCalloutTest {
    private val gridState =
        getGridStateForLocation(LngLatAlt(-4.31747, 55.94167), MAX_ZOOM_LEVEL, 3)

    private class Approach(val junction: Intersection, val way: Way, val arms: List<String>)

    private fun approach(junction: Intersection, way: Way): Approach? {
        // A street with a name is beside the car park, or leads to it
        if (way.name != null) return null
        val towardsUser = way.heading(junction)
        val location = getDestinationCoordinate(junction.location, towardsUser, 20.0)
        if (!gridState.isInCarPark(location) || !gridState.isInCarPark(junction.location)) return null
        return Approach(junction, way, calloutArms(location, (towardsUser + 180.0) % 360.0, way))
    }

    private fun userOn(way: Way, location: LngLatAlt, heading: Double) = UserGeometry(
        location = location,
        phoneHeading = heading,
        speed = 1.0,
        mapMatchedWay = way,
        mapMatchedLocation = getDistanceToFeature(location, way, gridState.ruler),
        timestampMilliseconds = 1000L
    )

    /** The ways that are called out for a user on [way] at [location] */
    private fun calloutArms(location: LngLatAlt, heading: Double, way: Way): List<String> {
        val callout = AutoCallout(null, null)
            .buildCalloutForIntersections(userOn(way, location, heading), gridState)
        // The first text is "Intersection in 10 metres"
        return callout?.positionedStrings?.drop(1)?.map { it.text.trim() } ?: emptyList()
    }

    private fun nearestWay(location: LngLatAlt, matching: (Way) -> Boolean): Way =
        gridState.getFeatureTree(TreeId.ROADS)
            .getNearestCollection(location, 50.0, 10, gridState.ruler).features
            .filterIsInstance<Way>()
            .first(matching)

    private val approaches =
        gridState.getFeatureTree(TreeId.INTERSECTIONS).getAllCollection().features
            .filterIsInstance<Intersection>()
            .flatMap { junction -> junction.members.mapNotNull { approach(junction, it) } }

    // "Service goes left", "Service to dead end goes right", "Service to <the car park> goes left"
    private val lane = Regex(
        "(Service|Path|Track)( to (dead end|OSM Feature parking parking))? (goes|continues) \\w+"
    )

    @Test
    fun lanesOfACarParkAreNotDescribed() {
        assertTrue("Only ${approaches.size} approaches", approaches.size > 100)
        val lanesOnly = approaches.filter { (it.arms.isNotEmpty()) && it.arms.all(lane::matches) }
        assertEquals(emptyList<List<String>>(), lanesOnly.map { it.arms })
    }

    @Test
    fun theWayOutIsStillAnnounced() {
        val texts = approaches.flatMap { it.arms }.toSet()
        for (wayOut in listOf(
            "Service to Main Street goes right",
            "Path to Burnbrae goes left",
            "Path to Allander Leisure Centre goes left",
        )) {
            assertTrue("$wayOut is missing", wayOut in texts)
        }
    }

    /** A recorded position on Kersland Drive, which is inside the outline of the car park */
    @Test
    fun aStreetBesideACarParkIsNotInIt() {
        val location = LngLatAlt(-4.3128322, 55.94252)
        assertTrue(gridState.isInCarPark(location))

        val street = nearestWay(location) { it.name == "Kersland Drive" }
        val arms = calloutArms(location, 237.0, street)
        assertTrue("$arms", "Service to Kersland Drive Car Park goes right" in arms)
    }

    /** With no junction to announce, at two recorded positions in the car parks of supermarkets */
    @Test
    fun theLaneAheadIsOnlyAnnouncedWhenItLeadsOut() {
        fun ahead(location: LngLatAlt, heading: Double): String? {
            val lane = nearestWay(location) { it.featureValue == "service" }
            return addIntersectionCalloutFromDescription(
                IntersectionDescription(lane, userOn(lane, location, heading)),
                null,
                gridState = gridState,
                minimumAheadTier = RoadTier.MINOR
            )?.positionedStrings?.single()?.text
        }
        assertEquals(
            "Ahead Service to Gavin's Mill Road, heading northwest",
            ahead(LngLatAlt(-4.3158189, 55.939981), 303.0)
        )
        assertNull(ahead(LngLatAlt(-4.3146543, 55.940721), 167.0))
    }
}
