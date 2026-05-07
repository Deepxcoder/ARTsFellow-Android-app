package com.artsfellow.app.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.artsfellow.app.presentation.auth.shared.GlassInput
import com.artsfellow.app.presentation.auth.shared.LiveWallpaperBackground
import com.artsfellow.app.presentation.theme.FigmaTeal
import androidx.compose.runtime.collectAsState
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.domain.models.UserRole

@Composable
fun LoginOTPScreen(navController: NavController, authViewModel: AuthViewModel) {
    var otp by remember { mutableStateOf("") }
    val authState by authViewModel.authState.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        LiveWallpaperBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Authentication",
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp),
                color = MaterialTheme.colorScheme.onBackground
            )
            
            Spacer(modifier = Modifier.height(32.dp))

            GlassInput(
                label = "Verification Code",
                value = otp,
                onValueChange = { if (it.length <= 6) otp = it },
                icon = Icons.Default.Phone
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { authViewModel.verifyOtp(otp) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = FigmaTeal),
                shape = RoundedCornerShape(12.dp),
                enabled = otp.length == 6 && authState !is AuthState.Loading
            ) {
                if (authState is AuthState.Loading) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.background, modifier = Modifier.size(24.dp))
                } else {
                    Text(
                        text = "Verify Code",
                        color = MaterialTheme.colorScheme.background,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    )
                }
            }
        }
    }
}
