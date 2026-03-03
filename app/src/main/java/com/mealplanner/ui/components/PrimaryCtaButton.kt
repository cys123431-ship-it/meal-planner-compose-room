package com.mealplanner.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mealplanner.ui.theme.LocalMealPlannerSpacing

@Composable
fun PrimaryCtaButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = LocalMealPlannerSpacing.current

    Button(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = spacing.ctaHorizontalInset)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge
        )
    }
}
