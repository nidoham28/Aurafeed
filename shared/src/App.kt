import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import core.design.theme.AppTheme
import core.design.theme.ThemeMode
import org.jetbrains.compose.reload.DevelopmentEntryPoint

@Preview
@DevelopmentEntryPoint
@Composable
fun App() {
    AppTheme(mode = ThemeMode.SYSTEM) {
        // Your application UI
    }
}