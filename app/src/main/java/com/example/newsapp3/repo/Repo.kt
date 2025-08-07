package com.example.newsapp3.repo

import com.example.newsapp3.network.NewsModel
import com.example.newsapp3.network.RetrofitClient
import retrofit2.Response

class Repo {

    suspend fun fetchNewsFromApi() : Response<NewsModel>{
        return RetrofitClient.retrofit.getTopHeadlines()
    }
}