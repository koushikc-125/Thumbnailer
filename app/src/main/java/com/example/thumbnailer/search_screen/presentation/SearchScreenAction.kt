package com.example.thumbnailer.search_screen.presentation

import com.example.thumbnailer.search_screen.domain.model.SearchResult

sealed interface SearchScreenAction {
    data class OnSearchQueryChange(val q: String) : SearchScreenAction
    data object OnBackButtonClick : SearchScreenAction
    data class OnItemClick(val result: SearchResult) : SearchScreenAction
    data class OnClearItemClick(val itemId: String) : SearchScreenAction
    data object OnMoreVideos: SearchScreenAction
}