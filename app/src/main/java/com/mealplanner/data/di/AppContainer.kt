package com.mealplanner.data.di

import android.content.Context
import com.mealplanner.data.local.AppDatabase
import com.mealplanner.data.repository.MealTaskRepository
import com.mealplanner.data.repository.RoomMealTaskRepository

object AppContainer {
    @Volatile
    private var mealTaskRepository: MealTaskRepository? = null

    fun mealTaskRepository(context: Context): MealTaskRepository {
        return mealTaskRepository ?: synchronized(this) {
            mealTaskRepository ?: RoomMealTaskRepository(
                mealTaskDao = AppDatabase.getInstance(context).mealTaskDao()
            ).also { repository ->
                mealTaskRepository = repository
            }
        }
    }
}
