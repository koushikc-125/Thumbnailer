package com.example.thumbnailer.search_screen.data.repo

import android.database.sqlite.SQLiteException
import com.example.thumbnailer.core.domain.DataError
import com.example.thumbnailer.core.domain.EmptyResult
import com.example.thumbnailer.core.domain.PaginatedData
import com.example.thumbnailer.core.domain.Result
import com.example.thumbnailer.core.domain.map
import com.example.thumbnailer.search_screen.data.database.SearchHistoryDao
import com.example.thumbnailer.search_screen.data.mapper.toData
import com.example.thumbnailer.search_screen.data.mapper.toDomain
import com.example.thumbnailer.search_screen.data.network.RemoteSearchResultData
import com.example.thumbnailer.search_screen.domain.model.SearchResult
import com.example.thumbnailer.search_screen.domain.repo.SearchResultRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultSearchResultRepo(
    private val localRepo: SearchHistoryDao,
    private val searchResultRepo: RemoteSearchResultData,
) : SearchResultRepo {

    override suspend fun addRecentItem(searchResult: SearchResult): EmptyResult<DataError.Local> {
        return try {
            localRepo.insertSearchResult(searchResult.toData())
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override fun getSearchHistory(): Flow<List<SearchResult>> {
        return localRepo
            .getSearchResultHistory()
            .map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun searchItems(query: String,pageToken: String?): Result<PaginatedData<SearchResult>, DataError.Remote> {
        return searchResultRepo
            .searchChannel(q = query)
            .map { dto ->
                PaginatedData(
                    items = dto.item.map { it.toDomain() },
                    nextPageToken = dto.nextPageToken
                )
            }
    }

    override suspend fun deleteSearchHistory(id: String) {
        localRepo
            .deleteSearchResultHistory(id)
    }
}