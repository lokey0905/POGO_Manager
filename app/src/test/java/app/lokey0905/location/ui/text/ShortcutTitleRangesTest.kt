package app.lokey0905.location.ui.text

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ShortcutTitleRangesTest {
    private val phrases: List<String> by lazy {
        val path = "src/main/res/values/shortcut_text.xml"
        val file = listOf(File(path), File("app", path)).first { it.isFile }
        val items = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file)
            .getElementsByTagName("item")
        (0 until items.length).map { items.item(it).textContent }
    }

    private fun protectedWords(title: String, width: Int = 100): List<String> =
        shortcutTitleRanges(title, phrases, width) { it.length * 10f }
            .map { title.substring(it.start, it.end) }

    @Test
    fun pageManagementAndBrowserLabelsKeepTheirWholePhrase() {
        listOf(
            "寶可夢 App 管理頁面",
            "寶可夢三星版 (ares) 管理頁面",
            "魔物獵人 Now 管理頁面",
            "皮克敏 Bloom 管理頁面"
        ).forEach { title -> assertTrue(protectedWords(title).contains("管理頁面")) }
        assertTrue(protectedWords("開啟系統內建檔案瀏覽器").contains("瀏覽器"))
    }

    @Test
    fun versionLabelsAndLatinNamesStayWhole() {
        assertEquals(listOf("GPS", "Joystick", "最新版"), protectedWords("GPS Joystick 5.3.0 最新版"))
        assertEquals(listOf("GPS", "Joystick", "測試版"), protectedWords("GPS Joystick 5.2.0 測試版"))
        assertTrue(protectedWords("Magisk模組 - LSPosed-v2.0.0-7316-Irena").contains("LSPosed"))
        assertTrue(protectedWords("GPS Joystick 穩定版").contains("穩定版"))
    }

    @Test
    fun aPhraseWiderThanTheCellIsAllowedToWrap() {
        assertFalse(protectedWords("管理頁面", width = 39).contains("管理頁面"))
        assertEquals(listOf("管理頁面"), protectedWords("管理頁面", width = 40))
        assertEquals(listOf("GPS", "最新版"), protectedWords("GPS VeryLongUpstreamIdentifier 最新版"))
    }

    @Test
    fun largerTextOrNarrowerCellsRemoveUnsafeRanges() {
        val title = "LSPosed 管理頁面"
        val normal = shortcutTitleRanges(title, phrases, 100) { it.length * 10f }
        val large = shortcutTitleRanges(title, phrases, 100) { it.length * 20f }
        assertEquals(listOf("LSPosed", "管理頁面"), normal.map { title.substring(it.start, it.end) })
        assertEquals(listOf("管理頁面"), large.map { title.substring(it.start, it.end) })
        assertTrue(shortcutTitleRanges(title, phrases, 0) { 1f }.isEmpty())
    }

    @Test
    fun overlappingDictionaryEntriesPreferTheLongestFittingPhrase() {
        val title = "管理頁面 管理頁面"
        val ranges = shortcutTitleRanges(title, listOf("管理", "管理頁面", "頁面", "管理頁面", ""), 100) {
            it.length * 10f
        }
        assertEquals(listOf(ShortcutTitleRange(0, 4), ShortcutTitleRange(5, 9)), ranges)
    }

    @Test
    fun originalCharactersNewlinesAndUtf16OffsetsArePreserved() {
        val title = "📍管理頁面\nLSPosed-v2.0.0"
        val snapshot = title.toCharArray()
        val ranges = shortcutTitleRanges(title, phrases, 100) { it.length * 10f }
        assertEquals(ShortcutTitleRange(2, 6), ranges.first())
        assertTrue(ranges.all { '\n' !in title.substring(it.start, it.end) })
        assertEquals(snapshot.toList(), title.toCharArray().toList())
    }

    @Test
    fun invalidOrOversizeMeasurementsDoNotCreateUnbreakableRanges() {
        listOf(Float.NaN, Float.POSITIVE_INFINITY, -1f, 0f, 100.1f).forEach { width ->
            assertTrue(shortcutTitleRanges("管理頁面", phrases, 100) { width }.isEmpty())
        }
    }
}
