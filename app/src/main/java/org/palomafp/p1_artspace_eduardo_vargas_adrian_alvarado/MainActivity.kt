// Participantes: Eduardo Leiver Vargas Mencía y Adrián Stephano Alvarado Dávila

package org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.palomafp.p1_artspace_eduardo_vargas_adrian_alvarado.ui.theme.P1_ArtSpace_eduardo_vargas_adrian_alvaradoTheme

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
fun Galeria() {
    //EDUARDO: Arrays y Estado principal
    //AMBOS: Llamadas a los componentes
}

//Eduardo: BarraTitulo() y MarcoImagen()

@Composable
fun BarraTitulo(){}

@Composable
fun MarcoImagen(){}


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