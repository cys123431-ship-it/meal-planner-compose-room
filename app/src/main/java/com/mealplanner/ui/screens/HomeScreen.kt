package com.mealplanner.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mealplanner.data.di.AppContainer
import com.mealplanner.domain.model.MealTaskType
import com.mealplanner.ui.components.HomeBottomBar
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.home.HomeDateUi
import com.mealplanner.ui.home.HomeUiState
import com.mealplanner.ui.home.HomeViewModel
import com.mealplanner.ui.navigation.AppScreen
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun HomeRoute(
    currentScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current.applicationContext
    val repository = remember(context) {
        AppContainer.mealTaskRepository(context)
    }
    val homeViewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.provideFactory(repository = repository)
    )
    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        currentScreen = currentScreen,
        onNavigate = onNavigate,
        onDateSelected = homeViewModel::onDateSelected,
        onMealCompletionChanged = homeViewModel::onMealCompletionChanged,
        onAddMealTask = homeViewModel::onAddMealTask,
        modifier = modifier
    )
}

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    currentScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit,
    onDateSelected: (String) -> Unit,
    onMealCompletionChanged: (Long, Boolean) -> Unit,
    onAddMealTask: (String, String, MealTaskType) -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenFrame(modifier = modifier) {
        HomeHeader(uiState = uiState)
        Spacer(modifier = Modifier.height(12.dp))

        WeeklyDateSelector(
            dates = uiState.weeklyDates,
            selectedDateId = uiState.selectedDateId,
            onDateSelected = onDateSelected
        )
        Spacer(modifier = Modifier.height(14.dp))

        ProgressCard(metrics = uiState.metrics)
        Spacer(modifier = Modifier.height(12.dp))

        QuickActionRow(onNavigate = onNavigate)
        Spacer(modifier = Modifier.height(12.dp))

        AddMealTaskSection(onAddMealTask = onAddMealTask)
        Spacer(modifier = Modifier.height(12.dp))

        MealList(
            meals = uiState.meals,
            onMealCompletionChanged = onMealCompletionChanged,
            onOpenRecipe = { onNavigate(AppScreen.Recipe) },
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.height(10.dp))

        HomeBottomBar(currentScreen = currentScreen, onNavigate = onNavigate)
    }
}

@Composable
private fun HomeHeader(uiState: HomeUiState) {
    Text(text = uiState.todayLabel, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    Spacer(modifier = Modifier.height(4.dp))
    Text(text = uiState.headline, style = MaterialTheme.typography.headlineLarge)
}

@Composable
private fun WeeklyDateSelector(
    dates: List<HomeDateUi>,
    selectedDateId: String,
    onDateSelected: (String) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(items = dates, key = { it.id }) { date ->
            WeeklyDateItem(
                date = date,
                selected = date.id == selectedDateId,
                onClick = { onDateSelected(date.id) }
            )
        }
    }
}

@Composable
private fun WeeklyDateItem(date: HomeDateUi, selected: Boolean, onClick: () -> Unit) {
    val backgroundColor = if (selected) PrimaryAccent else SurfaceLavender
    val textColor = if (selected) androidx.compose.ui.graphics.Color.White else MaterialTheme.colorScheme.onBackground

    Card(
        modifier = Modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = date.dayOfWeekLabel, style = MaterialTheme.typography.bodySmall, color = textColor)
            Text(text = date.dayOfMonthLabel, style = MaterialTheme.typography.titleMedium, color = textColor)
        }
    }
}
