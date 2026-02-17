package com.example.thumbnailer.detail_screen.data.dto.channel

import com.example.thumbnailer.detail_screen.data.dto.Url
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Thumbnail(
    @SerialName("high") val high: Url
)
