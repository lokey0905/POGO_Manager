package app.lokey0905.location.update

import java.io.IOException
import java.net.HttpURLConnection
import java.net.URI
import java.net.URL

private val releaseTag = Regex("[vV]?([0-9]+(?:\\.[0-9]+)*)")

internal fun numericReleaseVersion(tag: String): String? =
    if (tag.length > 128) null else releaseTag.matchEntire(tag)?.groupValues?.get(1)

/** Probe GitHub's public release URLs without following redirects or reading a response body. */
internal class GitHubReleaseRedirects(
    private val openConnection: (URL) -> HttpURLConnection = { it.openConnection() as HttpURLConnection }
) {
    fun latestTag(latestUrl: String, userAgent: String): String? {
        if (latestUrl != "$MANAGER/latest" && latestUrl != "$FITNESS/latest") return null
        val target = redirect(latestUrl, userAgent) ?: return null
        if (!target.isHttpsHost("github.com") || target.rawQuery != null) return null
        val prefix = URI.create(latestUrl).rawPath.removeSuffix("latest") + "tag/"
        if (!target.rawPath.startsWith(prefix)) return null
        return target.rawPath.removePrefix(prefix).takeIf { numericReleaseVersion(it) != null }
    }

    fun verifiedDebugApk(releasesUrl: String, tag: String, userAgent: String): String? {
        if (releasesUrl != FITNESS || numericReleaseVersion(tag) == null) return null
        val url = "$releasesUrl/download/$tag/app-debug.apk"
        val target = redirect(url, userAgent, asset = true) ?: return null
        // A signed CDN redirect expires. Only hand the permanent GitHub link to the browser.
        return url.takeIf {
            target.isHttpsHost("release-assets.githubusercontent.com") && target.rawPath.length > 1
        }
    }

    private fun URI.isHttpsHost(expected: String) =
        scheme.equals("https", ignoreCase = true) && host.equals(expected, ignoreCase = true) &&
            rawUserInfo == null && port in setOf(-1, 443) && rawFragment == null

    private fun redirect(url: String, userAgent: String, asset: Boolean = false): URI? {
        if (userAgent.isBlank() || '\r' in userAgent || '\n' in userAgent) return null
        var connection: HttpURLConnection? = null
        try {
            connection = openConnection(URL(url))
            connection.instanceFollowRedirects = false
            connection.requestMethod = "HEAD"
            connection.connectTimeout = 3_000
            connection.readTimeout = 3_000
            connection.setRequestProperty("User-Agent", userAgent)
            val status = connection.responseCode
            if (status != 302 && (asset || status !in setOf(301, 303, 307, 308))) return null
            val location = connection.getHeaderField("Location") ?: return null
            if (location.length !in 1..8192) return null
            val target = URI.create(location)
            if (target.rawPath?.split('/')?.any { it == "." || it == ".." } == true) return null
            return URI.create(url).resolve(target)
        } catch (_: IOException) {
            return null
        } catch (_: IllegalArgumentException) {
            return null // Malformed Location.
        } finally {
            connection?.disconnect()
        }
    }

    private companion object {
        const val MANAGER = "https://github.com/lokey0905/POGO_Manager/releases"
        const val FITNESS = "https://github.com/lokey0905/Fitness-Hooks/releases"
    }
}
