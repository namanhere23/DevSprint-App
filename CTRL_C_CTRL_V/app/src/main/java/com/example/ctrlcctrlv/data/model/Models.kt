package com.example.ctrlcctrlv.data.model

import com.google.gson.annotations.SerializedName

// --- Random User API ---
data class RandomUserResponse(
    @SerializedName("results") val results: List<RandomUser>
)
data class RandomUser(
    @SerializedName("name") val name: UserName,
    @SerializedName("location") val location: UserLocation
)
data class UserName(
    @SerializedName("first") val first: String,
    @SerializedName("last") val last: String
)
data class UserLocation(
    @SerializedName("country") val country: String
)

// --- Kanye Rest API ---
data class KanyeResponse(
    @SerializedName("quote") val quote: String
)

// --- Yes No API ---
data class YesNoResponse(
    @SerializedName("answer") val answer: String,
    @SerializedName("forced") val forced: Boolean,
    @SerializedName("image") val image: String
)

// --- Domain Models ---
data class RobotProfile(
    val id: String,
    val name: String,
    val location: String,
    val avatarUrl: String,
    val bio: String
)

data class InteractionResult(
    val isMatch: Boolean,
    val reactionGifUrl: String
)
