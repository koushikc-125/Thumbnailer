package com.example.thumbnailer.detail_screen.data.dto.video

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoThumbnailSnippet(
    @SerialName("publishedAt") val publishedAt: String,
    @SerialName("channelId") val channelId: String,
    @SerialName("title") val title: String,
    @SerialName("description") val description: String,
    @SerialName("thumbnails") val thumbnails: VideoThumbnail,
)