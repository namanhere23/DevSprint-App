package com.example.ctrlcctrlv.data.api

import com.example.ctrlcctrlv.data.model.KanyeResponse
import com.example.ctrlcctrlv.data.model.RandomUserResponse
import com.example.ctrlcctrlv.data.model.YesNoResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// --- Service Interfaces ---
interface RandomUserService {
    @GET("api/")
    suspend fun getRandomUser(@Query("inc") include: String = "name,location"): RandomUserResponse
}

interface KanyeService {
    @GET("/")
    suspend fun getQuote(): KanyeResponse
}

interface YesNoService {
    @GET("api")
    suspend fun getDecision(): YesNoResponse
}

// --- Multi-Host API Client ---
object MashupApiClient {
    val randomUserApi: RandomUserService by lazy {
        Retrofit.Builder()
            .baseUrl("https://randomuser.me/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RandomUserService::class.java)
    }

    val kanyeApi: KanyeService by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.kanye.rest/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(KanyeService::class.java)
    }

    val yesNoApi: YesNoService by lazy {
        Retrofit.Builder()
            .baseUrl("https://yesno.wtf/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(YesNoService::class.java)
    }
}
