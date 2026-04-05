package com.example.myapplication

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://geek-jokes.sameerkumar.website/"

    val api: APIInterface by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Translates JSON to Kotlin
            .build()
            .create(APIInterface::class.java)
    }
}