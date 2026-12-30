package org.scottishtecharmy.soundscape.locationprovider

import android.Manifest
import android.app.Application
import android.content.Context
import android.location.Location
import android.location.LocationManager
import android.os.Looper
import android.os.SystemClock
import androidx.test.core.app.ApplicationProvider
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.tasks.Tasks
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mockito
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowSystemClock
import java.time.Duration

/** The location providers start from Android's last known location only if it's recent. */
@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class)
class CachedFixTest {
    private val app = ApplicationProvider.getApplicationContext<Application>()
    private val locationManager =
        app.getSystemService(Context.LOCATION_SERVICE) as LocationManager

    @Before
    fun setUp() {
        shadowOf(app).grantPermissions(Manifest.permission.ACCESS_FINE_LOCATION)
        // So that a fix can be hours old without being from before the phone started
        ShadowSystemClock.advanceBy(Duration.ofHours(5))
    }

    private fun fix(provider: String, ageSeconds: Long, latitude: Double = 55.0) =
        Location(provider).apply {
            this.latitude = latitude
            longitude = -4.0
            accuracy = 5f
            // The wall clock always says new: only the clock from boot is to be trusted
            time = System.currentTimeMillis()
            elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() - ageSeconds * 1_000_000_000L
        }

    private fun androidProvider(vararg fixes: Location): AndroidLocationProvider {
        for (fix in fixes)
            shadowOf(locationManager).setLastKnownLocation(fix.provider, fix)
        return AndroidLocationProvider(app)
    }

    private fun googleProvider(fix: Location?): GooglePlayLocationProvider {
        val client = Mockito.mock(FusedLocationProviderClient::class.java)
        Mockito.`when`(client.lastLocation).thenReturn(Tasks.forResult(fix))
        return Mockito.mockStatic(LocationServices::class.java).use { services ->
            services.`when`<FusedLocationProviderClient> {
                LocationServices.getFusedLocationProviderClient(app as Context)
            }.thenReturn(client)
            GooglePlayLocationProvider(app).also { shadowOf(Looper.getMainLooper()).idle() }
        }
    }

    private fun assertNoLocation(provider: LocationProvider) {
        assertFalse(provider.hasValidLocation())
        assertNull(provider.filteredLocationFlow.value)
    }

    @Test
    fun androidIgnoresOldFix() {
        assertNoLocation(androidProvider(fix(LocationManager.GPS_PROVIDER, 3 * 3600)))
        assertNoLocation(androidProvider(fix(LocationManager.GPS_PROVIDER, 61)))
    }

    @Test
    fun androidUsesRecentFix() {
        val provider = androidProvider(fix(LocationManager.GPS_PROVIDER, 59))
        assertEquals(55.0, provider.locationFlow.value!!.latitude, 0.0001)
        assertEquals(55.0, provider.filteredLocationFlow.value!!.latitude, 0.0001)
    }

    @Test
    fun androidUsesTheNewerFix() {
        val provider = androidProvider(
            fix(LocationManager.GPS_PROVIDER, 50, latitude = 55.0),
            fix(LocationManager.NETWORK_PROVIDER, 10, latitude = 56.0)
        )
        assertEquals(56.0, provider.locationFlow.value!!.latitude, 0.0001)
    }

    @Test
    fun googleIgnoresOldFix() {
        assertNoLocation(googleProvider(fix("fused", 3 * 3600)))
        assertNoLocation(googleProvider(fix("fused", 61)))
        assertNoLocation(googleProvider(null))
    }

    @Test
    fun googleUsesRecentFix() {
        val provider = googleProvider(fix("fused", 59))
        assertEquals(55.0, provider.locationFlow.value!!.latitude, 0.0001)
        assertEquals(55.0, provider.filteredLocationFlow.value!!.latitude, 0.0001)
    }
}
