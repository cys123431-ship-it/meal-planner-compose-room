package com.mealplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.SocialAuthButton
import com.mealplanner.ui.theme.LocalMealPlannerSpacing
import com.mealplanner.ui.theme.MealPlannerTheme
import com.mealplanner.ui.theme.PrimaryAccent
import com.mealplanner.ui.theme.PrimaryAccentDark
import com.mealplanner.ui.theme.TextMuted

@Composable
fun LoginScreen(
    onEmailSignUpClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = LocalMealPlannerSpacing.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(PrimaryAccentDark, PrimaryAccent)
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.screenHorizontal, vertical = spacing.screenVertical)
    ) {
        LoginHeroHeader()
        Spacer(modifier = Modifier.height(24.dp))
        AuthActionCard(onEmailSignUpClick = onEmailSignUpClick)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Already have account? Log In",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
private fun LoginHeroHeader() {
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = "Meal Planner",
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onPrimary
    )
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = "Build healthier habits with personalized plans.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
    )
}

@Composable
private fun AuthActionCard(onEmailSignUpClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 14.dp, bottomEnd = 14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "Create your account", style = MaterialTheme.typography.titleLarge)
            EmailSignUpButton(onClick = onEmailSignUpClick)
            Text(text = "or social signup", style = MaterialTheme.typography.bodySmall, color = TextMuted)
            SocialAuthButton(providerName = "Apple", onClick = {})
            SocialAuthButton(providerName = "Facebook", onClick = {})
            SocialAuthButton(providerName = "Google", onClick = {})
        }
    }
}

@Composable
private fun EmailSignUpButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(5.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onBackground),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Sign up with email",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    MealPlannerTheme {
        LoginScreen(onEmailSignUpClick = {})
    }
}
