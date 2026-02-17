package com.example.thumbnailer.search_screen.domain.repo

import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.EmptyResult
import com.example.thumbnailer.core.domain.PaginatedData
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import kotlinx.coroutines.flow.Flow

interface SearchResultRepo {
    suspend fun addRecentItem(searchResult: SearchResult): EmptyResult<DataError.Local>
    fun getSearchHistory(): Flow<List<SearchResult>>
    suspend fun searchItems(query: String,pageToken: String? = null): Result<PaginatedData<SearchResult>, DataError.Remote>
    suspend fun deleteSearchHistory(id: String)
}