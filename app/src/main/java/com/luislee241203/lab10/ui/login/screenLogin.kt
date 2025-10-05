package com.luislee241203.lab10.ui.login

//librerias importadas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

//Pantalla de login
@Composable
fun screenLogin(
    iniciar_sesion: () -> Unit,
    usuario: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            AsyncImage(
                model = "https://vectorseek.com/wp-content/uploads/2023/07/Rick-and-Morty-Logo-Vector.jpg",
                contentDescription = null,
            )

            Button(
                onClick = iniciar_sesion,
                modifier = Modifier.fillMaxWidth(0.75f).height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF27F5F2))
            ) {
                Text("Iniciar sesion", fontSize = 16.sp)
            }
        }
        Text(
            text = usuario,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelLarge
        )
    }
}