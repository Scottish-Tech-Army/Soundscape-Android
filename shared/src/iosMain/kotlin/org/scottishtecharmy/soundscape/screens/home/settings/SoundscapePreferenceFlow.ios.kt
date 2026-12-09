package org.scottishtecharmy.soundscape.screens.home.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toKString
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import me.zhanghai.compose.preference.MapPreferences
import me.zhanghai.compose.preference.Preferences
import platform.Foundation.NSArray
import platform.Foundation.NSBundle
import platform.Foundation.NSNotification
import platform.Foundation.NSNotificationCenter
import platform.Foundation.NSNumber
import platform.Foundation.NSOperationQueue
import platform.Foundation.NSString
import platform.Foundation.NSUserDefaults
import platform.Foundation.NSUserDefaultsDidChangeNotification

@Composable
internal actual fun rememberSoundscapePreferenceFlow(): MutableStateFlow<Preferences> {
    val userDefaults = NSUserDefaults.standardUserDefaults
    val flow = remember { createSoundscapePreferenceFlow(userDefaults) }

    DisposableEffect(flow) {
        val observer = NSNotificationCenter.defaultCenter.addObserverForName(
            name = NSUserDefaultsDidChangeNotification,
            `object` = userDefaults,
            queue = NSOperationQueue.mainQueue,
        ) { _: NSNotification? ->
            flow.publishExternalChange(userDefaults.readSoundscapePreferences().asMap())
        }
        onDispose { NSNotificationCenter.defaultCenter.removeObserver(observer) }
    }
    return flow
}

private fun createSoundscapePreferenceFlow(
    userDefaults: NSUserDefaults,
): MutableStateFlow<Preferences> {
    val flow = MutableStateFlow(userDefaults.readSoundscapePreferences())
    @OptIn(DelicateCoroutinesApi::class)
    GlobalScope.launch(Dispatchers.Main.immediate) {
        var known = flow.value.asMap()
        flow.drop(1).collect {
            val desired = it.asMap()
            userDefaults.applyPreferenceEdits(preferenceEdits(known, desired))
            known = desired
        }
    }
    return flow
}

private fun NSUserDefaults.readSoundscapePreferences(): Preferences {
    val bundleId = NSBundle.mainBundle.bundleIdentifier ?: return MapPreferences(emptyMap())
    @Suppress("UNCHECKED_CAST")
    val dictionary =
        (persistentDomainForName(bundleId) as? Map<String, Any>)
            ?: return MapPreferences(emptyMap())
    return MapPreferences(
        buildMap {
            for ((key, value) in dictionary) {
                if (key.isLegacyKey()) continue
                val converted = value.toPreferenceValueOrNull() ?: continue
                put(key, converted)
            }
        },
    )
}

/**
 * Writes what the Settings screen changed, a key at a time.
 *
 * Only the changed keys are touched, the way Android does it (see [preferenceEdits]), so values
 * this screen merely read - another SDK's, the legacy app's GDA keys, StoreKit's timestamp that
 * a Float round-trip would round - are left exactly as they were.
 *
 * Booleans go through setBool, which stores a real property-list boolean. Handing a Kotlin
 * Boolean to NSUserDefaults inside a Kotlin collection doesn't: Kotlin/Native boxes it as its own
 * NSNumber subclass rather than CFBoolean, the property list writer saves that as the integer 1
 * or 0, and after the next launch the setting reads back as an Int - which crashed any Settings
 * switch that cast it to a Boolean.
 */
internal fun NSUserDefaults.applyPreferenceEdits(edits: PreferenceEdits) {
    for (key in edits.removed) removeObjectForKey(key)
    for ((key, value) in edits.changed) {
        @Suppress("CAST_NEVER_SUCCEEDS")
        when (value) {
            is Boolean -> setBool(value, forKey = key)
            is Int -> setInteger(value.toLong(), forKey = key)
            is Float -> setFloat(value, forKey = key)
            is String -> setObject(value, forKey = key)
            is Set<*> ->
                @Suppress("UNCHECKED_CAST")
                setObject((value as Set<String>).map { it as NSString } as NSArray, forKey = key)
            else -> throw IllegalArgumentException("Unsupported type for value $value")
        }
    }
}

// The legacy iOS app's settings, which LegacyMigrator translates once on
// first launch and then leaves in place untouched. Excluding them from the
// Preferences map keeps them out of the app's settings UI and, because the
// write path then carries them across verbatim, stops a round-trip through
// the preference types from rewriting them (a legacy double re-read as a
// Float, say).
private fun String.isLegacyKey(): Boolean = startsWith("GDA")

// Values stored in NSUserDefaults by third-party SDKs (nested NSDictionary
// from Firebase Crashlytics's settings cache, NSNumber with an objCType
// the compose-preference API does not model, arrays of non-string
// elements, etc.) are skipped by returning null. The read path drops
// them from the exposed Preferences; the write path preserves them so
// the SDK's cache is not lost.
//
// An integer of 0 or 1 is read as a Boolean. The app keeps no Int settings, and builds before
// applyPreferenceEdits saved every Boolean as one of those, so this is what lets a phone carrying
// those values open Settings again; the next change made there writes them back as Booleans.
internal fun Any.toPreferenceValueOrNull(): Any? {
    @Suppress("CAST_NEVER_SUCCEEDS")
    return when (this) {
        is NSNumber ->
            @OptIn(ExperimentalForeignApi::class)
            when (objCType?.toKString()) {
                "c", "C", "B" -> boolValue
                "i", "I", "s", "S", "l", "L", "q", "Q" ->
                    when (longLongValue) {
                        0L -> false
                        1L -> true
                        else -> intValue
                    }
                "f", "d" -> floatValue
                else -> null
            }
        is NSString -> this as String
        is NSArray -> {
            @Suppress("UNCHECKED_CAST")
            val list = this as List<Any?>
            if (list.all { it is NSString }) {
                @Suppress("UNCHECKED_CAST")
                (list as List<NSString>).mapTo(mutableSetOf()) { it as String }
            } else {
                null
            }
        }
        else -> null
    }
}
