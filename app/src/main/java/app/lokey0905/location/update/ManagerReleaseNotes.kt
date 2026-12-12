package app.lokey0905.location.update

import org.w3c.dom.Element
import org.xml.sax.InputSource
import org.xml.sax.SAXException
import java.io.StringReader
import javax.xml.parsers.DocumentBuilderFactory

private const val ATOM = "http://www.w3.org/2005/Atom"

/** A newer draft, preview or out-of-date feed must never supply another tag's notes. */
internal fun managerReleaseNotesHtml(feed: String, releaseUrl: String): String? {
    // Parse the already size-limited UTF-8 text. GitHub Atom feeds never require a DTD.
    if ("<!DOCTYPE" in feed || "<!ENTITY" in feed) return null
    val parser = DocumentBuilderFactory.newInstance().apply {
        isNamespaceAware = true
        isExpandEntityReferences = false
    }.newDocumentBuilder()
    parser.setEntityResolver { _, _ -> throw SAXException("External entities are not supported") }
    val document = try {
        parser.parse(InputSource(StringReader(feed)))
    } catch (_: SAXException) {
        return null
    }
    val entries = document.getElementsByTagNameNS(ATOM, "entry")
    for (index in 0 until entries.length) {
        val entry = entries.item(index) as Element
        val link = entry.getElementsByTagNameNS(ATOM, "link").item(0) as? Element ?: continue
        if (link.getAttribute("href") != releaseUrl) continue
        val content = entry.getElementsByTagNameNS(ATOM, "content").item(0) as? Element ?: return null
        return content.textContent.takeIf { content.getAttribute("type") == "html" }
    }
    return null
}
