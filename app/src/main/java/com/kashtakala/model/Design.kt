package com.kashtakala.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Design entity representing a furniture design in the catalog
 */
@Entity(tableName = "designs")
data class Design(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val description: String,
    val category: String, // "Sofa", "Bed", "Cabinet", "Shelf", etc.
    val imageUrl: String, // Local drawable resource or URL
    val isFavorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
