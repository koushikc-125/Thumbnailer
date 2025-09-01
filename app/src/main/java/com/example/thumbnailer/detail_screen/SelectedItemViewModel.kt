package com.example.thumbnailer.detail_screen

import androidx.lifecycle.ViewModel
import com.example.thumbnailer.detail_screen.domain.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SelectedItemViewModel: ViewModel() {

    private val _selectedItem = MutableStateFlow<Channel?>(null)
    val selectedItem = _selectedItem.asStateFlow()

    fun onSelectItem(channel: Channel?) {
        _selectedItem.value = channel
    }
}