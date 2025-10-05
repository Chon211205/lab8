package com.luislee241203.lab10.ui.characters

//Librerias importadas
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

class CharactersViewModel : ViewModel() {

    //Estado mutable con StateFlow.
    private val _state = MutableStateFlow(UiState<List<Character>>(isLoading = true))

    //Estado inmutable que se mira en la UI
    val state = _state.asStateFlow()

    init { loadCharacters() }

    //Funcion para cargar la lista de personajes.
    fun loadCharacters() {
        _state.value = UiState(isLoading = true)
        viewModelScope.launch {
            try {

                //Simulacion de carga (4 segundos)
                delay(4000)

                //Asignacion del numero del 1 al 10 para la probabilidad de error.
                val roll = Random.nextInt(from = 1, until = 11) // 1..10

                //Probabilidad de error.
                if (roll % 2 == 0) {

                    val list = CharacterDb().getAllCharacters()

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