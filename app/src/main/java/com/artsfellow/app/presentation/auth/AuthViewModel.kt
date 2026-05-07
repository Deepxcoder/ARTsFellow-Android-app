package com.artsfellow.app.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.artsfellow.app.domain.models.UserAccount
import com.artsfellow.app.domain.models.UserRole
import com.artsfellow.app.domain.repository.AuthRepository
import com.google.firebase.auth.AuthCredential
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val user: UserAccount) : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel(
    private val repository: AuthRepository 
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    private val _currentUser = MutableStateFlow<UserAccount?>(null)
    val currentUser: StateFlow<UserAccount?> = _currentUser

    init {
        viewModelScope.launch {
            repository.getAuthState().collect { user ->
                _currentUser.value = user
                if (user != null) {
                    _authState.value = AuthState.Success(user)
                } else {
                    _authState.value = AuthState.Idle
                }
            }
        }
    }

    fun signInWithEmail(email: String, password: String) {
        viewModelScope.launch {
            if (email.isBlank() || password.isBlank()) {
                _authState.value = AuthState.Error("Please enter both email and password")
                return@launch
            }

            _authState.value = AuthState.Loading
            val cleanEmail = email.trim().lowercase()
            
            // Demo credentials bypass for quick testing
            val isDemoUser = cleanEmail in listOf("admin", "admin@artsfellow.com", "artist", "artist@artsfellow.com", "customer", "customer@artsfellow.com")
            
            if (isDemoUser) {
                when {
                    (cleanEmail == "admin@artsfellow.com" || cleanEmail == "admin") && password == "admin123" -> {
                        val admin = UserAccount("demo_admin", "admin@artsfellow.com", null, UserRole.ADMIN, "System Admin")
                        _authState.value = AuthState.Success(admin)
                        _currentUser.value = admin
                    }
                    (cleanEmail == "artist@artsfellow.com" || cleanEmail == "artist") && password == "artist123" -> {
                        val artist = UserAccount("demo_artist", "artist@artsfellow.com", null, UserRole.ARTIST, "Master Artist")
                        _authState.value = AuthState.Success(artist)
                        _currentUser.value = artist
                    }
                    (cleanEmail == "customer@artsfellow.com" || cleanEmail == "customer") && password == "customer123" -> {
                        val customer = UserAccount("demo_customer", "customer@artsfellow.com", null, UserRole.CUSTOMER, "Valued Customer")
                        _authState.value = AuthState.Success(customer)
                        _currentUser.value = customer
                    }
                    else -> {
                        _authState.value = AuthState.Error("Invalid demo password. Try ${cleanEmail}123")
                    }
                }
                return@launch
            }
            
            // Real Firebase authentication for non-demo users
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
                _authState.value = AuthState.Error("Please enter a valid email address")
                return@launch
            }

            repository.signInWithEmail(email, password)
                .onSuccess { user ->
                    _authState.value = AuthState.Success(user)
                    _currentUser.value = user
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Authentication failed")
                }
        }
    }

    fun signUpWithEmail(name: String, email: String, password: String, role: UserRole) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.signUpWithEmail(name, email, password, role)
                .onSuccess { user ->
                    _authState.value = AuthState.Success(user)
                    _currentUser.value = user
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Registration failed")
                }
        }
    }

    fun signInAnonymously() {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.signInAnonymously()
                .onSuccess { user ->
                    _authState.value = AuthState.Success(user)
                    _currentUser.value = user
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Guest login failed")
                }
        }
    }

    fun sendSignInLink(email: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.sendSignInLinkToEmail(email)
                .onSuccess {
                    _authState.value = AuthState.Idle
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Failed to send link")
                }
        }
    }

    fun handleEmailLink(email: String, link: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.signInWithEmailLink(email, link)
                .onSuccess { user ->
                    _authState.value = AuthState.Success(user)
                    _currentUser.value = user
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Email link sign-in failed")
                }
        }
    }

    fun signInWithCredential(credential: AuthCredential) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.signInWithCredential(credential)
                .onSuccess { user ->
                    _authState.value = AuthState.Success(user)
                    _currentUser.value = user
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Social sign-in failed")
                }
        }
    }

    fun updateProfile(name: String?, photoUrl: String?) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.updateProfile(name, photoUrl)
                .onSuccess { user ->
                    _authState.value = AuthState.Success(user)
                    _currentUser.value = user
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Update failed")
                }
        }
    }

    fun updateEmail(newEmail: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.updateEmail(newEmail)
                .onSuccess {
                    _authState.value = AuthState.Idle
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Email update failed")
                }
        }
    }

    fun updatePassword(newPassword: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.updatePassword(newPassword)
                .onSuccess {
                    _authState.value = AuthState.Idle
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "Password update failed")
                }
        }
    }

    fun verifyOtp(otp: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            repository.verifyOtp(otp)
                .onSuccess { user ->
                    _authState.value = AuthState.Success(user)
                    _currentUser.value = user
                }
                .onFailure { error ->
                    _authState.value = AuthState.Error(error.message ?: "OTP verification failed")
                }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            repository.signOut()
            _authState.value = AuthState.Idle
            _currentUser.value = null
        }
    }
}
