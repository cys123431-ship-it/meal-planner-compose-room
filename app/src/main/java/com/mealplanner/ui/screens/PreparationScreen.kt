package com.mealplanner.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.InlineBackAction
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun PreparationScreen(
    onBackRecipe: () -> Unit,
    onDoneClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val steps = listOf(
        "Heat a little oil and sear chicken until golden.",
        "Add butter, garlic and ginger, stir for 2 minutes.",
        "Pour broth and simmer for 10 minutes.",
        "Serve with noodles and finish with lemon juice."
    )

    ScreenFrame(modifier = modifier) {
        InlineBackAction(label = "Back to Recipe", onClick = onBackRecipe)
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "Preparation",
            subtitle = "Follow each step and keep your pace steady."
        )
        Spacer(modifier = Modifier.height(14.dp))

        steps.forEachIndexed { index, step ->
            Card(modifier = Modifier.padding(bottom = 10.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "${index + 1}",
                        color = PrimaryAccent,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(end = 10.dp)
                    )
                    Text(
                        text = step,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(label = "Mark as done", onClick = onDoneClick)
    }
}
