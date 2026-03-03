package com.mealplanner.ui.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.mealplanner.ui.navigation.AppFlow
import com.mealplanner.ui.navigation.AppScreen
import com.mealplanner.ui.screens.ChatScreen
import com.mealplanner.ui.screens.FeedbackScreen
import com.mealplanner.ui.screens.HomeRoute
import com.mealplanner.ui.screens.LoginScreen
import com.mealplanner.ui.screens.MilestoneScreen
import com.mealplanner.ui.screens.NotificationsScreen
import com.mealplanner.ui.screens.OnboardingScreen
import com.mealplanner.ui.screens.PreparationScreen
import com.mealplanner.ui.screens.RecipeScreen
import com.mealplanner.ui.screens.SettingsScreen
import com.mealplanner.ui.screens.StepOneScreen
import com.mealplanner.ui.screens.StepTwoScreen
import com.mealplanner.ui.screens.UpgradeScreen

@Composable
fun MealPlannerApp() {
    var currentScreen by rememberSaveable { mutableStateOf(AppFlow.start()) }

    when (currentScreen) {
        AppScreen.Onboarding -> OnboardingScreen(onNextClick = { currentScreen = AppFlow.nextAfter(currentScreen) })
        AppScreen.Login -> LoginScreen(onEmailSignUpClick = { currentScreen = AppFlow.nextAfter(currentScreen) })
        AppScreen.StepOne -> StepOneScreen(onNextClick = { currentScreen = AppFlow.nextAfter(currentScreen) })
        AppScreen.StepTwo -> StepTwoScreen(onNextClick = { currentScreen = AppFlow.nextAfter(currentScreen) })

        AppScreen.Home -> HomeRoute(
            currentScreen = currentScreen,
            onNavigate = { destination -> currentScreen = destination }
        )

        AppScreen.Milestone -> MilestoneScreen(
            onBackHome = { currentScreen = AppScreen.Home },
            onOpenUpgradeClick = { currentScreen = AppScreen.Upgrade }
        )
        AppScreen.Chat -> ChatScreen(onBackHome = { currentScreen = AppScreen.Home })
        AppScreen.Settings -> SettingsScreen(
            onBackHome = { currentScreen = AppScreen.Home },
            onOpenNotifications = { currentScreen = AppScreen.Notifications },
            onOpenFeedback = { currentScreen = AppScreen.Feedback },
            onOpenMilestone = { currentScreen = AppScreen.Milestone },
            onOpenUpgrade = { currentScreen = AppScreen.Upgrade }
        )

        AppScreen.Feedback -> FeedbackScreen(
            onBackHome = { currentScreen = AppScreen.Home },
            onSubmit = { currentScreen = AppScreen.Home }
        )
        AppScreen.Notifications -> NotificationsScreen(
            onBackHome = { currentScreen = AppScreen.Home },
            onEnable = { currentScreen = AppScreen.Home }
        )
        AppScreen.Recipe -> RecipeScreen(
            onBackHome = { currentScreen = AppScreen.Home },
            onStartPreparation = { currentScreen = AppScreen.Preparation }
        )
        AppScreen.Preparation -> PreparationScreen(
            onBackRecipe = { currentScreen = AppScreen.Recipe },
            onDoneClick = { currentScreen = AppScreen.Home }
        )
        AppScreen.Upgrade -> UpgradeScreen(
            onBackHome = { currentScreen = AppScreen.Home },
            onContinue = { currentScreen = AppScreen.Home }
        )
    }
}
