// Participantes: Eduardo Leiver Vargas Mencía y Adrián Stephano Alvarado Dávila

package org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado.ui.theme.P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Galeria(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Galeria(modifier: Modifier = Modifier) {
    // Arrays y estado principal
    val titulosFotos = arrayOf(
        R.string.foto_1_titulo,
        R.string.foto_2_titulo,
        R.string.foto_3_titulo,
        R.string.foto_4_titulo,
        R.string.foto_5_titulo,
        R.string.foto_6_titulo
    )
    val anyos = arrayOf(600, 80, 1931, 1450, 221, 1653)
    val descripcionesFotos = arrayOf(
        R.string.foto_1_descripcion,
        R.string.foto_2_descripcion,
        R.string.foto_3_descripcion,
        R.string.foto_4_descripcion,
        R.string.foto_5_descripcion,
        R.string.foto_6_descripcion
    )

    var indiceActual by remember { mutableStateOf(0) }
    val total = titulosFotos.size

    val imagen = when (indiceActual) {
        0 -> R.drawable.chichen_itza
        1 -> R.drawable.coliseo_roma
        2 -> R.drawable.cristo_redentor
        3 -> R.drawable.machu_picchu
        4 -> R.drawable.muralla_china
        else -> R.drawable.taj_mahal
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Barra de título (ocupa todo el ancho)
        BarraTitulo(
            titulo = stringResource(R.string.galeria_titulo)
        )

        // Bloque central: foto + info, centrados en el espacio disponible.
        // El ancho máximo hace que la foto tenga el mismo tamaño en móvil y en tablet.
        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 360.dp)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            MarcoImagen(
                imagen = imagen,
                descripciones = descripcionesFotos[indiceActual],
                modifier = Modifier.weight(1f, fill = false)
            )
            Spacer(modifier = Modifier.height(16.dp))
            InfoImagen(
                tituloRes = titulosFotos[indiceActual],
                anyo = anyos[indiceActual],
                indiceActual = indiceActual,
                total = total
            )
        }

        // Bloque inferior: botones fijos en la base, con el mismo ancho que la foto
        PanelBotones(
            onPrimera = { indiceActual = 0 },
            onAnterior = {
                indiceActual = if (indiceActual == 0) total - 1 else indiceActual - 1
            },
            onSiguiente = {
                indiceActual = if (indiceActual == total - 1) 0 else indiceActual + 1
            },
            onUltima = { indiceActual = total - 1 },
            modifier = Modifier
                .widthIn(max = 360.dp)
                .padding(horizontal = 24.dp)
        )
    }
}

// Eduardo: BarraTitulo() y MarcoImagen()

@Composable
fun BarraTitulo(titulo: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .padding(vertical = 16.dp, horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                letterSpacing = 1.5.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
        HorizontalDivider(
            thickness = 2.dp,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun MarcoImagen(
    imagen: Int,
    descripciones: Int,
    modifier: Modifier = Modifier
) {
    // Marco cuadrado: todas las fotos ocupan exactamente el mismo espacio
    Surface(
        modifier = modifier.aspectRatio(1f),
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Image(
            painter = painterResource(id = imagen),
            contentDescription = stringResource(id = descripciones),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        )
    }
}

// Adrián: InfoImagen() y PanelBotones()

@Composable
fun InfoImagen(
    tituloRes: Int,
    anyo: Int,
    indiceActual: Int,
    total: Int,
    modifier: Modifier = Modifier
) {
    val tituloTexto = stringResource(id = tituloRes)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shadowElevation = 4.dp,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.titulo_con_anyo, tituloTexto, anyo),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.contador_imagen, indiceActual + 1, total),
                fontSize = 14.sp,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

@Composable
fun PanelBotones(
    onPrimera: () -> Unit,
    onAnterior: () -> Unit,
    onSiguiente: () -> Unit,
    onUltima: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        BotonGaleria(
            textoRes = R.string.boton_primera,
            onClick = onPrimera,
            modifier = Modifier.weight(1f)
        )
        BotonGaleria(
            textoRes = R.string.boton_anterior,
            onClick = onAnterior,
            modifier = Modifier.weight(1f)
        )
        BotonGaleria(
            textoRes = R.string.boton_siguiente,
            onClick = onSiguiente,
            modifier = Modifier.weight(1f)
        )
        BotonGaleria(
            textoRes = R.string.boton_ultima,
            onClick = onUltima,
            modifier = Modifier.weight(1f)
        )
    }
}

// Botón reutilizable para no repetir el mismo código cuatro veces
@Composable
fun BotonGaleria(
    textoRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
        modifier = modifier
    ) {
        Text(
            text = stringResource(textoRes),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )
    }
}

@Preview(showBackground = true, name = "Modo Claro")
@Composable
fun GaleriaPreview() {
    P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Galeria(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Modo Oscuro")
@Composable
fun GaleriaDarkPreview() {
    P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Galeria(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Preview(showBackground = true, device = "spec:width=1280dp,height=800dp,dpi=240", name = "Tablet")
@Composable
fun GaleriaTabletPreview() {
    P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Galeria(modifier = Modifier.padding(innerPadding))
        }
    }
}