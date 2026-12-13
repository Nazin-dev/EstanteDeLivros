package dev.nazin.estantedelivros.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.nazin.estantedelivros.ui.screen.LivroFormScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LivroFormScreenViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LivroFormScreenUiState())

    val uiState: StateFlow<LivroFormScreenUiState> = _uiState.asStateFlow()

    fun onTituloChange(titulo: String) {
        _uiState.update {
            it.copy(titulo = titulo)
        }
    }

    fun onAutorChange(autor: String) {
        _uiState.update {
            it.copy(autor = autor)
        }
    }

    fun onPaginasChange(paginas: String) {
        _uiState.update {
            it.copy(paginas = paginas)
        }
    }
}
