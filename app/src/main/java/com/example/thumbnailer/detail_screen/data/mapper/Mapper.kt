package com.example.thumbnailer.detail_screen.data.mapper

import com.example.thumbnailer.detail_screen.data.dto.channel.ChannelDetailItem
import com.example.thumbnailer.detail_screen.data.dto.video.VideoThumbnailItem
import com.example.thumbnailer.detail_screen.domain.model.Channel
import com.example.thumbnailer.detail_screen.domain.model.Thumbnail

fun ChannelDetailItem.toDomain(): Channel {
    return Channel(
        id = id,
        title = snippet.title,
        description = snippet.description,
        handle = snippet.customUrl,
        publishedAt = snippet.publishedAt,
        profileUrl = snippet.thumbnail.high.url,
        country = snippet.country,
        viewCount = statistics.viewCount,
        subscriberCount = statistics.subscriberCount,
        videoCount = statistics.videoCount,
        keywords = brandingSettings.channel.keywords,
        bannerUrl = brandingSettings.image.url
    )
}

fun VideoThumbnailItem.toDomain(): Thumbnail{
    return Thumbnail(
        id = id,
        publishAt = snippet.publishedAt,
        channelId = snippet.channelId,
        title = snippet.title,
        url = snippet.thumbnails.maxQ?.url
    )
}