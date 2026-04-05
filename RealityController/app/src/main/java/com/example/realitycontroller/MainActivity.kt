package com.example.realitycontroller

import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.realitycontroller.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // BUTTONS
        val btnHumor = findViewById<Button>(R.id.btnHumor)
        val btnWisdom = findViewById<Button>(R.id.btnWisdom)
        val btnToxic = findViewById<Button>(R.id.btnToxic)
        val btnLife = findViewById<Button>(R.id.btnLife)
        val btnFate = findViewById<Button>(R.id.btnFate)
        val btnBreak = findViewById<Button>(R.id.btnBreak)

        // OUTPUT
        val tvAdvice = findViewById<TextView>(R.id.tvAdvice)
        val tvJoke = findViewById<TextView>(R.id.tvJoke)
        val tvInsult = findViewById<TextView>(R.id.tvInsult)
        val tvFate = findViewById<TextView>(R.id.tvFate)
        val imgDog = findViewById<ImageView>(R.id.imgDog)

        // BUTTON CLICK ACTIONS

        btnHumor.setOnClickListener {
            viewModel.loadJoke()
        }

        btnWisdom.setOnClickListener {
            viewModel.loadAdvice()
        }

        btnToxic.setOnClickListener {
            viewModel.loadInsult()
        }

        btnLife.setOnClickListener {
            viewModel.loadDog()
        }

        btnFate.setOnClickListener {
            viewModel.loadFate()
        }

        btnBreak.setOnClickListener {
            viewModel.breakReality()
        }

        // OBSERVE DATA (THIS UPDATES UI)

        viewModel.joke.observe(this) {
            tvJoke.text = "😂 $it"
        }

        viewModel.advice.observe(this) {
            tvAdvice.text = "🧠 $it"
        }

        viewModel.insult.observe(this) {
            tvInsult.text = "😈 $it"
        }

        viewModel.fate.observe(this) {
            tvFate.text = "🎲 $it"
        }

        viewModel.dog.observe(this) {
            Glide.with(this).load(it).into(imgDog)
        }
    }
}