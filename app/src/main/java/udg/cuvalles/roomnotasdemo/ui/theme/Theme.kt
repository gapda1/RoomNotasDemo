package udg.cuvalles.roomnotasdemo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = AzulPrincipal,
    secondary = AzulOscuro,
    tertiary = AzulClaro,
    background = GrisFondo,
    surface = Blanco,
    surfaceVariant = GrisFondo,
    onPrimary = Blanco,
    onBackground = GrisOscuro,
    onSurface = GrisOscuro,
    onSurfaceVariant = GrisTexto,
    error = Rojo
)

@Composable
fun RoomNotasDemoTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}