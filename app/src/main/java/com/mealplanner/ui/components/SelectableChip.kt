package com.mealplanner.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.theme.BorderSubtle
import com.mealplanner.ui.theme.PrimaryAccent

@Composable
fun SelectableChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (selected) PrimaryAccent.copy(alpha = 0.14f) else Color.White
    val borderColor = if (selected) PrimaryAccent else BorderSubtle
    val textColor = if (selected) PrimaryAccent else MaterialTheme.colorScheme.onBackground

    Text(
        text = label,
        color = textColor,
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier
            .border(1.dp, borderColor, RoundedCornerShape(14.dp))
            .background(backgroundColor, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    )
}
