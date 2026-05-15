package com.kashtakala.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Portfolio entity representing a photo of finished carpentry work
 */
@Entity(tableName = "portfolio")
data class PortfolioItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val imageUri: String, // Local file URI or drawable resource
    val createdAt: Long = System.currentTimeMillis()
)
