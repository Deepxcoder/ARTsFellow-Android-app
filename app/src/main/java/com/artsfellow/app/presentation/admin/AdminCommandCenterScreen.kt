package com.artsfellow.app.presentation.admin

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.PanTool
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.R
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*

@Composable
fun AdminCommandCenterScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf("Overview") }
    val tabs = listOf("Overview", "Approvals", "Artists")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepBlack)
    ) {
        LiveBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(64.dp))

            // Header
            Text(
                text = "Admin Command Center",
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 28.sp, fontWeight = FontWeight.Bold),
                color = Color.White
            )
            Text(
                text = "Platform Overview & Management",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Custom Tabs
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color.White.copy(alpha = 0.05f),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
            ) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    tabs.forEach { tab ->
                        val isSelected = selectedTab == tab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(20.dp))
                                .background(if (isSelected) SecondaryCyan else Color.Transparent)
                                .clickable { selectedTab = tab },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tab,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = if (isSelected) DeepBlack else Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Content based on selected tab
            when (selectedTab) {
                "Overview" -> OverviewTab()
                "Approvals" -> ApprovalsTab()
                "Artists" -> ArtistsTab()
            }
        }
    }
}

@Composable
fun OverviewTab() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            AdminStatCard(
                title = "$100",
                subtitle = "Total Revenue",
                imageRes = R.drawable.money_bg,
                icon = Icons.Default.AttachMoney,
                modifier = Modifier.weight(1f)
            )
            AdminStatCard(
                title = "2",
                subtitle = "Total Artists",
                imageRes = R.drawable.gallery_art_2,
                icon = Icons.Default.Group,
                modifier = Modifier.weight(1f)
            )
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            AdminStatCard(
                title = "5",
                subtitle = "Pending Artists",
                imageRes = R.drawable.gallery_art_3,
                icon = Icons.Default.PanTool,
                modifier = Modifier.weight(1f)
            )
            AdminStatCard(
                title = "25",
                subtitle = "Artwork Sold",
                imageRes = R.drawable.gallery_art_1,
                icon = Icons.Default.Home,
                modifier = Modifier.weight(1f)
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
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(140.dp)
            .clip(RoundedCornerShape(16.dp))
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

@Composable
fun ApprovalsTab() {
    var filterExpanded by remember { mutableStateOf(false) }
    var currentFilter by remember { mutableStateOf("Pendings") }
    val filters = listOf("Pendings", "Approved", "Rejected")

    GlassCard(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Approvals",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp),
                    color = Color.White
                )
                
                Box {
                    Surface(
                        modifier = Modifier
                            .clickable { filterExpanded = true },
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White.copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(currentFilter, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Default.KeyboardArrowDown, null, tint = Color.White)
                        }
                    }
                    
                    DropdownMenu(
                        expanded = filterExpanded,
                        onDismissRequest = { filterExpanded = false },
                        modifier = Modifier.background(DeepBlack).border(1.dp, Color.White.copy(alpha = 0.1f))
                    ) {
                        filters.forEach { filter ->
                            DropdownMenuItem(
                                text = { Text(filter, color = Color.White) },
                                onClick = {
                                    currentFilter = filter
                                    filterExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ArtistsTab() {
    val artists = remember {
        mutableStateListOf(
            ArtistData("User1", "28/02/2026", "Approved", true),
            ArtistData("User2", "27/02/2026", "Disapproved", false),
            ArtistData("User3", "27/09/2023", "Approved", true)
        )
    }

    GlassCard(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.4f))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Artists",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp),
                    color = Color.Black
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                Text("Artists", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                Text("Status & Applied Date", modifier = Modifier.weight(1.5f), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.White, textAlign = TextAlign.Center)
                Text("Actions", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.White, textAlign = TextAlign.End)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                artists.forEachIndexed { index, artist ->
                    ArtistAdminRow(
                        name = artist.name,
                        date = artist.date,
                        status = artist.status,
                        enabled = artist.enabled,
                        onEnabledChange = { newValue ->
                            artists[index] = artist.copy(
                                enabled = newValue,
                                status = if (newValue) "Approved" else "Disapproved"
                            )
                        }
                    )
                }
            }
        }
    }
}

data class ArtistData(val name: String, val date: String, val status: String, val enabled: Boolean)

@Composable
fun ArtistAdminRow(
    name: String, 
    date: String, 
    status: String, 
    enabled: Boolean,
    onEnabledChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White.copy(alpha = 0.1f),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(name, style = MaterialTheme.typography.labelLarge, color = Color.White)
                Spacer(modifier = Modifier.height(4.dp))
                Text("View Profile", style = MaterialTheme.typography.labelSmall, color = Color(0xFF64B5F6), modifier = Modifier.clickable { })
            }
            Column(modifier = Modifier.weight(1.5f), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(date, style = MaterialTheme.typography.labelMedium, color = Color.White)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = status, 
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), 
                    color = Color(0xFF81C784)
                )
            }
            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Switch(
                        checked = enabled,
                        onCheckedChange = onEnabledChange,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White, 
                            checkedTrackColor = SecondaryCyan,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = Color.Gray.copy(alpha = 0.5f)
                        )
                    )
                    Text(if (enabled) "Enable" else "Disable", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
            }
        }
    }
}
