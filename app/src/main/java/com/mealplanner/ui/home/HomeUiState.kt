package com.mealplanner.ui.home

import com.mealplanner.domain.model.MealTaskType

data class HomeDateUi(
    val id: String,
    val dayOfWeekLabel: String,
    val dayOfMonthLabel: String
)

data class HomeMetricUi(
    val label: String,
    val value: String
)

data class HomeMealUi(
    val id: Long,
    val title: String,
    val description: String,
    val type: MealTaskType,
    val isCompleted: Boolean
)

data class HomeUiState(
    val todayLabel: String = "Today",
    val headline: String = "Your personal plan is ready",
    val selectedDateId: String = "",
    val weeklyDates: List<HomeDateUi> = emptyList(),
    val metrics: List<HomeMetricUi> = emptyList(),
    val meals: List<HomeMealUi> = emptyList()
)
