# Price Calculator Documentation

## Overview

The Price Calculator handles all cost-related computations for generating price quotes.

## Key Functions

### calculateMaterialCost(quantity, costPerUnit)
Calculates total material cost.

```kotlin
val materialCost = PriceCalculator.calculateMaterialCost(15.6, 500.0)
// Returns: 7800.0
```

### calculateLaborCost(costPerUnit, units)
Calculates total labor cost.

```kotlin
val laborCost = PriceCalculator.calculateLaborCost(200.0, 8.0)
// Returns: 1600.0 (200 per hour × 8 hours)
```

### calculateRoughTotal(materialCost, laborCost)
Calculates the combined total cost.

```kotlin
val total = PriceCalculator.calculateRoughTotal(7800.0, 1600.0)
// Returns: 9400.0
```

### calculateWithProfitMargin(baseTotal, profitMarginPercent)
Adds profit margin to the base cost.

```kotlin
val finalPrice = PriceCalculator.calculateWithProfitMargin(9400.0, 20.0)
// Returns: 11280.0 (20% markup)
```

### estimateLaborHours(furnitureType)
Estimates standard labor hours based on furniture type.

```kotlin
val hours = PriceCalculator.estimateLaborHours("Sofa")
// Returns: 8.0 hours
```

## Labor Hour Estimates

| Furniture Type | Estimated Hours |
|---|---|
| Shelf | 2.0 |
| Table | 4.0 |
| Chair | 3.0 |
| Sofa | 8.0 |
| Bed | 6.0 |
| Cabinet | 5.0 |
| Wardrobe | 10.0 |
| Bookshelf | 4.5 |
| Desk | 5.5 |
| Custom | 5.0 |

## Example: Complete Quote Calculation

```kotlin
// Material cost: 500 per sq ft, 15.6 sq ft needed
val materialCost = PriceCalculator.calculateMaterialCost(15.6, 500.0)  // 7800

// Labor: 200 per hour, 8 hours needed
val laborCost = PriceCalculator.calculateLaborCost(200.0, 8.0)  // 1600

// Total
val baseTotal = PriceCalculator.calculateRoughTotal(materialCost, laborCost)  // 9400

// Apply 20% profit margin
val finalPrice = PriceCalculator.calculateWithProfitMargin(baseTotal, 20.0)  // 11280

println("Material Cost: ₹$materialCost")
println("Labor Cost: ₹$laborCost")
println("Base Total: ₹$baseTotal")
println("Final Price (20% margin): ₹$finalPrice")
```
