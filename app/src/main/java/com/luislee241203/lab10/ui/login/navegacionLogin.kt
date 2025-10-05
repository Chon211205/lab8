package com.luislee241203.lab10.ui.login

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

//Destino para login con serializable
@Serializable
data object DestinoLogin

//Funcion para registro del subgrafo de login.
fun NavGraphBuilder.loginGraph(
    iniciar_sesion: () -> Unit,
    usuario: String
) {
    //Registra el destino tipado.
    composable<DestinoLogin> {
        screenLogin(
            iniciar_sesion = iniciar_sesion,
            usuario = usuario
        )
    }
}