package com.mealplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.InlineBackAction
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.components.SelectableChip
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun UpgradeScreen(
    onBackHome: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedPlan = remember { mutableStateOf("1 Month Plan") }

    ScreenFrame(modifier = modifier) {
        InlineBackAction(onClick = onBackHome)
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "Upgrade",
            subtitle = "Unlock adaptive meal plans and advanced tracking."
        )
        Spacer(modifier = Modifier.height(16.dp))
        PlanSelector(selectedPlan = selectedPlan.value, onPlanChange = { selectedPlan.value = it })
        Spacer(modifier = Modifier.height(16.dp))
        PremiumBenefitsCard()
        Spacer(modifier = Modifier.height(16.dp))
        PriceCard(selectedPlan = selectedPlan.value)
        Spacer(modifier = Modifier.weight(1f))
        PrimaryCtaButton(label = "Continue", onClick = onContinue)
    }
}

@Composable
private fun PlanSelector(selectedPlan: String, onPlanChange: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        SelectableChip(
            label = "1 Month Plan",
            selected = selectedPlan == "1 Month Plan",
            onClick = { onPlanChange("1 Month Plan") }
        )
        SelectableChip(
            label = "1 Year Plan",
            selected = selectedPlan == "1 Year Plan",
            onClick = { onPlanChange("1 Year Plan") }
        )
    }
}

@Composable
private fun PremiumBenefitsCard() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Premium benefits", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text("• Unlimited recipe personalization", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Text("• Grocery auto-sync & export", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Text("• Smart weekly budget tracking", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        }
    }
}

@Composable
private fun PriceCard(selectedPlan: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceLavender)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Price", style = MaterialTheme.typography.labelMedium)
            Text(
                text = if (selectedPlan == "1 Month Plan") "$7.99 / month" else "$59.99 / year",
                style = MaterialTheme.typography.headlineLarge
            )
        }
    }
}
