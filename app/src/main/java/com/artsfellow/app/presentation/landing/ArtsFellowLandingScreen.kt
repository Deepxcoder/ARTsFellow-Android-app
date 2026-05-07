package com.artsfellow.app.presentation.landing

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.statusBarsPadding

/**
 * ArtsFellow Landing Screen - Premium Jetpack Compose Implementation.
 * Features: Infinite Marquee, Animated Lava Lamp Background, Floating 3D Art Pieces.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ArtsFellowLandingScreen(
    onNavigateToSignUp: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    // Theme Tokens
    val backgroundColor = MaterialTheme.colorScheme.background
    val textColor = MaterialTheme.colorScheme.onBackground
    val accentColor = MaterialTheme.colorScheme.primary
    val goldAccent = MaterialTheme.colorScheme.tertiary
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        // Atmospheric Background (Sanctuary Style)
        AuroraGlow(
            color = accentColor,
            modifier = Modifier.align(Alignment.TopEnd).offset(x = 50.dp, y = (-50).dp)
        )
        AuroraGlow(
            color = PrimaryTeal,
            modifier = Modifier.align(Alignment.CenterStart).offset(x = (-100).dp)
        )
        
        // 1. BACKGROUND LAYER: Infinite Scrolling Marquee Text
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {
            repeat(3) { index ->
                Text(
                    text = " THE DIGITAL SANCTUARY • WHERE LEGACY MEETS THE INFINITE • ".repeat(4),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontWeight = FontWeight.Black,
                        fontSize = 80.sp,
                        color = textColor.copy(alpha = 0.03f)
                    ),
                    maxLines = 1,
                    modifier = Modifier.basicMarquee(
                        iterations = Int.MAX_VALUE,
                        velocity = if (index % 2 == 0) 40.dp else (-40).dp
                    )
                )
            }
        }

        // 2. MIDGROUND: Floating Interactive Art Pieces
        ArtPiece(
            imageUrl = "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=400",
            screenPos = Offset(0.05f, 0.22f),
            color = accentColor,
            delayMillis = 0,
            onClick = onNavigateToLogin
        )
        ArtPiece(
            imageUrl = "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?q=80&w=400",
            screenPos = Offset(0.78f, 0.18f),
            color = goldAccent,
            delayMillis = 500,
            onClick = onNavigateToLogin
        )

        // 3. FOREGROUND: Main Interactive Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top App Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "AF",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-1).sp
                    ),
                    color = textColor
                )
            }

            Spacer(Modifier.weight(1f))

            // Center Hero Content
            EditorialHeader(
                title = "ARTSFELLOW",
                subtitle = "THE DIGITAL SANCTUARY",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Enter a sanctuary where classical legacy and digital light converge into the infinite.",
                style = MaterialTheme.typography.labelSmall.copy(lineHeight = 22.sp),
                color = textColor.copy(alpha = 0.6f),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth(),
                letterSpacing = 0.5.sp
            )

            Spacer(Modifier.height(64.dp))

            // 4. CTA Buttons
            PremiumButton(
                text = "Join the Fellowship",
                onClick = onNavigateToSignUp
            )

            Spacer(Modifier.height(16.dp))

            PremiumButton(
                text = "Sign In",
                onClick = onNavigateToLogin,
                isSecondary = true
            )
            
            Spacer(Modifier.weight(0.5f))
        }
    }
}

@Composable
fun ArtPiece(
    imageUrl: String,
    screenPos: Offset,
    color: Color,
    delayMillis: Int,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "FloatingArt")
    
    val yOffset by infiniteTransition.animateFloat(
        initialValue = -20f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(3500 + delayMillis, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "YMove"
    )
    
    val rotation by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(4500 + delayMillis, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ZRotate"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                translationX = size.width * screenPos.x
                translationY = size.height * screenPos.y + yOffset
                rotationZ = rotation
                rotationX = rotation * 0.4f
                cameraDistance = 12f * density
            }
    ) {
        Surface(
            modifier = Modifier
                .size(110.dp)
                .clip(RoundedCornerShape(28.dp))
                .clickable { onClick() },
            color = color.copy(alpha = 0.2f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f)),
            shadowElevation = 25.dp,
            shape = RoundedCornerShape(28.dp)
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Floating Art",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // Frosted Glass overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.2f))
                        )
                    )
            )
        }
    }
}
