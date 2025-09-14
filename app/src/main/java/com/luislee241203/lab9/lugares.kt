package com.luislee241203.lab9

//Archivo de lugares

//Librerias importadas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.net.URLEncoder
import java.net.URLDecoder

//Atributos de los lugares
//Utilizacion de Serializable para mandar todos a otras rutas o pantallas.
@Serializable
data class Location(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String
)

class LocationDb {

    //Clase con los contructores de lugares.
    //id, name, type, dimension.
    private val locations: List<Location> = listOf(
        Location(1, "Earth (C-137)", "Planet", "Dimension C-137"),
        Location(2, "Abadango", "Cluster", "unknown"),
        Location(3, "Citadel of Ricks", "Space station", "unknown"),
        Location(4, "Worldender's lair", "Planet", "unknown"),
        Location(5, "Anatomy Park", "Microverse", "Dimension C-137"),
        Location(6, "Interdimensional Cable", "TV", "unknown"),
        Location(7, "Immortality Field Resort", "Resort", "unknown"),
        Location(8, "Post-Apocalyptic Earth", "Planet", "Post-Apocalyptic Dimension"),
        Location(9, "Purge Planet", "Planet", "Replacement Dimension"),
        Location(10, "Venzenulon 7", "Planet", "unknown"),
        Location(11, "Bepis 9", "Planet", "unknown"),
        Location(12, "Cronenberg Earth", "Planet", "Cronenberg Dimension"),
        Location(13, "Nuptia 4", "Planet", "unknown"),
        Location(14, "Giant's Town", "Fantasy town", "Fantasy Dimension"),
        Location(15, "Bird World", "Planet", "unknown"),
        Location(16, "St. Gloopy Noops Hospital", "Space station", "unknown"),
        Location(17, "Earth (5-126)", "Planet", "Dimension 5-126"),
        Location(18, "Mr. Goldenfold's dream", "Dream", "Dimension C-137"),
        Location(19, "Gromflom Prime", "Planet", "Replacement Dimension"),
        Location(20, "Earth (Replacement Dimension)", "Planet", "Replacement Dimension")
    )

    //getter de las locaciones
    fun getAllLocations(): List<Location> = locations
}

object LocationRepository {
    private val db = LocationDb()
    fun getLocations(): List<Location> = db.getAllLocations()
}

//Funcion de rutas y pantallas.
@Composable
fun Lugares() {

    //Utilizar rememberNavController y guardar en una variable
    val navController = rememberNavController()

    //Uso de NavHost para las rutas
    NavHost(navController = navController, startDestination = "locations") {

        //Ruta de lugares
        composable("locations") {
            LocationsScreen(
                locations = LocationRepository.getLocations(),
                onLocationClick = { loc ->
                    val json = Json.encodeToString(Location.serializer(), loc)
                    val encoded = URLEncoder.encode(json, "UTF-8")
                    navController.navigate("location/$encoded")
                }
            )
        }

        //Ruta de lugares mas detallado.
        composable(
            route = "location/{loc}",
            arguments = listOf(navArgument("loc") { type = NavType.StringType })
        ) { backStack ->
            val encoded = backStack.arguments?.getString("loc") ?: return@composable
            val json = URLDecoder.decode(encoded, "UTF-8")
            val location = Json.decodeFromString(Location.serializer(), json)

            LocationDetail(location = location, onBack = { navController.popBackStack() })
        }
    }
}

//Pantalla de lugares
@Composable
private fun LocationsScreen(
    //Se asigna una lista con los lugares.
    locations: List<Location>,
    //Al tocar item lo llama.
    onLocationClick: (Location) -> Unit
) {
    //Columna principal
    Column(Modifier.fillMaxSize()) {

        //TopBar para el texto de locations.
        TopBar(title = "Locations")

        //LazyColumn para scroll de la lista de lugares.
        LazyColumn(Modifier.fillMaxSize()) {
            items(locations) { loc ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { onLocationClick(loc) }
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Avatar circular con inicial del planeta.
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF27CFF5)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = (loc.name.firstOrNull() ?: '?').toString(),
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    //Informacion del planeta
                    Column(Modifier.weight(1f)) {
                        Text(loc.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("${loc.type} · ${loc.dimension}", fontSize = 13.sp, color = Color.Gray)
                    }
                }
                //Divisor entre las fichas de los planetas.
                Divider()
            }
        }
    }
}

//Pantalla de informacion de planeta.
@Composable
private fun LocationDetail(location: Location, onBack: () -> Unit) {

    //Columna principal
    Column(Modifier.fillMaxSize()) {

        //TopBar para el texto de Location detail.
        TopBar(title = "Location Detail", showBack = true, onBack = onBack)

        //Columna de informacion.
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Icono con la inicial del planeta.
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF27CFF5)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = (location.name.firstOrNull() ?: '?').toString(),
                    color = Color.White,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))

            //Informacion de los planetas
            Text(location.name, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(24.dp))

            //Funcion de orden para la informacion.
            InfoRow("Type:", location.type)
            InfoRow("Dimension:", location.dimension)
            InfoRow("ID:", location.id.toString())
        }
    }
}

//TopBar para el boton de retroceso.
@Composable
private fun TopBar(

    title: String,
    showBack: Boolean = false,
    onBack: (() -> Unit)? = null
) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(Color(0xFF27CFF5))
            .height(50.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        //Boton de retroceso.
        if (showBack && onBack != null) {

            Spacer(Modifier.width(12.dp))

            //Flecha de retroceso
            Text(
                text = "←",
                color = Color.White,
                fontSize = 22.sp,
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(end = 8.dp)
            )
        } else {
            Spacer(Modifier.width(20.dp))
        }
        Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}

//Funcion para mantener una estructura fija para la informacion de los personajes.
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
