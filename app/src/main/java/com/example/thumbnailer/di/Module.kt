package com.example.thumbnailer.di

import com.example.thumbnailer.core.data.HttpClientFactory
import com.example.thumbnailer.detail_screen.SelectedItemViewModel
import com.example.thumbnailer.detail_screen.data.network.KtorRemoteChannelDetailData
import com.example.thumbnailer.detail_screen.data.network.RemoteChannelDetailData
import com.example.thumbnailer.detail_screen.data.repo.DefaultChannelDetailRepo
import com.example.thumbnailer.detail_screen.domain.repo.ChannelRepo
import com.example.thumbnailer.detail_screen.presentation.DetailScreenViewModel
import com.example.thumbnailer.home_screen.presentation.HomeScreenViewModel
import com.example.thumbnailer.search_screen.data.database.DataBaseFactory
import com.example.thumbnailer.search_screen.data.database.SearchHistoryDatabase
import com.example.thumbnailer.search_screen.data.network.KtorRemoteSearchResultData
import com.example.thumbnailer.search_screen.data.network.RemoteSearchResultData
import com.example.thumbnailer.search_screen.data.repo.DefaultSearchResultRepo
import com.example.thumbnailer.search_screen.domain.repo.SearchResultRepo
import com.example.thumbnailer.search_screen.presentation.SearchScreenViewModel
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    singleOf(::DataBaseFactory)
    single<SearchHistoryDatabase> { get<DataBaseFactory>().create().build() }
    single { get<SearchHistoryDatabase>().searchHistoryDao() }

    single { HttpClientFactory.create(OkHttp.create()) }

    singleOf(::KtorRemoteSearchResultData).bind<RemoteSearchResultData>()
    singleOf(::DefaultSearchResultRepo).bind<SearchResultRepo>()

    singleOf(::KtorRemoteChannelDetailData).bind<RemoteChannelDetailData>()
    singleOf(::DefaultChannelDetailRepo).bind<ChannelRepo>()

    viewModelOf(::HomeScreenViewModel)
    viewModelOf(::SearchScreenViewModel)
    viewModelOf(::DetailScreenViewModel)
    viewModelOf(::SelectedItemViewModel)
}