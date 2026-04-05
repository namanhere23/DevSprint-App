package com.example.realitycontroller.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private val adviceRetrofit = Retrofit.Builder()
        .baseUrl("https://api.adviceslip.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val jokeRetrofit = Retrofit.Builder()
        .baseUrl("https://icanhazdadjoke.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val dogRetrofit = Retrofit.Builder()
        .baseUrl("https://api.thedogapi.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val insultRetrofit = Retrofit.Builder()
        .baseUrl("https://evilinsult.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val yesNoRetrofit = Retrofit.Builder()
        .baseUrl("https://yesno.wtf/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val adviceApi: ApiService = adviceRetrofit.create(ApiService::class.java)
    val jokeApi: ApiService = jokeRetrofit.create(ApiService::class.java)
    val dogApi: ApiService = dogRetrofit.create(ApiService::class.java)
    val insultApi: ApiService = insultRetrofit.create(ApiService::class.java)
    val yesNoApi: ApiService = yesNoRetrofit.create(ApiService::class.java)
}