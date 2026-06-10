package com.app.property.dataModel


data class PropertyImage1(
    val id: Int,
    val imageRes: Int
)

data class PropertyTrendingListing(
    val city: String,
    val country: String,
    val count: String,
    val id: Int,

    val sqFt: String,
    val title: String,
    val location: String,
    val price: String,
    val images: List<PropertyImage1>
)