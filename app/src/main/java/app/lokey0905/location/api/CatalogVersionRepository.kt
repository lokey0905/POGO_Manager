package app.lokey0905.location.api

import android.content.Context
import app.lokey0905.location.R
import app.lokey0905.location.catalog.CatalogApp
import app.lokey0905.location.update.GitHubReleaseRedirects
import app.lokey0905.location.update.numericReleaseVersion
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import org.json.JSONException
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

private const val USER_AGENT = "POGO-Manager"

/** A verified tag is useful even if the release has renamed its APK or the API is throttled. */
internal suspend fun resolveFitnessRelease(
    releasesUrl: String,
    redirects: GitHubReleaseRedirects,
    readApi: suspend () -> String
): CatalogRelease {
    val tag = redirects.latestTag("$releasesUrl/latest", USER_AGENT)
    currentCoroutineContext().ensureActive()
    if (tag == null) return parseFitnessCatalogRelease(readApi())

    val version = requireNotNull(numericReleaseVersion(tag))
    val apk = redirects.verifiedDebugApk(releasesUrl, tag, USER_AGENT)
    currentCoroutineContext().ensureActive()
    if (apk != null) return CatalogRelease(version, apk)

    return try {
        parseFitnessCatalogRelease(readApi(), expectedTag = tag)
    } catch (error: Exception) {
        if (error !is IOException && error !is JSONException && error !is IllegalArgumentException) throw error
        currentCoroutineContext().ensureActive()
        CatalogRelease(version, "$releasesUrl/tag/$tag")
    }
}

/** Loads one source at a time so each card can update independently in its view lifecycle. */
class CatalogVersionRepository(context: Context) {
    private val appContext = context.applicationContext
    private val fitnessCache by lazy {
        appContext.getSharedPreferences("fitness_release", Context.MODE_PRIVATE)
    }

    /** Only the version is persisted. A failed refresh must never send users to an old APK. */
    internal suspend fun cachedFitnessVersion(): String? = withContext(Dispatchers.IO) {
        (fitnessCache.all["version"] as? String)?.let(::numericReleaseVersion)
    }

    suspend fun load(app: CatalogApp): CatalogRelease = withContext(Dispatchers.IO) {
        currentCoroutineContext().ensureActive()
        val release = try {
            loadOnIo(app)
        } catch (error: Exception) {
            // Legacy blocking APIs may return an empty value after interruption. Never turn that
            // into a failed card check when the owning view has actually been cancelled.
            currentCoroutineContext().ensureActive()
            throw error
        }
        currentCoroutineContext().ensureActive()
        if (app == CatalogApp.FITNESS) {
            fitnessCache.edit().putString("version", release.versionName).apply()
        }
        release
    }

    private suspend fun loadOnIo(app: CatalogApp): CatalogRelease = when (app) {
        CatalogApp.PIKMIN -> {
            val version = ApkPure().getVersionHistory(
                appContext.getString(R.string.catalog_package_pikmin)
            ).firstOrNull()?.versionName
                ?: throw IOException("Pikmin version source returned no versions")
            CatalogRelease(
                requireCatalogVersion(version),
                appContext.getString(R.string.catalog_url_pikmin_download)
            )
        }
        CatalogApp.JOYSTICK -> parseJoystickCatalogRelease(
            readJson(appContext.getString(R.string.url_appInfo))
        )
        CatalogApp.DEFIT -> apkMirrorRelease(
            ApkPure().getDeFitLatestVersion(), R.string.url_defit
        )
        CatalogApp.FITNESS -> resolveFitnessRelease(
            appContext.getString(R.string.catalog_url_fitness_releases), GitHubReleaseRedirects()
        ) {
            // Leave room for both HEAD requests within the card's 30-second timeout.
            readJson(appContext.getString(R.string.catalog_url_fitness_api), 5_000, 7_000)
        }
        CatalogApp.APKMIRROR_INSTALLER -> apkMirrorRelease(
            ApkPure().getAPKMirrorInstallerLatestVersion(), R.string.url_apkMirrorInstaller
        )
        CatalogApp.GOOGLE_FIT, CatalogApp.HEALTH_CONNECT ->
            throw IllegalArgumentException("This app uses its store or system settings, not a remote version")
    }

    private fun apkMirrorRelease(version: String, urlResource: Int): CatalogRelease {
        val normalizedVersion = requireCatalogVersion(version)
        val urlVersion = catalogApkMirrorVersionToken(normalizedVersion)
        return CatalogRelease(normalizedVersion, appContext.getString(urlResource, urlVersion, urlVersion))
    }

    private suspend fun readJson(url: String, connectMs: Int = 10_000, readMs: Int = 15_000): String {
        currentCoroutineContext().ensureActive()
        val connection = URL(url).openConnection() as HttpURLConnection
        try {
            connection.connectTimeout = connectMs
            connection.readTimeout = readMs
            connection.setRequestProperty("Accept", "application/json")
            connection.setRequestProperty("User-Agent", USER_AGENT)
            if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                throw IOException("Catalog source returned HTTP ${connection.responseCode}")
            }
            val payload = ByteArrayOutputStream()
            connection.inputStream.use { input ->
                val buffer = ByteArray(8 * 1024)
                while (true) {
                    currentCoroutineContext().ensureActive()
                    val count = input.read(buffer)
                    if (count < 0) break
                    if (payload.size() + count > MAX_JSON_BYTES) {
                        throw IOException("Catalog response exceeded size limit")
                    }
                    payload.write(buffer, 0, count)
                }
            }
            currentCoroutineContext().ensureActive()
            return payload.toString(Charsets.UTF_8.name())
        } finally {
            connection.disconnect()
        }
    }

    private companion object {
        const val MAX_JSON_BYTES = 1024 * 1024
    }
}
