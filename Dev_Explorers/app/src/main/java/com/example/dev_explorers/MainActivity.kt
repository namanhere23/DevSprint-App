package com.example.app_event.ui

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.app_event.R
import com.example.app_event.repository.DataRepository
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var repository: DataRepository

    private lateinit var jokeText: TextView
    private lateinit var pokemonText: TextView
    private lateinit var spaceTitle: TextView
    private lateinit var spaceImage: ImageView
    private lateinit var btnJoke: Button
    private lateinit var btnPokemon: Button
    private lateinit var btnSpace: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        repository = DataRepository()

        // Bind views
        jokeText = findViewById(R.id.jokeText)
        pokemonText = findViewById(R.id.pokemonText)
        spaceTitle = findViewById(R.id.spaceTitle)
        spaceImage = findViewById(R.id.spaceImage)
        btnJoke = findViewById(R.id.btnJoke)
        btnPokemon = findViewById(R.id.btnPokemon)
        btnSpace = findViewById(R.id.btnSpace)

        // Joke Button
        btnJoke.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val response = repository.getJoke()
                    if (response.isSuccessful && response.body() != null) {
                        jokeText.text = response.body()!!.quote
                    } else {
                        jokeText.text = "Error fetching joke: ${response.code()}"
                    }
                } catch (e: Exception) {
                    jokeText.text = "Error: ${e.message}"
                }
            }
        }

        // Pokemon Button
        btnPokemon.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val response = repository.getPokemon()
                    if (response.isSuccessful && response.body() != null) {
                        val pokemon = response.body()!!
                        pokemonText.text = pokemon.name
                        Glide.with(this@MainActivity)
                            .load(pokemon.imageUrl)
                            .into(spaceImage) // reuse spaceImage
                    } else {
                        pokemonText.text = "Error fetching Pokemon: ${response.code()}"
                    }
                } catch (e: Exception) {
                    pokemonText.text = "Error: ${e.message}"
                }
            }
        }

        // Space Button
        btnSpace.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val response = repository.getSpace()
                    if (response.isSuccessful && response.body() != null) {
                        val space = response.body()!!
                        spaceTitle.text = space.title
                        Glide.with(this@MainActivity)
                            .load(space.imageUrl)
                            .into(spaceImage)
                    } else {
                        spaceTitle.text = "Error fetching space: ${response.code()}"
                    }
                } catch (e: Exception) {
                    spaceTitle.text = "Error: ${e.message}"
                }
            }
        }
    }
}