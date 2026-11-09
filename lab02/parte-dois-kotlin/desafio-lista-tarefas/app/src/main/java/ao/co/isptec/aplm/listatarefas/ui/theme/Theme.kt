package ao.co.isptec.aplm.listatarefas.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = lightColorScheme(
    primary = ButtonBrown,
    onPrimary = OnBrown,
    background = Color.White,
    onBackground = InkDark,
    surface = Color.White,
    onSurface = InkDark
)

@Composable
fun ListaTarefasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}