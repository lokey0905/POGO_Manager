package app.lokey0905.location.ui.layout

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import org.w3c.dom.Element

class GameSectionLayoutResourcesTest {
    @Test
    fun pokemonSectionTitlesDoNotAddASecondHorizontalInset() {
        val path = "src/main/res/layout/fragment_apps_poke.xml"
        val file = listOf(File(path), File("app", path)).first { it.isFile }
        val parser = DocumentBuilderFactory.newInstance().apply {
            isNamespaceAware = true
            setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
        }.newDocumentBuilder()
        val elements = parser.parse(file).getElementsByTagName("TextView")
        val titles = (0 until elements.length).map { elements.item(it) as Element }

        listOf("InjectionToolsDownloadWarning", "shortcutsTitle_download").forEach { name ->
            val title = titles.single { it.getAttributeNS(ANDROID_NAMESPACE, "text") == "@string/$name" }
            val parent = title.parentNode as Element
            assertEquals(name, "16dp", parent.getAttributeNS(ANDROID_NAMESPACE, "layout_margin"))
            assertEquals(name, "16dp", title.getAttributeNS(ANDROID_NAMESPACE, "layout_marginTop"))
            listOf("layout_margin", "layout_marginHorizontal", "layout_marginStart", "layout_marginEnd", "layout_marginLeft", "layout_marginRight")
                .forEach { attribute ->
                    assertFalse("$name must inherit its horizontal inset", title.hasAttributeNS(ANDROID_NAMESPACE, attribute))
                }
        }
    }

    private companion object {
        const val ANDROID_NAMESPACE = "http://schemas.android.com/apk/res/android"
    }
}
