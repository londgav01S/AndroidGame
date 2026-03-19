package co.uniquindio.edu.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.uniquindio.edu.model.CardModel
import co.uniquindio.edu.ui.components.AnimatedBackground
import co.uniquindio.edu.ui.theme.*
import co.uniquindio.edu.viewmodel.GameViewModel
import kotlinx.coroutines.delay

@Composable
fun GameScreen(
    viewModel: GameViewModel,
    onGameOver: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    var showGameOverOverlay by remember { mutableStateOf(false) }

    LaunchedEffect(state.isGameOver) {
        if (state.isGameOver) {
            onGameOver(true)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPrimary)
    ) {
        AnimatedBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    if (!state.isGameOver) {
                        showGameOverOverlay = true
                    } else {
                        onBack()
                    }
                }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = PrimaryNeonBlue
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "PLAYER: ${state.playerName.uppercase()}",
                        color = TextSecondary,
                        style = MaterialTheme.typography.labelSmall
                    )
                    Text(
                        text = "MOVES: ${state.moves}",
                        color = PrimaryNeonBlue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
            }

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(state.cards) { card ->
                        MemoryCard(
                            card = card,
                            onClick = { viewModel.onCardClicked(card) }
                        )
                    }
                }
            }
        }

        // Game Over Overlay for exiting early
        if (showGameOverOverlay) {
            LaunchedEffect(Unit) {
                delay(2000)
                onGameOver(false)
            }
            
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.8f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "GAME OVER",
                        fontSize = 48.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = ErrorRed
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "QUITTING MISSION...",
                        fontSize = 18.sp,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    CircularProgressIndicator(color = PrimaryNeonBlue)
                }
            }
        }
    }
}

@Composable
fun MemoryCard(
    card: CardModel,
    onClick: () -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (card.isFlipped || card.isMatched) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "cardFlip"
    )

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .clickable(enabled = !card.isFlipped && !card.isMatched) { onClick() }
    ) {
        if (rotation <= 90f) {
            // Card Back
            Card(
                modifier = Modifier.fillMaxSize(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BackgroundSecondary
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                        .background(PrimaryNeonBlue.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("?", color = PrimaryNeonBlue, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            // Card Front
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (card.isMatched) SuccessGreen.copy(alpha = 0.2f) else BackgroundSecondary
                ),
                border = if (card.isMatched) {
                    androidx.compose.foundation.BorderStroke(2.dp, SuccessGreen)
                } else {
                    androidx.compose.foundation.BorderStroke(2.dp, SecondaryPurple)
                },
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = getEmoji(card.value),
                        fontSize = 32.sp
                    )
                }
            }
        }
    }
}

fun getEmoji(value: Int): String {
    return when (value) {
        1 -> "👾"
        2 -> "🕹️"
        3 -> "🚀"
        4 -> "💎"
        5 -> "🌟"
        6 -> "👻"
        7 -> "🍄"
        8 -> "🔥"
        else -> "❓"
    }
}
