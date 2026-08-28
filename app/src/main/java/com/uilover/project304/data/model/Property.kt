package com.uilover.project304.data.model

import androidx.annotation.DrawableRes

data class Property(
    val id: String,
    val title: String,
    val price: Double,
    val formattedPrice: String,
    val address: String,
    val beds: Int,
    val baths: Double,
    val sqft: Int,
    val rating: Double,
    @get:DrawableRes val imageRes: Int,
    val category: PropertyCategory,
    val isFeatured: Boolean = false,
    val badge: String? = null,
    val isFavorite: Boolean = false,
    val description: String = "",
    val amenities: List<String> = emptyList()
) {
    val formattedBeds: String
        get() = if (beds == 1) "1 Bed" else "$beds Beds"

    val formattedBaths: String
        get() {
            val formatted = if (baths % 1.0 == 0.0) baths.toInt().toString() else baths.toString()
            return if (formatted == "1") "1 Bath" else "$formatted Baths"
        }

    val formattedSqft: String
        get() = "%,d sqft".format(sqft)
}
