package com.example.thumbnailer.detail_screen.data.dto.channel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Snippet(
    @SerialName("title") val title: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("customUrl") val customUrl: String? = null,
    @SerialName("publishedAt") val publishedAt: String? = null,
    @SerialName("thumbnails") val thumbnail: Thumbnail,
    @SerialName("country") val country: String? = null,
)
