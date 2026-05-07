package com.artsfellow.app.presentation.auth

import androidx.compose.foundation.border
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.artsfellow.app.R
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*
import com.artsfellow.app.domain.models.UserRole
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.GoogleAuthProvider
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.gms.common.api.ApiException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    navController: NavController,
    authViewModel: AuthViewModel
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("COLLECTOR") }
    var showVerificationDialog by remember { mutableStateOf(false) }
    var verificationCode by remember { mutableStateOf("") }
    var showArtistRegDialog by remember { mutableStateOf(false) }

    val authState by authViewModel.authState.collectAsState()
    val context = LocalContext.current

    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)!!
            val credential = GoogleAuthProvider.getCredential(account.idToken, null)
            authViewModel.signInWithCredential(credential)
        } catch (e: ApiException) {
            // Handle error
        }
    }

    fun startGoogleSignIn() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(context.getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        val googleSignInClient = GoogleSignIn.getClient(context, gso)
        googleSignInLauncher.launch(googleSignInClient.signInIntent)
    }

    if (showVerificationDialog) {
        VerificationCodeDialog(
            code = verificationCode,
            onCodeChange = { if (it.length <= 6) verificationCode = it },
            onVerify = {
                showVerificationDialog = false
                Toast.makeText(context, "VERIFICATION CONFIRMED", Toast.LENGTH_SHORT).show()
            },
            onDismiss = { showVerificationDialog = false }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Atmospheric Background
        AuroraGlow(
            color = SecondaryCyan,
            modifier = Modifier.align(Alignment.TopStart).offset(x = (-100).dp, y = 100.dp)
        )
        AuroraGlow(
            color = TertiaryGold,
            modifier = Modifier.align(Alignment.BottomEnd).offset(x = 100.dp, y = (-100).dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))
            
            EditorialHeader(
                title = "Join the Fellowship",
                subtitle = "Start your artistic journey with us"
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            GlassCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(28.dp)) {
                    Text(
                        text = "ACCOUNT REGISTRATION",
                        style = MaterialTheme.typography.labelSmall,
                        color = TertiaryGold,
                        letterSpacing = 1.sp
                    )

                    PremiumRoleSelection(
                        selectedRole = selectedRole,
                        onRoleSelected = { selectedRole = it }
                    )
                    
                    val nameLabel = when (selectedRole) {
                        "ARTIST" -> "Artist Identity"
                        "ADMIN" -> "Administrator Identity"
                        else -> "Collector Identity"
                    }
                    val emailLabel = when (selectedRole) {
                        "ARTIST" -> "Fellowship Email"
                        "ADMIN" -> "Admin Access Email"
                        else -> "Collector Email"
                    }
                    val passwordLabel = when (selectedRole) {
                        "ARTIST" -> "Guardian Key"
                        "ADMIN" -> "Master Key"
                        else -> "Secure Key"
                    }

                    PremiumTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = nameLabel
                    )
                    
                    PremiumTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = emailLabel
                    )
                    
                    PremiumTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = passwordLabel,
                        isPassword = true
                    )
                    
                    PremiumButton(
                        text = "CREATE ACCOUNT",
                        onClick = { 
                            val role = UserRole.fromString(selectedRole)
                            if (role == UserRole.ARTIST) {
                                showArtistRegDialog = true
                            } else {
                                authViewModel.signUpWithEmail(name, email, password, role)
                            }
                        },
                        isLoading = authState is AuthState.Loading
                    )
                }
            }

            if (showArtistRegDialog) {
                BasicAlertDialog(
                    onDismissRequest = { showArtistRegDialog = false },
                    properties = DialogProperties(usePlatformDefaultWidth = false)
                ) {
                    GlassCard(modifier = Modifier.padding(32.dp)) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(24.dp)) {
                            Text(
                                text = "Let's say, create your studio.",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                textAlign = TextAlign.Center,
                                color = Color.White
                            )
                            PremiumButton(
                                text = "Get Started",
                                onClick = {
                                    showArtistRegDialog = false
                                    navController.navigate(Screen.ArtistRegistration.route)
                                }
                            )
                        }
                    }
                }
            }
            
            if (authState is AuthState.Error) {
                Text(
                    text = (authState as AuthState.Error).message.uppercase(),
                    color = Color.Red.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(top = 24.dp),
                    letterSpacing = 1.sp
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "or continue with", 
                style = MaterialTheme.typography.labelSmall, 
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Circular Google Button
            Surface(
                modifier = Modifier
                    .size(48.dp)
                    .clickable { startGoogleSignIn() },
                shape = androidx.compose.foundation.shape.CircleShape,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_google),
                        contentDescription = "Google Icon",
                        modifier = Modifier.size(24.dp),
                        tint = Color.Unspecified
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Row(
                modifier = Modifier
                    .clickable { navController.navigate(Screen.Login.route) }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already a member? ",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                    letterSpacing = 1.sp
                )
                Text(
                    text = "Sign In",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = SecondaryCyan,
                    letterSpacing = 1.sp
                )
            }
            
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerificationCodeDialog(
    code: String,
    onCodeChange: (String) -> Unit,
    onVerify: () -> Unit,
    onDismiss: () -> Unit
) {
    BasicAlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.padding(horizontal = 16.dp),
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        GlassCard(
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(
                    text = "Verification",
                    style = MaterialTheme.typography.labelSmall,
                    color = TertiaryGold,
                    letterSpacing = 1.sp
                )
                
                Text(
                    text = "Please enter the 6-digit verification code sent to your email address.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                )
                
                PremiumTextField(
                    value = code,
                    onValueChange = onCodeChange,
                    label = "Verification Code"
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    PremiumButton(
                        text = "Cancel",
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        isSecondary = true
                    )
                    
                    PremiumButton(
                        text = "Verify",
                        onClick = onVerify,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
