package app.lokey0905.location.api

import app.lokey0905.location.catalog.CatalogApp
import app.lokey0905.location.catalog.CatalogCardsController
import app.lokey0905.location.update.GitHubReleaseRedirects
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

class FitnessReleaseLookupTest {
    private val releases = "https://github.com/lokey0905/Fitness-Hooks/releases"
    private val latest = "$releases/tag/v2.3.0"
    private val apk = "$releases/download/v2.3.0/app-debug.apk"
    private val renamed = "$releases/download/v2.3.0/fitness.apk"
    private val api = """{"tag_name":"v2.3.0","draft":false,"prerelease":false,
        "assets":[{"name":"fitness.apk","browser_download_url":"$renamed"}]}"""

    private fun lookup(tagPage: String?, asset: Boolean, readApi: () -> String) = runBlocking {
        val redirects = GitHubReleaseRedirects { url ->
            val destination = when (url.toString()) {
                "$releases/latest" -> tagPage
                apk -> if (asset) "https://release-assets.githubusercontent.com/asset" else null
                else -> error("Unexpected probe: $url")
            }
            object : HttpURLConnection(url) {
                override fun getResponseCode() = if (destination == null) 404 else 302
                override fun getHeaderField(name: String?) = if (name == "Location") destination else null
                override fun connect() = Unit
                override fun disconnect() = Unit
                override fun usingProxy() = false
            }
        }
        resolveFitnessRelease(releases, redirects) { readApi() }
    }

    @Test
    fun validRedirectAndVerifiedAssetSkipApi() {
        assertEquals(CatalogRelease("2.3.0", apk), lookup(latest, true) { error("Unexpected API call") })
    }

    @Test
    fun absentRedirectAndRenamedApkBothUseApi() {
        val expected = CatalogRelease("2.3.0", renamed)
        assertEquals(expected, lookup(null, false) { api })
        assertEquals(expected, lookup(latest, false) { api })
    }

    @Test
    fun tagSurvivesUnavailableOrMismatchedMetadataWithoutGuessingDownloadUrl() {
        val expected = CatalogRelease("2.3.0", latest)
        assertEquals(expected, lookup(latest, false) { throw IOException("HTTP 403") })
        assertEquals(expected, lookup(latest, false) { "not json" })
        assertEquals(expected, lookup(latest, false) { api.replace("v2.3.0", "v2.2.0") })
        assertEquals(expected, lookup(latest, false) { api.replace("v2.3.0", "2.3.0") })
    }

    @Test
    fun noTagAndNoApiPropagatesFailureAndCancellationNeverBecomesSuccess() {
        assertThrows(IOException::class.java) { lookup(null, false) { throw IOException("HTTP 429") } }
        assertThrows(CancellationException::class.java) { lookup(latest, false) { throw CancellationException() } }
    }

    @Test
    fun failedRefreshKeepsOnlyDisplayVersionAcrossRecreationAndRecovers() {
        val source = CatalogCardsController.SourceState()
        source.finish(CatalogApp.FITNESS, null, "2.2.0")
        assertTrue(source.failed)
        assertEquals("2.2.0", source.staleVersion)
        assertNull(source.release)
        val release = CatalogRelease("2.3.0", apk)
        source.finish(CatalogApp.FITNESS, release, null)
        assertFalse(source.failed)
        assertNull(source.staleVersion)
        assertEquals(release, source.release)
        repeat(2) {
            source.finish(CatalogApp.FITNESS, null, null)
            assertTrue(source.failed)
            assertEquals("2.3.0", source.staleVersion)
            assertNull(source.release)
        }
    }

    @Test
    fun otherCatalogCardsKeepTheirExistingFallback() {
        val source = CatalogCardsController.SourceState()
        val release = CatalogRelease("1.2.3", "https://example.org/app.apk")
        source.finish(CatalogApp.JOYSTICK, release, null)
        source.finish(CatalogApp.JOYSTICK, null, null)
        assertTrue(source.failed)
        assertEquals(release, source.release)
        assertNull(source.staleVersion)
    }
}
