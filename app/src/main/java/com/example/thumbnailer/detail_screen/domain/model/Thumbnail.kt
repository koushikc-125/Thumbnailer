package com.example.thumbnailer.detail_screen.domain.model

data class Thumbnail(
    val id: String,
    val publishAt: String,
    val channelId: String,
    val title: String,
    val url: String? = null
)