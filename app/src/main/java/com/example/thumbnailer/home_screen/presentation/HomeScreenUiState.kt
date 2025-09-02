package com.example.thumbnailer.home_screen.presentation

import com.example.thumbnailer.search_screen.domain.model.SearchResult

data class HomeScreenUiState(
    val recentItem: List<SearchResult> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)
