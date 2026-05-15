package com.kashtakala.utils

/**
 * Material Calculator: Handles wood requirement calculations
 * Supports different furniture types and wood densities
 */
object MaterialCalculator {

    // Wood type density multipliers (relative to standard plywood)
    val woodTypeDensity = mapOf(
        "Plywood" to 1.0,
        "Teak" to 1.3,
        "Oak" to 1.2,
        "Pine" to 0.9,
        "Walnut" to 1.4,
        "Maple" to 1.1,
        "Mahogany" to 1.25
    )

    /**
     * Calculate square feet for flat furniture (tables, shelves, etc.)
     * @param length in feet
     * @param width in feet
     * @return square feet
     */
    fun calculateSquareFeet(length: Double, width: Double): Double {
        return length * width
    }

    /**
     * Calculate cubic feet for 3D furniture (cabinets, boxes, etc.)
     * @param length in feet
     * @param width in feet
     * @param height in feet
     * @return cubic feet
     */
    fun calculateCubicFeet(length: Double, width: Double, height: Double): Double {
        return length * width * height
    }

    /**
     * Get density multiplier for wood type
     * @param woodType e.g., "Plywood", "Teak", etc.
     * @return density multiplier
     */
    fun getWoodDensity(woodType: String): Double {
        return woodTypeDensity[woodType] ?: 1.0
    }

    /**
     * Calculate material requirement with density adjustment
     * @param squareFeet square feet of material
     * @param woodType wood type for density
     * @return adjusted material requirement
     */
    fun calculateMaterialWithDensity(squareFeet: Double, woodType: String): Double {
        val density = getWoodDensity(woodType)
        return squareFeet * density
    }

    /**
     * Get all available wood types
     */
    fun getAvailableWoodTypes(): List<String> {
        return woodTypeDensity.keys.toList()
    }

    /**
     * Get all available furniture types
     */
    fun getAvailableFurnitureTypes(): List<String> {
        return listOf(
            "Sofa",
            "Bed",
            "Cabinet",
            "Shelf",
            "Table",
            "Chair",
            "Desk",
            "Wardrobe",
            "Bookshelf",
            "Custom"
        )
    }
}
