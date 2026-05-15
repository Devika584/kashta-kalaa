package com.kashtakala.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Quote entity representing a price quote for a customer
 */
@Entity(tableName = "quotes")
data class Quote(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val customerName: String,
    val designId: Int,
    val designName: String,
    val furnitureType: String, // "Sofa", "Bed", "Cabinet", etc.
    val woodType: String, // "Plywood", "Teak", "Oak", etc.
    val length: Double, // in feet
    val width: Double, // in feet
    val height: Double, // in feet
    val squareFeet: Double, // calculated
    val cubicFeet: Double, // calculated
    val materialCostPerUnit: Double, // cost per sq ft or cu ft
    val materialCost: Double, // total material cost (calculated)
    val woodTypeDensity: Double, // multiplier for wood type
    val laborCost: Double, // labor cost per unit
    val totalLaborCost: Double, // total labor cost (calculated)
    val roughTotal: Double, // total cost (material + labor)
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val quoteName: String = "Quote - ${System.currentTimeMillis()}"
)
