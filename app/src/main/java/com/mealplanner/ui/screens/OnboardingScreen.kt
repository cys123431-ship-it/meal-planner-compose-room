package com.mealplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.theme.AccentStrong
import com.mealplanner.ui.theme.LocalMealPlannerSpacing
import com.mealplanner.ui.theme.MealPlannerTheme
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextMuted
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun OnboardingScreen(
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = LocalMealPlannerSpacing.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = spacing.screenHorizontal, vertical = spacing.screenVertical),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OnboardingIllustrationCard()

        Spacer(modifier = Modifier.height(24.dp))
        PageIndicator()
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Enjoy your lunch time",
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Just relax and stop overthinking what to eat. Your personalized meal plan is already prepared for you.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(label = "Next", onClick = onNextClick)
    }
}

@Composable
private fun OnboardingIllustrationCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .clip(MaterialTheme.shapes.large)
            .background(SurfaceLavender)
            .padding(20.dp)
    ) {
        Box(
            modifier = Modifier
                .size(140.dp)
                .align(Alignment.TopStart)
                .clip(CircleShape)
                .background(PrimaryAccent.copy(alpha = 0.18f))
        )
        Box(
            modifier = Modifier
                .size(92.dp)
                .align(Alignment.TopEnd)
                .clip(CircleShape)
                .background(AccentStrong.copy(alpha = 0.28f))
        )
        Box(
            modifier = Modifier
                .size(170.dp)
                .align(Alignment.BottomCenter)
                .clip(CircleShape)
                .background(PrimaryAccent)
        )
        Text(
            text = "SMART\nMEAL\nPLANS",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun PageIndicator() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Dot(active = true)
        Dot(active = false)
        Dot(active = false)
        Dot(active = false)
    }
}

@Composable
private fun Dot(active: Boolean) {
    Box(
        modifier = Modifier
            .size(if (active) 12.dp else 8.dp)
            .clip(CircleShape)
            .background(if (active) PrimaryAccent else TextMuted.copy(alpha = 0.5f))
    )
}

@Preview(showBackground = true)
@Composable
private fun OnboardingScreenPreview() {
    MealPlannerTheme {
        OnboardingScreen(onNextClick = {})
    }
}
