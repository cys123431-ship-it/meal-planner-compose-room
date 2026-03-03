package com.mealplanner.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.components.SelectableChip
import com.mealplanner.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepTwoScreen(
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedGoal = remember { mutableStateOf("Fat loss") }
    val selectedDays = remember { mutableStateOf("5 days/week") }

    ScreenFrame(modifier = modifier) {
        SectionHeader(
            title = "How was your overall experience?",
            subtitle = "Quick setup before we generate your meal plan."
        )
        Spacer(modifier = Modifier.height(16.dp))
        SingleChoiceSection(
            title = "Primary goal",
            options = listOf("Fat loss", "Muscle gain", "Maintenance", "Healthier habit"),
            selectedOption = selectedGoal.value,
            onOptionClick = { selectedGoal.value = it }
        )
        Spacer(modifier = Modifier.height(24.dp))
        SingleChoiceSection(
            title = "Plan intensity",
            options = listOf("3 days/week", "5 days/week", "Daily"),
            selectedOption = selectedDays.value,
            onOptionClick = { selectedDays.value = it }
        )
        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(
            label = "Generate my plan",
            onClick = onNextClick,
            modifier = Modifier.padding(bottom = 4.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SingleChoiceSection(
    title: String,
    options: List<String>,
    selectedOption: String,
    onOptionClick: (String) -> Unit
) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelMedium,
        color = TextSecondary
    )
    Spacer(modifier = Modifier.height(10.dp))
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        options.forEach { option ->
            SelectableChip(
                label = option,
                selected = selectedOption == option,
                onClick = { onOptionClick(option) }
            )
        }
    }
}
