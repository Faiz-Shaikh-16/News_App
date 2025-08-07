package com.example.newsapp3.viewModels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp3.network.NewsModel
import com.example.newsapp3.repo.Repo
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel(){

    val res = mutableStateOf<NewsModel?>(null)
    val loading = mutableStateOf(false)

    val repo = Repo()

    init {
        fetchData()
    }

    @OptIn(DelicateCoroutinesApi::class)
    fun fetchData(){
        loading.value = true
        viewModelScope.launch(Dispatchers.IO) {
           res.value =  repo.fetchNewsFromApi().body()

            loading.value = false

        }


    }
}