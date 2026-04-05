package com.example.app_event.model

data class Pokemon(
    val name: String?,
    val image: String?          // Example: Rick & Morty "image" field
) {
    val imageUrl: String?
        get() = image
}