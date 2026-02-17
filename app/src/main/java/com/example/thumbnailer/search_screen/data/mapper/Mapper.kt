package com.example.thumbnailer.search_screen.data.mapper

import com.example.thumbnailer.search_screen.data.database.SearchResultEntity
import com.example.thumbnailer.search_screen.data.dto.SearchResultItem
import com.example.thumbnailer.search_screen.domain.model.SearchResult

fun SearchResultItem.toDomain(): SearchResult {
    return SearchResult(
        itemId = id.channelId,
        title = snippet.title,
        profileUrl = snippet.thumbnail.high.url
    )
}


fun SearchResult.toData(): SearchResultEntity {
    return SearchResultEntity(
        itemId = itemId,
        title = title,
        profileUrl = profileUrl
    )
}

fun SearchResultEntity.toDomain(): SearchResult {
    return SearchResult(
        itemId = itemId,
        title = title,
        profileUrl = profileUrl
    )
}