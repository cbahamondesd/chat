package app.src.main.java.com.chat.presentation.viewmodel

import androidx.lifecycle.*
import app.src.main.java.com.chat.domain.model.Sala
import app.src.main.java.com.chat.domain.usecase.ObtenerSalasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SalasViewModel @Inject constructor(
    private val obtenerSalasUseCase: ObtenerSalasUseCase
) : ViewModel() {

    private val _salas = MutableLiveData<List<Sala>>()
    val salas: LiveData<List<Sala>> = _salas

    init {
        cargarSalas()
    }

    private fun cargarSalas() {
        viewModelScope.launch {
            _salas.value = obtenerSalasUseCase()
        }
    }
}