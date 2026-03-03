package com.mealplanner.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [MealTaskEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(MealTaskTypeConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun mealTaskDao(): MealTaskDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context = context.applicationContext,
                    klass = AppDatabase::class.java,
                    name = "meal_planner.db"
                ).build().also { db ->
                    instance = db
                }
            }
        }
    }
}
