package com.example.androidgame.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.androidgame.viewmodel.GameViewModel

@Composable
fun StartScreen(
    viewModel: GameViewModel,
    onNavigateToGame: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Memory Game",
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Encuentra todos los pares de cartas ocultas en el tablero de 4x4. Usa la menor cantidad de intentos posibles.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = state.playerName,
            onValueChange = { viewModel.setPlayerName(it) },
            label = { Text("Tu Nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onNavigateToGame,
            enabled = state.playerName.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
            .height(50.dp)
        ) {
            Text("Jugar", style = MaterialTheme.typography.titleMedium)
        }
    }
}
