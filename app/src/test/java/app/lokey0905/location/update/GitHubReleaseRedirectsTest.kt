package app.lokey0905.location.update

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URL
import java.util.concurrent.CancellationException

class GitHubReleaseRedirectsTest {
    private val manager = "https://github.com/lokey0905/POGO_Manager/releases"
    private val fitness = "https://github.com/lokey0905/Fitness-Hooks/releases"
    private val agent = "POGO-Manager/test"

    @Test
    fun onlyNumericStableTagsNormalizeAndTheOriginalTagIsPreserved() {
        for (tag in listOf("2.30", "v2.30", "V2.30")) {
            assertEquals("2.30", numericReleaseVersion(tag))
            val connection = Probe("$manager/tag/$tag")
            val redirects = GitHubReleaseRedirects { url ->
                assertEquals("$manager/latest", url.toString())
                connection
            }
            assertEquals(tag, redirects.latestTag("$manager/latest", agent))
            assertEquals("HEAD", connection.requestMethod)
            assertFalse(connection.instanceFollowRedirects)
            assertEquals(3000, connection.connectTimeout)
            assertEquals(3000, connection.readTimeout)
            assertEquals(agent, connection.getRequestProperty("User-Agent"))
            assertNull(connection.getRequestProperty("Authorization"))
            assertTrue(connection.disconnected)
        }
        listOf("", " v2.30", "2.30 ", "v", "2..30", "2.30-beta", "1".repeat(129)).forEach {
            assertNull(it, numericReleaseVersion(it))
        }
    }

    @Test
    fun acceptsRelativeLocationsOnlyForTheExpectedRepository() {
        for (location in listOf("/lokey0905/Fitness-Hooks/releases/tag/v2.3.0", "tag/v2.3.0")) {
            assertEquals("v2.3.0", GitHubReleaseRedirects { Probe(location) }
                .latestTag("$fitness/latest", agent))
        }
    }

    @Test
    fun malformedOrUnrelatedRedirectsFallBackWithoutFollowingThem() {
        listOf(
            null, "", "not a URI", "https://[", "a".repeat(8193), "$fitness/tag/2.30",
            "$manager/tag/", "$manager/tag/v2.30-rc", "$manager/tag/2.30/other",
            "$manager/tag/2.30?x", "$manager/tag/2.30#fragment", "$manager/tag/2%2E30",
            "../releases/tag/2.30", "//example.org/lokey0905/POGO_Manager/releases/tag/2.30",
            "$manager/tag/2.30".replace("https:", "http:"),
            "$manager/tag/2.30".replace("github.com", "x@github.com"),
            "$manager/tag/2.30".replace("github.com", "github.com:8443")
        ).forEach { target ->
            val connection = Probe(target)
            assertNull(target, GitHubReleaseRedirects { connection }.latestTag("$manager/latest", agent))
            assertTrue(connection.disconnected)
        }
        for (status in listOf(200, 304, 403, 404, 405, 429, 503)) {
            val connection = Probe("$manager/tag/2.30", status)
            assertNull(GitHubReleaseRedirects { connection }.latestTag("$manager/latest", agent))
            assertTrue(connection.disconnected)
        }
    }

    @Test
    fun rejectsUnexpectedInputsBeforeOpeningAConnection() {
        val redirects = GitHubReleaseRedirects { error("Unexpected network request") }
        assertNull(redirects.latestTag("https://example.org/releases/latest", agent))
        assertNull(redirects.latestTag("$manager/latest?url=bad", agent))
        assertNull(redirects.latestTag("$manager/latest", "test\r\nX: x"))
        assertNull(redirects.verifiedDebugApk("https://example.org/releases", "v2", agent))
        assertNull(redirects.verifiedDebugApk(fitness, "../2.30", agent))
    }

    @Test
    fun onlyReturnsThePermanentGitHubAssetUrlAfterACdnRedirect() {
        val url = "$fitness/download/v2.3.0/app-debug.apk"
        val cdn = "https://release-assets.githubusercontent.com/github-production-release-asset/123?sig=test"
        val connection = Probe(cdn)
        val client = GitHubReleaseRedirects {
            assertEquals(url, it.toString())
            connection
        }
        assertEquals(url, client.verifiedDebugApk(fitness, "v2.3.0", agent))
        assertEquals("HEAD", connection.requestMethod)
        assertFalse(connection.instanceFollowRedirects)
        assertTrue(connection.disconnected)
        for (invalid in listOf(
            Probe(null), Probe(cdn, 404), Probe(cdn, 301), Probe("$fitness/tag/v2.3.0"),
            Probe(cdn.replace("https:", "http:")), Probe(cdn.replace(".com/", ".com.evil.test/")),
            Probe("https://release-assets.githubusercontent.com/")
        )) {
            assertNull(GitHubReleaseRedirects { invalid }.verifiedDebugApk(fitness, "v2.3.0", agent))
        }
    }

    @Test
    fun ioFailuresFallBackButCancellationPropagates() {
        val timeout = Probe(null, failure = SocketTimeoutException())
        assertNull(GitHubReleaseRedirects { timeout }.latestTag("$manager/latest", agent))
        assertTrue(timeout.disconnected)
        val cancelled = Probe(null, failure = CancellationException())
        assertThrows(CancellationException::class.java) {
            GitHubReleaseRedirects { cancelled }.latestTag("$fitness/latest", agent)
        }
        assertTrue(cancelled.disconnected)
    }

    private class Probe(
        private val location: String?,
        private val status: Int = 302,
        private val failure: Exception? = null
    ) : HttpURLConnection(URL("https://github.com/")) {
        var disconnected = false

        override fun getResponseCode(): Int {
            failure?.let { throw it }
            return status
        }
        override fun getHeaderField(name: String?) = if (name == "Location") location else null
        override fun getInputStream(): Nothing = error("HEAD should not read the response body")
        override fun getErrorStream(): Nothing = error("HEAD should not read the error body")
        override fun connect() = Unit
        override fun disconnect() { disconnected = true }
        override fun usingProxy() = false
    }
}
