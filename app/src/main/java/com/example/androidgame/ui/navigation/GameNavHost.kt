package com.example.androidgame.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidgame.ui.screens.GameScreen
import com.example.androidgame.ui.screens.ResultScreen
import com.example.androidgame.ui.screens.StartScreen
import com.example.androidgame.viewmodel.GameViewModel

@Composable
fun GameNavHost() {
    val navController = rememberNavController()
    // Shared ViewModel across screens
    val gameViewModel: GameViewModel = viewModel()

    NavHost(navController = navController, startDestination = "start") {
        composable("start") {
            StartScreen(
                viewModel = gameViewModel,
                onNavigateToGame = { navController.navigate("game") }
            )
        }
        composable("game") {
            GameScreen(
                viewModel = gameViewModel,
                onNavigateToResults = { 
                    navController.navigate("result") {
                        popUpTo("start") { inclusive = false }
                    } 
                }
            )
        }
        composable("result") {
            ResultScreen(
                viewModel = gameViewModel,
                onPlayAgain = {
                    gameViewModel.initGame()
                    navController.popBackStack("start", inclusive = false)
                }
            )
        }
    }
}
