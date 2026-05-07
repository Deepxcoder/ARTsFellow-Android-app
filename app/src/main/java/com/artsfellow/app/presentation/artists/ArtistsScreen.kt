package com.artsfellow.app.presentation.artists

import androidx.compose.foundation.*
import coil.compose.AsyncImage
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.R
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*

data class Artist(
    val name: String,
    val style: String,
    val description: String,
    val stats: String,
    val imageId: Int,
    val imageUrl: String = ""
)

@Composable
fun ArtistsScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var showMenu by remember { mutableStateOf(false) }
    
    val artists = listOf(
        Artist("Elena Vance", "OIL PAINTING", "Crafting emotions through colors and shapes.", "2.4k", R.drawable.gallery_art_1, "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=400"),
        Artist("Marcus Thorne", "CHARCOAL", "Exploring primal expressions of humanity.", "1.1k", R.drawable.gallery_art_2, "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?q=80&w=400"),
        Artist("Anya V.", "WATERCOLOR", "Where dreams and reality collide.", "3.2k", R.drawable.classical_art, "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?q=80&w=400"),
        Artist("Zion X.", "SCULPTURE", "The beauty of simplicity and space.", "1.5k", R.drawable.gallery_art_3, "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=400")
    )

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) },
        containerColor = Color.Transparent
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LiveBackground()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
            Spacer(modifier = Modifier.height(64.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Artists",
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
                            painter = painterResource(id = R.drawable.gallery_art_2),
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

            Spacer(modifier = Modifier.height(32.dp))
                Surface(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.gallery_art_1),
                            contentDescription = null,
                            tint = SecondaryCyan,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Curated Creators",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                EditorialHeader(
                    title = "Meet Our Artists",
                    subtitle = "Discover the visionaries behind the most captivating artworks in our collection.",
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(40.dp))
                
                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { 
                        Text(
                            "Search by name or style...", 
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                        ) 
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = SecondaryCyan.copy(alpha = 0.5f),
                        unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                        focusedContainerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.5f),
                        unfocusedContainerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.5f)
                    ),
                    singleLine = true,
                    trailingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f))
                    }
                )
                
                Spacer(modifier = Modifier.height(48.dp))
                
                // Artist Grid
                artists.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        pair.forEach { artist ->
                            ArtistCard(
                                artist = artist,
                                modifier = Modifier.weight(1f),
                                onClick = { /* Navigate to portfolio */ }
                            )
                        }
                        if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
                
                Spacer(modifier = Modifier.height(40.dp))
            }

            // Pop-up Menu
            if (showMenu) {
                ArtistPopupMenu(onDismiss = { showMenu = false }, navController = navController)
            }
        }
    }
}

@Composable
fun ArtistCard(
    artist: Artist,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isDark = isSystemInDarkTheme()
    
    GlassCard(
        modifier = modifier
            .aspectRatio(0.75f)
            .clickable { onClick() },
        cornerRadius = 24.dp
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Profile Image
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
            ) {
                AsyncImage(
                    model = if (artist.imageUrl.isNotEmpty()) artist.imageUrl else artist.imageId,
                    contentDescription = artist.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    placeholder = painterResource(id = artist.imageId),
                    error = painterResource(id = artist.imageId)
                )
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = artist.name,
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp),
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            
            Text(
                text = artist.style,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                ),
                color = TertiaryGold.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
            
            Text(
                text = artist.description,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp, lineHeight = 16.sp),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                maxLines = 2
            )
            
            if (artist.stats.isNotEmpty()) {
                Text(
                    text = artist.stats,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            
            // View Portfolio Button (Smaller, pill shape)
            Surface(
                onClick = onClick,
                color = Color.Transparent,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
            ) {
                Text(
                    text = "VIEW PORTFOLIO",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}
