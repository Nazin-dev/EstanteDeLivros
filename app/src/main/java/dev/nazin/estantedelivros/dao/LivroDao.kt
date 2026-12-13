package dev.nazin.estantedelivros.dao

import dev.nazin.estantedelivros.model.Livro
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LivroDao {
    companion object {
        private val _livros =
            MutableStateFlow(
                listOf(
                    Livro(1, "Dom Casmurro", "Machado de Assis", 256, lido = true),
                    Livro(2, "1984", "George Orwell", 384, lido = true),
                    Livro(3, "O Hobbit", "J. R. R. Tolkien", 310),
                    Livro(4, "Capitães da Areia", "Jorge Amado", 280),
                    Livro(5, "A Hora da Estrela", "Clarice Lispector", 88),
                ),
            )
        val livros: StateFlow<List<Livro>> = _livros.asStateFlow()

        fun excluir(livro: Livro) {
            _livros.update { lista -> lista.filter { it.id != livro.id } }
        }

        fun marcarLido(livro: Livro) {
            _livros.update { lista ->
                lista.map { if (it.id == livro.id) it.copy(lido = !it.lido) else it }
            }
        }

        fun adicionar(
            titulo: String,
            autor: String,
            paginas: Int,
        ) {
            _livros.update { lista ->
                val novoId = (lista.maxOfOrNull { it.id } ?: 0) + 1
                lista + Livro(novoId, titulo, autor, paginas)
            }
        }
    }
}
