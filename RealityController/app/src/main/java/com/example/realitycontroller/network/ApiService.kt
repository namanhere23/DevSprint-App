package com.example.realitycontroller.network

import retrofit2.http.GET
import retrofit2.http.Header
import com.example.realitycontroller.model.*

interface ApiService {

    @GET("advice")
    suspend fun getAdvice(): AdviceResponse

    @GET("/")
    suspend fun getJoke(
        @Header("Accept") accept: String = "application/json"
    ): JokeResponse

    @GET("v1/images/search")
    suspend fun getDog(): List<DogResponse>

    @GET("generate_insult.php?lang=en&type=json")
    suspend fun getInsult(): InsultResponse

    @GET("api")
    suspend fun getYesNo(): YesNoResponse
}