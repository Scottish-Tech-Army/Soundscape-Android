package org.scottishtecharmy.soundscape.screens.markers_routes.screens.markersscreen

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.scottishtecharmy.soundscape.audio.AudioType
import org.scottishtecharmy.soundscape.database.local.dao.RouteDao
import org.scottishtecharmy.soundscape.database.local.model.MarkerEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteEntity
import org.scottishtecharmy.soundscape.database.local.model.RouteMarkerCrossRef
import org.scottishtecharmy.soundscape.geoengine.GridState
import org.scottishtecharmy.soundscape.geoengine.filters.TrackedCallout
import org.scottishtecharmy.soundscape.geojsonparser.geojson.LngLatAlt
import org.scottishtecharmy.soundscape.locationprovider.DeviceDirection
import org.scottishtecharmy.soundscape.locationprovider.SoundscapeLocation
import org.scottishtecharmy.soundscape.platform.nameCollator
import org.scottishtecharmy.soundscape.preferences.PreferenceKeys
import org.scottishtecharmy.soundscape.preferences.PreferencesListener
import org.scottishtecharmy.soundscape.preferences.PreferencesProvider
import org.scottishtecharmy.soundscape.screens.home.data.LocationDescription
import org.scottishtecharmy.soundscape.services.BeaconState
import org.scottishtecharmy.soundscape.services.RoutePlayerState
import org.scottishtecharmy.soundscape.services.ServiceConnection
import org.scottishtecharmy.soundscape.services.mediacontrol.MediaControllableService
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

private class FakeRouteDao : RouteDao {
    private var nextMarkerId = 1L
    private var nextRouteId = 1L

    val markersFlow = MutableStateFlow<List<MarkerEntity>>(emptyList())
    val routesFlow = MutableStateFlow<List<RouteEntity>>(emptyList())
    val crossRefs = mutableListOf<RouteMarkerCrossRef>()

    override suspend fun insertMarker(marker: MarkerEntity): Long {
        val id = if (marker.markerId != 0L) marker.markerId else nextMarkerId++
        val stored = MarkerEntity(id, marker.name, marker.longitude, marker.latitude, marker.fullAddress)
        markersFlow.value = markersFlow.value.filterNot { it.markerId == id } + stored
        return id
    }

    override suspend fun updateMarker(marker: MarkerEntity) {
        markersFlow.value = markersFlow.value.map { if (it.markerId == marker.markerId) marker else it }
    }

    override suspend fun getMarkerById(markerId: Long): MarkerEntity? =
        markersFlow.value.find { it.markerId == markerId }

    override suspend fun getMarkerByLocation(longitude: Double, latitude: Double): MarkerEntity? =
        markersFlow.value.find { it.longitude == longitude && it.latitude == latitude }

    override suspend fun getAllMarkers(): List<MarkerEntity> = markersFlow.value

    override fun getAllMarkersFlow(): Flow<List<MarkerEntity>> = markersFlow

    override suspend fun insertRoute(route: RouteEntity): Long {
        val id = if (route.routeId != 0L) route.routeId else nextRouteId++
        val stored = RouteEntity(id, route.name, route.description)
        routesFlow.value = routesFlow.value.filterNot { it.routeId == id } + stored
        return id
    }

    override suspend fun addMarkerToRoute(crossRef: RouteMarkerCrossRef) {
        crossRefs.add(crossRef)
    }

    override suspend fun removeMarkerFromRoute(routeId: Long, markerId: Long) {
        crossRefs.removeAll { it.routeId == routeId && it.markerId == markerId }
    }

    override suspend fun removeMarkersForRoute(routeId: Long) {
        crossRefs.removeAll { it.routeId == routeId }
    }

    override suspend fun getAllRoutes(): List<RouteEntity> = routesFlow.value

    override suspend fun getRouteById(routeId: Long): RouteEntity? =
        routesFlow.value.find { it.routeId == routeId }

    override suspend fun getMarkerCrossReference(routeId: Long): List<RouteMarkerCrossRef> =
        crossRefs.filter { it.routeId == routeId }

    override fun getAllRoutesFlow(): Flow<List<RouteEntity>> = routesFlow

    override suspend fun removeRoute(routeId: Long) {
        routesFlow.value = routesFlow.value.filterNot { it.routeId == routeId }
        crossRefs.removeAll { it.routeId == routeId }
    }

    override suspend fun removeMarker(markerId: Long) {
        markersFlow.value = markersFlow.value.filterNot { it.markerId == markerId }
    }

    override suspend fun deleteAllRouteMarkerCrossRefs() {
        crossRefs.clear()
    }

    override suspend fun deleteAllMarkers() {
        markersFlow.value = emptyList()
    }

    override suspend fun deleteAllRoutes() {
        routesFlow.value = emptyList()
    }
}

private class FakePreferencesProvider : PreferencesProvider {
    private val booleans = mutableMapOf<String, Boolean>()
    private val strings = mutableMapOf<String, String>()
    private val floats = mutableMapOf<String, Float>()

    override fun getBoolean(key: String, default: Boolean): Boolean = booleans[key] ?: default
    override fun getString(key: String, default: String): String = strings[key] ?: default
    override fun getFloat(key: String, default: Float): Float = floats[key] ?: default

    override fun putBoolean(key: String, value: Boolean) {
        booleans[key] = value
    }

    override fun putString(key: String, value: String) {
        strings[key] = value
    }

    override fun clearAll() {
        booleans.clear()
        strings.clear()
        floats.clear()
    }

    override fun addListener(listener: PreferencesListener) {}
    override fun removeListener(listener: PreferencesListener) {}
}

private class FakeMediaControllableService : MediaControllableService {
    var startBeaconCalledWith: Pair<LngLatAlt, String>? = null

    override fun routeMute(): Boolean = false
    override fun unmuteBeacon() {}
    override fun routeSkipNext(): Boolean = false
    override fun routeSkipPrevious(): Boolean = false
    override fun myLocation() {}
    override fun whatsAroundMe() {}

    override val filteredLocationFlow: StateFlow<SoundscapeLocation?> = MutableStateFlow(null)

    override fun speakText(
        text: String,
        type: AudioType,
        latitude: Double,
        longitude: Double,
        heading: Double,
    ) {
    }

    override fun clearTextToSpeechQueue() {}
    override fun createBeacon(location: LngLatAlt?, headingOnly: Boolean) {}
    override fun destroyBeacon() {}

    override var menuActive: Boolean = false
    override fun speak2dText(text: String, clearQueue: Boolean, earcon: String?) {}
    override fun callbackHoldOff() {}
    override fun requestAudioFocus(): Boolean = true
    override fun aheadOfMe() {}
    override fun nearbyMarkers() {}
    override fun routeStop() {}
    override fun routeStartById(routeId: Long) {}
    override fun startBeacon(location: LngLatAlt, name: String) {
        startBeaconCalledWith = location to name
    }

    override val locationFlow: StateFlow<SoundscapeLocation?> = MutableStateFlow(null)
    override val orientationFlow: StateFlow<DeviceDirection?> = MutableStateFlow(null)
    override val beaconFlow: StateFlow<BeaconState> = MutableStateFlow(BeaconState())
    override val currentRouteFlow: StateFlow<RoutePlayerState> = MutableStateFlow(RoutePlayerState())
    override val gridStateFlow: StateFlow<GridState?> = MutableStateFlow(null)

    override fun routeStartReverse(routeId: Long) {}
    override fun getLocationDescription(location: LngLatAlt): LocationDescription =
        LocationDescription(location = location)

    override suspend fun searchResult(query: String): List<LocationDescription>? = null
    override fun isAudioEngineBusy(): Boolean = false
    override fun speakCallout(callout: TrackedCallout?, addModeEarcon: Boolean): Long = 0L
}

private class FakeServiceConnection(
    initialBound: Boolean = false,
    override val service: MediaControllableService? = null,
) : ServiceConnection {
    override val serviceBoundState: StateFlow<Boolean> = MutableStateFlow(initialBound)
}

@OptIn(ExperimentalCoroutinesApi::class)
class MarkersViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_marksMarkersScreenAndUsesPrefDefaults() = runTest {
        val vm = MarkersViewModel(FakeRouteDao(), FakePreferencesProvider(), FakeServiceConnection())

        val state = vm.uiState.value
        assertTrue(state.markers)
        assertFalse(state.isSortByName) // distance by default
        assertTrue(state.isSortAscending)
        assertTrue(state.entries.isEmpty())
    }

    @Test
    fun initialState_readsPersistedSortPreferences() = runTest {
        val prefs = FakePreferencesProvider()
        prefs.putBoolean(PreferenceKeys.MARKERS_SORT_BY_NAME, true)
        prefs.putBoolean(PreferenceKeys.MARKERS_SORT_ASCENDING, false)

        val vm = MarkersViewModel(FakeRouteDao(), prefs, FakeServiceConnection())

        assertTrue(vm.uiState.value.isSortByName)
        assertFalse(vm.uiState.value.isSortAscending)
    }

    @Test
    fun init_populatesEntriesFromDaoFlow() = runTest {
        val dao = FakeRouteDao()
        dao.markersFlow.value = listOf(
            MarkerEntity(1L, "Zebra", 1.0, 2.0),
            MarkerEntity(2L, "Apple", 3.0, 4.0),
        )
        val vm = MarkersViewModel(dao, FakePreferencesProvider(), FakeServiceConnection())
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(2, vm.uiState.value.entries.size)
    }

    @Test
    fun cycleSort_stepsThroughAllFourOrdersAndPersistsThem() = runTest {
        val prefs = FakePreferencesProvider()
        prefs.putBoolean(PreferenceKeys.MARKERS_SORT_BY_NAME, true)
        prefs.putBoolean(PreferenceKeys.MARKERS_SORT_ASCENDING, true)
        val vm = MarkersViewModel(FakeRouteDao(), prefs, FakeServiceConnection())

        val seen = mutableListOf<Pair<Boolean, Boolean>>()
        repeat(4) {
            vm.cycleSort()
            val state = vm.uiState.value
            seen.add(state.isSortByName to state.isSortAscending)
            assertEquals(state.isSortByName, prefs.getBoolean(PreferenceKeys.MARKERS_SORT_BY_NAME, !state.isSortByName))
            assertEquals(state.isSortAscending, prefs.getBoolean(PreferenceKeys.MARKERS_SORT_ASCENDING, !state.isSortAscending))
        }

        // name Z-A, nearest first, furthest first, back to name A-Z
        assertEquals(listOf(true to false, false to true, false to false, true to true), seen)
    }

    @Test
    fun clearErrorMessage_clearsError() = runTest {
        val vm = MarkersViewModel(FakeRouteDao(), FakePreferencesProvider(), FakeServiceConnection())

        vm.clearErrorMessage()

        assertEquals(null, vm.uiState.value.errorMessage)
    }

    @Test
    fun startBeacon_forwardsToService() = runTest {
        val service = FakeMediaControllableService()
        val vm = MarkersViewModel(
            FakeRouteDao(),
            FakePreferencesProvider(),
            FakeServiceConnection(service = service),
        )

        val location = LngLatAlt(5.0, 6.0)
        vm.startBeacon(location, "Beacon name")

        assertEquals(location to "Beacon name", service.startBeaconCalledWith)
    }

    @Test
    fun sortMarkers_byNameAscendingAndDescending() {
        val markers = listOf(
            LocationDescription(name = "Banana", location = LngLatAlt()),
            LocationDescription(name = "Apple", location = LngLatAlt()),
        )

        val ascending = sortMarkers(markers, sortByName = true, sortAscending = true, userLocation = null)
        assertEquals(listOf("Apple", "Banana"), ascending.map { it.name })

        val descending = sortMarkers(markers, sortByName = true, sortAscending = false, userLocation = null)
        assertEquals(listOf("Banana", "Apple"), descending.map { it.name })
    }

    @Test
    fun sortMarkers_byNameIgnoresCase() {
        val markers = listOf(
            LocationDescription(name = "banana", location = LngLatAlt()),
            LocationDescription(name = "Cherry", location = LngLatAlt()),
            LocationDescription(name = "apple", location = LngLatAlt()),
        )

        val ascending = sortMarkers(markers, sortByName = true, sortAscending = true, userLocation = null)
        assertEquals(listOf("apple", "banana", "Cherry"), ascending.map { it.name })
    }

    private fun sortedNames(names: List<String>, languageTag: String) =
        sortMarkers(
            names.map { LocationDescription(name = it, location = LngLatAlt()) },
            sortByName = true,
            sortAscending = true,
            userLocation = null,
            nameOrder = nameCollator(languageTag),
        ).map { it.name }

    @Test
    fun sortMarkers_byNameKeepsUkrainianLettersInAlphabeticalOrder() {
        // Є, І, Ї and Ґ come before А in Unicode, so a plain comparison put them first. Ґ is a
        // letter of its own after Г to ICU, which is what Collator is on Android and iOS, but an
        // accented Г to the JDK's Collator that the host tests run on - so "Гай" is a word that
        // comes before "Ґанок" either way.
        assertEquals(
            listOf("Аптека", "Гай", "Ґанок", "Евакуація", "Євробазар", "Ірпінь", "Їжак", "Яблуко"),
            sortedNames(listOf("Яблуко", "Ірпінь", "Їжак", "Євробазар", "Ґанок", "Аптека", "Гай", "Евакуація"), "uk"),
        )
    }

    @Test
    fun sortMarkers_byNamePutsSwedishLettersAfterZ() {
        // Å, Ä and Ö are separate letters at the end of the Swedish alphabet, in that order - which
        // isn't their order in Unicode, and which search normalisation would fold into A and O
        assertEquals(
            listOf("Zinken", "Åre", "Ängby", "Örebro"),
            sortedNames(listOf("Örebro", "Ängby", "Zinken", "Åre"), "sv"),
        )
    }

    @Test
    fun sortMarkers_byNameSortsFrenchAccentsWithTheirLetter() {
        // An accented É is an E, not a letter after Z
        assertEquals(
            listOf("Arbre", "École", "Eglise", "Zoo"),
            sortedNames(listOf("Zoo", "École", "Arbre", "Eglise"), "fr"),
        )
    }

    @Test
    fun cycleSort_switchesBetweenNameAndDistanceOrder() = runTest {
        val dao = FakeRouteDao()
        // Near to the user but last alphabetically, and far but first alphabetically
        dao.markersFlow.value = listOf(
            MarkerEntity(1L, "Apple", -4.30, 55.90),
            MarkerEntity(2L, "Zebra", -4.25, 55.86),
        )
        val vm = MarkersViewModel(dao, FakePreferencesProvider(), FakeServiceConnection())
        vm.updateUserLocation(LngLatAlt(-4.25, 55.86))
        testDispatcher.scheduler.advanceUntilIdle()

        // Nearest first
        assertEquals(listOf("Zebra", "Apple"), vm.uiState.value.entries.map { it.name })
        vm.cycleSort() // furthest first
        assertEquals(listOf("Apple", "Zebra"), vm.uiState.value.entries.map { it.name })
        vm.cycleSort() // name A-Z
        assertEquals(listOf("Apple", "Zebra"), vm.uiState.value.entries.map { it.name })
        vm.cycleSort() // name Z-A
        assertEquals(listOf("Zebra", "Apple"), vm.uiState.value.entries.map { it.name })
        vm.cycleSort() // nearest first
        assertEquals(listOf("Zebra", "Apple"), vm.uiState.value.entries.map { it.name })
    }

    @Test
    fun updateUserLocation_sortsByDistanceOnFirstFixOnly() = runTest {
        val dao = FakeRouteDao()
        dao.markersFlow.value = listOf(
            MarkerEntity(1L, "West", -4.30, 55.86),
            MarkerEntity(2L, "East", -4.20, 55.86),
        )
        val vm = MarkersViewModel(dao, FakePreferencesProvider(), FakeServiceConnection())
        testDispatcher.scheduler.advanceUntilIdle()

        vm.updateUserLocation(LngLatAlt(-4.21, 55.86))
        assertEquals(listOf("East", "West"), vm.uiState.value.entries.map { it.name })

        // Walking west doesn't reshuffle the list under the user...
        vm.updateUserLocation(LngLatAlt(-4.29, 55.86))
        assertEquals(listOf("East", "West"), vm.uiState.value.entries.map { it.name })

        // ...but the next sort uses the latest location
        repeat(4) { vm.cycleSort() }
        assertEquals(listOf("West", "East"), vm.uiState.value.entries.map { it.name })
    }
}
