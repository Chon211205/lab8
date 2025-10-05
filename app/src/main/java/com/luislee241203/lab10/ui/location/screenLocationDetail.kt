package com.luislee241203.lab10.ui.location

//Librerias importadas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.luislee241203.lab10.ui.loadings.ErrorCard

//Pantalla de locaciones detalladas.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun screenLocationsDetails(
    on_back: () -> Unit,
    //Lectura de informacion desde el viewModel
    vm: LocationDetailViewModel = viewModel()
) {
    val ui = vm.state.collectAsStateWithLifecycle().value

    //Texto superior de Location Details.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Location Details") },
                navigationIcon = {
                    IconButton(onClick = on_back) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "volver",
                            tint = MaterialTheme.colorScheme.onPrimary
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

        //When para los estados.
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

            //Estado de error.
            ui.hasError || ui.data == null -> {

                //Funcion llamada desde el archivo de errorLayout
                //Utiliza ErrorCard para mostrar el layout de error.
                ErrorCard(
                    message = "No se pudo obtener la informacion de la locacion",
                    onRetry = { vm.retry() },   // ← lambda, no bound ref
                    modifier = Modifier.padding(padding)
                )

            }

            else -> {

                val loc = ui.data

                //Columna para la informacion detallada.
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .padding(24.dp)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(loc.name, style = MaterialTheme.typography.titleLarge)

                    Info("ID", loc.id.toString())
                    Info("Type", loc.type)
                    Info("Dimension", loc.dimension)
                }
            }
        }
    }
}

//Funcion para ordenar la informacion.
@Composable
private fun Info(etiqueta: String, valor: String) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(etiqueta, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}