package com.example.newsmvicore.data.dto

import com.example.newsmvicore.data.model.NewsItem

data class ArticleDto(
    val source: SourceDto,
    val author: String,
    val title: String,
    val description: String,
    val url: String,
    val urlToImage: String,
    val publishedAt: String,
    val content: String
)

fun ArticleDto.toNewsItem(): NewsItem =
    NewsItem(
        source = source,
        author = author,
        title = title,
        description = description,
        url = url,
        urlToImage = urlToImage,
        publishedAt = publishedAt,
        content = content
    )