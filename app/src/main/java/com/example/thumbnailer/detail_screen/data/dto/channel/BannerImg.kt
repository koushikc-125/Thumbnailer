package com.example.thumbnailer.detail_screen.data.dto.channel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BannerImg(
    @SerialName("bannerExternalUrl") val url: String
)
