package core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import features.auth.screen.AuthScreen
import features.main.screen.MainScreen
import features.splash.screen.SplashScreen
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

private val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(Splash::class, Splash.serializer())
            subclass(Auth::class, Auth.serializer())
            subclass(Main::class, Main.serializer())
        }
    }
}

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(navConfig, Splash)

    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {

            entry<Splash> {
                SplashScreen(
                    onTimeout = {
                        backStack.clear()
                        backStack.add(Auth)
                    }
                )
            }

            entry<Auth> {
                AuthScreen()
            }

            entry<Main> {
                MainScreen()
            }
        }
    )
}