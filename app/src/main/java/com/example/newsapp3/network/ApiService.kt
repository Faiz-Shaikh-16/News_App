package com.example.newsapp3.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    //https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=b00e7177ae4f4ea4a69e0c7cbb9a6ef0

    @GET("top-headlines")  //endpoint
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("category") category: String = "business",
        @Query("apiKey") apiKey: String = "b00e7177ae4f4ea4a69e0c7cbb9a6ef0"
    ): Response<NewsModel>

}