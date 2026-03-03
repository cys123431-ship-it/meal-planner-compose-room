package com.mealplanner.domain

data class MacroTarget(
    val consumed: Int,
    val target: Int
)

object NutritionProgressCalculator {
    fun completionPercent(target: MacroTarget): Int {
        if (target.target <= 0) {
            return 0
        }
        val ratio = target.consumed.toDouble() / target.target.toDouble()
        return (ratio * 100).toInt().coerceIn(0, 100)
    }
}
