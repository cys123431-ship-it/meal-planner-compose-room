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
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.InlineBackAction
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun NotificationsScreen(
    onBackHome: () -> Unit,
    onEnable: () -> Unit,
    modifier: Modifier = Modifier
) {
    val mealReminders = remember { mutableStateOf(true) }
    val motivational = remember { mutableStateOf(true) }
    val personalized = remember { mutableStateOf(false) }

    ScreenFrame(modifier = modifier) {
        InlineBackAction(onClick = onBackHome, label = "Skip for now")
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "Do you want to turn on notifications?",
            subtitle = "We only send relevant reminders."
        )
        Spacer(modifier = Modifier.height(16.dp))

        NotificationToggle(
            title = "New daily meal reminders",
            checked = mealReminders.value,
            onCheckedChange = { mealReminders.value = it }
        )
        NotificationToggle(
            title = "Motivational messages",
            checked = motivational.value,
            onCheckedChange = { motivational.value = it }
        )
        NotificationToggle(
            title = "Personalized guideline",
            checked = personalized.value,
            onCheckedChange = { personalized.value = it }
        )

        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(label = "Enable", onClick = onEnable)
    }
}

@Composable
private fun NotificationToggle(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.padding(end = 12.dp)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Text(text = "You can change this in settings later.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}
