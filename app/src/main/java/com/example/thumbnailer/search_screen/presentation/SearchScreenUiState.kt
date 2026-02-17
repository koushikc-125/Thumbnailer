package com.example.thumbnailer.search_screen.presentation

import com.example.thumbnailer.search_screen.domain.model.SearchResult

data class SearchScreenUiState(
    val searchQuery: String = "",
    val showSearchHistory: Boolean = true,
    val searchResult: List<SearchResult> = emptyList(),
    val searchHistory: List<SearchResult> = emptyList(),
    val isLoadingMoreSearchResult: Boolean = false,
    val canLoadMoreSearchResult: Boolean = true,
    val isLoading: Boolean = true,
    val error: String? = null
)
