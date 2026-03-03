package com.mealplanner.data.repository

import com.mealplanner.data.local.MealTaskDao
import com.mealplanner.data.local.MealTaskEntity
import com.mealplanner.domain.model.MealTask
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomMealTaskRepository(
    private val mealTaskDao: MealTaskDao
) : MealTaskRepository {
    override fun observeByDate(date: String): Flow<List<MealTask>> {
        return mealTaskDao.getByDate(date).map { entities ->
            entities.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun insert(task: MealTask): Long {
        return mealTaskDao.insert(task.toEntity())
    }

    override suspend fun update(task: MealTask) {
        mealTaskDao.update(task.toEntity())
    }

    override suspend fun delete(task: MealTask) {
        mealTaskDao.delete(task.toEntity())
    }

    override suspend fun updateCompletion(taskId: Long, isCompleted: Boolean) {
        mealTaskDao.updateCompletion(taskId = taskId, isCompleted = isCompleted)
    }
}

private fun MealTaskEntity.toDomainModel(): MealTask {
    return MealTask(
        id = id,
        title = title,
        description = description,
        scheduledDate = scheduledDate,
        type = type,
        isCompleted = isCompleted,
        createdAt = createdAt
    )
}

private fun MealTask.toEntity(): MealTaskEntity {
    return MealTaskEntity(
        id = id,
        title = title,
        description = description,
        scheduledDate = scheduledDate,
        type = type,
        isCompleted = isCompleted,
        createdAt = createdAt
    )
}
