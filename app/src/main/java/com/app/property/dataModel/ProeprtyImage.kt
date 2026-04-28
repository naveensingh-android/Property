package com.app.property.dataModel

data class PropertyImage(
    val id: Int,
    val imageRes: Int
)

data class PropertyListing(
    val id: Int,
    val sqFt: String,
    val title: String,
    val location: String,
    val price: String,
    val images: List<PropertyImage>
)