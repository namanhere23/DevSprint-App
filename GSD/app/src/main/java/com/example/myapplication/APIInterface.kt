package com.example.myapplication

import retrofit2.Response
import retrofit2.http.GET

interface APIInterface {
    // 1. A Simple GET Request
    @GET("/api?format=json")
    suspend fun getJoke(): Response<JokeModel>
}