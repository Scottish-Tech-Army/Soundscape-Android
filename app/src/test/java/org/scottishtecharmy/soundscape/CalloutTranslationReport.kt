package org.scottishtecharmy.soundscape

import java.io.File
import android.app.Application
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.scottishtecharmy.soundscape.audio.AudioEngine
import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.geoengine.DirectionMode
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geoengine.callouts.buildAheadOfMeCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildBeaconCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildBeaconMoreInfoCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildMyLocationCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildNearbyMarkersCallout
import org.scottishtecharmy.soundscape.geoengine.callouts.buildWhatsAroundMeCallout
import org.scottishtecharmy.soundscape.geoengine.filters.TrackedCallout
import org.scottishtecharmy.soundscape.geoengine.formatDistanceAndDirection
import org.scottishtecharmy.soundscape.utils.formatBytes
import org.scottishtecharmy.soundscape.geoengine.metric
import org.scottishtecharmy.soundscape.geoengine.speakCalloutCommon
import org.scottishtecharmy.soundscape.geoengine.utils.ResourceMapper
import org.scottishtecharmy.soundscape.geoengine.utils.geocoders.OfflineGeocoder
import org.scottishtecharmy.soundscape.geoengine.utils.getDestinationCoordinate
import org.scottishtecharmy.soundscape.geoengine.utils.rulers.CheapRuler
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.i18n.joinRoadNames
import org.scottishtecharmy.soundscape.i18n.ComposeLocalizedStrings
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.PluralKey
import org.scottishtecharmy.soundscape.i18n.StringKey
import org.scottishtecharmy.soundscape.screens.onboarding.language.installLocaleContext
import java.util.Locale

/**
 * A report, not a test: what Soundscape says on a fixed set of recorded journeys, in each
 * language, exactly as it would be spoken. A translation is reviewed one string at a time, but
 * heard with a street name, a distance and other strings around it, and that is where cases,
 * articles, word order and punctuation go wrong.
 *
 * Every language replays every clip from the start with map data of its own: names made up for
 * unnamed paths ("Pavement next to Main Street") are kept on the map in the language that first
 * asked for them.
 *
 * It only runs when asked for, by scripts/render-callouts.py, which runs it and lines the
 * languages up against the English:
 *
 *     ./gradlew :app:testDebugUnitTest --tests '*CalloutTranslationReport*' -PcalloutReport=all -PtestForks=8
 *
 * -PcalloutReport takes a comma-separated list of values-* qualifiers instead of "all", e.g.
 * de,pt-rBR. Each language is written to app/build/test-output/callouts/<qualifier>.json.
 *
 * The languages are shared out between the subclasses at the end, as a class is the unit that
 * Gradle shares out between test JVMs.
 */
@RunWith(RobolectricTestRunner::class) // The real strings are read through Android's resources
@Config(sdk = [35], application = Application::class)
abstract class CalloutTranslationReport(private val shard: Int) {

    /** Part of a recording. [askAt] are the points where the user presses the buttons as well. */
    private class Clip(val name: String, val gpx: String, val start: Int, val end: Int, vararg val askAt: Int)

    private val clips = listOf(
        // On foot: junctions, pavements, paths, crossings, shops, bus stops
        Clip("milngavie-precinct", "WalkFromTesco-pixel", 0, 330, 100, 300),
        Clip("moor-road", "WalkToTesco-samsung", 220, 470, 400),
        Clip("westerton-canal", "pixel-merged", 7700, 8480, 8000),
        Clip("buchanan-street", "travel-4", 2050, 2300, 2200),
        // In vehicles: roads, settlements, motorway junctions, railways, rivers, stops
        Clip("bristol-bus", "bristol-bus", 720, 940, 800),
        Clip("motorway", "Motorway", 0, 700, 300),
        Clip("train", "GiffnockToCentral", 0, 600, 200),
        Clip("tram", "EdinburghTram-synthetic", 0, 600),
    )

    private val beaconName = "Milngavie Library"

    /** The language's own names for some of the names in the journeys, or null to keep them all */
    private var localNames: LocalNames? = null

    /**
     * Names of a language's own to hear it spoken with, from `translations/callout-names.json`.
     * A Scottish name never takes a German article or a Turkish ending as a name of the language
     * does, and a recogniser listening for the language makes nonsense of it.
     *
     * A name is changed where a string is filled in with it, so that the grammar is worked out
     * for the new name, and once more in the finished callout for a name that no string was
     * filled with. Part of a longer name is left alone: "Milngavie Station" stays as it is.
     */
    private class LocalNames(private val names: List<Pair<Regex, String>>) {
        fun put(text: String): String =
            names.fold(text) { changed, (name, local) -> name.replace(changed, Regex.escapeReplacement(local)) }

        companion object {
            fun of(qualifier: String): LocalNames? {
                var folder: File? = File("").absoluteFile
                while (folder != null && !File(folder, "translations/callout-names.json").exists()) {
                    folder = folder.parentFile
                }
                val all = JSONObject(File(folder!!, "translations/callout-names.json").readText())
                val language = all.optJSONObject(qualifier)?.getJSONArray("names") ?: return null
                val replaces = all.getJSONArray("_replaces")
                return LocalNames(
                    (0 until replaces.length())
                        .map { replaces.getString(it) to language.getString(it) }
                        .sortedByDescending { it.first.length }
                        .map { (name, local) ->
                            Regex(
                                "(?<![\\p{L}\\p{N}])(?<!\\bof )" + Regex.escape(name) +
                                    "(?![\\p{L}\\p{N}])(?! \\p{Lu})"
                            ) to local
                        }
                )
            }
        }
    }

    @Test
    fun calloutsInEachLanguage() {
        val wanted = System.getProperty("calloutReport")
        assumeTrue(
            "Set -PcalloutReport=all (or a list of qualifiers) to write the callout report",
            !wanted.isNullOrBlank()
        )
        val mine = languages.filterIndexed { index, qualifier ->
            (index % SHARDS == shard) && ((wanted == "all") || (qualifier in wanted!!.split(",")))
        }
        val originalLocale = Locale.getDefault()
        // Map names and "1,4 kilomètre" follow the language the app is set to
        installLocaleContext(RuntimeEnvironment.getApplication()) { Locale.getDefault() }
        try {
            for (qualifier in mine) {
                RuntimeEnvironment.setQualifiers("+$qualifier")
                Locale.setDefault(Locale.forLanguageTag(qualifier.replace("-r", "-")))
                val lines = JSONArray()
                localNames = if (System.getProperty("calloutNames") == "local") {
                    LocalNames.of(qualifier)
                } else {
                    null
                }
                for (clip in clips) replay(clip, qualifier, lines)
                fillTemplates(lines)
                val folder = if (System.getProperty("calloutNames") == "local") "callouts-local" else "callouts"
                testOutputFile("$folder/$qualifier.json").writeText(lines.toString(1))
            }
        } finally {
            Locale.setDefault(originalLocale)
        }
    }

    private fun replay(clip: Clip, qualifier: String, lines: JSONArray) {
        val strings = RecordingStrings(ComposeLocalizedStrings(), localNames)

        fun speak(id: String, callout: TrackedCallout?, geometry: UserGeometry?, mode: String) {
            val speech = RecordingAudioEngine()
            speakCalloutCommon(
                callout, false, speech, geometry,
                CheapRuler(geometry?.location?.latitude ?: 0.0), mode
            )
            speech.spoken.forEachIndexed { index, text ->
                val place = callout?.positionedStrings?.getOrNull(index)?.location ?: callout?.location
                lines.put(
                    JSONObject()
                        .put("id", "${clip.name}/$id/$index")
                        // Names from the map can differ between languages, and change which of two
                        // places is called out first, so the scripts only compare the same place
                        .put("at", place?.let { "%.5f,%.5f".format(Locale.ROOT, it.latitude, it.longitude) } ?: "")
                        .put("text", localNames?.put(text) ?: text)
                        .put("strings", JSONArray(strings.heardIn(text)))
                )
            }
            strings.forget()
        }

        MvtTileTest().testMovingGrid(
            "src/test/res/org/scottishtecharmy/soundscape/gpxFiles/${clip.gpx}.gpx",
            "callouts/replay/$qualifier-${clip.name}.txt",
            "callouts/replay/$qualifier-${clip.name}.geojson",
            startIndex = clip.start,
            endIndex = clip.end,
            localized = strings,
            onFix = { index, geometry, gridState, settlementGrid ->
                if (index in clip.askAt) ask(index, geometry, gridState, settlementGrid, strings, ::speak)
                strings.forget()
            },
            onCallout = { index, callout ->
                speak("$index", callout, callout.userGeometry, DirectionMode.COMPASS)
            },
        )
    }

    /** Everything the user can ask to hear, and between them every way of giving a direction */
    private fun ask(
        index: Int,
        geometry: UserGeometry,
        gridState: GridState,
        settlementGrid: GridState,
        strings: LocalizedStrings,
        speak: (String, TrackedCallout?, UserGeometry?, String) -> Unit,
    ) {
        val withBeacon = UserGeometry(
            location = geometry.location,
            speed = geometry.speed,
            mapMatchedWay = geometry.mapMatchedWay,
            mapMatchedLocation = geometry.mapMatchedLocation,
            mapMatchedRailway = geometry.mapMatchedRailway,
            travelHeading = geometry.heading(),
            currentBeacon = getDestinationCoordinate(geometry.location, 320.0, 1240.0),
        )
        val geocoder = OfflineGeocoder(gridState, settlementGrid)
        speak(
            "$index-my-location",
            buildMyLocationCallout(withBeacon, true, geocoder, strings, gridState),
            withBeacon, DirectionMode.COMPASS
        )
        for (mode in listOf(
            DirectionMode.COMPASS, DirectionMode.CLOCK_FACE, DirectionMode.DEGREES, DirectionMode.LEFT_RIGHT
        )) {
            speak(
                "$index-around-me-$mode",
                buildWhatsAroundMeCallout(withBeacon, true, strings, gridState, mode),
                withBeacon, mode
            )
        }
        speak(
            "$index-ahead-of-me",
            buildAheadOfMeCallout(withBeacon, true, strings, gridState),
            withBeacon, DirectionMode.COMPASS
        )
        speak(
            "$index-nearby-markers",
            buildNearbyMarkersCallout(withBeacon, true, strings, gridState),
            withBeacon, DirectionMode.COMPASS
        )
        for (units in listOf("metric", "imperial")) {
            metric = (units == "metric")
            speak(
                "$index-beacon-$units", buildBeaconCallout(withBeacon, strings),
                withBeacon, DirectionMode.COMPASS
            )
            speak(
                "$index-beacon-more-info-$units",
                buildBeaconMoreInfoCallout(withBeacon, strings, beaconName, null),
                withBeacon, DirectionMode.COMPASS
            )
        }
        metric = true
    }

    /**
     * What the clips never reach: rare templates filled in by hand with the kind of value the app
     * gives them, and what the app says back to a voice command. [StringKey]s that are still left
     * out are listed by scripts/render-callouts.py.
     */
    private fun fillTemplates(lines: JSONArray) {
        val strings = RecordingStrings(ComposeLocalizedStrings(), localNames)

        fun say(key: StringKey, vararg args: Any?) {
            val text = strings.get(key, *args)
            lines.put(
                JSONObject().put("id", "templates/$key")
                    .put("text", text)
                    .put("strings", JSONArray(strings.heardIn(text)))
            )
            strings.forget()
        }
        fun place(value: String) = strings.resolveFeatureClass(value)!!

        val road = "Main Street"
        val town = "Milngavie"
        val distance = strings.getPlural(PluralKey.DistanceMeters, 40, "40")
        val path = place("path")
        val steps = place("steps")

        say(StringKey.ConfectNameToDeadEndVia, path, steps)
        say(StringKey.ConfectNameToLockedGate, path)
        say(StringKey.ConfectNameToLockedGateVia, path, steps)
        say(StringKey.ConfectNameLockedGate)
        say(StringKey.ConfectNameToNoAccessGate, path)
        say(StringKey.ConfectNameToNoAccessGateVia, path, steps)
        say(StringKey.ConfectNameNoAccessGate)
        say(StringKey.ConfectNamePavementNextTo, road)
        say(StringKey.ConfectNamePavement)
        say(StringKey.CalloutsNoBeaconActive)
        say(StringKey.DirectionsNameIsCurrentlyStreetAddress, beaconName, distance, "12 $road")
        say(StringKey.IntersectionApproachingIntersection)
        say(StringKey.MarkersMarkerWithName, beaconName)
        say(StringKey.MarkersGenericName)
        say(StringKey.DirectionsOnRoad, road)
        say(StringKey.OsmBusStop)
        say(StringKey.OsmTrainStation)
        say(StringKey.OsmTramStop)
        say(StringKey.OsmSubwayNamed, "Hillhead")
        say(StringKey.OsmSubway)
        say(StringKey.OsmFerryTerminalNamed, "Renfrew")
        say(StringKey.OsmFerryTerminal)
        say(StringKey.DirectionsStreetSettlement, road, town)
        say(StringKey.DirectionsNearRoadAndSettlement, road, town)
        say(StringKey.DirectionsTransitStopNearSettlement, place("bus_stop"), town)
        say(StringKey.DirectionsTransitStopNearPoi, place("bus_stop"), beaconName)
        say(StringKey.DirectionsTransitStopStreetLocality, road, town)
        val junction = strings.get(StringKey.DirectionsJunctionWithRef, "17")
        say(StringKey.DirectionsJunctionWithRef, "17")
        say(StringKey.DirectionsOnRoadAtJunction, "M8", junction)
        say(StringKey.DirectionsCloseToSettlementInline, town)
        say(StringKey.DirectionsGenericTrain)
        say(StringKey.DirectionsCrossingRailwayGeneric)
        say(StringKey.DirectionsGoingUnderRailwayGeneric)
        say(StringKey.DirectionsEnteringTunnel)
        say(StringKey.DirectionsEnteringTunnelNamed, "Clyde Tunnel")
        say(StringKey.DirectionsEnteringTunnelVehicle)
        say(StringKey.DirectionsEnteringTunnelNamedVehicle, "Clyde Tunnel")
        say(
            StringKey.StreetDescriptionIntersection,
            joinRoadNames(
                listOf(road, "Station Road", "Douglas Street"),
                strings.get(StringKey.LastEntryInList, "Douglas Street"),
                strings.listSeparator,
            ),
        )
        say(StringKey.StreetDescriptionRelativeNear, road, "Station Road")
        say(StringKey.StreetDescriptionBetween, road, "Station Road", "Douglas Street")
        say(StringKey.StreetDescriptionUntil, road, distance, "Station Road")
        say(StringKey.StationaryOnWay, road)
        for (key in StringKey.entries) {
            when {
                key.name.startsWith("DirectionsAlong") -> say(key, road)
                Regex("Directions(Facing|Heading|Traveling)[NSEW]{1,2}|DirectionsCardinal\\w+Bound")
                    .matches(key.name) -> say(key)
            }
        }
        say(StringKey.GeneralErrorFindLocationError)
        say(StringKey.CalloutsNothingToCallOutNow)
        say(StringKey.UnknownLocation)
        say(StringKey.ActionRouteStarted, "To the library")
        say(StringKey.ActionRouteStopped)
        say(StringKey.ActionBeaconStarted, beaconName)
        say(StringKey.ActionBeaconStopped)
        say(StringKey.ActionNoSuchRoute, "To the library")
        say(StringKey.ActionNoSuchMarker, beaconName)
        say(StringKey.ActionItemNotFound)
        say(StringKey.ActionNoMarkersSaved)
        say(StringKey.ActionNoLocation)
        say(StringKey.ActionNoMapData)
        say(StringKey.ActionNoRouteActive)
        say(StringKey.ActionAtRouteStart)
        say(StringKey.ActionAtRouteEnd)
        say(StringKey.ActionNoOtherWaypoints)
        say(StringKey.ActionServiceNotRunning)
        for (level in listOf(
            StringKey.CalloutDetailSilent, StringKey.CalloutDetailQuiet,
            StringKey.CalloutDetailBalanced, StringKey.CalloutDetailDetailed
        )) {
            val text = strings.get(StringKey.CalloutDetailSet, strings.get(level))
            lines.put(
                JSONObject().put("id", "templates/CalloutDetailSet/$level").put("text", text)
                    .put("strings", JSONArray(strings.heardIn(text)))
            )
            strings.forget()
        }
        say(StringKey.ActionNoSuchCalloutDetail, "Loud")
        say(StringKey.MenuNoRoutes)
        say(StringKey.VoiceCmdRoutesList)
        say(StringKey.VoiceCmdMarkersList)

        // What a screen reader is given instead of "1.2 km" and "1.5 GB": the decimal mark as a
        // word, the digits after it apart, and the unit in full. They are not callouts, but
        // scripts/callout-audio.py hears them spoken along with the decimals that are.
        fun screenReader(id: String, text: String) {
            lines.put(
                JSONObject().put("id", "screen-reader/$id").put("text", text)
                    .put("strings", JSONArray(strings.heardIn(text)))
            )
            strings.forget()
        }
        screenReader("km", formatDistanceAndDirection(1200.0, null, strings, forAccessibility = true))
        metric = false
        screenReader("miles", formatDistanceAndDirection(1290.0, null, strings, forAccessibility = true))
        metric = true
        screenReader("size", formatBytes(1_250_000_000L, strings, forAccessibility = true))
    }

    /** The app's strings for the current locale, noting which were used and what they said */
    private class RecordingStrings(
        private val real: LocalizedStrings,
        private val localNames: LocalNames? = null,
    ) : LocalizedStrings by real {
        private fun local(args: Array<out Any?>): Array<Any?> =
            Array(args.size) { index -> (args[index] as? String)?.let { localNames?.put(it) ?: it } ?: args[index] }

        private class Said(val text: String, val key: String, val args: List<String>)

        private val used = LinkedHashMap<String, Said>()

        // Names made up for unnamed paths stay on the map, so later callouts have them too
        private val pathNames = LinkedHashMap<String, Said>()

        /**
         * The strings that [text] was put together from. One that is only there as part of a
         * longer one ("North" in "North West") isn't counted, unless it was given to it to fill in
         * ("Path" in "Path to dead end").
         */
        fun heardIn(text: String): List<String> {
            val present = (used + pathNames).values.filter { said ->
                said.text.any { it.isLetterOrDigit() } && text.contains(said.text, ignoreCase = true)
            }
            return present.filter { said ->
                present.none { longer ->
                    (longer.text.length > said.text.length) &&
                        longer.text.contains(said.text, ignoreCase = true) &&
                        longer.args.none { arg ->
                            arg.equals(said.text, ignoreCase = true) ||
                                (arg.any(Char::isLetter) && arg.contains(said.text, ignoreCase = true))
                        } &&
                        !text.replace(longer.text, "", ignoreCase = true)
                            .contains(said.text, ignoreCase = true)
                }
            }.map { it.key }.distinct()
        }

        fun forget() = used.clear()

        private fun note(key: String, said: String, vararg args: Any?): String {
            val names = if (key.startsWith("ConfectName")) pathNames else used
            names["$key $said"] = Said(said, key, args.map { it.toString() })
            return said
        }

        override fun get(key: StringKey, vararg args: Any?): String =
            local(args).let { note(key.name, real.get(key, *it), *it) }

        override fun getOrNull(key: StringKey, vararg args: Any?): String? =
            local(args).let { filled -> real.getOrNull(key, *filled)?.let { note(key.name, it, *filled) } }

        override fun getPlural(key: PluralKey, quantity: Int, vararg args: Any?): String =
            local(args).let { note(key.name, real.getPlural(key, quantity, *it), *it) }

        override fun resolveFeatureClass(key: String): String? =
            real.resolveFeatureClass(key)?.let {
                note(ResourceMapper.getStringResource(key)!!.key, it)
            }
    }

    /** Keeps what it is given to say */
    private class RecordingAudioEngine : AudioEngine {
        val spoken = mutableListOf<String>()

        override fun createTextToSpeech(
            text: String, type: AudioType, latitude: Double, longitude: Double, heading: Double
        ): Long {
            spoken.add(text)
            return spoken.size.toLong()
        }

        override fun createEarcon(
            asset: String, type: AudioType, latitude: Double, longitude: Double, heading: Double
        ): Long = 0L

        override fun createBeacon(location: LngLatAlt, headingOnly: Boolean): Long = 0L
        override fun destroyBeacon(beaconHandle: Long) {}
        override fun toggleBeaconMute(): Boolean = false
        override fun setBeaconMute(muted: Boolean) {}
        override fun clearTextToSpeechQueue() {}
        override fun getQueueDepth(): Long = 0L
        override fun isHandleActive(handle: Long): Boolean = false
        override fun updateGeometry(
            listenerLatitude: Double, listenerLongitude: Double, listenerHeading: Double?,
            focusGained: Boolean, duckingAllowed: Boolean, proximityNear: Double
        ) {}
        override fun setBeaconType(beaconType: String) {}
        override fun getListOfBeaconTypes(): Array<String> = emptyArray()
        override fun setSpeechLanguage(language: String): Boolean = true
        override fun onAllBeaconsCleared() {}
        override fun setHrtfEnabled(enabled: Boolean) {}
    }

    private companion object {
        const val SHARDS = 8

        val languages = listOf(
            "en", "ar", "bg", "bn", "ca", "cs", "da", "de", "el", "en-rGB", "es", "et", "fa",
            "fi", "fr", "fr-rCA", "ha", "hi", "hr", "hu", "id", "is", "it", "ja", "ko", "lt", "mr",
            "nb", "nl", "pa", "pl", "pt", "pt-rBR", "ro", "ru", "sk", "sl", "sr", "sv", "sw",
            "ta", "te", "th", "tr", "uk", "ur", "vi", "zh-rCN",
        )
    }
}

class CalloutTranslationReport0 : CalloutTranslationReport(0)
class CalloutTranslationReport1 : CalloutTranslationReport(1)
class CalloutTranslationReport2 : CalloutTranslationReport(2)
class CalloutTranslationReport3 : CalloutTranslationReport(3)
class CalloutTranslationReport4 : CalloutTranslationReport(4)
class CalloutTranslationReport5 : CalloutTranslationReport(5)
class CalloutTranslationReport6 : CalloutTranslationReport(6)
class CalloutTranslationReport7 : CalloutTranslationReport(7)
