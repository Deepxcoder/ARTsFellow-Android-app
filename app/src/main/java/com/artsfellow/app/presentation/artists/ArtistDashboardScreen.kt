package com.artsfellow.app.presentation.artists

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.R
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.components.ArtistPopupMenu
import com.artsfellow.app.presentation.components.LiveBackground
import com.artsfellow.app.presentation.theme.*

data class DashboardCardData(
    val id: Int,
    val title: String,
    val subtitle: String,
    val stat1: String,
    val label1: String,
    val stat2: String,
    val label2: String,
    val imageRes: Int
)

@Composable
fun ArtistDashboardScreen(navController: NavController) {
    var isStacked by remember { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }

    var cards by remember { mutableStateOf(listOf(
        DashboardCardData(0, "₹1,48,000", "Total Revenue", "₹7,000", "Last 7 days", "₹30,000", "Last 6 Month", R.drawable.gallery_art_1),
        DashboardCardData(1, "148", "Total Artwork", "5", "Last 7 days", "90", "Last 6 Month", R.drawable.gallery_art_2),
        DashboardCardData(2, "230", "Total Request", "16", "Last 7 days", "102", "Last 6 Month", R.drawable.gallery_art_3),
        DashboardCardData(3, "4.8", "Ratings", "5.0", "Last 7 days", "4.9", "Last 6 Month", R.drawable.floral_art)
    )) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LiveBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(64.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Dashboard",
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Chat Button
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
                            .clickable { navController.navigate(Screen.ArtistMessages.route) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.ChatBubbleOutline, null, tint = MaterialTheme.colorScheme.onBackground, modifier = Modifier.size(20.dp))
                    }
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    
                    // Profile/Menu Button
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
                            .clickable { showMenu = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.classical_art),
                            contentDescription = "Menu",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize().clip(CircleShape)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.3f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Menu, null, tint = MaterialTheme.colorScheme.onBackground, modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))


            // 3D Stack Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.TopCenter
            ) {
                val animationSpec = spring<Float>(stiffness = Spring.StiffnessLow)
                
                // Reversed order so top card is last in box (drawn on top)
                cards.reversed().forEach { card ->
                    val index = cards.indexOf(card)
                    DashboardStatCard3D(
                        title = card.title,
                        subtitle = card.subtitle,
                        stat1 = card.stat1,
                        label1 = card.label1,
                        stat2 = card.stat2,
                        label2 = card.label2,
                        imageRes = card.imageRes,
                        index = index,
                        isStacked = isStacked,
                        animationSpec = animationSpec
                    ) {
                        if (!isStacked) {
                            isStacked = true
                        } else {
                            // Unstack and bring this card to top
                            isStacked = false
                            cards = listOf(card) + cards.filter { it.id != card.id }
                        }
                    }
                }
            }
        }

        // Pop-up Menu
        if (showMenu) {
            ArtistPopupMenu(onDismiss = { showMenu = false }, navController = navController)
        }
    }
}

@Composable
fun DashboardStatCard3D(
    title: String,
    subtitle: String,
    stat1: String,
    label1: String,
    stat2: String,
    label2: String,
    imageRes: Int,
    index: Int,
    isStacked: Boolean,
    animationSpec: AnimationSpec<Float>,
    onClick: () -> Unit
) {
    val rotationX by animateFloatAsState(if (isStacked) -35f else 0f, animationSpec)
    val rotationZ by animateFloatAsState(if (isStacked) -15f else 0f, animationSpec)
    val translationY by animateFloatAsState(if (isStacked) (index * 80).toFloat() else 0f, animationSpec)
    val scale by animateFloatAsState(if (isStacked) 0.85f - (index * 0.05f) else 1f, animationSpec)
    val alpha by animateFloatAsState(if (isStacked) 1f - (index * 0.15f) else if (index == 0) 1f else 0f, animationSpec)

    Box(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .aspectRatio(0.65f)
            .graphicsLayer {
                this.rotationX = rotationX
                this.rotationZ = rotationZ
                this.translationY = translationY.dp.toPx()
                this.scaleX = scale
                this.scaleY = scale
                this.alpha = alpha
                cameraDistance = 12f * density
            }
            .clip(RoundedCornerShape(32.dp))
            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
            .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f), RoundedCornerShape(32.dp))
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        
        // Bottom Content Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, MaterialTheme.colorScheme.background.copy(alpha = 0.9f)),
                        startY = 300f
                    )
                )
                .padding(24.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                    Column {
                        Text(title, style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Bold, fontSize = 32.sp), color = MaterialTheme.colorScheme.onBackground)
                        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(stat1, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                        Text(label1, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(stat2, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                        Text(label2, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                    }
                }
            }
        }
    }
}
