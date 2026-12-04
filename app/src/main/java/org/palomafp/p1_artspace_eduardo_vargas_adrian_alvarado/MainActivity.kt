// Participantes: Eduardo Leiver Vargas Mencía y Adrián Stephano Alvarado Dávila

package org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado.ui.theme.P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
    // Arrays y Estado principal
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
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        BarraTitulo(
            titulo = stringResource(R.string.galeria_titulo)
        )

        // Bloque central: Foto + Texto pegados entre sí
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            MarcoImagen(
                imagen = imagen,
                descripciones = descripcionesFotos[indiceActual],
                modifier = Modifier.weight(1f, fill = false)
            )
            Spacer(modifier = Modifier.height(12.dp))
            InfoImagen(
                tituloRes = titulosFotos[indiceActual],
                anyo = anyos[indiceActual],
                indiceActual = indiceActual,
                total = total
            )
        }

        // Bloque inferior: Botones siempre fijos en la base
        PanelBotones(
            onPrimera = { indiceActual = 0 },
            onAnterior = {
                indiceActual = if (indiceActual == 0) total - 1 else indiceActual - 1
            },
            onSiguiente = {
                indiceActual = if (indiceActual == total - 1) 0 else indiceActual + 1
            },
            onUltima = { indiceActual = total - 1 }
        )
    }
}

//Eduardo: BarraTitulo() y MarcoImagen()

@Composable
fun BarraTitulo(titulo: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(vertical = 16.dp, horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Composable
fun MarcoImagen(
    imagen: Int,
    descripciones: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .padding(horizontal = 24.dp)
            .aspectRatio(1f),
        shadowElevation = 8.dp,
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


//ADRIAN : InfoImagen y PanelBotones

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
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shadowElevation = 4.dp,
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.titulo_con_anyo, tituloTexto, anyo),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.contador_imagen, indiceActual + 1, total),
                fontSize = 14.sp,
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
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Button(
            onClick = onPrimera,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = stringResource(R.string.boton_primera),
                fontSize = 11.sp,
                maxLines = 1
            )
        }
        Button(
            onClick = onAnterior,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = stringResource(R.string.boton_anterior),
                fontSize = 11.sp,
                maxLines = 1
            )
        }
        Button(
            onClick = onSiguiente,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = stringResource(R.string.boton_siguiente),
                fontSize = 11.sp,
                maxLines = 1
            )
        }
        Button(
            onClick = onUltima,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = stringResource(R.string.boton_ultima),
                fontSize = 11.sp,
                maxLines = 1
            )
        }
    }
}



@Preview(showBackground = true,name="modo claro")
@Composable
fun GaleriaPreview() {
    P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Galeria(modifier = Modifier.padding(innerPadding))
        }
    }
}