package com.artsfellow.app.data.repository

import android.net.Uri
import com.artsfellow.app.domain.repository.MediaRepository
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.util.UUID

class MediaRepositoryImpl(
    private val storage: FirebaseStorage = FirebaseStorage.getInstance()
) : MediaRepository {

    override suspend fun uploadMasterpiece(artistId: String, imageUri: Uri): Result<String> {
        return try {
            val fileName = "${UUID.randomUUID()}.jpg"
            val ref = storage.reference.child("masterpieces/$artistId/$fileName")
            ref.putFile(imageUri).await()
            val downloadUrl: Uri = ref.downloadUrl.await()
            Result.success(downloadUrl.toString())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun uploadProfileImage(uid: String, imageUri: Uri): Result<String> {
        return try {
            val ref = storage.reference.child("profiles/$uid/avatar.jpg")
            ref.putFile(imageUri).await()
            val downloadUrl: Uri = ref.downloadUrl.await()
            Result.success(downloadUrl.toString())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteImage(imageUrl: String): Result<Unit> {
        return try {
            val ref = storage.getReferenceFromUrl(imageUrl)
            ref.delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
