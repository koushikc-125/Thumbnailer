package com.example.thumbnailer.detail_screen.presentation

import com.example.thumbnailer.search_screen.domain.model.SearchResult

sealed interface DetailScreenAction {
    data class OnSelectedBookChange(val item: SearchResult) : DetailScreenAction
    data object OnBackButtonClick : DetailScreenAction
    data class OnTabSelected(val index: Int): DetailScreenAction
    data object OnMoreVideos : DetailScreenAction
    data object OnMoreShorts : DetailScreenAction
}