package com.example.newsmvicore.data.model

import com.example.newsmvicore.data.dto.SourceDto

data class NewsItem(
    val source: SourceDto,
    val author: String,
    val title: String,
    val description: String,
    val url: String,
    val urlToImage: String,
    val publishedAt: String,
    val content: String
)