package com.luislee241203.lab9

//Archivo de perfil

//Librerias importadas
import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

//Funcion de perfil
@Composable
fun Perfil() {

    //Box para almacenar la informacion.
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center

    ) {
        //Columna de la informacion.
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Imagen del perfil
            AsyncImage(
                model = "https://i.redd.it/what-is-the-best-tanjiro-meme-face-here-v0-e23swhcl6yfb1.jpg?width=1027&format=pjpg&auto=webp&s=4ed04ca2150a714cdaf4c73cfce708a85a8486e3",
                contentDescription = null,
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
            )

            //Nombre del perfil.
            Text(
                text = "Nombre: Luis Alfredo Lee Hsu"
            )

            //Carnet del perfil.
            Text(
                text = "Carnet: 241203"
            )

            Spacer(Modifier.height(100.dp))

            //Boton para salir de la app.
            val context = LocalContext.current
            val activity = context as? Activity
            Button (
                onClick = {
                    activity?.finishAffinity()
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF27CFF5)
                )
            ) {
                Text(
                    "Cerrar sesion"
                )
            }
        }
    }
}