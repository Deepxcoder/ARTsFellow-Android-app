package com.artsfellow.app.presentation.commission

import androidx.compose.foundation.background
import androidx.compose.foundation.border

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*

@Composable
fun CommissionScreen(navController: NavController) {
    var description by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    var style by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Atmospheric Background
        AuroraGlow(
            color = PrimaryTeal,
            modifier = Modifier.align(Alignment.TopStart).offset(x = (-100).dp, y = 100.dp)
        )
        AuroraGlow(
            color = SecondaryCyan,
            modifier = Modifier.align(Alignment.BottomEnd).offset(x = 100.dp, y = (-100).dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(64.dp))
            
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
                    .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onBackground)
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            EditorialHeader(
                title = "COMMISSION\nREQUEST",
                subtitle = "CURATE YOUR OWN VISION"
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 24.dp
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    PremiumTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = "Project Vision",
                        singleLine = false,
                        modifier = Modifier.height(120.dp)
                    )
                    
                    PremiumTextField(
                        value = style,
                        onValueChange = { style = it },
                        label = "Aesthetic Preference"
                    )
                    
                    PremiumTextField(
                        value = budget,
                        onValueChange = { budget = it },
                        label = "Target Investment (ALX)"
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            PremiumButton(
                text = "Dispatch Request",
                onClick = { /* Send */ }
            )
            
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}
