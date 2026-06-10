package com.app.property.dataModel

data class AmenitiesModel(
    val id: Int,
    val name: String,
    var isChecked: Boolean = false
)