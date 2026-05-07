package com.artsfellow.app.presentation.theme

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

enum class ButtonState { Pressed, Idle }

/**
 * A modifier that adds a bounce effect and haptic feedback when clicked.
 */
fun Modifier.bounceClick() = composed {
    var buttonState by remember { mutableStateOf(ButtonState.Idle) }
    val haptic = LocalHapticFeedback.current
    
    val scale by animateFloatAsState(
        targetValue = if (buttonState == ButtonState.Pressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = 200f),
        label = "scale"
    )

    this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .pointerInput(buttonState) {
            awaitPointerEventScope {
                if (buttonState == ButtonState.Pressed) {
                    waitForUpOrCancellation()
                    buttonState = ButtonState.Idle
                } else {
                    awaitFirstDown(false)
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    buttonState = ButtonState.Pressed
                }
            }
        }
}

/**
 * A modifier that adds a shimmering gradient effect, perfect for loading states.
 */
fun Modifier.shimmer(): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer"
    )

    val shimmerColors = listOf(
        Color.White.copy(alpha = 0.05f),
        Color.White.copy(alpha = 0.15f),
        Color.White.copy(alpha = 0.05f),
    )

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim, y = translateAnim)
    )

    this.background(brush)
}

/**
 * A modifier that adds a subtle scale and glow effect when a mouse or touchpad hovers over it.
 */
fun Modifier.hoverHighlight() = composed {
    var isHovered by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isHovered) 1.02f else 1f,
        animationSpec = spring(stiffness = 300f),
        label = "hover_scale"
    )

    this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent()
                    val type = event.type
                    isHovered = type == androidx.compose.ui.input.pointer.PointerEventType.Enter
                }
            }
        }
}

/**
 * A modifier that adds a clear focus border for keyboard (Tab) navigation.
 */
fun Modifier.keyboardFocus() = composed {
    var isFocused by remember { mutableStateOf(false) }
    this
        .onFocusChanged { isFocused = it.isFocused }
        .border(
            width = if (isFocused) 2.dp else 0.dp,
            color = if (isFocused) SecondaryCyan else Color.Transparent,
            shape = RoundedCornerShape(8.dp)
        )
}

/**
 * A modifier that adds a premium glassmorphism effect.
 * Uses semi-transparent background, blur (on Android 12+), and a subtle gradient border.
 */
fun Modifier.glassEffect(
    cornerRadius: androidx.compose.ui.unit.Dp = 16.dp,
    alpha: Float = 0.1f
) = composed {
    val isDark = LocalThemeMode.current.value
    
    val baseColor = if (isDark) Color.White else Color.Black
    val borderColor = if (isDark) Color.White.copy(alpha = 0.15f) else Color.Black.copy(alpha = 0.1f)
    
    this
        .then(
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                Modifier.graphicsLayer {
                    renderEffect = android.graphics.RenderEffect.createBlurEffect(
                        50f, 50f, android.graphics.Shader.TileMode.CLAMP
                    ).asComposeRenderEffect()
                }
            } else {
                Modifier
            }
        )
        .background(
            color = baseColor.copy(alpha = alpha),
            shape = RoundedCornerShape(cornerRadius)
        )
        .border(
            width = 1.dp,
            brush = Brush.verticalGradient(
                colors = listOf(
                    borderColor,
                    Color.Transparent
                )
            ),
            shape = RoundedCornerShape(cornerRadius)
        )
}
