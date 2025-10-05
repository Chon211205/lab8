package com.luislee241203.lab10.ui.perfil

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object DestinoProfile

fun RegistrarProfile(
    builder: NavGraphBuilder,
    cerrar_sesion: () -> Unit
) {
    builder.composable<DestinoProfile> {
        pantallaProfile(
            nombre = "Luis Lee",
            carne  = "241403",
            on_cerrar_sesion = cerrar_sesion
        )
    }
}