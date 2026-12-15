package features.auth.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import features.auth.page.LoginScreen
import features.auth.page.RegisterScreen

@Composable
fun AuthScreen(
    onLoggedIn: () -> Unit = {},
    onRegistered: () -> Unit = {},
    onRequiresConfirmation: () -> Unit = {},
    onForgotPassword: () -> Unit = {},
    onModeChange: () -> Unit = {}, // e.g. clear mode-specific state in your ViewModel
) {
    var showLogin by rememberSaveable { mutableStateOf(true) }

    if (showLogin) {
        LoginScreen(
            onLoggedIn = onLoggedIn,
            onForgotPasswordClick = onForgotPassword,
            onRegisterClick = {
                showLogin = false
                onModeChange()
            },
        )
    } else {
        RegisterScreen(
            onRegistered = onRegistered,
            onRequiresConfirmation = onRequiresConfirmation,
            onLogin = {
                showLogin = true
                onModeChange()
            },
        )
    }
}