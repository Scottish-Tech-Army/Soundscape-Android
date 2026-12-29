package org.scottishtecharmy.soundscape.geoengine.callouts

import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.utils.PointAndDistanceAndHeading
import org.scottishtecharmy.soundscape.geoengine.utils.getCentroidOfPolygon
import org.scottishtecharmy.soundscape.geoengine.utils.multiPolygonContainsCoordinates
import org.scottishtecharmy.soundscape.geoengine.utils.polygonContainsCoordinates
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.Ruler
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LineString
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.geojsonparser.geojson.MultiPolygon
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Polygon

/**
 * How far in from the outline the user has to have been. A fix on the pavement can be several
 * metres off, and is often inside the building beside it: walking past St Joseph's Church in
 * Milngavie, seven fixes in a row were.
 */
private const val WELL_INSIDE_METRES = 10.0

/** How far from the outline an entrance can be and still be the building's own */
private const val ENTRANCE_METRES = 2.0

/**
 * Whether the user is inside a building, such as a supermarket. They are from the first position
 * that is well inside its outline until the first one outside it, so walking along the inside of
 * the wall changes nothing. A building less than twice [WELL_INSIDE_METRES] wide never counts:
 * there's no telling it from the pavement outside.
 */
internal class InsideBuilding {
    private var building: MvtFeature? = null

    fun update(userGeometry: UserGeometry, gridState: GridState) {
        val location = userGeometry.location
        val containing =
            if (userGeometry.inStreetPreview || userGeometry.inVehicle()) null
            else gridState.buildingContaining(location)
        // By id, as a new grid has a new feature for the same building
        val stillInside = (containing != null) && (containing.osmId == building?.osmId)
        building = containing?.takeIf {
            stillInside || (it.distanceToOutline(location, userGeometry.ruler) >= WELL_INSIDE_METRES)
        }
    }

    /**
     * Whether the junctions and roads around are out of the building. The paths in some stations and
     * shopping centres are on the map, and a user who is on one of those can follow it.
     */
    fun leavesOutWays(userGeometry: UserGeometry): Boolean {
        val building = building ?: return false
        val matched = userGeometry.mapMatchedLocation?.point ?: return true
        return !building.contains(matched)
    }

    /** Whether [feature], [nearestPoint] of which is nearest to the user, is out of the building */
    fun leavesOut(
        feature: MvtFeature,
        nearestPoint: PointAndDistanceAndHeading,
        ruler: Ruler
    ): Boolean {
        val building = building ?: return false
        // The nearest point of a place next door is on the wall between the two, which could count
        // as being on either side of it, so an area is where its middle is
        val middle = (feature.geometry as? Polygon)?.let { getCentroidOfPolygon(it) }
        if ((nearestPoint.distance == 0.0) || building.contains(middle ?: nearestPoint.point))
            return false
        // The doors are on the outline, so they can be on either side of it
        return (feature.properties?.get("entrance") == null) ||
            (building.distanceToOutline(nearestPoint.point, ruler) > ENTRANCE_METRES)
    }
}

private fun MvtFeature.contains(location: LngLatAlt): Boolean = when (val area = geometry) {
    is Polygon -> polygonContainsCoordinates(location, area)
    is MultiPolygon -> multiPolygonContainsCoordinates(location, area)
    else -> false
}

private fun MvtFeature.distanceToOutline(location: LngLatAlt, ruler: Ruler): Double {
    val outlines = when (val area = geometry) {
        is Polygon -> listOf(area.coordinates[0])
        is MultiPolygon -> area.coordinates.map { it[0] }
        else -> emptyList()
    }
    return outlines.minOfOrNull { ruler.distanceToLineString(location, LineString(it)).distance }
        ?: Double.MAX_VALUE
}
