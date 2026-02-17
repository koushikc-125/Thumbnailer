package com.example.thumbnailer.detail_screen.data.dto.video

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoThumbnailItem(
    @SerialName("id") val id: String,
    @SerialName("snippet") val snippet: VideoThumbnailSnippet
)
