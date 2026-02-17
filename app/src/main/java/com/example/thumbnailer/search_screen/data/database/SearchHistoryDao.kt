package com.example.thumbnailer.search_screen.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SearchHistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSearchResult(searchResultEntity: SearchResultEntity)

    @Query("SELECT * FROM SearchResultHistory ORDER BY timestamp DESC")
    fun getSearchResultHistory(): Flow<List<SearchResultEntity>>

    @Query("DELETE FROM SearchResultHistory WHERE itemId = :id")
    suspend fun deleteSearchResultHistory(id: String)
}
