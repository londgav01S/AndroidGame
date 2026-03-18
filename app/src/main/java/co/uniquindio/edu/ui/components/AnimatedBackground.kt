package co.uniquindio.edu.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import co.uniquindio.edu.ui.theme.PrimaryNeonBlue
import co.uniquindio.edu.ui.theme.SecondaryPurple
import kotlin.random.Random

@Composable
fun AnimatedBackground() {
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    
    val particles = remember {
        List(20) {
            ParticleData(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                size = Random.nextFloat() * 10f + 5f,
                speed = Random.nextFloat() * 0.002f + 0.001f,
                color = if (Random.nextBoolean()) PrimaryNeonBlue.copy(alpha = 0.4f) else SecondaryPurple.copy(alpha = 0.4f)
            )
        }
    }

    val animValues = particles.map { particle ->
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = (5000 + Random.nextInt(5000)), easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "particle"
        )
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        animValues.forEachIndexed { index, animValue ->
            val particle = particles[index]
            val currentY = (particle.y + animValue.value) % 1.0f
            
            drawRect(
                color = particle.color,
                topLeft = Offset(particle.x * width, currentY * height),
                size = androidx.compose.ui.geometry.Size(particle.size, particle.size)
            )
        }
    }
}

data class ParticleData(
    val x: Float,
    val y: Float,
    val size: Float,
    val speed: Float,
    val color: Color
)
