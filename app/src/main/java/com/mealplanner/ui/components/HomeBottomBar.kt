package com.mealplanner.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.navigation.AppFlow
import com.mealplanner.ui.navigation.AppScreen
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun HomeBottomBar(
    currentScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(SurfaceLavender, RoundedCornerShape(16.dp))
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (screen in AppFlow.homeDestinations) {
            val isSelected = currentScreen == screen
            val label = when (screen) {
                AppScreen.Home -> "Home"
                AppScreen.Recipe -> "Recipe"
                AppScreen.Chat -> "Chat"
                AppScreen.Settings -> "Settings"
                else -> screen.name
            }
            Text(
                text = label,
                color = if (isSelected) PrimaryAccent else TextSecondary,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .background(
                        color = if (isSelected) PrimaryAccent.copy(alpha = 0.16f) else androidx.compose.ui.graphics.Color.Transparent,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable { onNavigate(screen) }
                    .padding(horizontal = 10.dp, vertical = 8.dp)
            )
        }
    }
}
