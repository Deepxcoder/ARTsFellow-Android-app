package com.artsfellow.app.presentation.cart

import androidx.compose.foundation.BorderStroke
import coil.compose.AsyncImage
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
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
import com.artsfellow.app.R
import com.artsfellow.app.presentation.theme.*
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.components.*

import com.artsfellow.app.domain.repository.ArtItem
import com.artsfellow.app.domain.repository.LocalDatabaseRepository
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.launch

import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.geometry.Offset

@Composable
fun CartScreen(navController: NavController) {
    val cartItems by LocalDatabaseRepository.cartItems.collectAsState(initial = emptyList())

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Atmospheric Background
        AuroraGlow(
            color = SecondaryCyan,
            modifier = Modifier.align(Alignment.TopEnd).offset(x = 100.dp, y = (-50).dp)
        )
        AuroraGlow(
            color = TertiaryGold,
            modifier = Modifier.align(Alignment.BottomStart).offset(x = (-100).dp, y = 100.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            
            EditorialHeader(
                title = "My Collection",
                subtitle = "Items awaiting your confirmation"
            )

            Spacer(modifier = Modifier.height(32.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(cartItems) { item ->
                    CartItemRow(item)
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Shipping Address Preview
                    GlassCard(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LocationOn, null, tint = SecondaryCyan, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "DELIVERY ADDRESS",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextLight,
                                        letterSpacing = 1.5.sp
                                    )
                                }
                                Text(
                                    text = "CHANGE",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = SecondaryCyan,
                                    modifier = Modifier.clickable { navController.navigate(Screen.ShippingAddress.route) }
                                )
                            }
                            
                            Column {
                                Text(
                                    text = "Bushra Sketch",
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                                Text(
                                    text = "House No. 123, Moonlight Society,\nNear Art Gallery, Creative Street\nJaipur, Rajasthan - 302001",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.6f),
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Summary Section
                    GlassCard(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Text(
                                text = "COLLECTION SUMMARY",
                                style = MaterialTheme.typography.labelSmall,
                                color = TertiaryGold,
                                letterSpacing = 2.sp
                            )
                            
                            val subtotal = cartItems.sumOf { it.price }
                            val logistics = if (cartItems.isNotEmpty()) 0.05 else 0.0
                            val total = subtotal + logistics

                            SummaryLine("PIECES", "${cartItems.size} ITEMS")
                            SummaryLine("SUBTOTAL", "₹${subtotal.toInt()}")
                            SummaryLine("SHIPPING & TAX", "₹${logistics.toInt()}")
                            
                            HorizontalDivider(color = Color.White.copy(alpha = 0.05f), thickness = 1.dp)
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "TOTAL PRICE",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TextLight,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "₹${total.toInt()}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SecondaryCyan,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Action Bar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PremiumButton(
                    text = "PROCEED TO CHECKOUT",
                    onClick = { navController.navigate(Screen.ShippingAddress.route) }
                )
                
                PremiumButton(
                    text = "CONTINUE BROWSING",
                    onClick = { navController.popBackStack() },
                    isSecondary = true
                )
            }
        }
    }
}

@Composable
fun SummaryLine(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
            letterSpacing = 1.sp
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onBackground,
            letterSpacing = 1.sp
        )
    }
}

@Composable
fun CartItemRow(item: ArtItem) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
            .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AsyncImage(
                model = if (item.imageUrl.isNotEmpty()) item.imageUrl else item.resId,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                placeholder = painterResource(id = item.resId),
                error = painterResource(id = item.resId)
            )
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title.uppercase(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "ID: ${item.id}",
                    style = MaterialTheme.typography.labelSmall,
                    color = TertiaryGold.copy(alpha = 0.6f),
                    modifier = Modifier.padding(top = 2.dp),
                    letterSpacing = 1.sp
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Remove from Collection",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = Color.Red.copy(alpha = 0.5f),
                    modifier = Modifier.clickable { 
                        kotlinx.coroutines.GlobalScope.launch {
                            LocalDatabaseRepository.toggleCart(item)
                        }
                    },
                    letterSpacing = 1.sp
                )
            }
            
            Text(
                text = "₹${item.price.toInt()}",
                style = MaterialTheme.typography.labelLarge,
                color = SecondaryCyan,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
