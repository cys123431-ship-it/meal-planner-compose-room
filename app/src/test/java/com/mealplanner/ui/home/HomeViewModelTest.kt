package com.mealplanner.ui.home

import com.mealplanner.data.repository.MealTaskRepository
import com.mealplanner.domain.model.MealTask
import com.mealplanner.domain.model.MealTaskType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.time.LocalDate

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_containsWeeklyDates() = runTest {
        val viewModel = HomeViewModel(FakeMealTaskRepository())
        val collector = launch { viewModel.uiState.collect { } }

        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(7, state.weeklyDates.size)
        assertTrue(state.meals.isEmpty())

        collector.cancel()
    }

    @Test
    fun onDateSelected_updatesSelectedDateId() = runTest {
        val viewModel = HomeViewModel(FakeMealTaskRepository())
        val collector = launch { viewModel.uiState.collect { } }
        advanceUntilIdle()

        val targetDateId = viewModel.uiState.value.weeklyDates.first().id
        viewModel.onDateSelected(targetDateId)
        advanceUntilIdle()

        assertEquals(targetDateId, viewModel.uiState.value.selectedDateId)
        collector.cancel()
    }

    @Test
    fun onAddMealTask_insertsTaskForSelectedDate() = runTest {
        val viewModel = HomeViewModel(FakeMealTaskRepository())
        val collector = launch { viewModel.uiState.collect { } }
        advanceUntilIdle()

        viewModel.onAddMealTask(
            title = "New meal",
            description = "Chicken salad",
            type = MealTaskType.Meal
        )
        advanceUntilIdle()

        val meals = viewModel.uiState.value.meals
        assertEquals(1, meals.size)
        assertEquals("New meal", meals.first().title)
        assertFalse(meals.first().isCompleted)
        collector.cancel()
    }

    @Test
    fun onMealCompletionChanged_updatesTaskCompletion() = runTest {
        val viewModel = HomeViewModel(FakeMealTaskRepository())
        val collector = launch { viewModel.uiState.collect { } }
        advanceUntilIdle()

        viewModel.onAddMealTask(
            title = "Morning routine",
            description = "Supplements",
            type = MealTaskType.Task
        )
        advanceUntilIdle()

        val insertedTaskId = viewModel.uiState.value.meals.first().id
        viewModel.onMealCompletionChanged(insertedTaskId, true)
        advanceUntilIdle()

        assertTrue(viewModel.uiState.value.meals.first().isCompleted)
        collector.cancel()
    }

    @Test
    fun selectedDate_showsOnlyTasksForThatDate() = runTest {
        val viewModel = HomeViewModel(FakeMealTaskRepository())
        val collector = launch { viewModel.uiState.collect { } }
        advanceUntilIdle()

        viewModel.onAddMealTask(
            title = "Today meal",
            description = "Protein bowl",
            type = MealTaskType.Meal
        )
        advanceUntilIdle()
        assertEquals(1, viewModel.uiState.value.meals.size)

        val differentDate = viewModel.uiState.value.weeklyDates
            .first { it.id != viewModel.uiState.value.selectedDateId }
            .id

        viewModel.onDateSelected(differentDate)
        advanceUntilIdle()
        assertTrue(viewModel.uiState.value.meals.isEmpty())

        viewModel.onDateSelected(LocalDate.now().toString())
        advanceUntilIdle()
        assertEquals(1, viewModel.uiState.value.meals.size)
        collector.cancel()
    }
}

private class FakeMealTaskRepository : MealTaskRepository {
    private val tasksByDate = mutableMapOf<String, MutableList<MealTask>>()
    private val flowsByDate = mutableMapOf<String, MutableStateFlow<List<MealTask>>>()
    private var nextId = 1L

    override fun observeByDate(date: String): Flow<List<MealTask>> {
        return flowFor(date).asStateFlow()
    }

    override suspend fun insert(task: MealTask): Long {
        val assignedId = nextId++
        val insertedTask = task.copy(id = assignedId)
        val taskList = tasksByDate.getOrPut(task.scheduledDate) { mutableListOf() }
        taskList += insertedTask
        emit(task.scheduledDate)
        return assignedId
    }

    override suspend fun update(task: MealTask) {
        val taskList = tasksByDate[task.scheduledDate] ?: return
        val index = taskList.indexOfFirst { currentTask -> currentTask.id == task.id }
        if (index >= 0) {
            taskList[index] = task
            emit(task.scheduledDate)
        }
    }

    override suspend fun delete(task: MealTask) {
        val taskList = tasksByDate[task.scheduledDate] ?: return
        val removed = taskList.removeIf { currentTask -> currentTask.id == task.id }
        if (removed) {
            emit(task.scheduledDate)
        }
    }

    override suspend fun updateCompletion(taskId: Long, isCompleted: Boolean) {
        tasksByDate.forEach { (date, taskList) ->
            val index = taskList.indexOfFirst { task -> task.id == taskId }
            if (index >= 0) {
                taskList[index] = taskList[index].copy(isCompleted = isCompleted)
                emit(date)
                return
            }
        }
    }

    private fun flowFor(date: String): MutableStateFlow<List<MealTask>> {
        return flowsByDate.getOrPut(date) {
            MutableStateFlow(tasksByDate[date]?.toList().orEmpty())
        }
    }

    private fun emit(date: String) {
        flowFor(date).update {
            tasksByDate[date]?.toList().orEmpty()
        }
    }
}
