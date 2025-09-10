package com.luislee241203.lab8

//Librerias importadas
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil.compose.AsyncImage
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.net.URLEncoder
import java.net.URLDecoder


//Atributos de los personajes
@Serializable //Utilizacion de Serializable para mandar todos a otras rutas o pantallas.
data class Character(
    val id: Int,
    val name: String,
    val species: String,
    val status: String,
    val gender: String,
    val image: String
)

//Clase con los contructores de Characters.
//id, name, species, status, gender, image.
private val Characters = listOf(
    Character(1, "Rick Sanchez", "Alive", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/1.jpeg"),
    Character(2, "Morty Smith", "Alive", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/2.jpeg"),
    Character(3, "Summer Smith", "Alive", "Human", "Female", "https://rickandmortyapi.com/api/character/avatar/3.jpeg"),
    Character(4, "Beth Smith", "Alive", "Human", "Female", "https://rickandmortyapi.com/api/character/avatar/4.jpeg"),
    Character(5, "Jerry Smith", "Alive", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/5.jpeg"),
    Character(6, "Abadango Cluster Princess", "Alive", "Alien", "Female", "https://rickandmortyapi.com/api/character/avatar/6.jpeg"),
    Character(7, "Abradolf Lincler", "unknown", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/7.jpeg"),
    Character(8, "Adjudicator Rick", "Dead", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/8.jpeg"),
    Character(9, "Agency Director", "Dead", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/9.jpeg"),
    Character(10, "Alan Rails", "Dead", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/10.jpeg"),
    Character(11, "Albert Einstein", "Dead", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/11.jpeg"),
    Character(12, "Alexander", "Dead", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/12.jpeg"),
    Character(13, "Alien Googah", "unknown", "Alien", "unknown", "https://rickandmortyapi.com/api/character/avatar/13.jpeg"),
    Character(14, "Alien Morty", "unknown", "Alien", "Male", "https://rickandmortyapi.com/api/character/avatar/14.jpeg"),
    Character(15, "Alien Rick", "unknown", "Alien", "Male", "https://rickandmortyapi.com/api/character/avatar/15.jpeg"),
    Character(16, "Amish Cyborg", "Dead", "Alien", "Male", "https://rickandmortyapi.com/api/character/avatar/16.jpeg"),
    Character(17, "Annie", "Alive", "Human", "Female", "https://rickandmortyapi.com/api/character/avatar/17.jpeg"),
    Character(18, "Antenna Morty", "Alive", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/18.jpeg"),
    Character(19, "Antenna Rick", "unknown", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/19.jpeg"),
    Character(20, "Ants in my Eyes Johnson", "unknown", "Human", "Male", "https://rickandmortyapi.com/api/character/avatar/20.jpeg")
)

//Main activity
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Lab8() }
    }
}

//Funcion de control de rutas y pantallas
@Preview(showBackground = true)
@Composable
fun Lab8() {
    //Variable para asignar un navController con remember.
    val navController = rememberNavController()

    //Navhost para asignar el navController y el inicio de la aplicacion como parametros
    NavHost(navController = navController, startDestination = "inicio") {
        //Pantalla de inicio
        composable(
            "inicio") {
            Inicio(navController)
        }

        //Pantalla de la lista de los personajes
        composable(
            "characters"
        ) { Characters(navController)
        }

        //Ruta que recibe el Character serializado como JSON para utilizarlo en otras pantallas
        composable(
            //Asignacion de ruta
            route = "character/{personajes}",
            //Recibe como argumento la lista de personajes
            arguments = listOf(navArgument("personajes") { type = NavType.StringType })
        ) { backStack ->
            //Conversion de url a json
            val encoded = backStack.arguments?.getString("personajes") ?: return@composable
            val json = URLDecoder.decode(encoded, "UTF-8")
            val character = Json.decodeFromString<Character>(json)

            //Pantalla de detalle de los personajes
            CharacterDetalle(
                character = character,
                //boton de regreso de pantalla
                onBack = { navController.popBackStack() }
            )
        }
    }
}

//Desarrollo de la pantalla de inicio
@Composable
fun Inicio(navController: NavHostController) {
    Box(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = "https://vectorseek.com/wp-content/uploads/2023/07/Rick-and-Morty-Logo-Vector.jpg",
                contentDescription = null
            )

            Spacer(Modifier.height(20.dp))

            //Al hacer click el boton acciona al composable para ir a la ruta donde esta la lista de personajes.
            Button(
                onClick = { navController.navigate("characters") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF27CFF5)),
                modifier = Modifier.width(200.dp)

            ) { Text(text = "Entrar") }

            Spacer(Modifier.height(300.dp))

            //Texto inferior con mi nombre y carnet.
            Text(text = "Luis Alfredo Lee Hsu - #241203")
        }
    }
}

//Pantalla de lista de personajes.
@Composable
fun Characters(navController: NavHostController) {
    Column(Modifier.fillMaxSize()) {
        //Texto de Characters superior.
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFF27CFF5))
                .height(50.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(20.dp))
            Text(
                text = "Characters",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        //LazyColumn para hacer scroleable la lista de personajes.
        LazyColumn(Modifier.fillMaxSize()) {
            //Renderiza solo lo que se muestra en pantalla con items
            items(Characters) { c ->

                //Ficha de personaje.
                Row(
                    Modifier
                        .fillMaxWidth()
                        //Se utiliza el serializar para la navegacion entre las paginas
                        .clickable {
                            val json = Json.encodeToString(c)
                            val encoded = URLEncoder.encode(json, "UTF-8")
                            navController.navigate("character/$encoded")
                        }
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    //Utilizacion de asyncImage para extraer la imagen desde una url.
                    AsyncImage(
                        model = c.image,
                        contentDescription = null,
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                    )

                    Spacer(Modifier.width(12.dp))

                    //Columna con informacion breve del personaje.
                    Column(Modifier.weight(1f)) {

                        Text(c.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)

                        Text("${c.species} · ${c.status}", fontSize = 13.sp, color = Color.Gray)
                    }
                }
                //Divisor entre las fichas de personajes.
                Divider()
            }
        }
    }
}

//Pantalla de informacion detallada de personaje.
@Composable
fun CharacterDetalle(character: Character, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFF27CFF5))
                .height(50.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Spacer(Modifier.width(12.dp))

            //Felcha de regreso.
            Text(
                text = "←",
                color = Color.White,
                fontSize = 22.sp,
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(end = 8.dp)
            )

            //Texto con Character Detail.
            Text(
                text = "Character Detail",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        //Columna principal para almacenar la informacion del personaje.
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Imagen del personaje
            AsyncImage(
                model = character.image,
                contentDescription = null,
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
            )

            Spacer(Modifier.height(12.dp))

            //Informacion de personaje.
            Text(character.name, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)

            Spacer(Modifier.height(24.dp))

            //Funcion de orden para la informacion.
            Orden("Status:", character.species)
            Orden("Species:", character.status)
            Orden("Gender:", character.gender)
        }
    }
}


//Funcion para mantener una estructura fija para la informacion de los personajes.
@Composable
private fun Orden(label: String, value: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        Text(value, fontWeight = FontWeight.Medium)
    }
}
