package com.artsfellow.app.presentation.registration

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.artsfellow.app.presentation.theme.*
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.R
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun ArtistRegScreen(navController: NavController) {
    var step by remember { mutableIntStateOf(1) }
    var name by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))
            
            Text(
                text = "Artist Registration",
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Dynamic Progress Bar
            ArtistRegProgressBar(progress = step / 3f)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = when(step) {
                    1 -> "Identification"
                    2 -> "Studio Details"
                    else -> "Complete"
                },
                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            when (step) {
                1 -> {
                    IdentificationStep(
                        name = name,
                        onNameChange = { name = it },
                        mobile = mobile,
                        onMobileChange = { mobile = it },
                        email = email,
                        onEmailChange = { email = it },
                        password = password,
                        onPasswordChange = { password = it },
                        onContinue = { step = 2 }
                    )
                }
                2 -> {
                    StudioDetailsStep(
                        onContinue = { step = 3 }
                    )
                }
                else -> {
                    RegistrationCompleteStep {
                        navController.popBackStack()
                    }
                }
            }
        }
    }
}

@Composable
fun ArtistRegProgressBar(progress: Float) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(12.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color.White.copy(alpha = 0.1f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress)
                .fillMaxHeight()
                .background(Brush.horizontalGradient(listOf(SecondaryCyan, Color.White.copy(alpha = 0.5f))))
        )
    }
}

@Composable
fun IdentificationStep(
    name: String, onNameChange: (String) -> Unit,
    mobile: String, onMobileChange: (String) -> Unit,
    email: String, onEmailChange: (String) -> Unit,
    password: String, onPasswordChange: (String) -> Unit,
    onContinue: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Text(
                text = "Create your Studio",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            
            RegistrationTextField(value = name, onValueChange = onNameChange, label = "Full name")
            RegistrationTextField(value = mobile, onValueChange = onMobileChange, label = "Mobile Number")
            RegistrationTextField(value = email, onValueChange = onEmailChange, label = "Email Address")
            RegistrationTextField(value = password, onValueChange = onPasswordChange, label = "Create Password", isPassword = true)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(28.dp),
                border = BorderStroke(1.dp, SecondaryCyan)
            ) {
                Text("Continue", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun StudioDetailsStep(onContinue: () -> Unit) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
            Text(
                text = "Studio Information",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            
            RegistrationTextField(value = "", onValueChange = {}, label = "Studio Name")
            RegistrationTextField(value = "", onValueChange = {}, label = "Artist Bio", singleLine = false)
            
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(28.dp),
                border = BorderStroke(1.dp, SecondaryCyan)
            ) {
                Text("Next Step", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun RegistrationCompleteStep(onDone: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Registration Complete!", color = Color.White, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onDone, colors = ButtonDefaults.buttonColors(containerColor = SecondaryCyan)) {
            Text("Go to Login", color = Color.Black)
        }
    }
}

@Composable
fun RegistrationTextField(
    value: String, 
    onValueChange: (String) -> Unit, 
    label: String,
    isPassword: Boolean = false,
    singleLine: Boolean = true
) {
    Column {
        Text(text = label, color = Color.White.copy(alpha = 0.7f), style = MaterialTheme.typography.labelMedium)
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(24.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White.copy(alpha = 0.1f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.1f),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = SecondaryCyan,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            singleLine = singleLine,
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NeonTextField(value: String, onValueChange: (String) -> Unit, label: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelSmall, color = VibrantCyan.copy(alpha = 0.7f))
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .border(2.dp, VibrantCyan, RoundedCornerShape(8.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                unfocusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = VibrantCyan,
                focusedTextColor = MaterialTheme.colorScheme.onBackground
            )
        )
    }
}
