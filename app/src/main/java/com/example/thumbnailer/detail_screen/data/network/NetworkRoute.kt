package com.example.thumbnailer.detail_screen.data.network

import com.example.thumbnailer.BuildConfig

object NetworkRoute {
    const val KEY = BuildConfig.YT_API_KEY
    const val CHANNEL_DETAIL = "https://youtube.googleapis.com/youtube/v3/channels"
    const val VIDEO_THUMBNAIL = "https://www.googleapis.com/youtube/v3/playlistItems"

}