package com.example.thumbnailer.search_screen.data.database

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "SearchResultHistory",
    indices = [
        Index(value = ["timestamp"], name = "idx_timestamp"),
    ]
)
data class SearchResultEntity(
    @PrimaryKey
    val itemId: String,
    val title: String,
    val profileUrl: String,
    val timestamp: Long = System.currentTimeMillis()
)