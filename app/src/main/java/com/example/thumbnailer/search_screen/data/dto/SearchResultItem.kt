package com.example.thumbnailer.search_screen.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResultItem(
    @SerialName("id") val id: Id,
    @SerialName("snippet") val snippet: Snippet
)