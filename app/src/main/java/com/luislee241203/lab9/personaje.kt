package com.luislee241203.lab9

//Archivo de personaje

//Librerias importadas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil.compose.AsyncImage
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.net.URLDecoder
import java.net.URLEncoder

//Atributos de los personajes
@Serializable //Utilizacion de Serializable para mandar todos a otras ruta o pantallas.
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
object CharacterRepository {

    //Clase con los contructores de Characters.
    //id, name, species, status, gender, image.
    fun getCharacters(): List<Character> = listOf(
        Character(1, "Rick Sanchez", "Human", "Alive", "Male", "https://rickandmortyapi.com/api/character/avatar/1.jpeg"),
        Character(2, "Morty Smith", "Human", "Alive", "Male", "https://rickandmortyapi.com/api/character/avatar/2.jpeg"),
        Character(3, "Summer Smith", "Human", "Alive", "Female", "https://rickandmortyapi.com/api/character/avatar/3.jpeg"),
        Character(4, "Beth Smith", "Human", "Alive", "Female", "https://rickandmortyapi.com/api/character/avatar/4.jpeg"),
        Character(5, "Jerry Smith", "Human", "Alive", "Male", "https://rickandmortyapi.com/api/character/avatar/5.jpeg"),
        Character(6, "Abadango Cluster Princess", "Alien", "Alive", "Female", "https://rickandmortyapi.com/api/character/avatar/6.jpeg"),
        Character(7, "Abradolf Lincler", "Human", "unknown", "Male", "https://rickandmortyapi.com/api/character/avatar/7.jpeg"),
        Character(8, "Adjudicator Rick", "Human", "Dead", "Male", "https://rickandmortyapi.com/api/character/avatar/8.jpeg"),
        Character(9, "Agency Director", "Human", "Dead", "Male", "https://rickandmortyapi.com/api/character/avatar/9.jpeg"),
        Character(10, "Alan Rails", "Human", "Dead", "Male", "https://rickandmortyapi.com/api/character/avatar/10.jpeg"),
        Character(11, "Albert Einstein", "Human", "Dead", "Male", "https://rickandmortyapi.com/api/character/avatar/11.jpeg"),
        Character(12, "Alexander", "Human", "Dead", "Male", "https://rickandmortyapi.com/api/character/avatar/12.jpeg"),
        Character(13, "Alien Googah", "Alien", "unknown", "unknown", "https://rickandmortyapi.com/api/character/avatar/13.jpeg"),
        Character(14, "Alien Morty", "Alien", "unknown", "Male", "https://rickandmortyapi.com/api/character/avatar/14.jpeg"),
        Character(15, "Alien Rick", "Alien", "unknown", "Male", "https://rickandmortyapi.com/api/character/avatar/15.jpeg"),
        Character(16, "Amish Cyborg", "Alien", "Dead", "Male", "https://rickandmortyapi.com/api/character/avatar/16.jpeg"),
        Character(17, "Annie", "Human", "Alive", "Female", "https://rickandmortyapi.com/api/character/avatar/17.jpeg"),
        Character(18, "Antenna Morty", "Human", "Alive", "Male", "https://rickandmortyapi.com/api/character/avatar/18.jpeg"),
        Character(19, "Antenna Rick", "Human", "unknown", "Male", "https://rickandmortyapi.com/api/character/avatar/19.jpeg"),
        Character(20, "Ants in my Eyes Johnson", "Human", "unknown", "Male", "https://rickandmortyapi.com/api/character/avatar/20.jpeg")
    )
}


//Funcion de control de rutas y pantallas
@Composable
fun Personajes() {
    //Utilizar rememberNavController y guardarlo como navController.
    val navController = rememberNavController()

    //Utilizacion de navHost para la navegacion.
    NavHost(navController = navController, startDestination = "characters") {

        //Ruta de personajes.
        composable("characters") {
            CharactersScreen(
                characters = CharacterRepository.getCharacters(),
                onCharacterClick = { c ->
                    // Usa extensiones encode/decode para evitar serializer explicito
                    val json = Json.encodeToString(c)
                    val encoded = URLEncoder.encode(json, "UTF-8")
                    navController.navigate("character/$encoded")
                }
            )
        }

        //Ruta de personajes y su informacion.
        composable(
            route = "character/{personajes}",
            arguments = listOf(navArgument("personajes") { type = NavType.StringType })
        ) { backStack ->
            val encoded = backStack.arguments?.getString("personajes") ?: return@composable
            val json = URLDecoder.decode(encoded, "UTF-8")
            val character = Json.decodeFromString<Character>(json)

            CharacterDetail(
                character = character,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

//Pantalla de los personajes y su lista.
@Composable
private fun CharactersScreen(
    characters: List<Character>,
    onCharacterClick: (Character) -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFF27CFF5))
                .height(50.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Spacer(Modifier.width(20.dp))

            Text("Characters", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        //LazyColumn para hacer scroll de la lista de personajes.
        LazyColumn(Modifier.fillMaxSize()) {
            items(characters) { c ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { onCharacterClick(c) }
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    //AsyncImage para las imagenes de los personajes.
                    AsyncImage(
                        model = c.image,
                        contentDescription = null,
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                    )

                    Spacer(Modifier.width(12.dp))

                    //Informacion de personaje, llamando los datos.
                    Column(Modifier.weight(1f)) {
                        Text(c.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("${c.species} · ${c.status}", fontSize = 13.sp, color = Color.Gray)
                    }
                }
                //Division entre fichas de personajes.
                Divider()
            }
        }
    }
}

//Pantalla de informacion detallada de personajes
@Composable
private fun CharacterDetail(character: Character, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFF27CFF5))
                .height(50.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(12.dp))

            //Flecha de regreso.
            Text(
                text = "←",
                color = Color.White,
                fontSize = 22.sp,
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(end = 8.dp)
            )

            //Texto de character detail.
            Text("Character Detail", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Imagen del personaje.
            AsyncImage(
                model = character.image,
                contentDescription = null,
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
            )

            Spacer(Modifier.height(12.dp))

            //Datos de los personjaes.
            Text(character.name, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)

            Spacer(Modifier.height(24.dp))

            //Funcion de orden para la informacion
            InfoRow("Status:", character.status)
            InfoRow("Species:", character.species)
            InfoRow("Gender:", character.gender)
        }
    }
}

//Funcion para mantener una estructura fija para la infomracion de los personajes.
@Composable
private fun InfoRow(label: String, value: String) {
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
