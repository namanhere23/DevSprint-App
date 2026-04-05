package com.example.app_event.api

import com.example.app_event.model.Joke
import com.example.app_event.model.Pokemon
import com.example.app_event.model.SpaceImage
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    // Kanye Rest API
    @GET("/")    // Root path
    suspend fun getJoke(): Response<Joke>

    // Rick & Morty API
    @GET("character/1") // Example character
    suspend fun getPokemon(): Response<Pokemon>

    // Spaceflight News API
    @GET("articles/") // Latest articles
    suspend fun getSpaceImage(): Response<SpaceImage>
}