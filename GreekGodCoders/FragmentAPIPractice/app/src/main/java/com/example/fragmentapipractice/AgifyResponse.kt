package com.example.fragmentapipractice

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class AgifyResponse(val age: Int, val name: String)

data class AnimalImage(val url: String)

interface AadharService {
    @GET("https://api.agify.io")
    fun getAge(@Query("name") name: String): Call<AgifyResponse>

    @GET("https://api.thecatapi.com/v1/images/search")
    fun getCat(): Call<List<AnimalImage>>
}

val retrofit1 = Retrofit.Builder()
    .baseUrl("https://api.agify.io/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val service = retrofit1.create(AadharService::class.java)
