package com.luislee241203.lab10.ui.characters

//Librerias importadas
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luislee241203.lab10.data.Character
import com.luislee241203.lab10.data.CharacterDb
import com.luislee241203.lab10.ui.loadings.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class CharacterDetailViewModel(
    //SavedStateHandle para la informacion.
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    //Identificador del personaje, lo lee desde el savedStateHandle.
    private val characterId: Int = checkNotNull(savedStateHandle["id"])

    //Estado interno de mutable, utilizando StateFlow.
    private val _state = MutableStateFlow(UiState<Character>(isLoading = true))

    //Estado inmutable que se mira desde la UI.
    val state = _state.asStateFlow()

    init {
        load()
    }

    //Funcion de cargar la informacion del personaje.
    private fun load() {
        _state.value = UiState(isLoading = true)
        viewModelScope.launch {
            try {
                //Tiempo de espera de carga (2 segundos)
                delay(2000)

                //Asignacion de numeros del 1 al 10 para definir la probabilidad de error.
                val roll = Random.nextInt(1, 11)

                //Probabilidad de error.
                if (roll % 2 == 0) {
                    val character = CharacterDb().getCharacterById(characterId)
                    if (character != null) {
                        _state.value = UiState(isLoading = false, data = character, hasError = false)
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

    //Accion para reintentar cargar la informacion si da error.
    fun retry() = load()
}