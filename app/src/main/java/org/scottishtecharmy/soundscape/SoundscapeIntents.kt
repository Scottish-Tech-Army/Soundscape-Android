package org.scottishtecharmy.soundscape

import android.content.Context
import android.content.Intent
import android.location.Geocoder
import android.os.Build
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.intents.IncomingIntent
import org.scottishtecharmy.soundscape.intents.IntentEventBus
import org.scottishtecharmy.soundscape.intents.IntentParser
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.utils.AnalyticsProvider
import org.scottishtecharmy.soundscape.utils.AndroidOfflineMapImporter
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLDecoder

class SoundscapeIntents(
    private val bus: IntentEventBus,
    private val offlineMapImporter: AndroidOfflineMapImporter,
) {
    private lateinit var geocoder: Geocoder

    private fun useGeocoderToGetAddress(
        location: String,
        context: Context,
        fallbackLat: Double? = null,
        fallbackLon: Double? = null,
    ) {
        geocoder = Geocoder(context)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val geocodeListener =
                Geocoder.GeocodeListener { addresses ->
                    logger.d { "getFromLocationName $location has ${addresses.size} result" }
                    val address = addresses.firstOrNull()
                    if (address != null) {
                        publishGeocoded(
                            address.getAddressLine(0),
                            address.longitude,
                            address.latitude
                        )
                    } else if (fallbackLat != null && fallbackLon != null) {
                        publishLatLon(fallbackLat, fallbackLon)
                    }
                }
            logger.d { "Call getFromLocationName on $location" }
            geocoder.getFromLocationName(location, 1, geocodeListener)
        } else {
            logger.d { "Pre-API33: $location" }

            @Suppress("DEPRECATION")
            val address = geocoder.getFromLocationName(location, 1)?.firstOrNull()
            if (address != null) {
                publishGeocoded(address.getAddressLine(0), address.longitude, address.latitude)
            } else if (fallbackLat != null && fallbackLon != null) {
                publishLatLon(fallbackLat, fallbackLon)
            }
        }
    }

    private fun publishGeocoded(name: String, longitude: Double, latitude: Double) {
        bus.publish(
            IncomingIntent.OpenLocation(
                LocationDescription(name = name, location = LngLatAlt(longitude, latitude))
            )
        )
    }

    private fun publishLatLon(latitude: Double, longitude: Double) {
        bus.publish(
            IncomingIntent.OpenLocation(
                LocationDescription(
                    name = "$latitude,$longitude",
                    location = LngLatAlt(longitude, latitude),
                )
            )
        )
    }

    private fun getRedirectUrl(
        url: String,
        context: Context?,
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            getRedirectUrlSync(url, context)
        }
    }

    fun getRedirectUrlSync(
        url: String,
        context: Context?,
    ): String {
        val urlTmp: URL?
        val connection: HttpURLConnection?

        try {
            logger.d { "Open URL $url" }
            urlTmp = URL(url)

            logger.d { "Open connection" }
            connection = urlTmp.openConnection() as HttpURLConnection
            logger.d { "Response ${connection.responseCode}" }

            val redUrl = connection.url.toString()
            connection.disconnect()

            if (connection.responseCode != 200)
                return ""

            logger.d { "Maps URL: $redUrl" }
            val decodedUrl = URLDecoder.decode(redUrl, "UTF-8")
            logger.d { "Decoded maps URL: $decodedUrl" }

            val placeName =
                decodedUrl.substringAfter("maps/place/").substringBefore("/")
            logger.d { "Place name: $placeName" }
            if (context == null)
                return placeName

            useGeocoderToGetAddress(placeName, context)
            return placeName

        } catch (e: IOException) {
            e.printStackTrace()
            return ""
        }
    }

    /** Handles inbound intents and publishes results to [IntentEventBus]:
     *
     * - geo:/soundscape: URLs with lat,lon → geocoded then OpenLocation (best-effort)
     * - soundscape://feature/... → OpenFeature
     * - soundscape://route/{name|stop} → StartRouteByName / StopRoute
     * - soundscape://action/{name} and soundscape://beacon/{name} → PerformAction
     * - https://links.soundscape.scottishtecharmy.org/v1/sharemarker?... → OpenLocation
     * - text/plain ACTION_SEND containing maps.app.goo.gl → follow + geocode
     * - content:// JSON or GPX route file → ImportRoute
     */
    fun parse(
        intent: Intent,
        mainActivity: MainActivity,
    ) {
        when {
            intent.action == Intent.ACTION_SEND -> {
                if ("text/plain" == intent.type) {
                    intent.getStringExtra(Intent.EXTRA_TEXT)?.let { plainText ->
                        logger.d { "Intent text: $plainText" }
                        if (plainText.contains("maps.app.goo.gl")) {
                            AnalyticsProvider.getInstance().logEvent("intentGoogleMapShare", null)
                            try {
                                getRedirectUrl(plainText, mainActivity)
                            } catch (e: Exception) {
                                logger.e { "Exception: $e" }
                            }
                        }
                    }
                }
            }

            else -> {
                val uri = intent.data ?: return

                // Try the shared parser first for geo:, soundscape:, and our share marker https URL.
                val parsed = IntentParser.parseUrl(uri.toString())
                if (parsed != null) {
                    // The action links control the app - stop the beacon, speak the user's
                    // location - with nothing to say who is asking. Another app or an
                    // automation is fine, but a web page shouldn't be able to. A browser marks
                    // the intents it sends as BROWSABLE, so those are ignored. This can't be
                    // done in the manifest: an intent filter can't exclude hosts, and the
                    // browsable soundscape:// filter has to accept any host for the legacy
                    // soundscape://lat,lon links.
                    if (parsed is IncomingIntent.PerformAction &&
                        intent.hasCategory(Intent.CATEGORY_BROWSABLE)
                    ) {
                        logger.w { "Ignoring action link from a browser: $uri" }
                        AnalyticsProvider.getInstance().logEvent("intentActionFromBrowser", null)
                        return
                    }
                    handleParsed(parsed, mainActivity)
                    return
                }

                // Fall through: file import via content://
                if (Intent.ACTION_VIEW == intent.action || Intent.ACTION_MAIN == intent.action) {
                    val data = intent.data
                    if (data != null && "content" == data.scheme) {
                        importContentUri(intent, mainActivity)
                    }
                }
            }
        }
    }

    private fun handleParsed(intent: IncomingIntent, mainActivity: MainActivity) {
        when (intent) {
            is IncomingIntent.OpenLatLon -> {
                AnalyticsProvider.getInstance().logEvent("intentGeoSchemaUrl", null)
                val lat = intent.latitude
                val lon = intent.longitude
                try {
                    check(Geocoder.isPresent())
                    useGeocoderToGetAddress(
                        "$lat,$lon",
                        mainActivity,
                        fallbackLat = lat,
                        fallbackLon = lon,
                    )
                } catch (_: Exception) {
                    publishLatLon(lat, lon)
                }
            }

            is IncomingIntent.OpenLocation -> {
                AnalyticsProvider.getInstance().logEvent("intentShareMarker", null)
                bus.publish(intent)
            }

            is IncomingIntent.OpenFeature -> {
                AnalyticsProvider.getInstance().logEvent("intentOpenFeature", null)
                bus.publish(intent)
            }

            IncomingIntent.StopRoute -> {
                AnalyticsProvider.getInstance().logEvent("intentStopRoute", null)
                bus.publish(intent)
            }

            is IncomingIntent.StartRouteByName -> {
                AnalyticsProvider.getInstance().logEvent("intentStartRoute", null)
                bus.publish(intent)
            }

            is IncomingIntent.PerformAction -> {
                AnalyticsProvider.getInstance().logEvent("intentAction", null)
                bus.publish(intent)
            }

            is IncomingIntent.StartRoute,
            is IncomingIntent.ImportRoute,
            IncomingIntent.OpenOfflineMaps -> {
                bus.publish(intent)
            }
        }
    }

    private fun importContentUri(intent: Intent, mainActivity: MainActivity) {
        val uri = intent.data ?: return
        logger.d { "Import data from content ${uri.path}" }
        // An offline map passed on by someone who could download it. Checked by content, not
        // by MIME type: messaging apps and file managers send it as application/octet-stream.
        if (AndroidOfflineMapImporter.isPmtiles(mainActivity, uri)) {
            AnalyticsProvider.getInstance().logEvent("intentOfflineMapImport", null)
            offlineMapImporter.importUri(uri)
            bus.publish(IncomingIntent.OpenOfflineMaps)
            return
        }
        try {
            val input = mainActivity.contentResolver.openInputStream(uri) ?: return
            input.use { stream ->
                if (stream.available() > 1_000_000) throw Exception("File too large")
                val text = stream.bufferedReader().readText()
                val imported =
                    if (intent.type == "application/json" || intent.type == "application/octet-stream") {
                        IntentParser.parseRouteJson(text) ?: IntentParser.parseGpx(text)
                    } else {
                        IntentParser.parseGpx(text) ?: IntentParser.parseRouteJson(text)
                    }
                if (imported != null) {
                    AnalyticsProvider.getInstance().logEvent("intentJsonImport", null)
                    bus.publish(imported)
                } else {
                    logger.w { "Failed to parse route file from content uri" }
                }
            }
        } catch (e: Exception) {
            logger.e { "Failed to import file from intent: $e" }
        }
    }

    companion object {
        private const val TAG = "SoundscapeIntents"
        private val logger = AppLog.tag(TAG)
    }
}
