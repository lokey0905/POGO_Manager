package app.lokey0905.location.ui.text

import android.graphics.Canvas
import android.graphics.Paint
import android.os.Build
import android.text.Layout
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ReplacementSpan
import android.widget.TextView
import kotlin.math.ceil

/** Bind once to a newly created card. Spans affect layout only, not the original download item. */
internal fun TextView.setShortcutCardTitle(title: String, phrases: Collection<String>) {
    text = title
    // Preserve spoken text on older Android versions that do not expose span descriptions.
    contentDescription = title
    setHorizontallyScrolling(false)
    breakStrategy = Layout.BREAK_STRATEGY_SIMPLE
    hyphenationFrequency = Layout.HYPHENATION_FREQUENCY_NONE
    var appliedWidth = -1

    fun updateSpans() {
        val availableWidth = width - compoundPaddingLeft - compoundPaddingRight
        if (availableWidth <= 0 || availableWidth == appliedWidth) return
        appliedWidth = availableWidth
        val ranges = shortcutTitleRanges(title, phrases, availableWidth) { paint.measureText(it) }
        val displayText = SpannableString(title)
        ranges.forEach { range ->
            val span = KeepTogetherSpan()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                span.contentDescription = title.substring(range.start, range.end)
            }
            displayText.setSpan(span, range.start, range.end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        text = displayText
    }

    // Width comes from the actual weighted grid cell, after card and text padding.
    // A narrower window removes any span that no longer fits; long tokens can then wrap normally.
    addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ -> updateSpans() }
    if (isLaidOut) updateSpans()
}

private class KeepTogetherSpan : ReplacementSpan() {
    override fun getSize(
        paint: Paint,
        text: CharSequence,
        start: Int,
        end: Int,
        fm: Paint.FontMetricsInt?
    ): Int {
        // Required even when the protected word covers the entire title.
        if (fm != null) paint.getFontMetricsInt(fm)
        return ceil(paint.measureText(text, start, end).toDouble()).toInt()
    }

    override fun draw(
        canvas: Canvas,
        text: CharSequence,
        start: Int,
        end: Int,
        x: Float,
        top: Int,
        y: Int,
        bottom: Int,
        paint: Paint
    ) {
        canvas.drawText(text, start, end, x, y.toFloat(), paint)
    }
}
