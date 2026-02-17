package com.example.thumbnailer.detail_screen.data.dto.channel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Statistics(
    @SerialName("viewCount") val viewCount: String? = null,
    @SerialName("subscriberCount") val subscriberCount: String? = null,
    @SerialName("videoCount") val videoCount: String? = null,

)