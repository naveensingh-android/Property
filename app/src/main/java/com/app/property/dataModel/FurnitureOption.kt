package com.app.property.dataModel

import java.util.UUID

data class FurnitureOption(
    val id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var link: String = ""
)