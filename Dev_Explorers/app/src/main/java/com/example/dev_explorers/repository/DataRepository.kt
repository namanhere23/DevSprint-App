package com.example.app_event.repository

import com.example.app_event.api.ApiClient
import com.example.app_event.model.Joke
import com.example.app_event.model.Pokemon
import com.example.app_event.model.SpaceImage
import retrofit2.Response

class DataRepository {

    suspend fun getJoke(): Response<Joke> = ApiClient.jokeApi.getJoke()

    suspend fun getPokemon(): Response<Pokemon> = ApiClient.pokemonApi.getPokemon()

    suspend fun getSpace(): Response<SpaceImage> = ApiClient.spaceApi.getSpaceImage()
}