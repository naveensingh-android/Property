package com.app.property.dataModel

data class UserModel(
    val id: Int,
    val name: String,
    val imageRes: Int,
    var isSelected: Boolean = false
)