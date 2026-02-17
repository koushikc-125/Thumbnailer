package com.example.thumbnailer.detail_screen.data.dto.video

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoThumbnailDto(
    @SerialName("nextPageToken") val nextPageToken: String?,
    @SerialName("items") val item: List<VideoThumbnailItem>,
)
