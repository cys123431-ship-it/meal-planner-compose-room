package com.mealplanner.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class NutritionProgressCalculatorTest {
    @Test
    fun completionPercent_clampsBetweenZeroAndHundred() {
        assertEquals(0, NutritionProgressCalculator.completionPercent(MacroTarget(consumed = -20, target = 100)))
        assertEquals(100, NutritionProgressCalculator.completionPercent(MacroTarget(consumed = 200, target = 100)))
    }

    @Test
    fun completionPercent_returnsZeroForInvalidTarget() {
        assertEquals(0, NutritionProgressCalculator.completionPercent(MacroTarget(consumed = 50, target = 0)))
        assertEquals(0, NutritionProgressCalculator.completionPercent(MacroTarget(consumed = 50, target = -5)))
    }

    @Test
    fun completionPercent_calculatesExpectedRatio() {
        assertEquals(50, NutritionProgressCalculator.completionPercent(MacroTarget(consumed = 100, target = 200)))
        assertEquals(73, NutritionProgressCalculator.completionPercent(MacroTarget(consumed = 1548, target = 2100)))
    }
}
