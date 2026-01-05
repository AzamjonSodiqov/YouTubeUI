package com.example.youtubeui.data

data class FeedItem(
    val thumbnailImg: Int,
    val channelImg: Int,
    val videoTitle: String,
    val channelName: String,
    val viewsCount: Int,
    val postedHours: String,
    val videoDuration: String
)
