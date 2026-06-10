package com.app.property.dataModel

data class ChatItem(
    val id: String,
    val name: String,
    val description: String,
    val timeOrDate: String,
    val showNotification: Boolean,
    val role: String = "(Admin)"
)