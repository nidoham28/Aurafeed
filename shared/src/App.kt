import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import core.design.theme.AppTheme
import core.design.theme.ThemeConfig
import core.design.theme.ThemeMode
import core.navigation.AppNavigation
import org.jetbrains.compose.reload.DevelopmentEntryPoint

@Preview
@DevelopmentEntryPoint
@Composable
fun App() {
    AppTheme(config = ThemeConfig(mode = ThemeMode.System)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            AppNavigation()
        }
    }
}