package org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaClaro = lightColorScheme(
    primary = PrimarioClaro,
    onPrimary = SobrePrimarioClaro,
    secondaryContainer = SecundarioContenedorClaro,
    onSecondaryContainer = SobreSecundarioContenedorClaro,
    surfaceVariant = SuperficieVariantClaro,
    background = FondoClaro,
    onBackground = SobreFondoClaro,
    surface = FondoClaro,
    onSurface = SobreFondoClaro
)

private val EsquemaOscuro = darkColorScheme(
    primary = PrimarioOscuro,
    onPrimary = SobrePrimarioOscuro,
    secondaryContainer = SecundarioContenedorOscuro,
    onSecondaryContainer = SobreSecundarioContenedorOscuro,
    surfaceVariant = SuperficieVariantOscuro,
    background = FondoOscuro,
    onBackground = SobreFondoOscuro,
    surface = FondoOscuro,
    onSurface = SobreFondoOscuro
)

@Composable
fun P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) EsquemaOscuro else EsquemaClaro,
        typography = Typography,
        content = content
    )
}