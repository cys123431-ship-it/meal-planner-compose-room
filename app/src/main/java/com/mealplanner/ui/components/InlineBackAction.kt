package com.mealplanner.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.foundation.clickable
import com.mealplanner.ui.theme.PrimaryAccent

@Composable
fun InlineBackAction(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Back to Home"
) {
    Text(
        text = label,
        color = PrimaryAccent,
        style = MaterialTheme.typography.labelSmall,
        textDecoration = TextDecoration.Underline,
        modifier = modifier.clickable(onClick = onClick)
    )
}
