package com.app.property.dataModel

data class NotificationItem(
    val id: Int,
    val title: String,
    val description: String,
    val time: String,
    val showButtons: Boolean = false
)