package dev.nazin.estantedelivros.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.nazin.estantedelivros.dao.LivroDao
import dev.nazin.estantedelivros.model.Livro
import dev.nazin.estantedelivros.ui.screen.EstanteScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EstanteScreenViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(EstanteScreenUiState())
    val uiState: StateFlow<EstanteScreenUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            LivroDao.livros.collect { lista ->
                val livrosLidos = lista.filter { it.lido }
                _uiState.update {
                    it.copy(
                        livros = lista,
                        livrosVisiveis = filtrar(lista, it.busca),
                        lidos = livrosLidos.size,
                        total = lista.size,
                        paginasLidas = livrosLidos.sumOf { livro -> livro.paginas },
                    )
                }
            }
        }
    }

    fun excluir(livro: Livro) {
        LivroDao.excluir(livro)
    }

    fun marcarLido(livro: Livro) {
        LivroDao.marcarLido(livro)
    }

    private fun filtrar(
        lista: List<Livro>,
        busca: String,
    ): List<Livro> {
        if (busca.isBlank()) return lista
        return lista.filter {
            it.titulo.contains(busca, ignoreCase = true) ||
                it.autor.contains(busca, ignoreCase = true)
        }
    }

    fun onBuscaChange(texto: String) {
        _uiState.update {
            it.copy(
                busca = texto,
                livrosVisiveis = filtrar(it.livros, texto),
            )
        }
    }
}
