package com.luislee241203.lab10.ui.characters

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.luislee241203.lab10.data.Character
import com.luislee241203.lab10.ui.loadings.ErrorCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable

//Pantalla de listado de personajes.
fun screenCharacters(
    on_click_personaje: (Int) -> Unit,
    vm: CharactersViewModel = viewModel()
) {
    //Lectura del estado de UI desde viewmodel.
    val uiState = vm.state.collectAsStateWithLifecycle().value

    //Texto superior de Characters.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Characters") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF27F5F2),
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->

        //When para los estados de carga.
        when {

            //Estado de loading
            uiState.isLoading -> {

                Box(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    //Rueda de carga.
                    CircularProgressIndicator(color = Color(0xFF27F5F2))
                }
            }

            //Estado de error
            uiState.hasError -> {

                //Llama a la funcion del archivo errorLayout.
                //ErrorCard para mostrar el error al cargar.
                ErrorCard(
                    message = "No se pudo obtener la lista de personajes",
                    onRetry = {vm.loadCharacters()},
                    Modifier.padding(padding)
                )

            }

            //Muestra la lista de los personajes.
            else -> {

                val personajes = uiState.data.orEmpty()

                //LazyColumn para scroll.
                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {

                    //Division en la lista de los personajes.
                    items(personajes, key = { it.id }) { personaje ->
                        Personaje(personaje) { on_click_personaje(personaje.id) }
                        Divider()
                    }
                }
            }
        }
    }
}

@Composable
//Informacion del personaje.
private fun Personaje(
    personaje: Character,
    on_click: () -> Unit
) {

    //Row para ordenar la informacion del personaje.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { on_click() }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!personaje.image.isNullOrBlank()) {

            //Imagen tomada con coil.
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(personaje.image)
                    .crossfade(true)
                    .build(),
                contentDescription = personaje.name,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
            )
        } else {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
            )
        }

        Spacer(Modifier.width(12.dp))

        //Columna de nombre y especie del personaje.
        Column(Modifier.weight(1f)) {
            Text(
                personaje.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                "${personaje.species} - ${personaje.status}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}