package com.example.realitycontroller.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.example.realitycontroller.repository.ApiRepository

class MainViewModel : ViewModel() {

    // Repository
    private val repo = ApiRepository()

    // LiveData (UI will observe these)
    val advice = MutableLiveData<String>()
    val joke = MutableLiveData<String>()
    val dog = MutableLiveData<String>()
    val insult = MutableLiveData<String>()
    val fate = MutableLiveData<String>()

    // FUNCTIONS

    fun loadAdvice() {
        viewModelScope.launch {
            try {
                advice.value = repo.getAdvice().slip.advice
            } catch (e: Exception) {
                advice.value = "Error loading advice"
            }
        }
    }

    fun loadJoke() {
        viewModelScope.launch {
            try {
                joke.value = repo.getJoke().joke
            } catch (e: Exception) {
                joke.value = "Error loading joke"
            }
        }
    }

    fun loadDog() {
        viewModelScope.launch {
            try {
                dog.value = repo.getDog().url
            } catch (e: Exception) {
                dog.value = ""
            }
        }
    }

    fun loadInsult() {
        viewModelScope.launch {
            try {
                insult.value = repo.getInsult().insult
            } catch (e: Exception) {
                insult.value = "Error loading insult"
            }
        }
    }

    fun loadFate() {
        viewModelScope.launch {
            try {
                fate.value = repo.getYesNo().answer
            } catch (e: Exception) {
                fate.value = "Error"
            }
        }
    }

    fun breakReality() {
        loadAdvice()
        loadJoke()
        loadDog()
        loadInsult()
        loadFate()
    }
}