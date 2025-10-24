package com.luislee241203.lab10.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.luislee241203.lab10.data.Location
import com.luislee241203.lab10.entity.DbProvider
import com.luislee241203.lab10.network.RetrofitInstance
import com.luislee241203.lab10.repo.LocationRepository
import com.luislee241203.lab10.repo.LocationRepositoryRoom
import com.luislee241203.lab10.ui.loadings.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class LocationsViewModel(
    private val repo: LocationRepository
) : ViewModel() {

    private val _state = MutableStateFlow(UiState<List<Location>>(isLoading = true))
    val state = _state.asStateFlow()

    init {
        loadLocations()
    }

    fun loadLocations() {
        _state.value = UiState(isLoading = true)
        viewModelScope.launch {
            try {
                // Simula un pequeño retraso de carga (2 segundos)
                delay(2000)

                val list = repo.getLocations()
                _state.value = UiState(isLoading = false, data = list, hasError = false)
            } catch (_: Exception) {
                _state.value = UiState(isLoading = false, data = null, hasError = true)
            }
        }
    }

    companion object {
        fun provideFactory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val db = DbProvider.get(context)
                    val api = RetrofitInstance.api
                    val repo = LocationRepositoryRoom(db.locationDao(), api)
                    return LocationsViewModel(repo) as T
                }
            }
    }
}
