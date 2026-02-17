package com.example.thumbnailer.search_screen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResultDto(
    @SerialName("nextPageToken") val nextPageToken: String?,
    @SerialName("items") val item: List<SearchResultItem> = emptyList()
)
