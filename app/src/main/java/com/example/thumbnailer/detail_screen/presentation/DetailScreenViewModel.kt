package com.example.thumbnailer.detail_screen.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class DetailScreenViewModel() : ViewModel() {
    private val _state = MutableStateFlow(DetailScreenUiState())
    val state = _state

    fun onAction(action: DetailScreenAction) {
        when(action) {
            is DetailScreenAction.OnSelectedBookChange -> {}
        }
    }
}