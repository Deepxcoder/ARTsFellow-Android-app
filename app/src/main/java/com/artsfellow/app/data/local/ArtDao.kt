package com.artsfellow.app.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ArtDao {
    @Query("SELECT * FROM art_catalog")
    fun getAllArt(): Flow<List<ArtEntity>>

    @Query("SELECT * FROM art_catalog WHERE id = :id")
    suspend fun getArtById(id: String): ArtEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArt(art: List<ArtEntity>)

    @Update
    suspend fun updateArt(art: ArtEntity)

    @Query("SELECT * FROM art_catalog WHERE isInCart = 1")
    fun getCartItems(): Flow<List<ArtEntity>>

    @Query("SELECT * FROM art_catalog WHERE isInWishlist = 1")
    fun getWishlistItems(): Flow<List<ArtEntity>>
}
