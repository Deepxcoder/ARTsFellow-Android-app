package com.artsfellow.app.presentation.artists

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.artsfellow.app.presentation.components.LiveBackground
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.theme.*

@Composable
fun ArtistMessagesScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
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
        ) {
            Spacer(modifier = Modifier.height(64.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Messages",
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

            Spacer(modifier = Modifier.height(24.dp))

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(28.dp)),
                placeholder = { Text("Search Conversation", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)) },
                leadingIcon = { Icon(Icons.Default.Search, null, tint = MaterialTheme.colorScheme.onBackground) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = FigmaTeal,
                    unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f),
                    focusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                    unfocusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f)
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(32.dp))

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // Admin Section (Support) - High Priority Button
                Text(
                    text = "Priority Support",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = FigmaTeal
                )
                Spacer(modifier = Modifier.height(12.dp))
                ChatListItem(
                    ChatSummary("Admin", "Talk to the admin", "Always Available", 0, R.drawable.gallery_art_3, true)
                ) {
                    navController.navigate(Screen.ChatDetail.createRoute("Admin"))
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Customers Section
                Text(
                    text = "Recent Conversations",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(12.dp))

                val chats = listOf(
                    ChatSummary("Julian Vance", "Accepted. Can you guarantee delivery by Friday?", "10:42 AM", 7, R.drawable.gallery_art_1),
                    ChatSummary("Zod_GFX", "Bet. Sending the credits now. Let's gooo!", "9:15 AM", 4, R.drawable.gallery_art_2),
                    ChatSummary("A. K. Steiner", "Checking the process video now. Stand by.", "Yesterday", 2, R.drawable.gallery_art_3),
                    ChatSummary("Mrs. Gable", "I've attached three photos. Use whichever...", "Yesterday", 0, R.drawable.floral_art),
                    ChatSummary("Leo (Design Intern)", "Deal! Thank you so much for helping me out", "Feb 15", 0, R.drawable.classical_art),
                    ChatSummary("Jax 'Ghost' Rivers", "Yo, keep that graffiti sketch on hold for me.", "Feb 14", 0, R.drawable.gallery_art_1),
                    ChatSummary("Master Wei", "The brush strokes must be more fluid", "Feb 14", 0, R.drawable.gallery_art_1),
                    ChatSummary("Clara Bloom", "Bet. Sending the credits now. Let's gooo!", "10:42 AM", 0, R.drawable.gallery_art_2)
                )

                chats.forEach { chat ->
                    ChatListItem(chat) {
                        navController.navigate(Screen.ChatDetail.createRoute(chat.name))
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
                Spacer(modifier = Modifier.height(100.dp))
            }
        }

        if (showMenu) {
            com.artsfellow.app.presentation.components.ArtistPopupMenu(
                onDismiss = { showMenu = false },
                navController = navController
            )
        }
    }
}

data class ChatSummary(
    val name: String, 
    val lastMessage: String, 
    val time: String, 
    val unreadCount: Int, 
    val imageRes: Int,
    val isAdmin: Boolean = false
)

@Composable
fun ChatListItem(chat: ChatSummary, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        color = if (chat.isAdmin) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f) else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f),
        shape = RoundedCornerShape(32.dp),
        modifier = Modifier.fillMaxWidth(),
        border = BorderStroke(1.dp, if (chat.isAdmin) FigmaTeal.copy(alpha = 0.3f) else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = chat.imageRes),
                contentDescription = chat.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        text = chat.name,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = chat.time,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                    )
                }
                
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = chat.lastMessage,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                        maxLines = 1,
                        modifier = Modifier.weight(1f)
                    )
                    
                    if (chat.isAdmin) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = null,
                            tint = FigmaTeal,
                            modifier = Modifier.size(16.dp)
                        )
                    } else if (chat.unreadCount > 0) {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.onBackground),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = chat.unreadCount.toString(),
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.background
                            )
                        }
                    }
                }
            }
        }
    }
}
