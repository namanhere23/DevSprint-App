package com.example.fragmentapipractice

import android.content.Intent
import android.os.Bundle
import android.view.animation.BounceInterpolator
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET



class MainActivity : AppCompatActivity() {

    private lateinit var insultTextView: TextView
    private lateinit var bounceButton: Button
    private var clickCount = 0
    private val totalClicksRequired = 5


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        insultTextView = findViewById(R.id.insultTextView)
        bounceButton = findViewById(R.id.bounceButton)

        bounceButton.setOnClickListener {
            clickCount++

            if (clickCount < totalClicksRequired) {

                runBounceAnimation()
                fetchAndShowInsult()
            }
            else {

                navigateToAadharPage()
            }
        }
    }

    private fun runBounceAnimation() {

        bounceButton.animate()
            .translationY(-250f)
            .setDuration(200)
            .withEndAction {
                bounceButton.animate()
                    .translationY(0f)
                    .setDuration(500)
                    .setInterpolator(BounceInterpolator())
                    .start()
            }
            .start()
    }

    private fun fetchAndShowInsult() {
        api.getInsult().enqueue(object : Callback<InsultResponse> {
            override fun onResponse(call: Call<InsultResponse>, response: Response<InsultResponse>) {
                if (response.isSuccessful) {
                    val insult = response.body()?.insult ?: "Incompetent fool."
                    insultTextView.text = "Try Again ($clickCount/$totalClicksRequired): $insult"
                }
            }
            override fun onFailure(call: Call<InsultResponse>, t: Throwable) {
                insultTextView.text = "Try Again: Even the API hates you."
            }
        })
    }

    private fun navigateToAadharPage() {
        val intent = Intent(this, AadharActivity::class.java)
        startActivity(intent)
        finish()

    }
}