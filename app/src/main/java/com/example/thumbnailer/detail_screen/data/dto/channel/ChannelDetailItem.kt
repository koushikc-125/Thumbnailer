package com.example.thumbnailer.detail_screen.data.dto.channel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChannelDetailItem(
    @SerialName("id") val id: String,
    @SerialName("snippet") val snippet: Snippet,
    @SerialName("statistics") val statistics: Statistics,
    @SerialName("brandingSettings") val brandingSettings: BrandingSettings
)
