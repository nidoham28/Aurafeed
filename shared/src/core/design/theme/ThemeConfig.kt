package core.design.theme

import androidx.compose.material3.ColorScheme

data class ThemeConfig(
    val mode: ThemeMode = ThemeMode.SYSTEM,
    val colorScheme: ColorScheme? = null
)
