package com.app.property.dataModel

data class PropertyItem(
    val id: String, // Good practice for unique identity in DiffUtil
    val name: String,
    val isSold: Boolean,
    val location: String = "Newark, New Jersey"
)