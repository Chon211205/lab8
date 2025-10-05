package com.luislee241203.lab10.ui.characters

//librerias importadas.
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import com.luislee241203.lab10.ui.loadings.ErrorCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//Pantalla de detalles de la informacion.
fun screenCharacterDetail(
    on_back: () -> Unit,
    //Lectura de la informacon para el SavedHandle en viewModel
    vm: CharacterDetailViewModel = viewModel()
) {
    val ui = vm.state.collectAsStateWithLifecycle().value

    //Texto superior de character Detail
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Character Detail") },
                navigationIcon = {
                    IconButton(onClick = on_back) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "volver",
                            tint = Color.White
                        )
                    }
                },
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
            ui.isLoading -> {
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
            ui.hasError || ui.data == null -> {

                //Funcion desde el archivo de errorlayout.
                //ErrorCard para el estado de error.
                ErrorCard(
                    message = "No se pudo obtener la informacion de los personajes",
                    onRetry = {vm.retry()},
                    Modifier.padding(padding)
                )
            }

            else -> {
                val c = ui.data

                //Columna para ordenar la informacion.
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    if (!c.image.isNullOrBlank()) {

                        //AsyncImage para utilizar coil.
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(c.image)
                                .crossfade(true)
                                .build(),
                            contentDescription = c.name,
                            modifier = Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                        )
                    }

                    //Manda a llamar los nombres
                    Text(c.name, style = MaterialTheme.typography.titleLarge)

                    //Funcion para ordenar la informacion.
                    //Manda a llamar la informacion de species, status, gender.
                    Info("Species", c.species)
                    Info("Status",  c.status)
                    Info("Gender",  c.gender)
                }
            }
        }
    }
}

//funcion para ordenar la informacion.
@Composable
private fun Info(etiqueta: String, valor: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(etiqueta, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}