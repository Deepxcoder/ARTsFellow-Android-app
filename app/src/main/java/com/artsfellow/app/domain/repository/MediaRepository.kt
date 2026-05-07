package com.artsfellow.app.domain.repository

import android.net.Uri

interface MediaRepository {
    suspend fun uploadMasterpiece(artistId: String, imageUri: Uri): Result<String>
    suspend fun uploadProfileImage(uid: String, imageUri: Uri): Result<String>
    suspend fun deleteImage(imageUrl: String): Result<Unit>
}
