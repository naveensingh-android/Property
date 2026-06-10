package com.app.property.dataModel

data class TourRequest(
    val id: Int,
    val propertyImageRes: Int,
    val propertyName: String,
    val propertyLocation: String,
    val personImageRes: Int,
    val personName: String,
    val personEmail: String,
    val personPhone: String,
    val tourDate: String
)