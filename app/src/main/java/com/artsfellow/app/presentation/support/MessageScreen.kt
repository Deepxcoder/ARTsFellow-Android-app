package com.artsfellow.app.presentation.support

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.presentation.theme.*

@Composable
fun MessageScreen(navController: NavController) {
    val messages = listOf(
        ChatMessage("The draft for the 'Geometric Series' is impressive.", false),
        ChatMessage("I can lighten the shading or switch to a lighter graphite grade", true),
        ChatMessage("However, our board feels the charcoal is too dark for the lobby.", false),
        ChatMessage("It will take an extra 2 days.", true),
        ChatMessage("Accepted. Can you guarantee delivery by Friday? We have the opening on Monday.", false)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDark, MaterialTheme.colorScheme.background)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onBackground)
                }
                Text(
                    text = "SUPPORT",
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Admin Card
            Surface(
                modifier = Modifier.fillMaxWidth().height(100.dp),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
            ) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(60.dp).clip(CircleShape).background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f))
                    ) {
                        // Avatar placeholder
                        Icon(Icons.Default.Email, null, tint = MaterialTheme.colorScheme.onBackground, modifier = Modifier.align(Alignment.Center))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Admin", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
                        Text("Talk to the admin", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                    }
                    Text("10:42 AM", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(messages) { msg ->
                    ChatBubble(msg)
                }
            }
            
            // Input Placeholder
            Surface(
                modifier = Modifier.fillMaxWidth().height(60.dp).padding(vertical = 4.dp),
                shape = RoundedCornerShape(30.dp),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
            ) {
                Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.padding(horizontal = 24.dp)) {
                    Text("Type a message...", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f), style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
fun ChatBubble(msg: ChatMessage) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start
    ) {
        Surface(
            color = if (msg.isUser) TealMedium else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
            shape = RoundedCornerShape(
                topStart = 16.dp, 
                topEnd = 16.dp, 
                bottomStart = if (msg.isUser) 16.dp else 0.dp, 
                bottomEnd = if (msg.isUser) 0.dp else 16.dp
            ),
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = msg.content,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.sp),
                color = if (msg.isUser) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

data class ChatMessage(val content: String, val isUser: Boolean)
