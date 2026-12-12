package com.explore.gallery.core.designsystem

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.FontStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * EXPLORE design-system theme.
 *
 * Mirrors the Stitch exported design tokens (explore_design_system.md):
 * dark-first Material 3 color scheme, Inter typography, and the 8px/12px/16px/
 * 24px/32px spacing rhythm.
 */
@Composable
fun ExploreTheme(
    content: @Composable () -> Unit,
) {
    val colorScheme = darkColorScheme(
        primary = ExplorePalette.Primary,
        onPrimary = ExplorePalette.OnPrimary,
        primaryContainer = ExplorePalette.PrimaryDark,
        onPrimaryContainer = ExplorePalette.OnPrimaryDark,
        secondary = ExplorePalette.Secondary,
        onSecondary = ExplorePalette.OnSecondary,
        background = ExplorePalette.Background,
        onBackground = ExplorePalette.OnBackground,
        surface = ExplorePalette.Surface,
        onSurface = ExplorePalette.OnSurface,
        surfaceContainerHighest = ExplorePalette.ElevatedSurface,
        onSurfaceContainerHighest = ExplorePalette.OnElevatedSurface,
        error = ExplorePalette.Error,
        onError = ExplorePalette.OnError,
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ExploreTypography,
        shapes = ExploreShapes,
        content = content,
    )
}

/**
 * Dark Material 3 color scheme using EXPLORE palette values directly so the
 * app stays dark-first regardless of the system theme.
 */
private fun darkColorScheme(
    primary: Color,
    onPrimary: Color,
    primaryContainer: Color,
    onPrimaryContainer: Color,
    secondary: Color,
    onSecondary: Color,
    background: Color,
    onBackground: Color,
    surface: Color,
    onSurface: Color,
    surfaceContainerHighest: Color,
    onSurfaceContainerHighest: Color,
    error: Color,
    onError: Color,
): ColorScheme = ColorScheme(
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    secondary = secondary,
    onSecondary = onSecondary,
    background = background,
    onBackground = onBackground,
    surface = surface,
    onSurface = onSurface,
    surfaceContainerHighest = surfaceContainerHighest,
    onSurfaceContainerHighest = onSurfaceContainerHighest,
    error = error,
    onError = onError,
    surfaceDim = Color(0xFF101014),
    surfaceBright = Color(0xFF19191F),
    surfaceContainer = Color(0xFF1E1E27),
    inverseSurface = Color(0xFFF5F3FF),
    inverseOnSurface = Color(0xFF101014),
    outline = Color(0xFF30303A),
    outlineVariant = Color(0xFF30303A),
    scrim = Color(0xFF000000),
)

/**
 * Inter typography scale matching the Stitch design tokens.
 * Numeric counts use tabular-nums in consumers where needed.
 */
val ExploreTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = interVariable(),
        fontSize = 26.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 32.sp,
        letterSpacing = (-0.4).sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = interVariable(),
        fontSize = 26.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 32.sp,
        letterSpacing = (-0.4).sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = interVariable(),
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 26.sp,
        letterSpacing = (-0.2).sp,
    ),
    titleMedium = TextStyle(
        fontFamily = interVariable(),
        fontSize = 15.sp,
        fontWeight = FontWeight.Medium,
        lineHeight = 20.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = interVariable(),
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 20.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = interVariable(),
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = interVariable(),
        fontSize = 11.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 14.sp,
        letterSpacing = 0.3.sp,
    ),
)

private fun interVariable(): FontFamily = FontFamily(
    FontFamily.Font(R.font.inter_variable, FontWeight.Normal, FontStyle.Normal),
)

/**
 * Corner radii following Material 3 proportions.
 */
val ExploreShapes = androidx.compose.material3.Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(20.dp),
)

/**
 * Spacing helpers following the 8px/12px/16px/24px/32px rhythm.
 */
object ExploreSpacing {
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val pageMargin = 20.dp
    val xl = 24.dp
    val twoXl = 32.dp
}
