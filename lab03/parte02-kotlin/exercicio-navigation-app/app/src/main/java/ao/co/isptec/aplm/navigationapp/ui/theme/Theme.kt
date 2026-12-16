package ao.co.isptec.aplm.navigationapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LabColorScheme = lightColorScheme(
    primary = Brown,
    onPrimary = Color.White,
    secondary = Brown,
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Pink,
    surface = Color.White,
    onSurface = Pink,
    surfaceVariant = GreyField,
    onSurfaceVariant = Pink,
    surfaceContainerHighest = GreyField,
    outline = Brown
)

@Composable
fun NavigationAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LabColorScheme,
        typography = Typography,
        content = content
    )
}

// Campo de texto cinzento, sem linha de base
@Composable
fun labFieldColors() = TextFieldDefaults.colors(
    focusedIndicatorColor = Color.Transparent,
    unfocusedIndicatorColor = Color.Transparent
)