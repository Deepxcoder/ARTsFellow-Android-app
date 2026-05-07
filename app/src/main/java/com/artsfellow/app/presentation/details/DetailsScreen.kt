package com.artsfellow.app.presentation.details

import androidx.compose.foundation.BorderStroke
import coil.compose.AsyncImage
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Reply
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Palette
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.presentation.navigation.Screen
import androidx.compose.ui.text.font.FontWeight
import com.artsfellow.app.R
import com.artsfellow.app.domain.repository.LocalDatabaseRepository
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*

@Composable
fun DetailsScreen(artworkId: String, navController: NavController) {
    val artItem = LocalDatabaseRepository.getArtById(artworkId)
        ?: com.artsfellow.app.domain.repository.ArtItem(artworkId, "Masterpiece", R.drawable.gallery_art_1, price = 59000.0, creator = "Bushra")


    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF81BDE2).copy(alpha = 0.5f), Color(0xFF1E2F2F))))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Header: Back Button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { navController.popBackStack() }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Back",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )
            }

            // Image and Artist Vertical Info
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .height(480.dp), // Increased height for better visibility
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Main Artwork Image
                AsyncImage(
                    model = if (artItem.imageUrl.isNotEmpty()) artItem.imageUrl else artItem.resId,
                    contentDescription = artItem.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(32.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(32.dp)),
                    placeholder = painterResource(id = artItem.resId),
                    error = painterResource(id = artItem.resId)
                )

                // Vertical Artist Bar
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(70.dp) // Slightly wider for safer layout
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Artist Name (Rotated) - Wrapped in Box to control bounds
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = artItem.creator.uppercase(),
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 42.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White.copy(alpha = 0.9f),
                                letterSpacing = 2.sp
                            ),
                            modifier = Modifier
                                .graphicsLayer {
                                    rotationZ = -90f
                                }
                                .wrapContentWidth(unbounded = true)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        // Authentication Seal
                        Surface(
                            modifier = Modifier.size(54.dp),
                            shape = CircleShape,
                            color = Color.White,
                            shadowElevation = 8.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("ORIGINAL", fontSize = 7.sp, fontWeight = FontWeight.Black, color = Color.Black)
                                    Icon(Icons.Default.CheckCircle, null, modifier = Modifier.size(18.dp), tint = Color.Black)
                                }
                            }
                        }

                        // Artist Profile
                        Surface(
                            modifier = Modifier.size(60.dp),
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.1f),
                            border = BorderStroke(2.dp, Color.White)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = null,
                                modifier = Modifier.padding(12.dp),
                                tint = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Info Section
            Column(modifier = Modifier.fillMaxWidth()) {
                // Blue Title Bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF81BDE2))
                        .padding(horizontal = 24.dp, vertical = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = artItem.title,
                                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Black, letterSpacing = (-1).sp),
                                color = Color.Black
                            )
                            Text(
                                text = "DIMENSIONS: A1 (594 x 841 mm)",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.Black.copy(alpha = 0.7f)
                            )
                        }
                        Surface(
                            modifier = Modifier.size(48.dp).clickable { /* Share logic */ },
                            shape = CircleShape,
                            color = Color.Black.copy(alpha = 0.1f)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.Reply,
                                contentDescription = "Share",
                                tint = Color.Black,
                                modifier = Modifier.padding(12.dp).graphicsLayer { rotationY = 180f }
                            )
                        }
                    }
                }

                // Dark Price Bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF1E2F2F))
                        .padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "₹${"%,.0f".format(artItem.price)}",
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 42.sp, fontWeight = FontWeight.Black, letterSpacing = (-2).sp),
                        color = Color.White
                    )
                }

                // Bottom CTA Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Secondary Options Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("CERTIFIED MASTERPIECE", color = Color.White.copy(alpha = 0.4f), style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp))
                        Text("PREVIEW IN AR", color = SecondaryCyan, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                    }

                    // Primary Actions Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        OutlinedButton(
                            onClick = { 
                                LocalDatabaseRepository.toggleCart(artItem)
                            },
                            modifier = Modifier.weight(1f).height(64.dp),
                            shape = RoundedCornerShape(32.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
                        ) {
                            Text("ADD TO CART", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                        }

                        Button(
                            onClick = { navController.navigate(Screen.Checkout.route) },
                            modifier = Modifier.weight(1f).height(64.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SecondaryCyan),
                            shape = RoundedCornerShape(32.dp)
                        ) {
                            Text("BUY NOW", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black), color = Color.Black)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
        }

        // Buy Confirmation Dialog Removed as per request
    }
}
