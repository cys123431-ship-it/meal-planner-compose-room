package com.mealplanner.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.components.SelectableChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepOneScreen(
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedAllergies = remember { mutableStateListOf<String>() }
    val selectedDiets = remember { mutableStateListOf<String>() }

    ScreenFrame(modifier = modifier) {
        AllergiesSection(selectedAllergies = selectedAllergies)
        Spacer(modifier = Modifier.height(24.dp))
        DietSection(selectedDiets = selectedDiets)
        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(
            label = "Next",
            onClick = onNextClick,
            modifier = Modifier.padding(bottom = 4.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AllergiesSection(selectedAllergies: MutableList<String>) {
    SectionHeader(
        title = "Any ingredient allergies?",
        subtitle = "We use this to prevent risky meal recommendations."
    )
    Spacer(modifier = Modifier.height(16.dp))
    SelectableChipGrid(
        options = listOf("Gluten", "Soy", "Milk", "Eggs", "Shellfish", "Nuts"),
        selectedValues = selectedAllergies
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DietSection(selectedDiets: MutableList<String>) {
    SectionHeader(
        title = "Do you follow any of these diets?",
        subtitle = "Multiple selections are allowed."
    )
    Spacer(modifier = Modifier.height(16.dp))
    SelectableChipGrid(
        options = listOf("Dukan", "Atkins", "Paleo", "Keto", "Low carb", "Vegetarian"),
        selectedValues = selectedDiets
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SelectableChipGrid(
    options: List<String>,
    selectedValues: MutableList<String>
) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        options.forEach { option ->
            val selected = selectedValues.contains(option)
            SelectableChip(
                label = option,
                selected = selected,
                onClick = {
                    if (selected) selectedValues.remove(option) else selectedValues.add(option)
                }
            )
        }
    }
}
