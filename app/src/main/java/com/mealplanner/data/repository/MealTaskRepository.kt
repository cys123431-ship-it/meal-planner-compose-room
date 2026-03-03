package com.mealplanner.data.repository

import com.mealplanner.domain.model.MealTask
import kotlinx.coroutines.flow.Flow

interface MealTaskRepository {
    fun observeByDate(date: String): Flow<List<MealTask>>

    suspend fun insert(task: MealTask): Long

    suspend fun update(task: MealTask)

    suspend fun delete(task: MealTask)

    suspend fun updateCompletion(taskId: Long, isCompleted: Boolean)
}
