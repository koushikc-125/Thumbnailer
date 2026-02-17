package com.example.thumbnailer.detail_screen.presentation

import com.example.thumbnailer.detail_screen.domain.model.Channel
import com.example.thumbnailer.detail_screen.domain.model.Thumbnail

data class DetailScreenUiState(
    val selectedTab: Int = 0,
    val shortList: List<Thumbnail> = emptyList(),
    val videoList: List<Thumbnail> = emptyList(),
    val isLoading: Boolean = true,
    val isLoadingMoreShorts: Boolean = false,
    val isLoadingMoreVideos: Boolean = false,
    val canLoadMoreShorts: Boolean = true,
    val canLoadMoreVideos: Boolean = true,
    val channel: Channel? = null,
    val error: String? = null,
)