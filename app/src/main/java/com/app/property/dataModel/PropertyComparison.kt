package com.app.property.dataModel

data class PropertyComparison(
    val id: Int,
    val imageUrl: Int,
    val priceRange: String,
    val name: String,
    val area: String,
    val location: String,
    var isSelected: Boolean = false
)