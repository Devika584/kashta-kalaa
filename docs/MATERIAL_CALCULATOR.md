# Material Calculator Documentation

## Overview

The Material Calculator is the core utility for estimating wood requirements based on furniture dimensions and wood type.

## Key Functions

### calculateSquareFeet(length, width)
Calculates the surface area for flat furniture (tables, shelves, etc.)

```kotlin
val squareFeet = MaterialCalculator.calculateSquareFeet(4.0, 3.0)
// Returns: 12.0 sq ft
```

### calculateCubicFeet(length, width, height)
Calculates the volume for 3D furniture (cabinets, boxes, etc.)

```kotlin
val cubicFeet = MaterialCalculator.calculateCubicFeet(4.0, 3.0, 2.0)
// Returns: 24.0 cu ft
```

### calculateMaterialWithDensity(squareFeet, woodType)
Adjusts material requirement based on wood type density.

```kotlin
val materialRequired = MaterialCalculator.calculateMaterialWithDensity(12.0, "Teak")
// Teak density: 1.3
// Returns: 15.6 units
```

## Supported Wood Types

| Wood Type | Density Multiplier |
|-----------|-------------------|
| Plywood   | 1.0               |
| Teak      | 1.3               |
| Oak       | 1.2               |
| Pine      | 0.9               |
| Walnut    | 1.4               |
| Maple     | 1.1               |
| Mahogany  | 1.25              |

## Supported Furniture Types

- Sofa
- Bed
- Cabinet
- Shelf
- Table
- Chair
- Desk
- Wardrobe
- Bookshelf
- Custom

## Example Usage

```kotlin
// Calculate material for a teak cabinet
val length = 3.0  // feet
val width = 2.0   // feet
val height = 5.0  // feet
val woodType = "Teak"

val squareFeet = MaterialCalculator.calculateSquareFeet(length, width)
val cubicFeet = MaterialCalculator.calculateCubicFeet(length, width, height)
val materialRequired = MaterialCalculator.calculateMaterialWithDensity(squareFeet, woodType)

println("Square Feet: $squareFeet")
println("Cubic Feet: $cubicFeet")
println("Material Required: $materialRequired units")
```
