package core.design.typography

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

val AppTypography = Typography(

    displayLarge = TextStyle(
        fontSize = 57.sp,
        fontWeight = AppFont.Regular
    ),

    headlineLarge = TextStyle(
        fontSize = 32.sp,
        fontWeight = AppFont.Bold
    ),

    titleLarge = TextStyle(
        fontSize = 22.sp,
        fontWeight = AppFont.SemiBold
    ),

    bodyLarge = TextStyle(
        fontSize = 16.sp,
        fontWeight = AppFont.Regular
    ),

    bodyMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = AppFont.Regular
    ),

    labelLarge = TextStyle(
        fontSize = 14.sp,
        fontWeight = AppFont.Medium
    )
)