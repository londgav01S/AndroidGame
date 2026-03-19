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
import androidx.navigation.toRoute
import co.uniquindio.edu.navigation.GameRoutes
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
        startDestination = GameRoutes.Home,
        enterTransition = { fadeIn() + slideInHorizontally() },
        exitTransition = { fadeOut() + slideOutHorizontally() }
    ) {
        composable<GameRoutes.Home> {
            HomeScreen(
                onStartGame = { name ->
                    viewModel.setPlayerName(name)
                    viewModel.startGame()
                    navController.navigate(GameRoutes.Game)
                }
            )
        }
        composable<GameRoutes.Game> {
            GameScreen(
                viewModel = viewModel,
                onGameOver = { isVictory ->
                    navController.navigate(GameRoutes.Result(state.playerName, state.moves, isVictory)) {
                        popUpTo(GameRoutes.Home) { inclusive = false }
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable<GameRoutes.Result> { backStackEntry ->
            val resultData = backStackEntry.toRoute<GameRoutes.Result>()
            ResultScreen(
                playerName = resultData.playerName,
                moves = resultData.moves,
                isVictory = resultData.isVictory,
                onRestart = {
                    viewModel.startGame()
                    navController.navigate(GameRoutes.Game) {
                        popUpTo(GameRoutes.Home) { inclusive = false }
                    }
                },
                onHome = {
                    navController.navigate(GameRoutes.Home) {
                        popUpTo(GameRoutes.Home) { inclusive = true }
                    }
                }
            )
        }
    }
}
