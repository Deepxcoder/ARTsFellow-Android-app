package com.artsfellow.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "art_catalog")
data class ArtEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artist: String,
    val price: Double,
    val imageUrl: String,
    val resId: Int,
    val category: String,
    val isInCart: Boolean = false,
    val isInWishlist: Boolean = false
)
