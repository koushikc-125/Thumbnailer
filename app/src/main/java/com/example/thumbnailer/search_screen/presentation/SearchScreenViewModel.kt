package com.example.thumbnailer.search_screen.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class SearchScreenViewModel() : ViewModel() {

    private val _state = MutableStateFlow(SearchScreenUiState())
    val state = _state
}