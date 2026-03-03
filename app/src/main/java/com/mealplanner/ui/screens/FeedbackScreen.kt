package com.mealplanner.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.InlineBackAction
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.components.SelectableChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FeedbackScreen(
    onBackHome: () -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedTags = remember { mutableStateListOf<String>() }
    val comment = remember { mutableStateOf("") }

    ScreenFrame(modifier = modifier) {
        InlineBackAction(onClick = onBackHome)
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "How was your overall experience?",
            subtitle = "Your feedback directly improves weekly meal plans."
        )
        Spacer(modifier = Modifier.height(16.dp))
        FeedbackTagSection(selectedTags = selectedTags)
        FeedbackCommentInput(comment = comment.value, onCommentChange = { comment.value = it })
        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(label = "Submit Feedback", onClick = onSubmit)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FeedbackTagSection(selectedTags: MutableList<String>) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        listOf(
            "Application bugs",
            "Recipe quality",
            "Navigation UX",
            "Plan accuracy",
            "Need more variety",
            "Great overall"
        ).forEach { tag ->
            val selected = selectedTags.contains(tag)
            SelectableChip(
                label = tag,
                selected = selected,
                onClick = { if (selected) selectedTags.remove(tag) else selectedTags.add(tag) }
            )
        }
    }
}

@Composable
private fun FeedbackCommentInput(comment: String, onCommentChange: (String) -> Unit) {
    Spacer(modifier = Modifier.height(16.dp))
    OutlinedTextField(
        value = comment,
        onValueChange = onCommentChange,
        label = { Text("How can we do better?") },
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .padding(bottom = 12.dp)
    )
}
