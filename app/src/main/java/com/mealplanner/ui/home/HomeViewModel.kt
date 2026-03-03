package com.mealplanner.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.mealplanner.data.repository.MealTaskRepository
import com.mealplanner.domain.model.MealTask
import com.mealplanner.domain.model.MealTaskType
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModel(
    private val mealTaskRepository: MealTaskRepository
) : ViewModel() {
    private val weeklyDates = buildWeekRange(today = LocalDate.now())
    private val selectedDate = MutableStateFlow(LocalDate.now())
    private val metrics = listOf(
        HomeMetricUi(label = "Energy", value = "73%"),
        HomeMetricUi(label = "Protein", value = "72.4g"),
        HomeMetricUi(label = "Carbs", value = "180g")
    )

    val uiState: StateFlow<HomeUiState> = selectedDate
        .flatMapLatest { date ->
            mealTaskRepository.observeByDate(date.toString()).map { tasks ->
                stateFor(
                    selectedDate = date,
                    tasks = tasks
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = stateFor(
                selectedDate = selectedDate.value,
                tasks = emptyList()
            )
        )

    fun onDateSelected(dateId: String) {
        val parsedDate = runCatching { LocalDate.parse(dateId) }.getOrNull() ?: return
        selectedDate.value = parsedDate
    }

    fun onMealCompletionChanged(taskId: Long, isCompleted: Boolean) {
        viewModelScope.launch {
            mealTaskRepository.updateCompletion(taskId = taskId, isCompleted = isCompleted)
        }
    }

    fun onAddMealTask(title: String, description: String, type: MealTaskType) {
        val trimmedTitle = title.trim()
        if (trimmedTitle.isEmpty()) {
            return
        }

        viewModelScope.launch {
            mealTaskRepository.insert(
                MealTask(
                    title = trimmedTitle,
                    description = description.trim(),
                    scheduledDate = selectedDate.value.toString(),
                    type = type,
                    isCompleted = false,
                    createdAt = System.currentTimeMillis()
                )
            )
        }
    }

    private fun stateFor(
        selectedDate: LocalDate,
        tasks: List<MealTask>
    ): HomeUiState {
        return HomeUiState(
            selectedDateId = selectedDate.toString(),
            weeklyDates = weeklyDates,
            metrics = metrics,
            meals = tasks.map { task -> task.toHomeMealUi() }
        )
    }

    private fun buildWeekRange(today: LocalDate): List<HomeDateUi> {
        val locale = Locale.ENGLISH
        return (-3..3).map { offset ->
            val date = today.plusDays(offset.toLong())
            HomeDateUi(
                id = date.toString(),
                dayOfWeekLabel = date.dayOfWeek.getDisplayName(TextStyle.SHORT, locale),
                dayOfMonthLabel = date.dayOfMonth.toString()
            )
        }
    }

    companion object {
        fun provideFactory(repository: MealTaskRepository): ViewModelProvider.Factory {
            return viewModelFactory {
                initializer {
                    HomeViewModel(mealTaskRepository = repository)
                }
            }
        }
    }
}

private fun MealTask.toHomeMealUi(): HomeMealUi {
    return HomeMealUi(
        id = id,
        title = title,
        description = description,
        type = type,
        isCompleted = isCompleted
    )
}
