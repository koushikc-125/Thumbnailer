package com.example.thumbnailer.home_screen.presentation

import com.example.thumbnailer.search_screen.domain.model.SearchResult

sealed interface HomeScreenAction {
    data object OnSearchButtonClick : HomeScreenAction
    data class OnRecentItemClick(val result: SearchResult) : HomeScreenAction
}