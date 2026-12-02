package app.lokey0905.location.shortcut

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PinnedShortcutIconMigrationTest {
    @Test
    fun originalIconsRequireUnifiedBitmapRepair() {
        assertEquals(3, pendingPinnedShortcutIconMigrationVersion(0))
    }

    @Test
    fun previousNonMiuiResourceIconsRequireBitmapRepair() {
        assertEquals(3, pendingPinnedShortcutIconMigrationVersion(1))
    }

    @Test
    fun previousMiuiBitmapRepairIsUpgradedToTheUnifiedVersion() {
        assertEquals(3, pendingPinnedShortcutIconMigrationVersion(2))
    }

    @Test
    fun completedAndNewerRepairsAreNotRepeatedOrDowngraded() {
        for (version in listOf(3, 4, Int.MAX_VALUE)) {
            assertNull(pendingPinnedShortcutIconMigrationVersion(version))
        }
    }
}
