package com.artsfellow.app.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.clip

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.theme.*

@Composable
fun BottomNavigationBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 24.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Box(
            modifier = Modifier
                .width(320.dp)
                .height(72.dp)
        ) {
            // Layer 1: Glass Background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .glassEffect(cornerRadius = 36.dp, alpha = 0.15f)
            )

            // Layer 2: Interactive Icons
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                NavActionItem(Icons.Default.Home, currentRoute == Screen.Home.route) {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                        launchSingleTop = true
                    }
                }
                NavActionItem(Icons.Default.Search, currentRoute == Screen.Explore.route) {
                    navController.navigate(Screen.Explore.route)
                }
                NavActionItem(Icons.Default.Palette, currentRoute == Screen.Artists.route) {
                    navController.navigate(Screen.Artists.route)
                }
                NavActionItem(Icons.Default.Person, currentRoute == Screen.Profile.route) {
                    navController.navigate(Screen.Profile.route)
                }
            }
        }
    }
}

@Composable
private fun NavActionItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isActive: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(CircleShape)
            .background(if (isActive) Color.White.copy(alpha = 0.05f) else Color.Transparent)
            .bounceClick()
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (isActive) SecondaryCyan else Color.White.copy(alpha = 0.4f),
            modifier = Modifier.size(28.dp)
        )
    }
}
