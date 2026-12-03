// Participantes: Eduardo Leiver Vargas Mencía y Adrián Stephano Alvarado Dávila

package org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado.ui.theme.P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
                Galeria()
            }
        }
    }
}

@Composable
fun Galeria(modifier:Modifier=Modifier) {
    //EDUARDO: Arrays y Estado principal

    val titulosFotos=arrayOf(
        R.string.foto_1_titulo,
        R.string.foto_2_titulo,
        R.string.foto_3_titulo,
        R.string.foto_4_titulo,
        R.string.foto_5_titulo,
        R.string.foto_6_titulo
    )
    val anyos=arrayOf(600,80,1931,1450,221,1653)
    val descripcionesFotos=arrayOf(
        R.string.foto_1_descripcion,
        R.string.foto_2_descripcion,
        R.string.foto_3_descripcion,
        R.string.foto_4_descripcion,
        R.string.foto_5_descripcion,
        R.string.foto_6_descripcion
    )

    val indiceActual by remember{ mutableStateOf(0) }
    val total=titulosFotos.size

    val imagen=when(indiceActual){
        0 -> R.drawable.chichen_itza
        1 -> R.drawable.coliseo_roma
        2 -> R.drawable.cristo_redentor
        3 -> R.drawable.machu_picchu
        4 ->R.drawable.muralla_china
        else -> R.drawable.taj_mahal
    }
    //AMBOS: Llamadas a los componentes
    Column(
        modifier=modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ){
        BarraTitulo(
            titulo=stringResource(R.string.galeria_titulo)
        )
        MarcoImagen(
            imagen=imagen,
            descripciones=descripcionesFotos[indiceActual]

        )
        InfoImagen()
        PanelBotones()
    }

}

//Eduardo: BarraTitulo() y MarcoImagen()

@Composable
fun BarraTitulo(titulo:String,modifier:Modifier=Modifier){
    
}

@Composable
fun MarcoImagen(
    imagen:Int,
    descripciones: Int,
    modifier:Modifier=Modifier
){}


//ADRIAN : InfoImagen y PanelBotones

@Composable
fun InfoImagen() {

}

@Composable
fun PanelBotones() {

}



@Preview(showBackground = true)
@Composable
fun GaleriaPreview() {
    P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme {
        Galeria()
    }
}