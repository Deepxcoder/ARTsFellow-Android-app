package com.artsfellow.app.presentation.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.PanTool
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.R
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Atmospheric Glows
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            
            EditorialHeader(
                title = "Curator Dashboard",
                subtitle = "Manage the ArtsFellow ecosystem"
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Main Admin Actions - Grid of Stats
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    AdminStatCard(
                        title = "$100",
                        subtitle = "Total Revenue",
                        imageRes = R.drawable.money_bg,
                        icon = Icons.Default.AttachMoney,
                        modifier = Modifier.weight(1f).bounceClick()
                    ) {
                        navController.navigate("admin_command_center")
                    }
                    AdminStatCard(
                        title = "2",
                        subtitle = "Total Artists",
                        imageRes = R.drawable.gallery_art_2,
                        icon = Icons.Default.Group,
                        modifier = Modifier.weight(1f).bounceClick()
                    ) {
                        navController.navigate("admin_command_center")
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    AdminStatCard(
                        title = "5",
                        subtitle = "Pending Artists",
                        imageRes = R.drawable.gallery_art_3,
                        icon = Icons.Default.PanTool,
                        modifier = Modifier.weight(1f).bounceClick()
                    ) {
                        navController.navigate("admin_command_center")
                    }
                    AdminStatCard(
                        title = "25",
                        subtitle = "Artwork Sold",
                        imageRes = R.drawable.gallery_art_1,
                        icon = Icons.Default.Home,
                        modifier = Modifier.weight(1f).bounceClick()
                    ) {
                        navController.navigate("admin_command_center")
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Link to Full Command Center
            PremiumButton(
                text = "OPEN COMMAND CENTER",
                onClick = { navController.navigate("admin_command_center") }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            PremiumButton(
                text = "RETURN TO GALLERY",
                onClick = { navController.popBackStack() },
                isSecondary = true
            )
        }
    }
}

@Composable
fun AdminStatCard(
    title: String,
    subtitle: String,
    imageRes: Int,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(140.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .padding(12.dp)
                .align(Alignment.TopStart)
                .size(28.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White.copy(alpha = 0.8f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Color.Black, modifier = Modifier.size(16.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, DeepBlack.copy(alpha = 0.8f))
                    )
                )
                .padding(16.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Column {
                Text(title, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp), color = Color.White)
                Text(subtitle, style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold), color = Color.White)
            }
        }
    }
}


