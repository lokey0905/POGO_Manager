package app.lokey0905.location.ui.text

/** UTF-16 indices into the unchanged source title; [end] is exclusive. */
internal data class ShortcutTitleRange(val start: Int, val end: Int)

private val latinWord = Regex("[A-Za-z][A-Za-z0-9]*")

/** Only keep a word together when it fits the measured line width, including at large font sizes. */
internal fun shortcutTitleRanges(
    title: String,
    phrases: Collection<String>,
    availableWidthPx: Int,
    measureWidth: (String) -> Float
): List<ShortcutTitleRange> {
    if (availableWidthPx <= 0) return emptyList()
    val candidates = mutableListOf<ShortcutTitleRange>()
    phrases.filter { it.isNotEmpty() && '\n' !in it && '\r' !in it }.distinct().forEach { phrase ->
        var start = title.indexOf(phrase)
        while (start >= 0) {
            candidates += ShortcutTitleRange(start, start + phrase.length)
            start = title.indexOf(phrase, start + phrase.length)
        }
    }
    latinWord.findAll(title).forEach { match ->
        candidates += ShortcutTitleRange(match.range.first, match.range.last + 1)
    }
    val accepted = mutableListOf<ShortcutTitleRange>()
    candidates.sortedWith(compareBy<ShortcutTitleRange> { it.start }.thenByDescending { it.end })
        .forEach { range ->
            if (accepted.lastOrNull()?.end?.let { range.start < it } == true) return@forEach
            val width = measureWidth(title.substring(range.start, range.end))
            if (width.isFinite() && width > 0f && width <= availableWidthPx) accepted += range
        }
    return accepted
}
