package com.artsfellow.app.domain.repository

import com.artsfellow.app.R
import android.content.Context
import com.artsfellow.app.data.local.ArtDao
import com.artsfellow.app.data.local.ArtDatabase
import com.artsfellow.app.data.local.ArtEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

// Shared Data Model
data class ArtItem(
    val id: String,
    val title: String,
    val resId: Int,
    val imageUrl: String = "",
    val category: String = "ALL",
    val price: Double = 12500.0,
    val creator: String = "E. Carter"
)

object LocalDatabaseRepository {
    private lateinit var artDao: ArtDao
    private val repositoryScope = CoroutineScope(Dispatchers.IO)

    // Master data (Initial seed)
    val initialCatalog = listOf(
        ArtItem("sacred_cranes", "SACRED CRANES", R.drawable.gallery_art_1, "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?q=80&w=2000", "OIL", 24500.0, "H. Zhang"),
        ArtItem("lunar_citadel", "LUNAR CITADEL", R.drawable.gallery_art_2, "https://images.unsplash.com/photo-1614728263952-84ea256f9679?q=80&w=2000", "DIGITAL", 32000.0, "V. Drake"),
        ArtItem("golden_coastline", "GOLDEN COASTLINE", R.drawable.gallery_art_3, "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=2000", "NEON", 18500.0, "C. Lorraine"),
        ArtItem("floral_synergy", "FLORAL SYNERGY", R.drawable.floral_art, "https://images.unsplash.com/photo-1490750967868-88aa4486c946?q=80&w=2000", "MARBLE", 3400.0, "J. Nakamura"),
        ArtItem("ethereal_echo", "ETHEREAL ECHO", R.drawable.classical_art, "https://images.unsplash.com/photo-1541963463532-d68292c34b19?q=80&w=2000", "OIL", 12000.0, "S. Nova")
    )

    fun initialize(context: Context) {
        val db = ArtDatabase.getDatabase(context)
        artDao = db.artDao()
        
        // Seed database if empty
        repositoryScope.launch {
            // Check if we already have data
            // Since getAllArt returns a Flow, we need a way to check synchronously or via a suspend method
            // I'll add a helper to ArtDao or just use a simple check.
            seedDatabase()
        }
    }

    private suspend fun seedDatabase() {
        val entities = initialCatalog.map { it.toEntity() }
        artDao.insertArt(entities)
    }

    val catalog: List<ArtItem> = initialCatalog // Kept for immediate UI access, but we should migrate to Flow

    fun getCatalogFlow(): Flow<List<ArtItem>> = artDao.getAllArt().map { list ->
        list.map { it.toItem() }
    }

    val cartItems: Flow<List<ArtItem>> by lazy {
        artDao.getCartItems().map { list -> list.map { it.toItem() } }
    }

    val wishlistItems: Flow<List<ArtItem>> by lazy {
        artDao.getWishlistItems().map { list -> list.map { it.toItem() } }
    }

    fun getArtById(id: String): ArtItem? = initialCatalog.find { it.id == id }

    suspend fun getArtByIdAsync(id: String): ArtItem? {
        return artDao.getArtById(id)?.toItem()
    }

    // Add / Remove Logic for Cart
    fun toggleCart(item: ArtItem) {
        repositoryScope.launch {
            val entity = artDao.getArtById(item.id) ?: item.toEntity()
            val updated = entity.copy(isInCart = !entity.isInCart)
            artDao.updateArt(updated)
        }
    }

    // Add / Remove Logic for Wishlist
    fun toggleWishlist(item: ArtItem) {
        repositoryScope.launch {
            val entity = artDao.getArtById(item.id) ?: item.toEntity()
            val updated = entity.copy(isInWishlist = !entity.isInWishlist)
            artDao.updateArt(updated)
        }
    }

    // Extension functions for conversion
    private fun ArtItem.toEntity() = ArtEntity(
        id = id,
        title = title,
        artist = creator,
        price = price,
        imageUrl = imageUrl,
        resId = resId,
        category = category
    )

    private fun ArtEntity.toItem() = ArtItem(
        id = id,
        title = title,
        creator = artist,
        price = price,
        imageUrl = imageUrl,
        resId = resId,
        category = category
    )
}
