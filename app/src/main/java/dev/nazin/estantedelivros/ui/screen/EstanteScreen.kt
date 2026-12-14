package dev.nazin.estantedelivros.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.nazin.estantedelivros.model.Livro
import dev.nazin.estantedelivros.ui.component.EstanteVazia
import dev.nazin.estantedelivros.ui.component.LivroCard
import dev.nazin.estantedelivros.ui.component.ResumoCard
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme
import dev.nazin.estantedelivros.ui.viewmodel.EstanteScreenViewModel

data class EstanteScreenUiState(
    val livros: List<Livro> = emptyList(),
    val livrosVisiveis: List<Livro> = emptyList(),
    val busca: String = "",
    val lidos: Int = 0,
    val total: Int = 0,
    val paginasLidas: Int = 0,
)

@Composable
fun EstanteScreen(
    viewModel: EstanteScreenViewModel,
    modifier: Modifier = Modifier,
    onAdicionarClick: () -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    EstanteScreen(
        livros = uiState.livrosVisiveis,
        busca = uiState.busca,
        lidos = uiState.lidos,
        total = uiState.total,
        paginasLidas = uiState.paginasLidas,
        onExcluir = { livro -> viewModel.excluir(livro) },
        onLido = { livro -> viewModel.marcarLido(livro) },
        onBuscaChange = { texto -> viewModel.onBuscaChange(texto) },
        onAdicionarClick = onAdicionarClick,
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstanteScreen(
    livros: List<Livro>,
    lidos: Int,
    total: Int,
    paginasLidas: Int,
    busca: String,
    modifier: Modifier = Modifier,
    onExcluir: (Livro) -> Unit = {},
    onLido: (Livro) -> Unit = {},
    onBuscaChange: (String) -> Unit = {},
    onAdicionarClick: () -> Unit = {},
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Minha Estante") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdicionarClick) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Adicionar livro",
                )
            }
        },
        modifier = modifier.fillMaxSize(),
    ) { innerPadding ->
        Column(
            modifier =
                Modifier
                    .padding(innerPadding)
                    .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ResumoCard(lidos = lidos, total = total, paginasLidas = paginasLidas)
            OutlinedTextField(
                value = busca,
                onValueChange = onBuscaChange,
                label = { Text("Buscar livro") },
                modifier = Modifier.fillMaxWidth(),
            )

            if (livros.isEmpty()) {
                EstanteVazia()
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(livros, key = { it.id }) { livro ->
                        LivroCard(
                            livro = livro,
                            onExcluirClick = { onExcluir(livro) },
                            onLidoChange = { onLido(livro) },
                        )
                    }
                }
            }
        }
    }
}

val livrosExemplo: List<Livro> =
    listOf(
        Livro(1, "Dom Casmurro", "Machado de Assis", 256, lido = true),
        Livro(2, "1984", "George Orwell", 384, lido = true),
        Livro(3, "O Hobbit", "J. R. R. Tolkien", 310),
        Livro(4, "Capitães da Areia", "Jorge Amado", 280),
        Livro(5, "A Hora da Estrela", "Clarice Lispector", 88),
    )

@Preview
@Composable
private fun EstanteScreenPreview() {
    EstanteDeLivrosTheme {
        EstanteScreen(livrosExemplo, 2, 10, 640, "")
    }
}
