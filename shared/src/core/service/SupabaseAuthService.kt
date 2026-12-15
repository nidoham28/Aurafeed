package core.service

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlin.coroutines.cancellation.CancellationException

class SupabaseAuthService(
    private val supabaseService: SupabaseService = SupabaseService(),
) {
    suspend fun login(email: String, password: String): Result<Unit> =
        authRequest {
            supabaseService.client.auth.signInWith(Email) {
                this.email = email.trim()
                this.password = password
            }
        }

    suspend fun register(email: String, password: String): Result<RegisterResult> =
        authRequest {
            val auth = supabaseService.client.auth
            auth.signUpWith(Email) {
                this.email = email.trim()
                this.password = password
            }

            if (auth.currentSessionOrNull() != null) {
                RegisterResult.SignedIn
            } else {
                RegisterResult.ConfirmationRequired
            }
        }

    fun passwordError(password: String): String? = when {
        password.length < MIN_PASSWORD_LENGTH -> "Password must be at least 8 characters."
        password.none(Char::isLetter) -> "Password must include at least one letter."
        password.none(Char::isDigit) -> "Password must include at least one number."
        else -> null
    }

    fun friendlyMessage(error: Throwable): String {
        val message = error.message.orEmpty()
        return when {
            message.contains("invalid login credentials", ignoreCase = true) ->
                "Email or password is incorrect."
            message.contains("email not confirmed", ignoreCase = true) ->
                "Confirm your email before signing in."
            message.contains("already registered", ignoreCase = true) ->
                "An account with this email already exists."
            message.isNotBlank() -> message
            else -> "Authentication failed. Please try again."
        }
    }

    private suspend fun <T> authRequest(block: suspend () -> T): Result<T> =
        try {
            Result.success(block())
        } catch (cancellation: CancellationException) {
            throw cancellation
        } catch (exception: Exception) {
            Result.failure(exception)
        }

    private companion object {
        const val MIN_PASSWORD_LENGTH = 8
    }
}

enum class RegisterResult {
    SignedIn,
    ConfirmationRequired,
}
