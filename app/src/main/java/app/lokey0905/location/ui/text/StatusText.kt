package app.lokey0905.location.ui.text

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.ReplacementSpan
import android.widget.TextView
import androidx.annotation.AttrRes
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat
import app.lokey0905.location.R
import com.google.android.material.color.MaterialColors
import kotlin.math.ceil
import kotlin.math.roundToInt

/** Status meaning shown by a theme-tinted Material Symbol instead of an emoji. */
internal enum class StatusTone(@param:DrawableRes val iconRes: Int, @param:AttrRes val colorAttr: Int) {
    POSITIVE(R.drawable.ic_check_circle_24, androidx.appcompat.R.attr.colorPrimary),
    NEGATIVE(R.drawable.ic_cancel_24, androidx.appcompat.R.attr.colorError),
    WARNING(R.drawable.ic_warning_24, androidx.appcompat.R.attr.colorError)
}

/**
 * Prefix every line of [text] with the tone's icon. The icon is decorative; the text
 * itself must state the status. [tintText] also colors the words, for single-status rows.
 */
internal fun TextView.setStatusText(text: CharSequence, tone: StatusTone, tintText: Boolean = false) {
    val color = MaterialColors.getColor(this, tone.colorAttr)
    val iconSize = ceil(textSize * ICON_SCALE).roundToInt()
    val gap = (iconSize * GAP_RATIO).roundToInt()
    val builder = SpannableStringBuilder()
    text.split('\n').forEachIndexed { index, line ->
        if (index > 0) builder.append('\n')
        val icon = ContextCompat.getDrawable(context, tone.iconRes)?.mutate()
        if (icon != null) {
            icon.setBounds(0, 0, iconSize, iconSize)
            icon.setTint(color)
            val start = builder.length
            builder.append(ICON_PLACEHOLDER)
            builder.setSpan(CenteredIconSpan(icon, gap), start, builder.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        builder.append(line)
    }
    if (tintText) setTextColor(color)
    this.text = builder
}

private const val ICON_PLACEHOLDER = "￼"
private const val ICON_SCALE = 1.15f
private const val GAP_RATIO = 0.25f

/** Centers the icon on the text line on every API level (ImageSpan.ALIGN_CENTER needs API 29). */
private class CenteredIconSpan(private val icon: Drawable, private val gap: Int) : ReplacementSpan() {
    override fun getSize(
        paint: Paint,
        text: CharSequence,
        start: Int,
        end: Int,
        fm: Paint.FontMetricsInt?
    ): Int {
        if (fm != null) paint.getFontMetricsInt(fm)
        return icon.bounds.width() + gap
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
        val metrics = paint.fontMetricsInt
        val textCenter = y + (metrics.descent + metrics.ascent) / 2f
        canvas.save()
        canvas.translate(x, textCenter - icon.bounds.height() / 2f)
        icon.draw(canvas)
        canvas.restore()
    }
}
