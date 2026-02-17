package com.example.thumbnailer.search_screen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Url(
    @SerialName("url") val url: String
)
