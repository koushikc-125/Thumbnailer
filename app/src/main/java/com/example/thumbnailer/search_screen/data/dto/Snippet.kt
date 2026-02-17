package com.example.thumbnailer.search_screen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Snippet(
    @SerialName("channelTitle") val title: String,
    @SerialName("thumbnails") val thumbnail: Thumbnail,
)
