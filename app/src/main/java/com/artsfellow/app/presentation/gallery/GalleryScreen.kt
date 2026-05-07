package com.artsfellow.app.presentation.gallery

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.artsfellow.app.domain.repository.LocalDatabaseRepository
import com.artsfellow.app.domain.repository.ArtItem
import coil.compose.AsyncImage

@Composable
fun GalleryScreen(navController: NavController) {
    var selectedCategory by remember { mutableStateOf("ALL") }
    val categories = listOf("ALL", "DIGITAL", "OIL", "NEON", "MARBLE")
    val artItems = LocalDatabaseRepository.catalog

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
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(64.dp))
            
            EditorialHeader(
                title = "Grand Gallery",
                subtitle = "Explore our curated masterpieces"
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            CategoryTabs(categories, selectedCategory) { selectedCategory = it }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 120.dp)
            ) {
                items(artItems.filter { selectedCategory == "ALL" || it.category == selectedCategory }) { item ->
                    GalleryItem(item) {
                        navController.navigate(Screen.Masterpiece.createRoute(item.id))
                    }
                }
            }
        }

        // Floating Bottom Navigation
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            BottomNavigationBar(navController)
        }
    }
}

@Composable
fun CategoryTabs(categories: List<String>, selected: String, onSelect: (String) -> Unit) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(end = 24.dp)
    ) {
        items(categories) { cat ->
            val isSelected = cat == selected
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isSelected) SecondaryCyan else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.03f))
                    .border(
                        1.dp,
                        if (isSelected) SecondaryCyan else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
                        RoundedCornerShape(8.dp)
                    )
                    .clickable { onSelect(cat) }
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                color = Color.Transparent
            ) {
                Text(
                    text = cat,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isSelected) MaterialTheme.colorScheme.background else TextLight.copy(alpha = 0.6f),
                    letterSpacing = 1.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun GalleryItem(item: ArtItem, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.85f)
                .clip(RoundedCornerShape(8.dp))
                .background(ObsidianSurface)
                .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f), RoundedCornerShape(8.dp))
        ) {
            AsyncImage(
                model = if (item.imageUrl.isNotEmpty()) item.imageUrl else item.resId,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                placeholder = painterResource(id = item.resId),
                error = painterResource(id = item.resId)
            )
            
            // Provenance Tag (Gold)
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.7f))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = item.id,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = TertiaryGold,
                    letterSpacing = 1.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Text(
            text = item.title,
            style = MaterialTheme.typography.labelLarge.copy(
                letterSpacing = 1.sp,
                fontWeight = FontWeight.Bold
            ),
            color = TextLight
        )
        
        Text(
            text = item.category,
            style = MaterialTheme.typography.labelSmall,
            color = TertiaryGold.copy(alpha = 0.6f),
            modifier = Modifier.padding(top = 2.dp),
            letterSpacing = 1.sp
        )
    }
}

// Local ArtItem removed in favor of global one
