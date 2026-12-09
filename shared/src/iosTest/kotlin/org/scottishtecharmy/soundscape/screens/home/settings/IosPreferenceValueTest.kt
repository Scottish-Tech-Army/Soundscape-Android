package org.scottishtecharmy.soundscape.screens.home.settings

import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDictionary
import platform.Foundation.NSNumber
import platform.Foundation.NSPropertyListBinaryFormat_v1_0
import platform.Foundation.NSPropertyListImmutable
import platform.Foundation.NSPropertyListSerialization
import platform.Foundation.NSPropertyListXMLFormat_v1_0
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.NSUserDefaults
import platform.Foundation.create
import platform.Foundation.dictionaryWithObject
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Settings as the Settings screen writes them to NSUserDefaults, and as they come back from the
 * property list NSUserDefaults saves them in - which is what the screen reads after a relaunch.
 */
@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
@Suppress("CAST_NEVER_SUCCEEDS")
class IosPreferenceValueTest {

    private val suite = "org.scottishtecharmy.soundscape.IosPreferenceValueTest"
    private val defaults = NSUserDefaults(suiteName = suite)

    @AfterTest
    fun tearDown() {
        defaults.removePersistentDomainForName(suite)
    }

    /** The suite's settings as the property list XML they would be saved to disk as. */
    private fun savedXml(): String {
        val data = NSPropertyListSerialization.dataWithPropertyList(
            defaults.persistentDomainForName(suite)!!, NSPropertyListXMLFormat_v1_0, 0u, null
        )!!
        return NSString.create(data, NSUTF8StringEncoding) as String
    }

    /** [value] saved to a binary property list and read back, as a relaunch would. */
    private fun throughPropertyList(value: Any): Any {
        val dictionary = NSDictionary.dictionaryWithObject(value, forKey = "key" as NSString)
        val data = NSPropertyListSerialization.dataWithPropertyList(
            dictionary, NSPropertyListBinaryFormat_v1_0, 0u, null
        )!!
        val read = NSPropertyListSerialization.propertyListWithData(
            data, NSPropertyListImmutable, null, null
        ) as Map<*, *>
        return read["key"]!!
    }

    @Test
    fun aBooleanIsSavedAsAPropertyListBoolean() {
        defaults.applyPreferenceEdits(
            PreferenceEdits(removed = emptySet(), changed = mapOf("On" to true, "Off" to false))
        )
        val xml = savedXml()
        assertTrue("<key>On</key>\n\t<true/>" in xml, xml)
        assertTrue("<key>Off</key>\n\t<false/>" in xml, xml)
    }

    @Test
    fun eachTypeReadsBackAsItWasWritten() {
        val written = mapOf(
            "Bool" to true,
            "Float" to 1.5f,
            "String" to "Everything",
            "Set" to setOf("a", "b"),
        )
        defaults.applyPreferenceEdits(PreferenceEdits(removed = emptySet(), changed = written))
        val read = written.keys.associateWith {
            throughPropertyList(defaults.objectForKey(it)!!).toPreferenceValueOrNull()
        }
        assertEquals(written, read)
    }

    @Test
    fun onlyTheEditedKeysAreTouched() {
        defaults.setDouble(818501256.749892, forKey = "Foreign")
        defaults.setBool(true, forKey = "Gone")
        defaults.applyPreferenceEdits(
            PreferenceEdits(removed = setOf("Gone"), changed = mapOf("Mine" to "x"))
        )
        assertEquals(818501256.749892, defaults.doubleForKey("Foreign"))
        assertNull(defaults.objectForKey("Gone"))
        assertEquals("x", defaults.stringForKey("Mine"))
    }

    /** What builds before the fix saved for true and false, read by a build with it. */
    @Test
    fun aBooleanSavedAsAnIntegerIsReadAsABoolean() {
        assertEquals(true, throughPropertyList(NSNumber(int = 1)).toPreferenceValueOrNull())
        assertEquals(false, throughPropertyList(NSNumber(int = 0)).toPreferenceValueOrNull())
        assertEquals(42, throughPropertyList(NSNumber(int = 42)).toPreferenceValueOrNull())
    }
}
