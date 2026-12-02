package app.lokey0905.location.shortcut

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.junit.Assert.assertEquals
import org.junit.Test
import org.w3c.dom.Element

class PinnedShortcutIconColorsTest {
    @Test
    fun cachedBitmapColorsHaveNoThemeOrConfigurationDependentOverrides() {
        val expected = mapOf(
            "pinned_shortcut_background" to "@android:color/white",
            "pinned_shortcut_foreground" to "@android:color/black"
        )
        val resources = listOf(File("src/main/res"), File("app/src/main/res"))
            .first { it.isDirectory }
        val definitions = expected.keys.associateWith { mutableListOf<Pair<String, String>>() }
        val parser = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        resources.listFiles().orEmpty().filter { it.isDirectory && it.name.startsWith("values") }
            .flatMap { it.listFiles().orEmpty().filter { file -> file.extension == "xml" } }
            .forEach { file ->
                val elements = parser.parse(file).documentElement.childNodes
                for (index in 0 until elements.length) {
                    val element = elements.item(index) as? Element ?: continue
                    definitions[element.getAttribute("name")]?.add(
                        requireNotNull(file.parentFile).name to element.textContent.trim()
                    )
                }
            }
        expected.forEach { (name, color) ->
            assertEquals(name, listOf("values" to color), definitions.getValue(name))
        }
    }
}
