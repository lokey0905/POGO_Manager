package app.lokey0905.location.ui

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

class UiCopyResourcesTest {
    private fun strings(fileName: String): Map<String, String> {
        val path = "src/main/res/values/$fileName"
        val file = listOf(File(path), File("app", path)).first { it.isFile }
        val nodes = DocumentBuilderFactory.newInstance().newDocumentBuilder()
            .parse(file).getElementsByTagName("string")
        return (0 until nodes.length).associate { index ->
            val element = nodes.item(index) as Element
            element.getAttribute("name") to element.textContent
        }
    }

    @Test
    fun homeSubtitleDoesNotRepeatTheAppNameInEitherOrientation() {
        val main = strings("strings.xml")
        assertEquals("Made by 老K刷機工場", main.getValue("home_subtitle"))
        assertEquals("PoGo管理器【老K刷機工場】", main.getValue("app_name"))
        assertEquals("PoGo管理器", main.getValue("app_name_short"))
        listOf("layout", "layout-land").forEach { directory ->
            val path = "src/main/res/$directory/fragment_home.xml"
            val file = listOf(File(path), File("app", path)).first { it.isFile }
            val parser = DocumentBuilderFactory.newInstance().apply {
                isNamespaceAware = true
                setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
            }.newDocumentBuilder()
            val toolbars = parser.parse(file).getElementsByTagName(
                "com.google.android.material.appbar.SubtitleCollapsingToolbarLayout"
            )
            assertEquals(directory, 1, toolbars.length)
            val toolbar = toolbars.item(0) as Element
            val appNamespace = "http://schemas.android.com/apk/res-auto"
            assertEquals(directory, "@string/home_subtitle", toolbar.getAttributeNS(appNamespace, "subtitle"))
            assertEquals(directory, "@string/app_name_short", toolbar.getAttributeNS(appNamespace, "title"))
        }
    }

    @Test
    fun gamePageTitlesUseTheSameAppListStyle() {
        val main = strings("strings.xml")
        val catalog = strings("catalog_strings.xml")
        assertEquals("寶可夢 APP 列表", main.getValue("pokemonAppList"))
        assertEquals("魔物獵人 APP 列表", main.getValue("mh_nowAppList"))
        assertEquals("皮克敏 APP 列表", catalog.getValue("catalog_pikmin_page_title"))
    }

    @Test
    fun settingsCopyUsesConsistentNamesAndPunctuation() {
        val main = strings("strings.xml")
        main.filterKeys { it.startsWith("preferences_") }.forEach { (key, text) ->
            assertFalse(key, text.contains(", "))
            assertFalse(key, text.contains("ApkMirror"))
            assertFalse(key, text.contains("pgtools"))
            assertFalse(key, text.contains("mhntools"))
            assertFalse(key, text.contains("測試版版本"))
        }
        assertTrue(main.getValue("preferences_mhntools_testversion_Summary").contains("不穩定"))
        assertEquals("從 Play 商店下載", main.getValue("downloadOnGooglePlay"))
        assertEquals("Pokémon GO 最低版本：", main.getValue("appsPokePage_supportVersion_pokemon_min"))
    }

    @Test
    fun healthConnectApkStatusWorksForBothVersionAndNotInstalled() {
        val catalog = strings("catalog_strings.xml")
        val template = catalog.getValue("catalog_apk_installed")
        assertEquals("APK 版：未安裝", String.format(template, catalog.getValue("catalog_not_installed")))
        assertEquals("APK 版：1.2.3", String.format(template, "1.2.3"))
    }
}
