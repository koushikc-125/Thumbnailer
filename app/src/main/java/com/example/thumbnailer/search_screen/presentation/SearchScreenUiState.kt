package com.example.thumbnailer.search_screen.presentation

data class SearchScreenUiState(
    val searchQuery: String? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)
