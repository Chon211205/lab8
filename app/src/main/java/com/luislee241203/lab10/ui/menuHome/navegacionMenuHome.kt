package com.luislee241203.lab10.ui.menuHome

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

//Serializable para el destino de home
@Serializable
data object DestinoHome

//Funcion para registar el subgrafo de home
fun NavGraphBuilder.homeGraph(
    onCerrarSesion: () -> Unit
) {
    composable<DestinoHome> {
        screenHome(
            cerrar_sesion = onCerrarSesion
        )
    }
}