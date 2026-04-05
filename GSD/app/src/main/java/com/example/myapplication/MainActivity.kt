package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.progressindicator.CircularProgressIndicator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var jokeTextView: TextView
    private lateinit var getJokeButton: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        jokeTextView = findViewById(R.id.jokeTextView)
        getJokeButton = findViewById(R.id.getJokeButton)

        getJokeButton.setOnClickListener {
            fetchJoke()
        }
    }



    fun fetchJoke() {

        getJokeButton.isEnabled = false
        jokeTextView.text = "Fetching joke..."

        // Show the loader
        val loadingIndicator = findViewById<CircularProgressIndicator>(R.id.loadingIndicator)
        loadingIndicator.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                // Switch to IO dispatcher ONLY for the network call
                val response = withContext(Dispatchers.IO) {
                    RetrofitClient.api.getJoke()
                }

                // Validate the Response (Back on the Main thread automatically)
                if (response.isSuccessful && response.body() != null) {
                    val joke = response.body()!!.joke
                    jokeTextView.text = joke
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Server Error: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                    jokeTextView.text = "Failed to load joke."
                }

                animateTextReveal()

            } catch (e: Exception) {
                e.printStackTrace()
                // Handle Network Failures
                Toast.makeText(
                    this@MainActivity,
                    "Something went wrong. Check internet.",
                    Toast.LENGTH_SHORT
                ).show()
                jokeTextView.text = "Network error."

            } finally {
                // Re-enable the button whether the call succeeded or failed
                getJokeButton.isEnabled = true
                // Hide the loader
                loadingIndicator.visibility = View.GONE
            }
        }
    }

    private fun animateTextReveal() {
        // Start fully transparent and slightly pushed down
        jokeTextView.alpha = 0f
        jokeTextView.translationY = 20f

        // Animate to fully visible and in its normal position
        jokeTextView.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(400) // 400 milliseconds
            .start()
    }
}