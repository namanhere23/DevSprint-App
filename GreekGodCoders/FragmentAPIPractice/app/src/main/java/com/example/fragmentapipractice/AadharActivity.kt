package com.example.fragmentapipractice

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide // Add Glide to your build.gradle
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

class AadharActivity : AppCompatActivity() {

    private lateinit var aadharCard: View
    private lateinit var nameInput: EditText
    private lateinit var identityImage: ImageView
    private lateinit var displayName: TextView
    private lateinit var displayAge: TextView
    private lateinit var finalInsult: TextView



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aadhar)

        aadharCard = findViewById(R.id.aadharCard)
        nameInput = findViewById(R.id.nameInput)
        identityImage = findViewById(R.id.identityImage)
        displayName = findViewById(R.id.displayName)
        displayAge = findViewById(R.id.displayAge)
        finalInsult = findViewById(R.id.finalInsult)

        findViewById<Button>(R.id.generateButton).setOnClickListener {
            val name = nameInput.text.toString()
            if (name.isNotEmpty()) {
                generateIdentity(name)
            }
            else {
                Toast.makeText(this, "Enter a name, you NPC", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun generateIdentity(name: String) {
        // 1. Fetch Age
        service.getAge(name).enqueue(object : Callback<AgifyResponse> {
            override fun onResponse(call: Call<AgifyResponse>, response: Response<AgifyResponse>) {
                val age = response.body()?.age ?: 99
                displayAge.text = "Age: $age"
                displayName.text = "Name: $name"
                finalInsult.visibility = View.VISIBLE

                finalInsult.text = "Official Note: \"Warning: High levels of shedding detected in user's DNA. Our AI determined that your face is 90% fur and 10% bad decisions. We've categorized your species as 'Highly Endangered Embarrassment.' Please do not lick the screen.\""

                fetchImage()
            }
            override fun onFailure(call: Call<AgifyResponse>, t: Throwable) {
                Log.d("AADHAR","Error",t)
            }
        })
    }

    private fun fetchImage() {
        service.getCat().enqueue(object : Callback<List<AnimalImage>> {
            override fun onResponse(call: Call<List<AnimalImage>>, response: Response<List<AnimalImage>>) {
                val imageUrl = response.body()?.firstOrNull()?.url
                Glide.with(this@AadharActivity).load(imageUrl).into(identityImage)

                // Show the card once everything is loaded
                aadharCard.visibility = View.VISIBLE
            }
            override fun onFailure(call: Call<List<AnimalImage>>, t: Throwable) {
                Log.d("AADHAR","Error",t)
            }
        })
    }
}