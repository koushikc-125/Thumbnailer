package com.example.thumbnailer.search_screen.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [SearchResultEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SearchHistoryDatabase: RoomDatabase() {
    abstract fun searchHistoryDao(): SearchHistoryDao

    companion object {
        const val DB_NAME = "searchHistory.db"
    }
}