package com.luislee241203.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.luislee241203.lab10.ui.login.loginGraph
import com.luislee241203.lab10.ui.menuHome.homeGraph

//Main
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

                    val nav = rememberNavController()

                    NavHost(
                        navController = nav,
                        startDestination = com.luislee241203.lab10.ui.login.DestinoLogin
                    ) {
                        loginGraph(
                            iniciar_sesion = {
                                nav.navigate(com.luislee241203.lab10.ui.menuHome.DestinoHome) {
                                    popUpTo<com.luislee241203.lab10.ui.login.DestinoLogin> { inclusive = true }
                                }
                            },
                            usuario = "Luis Lee  — 241403"
                        )

                        homeGraph(
                            onCerrarSesion = {
                                nav.navigate(com.luislee241203.lab10.ui.login.DestinoLogin) {
                                    popUpTo(0)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}