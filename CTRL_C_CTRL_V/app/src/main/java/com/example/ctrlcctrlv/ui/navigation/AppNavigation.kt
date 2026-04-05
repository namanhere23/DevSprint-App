package com.example.ctrlcctrlv.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ctrlcctrlv.ui.screens.DiscoverScreen
import com.example.ctrlcctrlv.ui.screens.MatchesScreen
import com.example.ctrlcctrlv.ui.viewmodels.MatchViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    // Singleton viewmodel across the 2 pages
    val sharedViewModel: MatchViewModel = viewModel()

    NavHost(navController = navController, startDestination = "discover") {
        composable("discover") {
            DiscoverScreen(
                viewModel = sharedViewModel,
                onNavigateToMatches = { navController.navigate("matches") }
            )
        }
        
        composable("matches") {
            MatchesScreen(
                viewModel = sharedViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
