package com.example.thumbnailer.home_screen.presentation

sealed interface HomeScreenAction {
    data object OnSearchButtonClick : HomeScreenAction
}