package com.example.starter.core.designsystem

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Shared text styles. Replace [AppFontFamily] or adjust these tokens to match the app brand.
 */
val AppFontFamily: FontFamily = FontFamily.SansSerif

@Immutable
data class AppTypography(
    val hero: TextStyle = style(34, 39, FontWeight.ExtraBold, -0.025),
    val title: TextStyle = style(24, 30, FontWeight.ExtraBold, -0.02),
    val heading: TextStyle = style(20, 26, FontWeight.Bold, -0.01),
    val section: TextStyle = style(17, 24, FontWeight.Bold, 0.0),
    val body: TextStyle = style(15, 23, FontWeight.Normal, 0.0),
    val label: TextStyle = style(15, 20, FontWeight.SemiBold, 0.0),
    val small: TextStyle = style(13, 19, FontWeight.Normal, 0.0),
    val caption: TextStyle = style(12, 17, FontWeight.Normal, 0.0),
    val eyebrow: TextStyle = style(11, 14, FontWeight.Bold, 0.12),
    val tabLabel: TextStyle = style(10.5, 14, FontWeight.Bold, 0.0),
)

private fun style(
    size: Number,
    line: Number,
    weight: FontWeight,
    spacingEm: Double,
) = TextStyle(
    fontFamily = AppFontFamily,
    fontSize = size.toDouble().sp,
    lineHeight = line.toDouble().sp,
    fontWeight = weight,
    letterSpacing = (size.toDouble() * spacingEm).sp,
)

val LocalAppTypography = staticCompositionLocalOf { AppTypography() }
