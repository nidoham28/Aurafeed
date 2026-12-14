package core.design.typography

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

object AppTextStyles {

    val PostTitle = TextStyle(
        fontSize = 18.sp,
        fontWeight = AppFont.SemiBold
    )

    val Username = TextStyle(
        fontSize = 14.sp,
        fontWeight = AppFont.Medium
    )

    val Caption = TextStyle(
        fontSize = 13.sp,
        fontWeight = AppFont.Regular
    )
}