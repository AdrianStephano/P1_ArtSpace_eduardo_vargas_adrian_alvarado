// Participantes: Eduardo Leiver Vargas Mencía y Adrián Stephano Alvarado Dávila

package org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado.ui.theme.P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme

/*
 * Arquitectura general de la app:
 * Galeria() es el único composable que guarda estado (indiceActual) y el que decide qué
 * se pinta. BarraTitulo, MarcoImagen, InfoImagen, PanelBotones y BotonGaleria no guardan
 * nada: reciben valores ya resueltos y lambdas. Así se pueden reutilizar y previsualizar
 *  sin depender de variables.
 */

/*
 * MainActivity solo monta la pantalla: tema con Scaffold + llamada a Galeria().
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // innerPadding se aplica aquí para respetar barra de estado y de navegación
                    Galeria(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/*
 * Pantalla completa de la galería.
 * Estructura vertical con tres bloques: barra de título (arriba), foto + info (centro, ocupa
 * el espacio sobrante) y botones (abajo).
 */
@Composable
fun Galeria(modifier: Modifier = Modifier) {
    // Arrays y estado principal
    // Se guardan los IDs de recurso (en Int) y no los textos, los cuales son stringResources
    val titulosFotos = arrayOf(
        R.string.foto_1_titulo,
        R.string.foto_2_titulo,
        R.string.foto_3_titulo,
        R.string.foto_4_titulo,
        R.string.foto_5_titulo,
        R.string.foto_6_titulo,
        R.string.foto_7_titulo
    )
    // Años como texto: permite indicar la era (d.C. / a.C.)
    // Van como String y no como Int para que el recurso incluya la era y el formato (por ejemplo
    // un a.C. no se puede representar bien con un entero) y para que se traduzcan.
    val anyos = arrayOf(
        stringResource(R.string.fecha_construccion_muralla_china),
        stringResource(R.string.fecha_construccion_petra),
        stringResource(R.string.fecha_construccion_coliseo_romano),
        stringResource(R.string.fecha_construccion_chichen_itza),
        stringResource(R.string.fecha_construccion_machu_picchu),
        stringResource(R.string.fecha_construccion_taj_mahal),
        stringResource(R.string.fecha_construccion_cristo_redentor)
    )
    // Las descripciones no se ven en pantalla, se usan como contentDescription de la imagen
    // para que TalkBack pueda describir la foto a personas con discapacidad visual.
    val descripcionesFotos = arrayOf(
        R.string.foto_1_descripcion,
        R.string.foto_2_descripcion,
        R.string.foto_3_descripcion,
        R.string.foto_4_descripcion,
        R.string.foto_5_descripcion,
        R.string.foto_6_descripcion,
        R.string.foto_7_descripcion
    )

    // Estado observable. remember conserva el valor entre recomposiciones (sin él, cada
    // recomposición reiniciaría el índice a 0 y siempre saldría la primera foto) y mutableStateOf
    // avisa a Compose de que debe recomponer cuando cambia. El "by" con getValue/setValue permite
    // leer y asignar indiceActual como una variable normal en vez de usar .value.
    var indiceActual by remember { mutableStateOf(0) }
    val total = titulosFotos.size

    // Pantalla ancha (tablet / móvil en horizontal) ajustado a partir de 600 dp (cambia el ancho
    // de los botones y la barra de título de la app)
    val pantallaAncha = LocalConfiguration.current.screenWidthDp >= 600

    // Devuelve el drawable que toca según el índice. Como un Int no se puede
    // cubrir entero, el else hace de último caso.
    val imagen = when (indiceActual) {
        0 -> R.drawable.muralla_china
        1 -> R.drawable.petra
        2 -> R.drawable.coliseo_roma
        3 -> R.drawable.chichen_itza
        4 -> R.drawable.machu_picchu
        5 -> R.drawable.taj_mahal
        else -> R.drawable.cristo_redentor
    }

    // Columna raíz. padding(bottom = 16.dp) separa los botones del borde inferior, y
    // CenterHorizontally centra en el eje horizontal lo que pertenece a la columna.
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Barra de título (ocupa el ancho completo)
        // Se le pasa un stringResource.
        BarraTitulo(
            titulo = stringResource(R.string.galeria_titulo)
        )

        // Bloque central: foto + info, centrados en el espacio de la pantalla
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            MarcoImagen(
                imagen = imagen,
                descripciones = descripcionesFotos[indiceActual]
            )
            // Separador de 16 dp entre foto e info, para no meter márgenes en cada composable
            Spacer(modifier = Modifier.height(16.dp))
            InfoImagen(
                tituloRes = titulosFotos[indiceActual],
                anyo = anyos[indiceActual],
                indiceActual = indiceActual,
                total = total
            )
        }

        // Bloque inferior: en móvil, mismo ancho que en el PDF de la práctica; e tablet, más grande.
        // Navegación: Primera = 0 y Última = total - 1 (el último índice, no el total).
        // Anterior y Siguiente son circulares: desde la primera foto, "Anterior" salta a la
        // última, y desde la última, "Siguiente" vuelve a la primera. Se logra con un if
        PanelBotones(
            pantallaAncha = pantallaAncha,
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

// Eduardo: BarraTitulo() y MarcoImagen()

/*
 * Título de la app: una franja con el título y una línea debajo. Va dentro de una
 * Column para que la franja y la línea formen un solo bloque que ocupe el ancho completo. Los Box
 * internos usan un Modifier nuevo y no el parámetro modifier, porque este último pertenece al
 * elemento raíz (la columna) y es el que controla quien llama a la función.
 * Los colores salen de MaterialTheme.colorScheme: el par
 * secondaryContainer / onSecondaryContainer logra contraste suficiente tanto en modo claro
 * como en oscuro, porque ambos temas están definidos en la paleta de Theme.kt.
 */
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
            // Se parte del estilo titleLarge del tema y se sobrescriben solo peso, familia y
            // espaciado entre letras. Fuente personalizada Serif.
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
        // Línea de separación bajo el título
        // Un Box de 2 dp con fondo en el color primary hace de divisor; es el mismo color que
        // usan los botones.
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(MaterialTheme.colorScheme.primary)
        )
    }
}

/*
 * Marco de la foto. El tamaño es fijo (300 dp) y cuadrado, así todas las
 * imágenes ocupen exactamente el mismo espacio en móvil y en tablet, sin importar sus
 * proporciones originales. Un tamaño relativo, como fillMaxWidth, haría que la foto creciera en
 * una pantalla grande.
 * Surface recorta su contenido a la forma indicada, y shadowElevation le da la sombra.
 */
@Composable
fun MarcoImagen(
    imagen: Int,
    descripciones: Int,
    modifier: Modifier = Modifier
) {
    // Marco cuadrado de tamaño fijo: todas las fotos ocupan el mismo espacio
    Surface(
        modifier = modifier.size(300.dp),
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        // ContentScale.Crop rellena el cuadrado completo y recorta lo que sobra sin deformar la
        // imagen. Con Fit quedarían bandas vacías y con FillBounds se estiraría.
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

/*
 * Tarjeta con el título, el año y el contador. Mide lo mismo que la foto (300 dp) para que
 * ambas queden alineadas.
 * tituloRes llega como resource ID; el año llega ya como String desde
 * Galeria().
 */
@Composable
fun InfoImagen(
    tituloRes: Int,
    anyo: String,
    indiceActual: Int,
    total: Int,
    modifier: Modifier = Modifier
) {
    val tituloTexto = stringResource(id = tituloRes)

    Surface(
        modifier = modifier.width(300.dp),
        shadowElevation = 4.dp,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // textAlign centrado hace que, si el título ocupa dos líneas, ambas queden centradas.
            Text(
                text = stringResource(R.string.titulo_con_anyo, tituloTexto, anyo),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(6.dp))
            // El índice interno empieza en 0, pero el usuario espera ver "Imagen 1/7"; por eso, indiceActual + 1.
            Text(
                text = stringResource(R.string.contador_imagen, indiceActual + 1, total),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

/*
 * Fila con los cuatro botones. Recibe una lambda por botón.
 */
@Composable
fun PanelBotones(
    pantallaAncha: Boolean,
    onPrimera: () -> Unit,
    onAnterior: () -> Unit,
    onSiguiente: () -> Unit,
    onUltima: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Móvil: 300 dp (alineado con la foto). Tablet: 440 dp.
    // Con un ancho fijo se evita que en una tablet de 1280 dp los botones se estiren por toda
    // la pantalla. En ancho también aumenta la separación entre botones.
    val anchoPanel = if (pantallaAncha) 440.dp else 300.dp
    val separacion = if (pantallaAncha) 8.dp else 4.dp

    // weight(1f) en cada botón reparte el ancho a partes iguales, de modo que los cuatro miden
    // lo mismo. spacedBy añade el hueco entre ellos.
    Row(
        modifier = modifier.width(anchoPanel),
        horizontalArrangement = Arrangement.spacedBy(separacion)
    ) {
        BotonGaleria(
            textoRes = R.string.boton_primera,
            pantallaAncha = pantallaAncha,
            onClick = onPrimera,
            modifier = Modifier.weight(1f)
        )
        BotonGaleria(
            textoRes = R.string.boton_anterior,
            pantallaAncha = pantallaAncha,
            onClick = onAnterior,
            modifier = Modifier.weight(1f)
        )
        BotonGaleria(
            textoRes = R.string.boton_siguiente,
            pantallaAncha = pantallaAncha,
            onClick = onSiguiente,
            modifier = Modifier.weight(1f)
        )
        BotonGaleria(
            textoRes = R.string.boton_ultima,
            pantallaAncha = pantallaAncha,
            onClick = onUltima,
            modifier = Modifier.weight(1f)
        )
    }
}

/*
 * Botón reutilizable: se extrae a un composable propio para no repetir cuatro veces el mismo
 * bloque de estilo, y cualquier cambio visual se hace una sola vez.
 */
@Composable
fun BotonGaleria(
    textoRes: Int,
    pantallaAncha: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // El borde de 1 dp en onSecondaryContainer rodea cada botón sobre el fondo en ambos temas.
    Button(
        onClick = onClick,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSecondaryContainer),
        shape = RoundedCornerShape(8.dp),
        // Con el padding por defecto (24 dp por lado) el texto no cabe en 4 botones
        contentPadding = PaddingValues(
            horizontal = 4.dp,
            vertical = if (pantallaAncha) 14.dp else 8.dp
        ),
        modifier = modifier
    ) {
        // maxLines = 1 evita que un texto largo salte de línea y que un botón quede más alto que los demás.
        Text(
            text = stringResource(textoRes),
            fontSize = if (pantallaAncha) 15.sp else 12.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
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