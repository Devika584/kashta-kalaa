package com.kashtakala.utils

/**
 * Price Calculator: Handles quote generation and cost calculations
 */
object PriceCalculator {

    /**
     * Calculate total material cost
     * @param materialQuantity square feet or cubic feet
     * @param costPerUnit cost per square foot or cubic foot
     * @return total material cost
     */
    fun calculateMaterialCost(materialQuantity: Double, costPerUnit: Double): Double {
        return materialQuantity * costPerUnit
    }

    /**
     * Calculate total labor cost
     * @param laborCostPerUnit cost per unit (hour, day, etc.)
     * @param units number of units (hours, days, etc.)
     * @return total labor cost
     */
    fun calculateLaborCost(laborCostPerUnit: Double, units: Double): Double {
        return laborCostPerUnit * units
    }

    /**
     * Calculate rough total (material + labor)
     * @param materialCost total material cost
     * @param laborCost total labor cost
     * @return rough total cost
     */
    fun calculateRoughTotal(materialCost: Double, laborCost: Double): Double {
        return materialCost + laborCost
    }

    /**
     * Calculate with profit margin
     * @param baseTotal base total cost
     * @param profitMarginPercent profit margin percentage (e.g., 20 for 20%)
     * @return total with profit margin
     */
    fun calculateWithProfitMargin(
        baseTotal: Double,
        profitMarginPercent: Double
    ): Double {
        return baseTotal + (baseTotal * (profitMarginPercent / 100))
    }

    /**
     * Estimate labor hours based on furniture type and complexity
     * @param furnitureType type of furniture
     * @return estimated labor hours
     */
    fun estimateLaborHours(furnitureType: String): Double {
        return when (furnitureType.toLowerCase()) {
            "shelf" -> 2.0
            "table" -> 4.0
            "chair" -> 3.0
            "sofa" -> 8.0
            "bed" -> 6.0
            "cabinet" -> 5.0
            "wardrobe" -> 10.0
            "bookshelf" -> 4.5
            "desk" -> 5.5
            else -> 5.0 // default estimate
        }
    }

    /**
     * Round to 2 decimal places
     */
    fun roundToTwoDecimals(value: Double): Double {
        return (value * 100).toInt() / 100.0
    }
}
