package com.mealplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mealplanner.domain.model.MealTaskType
import com.mealplanner.ui.components.softCardShadow
import com.mealplanner.ui.home.HomeMealUi
import com.mealplanner.ui.home.HomeMetricUi
import com.mealplanner.ui.navigation.AppScreen
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun ProgressCard(metrics: List<HomeMetricUi>) {
    Card(
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(containerColor = SurfaceLavender),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Today's progress", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(10.dp))
            metrics.forEach { metric ->
                MetricRow(label = metric.label, value = metric.value)
            }
        }
    }
}

@Composable
private fun MetricRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Text(text = value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun QuickActionRow(onNavigate: (AppScreen) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        QuickActionChip(label = "Milestone", onClick = { onNavigate(AppScreen.Milestone) })
        QuickActionChip(label = "Feedback", onClick = { onNavigate(AppScreen.Feedback) })
        QuickActionChip(label = "Alerts", onClick = { onNavigate(AppScreen.Notifications) })
    }
}

@Composable
private fun QuickActionChip(label: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.extraSmall
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
        )
    }
}

@Composable
fun AddMealTaskSection(onAddMealTask: (String, String, MealTaskType) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }
    var selectedType by rememberSaveable { mutableStateOf(MealTaskType.Meal) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = "Add schedule", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Title") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Description") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = selectedType == MealTaskType.Meal,
                    onClick = { selectedType = MealTaskType.Meal },
                    label = { Text("Meal") }
                )
                Spacer(modifier = Modifier.width(8.dp))
                FilterChip(
                    selected = selectedType == MealTaskType.Task,
                    onClick = { selectedType = MealTaskType.Task },
                    label = { Text("Task") }
                )
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        onAddMealTask(title, description, selectedType)
                        title = ""
                        description = ""
                    },
                    enabled = title.isNotBlank()
                ) {
                    Text("Add")
                }
            }
        }
    }
}

@Composable
fun MealList(
    meals: List<HomeMealUi>,
    onMealCompletionChanged: (Long, Boolean) -> Unit,
    onOpenRecipe: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (meals.isEmpty()) {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small,
            colors = CardDefaults.cardColors(containerColor = SurfaceLavender)
        ) {
            Text(
                text = "No schedules for this date. Add one above.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                modifier = Modifier.padding(16.dp)
            )
        }
        return
    }

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(items = meals, key = { it.id }) { meal ->
            MealCard(
                meal = meal,
                onMealCompletionChanged = onMealCompletionChanged,
                onOpenRecipe = onOpenRecipe
            )
        }
    }
}

@Composable
private fun MealCard(
    meal: HomeMealUi,
    onMealCompletionChanged: (Long, Boolean) -> Unit,
    onOpenRecipe: () -> Unit
) {
    val shape = MaterialTheme.shapes.small
    val cardModifier = if (meal.type == MealTaskType.Meal) {
        Modifier.clickable(onClick = onOpenRecipe)
    } else {
        Modifier
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .softCardShadow(shape = shape, elevation = 8.dp)
            .then(cardModifier),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = shape,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(PrimaryAccent.copy(alpha = 0.16f)),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(text = "•", color = PrimaryAccent, style = MaterialTheme.typography.titleMedium)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = meal.title, style = MaterialTheme.typography.titleMedium)
                Text(text = meal.description, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = meal.type.name, style = MaterialTheme.typography.labelSmall, color = PrimaryAccent)
            }
            Checkbox(
                checked = meal.isCompleted,
                onCheckedChange = { isChecked ->
                    onMealCompletionChanged(meal.id, isChecked)
                }
            )
        }
    }
}
