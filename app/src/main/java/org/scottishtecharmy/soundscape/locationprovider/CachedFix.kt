package org.scottishtecharmy.soundscape.locationprovider

import android.location.Location
import android.os.SystemClock
import kotlin.time.Duration.Companion.nanoseconds
import kotlin.time.Duration.Companion.seconds

/** The same limit as IosLocationProvider's MAX_CACHED_FIX_AGE_SECONDS. */
private val MAX_CACHED_FIX_AGE = 60.seconds

/**
 * Whether Android's last known location is recent enough to start from.
 *
 * It can be hours old, and nothing after the providers looks at a fix's age: until a new fix came,
 * the user would hear about the place they had left as though they were still there. For callouts a
 * stale position is worse than none.
 *
 * The age is measured on the clock that counts from boot, so changing the phone's time can't make
 * an old fix look new.
 */
internal fun Location.isRecentEnoughToStartFrom(): Boolean {
    val age = (SystemClock.elapsedRealtimeNanos() - elapsedRealtimeNanos).nanoseconds
    return age in 0.seconds..MAX_CACHED_FIX_AGE
}
