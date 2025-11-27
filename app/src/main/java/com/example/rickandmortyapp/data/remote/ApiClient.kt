package com.example.rickandmortyapp.data.remote

object ApiClient {
    val apiService: RickAndMortyApiService by lazy {
        RetrofitClient.createService(RickAndMortyApiService::class.java)
    }
}