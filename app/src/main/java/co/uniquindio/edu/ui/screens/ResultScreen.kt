package co.uniquindio.edu.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.uniquindio.edu.ui.components.AnimatedBackground
import co.uniquindio.edu.ui.theme.*

@Composable
fun ResultScreen(
    playerName: String,
    moves: Int,
    isVictory: Boolean,
    onRestart: () -> Unit,
    onHome: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPrimary)
    ) {
        AnimatedBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = if (isVictory) "VICTORY!" else "GAME OVER",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = if (isVictory) SuccessGreen else ErrorRed,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (isVictory) "WELL DONE, ${playerName.uppercase()}!" else "MISSION FAILED, ${playerName.uppercase()}!",
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(32.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TOTAL MOVES",
                        fontSize = 14.sp,
                        color = PrimaryNeonBlue
                    )
                    Text(
                        text = moves.toString(),
                        fontSize = 64.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = onRestart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryNeonBlue),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = if (isVictory) "PLAY AGAIN" else "TRY AGAIN",
                    fontWeight = FontWeight.Bold,
                    color = BackgroundPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, SecondaryPurple),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("BACK TO HOME", fontWeight = FontWeight.Bold, color = SecondaryPurple)
            }
        }
    }
}
