package app.lokey0905.location.catalog

/** A card category is redundant only when the same text already appears in its visible heading. */
internal fun shouldShowCatalogCategory(categoryText: String, visibleSectionTitle: String?): Boolean =
    categoryText != visibleSectionTitle
