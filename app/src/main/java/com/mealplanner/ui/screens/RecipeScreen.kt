package com.mealplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.mealplanner.ui.components.InlineBackAction
import com.mealplanner.ui.components.PrimaryCtaButton
import com.mealplanner.ui.components.ScreenFrame
import com.mealplanner.ui.components.SectionHeader
import com.mealplanner.ui.theme.SurfaceLavender
import com.mealplanner.ui.theme.TextSecondary

@Composable
fun RecipeScreen(
    onBackHome: () -> Unit,
    onStartPreparation: () -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenFrame(modifier = modifier) {
        InlineBackAction(onClick = onBackHome)
        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            title = "Ramen bowl",
            subtitle = "High-protein lunch ready in 20 minutes."
        )
        Spacer(modifier = Modifier.height(14.dp))
        RecipeHeroCard()
        Spacer(modifier = Modifier.height(14.dp))
        Text("Ingredients", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        IngredientList(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(10.dp))
        PrimaryCtaButton(label = "Start preparation", onClick = onStartPreparation)
    }
}

@Composable
private fun RecipeHeroCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceLavender)
    ) {}
}

@Composable
private fun IngredientList(modifier: Modifier = Modifier) {
    val ingredients = listOf(
        "Chicken breasts - 250g",
        "Unsalted butter - 1 tbsp",
        "Sesame oil - 2 tsp",
        "Fresh ginger - 1 tsp",
        "Garlic cloves - 2",
        "Lemon juice - 1 tbsp"
    )

    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(ingredients) { ingredient ->
            Card {
                Text(
                    text = ingredient,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }
        }
    }
}
