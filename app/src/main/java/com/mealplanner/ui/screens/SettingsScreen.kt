package com.mealplanner.ui.screens

import androidx.compose.foundation.clickable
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
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun SettingsScreen(
    onBackHome: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenFeedback: () -> Unit,
    onOpenMilestone: () -> Unit,
    onOpenUpgrade: () -> Unit,
    modifier: Modifier = Modifier
) {
    val darkMode = remember { mutableStateOf(false) }

    ScreenFrame(modifier = modifier) {
        InlineBackAction(onClick = onBackHome)
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "Settings",
            subtitle = "Manage reminders, privacy and subscription."
        )
        Spacer(modifier = Modifier.height(16.dp))

        SettingItem(title = "Notifications", subtitle = "Daily meal reminders", onClick = onOpenNotifications)
        SettingItem(title = "Feedback", subtitle = "Tell us how we can do better", onClick = onOpenFeedback)
        SettingItem(title = "Milestone", subtitle = "Track rewards and streak", onClick = onOpenMilestone)
        SettingItem(title = "Upgrade", subtitle = "Unlock premium plans", onClick = onOpenUpgrade)

        Spacer(modifier = Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Dark mode", style = MaterialTheme.typography.titleMedium)
                    Text("Preview option", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                }
                Switch(checked = darkMode.value, onCheckedChange = { darkMode.value = it })
            }
        }
    }
}

@Composable
private fun SettingItem(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
    }
}
