package com.example.ctrlcctrlv.data.repository

import com.example.ctrlcctrlv.data.api.MashupApiClient
import com.example.ctrlcctrlv.data.model.InteractionResult
import com.example.ctrlcctrlv.data.model.RobotProfile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.util.UUID

class MatchRepository {
    private val randomUserApi = MashupApiClient.randomUserApi
    private val kanyeApi = MashupApiClient.kanyeApi
    private val yesNoApi = MashupApiClient.yesNoApi

    suspend fun discoverNewRobot(): RobotProfile? = withContext(Dispatchers.IO) {
        try {
            Timber.d("Drafting a new intergalactic match...")
            
            // 1. Fetch Random Identity
            val userResponse = randomUserApi.getRandomUser()
            val result = userResponse.results.first()
            val fullName = "${result.name.first} ${result.name.last}"
            
            // 2. Derive Avatar using Robohash API organically
            // We use Set 3 (Robots) or Set 1 (General Bots)
            val avatarUrl = "https://robohash.org/${fullName.replace(" ", "")}?set=set1"
            
            // 3. Fetch Bio from Kanye Rest API
            val kanyeResponse = kanyeApi.getQuote()
            val bio = kanyeResponse.quote

            RobotProfile(
                id = UUID.randomUUID().toString(),
                name = fullName,
                location = result.location.country,
                avatarUrl = avatarUrl,
                bio = bio
            )
        } catch (e: Exception) {
            Timber.e(e, "Error finding a robot match")
            null
        }
    }

    suspend fun connectWithRobot(): InteractionResult? = withContext(Dispatchers.IO) {
        try {
            // 4. Fetch Reaction GIF and choice from Yes/No API
            val yesNoResponse = yesNoApi.getDecision()
            InteractionResult(
                isMatch = yesNoResponse.answer.equals("yes", ignoreCase = true),
                reactionGifUrl = yesNoResponse.image
            )
        } catch (e: Exception) {
            Timber.e(e, "Error reaching Yes/No match service")
            null
        }
    }
}
