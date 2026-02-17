package com.example.thumbnailer.core.domain

data class PaginatedData<T>(
    val items: List<T>,
    val nextPageToken: String?
)
