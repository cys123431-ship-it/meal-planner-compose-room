package com.mealplanner.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MealTaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(mealTask: MealTaskEntity): Long

    @Update
    suspend fun update(mealTask: MealTaskEntity)

    @Delete
    suspend fun delete(mealTask: MealTaskEntity)

    @Query("SELECT * FROM meal_tasks WHERE scheduledDate = :date ORDER BY createdAt ASC")
    fun getByDate(date: String): Flow<List<MealTaskEntity>>

    @Query("UPDATE meal_tasks SET isCompleted = :isCompleted WHERE id = :taskId")
    suspend fun updateCompletion(taskId: Long, isCompleted: Boolean)
}
