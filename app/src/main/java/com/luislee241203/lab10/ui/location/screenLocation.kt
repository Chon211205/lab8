package com.luislee241203.lab10.ui.location

//Librerias importadas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.luislee241203.lab10.data.Location
import com.luislee241203.lab10.ui.loadings.ErrorCard

//Funcion de pantalla de la lista de locaciones.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun screenLocations(
    on_click_location: (Int) -> Unit,
    vm: LocationsViewModel = viewModel()
) {
    val uiState = vm.state.collectAsStateWithLifecycle().value

    //Texto superior de Locations.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Locations") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF27F5F2),
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->

        //When para los estados
        when {

            //Estado de loading
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color(0xFF27F5F2))
                }
            }

            //Estado de error
            uiState.hasError -> {
                //Funcion llamada desde el archivo de errorLayout.
                //ErrorCard para mostrar pantalla de error.
                ErrorCard(
                    message = "No se pudo obtener la lista de locaciones",
                    onRetry = { vm.loadLocations() },   // ← lambda, no bound ref
                    modifier = Modifier.padding(padding)
                )

            }

            else -> {
                val locations = uiState.data.orEmpty()

                //LazyColumn para scroll de los lugares
                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(locations, key = { it.id }) { loc ->
                        Locaciones(loc) { on_click_location(loc.id) }
                        Divider()
                    }
                }
            }
        }
    }
}

//Funcion de para mostrar la informacion de locaciones en la lista. Separandolos tambien.
@Composable
private fun Locaciones(
    loc: Location,
    on_click: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { on_click() }
            .padding(16.dp)
    ) {
        Text(loc.name, style = MaterialTheme.typography.titleMedium)
        Text(
            loc.type,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}