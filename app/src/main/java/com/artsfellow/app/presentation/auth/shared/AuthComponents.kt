package com.artsfellow.app.presentation.auth.shared

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.artsfellow.app.presentation.theme.FigmaRed
import com.artsfellow.app.presentation.theme.FigmaTeal
import com.artsfellow.app.presentation.theme.FigmaCyan
import com.artsfellow.app.presentation.theme.glassEffect

@Composable
fun LiveWallpaperBackground() {
    val infiniteTransition = rememberInfiniteTransition(label = "wallpaper")
    val xOffset1 by infiniteTransition.animateFloat(
        initialValue = -300f,
        targetValue = 600f,
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "x1"
    )
    val yOffset1 by infiniteTransition.animateFloat(
        initialValue = -100f,
        targetValue = 800f,
        animationSpec = infiniteRepeatable(
            animation = tween(12000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "y1"
    )
    Canvas(modifier = Modifier.fillMaxSize()) {
        translate(xOffset1, yOffset1) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(FigmaRed.copy(alpha = 0.3f), Color.Transparent),
                    radius = 700f
                ),
                radius = 700f
            )
        }
        translate(800f - xOffset1, 1000f - yOffset1) {
             drawCircle(
                 brush = Brush.radialGradient(
                     colors = listOf(FigmaTeal.copy(alpha = 0.3f), Color.Transparent),
                     radius = 800f
                 ),
                 radius = 800f
             )
        }
        translate(xOffset1 * 0.5f, 1500f - yOffset1 * 0.8f) {
             drawCircle(
                 brush = Brush.radialGradient(
                     colors = listOf(FigmaCyan.copy(alpha = 0.2f), Color.Transparent),
                     radius = 600f
                 ),
                 radius = 600f
             )
        }
    }
}

@Composable
fun GlassInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .glassEffect(cornerRadius = 12.dp, alpha = 0.05f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                )
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    textStyle = TextStyle(color = MaterialTheme.colorScheme.onBackground, fontSize = 16.sp),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }
    }
}

@Composable
fun GlassTabSelector(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .glassEffect(cornerRadius = 25.dp, alpha = 0.05f)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            val icons = listOf(
                Icons.Default.Email,
                Icons.Default.Phone,
                Icons.Default.QrCodeScanner
            )
            icons.forEachIndexed { index, icon ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(25.dp))
                        .background(if (selectedTab == index) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f) else Color.Transparent)
                        .clickable { onTabSelected(index) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (selectedTab == index) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
