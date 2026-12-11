package org.scottishtecharmy.soundscape

import okio.Path.Companion.toPath
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.scottishtecharmy.soundscape.geoengine.MAX_ZOOM_LEVEL
import org.scottishtecharmy.soundscape.geoengine.TreeId
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.Intersection
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.MvtFeature
import org.scottishtecharmy.soundscape.geoengine.mvttranslation.vectorTileToGeoJson
import org.scottishtecharmy.soundscape.geoengine.utils.ResourceMapper
import org.scottishtecharmy.soundscape.geoengine.utils.SuperCategoryId
import org.scottishtecharmy.soundscape.geoengine.utils.decompressTile
import org.scottishtecharmy.soundscape.geoengine.utils.getXYTile
import org.scottishtecharmy.soundscape.geoengine.utils.pmtiles.PmTilesReader
import org.scottishtecharmy.soundscape.geojsonparser.geojson.FeatureCollection
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import java.io.File

/**
 * A report, not a test: the most common kinds of POI in each test extract that have no OSM string,
 * so that a callout can't say what they are. An unnamed one isn't called out at all, and a named
 * one is called out by its name alone. Use it to choose which osm_* strings to add next.
 *
 * Every z15 tile of each extract is read, and a POI is looked up the way MvtFeature.getText does
 * it: by its specificTypeKey, then its class, then its subclass. Transit stops are left out, since
 * they have strings of their own, and so are POIs with neither a class nor a subclass, which
 * getText calls by their name alone. A POI that crosses tiles is counted once, by its OSM id.
 *
 * It takes a few minutes, so it only runs when asked for:
 *
 *     ./gradlew :app:testDebugUnitTest --tests '*OsmStringCoverageReport*' -PosmStringReport=all
 *
 * -PosmStringReport takes a comma-separated list of extracts instead of "all", e.g. paris-fr. The
 * report is written to app/build/test-output/osm-string-coverage.txt.
 */
class OsmStringCoverageReport {

    private class Kind(val featureType: String?, val featureClass: String?, val featureSubClass: String?)

    private class Count {
        val named = HashSet<Long>()
        val unnamed = HashSet<Long>()
        var superCategory: SuperCategoryId = SuperCategoryId.UNCATEGORIZED
        val total get() = named.size + unnamed.size
    }

    // POIs in these super categories are the ones callouts can announce
    private val calledOut = setOf(
        SuperCategoryId.OBJECT,
        SuperCategoryId.PLACE,
        SuperCategoryId.INFORMATION,
        SuperCategoryId.MOBILITY,
        SuperCategoryId.SAFETY,
        SuperCategoryId.LANDMARK,
    )

    // MvtFeature.getText names these with a string of their own, whatever their class
    private val transitValues = setOf("bus_stop", "station", "tram_stop", "subway", "ferry_terminal")

    private fun MvtFeature.hasString(): Boolean =
        listOf(specificTypeKey(), featureClass, featureSubClass).any { ResourceMapper.hasResource(it) }

    private fun survey(extract: File): Map<String, Count> {
        val counts = HashMap<String, Count>()
        // OSM ids are only unique within an OSM type, and a few features carry none at all. Those
        // get a negative id of their own, so each is counted once per tile it's in.
        var anonymous = 0L
        val reader = PmTilesReader(extract.path.toPath())
        try {
            val (west, south, east, north) = reader.bounds.toList()
            val (minX, minY) = getXYTile(LngLatAlt(west, north), MAX_ZOOM_LEVEL)
            val (maxX, maxY) = getXYTile(LngLatAlt(east, south), MAX_ZOOM_LEVEL)
            for (x in minX..maxX) {
                for (y in minY..maxY) {
                    val raw = reader.getTile(MAX_ZOOM_LEVEL, x, y) ?: continue
                    val tile = decompressTile(reader.tileCompression, raw) ?: continue
                    val tileData = vectorTileToGeoJson(
                        x, y, tile,
                        HashMap<LngLatAlt, Intersection>(),
                        HashMap<String, FeatureCollection>(),
                        true,
                        MAX_ZOOM_LEVEL
                    )
                    for (feature in tileData[TreeId.POIS.id].features) {
                        val poi = feature as MvtFeature
                        if (poi.featureValue in transitValues) continue
                        // With neither, getText says the name alone and never looks for a string
                        if (poi.featureClass == null && poi.featureSubClass == null) continue
                        if (poi.hasString()) continue
                        val key = listOf(poi.featureType, poi.featureClass, poi.featureSubClass)
                            .joinToString("|") { it ?: "-" }
                        val count = counts.getOrPut(key) { Count() }
                        count.superCategory = poi.superCategory
                        val id = if (poi.osmId != 0L) poi.osmId else --anonymous
                        if (poi.displayName != null) count.named.add(id) else count.unnamed.add(id)
                    }
                }
            }
        } finally {
            reader.close()
        }
        return counts
    }

    private fun StringBuilder.table(title: String, rows: List<Pair<String, Count>>, limit: Int) {
        appendLine(title)
        if (rows.isEmpty()) {
            appendLine("  (none)")
            return
        }
        appendLine("  %7s %7s %7s  %-13s %-18s %-24s %s".format(
            "total", "unnamed", "named", "category", "type", "class", "subclass"))
        for ((key, count) in rows.take(limit)) {
            val (type, cls, sub) = key.split("|")
            appendLine("  %7d %7d %7d  %-13s %-18s %-24s %s".format(
                count.total, count.unnamed.size, count.named.size,
                count.superCategory.name.lowercase(), type, cls, sub))
        }
        if (rows.size > limit) appendLine("  ... and ${rows.size - limit} more")
    }

    @Test
    fun mostCommonPoisWithoutAnOsmString() {
        val wanted = System.getProperty("osmStringReport")
        assumeTrue(
            "Set -PosmStringReport=all (or a list of extracts) to write the OSM string report",
            !wanted.isNullOrBlank()
        )
        val extracts = File(offlineExtractPath).listFiles { f -> f.name.endsWith(".pmtiles") }!!
            .filter { wanted == "all" || it.name.removeSuffix(".pmtiles") in wanted.split(",") }
            .sortedBy { it.name }
        assumeTrue("No extracts matching '$wanted' in $offlineExtractPath", extracts.isNotEmpty())

        val all = HashMap<String, Count>()
        val report = StringBuilder()
        report.appendLine("POIs with no OSM string, by number of distinct OSM features")
        report.appendLine("Columns: type, class and subclass are the MvtFeature featureType, featureClass and featureSubClass.")
        for (extract in extracts) {
            val started = System.currentTimeMillis()
            val counts = survey(extract)
            for ((key, count) in counts) {
                val combined = all.getOrPut(key) { Count() }
                combined.superCategory = count.superCategory
                combined.named.addAll(count.named)
                combined.unnamed.addAll(count.unnamed)
            }
            val sorted = counts.entries.map { it.key to it.value }.sortedByDescending { it.second.total }
            report.appendLine()
            report.appendLine("=== ${extract.name.removeSuffix(".pmtiles")} " +
                "(${(System.currentTimeMillis() - started) / 1000}s) ===")
            report.table("Called out:", sorted.filter { it.second.superCategory in calledOut }, 40)
            report.table("Uncategorised (not called out, but listed and searchable):",
                sorted.filter { it.second.superCategory !in calledOut }, 15)
        }

        if (extracts.size > 1) {
            val sorted = all.entries.map { it.key to it.value }.sortedByDescending { it.second.total }
            report.appendLine()
            report.appendLine("=== All extracts ===")
            report.table("Called out:", sorted.filter { it.second.superCategory in calledOut }, 80)
            report.table("Uncategorised:", sorted.filter { it.second.superCategory !in calledOut }, 30)
        }

        val out = testOutputFile("osm-string-coverage.txt")
        out.writeText(report.toString())
        println(report)
        println("Written to ${out.absolutePath}")
    }
}
