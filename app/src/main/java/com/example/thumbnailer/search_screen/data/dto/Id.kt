package com.example.thumbnailer.search_screen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Id(
  @SerialName("kind") val kind: String,
    @SerialName("channelId") val channelId: String
)