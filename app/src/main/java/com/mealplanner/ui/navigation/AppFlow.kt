package com.mealplanner.ui.navigation

object AppFlow {
    private val onboardingSequence = listOf(
        AppScreen.Onboarding,
        AppScreen.Login,
        AppScreen.StepOne,
        AppScreen.StepTwo,
        AppScreen.Home
    )

    val homeDestinations = listOf(
        AppScreen.Home,
        AppScreen.Recipe,
        AppScreen.Chat,
        AppScreen.Settings
    )

    fun nextAfter(current: AppScreen): AppScreen {
        val index = onboardingSequence.indexOf(current)
        if (index == -1 || index == onboardingSequence.lastIndex) {
            return AppScreen.Home
        }
        return onboardingSequence[index + 1]
    }

    fun start(): AppScreen = onboardingSequence.first()
}
