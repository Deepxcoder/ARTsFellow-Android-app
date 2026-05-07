package com.artsfellow.app.presentation.artists

import androidx.compose.foundation.*
import coil.compose.AsyncImage
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Menu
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
import com.artsfellow.app.R
import com.artsfellow.app.presentation.components.LiveBackground
import com.artsfellow.app.presentation.theme.*

@Composable
fun ArtistOrdersScreen(navController: NavController) {
    var isListView by remember { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }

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
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(64.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Orders",
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp, fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                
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
                        painter = painterResource(id = R.drawable.gallery_art_3), 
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

            Spacer(modifier = Modifier.height(32.dp))

            // Toggle Button (Full / List)
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Surface(
                    modifier = Modifier
                        .wrapContentSize()
                        .clickable { isListView = !isListView },
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (isListView) Icons.AutoMirrored.Filled.ViewList else Icons.Default.GridView,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isListView) "LIST" else "FULL",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Orders List
            val orders = listOf(
                OrderData("Ancient art", "29/1/2026", "7/2/2026", "Delivered", R.drawable.gallery_art_1, "https://images.unsplash.com/photo-1549490349-8643362247b5?q=80&w=600"),
                OrderData("Flower", "29/1/2026", "7/2/2026", "Delivered", R.drawable.floral_art, "https://images.unsplash.com/photo-1490750967868-88aa4486c946?q=80&w=600"),
                OrderData("Scenery", "29/1/2026", "7/2/2026", "Delivered", R.drawable.classical_art, "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=600"),
                OrderData("Vruxsh", "29/1/2026", "7/2/2026", "Delivered", R.drawable.gallery_art_2, "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?q=80&w=600"),
                OrderData("Birds", "29/1/2026", "7/2/2026", "Delivered", R.drawable.gallery_art_3, "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?q=80&w=600")
            )

            orders.forEach { order ->
                OrderCard(order, isListView)
                Spacer(modifier = Modifier.height(20.dp))
            }
            
            Spacer(modifier = Modifier.height(100.dp))
        }

        if (showMenu) {
            com.artsfellow.app.presentation.components.ArtistPopupMenu(
                onDismiss = { showMenu = false },
                navController = navController
            )
        }
    }
}

data class OrderData(val title: String, val accepted: String, val completed: String, val status: String, val imageRes: Int, val imageUrl: String = "")

@Composable
fun OrderCard(order: OrderData, isListView: Boolean) {
    val height = if (isListView) 100.dp else 220.dp
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f), RoundedCornerShape(24.dp))
    ) {
        AsyncImage(
            model = if (order.imageUrl.isNotEmpty()) order.imageUrl else order.imageRes,
            contentDescription = order.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            placeholder = painterResource(id = order.imageRes),
            error = painterResource(id = order.imageRes)
        )
        
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, MaterialTheme.colorScheme.background.copy(alpha = 0.8f)),
                        startY = if (isListView) 0f else 200f
                    )
                )
                .padding(16.dp)
        ) {
            if (isListView) {
                // List View Layout (Accepted Left, Completed Right, Delivered Bottom)
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("Accepted", style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp), color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                            Text(order.accepted, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                        }
                        Text(order.title, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Completed", style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp), color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                            Text(order.completed, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = order.status,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            } else {
                // Full View Layout
                Column(modifier = Modifier.fillMaxSize()) {
                    Text(order.title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                    Spacer(modifier = Modifier.weight(1f))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = order.status,
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Accepted: ${order.accepted}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f))
                            Text("Completed: ${order.completed}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f))
                        }
                    }
                }
            }
        }
    }
}
