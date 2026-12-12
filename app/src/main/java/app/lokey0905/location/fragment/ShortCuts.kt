package app.lokey0905.location.fragment

import android.app.PendingIntent
import android.appwidget.AppWidgetManager // don't touch this line, it's needed for widget
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.util.TypedValue
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.Toast
import androidx.browser.customtabs.CustomTabsIntent
import androidx.fragment.app.Fragment
import androidx.preference.PreferenceManager
import app.lokey0905.location.R
import app.lokey0905.location.shortcut.createPinnedShortcutIcon
import app.lokey0905.location.shortcut.hasMiuiSecurityCore
import app.lokey0905.location.shortcut.pinnedShortcutIconResource
import app.lokey0905.location.ui.layout.responsiveGridColumnCount
import app.lokey0905.location.ui.text.setShortcutCardTitle
import app.lokey0905.location.widget.LocationAccuracyActivity
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.material.card.MaterialCardView
import com.google.android.material.color.MaterialColors
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import androidx.core.net.toUri
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URISyntaxException
import java.net.URL

class ShortCuts: Fragment() {
    private var mRewardedAd: RewardedAd? = null

    private var downloadData: JSONObject? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val view: View = inflater.inflate(R.layout.fragment_shortcuts, container, false)
        (requireActivity() as app.lokey0905.location.MainActivity).bindSettingsToolbar(view)
        setupResponsiveGrids(view)
        applyBuiltInCardTitles(view)

        fun setButton() {
            view.findViewById<MaterialCardView>(R.id.manual)?.setOnClickListener {
                gotoBrowser(getString(R.string.github_manual))
            }

            view.findViewById<MaterialCardView>(R.id.manual)?.setOnLongClickListener {
                createShortcut(
                    "manual",
                    getString(R.string.manual),
                    url = getString(R.string.github_manual),
                )
                true
            }

            view.findViewById<MaterialCardView>(R.id.coolDownCalculator)?.setOnClickListener {
                gotoBrowser(getString(R.string.url_coolDownCalculator))
            }

            view.findViewById<MaterialCardView>(R.id.coolDownCalculator)?.setOnLongClickListener {
                createShortcut(
                    "coolDownCalculator",
                    getString(R.string.shortcuts_coolDownCalculator),
                    url = getString(R.string.url_coolDownCalculator)
                )
                true
            }

            view.findViewById<MaterialCardView>(R.id.LocationAccuracyActivity)?.setOnClickListener {
                val sharedPreferences =
                    PreferenceManager.getDefaultSharedPreferences(requireContext())
                val location_accuracy_switch =
                    sharedPreferences.getBoolean("location_accuracy_switch", false)
                if (location_accuracy_switch) {
                    // open location settings page
                    val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                    startActivity(intent)

                } else {
                    val activityIntent = Intent()

                    activityIntent.component =
                        ComponentName(
                            getString(R.string.packageName_gms),
                            getString(R.string.packageName_gmsLocationAccuracy)
                        )

                    startActivity(activityIntent)
                }
            }

            view.findViewById<MaterialCardView>(R.id.LocationAccuracyActivity)
                ?.setOnLongClickListener {
                    createWidget()
                    true
                }

            view.findViewById<MaterialCardView>(R.id.pokeInfo)?.setOnClickListener {
                Toast.makeText(
                    context,
                    getString(R.string.shortcuts_pokeInfoMessage),
                    Toast.LENGTH_LONG
                ).show()
                gotoBrowser(getString(R.string.url_pokeInfo))
            }

            view.findViewById<MaterialCardView>(R.id.pokeInfo)?.setOnLongClickListener {
                Toast.makeText(
                    context,
                    getString(R.string.shortcuts_pokeInfoMessage),
                    Toast.LENGTH_LONG
                ).show()
                createShortcut(
                    "pokeInfo",
                    getString(R.string.shortcuts_pokeInfo),
                    url = getString(R.string.url_pokeInfo)
                )
                true
            }

            view.findViewById<MaterialCardView>(R.id.pokeList_web)?.setOnClickListener {
                gotoBrowser(getString(R.string.url_pokeListWeb))
            }

            view.findViewById<MaterialCardView>(R.id.pokeList_web)?.setOnLongClickListener {
                createShortcut(
                    "pokeList_web",
                    getString(R.string.shortcuts_pokeListWeb),
                    url = getString(R.string.url_pokeListWeb)
                )
                true
            }

            view.findViewById<MaterialCardView>(R.id.PGTools_raids)?.setOnClickListener {
                gotoBrowser(getString(R.string.url_PGToolsRaids))
            }

            view.findViewById<MaterialCardView>(R.id.PGTools_raids)?.setOnLongClickListener {
                createShortcut(
                    "PGTools_raids",
                    getString(R.string.shortcuts_PGToolsRaids),
                    url = getString(R.string.url_PGToolsRaids)
                )
                true
            }

            view.findViewById<MaterialCardView>(R.id.action_nearbySharing)?.setOnClickListener {
                val activityIntent = Intent()
                if (appInstalledOrNot("com.samsung.android.app.sharelive")) {
                    activityIntent.component = ComponentName(
                        "com.samsung.android.app.sharelive",
                        "com.samsung.android.app.sharelive.presentation.main.MainActivity"
                    )
                } else {
                    activityIntent.component = ComponentName(
                        "com.google.android.gms",
                        "com.google.android.gms.nearby.sharing.main.MainActivity"
                    )
                }

                startActivity(activityIntent)
            }

            view.findViewById<MaterialCardView>(R.id.action_nearbySharing)?.setOnLongClickListener {
                createShortcut(
                    "action_nearbySharing",
                    getString(R.string.nearbySharing),
                    intent = Intent(Intent.ACTION_MAIN).setComponent(
                        if (appInstalledOrNot("com.samsung.android.app.sharelive")) {
                            ComponentName(
                                "com.samsung.android.app.sharelive",
                                "com.samsung.android.app.sharelive.presentation.main.MainActivity"
                            )
                        } else {
                            ComponentName(
                                "com.google.android.gms",
                                "com.google.android.gms.nearby.sharing.main.MainActivity"
                            )
                        }
                    )
                )

                true
            }

            view.findViewById<MaterialCardView>(R.id.MiuiXSpace)?.setOnClickListener {
                if (hasMiuiSecurityCore(requireContext())) {
                    val activityIntent = Intent()
                    activityIntent.component =
                        ComponentName(
                            "com.miui.securitycore",
                            "com.miui.xspace.ui.activity.XSpaceSettingActivity"
                        )
                    startActivity(activityIntent)
                } else {
                    Snackbar.make(
                        view,
                        "${resources.getString(R.string.unsupportedDevices)}(${resources.getString(R.string.isNotMIUI)})",
                        Snackbar.LENGTH_LONG
                    )
                        .setAction("Action", null).show()
                }
            }

            view.findViewById<MaterialCardView>(R.id.MiuiXSpace)?.setOnLongClickListener {
                if (hasMiuiSecurityCore(requireContext())) {
                    createShortcut(
                        "MiuiXSpace",
                        getString(R.string.shortcuts_MiuiXSpace),
                        intent = Intent(Intent.ACTION_MAIN).setComponent(
                            ComponentName(
                                "com.miui.securitycore",
                                "com.miui.xspace.ui.activity.XSpaceSettingActivity"
                            )
                        )
                    )
                } else {
                    Snackbar.make(
                        view,
                        "${resources.getString(R.string.unsupportedDevices)}(${resources.getString(R.string.isNotMIUI)})",
                        Snackbar.LENGTH_LONG
                    )
                        .setAction("Action", null).show()
                }

                true
            }

            view.findViewById<MaterialCardView>(R.id.location_settings)?.setOnClickListener {
                val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                startActivity(intent)
            }

            view.findViewById<MaterialCardView>(R.id.location_settings)?.setOnLongClickListener {
                createShortcut(
                    "location_settings",
                    getString(R.string.shortcuts_locationSettings),
                    intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                )
                true
            }

            view.findViewById<MaterialCardView>(R.id.developerMode)?.setOnClickListener {
                //check if developer mode is enabled
                if (Settings.Global.getInt(
                        context?.contentResolver,
                        Settings.Global.DEVELOPMENT_SETTINGS_ENABLED,
                        0
                    ) != 0
                ) {
                    val intent =
                        Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS)
                    startActivity(intent)
                } else {
                    Snackbar.make(
                        view,
                        resources.getString(R.string.developerModeIsOff),
                        Snackbar.LENGTH_LONG
                    ).show()
                }
            }

            view.findViewById<MaterialCardView>(R.id.developerMode)?.setOnLongClickListener {
                if (Settings.Global.getInt(
                        context?.contentResolver,
                        Settings.Global.DEVELOPMENT_SETTINGS_ENABLED,
                        0
                    ) != 0
                ) {
                    createShortcut(
                        "developerMode",
                        getString(R.string.shortcuts_developerMode),
                        intent = Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS)
                    )
                } else {
                    Snackbar.make(
                        view,
                        resources.getString(R.string.developerModeIsOff),
                        Snackbar.LENGTH_LONG
                    ).show()
                }
                true
            }

            view.findViewById<MaterialCardView>(R.id.accountSettings)?.setOnClickListener {
                val intent = Intent(Settings.ACTION_SYNC_SETTINGS)
                startActivity(intent)
            }

            view.findViewById<MaterialCardView>(R.id.accountSettings)?.setOnLongClickListener {
                createShortcut(
                    "accountSettings",
                    getString(R.string.shortcuts_accountSettings),
                    intent = Intent(Settings.ACTION_SYNC_SETTINGS)
                )
                true
            }
        }

        fun setDownloadButton() {
            view.findViewById<MaterialCardView>(R.id.download_gpx1)?.setOnClickListener {
                downloadAPPWithCheck(resources.getString(R.string.url_gpx1))
            }

            view.findViewById<MaterialCardView>(R.id.pgtoolsFile)?.setOnClickListener {
                downloadAPPWithCheck(getString(R.string.url_PGToolsFile))
            }
        }

        setButton()
        setDownloadButton()
        // Inflate the layout for this fragment
        return view
    }

    // 新增資料類別
    data class DownloadItem(
        val key: String,
        val title: String,
        val url: String,
        val isIntent: Boolean
    )

    private var needsFilesRefresh = true
    private var filesRefreshJob: Job? = null

    /** Built-in tiles use the same whole-word line breaking as downloaded tiles. */
    private fun applyBuiltInCardTitles(view: View) {
        val phrases = resources.getStringArray(R.array.shortcut_title_keep_together_phrases).toList()
        listOf(R.id.gridLayout1, R.id.gridLayout2).forEach { gridId ->
            val grid = view.findViewById<GridLayout>(gridId) ?: return@forEach
            for (index in 0 until grid.childCount) {
                val card = grid.getChildAt(index) as? ViewGroup ?: continue
                card.firstTextView()?.let { it.setShortcutCardTitle(it.text.toString(), phrases) }
            }
        }
    }

    private fun ViewGroup.firstTextView(): android.widget.TextView? {
        for (index in 0 until childCount) {
            when (val child = getChildAt(index)) {
                is android.widget.TextView -> return child
                is ViewGroup -> child.firstTextView()?.let { return it }
            }
        }
        return null
    }

    private fun themeResourceId(attr: Int): Int =
        TypedValue().also { requireContext().theme.resolveAttribute(attr, it, true) }.resourceId

    private fun setupResponsiveGrids(view: View) {
        listOf(R.id.gridLayout1, R.id.gridLayout2, R.id.gridLayout3).forEach { gridId ->
            val grid = view.findViewById<GridLayout>(gridId)
            var appliedColumns = 0
            var appliedChildCount = -1

            fun updateColumns() {
                val contentWidth = grid.width - grid.paddingLeft - grid.paddingRight
                if (contentWidth <= 0) return
                val density = resources.displayMetrics.density
                val columns = responsiveGridColumnCount(
                    availableWidthDp = contentWidth / density,
                    minimumCardWidthDp = resources.getDimension(R.dimen.shortcut_card_min_width) / density,
                    cardHorizontalMarginDp = resources.getDimension(R.dimen.shortcut_card_horizontal_margin) / density,
                    fontScale = resources.configuration.fontScale,
                    maxColumns = 4
                )
                if (columns == appliedColumns && grid.childCount == appliedChildCount) return

                // Reset both axes before shrinking the grid. Existing views and all
                // click/long-click listeners remain attached to the same cards.
                for (index in 0 until grid.childCount) {
                    val child = grid.getChildAt(index)
                    child.layoutParams = (child.layoutParams as GridLayout.LayoutParams).apply {
                        rowSpec = GridLayout.spec(GridLayout.UNDEFINED)
                        columnSpec = GridLayout.spec(GridLayout.UNDEFINED)
                    }
                }
                grid.columnCount = columns
                for (index in 0 until grid.childCount) {
                    val child = grid.getChildAt(index)
                    child.layoutParams = (child.layoutParams as GridLayout.LayoutParams).apply {
                        width = 0
                        height = ViewGroup.LayoutParams.WRAP_CONTENT
                        rowSpec = GridLayout.spec(index / columns, GridLayout.TOP)
                        columnSpec = GridLayout.spec(index % columns, GridLayout.FILL, 1f)
                    }
                }
                appliedColumns = columns
                appliedChildCount = grid.childCount
            }

            grid.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ -> updateColumns() }
        }
    }

    override fun onResume() {
        super.onResume()
        if (isHidden || !needsFilesRefresh || filesRefreshJob?.isActive == true) return
        needsFilesRefresh = false
        val gridLayout3 = requireView().findViewById<GridLayout>(R.id.gridLayout3)
        filesRefreshJob = extractFilsUrlFromJson(getString(R.string.url_files)) { items ->
            gridLayout3?.removeAllViews()
            val cardMargin = resources.getDimensionPixelSize(R.dimen.shortcut_card_margin)
            val cardHorizontalMargin = resources.getDimensionPixelSize(R.dimen.shortcut_card_horizontal_margin)
            val cardPadding = resources.getDimensionPixelSize(R.dimen.shortcut_card_content_padding)
            val keepTogetherPhrases = resources.getStringArray(R.array.shortcut_title_keep_together_phrases).toList()
            items.forEachIndexed { index, item ->
                val card = MaterialCardView(requireContext()).apply {
                    layoutParams = GridLayout.LayoutParams().apply {
                        width = 0
                        height = ViewGroup.LayoutParams.WRAP_CONTENT
                        val columns = gridLayout3.columnCount
                        rowSpec = GridLayout.spec(index / columns, GridLayout.TOP)
                        columnSpec = GridLayout.spec(index % columns, GridLayout.FILL, 1f)
                        setMargins(cardHorizontalMargin, cardMargin, cardHorizontalMargin, cardMargin)
                    }
                    minimumHeight = resources.getDimensionPixelSize(R.dimen.shortcut_card_min_height)
                    isClickable = true
                    isFocusable = true
                    setContentPadding(cardPadding, cardPadding, cardPadding, cardPadding)
                    setOnClickListener {
                        handleDownloadItemClick(item)
                    }
                }

                val textView = android.widget.TextView(requireContext()).apply {
                    gravity = Gravity.CENTER
                    // Same Material type style and color as the built-in tiles in the layout.
                    setTextAppearance(themeResourceId(com.google.android.material.R.attr.textAppearanceBodyMedium))
                    setTextColor(MaterialColors.getColor(this, android.R.attr.textColorPrimary))
                    setShortcutCardTitle(item.title, keepTogetherPhrases)
                    layoutParams = FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        Gravity.CENTER
                    )
                }

                card.addView(textView)
                gridLayout3?.addView(card)
            }
        }
    }

    override fun onStop() {
        needsFilesRefresh = true
        super.onStop()
    }

    override fun onDestroyView() {
        filesRefreshJob?.cancel()
        filesRefreshJob = null
        needsFilesRefresh = true
        super.onDestroyView()
    }

    private fun handleDownloadItemClick(item: DownloadItem) {
        val target = item.url.trim()
        if (target.isEmpty()) {
            showAlertDialog(
                resources.getString(R.string.dialogAdNotReadyTitle),
                resources.getString(R.string.dialogAdNotReadyMessage)
            )
            return
        }

        if (!item.isIntent) {
            downloadAPPWithCheck(target)
            return
        }

        if (!tryLaunchIntentItem(target)) {
            if (target.startsWith("http://", ignoreCase = true) ||
                target.startsWith("https://", ignoreCase = true)
            ) {
                downloadAPPWithCheck(target)
            } else {
                Toast.makeText(context, getString(R.string.status_startFailed), Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun tryLaunchIntentItem(rawValue: String): Boolean {
        val intent = parseIntentItem(rawValue) ?: return false

        return try {
            val packageManager = requireContext().packageManager
            val resolvedActivity = intent.resolveActivity(packageManager)
            if (resolvedActivity != null) {
                startActivity(intent)
                true
            } else {
                val browserFallbackUrl = intent.getStringExtra("browser_fallback_url")
                if (!browserFallbackUrl.isNullOrBlank()) {
                    downloadAPPWithCheck(browserFallbackUrl)
                    true
                } else {
                    false
                }
            }
        } catch (e: ActivityNotFoundException) {
            Log.w("ShortCuts", "Activity not found for intent item: $rawValue", e)
            false
        } catch (e: Exception) {
            Log.w("ShortCuts", "Failed to launch intent item: $rawValue", e)
            false
        }
    }

    private fun parseIntentItem(rawValue: String): Intent? {
        val value = rawValue.trim()
        if (value.isEmpty()) return null

        return try {
            when {
                value.startsWith("intent:", ignoreCase = true) -> {
                    try {
                        Intent.parseUri(value, Intent.URI_INTENT_SCHEME)
                    } catch (e: URISyntaxException) {
                        // Some remote JSON uses legacy "intent:#Intent;...;end" format.
                        parseLegacyHashIntentFormat(value)
                    }
                }

                value.startsWith("http://", ignoreCase = true) ||
                    value.startsWith("https://", ignoreCase = true) ->
                    Intent(Intent.ACTION_VIEW, value.toUri())

                value.contains("/") && !value.contains("://") -> {
                    val parts = value.split("/", limit = 2)
                    if (parts.size != 2 || parts[0].isBlank() || parts[1].isBlank()) {
                        null
                    } else {
                        val packageName = parts[0]
                        val className = if (parts[1].startsWith(".")) {
                            packageName + parts[1]
                        } else {
                            parts[1]
                        }
                        Intent(Intent.ACTION_MAIN).setComponent(ComponentName(packageName, className))
                    }
                }

                else -> Intent.parseUri(value, 0)
            }
        } catch (e: Exception) {
            Log.w("ShortCuts", "Invalid intent item: $rawValue", e)
            null
        }
    }

    private fun parseLegacyHashIntentFormat(value: String): Intent? {
        val normalized = value.trim()
        if (!normalized.startsWith("intent:#Intent;", ignoreCase = true)) return null
        if (!normalized.endsWith(";end", ignoreCase = true)) return null

        val body = normalized.substringAfter("#Intent;", "").removeSuffix(";end")
        if (body.isBlank()) return Intent()

        val intent = Intent()
        body.split(';').forEach { token ->
            if (token.isBlank()) return@forEach

            when {
                token.startsWith("action=") -> {
                    intent.action = token.substringAfter("action=", "")
                }

                token.startsWith("data=") -> {
                    val dataValue = token.substringAfter("data=", "")
                    if (dataValue.isNotBlank()) {
                        intent.data = dataValue.toUri()
                    }
                }

                token.startsWith("package=") -> {
                    val packageName = token.substringAfter("package=", "")
                    if (packageName.isNotBlank()) {
                        intent.setPackage(packageName)
                    }
                }

                token.startsWith("component=") -> {
                    val componentValue = token.substringAfter("component=", "")
                    val parts = componentValue.split('/', limit = 2)
                    if (parts.size == 2 && parts[0].isNotBlank() && parts[1].isNotBlank()) {
                        val packageName = parts[0]
                        val className = if (parts[1].startsWith(".")) {
                            packageName + parts[1]
                        } else {
                            parts[1]
                        }
                        intent.component = ComponentName(packageName, className)
                    }
                }

                token.startsWith("S.") && token.contains("=") -> {
                    val key = token.substringAfter("S.").substringBefore("=")
                    val extraValue = token.substringAfter("=", "")
                    if (key.isNotBlank()) {
                        intent.putExtra(key, extraValue)
                    }
                }
            }
        }

        return intent
    }


    private fun extractFilsUrlFromJson(url: String, onItemsReady: (List<DownloadItem>) -> Unit): Job {
        return viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            val items = mutableListOf<DownloadItem>()
            try {
                val urlObject = URL(url)
                val connection: HttpURLConnection = urlObject.openConnection() as HttpURLConnection
                connection.requestMethod = "GET"
                val inputStream = connection.inputStream
                val bufferedReader = BufferedReader(InputStreamReader(inputStream))
                val response = StringBuilder()
                var line: String? = bufferedReader.readLine()
                while (line != null) {
                    response.append(line)
                    line = bufferedReader.readLine()
                }
                bufferedReader.close()
                connection.disconnect()
                val jsonObject = JSONObject(response.toString())
                Log.d("JSON", jsonObject.toString())
                jsonObject.keys().forEach { key ->
                    val obj = jsonObject.getJSONObject(key)
                    items.add(
                        DownloadItem(
                            key,
                            obj.optString("title", key),
                            obj.optString("url", ""),
                            obj.optBoolean("isIntent", false)
                        )
                    )
                }
                // 切換到主線程調用回調函數
                launch(Dispatchers.Main) {
                    onItemsReady(items)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                e.printStackTrace()
                // 即使出錯也要調用回調，防止UI阻塞
                launch(Dispatchers.Main) {
                    needsFilesRefresh = true
                    onItemsReady(emptyList())
                }
            }
        }
    }

    private fun createWidget() {
        val appWidgetManager = requireContext().getSystemService(Context.APPWIDGET_SERVICE) as AppWidgetManager
        val myProvider = ComponentName(requireContext(), LocationAccuracyActivity::class.java)
        if (appWidgetManager.isRequestPinAppWidgetSupported) {
            val pinnedWidgetCallbackIntent = Intent()

            val successCallback = PendingIntent.getBroadcast(
                context,
                0,
                pinnedWidgetCallbackIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            appWidgetManager.requestPinAppWidget(myProvider, null, successCallback)

            if (Build.MANUFACTURER == "Xiaomi") {
                Toast.makeText(context, R.string.shortcut_created, Toast.LENGTH_SHORT).show()
            }
        } else Toast.makeText(
            context,
            getString(R.string.shortcut_pin_unsupported),
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun createShortcut(
        id: String,
        label: String,
        intent: Intent? = null,
        url: String? = null
    ) {
        val icon = pinnedShortcutIconResource(id) ?: return
        val shortcutManager = context?.getSystemService(ShortcutManager::class.java)
        if (shortcutManager != null) {
            if (shortcutManager.isRequestPinShortcutSupported) {
                // Determine which intent to use
                val shortcutIntent = when {
                    intent != null -> intent
                    url != null -> Intent(Intent.ACTION_VIEW, url.toUri())
                    else -> return // No intent provided
                }

                // Create the shortcut with the appropriate intent
                val shortcut = ShortcutInfo.Builder(context, id)
                    .setShortLabel(label)
                    .setIcon(createPinnedShortcutIcon(requireContext(), icon, shortcutManager))
                    .setIntent(shortcutIntent)
                    .build()

                shortcutManager.requestPinShortcut(shortcut, null)

                if (Build.MANUFACTURER == "Xiaomi") {
                    Toast.makeText(context, R.string.shortcut_created, Toast.LENGTH_SHORT).show()
                }
            } else Toast.makeText(
                context,
                getString(R.string.shortcut_pin_unsupported),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun appInstalledOrNot(packageName: String): Boolean {
        val pm = activity?.packageManager
        try {
            pm?.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES)
            return true
        } catch (_: PackageManager.NameNotFoundException) {
        }
        return false
    }

    private fun showAlertDialog(title: String, message: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(title)
            .setMessage(message)
            .setNeutralButton(R.string.ok) { _, _ -> }
            .show()
    }

    private fun gotoBrowser(url: String) {
        context?.let {
            val sharedPreferences = PreferenceManager.getDefaultSharedPreferences(requireContext())
            val customTabsOff = sharedPreferences.getBoolean("customTabsOff", false)

            if (customTabsOff)
                startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
            else
                CustomTabsIntent.Builder().build()
                    .launchUrl(it, url.toUri())
        }
    }

    private fun downloadAPPWithCheck(url: String) {
        if (url == "") {
            showAlertDialog(
                resources.getString(R.string.dialogAdNotReadyTitle),
                resources.getString(R.string.dialogAdNotReadyMessage)
            )
            return
        }

        val factory = LayoutInflater.from(requireContext())
        val imageView: View = factory.inflate(R.layout.dialog_imageview, null)
        var setview = false

        if (url.contains("mediafire")) {
            imageView.findViewById<ImageView>(R.id.dialog_imageview)
                .setImageResource(R.drawable.download_mediafire)
            setview = true
        } else if (url.contains("apkmirror")) {
            imageView.findViewById<ImageView>(R.id.dialog_imageview)
                .setImageResource(R.drawable.download_apk_e)
            setview = true
        }

        MaterialAlertDialogBuilder(requireContext())
            .setView(if (setview) imageView else null)
            .setTitle(resources.getString(R.string.dialogDownloadTitle))
            .setMessage(resources.getString(R.string.dialogDownloadMessage))
            .apply {
                setNeutralButton(R.string.cancel) { _, _ ->
                    Toast.makeText(context, getString(R.string.cancelOperation), Toast.LENGTH_SHORT)
                        .show()
                }
                setPositiveButton(R.string.ok) { _, _ ->
                    if (url.endsWith(".apk"))
                        startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
                    else
                        gotoBrowser(url)
                }
                setNegativeButton(R.string.downloadProblem) { _, _ ->
                    startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
                }
            }
            .show()
    }
}
