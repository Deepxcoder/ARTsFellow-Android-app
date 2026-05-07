package com.artsfellow.app.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.artsfellow.app.R
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.auth.shared.*
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.GoogleAuthProvider
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.common.api.ApiException

@Composable
fun LoginScreen(navController: NavController, authViewModel: AuthViewModel) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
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

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        LiveBackground()
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp, start = 24.dp, end = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // New Brand Logo
            BrandLogo()
            
            Spacer(modifier = Modifier.height(48.dp))
            
            EditorialHeader(
                title = "Digital Sanctuary",
                subtitle = "ENTER YOUR CREDENTIALS TO ACCESS"
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            ArtisticLoginTabs(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
            
            Spacer(modifier = Modifier.height(32.dp))
            
            when (selectedTab) {
                0 -> { // Email
                    PremiumTextField(
                        value = email, 
                        onValueChange = { email = it }, 
                        label = "Fellowship Email",
                        placeholder = "your@email.com"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    PremiumTextField(
                        value = password, 
                        onValueChange = { password = it }, 
                        label = "Secret Key", 
                        isPassword = true
                    )
                }
                1 -> PremiumTextField(value = phone, onValueChange = { phone = it }, label = "Communication Line", placeholder = "+91 99999 99999")
                2 -> Box(modifier = Modifier.fillMaxWidth().height(150.dp), contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.QrCodeScanner, 
                        contentDescription = null, 
                        tint = FigmaTeal, 
                        modifier = Modifier.size(100.dp).clickable { navController.navigate(Screen.LoginQR.route) }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(40.dp))
            
            PremiumButton(
                text = if (selectedTab == 1) "GET VERIFICATION CODE" else "SIGN IN",
                onClick = { 
                    if (selectedTab == 0) {
                        authViewModel.signInWithEmail(email, password)
                    } else if (selectedTab == 1) {
                        navController.navigate(Screen.LoginOTP.route)
                    }
                },
                isLoading = authState is AuthState.Loading
            )

            if (authState is AuthState.Error) {
                Text(
                    text = (authState as AuthState.Error).message,
                    color = Color.Red.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 16.dp)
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

            Spacer(modifier = Modifier.height(60.dp))

            Row(modifier = Modifier.padding(bottom = 24.dp)) {
                Text(
                    text = "New to ArtsFellow? ",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
                Text(
                    text = "Join now",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = FigmaTeal,
                    modifier = Modifier.clickable { navController.navigate(Screen.SignUp.route) }
                )
            }
        }
    }
}
