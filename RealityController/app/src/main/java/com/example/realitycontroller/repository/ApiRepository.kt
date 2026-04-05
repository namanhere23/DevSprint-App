package com.example.realitycontroller.repository

import com.example.realitycontroller.network.RetrofitClient

class ApiRepository {

    suspend fun getAdvice() =
        RetrofitClient.adviceApi.getAdvice()

    suspend fun getJoke() =
        RetrofitClient.jokeApi.getJoke()

    suspend fun getDog() =
        RetrofitClient.dogApi.getDog()[0]

    suspend fun getInsult() =
        RetrofitClient.insultApi.getInsult()

    suspend fun getYesNo() =
        RetrofitClient.yesNoApi.getYesNo()
}