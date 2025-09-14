package com.luislee241203.lab9

//Archivo main activity

//Librerias importadas
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

//Main activity
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            lab9()
        }
    }
}

//Funcion donde se vincula todas las relaciones de navegacion.
@Composable
fun lab9() {

    //Variable donde se guarda el indice del elemento de la barra de navegacion, indicando que empieze desde 0.
    var selectedItem by remember { mutableStateOf(0) }

    //Lista de los nombres de la barra de navegacion inferior.
    val items = listOf("Characters", "Locations", "Profile")

    //Lista de las imagenes de la barra de navegacion inferior.
    val icons = listOf(
        //Imagen de characters
        "https://cdn.hobbyconsolas.com/sites/navi.axelspringer.es/public/media/image/2019/05/rick-morty-temporada-4-llegara-noviembre.jpg?tf=3840x",
        //Imagen de locations
        "https://e0.pxfuel.com/wallpapers/1/774/desktop-wallpaper-screaming-sun-earth-rick-and-morty-rick-and-north.jpg",
        //Imagen de profile
        "https://static.tvtropes.org/pmwiki/pub/images/abcb6534_7913_4eb1_a7a5_62b081ebc628.png"

    )

    //Estructura visual de la pantalla.
    Scaffold(
        //Barra de navegacion inferior.
        bottomBar = {
            NavigationBar {
                //Se asigna la lista junto a los nombres que van en la barra de navegacion inferior.
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        //Asignacion de iconos por medio de AsyncImage para cada nombre.
                        icon = {
                            AsyncImage(
                                model = icons[index],
                                contentDescription = null,
                                Modifier.size(24.dp)
                            )
                        },
                        //Label para mostrar el texto debajo de los iconos.
                        label = { Text(item) },
                        //Para indicar el item selecciona por el usuario.
                        selected = selectedItem == index,
                        //Accion que hara el selectedItem.
                        onClick = { selectedItem = index }
                    )
                }
            }
        }
    ) {
        //Padding para el scaffold
        innerPadding ->

        //Box para almacenar todo el contenido.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),  // 👈 Aquí lo aplicás
            contentAlignment = Alignment.Center
        ) {
            //Utilizar when para mostrar el composable asigando a un indice de 0 a 2.
            when (selectedItem) {
                //cada indice tiene asignado una funcion de composable

                //Llama a la funcion de Personajes del archivo personaje
                0 -> Personajes()
                //Llama la funcion de lugares del archivo lugares
                1 -> Lugares()
                //Llama la funcon de perfil del archivo perfil.
                2 -> Perfil()
            }
        }
    }
}