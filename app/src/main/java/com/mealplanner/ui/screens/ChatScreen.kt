package com.mealplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.InlineBackAction
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextSecondary

private data class ChatBubble(val text: String, val fromCoach: Boolean)

@Composable
fun ChatScreen(
    onBackHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenFrame(modifier = modifier) {
        InlineBackAction(onClick = onBackHome)
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "Meal Coach",
            subtitle = "Ask for quick alternatives or substitutions."
        )
        Spacer(modifier = Modifier.height(12.dp))
        ChatConversation(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ChatConversation(modifier: Modifier = Modifier) {
    val draft = remember { mutableStateOf("") }
    val messages = remember { defaultChatMessages() }

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(messages) { message ->
            ChatBubbleItem(message = message)
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
    OutlinedTextField(
        value = draft.value,
        onValueChange = { draft.value = it },
        placeholder = { Text("Type a message", color = TextSecondary) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
private fun ChatBubbleItem(message: ChatBubble) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.fromCoach) Arrangement.Start else Arrangement.End
    ) {
        Text(
            text = message.text,
            color = if (message.fromCoach) MaterialTheme.colorScheme.onSurface else androidx.compose.ui.graphics.Color.White,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .background(
                    color = if (message.fromCoach) SurfaceLavender else PrimaryAccent,
                    shape = RoundedCornerShape(14.dp)
                )
                .padding(horizontal = 12.dp, vertical = 10.dp)
        )
    }
}

private fun defaultChatMessages(): List<ChatBubble> {
    return listOf(
        ChatBubble("Hi! Ready to prep your meals for today?", fromCoach = true),
        ChatBubble("Yes, I need a faster lunch recipe.", fromCoach = false),
        ChatBubble("Try the 15-minute chicken bowl in Recipe.", fromCoach = true)
    )
}
