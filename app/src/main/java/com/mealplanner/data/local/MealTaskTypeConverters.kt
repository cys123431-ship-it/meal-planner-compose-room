package com.mealplanner.data.local

import androidx.room.TypeConverter
import com.mealplanner.domain.model.MealTaskType

class MealTaskTypeConverters {
    @TypeConverter
    fun toMealTaskType(value: String): MealTaskType {
        return MealTaskType.valueOf(value)
    }

    @TypeConverter
    fun fromMealTaskType(type: MealTaskType): String {
        return type.name
    }
}
