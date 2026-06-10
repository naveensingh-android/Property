package com.app.property.dataModel

data class PreferenceModel(
    val id: Int,
    val title: String,
    var isEnabled: Boolean = false
)