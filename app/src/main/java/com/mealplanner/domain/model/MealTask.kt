package com.mealplanner.domain.model

enum class MealTaskType {
    Meal,
    Task
}

data class MealTask(
    val id: Long = 0L,
    val title: String,
    val description: String,
    val scheduledDate: String,
    val type: MealTaskType,
    val isCompleted: Boolean,
    val createdAt: Long
)
