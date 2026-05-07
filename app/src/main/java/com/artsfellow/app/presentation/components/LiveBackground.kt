package com.artsfellow.app.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.artsfellow.app.presentation.theme.*
import kotlin.math.sin

@Composable
fun LiveBackground(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "LiveBackground")
    
    // Animation drivers for shifting orbs
    val phaseState = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(15000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "OrbPhase"
    )
    val phase = phaseState.value

    val colorScheme = MaterialTheme.colorScheme
    val isDark = isSystemInDarkTheme()
    
    // Background colors based on theme
    val bgColor: Color = colorScheme.background
    val primaryColor: Color = colorScheme.primary
    val secondaryColor: Color = colorScheme.secondary

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // Background subtle gradient
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(primaryColor.copy(alpha = if (isDark) 0.05f else 0.1f), bgColor),
                    startY = 0f,
                    endY = height
                )
            )

            // Dynamic Orbs
            drawOrb(
                center = Offset(
                    x = width * (0.3f + 0.1f * sin(phase.toDouble()).toFloat()),
                    y = height * (0.4f + 0.15f * sin((phase + 1f).toDouble()).toFloat())
                ),
                radius = width * 0.8f,
                color = secondaryColor.copy(alpha = if (isDark) 0.05f else 0.1f)
            )

            drawOrb(
                center = Offset(
                    x = width * (0.7f + 0.15f * sin((phase + 2f).toDouble()).toFloat()),
                    y = height * (0.7f + 0.1f * sin((phase + 3f).toDouble()).toFloat())
                ),
                radius = width * 0.7f,
                color = primaryColor.copy(alpha = if (isDark) 0.05f else 0.1f)
            )

            drawOrb(
                center = Offset(
                    x = width * (0.5f + 0.12f * sin((phase * 0.5f).toDouble()).toFloat()),
                    y = height * (0.2f + 0.08f * sin((phase * 1.5f).toDouble()).toFloat())
                ),
                radius = width * 0.6f,
                color = secondaryColor.copy(alpha = if (isDark) 0.03f else 0.08f)
            )
        }
    }
}

private fun DrawScope.drawOrb(center: Offset, radius: Float, color: Color) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(color, Color.Transparent),
            center = center,
            radius = radius
        ),
        center = center,
        radius = radius
    )
}
