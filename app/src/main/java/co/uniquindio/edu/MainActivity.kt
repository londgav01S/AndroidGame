package co.uniquindio.edu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import co.uniquindio.edu.ui.screens.GameScreen
import co.uniquindio.edu.ui.screens.HomeScreen
import co.uniquindio.edu.ui.screens.ResultScreen
import co.uniquindio.edu.ui.theme.BackgroundPrimary
import co.uniquindio.edu.ui.theme.PixelMemoryTheme
import co.uniquindio.edu.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PixelMemoryTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundPrimary
                ) {
                    MemoryGameApp()
                }
            }
        }
    }
}

@Composable
fun MemoryGameApp() {
    val navController = rememberNavController()
    val viewModel: GameViewModel = viewModel()
    val state by viewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "home",
        enterTransition = { fadeIn() + slideInHorizontally() },
        exitTransition = { fadeOut() + slideOutHorizontally() }
    ) {
        composable("home") {
            HomeScreen(
                onStartGame = { name ->
                    viewModel.setPlayerName(name)
                    viewModel.startGame()
                    navController.navigate("game")
                }
            )
        }
        composable("game") {
            GameScreen(
                viewModel = viewModel,
                onGameOver = {
                    navController.navigate("result")
                }
            )
        }
        composable("result") {
            ResultScreen(
                playerName = state.playerName,
                moves = state.moves,
                onRestart = {
                    viewModel.startGame()
                    navController.navigate("game") {
                        popUpTo("home") { inclusive = false }
                    }
                },
                onHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}
