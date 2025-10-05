package com.luislee241203.lab10.ui.location

//Librerias importadas
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luislee241203.lab10.data.Location
import com.luislee241203.lab10.data.LocationDb
import com.luislee241203.lab10.ui.loadings.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random


class LocationsViewModel : ViewModel() {

    //Estado mutable usando StateFlow.
    private val _state = MutableStateFlow(UiState<List<Location>>(isLoading = true))

    //Estado inmutable que se mira en la UI
    val state = _state.asStateFlow()

    init { loadLocations() }

    //Funcion para cargar las locaciones.
    fun loadLocations() {

        _state.value = UiState(isLoading = true)

        viewModelScope.launch {
            try {
                //Tiempo de espera (4 segundos)
                delay(4000)

                //Asignacion del 1 al 10 para el error.
                val roll = Random.nextInt(1, 11)

                //Probabilidad de error.
                if (roll % 2 == 0) {

                    val list = LocationDb().getAllLocations()

                    _state.value = UiState(isLoading = false, data = list, hasError = false)
                } else {
                    _state.value = UiState(isLoading = false, data = null, hasError = true)
                }
            } catch (_: Exception) {
                _state.value = UiState(isLoading = false, data = null, hasError = true)
            }
        }
    }
}