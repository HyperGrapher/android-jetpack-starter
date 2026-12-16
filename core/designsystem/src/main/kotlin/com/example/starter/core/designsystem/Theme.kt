package com.example.starter.core.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/** App is dark only: there is no light scheme and no dynamic colour. */
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val colors = AppColors()
    val type = AppTypography()
    val scheme =
        darkColorScheme(
            primary = colors.rose,
            onPrimary = colors.text,
            secondary = colors.violet,
            onSecondary = colors.text,
            background = colors.bg,
            onBackground = colors.text,
            surface = colors.surface,
            onSurface = colors.text,
            surfaceVariant = colors.card,
            onSurfaceVariant = colors.text2,
            outline = colors.line2,
            outlineVariant = colors.line,
            error = colors.error,
            scrim = colors.scrim,
        )
    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppTypography provides type,
        LocalAppSpacing provides AppSpacing(),
        LocalAppRadii provides AppRadii(),
    ) {
        MaterialTheme(
            colorScheme = scheme,
            typography =
                Typography(
                    bodyLarge = type.body,
                    bodyMedium = type.body,
                    bodySmall = type.small,
                    titleLarge = type.title,
                    titleMedium = type.heading,
                    labelLarge = type.label,
                ),
            content = content,
        )
    }
}

/** Access to the tokens: `AppTheme.colors.rose`, `AppTheme.type.body`, `AppTheme.spacing.s4`. */
object AppTheme {
    val colors: AppColors
        @Composable @ReadOnlyComposable
        get() = LocalAppColors.current
    val type: AppTypography
        @Composable @ReadOnlyComposable
        get() = LocalAppTypography.current
    val spacing: AppSpacing
        @Composable @ReadOnlyComposable
        get() = LocalAppSpacing.current
    val radii: AppRadii
        @Composable @ReadOnlyComposable
        get() = LocalAppRadii.current
}
