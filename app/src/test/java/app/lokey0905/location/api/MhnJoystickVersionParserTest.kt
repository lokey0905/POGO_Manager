package app.lokey0905.location.api

import org.json.JSONException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test

class MhnJoystickVersionParserTest {
    private val mhnUrl = "https://example.com/mhn-joystick.apk"

    private fun metadata(versionField: String = "\"version\":\"5.3.3\","): String =
        """{"mhn":{"joystick":{$versionField"url":"$mhnUrl"}}}"""

    @Test
    fun readsMhnVersionAndUrlWithoutUsingThePogoEntry() {
        val json = """{
            "pogo":{"joystick":{"version":"9.9.9","url":"https://example.com/pogo.apk"}},
            "mhn":{"joystick":{"version":"5.3.3","url":"$mhnUrl"}}
        }"""
        assertEquals(MhnJoystickVersionInfo("5.3.3", mhnUrl), parseMhnJoystickVersionInfo(json))
    }

    @Test
    fun missingVersionStillRetainsTheDownloadUrl() {
        assertEquals(MhnJoystickVersionInfo(null, mhnUrl), parseMhnJoystickVersionInfo(metadata("")))
    }

    @Test
    fun invalidOrNonStringVersionsAreUnknownWithoutBlockingDownloadMetadata() {
        listOf("null", "\"\"", "\"ERROR\"", "\"unknown\"", "533", "{}", "\"5.3\\n3\"").forEach {
            val result = parseMhnJoystickVersionInfo(metadata("\"version\":$it,"))
            assertNull(it, result.appVersion)
            assertEquals(mhnUrl, result.downloadUrl)
        }
    }

    @Test
    fun usesExistingVersionNormalization() {
        assertEquals("5.3.3", parseMhnJoystickVersionInfo(metadata("\"version\":\" 5.3.3 \",")).appVersion)
    }

    @Test
    fun missingMhnEntryNeverFallsBackToPogo() {
        assertThrows(JSONException::class.java) {
            parseMhnJoystickVersionInfo("""{"pogo":{"joystick":{"version":"5.3.3","url":"$mhnUrl"}}}""")
        }
    }

    @Test
    fun missingDownloadUrlStillFailsAsBefore() {
        assertThrows(JSONException::class.java) {
            parseMhnJoystickVersionInfo("""{"mhn":{"joystick":{"version":"5.3.3"}}}""")
        }
    }

    @Test
    fun doesNotChangeTheExistingDownloadUrlPolicy() {
        val legacyUrl = "http://example.com/download?variant=mhn"
        val result = parseMhnJoystickVersionInfo(metadata().replace(mhnUrl, legacyUrl))
        assertEquals(legacyUrl, result.downloadUrl)
    }
}
