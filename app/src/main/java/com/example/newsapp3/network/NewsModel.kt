package com.example.newsapp3.network

data class NewsModel(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)