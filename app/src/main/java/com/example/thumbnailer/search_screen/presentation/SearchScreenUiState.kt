package com.example.thumbnailer.search_screen.presentation

import com.example.thumbnailer.search_screen.domain.model.SearchResult

data class SearchScreenUiState(
    val searchQuery: String = "",
    val searchResult: List<SearchResult> = emptyList(),
    val searchHistory: List<SearchResult> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)
