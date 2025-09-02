package com.example.thumbnailer.home_screen.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class HomeScreenViewModel(): ViewModel() {

    private val _state = MutableStateFlow(HomeScreenUiState())

    val state = _state

    fun onAction(action: HomeScreenAction) {

    }
}