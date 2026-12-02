package app.lokey0905.location.catalog

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogCategoryVisibilityTest {
    @Test
    fun duplicateStepsAndInstallationCategoriesAreHidden() {
        listOf("步數增加工具", "安裝工具").forEach { title ->
            assertFalse(shouldShowCatalogCategory(title, title))
        }
    }

    @Test
    fun distinctHealthCategoriesRemainVisible() {
        assertTrue(shouldShowCatalogCategory("健身資料記錄與同步", "健康資料"))
        assertTrue(shouldShowCatalogCategory("健康資料整合", "健康資料"))
    }

    @Test
    fun supplementaryInstallerWithoutHeadingKeepsItsCategory() {
        assertTrue(shouldShowCatalogCategory("安裝工具", null))
    }

    @Test
    fun ungroupedGameAndLocationCardsKeepTheirCategories() {
        assertTrue(shouldShowCatalogCategory("原版皮克敏客戶端", null))
        assertTrue(shouldShowCatalogCategory("可修改手機定位", null))
    }
}
