package dev.nazin.estantedelivros.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.nazin.estantedelivros.ui.screen.EstanteScreenUiState
import dev.nazin.estantedelivros.ui.screen.livrosExemplo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class EstanteScreenViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(EstanteScreenUiState(livros = livrosExemplo))
    val uiState: StateFlow<EstanteScreenUiState> = _uiState.asStateFlow()
}
