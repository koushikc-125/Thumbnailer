package com.example.thumbnailer.search_screen.presentation

sealed interface SearchScreenAction {
    data class OnSearchQueryChane(val q: String) : SearchScreenAction
    data object OnBackClick: SearchScreenAction
}