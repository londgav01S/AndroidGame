package co.uniquindio.edu.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import co.uniquindio.edu.ui.components.AnimatedBackground
import co.uniquindio.edu.ui.theme.*

@Composable
fun HomeScreen(
    onStartGame: (String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }
    var showInstructions by remember { mutableStateOf(false) }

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
                text = "PIXEL MEMORY",
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryNeonBlue,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "QUEST",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 48.dp)
            )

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
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { 
                            name = it
                            showError = false
                        },
                        label = { Text("Player Name", color = TextPrimary) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryNeonBlue,
                            unfocusedBorderColor = TextPrimary,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        isError = showError
                    )
                    
                    if (showError) {
                        Text(
                            text = "Please enter your name",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            if (name.isBlank()) {
                                showError = true
                            } else {
                                showInstructions = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryNeonBlue
                        )
                    ) {
                        Text(
                            "PLAY NOW",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = BackgroundPrimary
                        )
                    }
                }
            }
        }

        if (showInstructions) {
            InstructionsDialog(
                onDismiss = { showInstructions = false },
                onConfirm = { 
                    showInstructions = false
                    onStartGame(name)
                }
            )
        }
    }
}

@Composable
fun InstructionsDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = BackgroundSecondary),
            border = androidx.compose.foundation.BorderStroke(2.dp, PrimaryNeonBlue)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "HOW TO PLAY",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryNeonBlue
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                InstructionItem("1", "Flip two cards to find a matching pair.")
                InstructionItem("2", "If they match, they stay up!")
                InstructionItem("3", "If they don't, they flip back after 1 second.")
                InstructionItem("4", "Match all pairs with the fewest moves possible.")
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = onConfirm,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                ) {
                    Text("READY TO QUEST!", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun InstructionItem(number: String, text: String) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = number,
            modifier = Modifier
                .size(24.dp)
                .background(AccentNeonPink, RoundedCornerShape(4.dp))
                .wrapContentSize(Alignment.Center),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            color = TextPrimary,
            fontSize = 14.sp,
            textAlign = TextAlign.Start
        )
    }
}
