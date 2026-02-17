package com.example.thumbnailer.detail_screen.data.dto.video

import com.example.thumbnailer.detail_screen.data.dto.Url
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoThumbnail(
    @SerialName("maxres") val maxQ: Url? = null
)