import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import core.design.theme.AppTheme
import core.design.theme.ThemeConfig
import core.design.theme.ThemeMode
import org.jetbrains.compose.reload.DevelopmentEntryPoint

@Preview
@DevelopmentEntryPoint
@Composable
fun App() {
    AppTheme(config = ThemeConfig(mode = ThemeMode.System)) {
        // Your application UI
    }
}