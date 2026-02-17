package com.example.thumbnailer.search_screen.data.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase


class DataBaseFactory(
    private val context: Context,
) {
    fun create(): RoomDatabase.Builder<SearchHistoryDatabase> {
        val appContext = context.applicationContext
        val dbFile = appContext.getDatabasePath(SearchHistoryDatabase.DB_NAME)

        return Room.databaseBuilder(appContext, dbFile.absolutePath)
    }
}