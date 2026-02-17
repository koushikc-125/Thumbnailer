package com.example.thumbnailer.detail_screen

import androidx.lifecycle.ViewModel
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SelectedItemViewModel: ViewModel() {

    private val _selectedItem = MutableStateFlow<SearchResult?>(null)
    val selectedItem = _selectedItem.asStateFlow()

    fun onSelectItem(result: SearchResult?) {
        _selectedItem.value = result
    }
}