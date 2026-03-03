package com.mealplanner.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mealplanner.R

private val MealPlannerLightColorScheme = lightColorScheme(
    primary = PrimaryAccent,
    onPrimary = OnAccent,
    primaryContainer = SurfaceLavender,
    onPrimaryContainer = PrimaryAccentDark,
    secondary = AccentStrong,
    onSecondary = OnAccent,
    background = MainBackground,
    onBackground = TextPrimary,
    surface = CardBackground,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceLavender,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle
)

private val MealPlannerDarkColorScheme = darkColorScheme(
    primary = PrimaryAccent,
    onPrimary = OnAccent,
    secondary = AccentStrong,
    onSecondary = OnAccent,
    background = Color(0xFF121212),
    onBackground = OnAccent,
    surface = Color(0xFF1A1A1A),
    onSurface = OnAccent,
    outline = Color(0xFF3D3D3D)
)

private val MealPlannerFontFamily = FontFamily(
    Font(R.font.pretendard_regular, weight = FontWeight.Normal),
    Font(R.font.pretendard_medium, weight = FontWeight.Medium),
    Font(R.font.pretendard_semibold, weight = FontWeight.SemiBold),
    Font(R.font.pretendard_bold, weight = FontWeight.Bold)
)

val MealPlannerTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 26.sp,
        lineHeight = 33.sp,
        letterSpacing = (-0.2).sp
    ),
    titleLarge = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = (-0.1).sp
    ),
    titleMedium = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 21.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),
    bodySmall = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 20.sp
    ),
    labelSmall = TextStyle(
        fontFamily = MealPlannerFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

val MealPlannerShapes = Shapes(
    extraSmall = RoundedCornerShape(5.dp),  // secondary button
    small = RoundedCornerShape(9.dp),       // card
    medium = RoundedCornerShape(14.dp),     // primary CTA
    large = RoundedCornerShape(24.dp)       // full-screen container
)

@Immutable
data class MealPlannerSpacing(
    val screenHorizontal: Dp = 14.dp,
    val screenVertical: Dp = 24.dp,
    val sectionGap: Dp = 24.dp,
    val contentGap: Dp = 16.dp,
    val compactGap: Dp = 12.dp,
    val ctaHorizontalInset: Dp = 24.dp,
    val buttonVerticalPadding: Dp = 12.dp
)

val LocalMealPlannerSpacing = staticCompositionLocalOf { MealPlannerSpacing() }

@Composable
fun MealPlannerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) MealPlannerDarkColorScheme else MealPlannerLightColorScheme

    CompositionLocalProvider(LocalMealPlannerSpacing provides MealPlannerSpacing()) {
        MaterialTheme(
            colorScheme = colors,
            typography = MealPlannerTypography,
            shapes = MealPlannerShapes,
            content = content
        )
    }
}
