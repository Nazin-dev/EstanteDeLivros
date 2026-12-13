package dev.nazin.estantedelivros.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.nazin.estantedelivros.dao.LivroDao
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
            it.copy(
                titulo = titulo,
                erroTitulo = null,
            )
        }
    }

    fun onAutorChange(autor: String) {
        _uiState.update {
            it.copy(
                autor = autor,
                erroAutor = null,
            )
        }
    }

    fun onPaginasChange(paginas: String) {
        _uiState.update {
            it.copy(
                paginas = paginas,
                erroPaginas = null,
            )
        }
    }

    fun onSalvarClick() {
        val estado = _uiState.value
        val paginasNumero = estado.paginas.toIntOrNull()

        val erroTitulo = if (estado.titulo.isBlank()) "Informe o título" else null
        val erroAutor = if (estado.autor.isBlank()) "Informe o autor" else null
        val erroPaginas =
            when {
                paginasNumero == null -> "Informe um número"
                paginasNumero <= 0 -> "Informe um número maior que 0"
                else -> null
            }

        _uiState.update {
            it.copy(
                erroTitulo = erroTitulo,
                erroAutor = erroAutor,
                erroPaginas = erroPaginas,
            )
        }

        if (erroTitulo == null && erroAutor == null && erroPaginas == null && paginasNumero != null) {
            LivroDao.adicionar(
                titulo = estado.titulo.trim(),
                autor = estado.autor.trim(),
                paginas = paginasNumero,
            )
            _uiState.update { it.copy(salvo = true) }
        }
    }
}
