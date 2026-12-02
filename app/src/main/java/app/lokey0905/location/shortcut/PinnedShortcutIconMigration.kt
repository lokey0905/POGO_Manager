package app.lokey0905.location.shortcut

import android.content.Context
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

private val migrationMutex = Mutex()

/** Repair legacy icons once, without replacing labels, intents, IDs or launcher placement. */
internal suspend fun migratePinnedShortcutIcons(context: Context) = withContext(Dispatchers.IO) {
    migrationMutex.withLock {
        try {
            val preferences = context.getSharedPreferences("pinned_shortcut_icons", Context.MODE_PRIVATE)
            val targetVersion = pendingPinnedShortcutIconMigrationVersion(
                preferences.getInt("resource_icon_version", 0)
            ) ?: return@withLock

            val manager = context.getSystemService(ShortcutManager::class.java) ?: return@withLock
            val updates = manager.pinnedShortcuts.mapNotNull { shortcut ->
                if (shortcut.isImmutable) return@mapNotNull null
                val iconResource = pinnedShortcutIconResource(shortcut.id) ?: return@mapNotNull null
                // updateShortcuts accepts partial records: omitted fields keep their existing values.
                ShortcutInfo.Builder(context, shortcut.id)
                    .setIcon(createPinnedShortcutIcon(context, iconResource, manager))
                    .build()
            }
            if (updates.isNotEmpty() && !manager.updateShortcuts(updates)) {
                Log.w("PinnedShortcutIcons", "Icon repair rate-limited; retry on next app start")
                return@withLock
            }
            preferences.edit().putInt("resource_icon_version", targetVersion).apply()
            Log.i("PinnedShortcutIcons", "Icon repair v$targetVersion completed: ${updates.size} shortcuts")
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            // A locked user or an OEM error must not prevent the app from opening or mark success.
            Log.w("PinnedShortcutIcons", "Icon repair deferred", error)
        }
    }
}

/** Version 3 replaces both legacy resource icons and earlier bitmaps with the shared renderer. */
internal fun pendingPinnedShortcutIconMigrationVersion(completedVersion: Int): Int? {
    val targetVersion = 3
    return targetVersion.takeIf { completedVersion < it }
}
