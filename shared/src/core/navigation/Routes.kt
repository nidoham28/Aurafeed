package core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey

@Serializable
data object Splash : Route

@Serializable
data object Auth : Route

@Serializable
data object Main : Route