package org.scottishtecharmy.soundscape.geoengine.utils.geocoders

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.UserGeometry
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.logging.AppLog
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.screens.home.data.LocationType
import org.scottishtecharmy.soundscape.utils.containsNumber

private val logger = AppLog.tag("FusedGeocoder")

/**
 * The FusedGeocoder uses Photon and platform geocoders together and picks the best results. The
 * platform geocoder works best for street addresses and individual businesses, but for everything
 * else photon is better.
 */
class FusedGeocoder(
    val gridState: GridState,
    private val photonGeocoder: PhotonGeocoder,
    private val platformGeocoder: SoundscapeGeocoder? = null,
) : SoundscapeGeocoder() {

    private val geocoderList: List<SoundscapeGeocoder> =
        if (platformGeocoder != null)
            listOf(platformGeocoder, photonGeocoder)
        else
            listOf(photonGeocoder)

    override suspend fun getAddressFromLocationName(
        locationName: String,
        nearbyLocation: LngLatAlt,
        localizedStrings: LocalizedStrings?
    ): List<LocationDescription> {

        // A platform geocoder which is itself a place search (MKLocalSearch on iOS) already
        // returns named businesses and landmarks with their category, which is the only reason
        // Photon is in this list for search. Merging the two would just produce each place twice.
        val placeSearch = geocoderList.firstOrNull { it.providesPlaceSearch }
        if (placeSearch != null) {
            return placeSearch.getAddressFromLocationName(
                locationName,
                nearbyLocation,
                localizedStrings
            ).orEmpty()
        }

        // One scope around all of the searches, so that they run at the same time: a scope each
        // would wait for the first geocoder to finish before starting the next
        val geocoderResults = coroutineScope {
            geocoderList.map { geocoder ->
                async {
                    geocoder.getAddressFromLocationName(
                        locationName,
                        nearbyLocation,
                        localizedStrings
                    )
                }
            }.awaitAll()
        }

        val results: MutableList<LocationDescription> = mutableListOf()
        val platformResults = if (geocoderList.size > 1) geocoderResults[0] else null
        var streetResult: LocationDescription? = null
        if (platformResults != null) {
            for (platformResult in platformResults) {
                logger.d { "Platform: $platformResult" }
                if (platformResult.locationType == LocationType.StreetNumber) {
                    streetResult = platformResult
                    if (locationName.containsNumber()) {
                        streetResult.name =
                            streetResult.description?.substringBefore(", ") ?: streetResult.name
                        logger.d { "Platform contains number: ${streetResult.name}" }
                    }

                    results.add(streetResult)
                    logger.d { "Use platform result" }
                    break
                }
            }
        }
        val photonResults = if (geocoderList.size > 1) geocoderResults[1] else geocoderResults[0]
        if (photonResults != null) {
            for (photonResult in photonResults) {
                logger.d { "Photon: $photonResult" }
                if (streetResult != null) {
                    logger.d { "streetResult was set, see if we can improve the name" }
                    if (photonResult.locationType == LocationType.StreetNumber) {
                        if (gridState.ruler.distance(
                                streetResult.location,
                                photonResult.location
                            ) < 100.0
                        ) {
                            logger.d { "Using photon result" }
                            // photonResult.name is only populated once something has called
                            // LocationDescription.process() on it (PhotonGeocoder itself doesn't -
                            // it defers that to whichever processor its caller wired up). Guard
                            // against blank here so an unprocessed photonResult can't silently
                            // wipe out a perfectly good platform-provided street name.
                            if (photonResult.name.isNotBlank()) {
                                streetResult.name = photonResult.name
                            }
                            streetResult.location = photonResult.location
                            streetResult.calloutLocation = photonResult.location
                            streetResult.typeDescription = photonResult.typeDescription
                            continue
                        }
                    }
                }
                results.add(photonResult)
            }
        }

        return results
    }

    override suspend fun getAddressFromLngLat(
        userGeometry: UserGeometry,
        localizedStrings: LocalizedStrings?,
        ignoreHouseNumbers: Boolean
    ): LocationDescription? {
        // Both lookups start at once. A house number from the platform geocoder is always the
        // answer, so when it has one Photon is cancelled rather than waited for: a slow Photon
        // used to hold My Location until MultiGeocoder's timeout, which then threw the platform's
        // answer away along with it.
        val result = coroutineScope {
            val photonLookup = async {
                photonGeocoder.getAddressFromLngLat(userGeometry, localizedStrings, ignoreHouseNumbers)
            }
            val platformResult = platformGeocoder?.getAddressFromLngLat(
                userGeometry,
                localizedStrings,
                ignoreHouseNumbers
            )
            if (platformResult?.locationType == LocationType.StreetNumber) {
                photonLookup.cancel()
                platformResult
            } else {
                photonLookup.await()
            }
        }
        // A network geocoder's house can be further down the street - the platform one picks
        // whichever of its answers is on the map matched road, and an address range is placed
        // along the middle of it. Too far off, its direction isn't where the user is.
        result?.calloutLocation = result?.calloutLocation?.takeIf {
            userGeometry.ruler.distance(userGeometry.location, it) <= MAX_ONLINE_CALLOUT_DISTANCE
        }
        return result
    }

    companion object {
        // How far away a network geocoder's house can be and still be spoken from its direction
        const val MAX_ONLINE_CALLOUT_DISTANCE = 25.0
    }
}
