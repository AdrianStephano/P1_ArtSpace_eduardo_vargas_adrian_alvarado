package org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = TerracotaDark,
    onPrimary = OnTerracotaDark,
    secondaryContainer = ArenaContenedorDark,
    onSecondaryContainer = OnArenaContenedorDark,
    surfaceVariant = MarcoPiedraDark,
    background = FondoGaleriaDark,
    surface = FondoGaleriaDark
)

private val LightColorScheme = lightColorScheme(
    primary = TerracotaLight,
    onPrimary = OnTerracotaLight,
    secondaryContainer = ArenaContenedorLight,
    onSecondaryContainer = OnArenaContenedorLight,
    surfaceVariant = MarcoPiedraLight,
    background = FondoGaleriaLight,
    surface = FondoGaleriaLight
)

@Composable
fun P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}