package app.lokey0905.location.shortcut

import android.content.Context
import android.content.pm.PackageManager
import android.content.pm.ShortcutManager
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.Icon
import androidx.annotation.DrawableRes
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.graphics.drawable.DrawableCompat
import app.lokey0905.location.R

/**
 * Render a theme-independent bitmap for every launcher. Shared vector resources keep their
 * theme tint inside the app, but the launcher receives pixels instead of theme attributes.
 * This also avoids MIUI's vector conversion without bounds.
 *
 * Throws [Resources.NotFoundException] for invalid resources instead of pinning a blank icon.
 */
fun createPinnedShortcutIcon(
    context: Context,
    @DrawableRes iconResource: Int,
    shortcutManager: ShortcutManager
): Icon {
    val drawable = AppCompatResources.getDrawable(context, iconResource)?.mutate()
        ?: throw Resources.NotFoundException("Shortcut icon resource $iconResource was not found")
    val geometry = shortcutIconGeometry(
        shortcutManager.iconMaxWidth,
        shortcutManager.iconMaxHeight,
        drawable.intrinsicWidth,
        drawable.intrinsicHeight
    )
    // The launcher caches this bitmap. Do not bake the current night/dynamic theme into it.
    // An opaque light backing keeps the glyph legible even if the launcher adds no background.
    val background = context.getColor(R.color.pinned_shortcut_background)
    val foreground = context.getColor(R.color.pinned_shortcut_foreground)
    val bitmap = Bitmap.createBitmap(geometry.size, geometry.size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    canvas.drawColor(background)
    // Override colorControlNormal on this mutated instance, not the app's shared resource state.
    DrawableCompat.setTint(drawable, foreground)
    drawable.alpha = 255
    drawable.setBounds(geometry.left, geometry.top, geometry.right, geometry.bottom)
    drawable.draw(canvas)

    return Icon.createWithBitmap(bitmap)
}

/** Same package-presence check used by the MIUI dual-apps shortcut. */
internal fun hasMiuiSecurityCore(context: Context): Boolean = try {
    context.packageManager.getPackageInfo("com.miui.securitycore", 0)
    true
} catch (_: PackageManager.NameNotFoundException) {
    false
}
