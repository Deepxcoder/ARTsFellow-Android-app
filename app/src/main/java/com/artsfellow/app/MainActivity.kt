package com.artsfellow.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.artsfellow.app.data.repository.AuthRepositoryImpl
import com.artsfellow.app.presentation.auth.AuthViewModel
import com.artsfellow.app.presentation.navigation.AppNavigation
import com.artsfellow.app.presentation.theme.ARTsFellowTheme
import com.artsfellow.app.presentation.theme.LocalThemeMode
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {

    private lateinit var authViewModel: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Manual DI Setup
        val authRepository = AuthRepositoryImpl(
            auth = FirebaseAuth.getInstance(),
            firestore = com.google.firebase.firestore.FirebaseFirestore.getInstance()
        )
        authViewModel = AuthViewModel(authRepository)
        
        // Initialize Local Database for offline support
        com.artsfellow.app.domain.repository.LocalDatabaseRepository.initialize(this)
        
        // Removed: authViewModel.signOut() - This was causing the app to reset unnecessarily on recreation.

        // Handle the intent if app was launched from a link
        handleIntent(intent)

        setContent {
            val systemInDark = androidx.compose.foundation.isSystemInDarkTheme()
            val isDarkMode = remember { mutableStateOf(systemInDark) }
            
            // Sync with system theme if it changes
            androidx.compose.runtime.LaunchedEffect(systemInDark) {
                isDarkMode.value = systemInDark
            }

            CompositionLocalProvider(LocalThemeMode provides isDarkMode) {
                ARTsFellowTheme(darkTheme = isDarkMode.value) {
                    val navController = rememberNavController()

                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AppNavigation(navController, authViewModel)
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        val data = intent?.data ?: return
        val url = data.toString()
        
        // Retrieve stored email for passwordless auth
        val sharedPrefs = getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
        val email = sharedPrefs.getString("pending_email", null)
        
        if (email != null && url.isNotEmpty()) {
            authViewModel.handleEmailLink(email, url)
            // Clear the pending email after use
            sharedPrefs.edit().remove("pending_email").apply()
        }
    }
}
