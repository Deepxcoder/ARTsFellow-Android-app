package com.artsfellow.app.data.repository

import com.artsfellow.app.domain.models.UserAccount
import com.artsfellow.app.domain.models.UserRole
import com.artsfellow.app.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import com.google.firebase.auth.ActionCodeSettings
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.userProfileChangeRequest

class AuthRepositoryImpl(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : AuthRepository {

    override fun getAuthState(): Flow<UserAccount?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            val user = firebaseAuth.currentUser
            if (user != null) {
                // Fetch role from Firestore for the current session
                firestore.collection("users").document(user.uid).get()
                    .addOnSuccessListener { document ->
                        val roleStr = document.getString("role")
                        val role = UserRole.fromString(roleStr)
                        val photoUrl = document.getString("photoUrl") ?: user.photoUrl?.toString()
                        trySend(UserAccount(user.uid, user.email, user.phoneNumber, role, user.displayName, photoUrl))
                    }
                    .addOnFailureListener {
                        trySend(UserAccount(user.uid, user.email, user.phoneNumber, UserRole.CUSTOMER, user.displayName, user.photoUrl?.toString()))
                    }
            } else {
                trySend(null)
            }
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun signInWithEmail(email: String, password: String): kotlin.Result<UserAccount> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val user = result.user ?: throw Exception("Auth failed")
            val document = firestore.collection("users").document(user.uid).get().await()
            val roleStr = document.getString("role")
            val role = UserRole.fromString(roleStr)
            val photoUrl = document.getString("photoUrl") ?: user.photoUrl?.toString()
            kotlin.Result.success(UserAccount(user.uid, user.email, user.phoneNumber, role, user.displayName, photoUrl))
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun signUpWithEmail(name: String, email: String, password: String, role: UserRole): kotlin.Result<UserAccount> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user ?: throw Exception("Registration failed")
            
            // Set display name in Firebase Auth
            val profileUpdates = userProfileChangeRequest {
                displayName = name
            }
            user.updateProfile(profileUpdates).await()

            // Initialize user data in Firestore with provided role
            val userData = mapOf(
                "uid" to user.uid,
                "email" to email,
                "displayName" to name,
                "role" to role.name,
                "createdAt" to com.google.firebase.Timestamp.now(),
                "photoUrl" to null,
                "bio" to ""
            )
            firestore.collection("users").document(user.uid).set(userData).await()
            
            kotlin.Result.success(UserAccount(user.uid, email, null, role, name))
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun signInAnonymously(): kotlin.Result<UserAccount> {
        return try {
            val result = auth.signInAnonymously().await()
            val user = result.user ?: throw Exception("Anonymous sign-in failed")
            kotlin.Result.success(UserAccount(user.uid, null, null, UserRole.CUSTOMER, "Guest User"))
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun sendSignInLinkToEmail(email: String): kotlin.Result<Unit> {
        return try {
            val settings = ActionCodeSettings.newBuilder()
                .setUrl("https://arts-fellow.firebaseapp.com/finishSignUp")
                .setHandleCodeInApp(true)
                .setAndroidPackageName("com.artsfellow.app", true, "12")
                .build()
            auth.sendSignInLinkToEmail(email, settings).await()
            kotlin.Result.success(Unit)
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun signInWithEmailLink(email: String, emailLink: String): kotlin.Result<UserAccount> {
        return try {
            if (!auth.isSignInWithEmailLink(emailLink)) {
                throw Exception("Invalid email sign-in link")
            }
            val result = auth.signInWithEmailLink(email, emailLink).await()
            val user = result.user ?: throw Exception("Auth failed")
            val role = getUserRole(user.uid)
            kotlin.Result.success(UserAccount(user.uid, user.email, user.phoneNumber, role, user.displayName))
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun signInWithCredential(credential: AuthCredential): kotlin.Result<UserAccount> {
        return try {
            val result = auth.signInWithCredential(credential).await()
            val user = result.user ?: throw Exception("Credential sign-in failed")
            
            // Check if user exists in Firestore
            val document = firestore.collection("users").document(user.uid).get().await()
            
            val finalUserAccount = if (!document.exists()) {
                // Initialize new social login user
                val role = UserRole.CUSTOMER
                val userData = mapOf(
                    "uid" to user.uid,
                    "email" to user.email,
                    "displayName" to user.displayName,
                    "role" to role.name,
                    "createdAt" to com.google.firebase.Timestamp.now(),
                    "photoUrl" to user.photoUrl?.toString(),
                    "bio" to ""
                )
                firestore.collection("users").document(user.uid).set(userData).await()
                UserAccount(user.uid, user.email, user.phoneNumber, role, user.displayName, user.photoUrl?.toString())
            } else {
                val roleStr = document.getString("role")
                val role = UserRole.fromString(roleStr)
                val photoUrl = document.getString("photoUrl") ?: user.photoUrl?.toString()
                UserAccount(user.uid, user.email, user.phoneNumber, role, user.displayName, photoUrl)
            }
            
            kotlin.Result.success(finalUserAccount)
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun sendOtp(phoneNumber: String): kotlin.Result<Unit> {
        // Implementation for Phone Auth goes here using PhoneAuthProvider
        return kotlin.Result.success(Unit) 
    }

    override suspend fun verifyOtp(otp: String): kotlin.Result<UserAccount> {
        return try {
            // Placeholder: Log in as guest for now to simulate success
            val result = auth.signInAnonymously().await()
            val user = result.user ?: throw Exception("OTP verification failed")
            kotlin.Result.success(UserAccount(user.uid, null, null, UserRole.CUSTOMER, "OTP User"))
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun updateProfile(name: String?, photoUrl: String?): kotlin.Result<UserAccount> {
        return try {
            val user = auth.currentUser ?: throw Exception("No authenticated user")
            val profileUpdates = userProfileChangeRequest {
                name?.let { displayName = it }
                photoUrl?.let { photoUri = android.net.Uri.parse(it) }
            }
            user.updateProfile(profileUpdates).await()
            
            // Sync with Firestore
            val updateData = mutableMapOf<String, Any>()
            name?.let { updateData["displayName"] = it }
            photoUrl?.let { updateData["photoUrl"] = it }
            
            if (updateData.isNotEmpty()) {
                firestore.collection("users").document(user.uid).update(updateData).await()
            }
            
            val document = firestore.collection("users").document(user.uid).get().await()
            val roleStr = document.getString("role")
            val role = UserRole.fromString(roleStr)
            val finalPhotoUrl = document.getString("photoUrl") ?: user.photoUrl?.toString()
            
            kotlin.Result.success(UserAccount(user.uid, user.email, user.phoneNumber, role, user.displayName, finalPhotoUrl))
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun updateEmail(newEmail: String): kotlin.Result<Unit> {
        return try {
            val user = auth.currentUser ?: throw Exception("No authenticated user")
            user.verifyBeforeUpdateEmail(newEmail, null).await()
            // Sync with Firestore
            firestore.collection("users").document(user.uid).update("email", newEmail).await()
            kotlin.Result.success(Unit)
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun updatePassword(newPassword: String): kotlin.Result<Unit> {
        return try {
            val user = auth.currentUser ?: throw Exception("No authenticated user")
            user.updatePassword(newPassword).await()
            kotlin.Result.success(Unit)
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    override suspend fun signOut() {
        auth.signOut()
    }

    override suspend fun getUserRole(uid: String): UserRole {
        return try {
            val document = firestore.collection("users").document(uid).get().await()
            val roleStr = document.getString("role")
            UserRole.fromString(roleStr)
        } catch (e: Exception) {
            UserRole.CUSTOMER
        }
    }
}
