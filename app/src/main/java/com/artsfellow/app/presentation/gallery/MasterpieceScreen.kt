package com.artsfellow.app.presentation.gallery

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.R
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*
import com.artsfellow.app.presentation.theme.shimmer
import com.artsfellow.app.domain.repository.LocalDatabaseRepository
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.border
import coil.compose.SubcomposeAsyncImage

@Composable
fun MasterpieceScreen(artworkId: String, navController: NavController) {
    val artItem = LocalDatabaseRepository.getArtById(artworkId) ?: LocalDatabaseRepository.catalog.first()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Atmospheric Background Glows
        AuroraGlow(
            color = PrimaryTeal,
            modifier = Modifier.align(Alignment.TopStart).offset(y = 100.dp)
        )
        AuroraGlow(
            color = SecondaryCyan,
            modifier = Modifier.align(Alignment.BottomEnd).offset(y = 200.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Art Display Section (60% Height roughly)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(550.dp)
            ) {
                SubcomposeAsyncImage(
                    model = if (artItem.imageUrl.isNotEmpty()) artItem.imageUrl else artItem.resId,
                    contentDescription = artItem.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    loading = {
                        Box(modifier = Modifier.fillMaxSize().shimmer())
                    },
                    error = {
                        Image(
                            painter = painterResource(id = artItem.resId),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                )
                
                // Overlay Gradient
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    MaterialTheme.colorScheme.background.copy(alpha = 0.4f),
                                    MaterialTheme.colorScheme.background
                                )
                            )
                        )
                )

                // Back Button
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier
                        .padding(24.dp)
                        .statusBarsPadding()
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.background.copy(alpha = 0.3f))
                        .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onBackground)
                }

                // Interactive Crosshairs (Hotspots)
                Hotspot(Modifier.align(Alignment.Center).offset(x = (-40).dp, y = 50.dp))
                Hotspot(Modifier.align(Alignment.TopEnd).offset(x = (-80).dp, y = 150.dp))
            }

            // The Blueprint Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 24.dp)
            ) {
                EditorialHeader(
                    title = artItem.title,
                    subtitle = "TECHNICAL BLUEPRINT"
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 24.dp
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            BlueprintItem("EXECUTED_ON", "12.04.2026", modifier = Modifier.weight(1f))
                            BlueprintItem("PIXEL_DENSITY", "1200 PPI", modifier = Modifier.weight(1f))
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            BlueprintItem("HASH_IDENTIFIER", "0x8A...3F92", modifier = Modifier.weight(1f))
                            BlueprintItem("AURORA_SIG", "VERIFIED", modifier = Modifier.weight(1f))
                        }
                        
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 16.dp),
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f)
                        )
                        
                        Text(
                            text = "CURATOR'S NOTES",
                            style = MaterialTheme.typography.labelSmall,
                            color = TertiaryGold,
                            letterSpacing = 2.sp
                        )
                        Text(
                            text = "This masterpiece represents a pivotal convergence of classical oil techniques and advanced digital light refraction. The high-contrast teal highlights are intended to vibrate against the deep obsidian canvas.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextLight.copy(alpha = 0.8f),
                            lineHeight = 24.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(48.dp))

                PremiumButton(
                    text = "BUY MASTERPIECE",
                    onClick = { 
                        LocalDatabaseRepository.toggleCart(artItem)
                        navController.navigate(Screen.Cart.route)
                    }
                )
                
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}

@Composable
fun Hotspot(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(SecondaryCyan.copy(alpha = 0.2f))
            .border(1.dp, SecondaryCyan.copy(alpha = 0.5f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(SecondaryCyan)
        )
    }
}
