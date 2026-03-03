package com.mealplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.InlineBackAction
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun MilestoneScreen(
    onBackHome: () -> Unit,
    onOpenUpgradeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenFrame(modifier = modifier) {
        InlineBackAction(onClick = onBackHome)
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "Milestone",
            subtitle = "Your consistency is improving this week."
        )
        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small,
            colors = CardDefaults.cardColors(containerColor = SurfaceLavender)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Current streak", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(modifier = Modifier.height(6.dp))
                Text("12 days", style = MaterialTheme.typography.headlineLarge)
                Spacer(modifier = Modifier.height(12.dp))
                StreakTimeline()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Reward unlocked", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "You have won 5 days free trial of the daily diet plan.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(label = "Upgrade Plan", onClick = onOpenUpgradeClick)
    }
}

@Composable
private fun StreakTimeline() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(7) { index ->
            val active = index < 5
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(if (active) PrimaryAccent else PrimaryAccent.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${index + 1}",
                    style = MaterialTheme.typography.bodySmall,
                    color = androidx.compose.ui.graphics.Color.White
                )
            }
        }
    }
}
