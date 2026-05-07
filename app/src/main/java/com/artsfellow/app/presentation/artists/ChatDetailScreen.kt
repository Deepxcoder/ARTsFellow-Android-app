package com.artsfellow.app.presentation.artists

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.R
import com.artsfellow.app.presentation.theme.*

@Composable
fun ChatDetailScreen(name: String, navController: NavController) {
    var messageText by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Artistic Background Image (Consistent with Screenshot 3)
        Image(
            painter = painterResource(id = R.drawable.classical_art),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.4f)
        )

        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
                shape = RoundedCornerShape(40.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f))
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = MaterialTheme.colorScheme.onBackground)
                    }
                    
                    Image(
                        painter = painterResource(id = R.drawable.gallery_art_1),
                        contentDescription = null,
                        modifier = Modifier.size(40.dp).clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    
                    Text(
                        text = name,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    
                    if (name.contains("Admin", ignoreCase = true)) {
                        IconButton(onClick = { /* Email Action */ }) {
                            Icon(Icons.Default.Email, "Email Admin", tint = MaterialTheme.colorScheme.onBackground)
                        }
                    } else {
                        IconButton(onClick = { /* Call Action */ }) {
                            Icon(Icons.Default.Call, "Call User", tint = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                    
                    IconButton(onClick = { /* More Action */ }) {
                        Icon(Icons.Default.MoreVert, null, tint = MaterialTheme.colorScheme.onBackground)
                    }
                }
            }

            // Message List
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(20.dp))
                
                DateDivider("Today")
                
                ChatBubble("The draft for the 'Geometric Series' is impressive.", isSent = false)
                ChatBubble("I can lighten the shading or switch to a lighter graphite grade", isSent = true)
                ChatBubble("However, our board feels the charcoal is too dark for the lobby.", isSent = false)
                ChatBubble("It will take an extra 2 days.", isSent = true)
                ChatBubble("Accepted. Can you guarantee delivery by Friday? We have the opening on Monday.", isSent = false)
                
                Spacer(modifier = Modifier.height(20.dp))
            }

            // Input Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .navigationBarsPadding(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(32.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { /* Add Action */ }) {
                            Icon(Icons.Default.AddCircle, null, tint = MaterialTheme.colorScheme.onBackground)
                        }
                        
                        TextField(
                            value = messageText,
                            onValueChange = { messageText = it },
                            placeholder = { Text("Type", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)) },
                            modifier = Modifier.weight(1f),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                cursorColor = FigmaTeal
                            )
                        )
                        
                        IconButton(onClick = { /* Camera Action */ }) {
                            Icon(Icons.Default.CameraAlt, null, tint = MaterialTheme.colorScheme.onBackground)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                IconButton(
                    onClick = { /* Send or Mic Action */ },
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = if (messageText.isNotEmpty()) FigmaTeal else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f),
                        contentColor = MaterialTheme.colorScheme.onBackground
                    ),
                    modifier = Modifier.size(48.dp)
                ) {
                    if (messageText.isNotEmpty()) {
                        Icon(Icons.AutoMirrored.Filled.Send, "Send")
                    } else {
                        Icon(Icons.Default.Mic, "Mic")
                    }
                }
            }
        }
    }
}

@Composable
fun DateDivider(date: String) {
    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
        Surface(
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = date,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
fun ChatBubble(message: String, isSent: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        contentAlignment = if (isSent) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Surface(
            color = if (isSent) FigmaTeal.copy(alpha = 0.6f) else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f),
            shape = RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = if (isSent) 20.dp else 4.dp,
                bottomEnd = if (isSent) 4.dp else 20.dp
            ),
            modifier = Modifier.fillMaxWidth(0.75f)
        ) {
            Text(
                text = message,
                modifier = Modifier.padding(12.dp),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
