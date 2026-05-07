package com.artsfellow.app.domain.repository

import com.artsfellow.app.domain.models.UserAccount
import com.artsfellow.app.domain.models.UserRole
import com.google.firebase.auth.AuthCredential
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun getAuthState(): Flow<UserAccount?>
    suspend fun signInWithEmail(email: String, password: String): Result<UserAccount>
    suspend fun signUpWithEmail(name: String, email: String, password: String, role: UserRole): Result<UserAccount>
    suspend fun signInAnonymously(): Result<UserAccount>
    suspend fun sendSignInLinkToEmail(email: String): Result<Unit>
    suspend fun signInWithEmailLink(email: String, emailLink: String): Result<UserAccount>
    suspend fun signInWithCredential(credential: AuthCredential): Result<UserAccount>
    suspend fun sendOtp(phoneNumber: String): Result<Unit>
    suspend fun verifyOtp(otp: String): Result<UserAccount>
    suspend fun updateProfile(name: String?, photoUrl: String?): Result<UserAccount>
    suspend fun updateEmail(newEmail: String): Result<Unit>
    suspend fun updatePassword(newPassword: String): Result<Unit>
    suspend fun signOut()
    suspend fun getUserRole(uid: String): UserRole
}
