package com.luislee241203.lab10.ui.location

//Librarias importadas
import androidx.lifecycle.SavedStateHandle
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

class LocationDetailViewModel(
    //savedStateHandle
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    //Lee el id de las locaciones con savedStateHandle.
    private val locationId: Int = checkNotNull(savedStateHandle["id"])

    //Estado mutable con StateFlow.
    private val _state = MutableStateFlow(UiState<Location>(isLoading = true))
    val state = _state.asStateFlow()

    init {
        load()
    }

    //Funcion para cargar la informacion detallada de las locaciones.
    private fun load() {
        _state.value = UiState(isLoading = true)

        viewModelScope.launch {
            try {
                //Tiempo de espera (2 segundos)
                delay(2000)

                //Asignacion de error del 1 al 10
                val roll = Random.nextInt(1, 11)

                //Probabilidad de error
                if (roll % 2 == 0) {

                    val location = LocationDb().getLocationById(locationId)

                    if (location != null) {
                        _state.value = UiState(isLoading = false, data = location, hasError = false)
                    } else {
                        _state.value = UiState(isLoading = false, data = null, hasError = true)
                    }
                } else {
                    _state.value = UiState(isLoading = false, data = null, hasError = true)
                }
            } catch (_: Exception) {
                _state.value = UiState(isLoading = false, data = null, hasError = true)
            }
        }
    }

    fun retry() = load()
}