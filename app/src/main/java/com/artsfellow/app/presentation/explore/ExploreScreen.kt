package com.artsfellow.app.presentation.explore

import androidx.compose.foundation.background
import coil.compose.AsyncImage
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.artsfellow.app.domain.repository.ArtItem
import com.artsfellow.app.domain.repository.LocalDatabaseRepository
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.theme.bounceClick
import com.artsfellow.app.presentation.theme.hoverHighlight
import com.artsfellow.app.presentation.theme.keyboardFocus
import com.artsfellow.app.presentation.components.*

import com.artsfellow.app.presentation.theme.shimmer

@Composable
fun ExploreScreen(navController: NavController) {
    var isLoading by remember { mutableStateOf(true) }
    val catalog by com.artsfellow.app.domain.repository.LocalDatabaseRepository.getCatalogFlow().collectAsState(initial = emptyList())

    // Simulate loading for premium feel (reduced delay as Room is faster)
    LaunchedEffect(Unit) {
        if (catalog.isEmpty()) {
            kotlinx.coroutines.delay(1000)
        }
        isLoading = false
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background and Scrollable Content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF86B8B8), Color(0xFF1E2F2F)))) // Matches teal to dark
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                // Header
                Text(
                    text = "Explore Collection",
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp),
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Discover masterpieces from around the world",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Search and Filters Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Search Bar
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .background(Color.White.copy(alpha = 0.4f)) // Glassy pill
                            .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(22.dp))
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.Black)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Search by art,artist.....",
                                color = Color.Black.copy(alpha = 0.6f),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                    // First Dropdown 
                    FilterPill("All Categories")

                    // Second Dropdown
                    FilterPill("All Prices")
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Landscape Feed
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 120.dp) // Adjusted padding for bottom bar clearance
                ) {
                    if (isLoading) {
                        items(5) {
                            ShimmerExploreArtCard()
                        }
                    } else {
                        items(catalog) { item ->
                            ExploreArtCard(item) {
                                navController.navigate(Screen.Details.createRoute(item.id))
                            }
                        }
                    }
                }
            }
        }

        // Floating Glass Bottom Navigation Bar
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            BottomNavigationBar(navController)
        }
    }
}

@Composable
fun ShimmerExploreArtCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(24.dp))
            .shimmer()
    )
}

@Composable
fun FilterPill(text: String) {
    Box(
        modifier = Modifier
            .height(44.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White.copy(alpha = 0.3f))
            .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(22.dp))
            .hoverHighlight()
            .keyboardFocus()
            .clickable { /* Toggles menu state */ }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text, color = Color.Black.copy(alpha = 0.8f), style = MaterialTheme.typography.labelSmall)
            Spacer(modifier = Modifier.width(4.dp))
            Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Dropdown", tint = Color.Black, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun ExploreArtCard(item: ArtItem, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(24.dp))
            .hoverHighlight()
            .keyboardFocus()
            .clickable { onClick() }
    ) {
        // Main Image
        AsyncImage(
            model = if (item.imageUrl.isNotEmpty()) item.imageUrl else item.resId,
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            placeholder = painterResource(id = item.resId),
            error = painterResource(id = item.resId)
        )

        // Metadata Glass Pill
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White.copy(alpha = 0.8f)) // Semi-transparent white block
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Title and Artist
                Column {
                    Text(
                        text = item.title.replace("\n", " ").take(10), // Limit length so it mimics "Cat"
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 16.sp),
                        color = Color.Black
                    )
                    Text(
                        text = item.creator,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Black.copy(alpha = 0.7f)
                    )
                }

                // Price and Cart Button
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${'$'}${item.price.toInt()}",
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 14.sp),
                        color = Color.Black
                    )
                    IconButton(
                        onClick = { LocalDatabaseRepository.toggleCart(item) },
                        modifier = Modifier.size(24.dp).bounceClick()
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingCart, 
                            contentDescription = "Add to Cart",
                            tint = Color.Black
                        )
                    }
                }
            }
        }
    }
}
