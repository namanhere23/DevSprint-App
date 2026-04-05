package com.example.ctrlcctrlv.ui.screens

import android.os.Build.VERSION.SDK_INT
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import com.example.ctrlcctrlv.ui.theme.BrandPrimary
import com.example.ctrlcctrlv.ui.theme.BrandSecondary
import com.example.ctrlcctrlv.ui.theme.CardBackground
import com.example.ctrlcctrlv.ui.theme.DarkBackground
import com.example.ctrlcctrlv.ui.viewmodels.MatchViewModel

@Composable
fun DiscoverScreen(
    viewModel: MatchViewModel,
    onNavigateToMatches: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val imageLoader = ImageLoader.Builder(context)
        .components {
            if (SDK_INT >= 28) {
                add(ImageDecoderDecoder.Factory())
            } else {
                add(GifDecoder.Factory())
            }
        }
        .build()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- Top Bar ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "BotTinder",
                color = BrandPrimary,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            )
            
            Button(
                onClick = onNavigateToMatches,
                colors = ButtonDefaults.buttonColors(containerColor = BrandSecondary),
            ) {
                Text("My Matches", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- Interaction Reaction Overlay or Card ---
        val reaction = uiState.latestInteraction
        if (reaction != null) {
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                colors = CardDefaults.cardColors(containerColor = CardBackground),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if(reaction.isMatch) "IT'S A MATCH!" else "REJECTED!",
                        color = if(reaction.isMatch) BrandSecondary else BrandPrimary,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Black
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    val imageRequest = ImageRequest.Builder(context)
                        .data(reaction.reactionGifUrl)
                        .crossfade(true)
                        .build()
                        
                    AsyncImage(
                        model = imageRequest,
                        imageLoader = imageLoader,
                        contentDescription = "Reaction GIF",
                        modifier = Modifier.size(250.dp).clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    Button(
                        onClick = { viewModel.clearInteraction() },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPrimary)
                    ) {
                        Text("Find Next Bot", color = Color.White)
                    }
                }
            }
        } else {
            // --- Discover Match Card ---
            val robot = uiState.currentDiscovery
            if (robot == null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = BrandSecondary)
                }
            } else {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .border(
                            2.dp,
                            Brush.linearGradient(listOf(BrandPrimary, BrandSecondary)),
                            RoundedCornerShape(20.dp)
                        ),
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(16.dp))
                        // Robot Avatar (Robohash)
                        AsyncImage(
                            model = robot.avatarUrl,
                            contentDescription = "Robot Avatar",
                            modifier = Modifier
                                .size(200.dp)
                                .clip(CircleShape)
                                .background(DarkBackground)
                                .border(4.dp, BrandSecondary, CircleShape)
                        )
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Identity (Random User)
                        Text(
                            text = robot.name,
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "From: ${robot.location}",
                            color = BrandSecondary,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        
                        Spacer(modifier = Modifier.weight(1f))
                        
                        // Bio (Kanye Rest)
                        Text(
                            text = "\"${robot.bio}\"",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 18.sp,
                            fontStyle = FontStyle.Italic,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                        Text(
                            text = "- Life Motto",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        
                        Spacer(modifier = Modifier.weight(1f))
                        
                        // Yes/No Connector
                        Button(
                            onClick = { viewModel.attemptConnection() },
                            modifier = Modifier.fillMaxWidth().height(60.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BrandPrimary)
                        ) {
                            Text("INITIATE CONNECTION", fontSize = 18.sp, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }
}
