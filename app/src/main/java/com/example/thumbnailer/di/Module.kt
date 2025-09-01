package com.example.thumbnailer.di

import com.example.thumbnailer.detail_screen.presentation.DetailScreenViewModel
import com.example.thumbnailer.home_screen.presentation.HomeScreenViewModel
import com.example.thumbnailer.search_screen.presentation.SearchScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import com.example.thumbnailer.detail_screen.SelectedItemViewModel

val appModule = module {
    viewModelOf(::HomeScreenViewModel)
    viewModelOf(::SearchScreenViewModel)
    viewModelOf(::DetailScreenViewModel)
    viewModelOf(::SelectedItemViewModel)
}