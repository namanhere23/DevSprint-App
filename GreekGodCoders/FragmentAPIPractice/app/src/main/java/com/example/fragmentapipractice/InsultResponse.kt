package com.example.fragmentapipractice

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class InsultResponse(
    val insult: String
)

interface InsultApi {
    @GET("generate_insult.php?lang=en&type=json")
    fun getInsult(): Call<InsultResponse>
}

val retrofit = Retrofit.Builder()
    .baseUrl("https://evilinsult.com/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val api = retrofit.create(InsultApi::class.java)