package org.scottishtecharmy.soundscape.geoengine.mvttranslation

import org.scottishtecharmy.soundscape.geoengine.utils.ResourceMapper
import org.scottishtecharmy.soundscape.i18n.LocalizedStrings
import org.scottishtecharmy.soundscape.i18n.PluralKey
import org.scottishtecharmy.soundscape.i18n.StringKey
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Resolves a feature class to the name of its string resource, e.g. "osm_sports_field" */
private class ResourceNameLocalizedStrings : LocalizedStrings {
    override fun get(key: StringKey, vararg args: Any?): String = key.name
    override fun getOrNull(key: StringKey, vararg args: Any?): String? = key.name
    override fun getPlural(key: PluralKey, quantity: Int, vararg args: Any?): String = key.name
    override fun resolveFeatureClass(key: String): String? =
        ResourceMapper.getStringResource(key)?.key
}

/**
 * Unnamed pitches are called out by their sport, artworks by their artwork_type and information
 * POIs by their information tag, rather than as the "Sports Field", "Gallery" and "Information" of
 * their OpenMapTiles class - and attractions (viewpoints, zoos) by their subclass, not "Attraction".
 */
class MvtFeatureTypeTextTest {
    private val localized = ResourceNameLocalizedStrings()

    private fun text(
        featureClass: String,
        subclass: String?,
        properties: Map<String, Any?>? = null,
    ) = MvtFeature().apply {
        this.featureClass = featureClass
        featureSubClass = subclass
        this.properties = properties?.let { HashMap(it) }
    }.getText(localized).text

    @Test
    fun pitchIsCalledOutBySport() {
        assertEquals("Osm_pitch_skateboard", text("pitch", "skateboard"))
        assertEquals("Osm_pitch_soccer", text("pitch", "soccer"))
        assertEquals("Osm_pitch_bmx", text("pitch", "bmx"))
    }

    @Test
    fun rugbyAndHockeyVariantsShareAString() {
        assertEquals("Osm_pitch_rugby", text("pitch", "rugby_union"))
        assertEquals("Osm_pitch_rugby", text("pitch", "rugby_league"))
        assertEquals("Osm_pitch_field_hockey", text("pitch", "hockey"))
    }

    @Test
    fun pitchWithSeveralSportsUsesTheFirst() {
        assertEquals("Osm_pitch_soccer", text("pitch", "soccer;basketball"))
    }

    @Test
    fun pitchFallsBackToSportNounThenSportsField() {
        // wrestling has a sport name but no pitch name
        assertEquals("Osm_wrestling", text("pitch", "wrestling"))
        assertEquals("Osm_sports_field", text("pitch", "not_a_real_sport"))
        assertEquals("Osm_sports_field", text("pitch", null))
    }

    @Test
    fun artworkIsCalledOutByType() {
        assertEquals(
            "Osm_artwork_mural",
            text("art_gallery", "artwork", mapOf("artwork_type" to "mural"))
        )
        assertEquals(
            "Osm_artwork_statue",
            text("art_gallery", "artwork", mapOf("artwork_type" to "statue;sculpture"))
        )
    }

    @Test
    fun artworkWithoutKnownTypeIsArtwork() {
        assertEquals("Osm_artwork", text("art_gallery", "artwork"))
        assertEquals(
            "Osm_artwork",
            text("art_gallery", "artwork", mapOf("artwork_type" to "bust_of_someone"))
        )
    }

    @Test
    fun otherArtGallerySubclassesKeepTheirOwnName() {
        assertEquals("Osm_gallery", text("art_gallery", "gallery"))
        assertEquals("Osm_arts_centre", text("art_gallery", "arts_centre"))
    }

    @Test
    fun informationIsCalledOutByType() {
        assertEquals("Osm_information_guidepost", text("information", "guidepost"))
        assertEquals("Osm_information_board", text("information", "board"))
        assertEquals("Osm_information_tactile_map", text("information", "tactile_map"))
        assertEquals("Osm_information_tactile_model", text("information", "tactile_model"))
        assertEquals("Osm_information_map", text("information", "hikingmap"))
        assertEquals("Osm_information_office", text("information", "visitor_centre"))
    }

    @Test
    fun informationWithoutKnownTypeIsInformation() {
        assertEquals("Osm_information", text("information", null))
        // a subclass without its own name isn't used raw: "stele" has no string at all
        assertEquals("Osm_information", text("information", "stele"))
    }

    @Test
    fun attractionIsCalledOutByType() {
        // The unnamed viewpoints above Aberfoyle were "Attraction"
        assertEquals("Osm_viewpoint", text("attraction", "viewpoint"))
        assertEquals("Osm_zoo", text("attraction", "zoo"))
    }

    @Test
    fun attractionWithoutKnownTypeIsAttraction() {
        assertEquals("Osm_attraction", text("attraction", "attraction"))
        assertEquals("Osm_attraction", text("attraction", "not_a_real_attraction"))
        assertEquals("Osm_attraction", text("attraction", null))
    }

    @Test
    fun placesInAGroupingClassAreCalledWhatTheyAre() {
        // Each of these was called by the name of its class, given in the comment
        assertEquals("Osm_pub", text("beer", "pub")) // Alcohol Shop
        assertEquals("Osm_charging_station", text("fuel", "charging_station")) // Gas Station
        assertEquals("Osm_books", text("library", "books")) // Library
        assertEquals("Osm_car_repair", text("car", "car_repair")) // Car Dealer
        assertEquals("Osm_supermarket", text("grocery", "supermarket")) // Convenience Store
        assertEquals("Osm_post_office", text("post", "post_office")) // Post Box
        assertEquals("Osm_parcel_locker", text("post", "parcel_locker")) // Post Box
        assertEquals("Osm_community_centre", text("town_hall", "community_centre")) // Town Hall
        assertEquals("Osm_kindergarten", text("school", "kindergarten")) // School
        assertEquals("Osm_hostel", text("lodging", "hostel")) // Hotel
        assertEquals("Osm_clinic", text("hospital", "clinic")) // Hospital
        assertEquals("Osm_ruins", text("castle", "ruins")) // Castle
        assertEquals("Osm_lawyer", text("office", "lawyer")) // Office
        assertEquals("Osm_taxi", text("office", "taxi")) // Office
        assertEquals("Osm_hardware", text("shop", "hardware")) // Shop
    }

    @Test
    fun groupingClassWithoutKnownSubclassUsesTheClassName() {
        assertEquals("Osm_shop", text("shop", "not_a_real_shop"))
        assertEquals("Osm_office", text("office", null))
        assertEquals("Osm_castle", text("castle", "castle"))
        assertEquals("Osm_post_box", text("post", "post_box"))
    }

    @Test
    fun namedPlaceInAGroupingClassHasItsOwnTypeBesideItsName() {
        val pub = MvtFeature().apply {
            name = "The Horseshoe"
            featureClass = "beer"
            featureSubClass = "pub"
        }.getText(localized)
        assertEquals("The Horseshoe", pub.text)
        assertEquals("osm_pub", pub.additionalText)
    }

    @Test
    fun otherClassesStillUseTheClassName() {
        // place_of_worship's subclass is the religion, not a name for the place
        assertEquals("Osm_place_of_worship", text("place_of_worship", "christian"))
        // and an entrance's is the kind of entrance: "service" on its own is a road
        assertEquals("Osm_entrance", text("entrance", "service"))
    }

    @Test
    fun qualifiedKeysAreNotSearchCategories() {
        assertNull(ResourceMapper.entries()["pitch_skateboard"])
        assertNull(ResourceMapper.entries()["artwork_mural"])
        assertTrue(ResourceMapper.hasResource("pitch_skateboard"))
        assertEquals("pitch_soccer", ResourceMapper.qualifiedKey("pitch", "soccer"))
        assertNull(ResourceMapper.qualifiedKey("pitch", "wrestling"))
        assertNull(ResourceMapper.qualifiedKey("pitch", null))
        assertFalse(ResourceMapper.getUnfoundKeys().contains("pitch_wrestling"))
    }

    /**
     * A platform mapped as an area is class path, subclass platform. A path that ends on one is
     * named as going to it, so it has to be a "Platform" - by its class it was a "Path", and the
     * steps down to Hillfoot were "Path to Path via steps".
     */
    @Test
    fun platformIsCalledAPlatformNotAPath() {
        assertEquals("Osm_platform", text("path", "platform"))
    }

    @Test
    fun naptanLandmarkIsOnlyThePlaceItself() {
        assertEquals("Primary School", naptanLandmarkName("at Primary School"))
        assertEquals("Library", naptanLandmarkName("Opp. Library"))
        assertEquals("St Mary's Church", naptanLandmarkName("o/s St Mary's Church"))
        assertEquals("Town Hall", naptanLandmarkName(" adjacent to Town Hall "))
        // A place whose name only starts with the same letters is left alone
        assertEquals("Marks & Spencer", naptanLandmarkName("Marks & Spencer"))
        assertEquals("Nearby Stores", naptanLandmarkName("Nearby Stores"))
        assertEquals("Atholl Arms", naptanLandmarkName("Atholl Arms"))
        assertEquals("9 Maulsford Avenue", naptanLandmarkName("at 9 Maulsford Avenue"))
    }

    @Test
    fun naptanLandmarkThatIsOnlyAHouseNumberIsLeftOut() {
        for (landmark in listOf("at 44-66", "at 19", "Opp 23/24", "1A", "No 235", "outside No. 7", "")) {
            assertNull(naptanLandmarkName(landmark), landmark)
        }
    }
}
