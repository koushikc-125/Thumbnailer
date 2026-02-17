package com.example.thumbnailer.core.domain

interface Paginator<Key, Item> {
    suspend fun loadNextItems()
    fun reset()
}