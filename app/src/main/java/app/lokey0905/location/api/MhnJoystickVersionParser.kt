package app.lokey0905.location.api

import org.json.JSONObject

data class MhnJoystickVersionInfo(val appVersion: String?, val downloadUrl: String)

/** Read MHN's own metadata; an unavailable display version must not discard its download URL. */
fun parseMhnJoystickVersionInfo(jsonString: String): MhnJoystickVersionInfo {
    val joystick = JSONObject(jsonString).getJSONObject("mhn").getJSONObject("joystick")
    // Keep the existing MHN URL contract unchanged, including when version is absent.
    val downloadUrl = joystick.getString("url")
    val appVersion = (joystick.opt("version") as? String)?.let { version ->
        runCatching { requireCatalogVersion(version) }.getOrNull()
    }
    return MhnJoystickVersionInfo(appVersion, downloadUrl)
}
