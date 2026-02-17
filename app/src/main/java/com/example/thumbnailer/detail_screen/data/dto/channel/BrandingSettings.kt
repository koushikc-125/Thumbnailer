package com.example.thumbnailer.detail_screen.data.dto.channel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BrandingSettings(
    @SerialName("channel") val channel: ChannelKeywords,
    @SerialName("image") val image: BannerImg,
)
