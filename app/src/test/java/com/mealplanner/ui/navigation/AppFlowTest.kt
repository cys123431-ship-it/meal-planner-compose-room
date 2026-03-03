package com.mealplanner.ui.navigation

import org.junit.Assert.assertEquals
import org.junit.Test

class AppFlowTest {
    @Test
    fun nextAfter_advancesThroughOnboardingSequence() {
        assertEquals(AppScreen.Login, AppFlow.nextAfter(AppScreen.Onboarding))
        assertEquals(AppScreen.StepOne, AppFlow.nextAfter(AppScreen.Login))
        assertEquals(AppScreen.StepTwo, AppFlow.nextAfter(AppScreen.StepOne))
        assertEquals(AppScreen.Home, AppFlow.nextAfter(AppScreen.StepTwo))
    }

    @Test
    fun nextAfter_nonOnboardingScreenFallsBackToHome() {
        assertEquals(AppScreen.Home, AppFlow.nextAfter(AppScreen.Recipe))
        assertEquals(AppScreen.Home, AppFlow.nextAfter(AppScreen.Home))
    }
}
