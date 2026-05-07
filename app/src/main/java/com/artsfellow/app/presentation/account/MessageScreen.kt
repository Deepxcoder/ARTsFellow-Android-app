package com.artsfellow.app.presentation.account

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.artsfellow.app.presentation.theme.DeepBlack
import com.artsfellow.app.presentation.components.EditorialHeader
import com.artsfellow.app.presentation.components.AuroraGlow
import androidx.compose.ui.unit.dp
import com.artsfellow.app.presentation.theme.SecondaryCyan

@Composable
fun MessageScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize().background(DeepBlack)) {
        AuroraGlow(color = SecondaryCyan, modifier = Modifier.align(Alignment.BottomStart))
        
        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            Spacer(modifier = Modifier.height(48.dp))
            EditorialHeader(title = "Messages", subtitle = "Contact the Curator")
            
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Messages (Placeholder)", color = Color.White)
            }
        }
    }
}
