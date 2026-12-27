package org.scottishtecharmy.soundscape.utils

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okio.Path.Companion.toPath
import org.scottishtecharmy.soundscape.geoengine.WANTED_EXTRACT_SCHEMA
import org.scottishtecharmy.soundscape.geoengine.utils.pmtiles.PmTilesReader
import org.scottishtecharmy.soundscape.geojsonparser.geojson.Feature
import org.scottishtecharmy.soundscape.network.GeoJsonParser
import org.scottishtecharmy.soundscape.platform.parseGpxTimestamp
import org.scottishtecharmy.soundscape.platform.systemFileSystem

fun findExtractPaths(path: String): List<String> {
    val dir = path.toPath()
    return try {
        systemFileSystem.list(dir)
            .filter { it.name.endsWith(".pmtiles") }
            .map { it.toString() }
    } catch (_: Exception) {
        emptyList()
    }
}

/**
 * Check that a .pmtiles extract is safe to hand to MapLibre as a tile source.
 *
 * MapLibre's native PMTilesFileSource gzip-decompresses sections of the extract as it renders.
 * Those decompress calls are not wrapped in a try/catch natively, so a corrupt or truncated
 * extract throws, escapes MapLibre's worker thread, hits std::terminate and aborts the whole
 * process - a native crash we cannot catch from Kotlin.
 *
 * The decompressible sections are spread across the whole file: header, root directory and JSON
 * metadata live at the front, but leaf directories and per-tile gzip data live at the tail. An
 * interrupted/truncated download keeps the front intact, so checking only the metadata is not
 * enough - MapLibre still crashes on a damaged tail. So [PmTilesReader] validates:
 *  1. the header-declared layout fits within the actual file (catches truncation cheaply),
 *  2. the root directory + JSON metadata decompress (front of file, via the constructor and
 *     [PmTilesReader.readMetadata]),
 *  3. the physically-last tile decompresses (tail of file, where truncation/padding lands, via
 *     [PmTilesReader.validateIntegrity]).
 *
 * This does file I/O, so callers should run it off the main thread.
 *
 * The result is cached per path, keyed by file size and last-modified time, so repeated calls for
 * the same unchanged extract (e.g. every time a map is created) don't re-validate. A re-downloaded
 * or deleted-and-replaced extract is re-validated automatically once its size or timestamp change.
 */
fun isPmtilesUsable(path: String): Boolean = validatePmtiles(path)?.usable ?: false

/**
 * The version of the Soundscape tile schema that a .pmtiles extract was built with, from the
 * "soundscape:schema" entry that planetiler-openmaptiles writes into its JSON metadata. Extracts
 * built before the version existed, and any that can't be read, count as 0.
 *
 * Shares [isPmtilesUsable]'s cache, so asking for both costs a single read of the file.
 */
fun readExtractSchema(path: String): Int = validatePmtiles(path)?.schema ?: 0

/**
 * When the extract at [path] was built, in milliseconds since the epoch, from the copy of its
 * manifest entry that the file carries, or null if it has none. See [extractBuildDate].
 *
 * Shares [isPmtilesUsable]'s cache.
 */
fun readExtractBuildDate(path: String): Long? = validatePmtiles(path)?.buildDate

/**
 * When the extract that a manifest entry or sidecar describes was built, in milliseconds since the
 * epoch, or null if it doesn't say. Two builds can share the same OpenStreetMap data, so this isn't
 * the date of the data. Nor is it "planetiler:buildtime" in a file's metadata, which is when the
 * planetiler program was built.
 *
 * It is the "created" property when there is one, and otherwise the date in the filename's build
 * prefix. An empty "created" means that the date isn't known, whatever the filename says.
 */
fun extractBuildDate(entry: Feature): Long? {
    val created = entry.properties?.get("created") as? String
    if (created != null) return parseGpxTimestamp(created)
    return buildDateFromFilename(entry.properties?.get("filename") as? String ?: return null)
}

/** The date in a build prefix, e.g. 6 December 2026 for "20261206-2149-glasgow-gb.pmtiles". */
internal fun buildDateFromFilename(filename: String): Long? {
    val prefix = buildPrefixRegex.find(filename.substringAfterLast('/'))?.value ?: return null
    val (year, month, day) =
        listOf(prefix.substring(0, 4), prefix.substring(4, 6), prefix.substring(6, 8))
    if (month.toInt() !in 1..12 || day.toInt() !in 1..31) return null
    return parseGpxTimestamp("$year-$month-${day}T00:00:00Z")
}

/** The manifest entry that an extract carries in its own metadata, or null if it has none. */
internal fun parseOwnManifestEntry(metadataJson: ByteArray): Feature? = try {
    Json.parseToJsonElement(metadataJson.decodeToString())
        .jsonObject[EXTRACT_METADATA_KEY]
        ?.let { GeoJsonParser.parseFeature(it.toString()) }
} catch (_: Exception) {
    null
}

/** Where step2-generate-extracts-from-geojson.py puts an extract's own manifest entry. */
private const val EXTRACT_METADATA_KEY = "soundscape:extract"

/**
 * Whether a downloaded extract should be flagged as needing an update. That is only the case when
 * re-downloading it would bring in tile contents that this version of the app makes use of: the
 * server has an extract with a newer schema than the one on the phone ([manifestEntry]'s "schema"),
 * and the app wants at least that newer schema ([WANTED_EXTRACT_SCHEMA]). A newer schema that the
 * app doesn't use yet, or fresh OSM data with the same schema, is not worth prompting for.
 *
 * With no manifest entry - manifest not fetched yet, fetch failed, or the extract withdrawn - there
 * is nothing to update to, so nothing is flagged.
 */
fun isExtractOutdated(
    localSchema: Int,
    manifestEntry: Feature?,
    wantedSchema: Int = WANTED_EXTRACT_SCHEMA,
): Boolean {
    val schemaProp = manifestEntry?.properties?.get("schema") ?: return false
    val serverSchema = (schemaProp as? Number)?.toInt()
        ?: (schemaProp as? String)?.toIntOrNull()
        ?: return false
    return localSchema < minOf(wantedSchema, serverSchema)
}

private fun validatePmtiles(path: String): PmtilesValidation? {
    val okioPath = path.toPath()
    val metadata = try {
        systemFileSystem.metadata(okioPath)
    } catch (_: Exception) {
        return null
    }
    val size = metadata.size
    val lastModified = metadata.lastModifiedAtMillis

    pmtilesUsableCache[path]?.let { cached ->
        if (cached.size == size && cached.lastModified == lastModified) {
            return cached
        }
    }

    var schema = 0
    var buildDate: Long? = null
    val usable = try {
        val reader = PmTilesReader(okioPath)
        try {
            val metadataJson = reader.readMetadata()
            schema = parseSchema(metadataJson)
            buildDate = parseOwnManifestEntry(metadataJson)?.let { extractBuildDate(it) }
            reader.validateIntegrity(size ?: 0L)
        } finally {
            reader.close()
        }
        true
    } catch (_: Exception) {
        false
    }
    val validation = PmtilesValidation(size, lastModified, usable, schema, buildDate)
    pmtilesUsableCache[path] = validation
    return validation
}

private fun parseSchema(metadataJson: ByteArray): Int = try {
    Json.parseToJsonElement(metadataJson.decodeToString())
        .jsonObject["soundscape:schema"]
        ?.jsonPrimitive
        ?.content
        ?.toIntOrNull() ?: 0
} catch (_: Exception) {
    0
}

private class PmtilesValidation(
    val size: Long?,
    val lastModified: Long?,
    val usable: Boolean,
    val schema: Int,
    val buildDate: Long?,
)

private val pmtilesUsableCache = mutableMapOf<String, PmtilesValidation>()

/**
 * Manifest "filename" values carry a server-side build prefix ahead of the logical extract name,
 * e.g. "20260820-1354-glasgow-gb.pmtiles". That prefix changes every time the planet-wide map is
 * rebuilt and the extracts regenerated, so an extract downloaded from one build has a different
 * filename from the same extract in a later manifest. Android additionally names its local copies
 * "glasgow-gb.v<timestamp>.pmtiles".
 *
 * [logicalExtractName] reduces any of those - a manifest filename, a remote path, or a local
 * path - to the stable identity of the extract ("glasgow-gb"), so downloaded files can be matched
 * against a manifest that has since been regenerated.
 */
fun logicalExtractName(filename: String): String =
    filename.substringAfterLast('/')
        .removeSuffix(".pmtiles")
        .replace(buildPrefixRegex, "")
        .replace(versionSuffixRegex, "")

/** Whether [filename] is one the app gave its own copy, "<logical name>.v<timestamp>.pmtiles". */
internal fun hasLocalVersion(filename: String): Boolean =
    versionSuffixRegex.containsMatchIn(filename.removeSuffix(".pmtiles"))

private val buildPrefixRegex = Regex("""^\d{8}-[0-9a-zA-Z]+-""")
private val versionSuffixRegex = Regex("""\.v\d+$""")
