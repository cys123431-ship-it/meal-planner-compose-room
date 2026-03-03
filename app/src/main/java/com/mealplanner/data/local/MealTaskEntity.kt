package com.mealplanner.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.mealplanner.domain.model.MealTaskType

@Entity(
    tableName = "meal_tasks",
    indices = [Index(value = ["scheduledDate"])]
)
data class MealTaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val description: String,
    val scheduledDate: String,
    val type: MealTaskType,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
