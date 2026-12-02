package app.lokey0905.location.ui.layout

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import org.w3c.dom.Element

class CardAccessibilityResourcesTest {
    @Test
    fun actionCardsDoNotExposeAnUnusedCheckedState() {
        mapOf(
            "layout/fragment_shortcuts.xml" to 13,
            "layout/fragment_home.xml" to 2,
            "layout-land/fragment_home.xml" to 2
        ).forEach { (path, expectedCount) ->
            val parser = DocumentBuilderFactory.newInstance().apply {
                isNamespaceAware = true
                setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
            }.newDocumentBuilder()
            val cards = parser.parse(sourceFile("src/main/res/$path"))
                .getElementsByTagName("com.google.android.material.card.MaterialCardView")
            assertEquals(path, expectedCount, cards.length)
            for (index in 0 until cards.length) {
                val card = cards.item(index) as Element
                val id = card.getAttributeNS(ANDROID_NAMESPACE, "id")
                assertFalse("$path $id must not be checkable", card.getAttributeNS(ANDROID_NAMESPACE, "checkable") == "true")
                assertEquals("$path $id keeps its ripple/click semantics", "true", card.getAttributeNS(ANDROID_NAMESPACE, "clickable"))
                assertEquals("$path $id remains focusable", "true", card.getAttributeNS(ANDROID_NAMESPACE, "focusable"))
            }
        }
    }

    @Test
    fun dynamicallyLoadedDownloadCardsAreNotMadeCheckable() {
        val source = sourceFile("src/main/java/app/lokey0905/location/fragment/ShortCuts.kt").readText()
        assertFalse(
            Regex("""isCheckable\s*=\s*true|setCheckable\(\s*true\s*\)""").containsMatchIn(source)
        )
    }

    private fun sourceFile(path: String): File =
        listOf(File(path), File("app", path)).first { it.isFile }

    private companion object {
        const val ANDROID_NAMESPACE = "http://schemas.android.com/apk/res/android"
    }
}
