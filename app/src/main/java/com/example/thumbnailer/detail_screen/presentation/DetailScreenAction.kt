package com.example.thumbnailer.detail_screen.presentation

import com.example.thumbnailer.detail_screen.domain.Channel

sealed interface DetailScreenAction {
    data class OnSelectedBookChange(val item: Channel): DetailScreenAction

}