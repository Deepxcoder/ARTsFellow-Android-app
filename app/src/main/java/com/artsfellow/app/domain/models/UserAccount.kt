package com.artsfellow.app.domain.models

data class UserAccount(
    val uid: String,
    val email: String?,
    val phoneNumber: String?,
    val role: UserRole = UserRole.CUSTOMER,
    val displayName: String? = null,
    val photoUrl: String? = null
)
