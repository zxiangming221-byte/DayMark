package com.daymark.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Apple SF Pro-inspired typography scale.
 *
 * Falls back to system default when SF Pro is not available on Android.
 * The visual hierarchy mirrors the HTML prototype:
 *   Display (3xl/2xl) → Headline (xl/lg) → Body (base/sm) → Caption (xs)
 */

// Best available system font that approximates SF Pro on Android
private val DisplayFont = FontFamily.Default
private val BodyFont = FontFamily.Default

val AppleTypography = Typography(
    // 56sp — Date header main
    displayLarge = TextStyle(
        fontFamily = DisplayFont,
        fontWeight = FontWeight.W600,
        fontSize = 56.sp,
        lineHeight = 60.sp,
        letterSpacing = (-0.015).sp
    ),
    // 40sp — Summary values
    displayMedium = TextStyle(
        fontFamily = DisplayFont,
        fontWeight = FontWeight.W600,
        fontSize = 40.sp,
        lineHeight = 44.sp,
        letterSpacing = (-0.015).sp
    ),
    // 28sp — Brand name
    headlineLarge = TextStyle(
        fontFamily = DisplayFont,
        fontWeight = FontWeight.W700,
        fontSize = 28.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.015).sp
    ),
    // 21sp — Habit names
    headlineMedium = TextStyle(
        fontFamily = DisplayFont,
        fontWeight = FontWeight.W600,
        fontSize = 21.sp,
        lineHeight = 25.sp
    ),
    // 17sp — Body text
    bodyLarge = TextStyle(
        fontFamily = BodyFont,
        fontWeight = FontWeight.W400,
        fontSize = 17.sp,
        lineHeight = 25.sp  // 1.47 line height
    ),
    // 14sp — Secondary text, weekday
    bodyMedium = TextStyle(
        fontFamily = BodyFont,
        fontWeight = FontWeight.W400,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    // 12sp — Captions, labels, chart
    bodySmall = TextStyle(
        fontFamily = BodyFont,
        fontWeight = FontWeight.W500,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    // 14sp — Tab labels
    labelLarge = TextStyle(
        fontFamily = BodyFont,
        fontWeight = FontWeight.W500,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),
    // 12sp — Badges, toasts
    labelMedium = TextStyle(
        fontFamily = DisplayFont,
        fontWeight = FontWeight.W700,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    // 11sp — Chart axis
    labelSmall = TextStyle(
        fontFamily = BodyFont,
        fontWeight = FontWeight.W500,
        fontSize = 11.sp,
        lineHeight = 14.sp
    )
)
