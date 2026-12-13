package dev.nazin.estantedelivros.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme
import dev.nazin.estantedelivros.ui.viewmodel.LivroFormScreenViewModel

data class LivroFormScreenUiState(
    val titulo: String = "",
    val autor: String = "",
    val paginas: String = "",
    val erroTitulo: String? = null,
    val erroAutor: String? = null,
    val erroPaginas: String? = null,
    val salvo: Boolean = false,
)

@Composable
fun LivroFormScreen(
    viewModel: LivroFormScreenViewModel,
    modifier: Modifier = Modifier,
    onVoltarClick: () -> Unit = {},
    onSalvo: () -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.salvo) {
        if (uiState.salvo) onSalvo()
    }

    LivroFormScreen(
        titulo = uiState.titulo,
        autor = uiState.autor,
        paginas = uiState.paginas,
        erroTitulo = uiState.erroTitulo,
        erroAutor = uiState.erroAutor,
        erroPaginas = uiState.erroPaginas,
        onTituloChange = { titulo -> viewModel.onTituloChange(titulo) },
        onAutorChange = { autor -> viewModel.onAutorChange(autor) },
        onPaginasChange = { paginas -> viewModel.onPaginasChange(paginas) },
        onSalvarClick = { viewModel.onSalvarClick() },
        onVoltarClick = onVoltarClick,
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LivroFormScreen(
    titulo: String,
    autor: String,
    paginas: String,
    erroTitulo: String?,
    erroAutor: String?,
    erroPaginas: String?,
    modifier: Modifier = Modifier,
    onTituloChange: (String) -> Unit = {},
    onAutorChange: (String) -> Unit = {},
    onPaginasChange: (String) -> Unit = {},
    onVoltarClick: () -> Unit = {},
    onSalvarClick: () -> Unit = {},
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novo livro") },
                navigationIcon = {
                    IconButton(onClick = onVoltarClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                        )
                    }
                },
            )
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
            OutlinedTextField(
                value = titulo,
                onValueChange = onTituloChange,
                label = { Text("Titulo") },
                isError = erroTitulo != null,
                supportingText = { if (erroTitulo != null) Text(erroTitulo) },
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = autor,
                onValueChange = onAutorChange,
                label = { Text("Autor") },
                isError = erroAutor != null,
                supportingText = { if (erroAutor != null) Text(erroAutor) },
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = paginas,
                onValueChange = onPaginasChange,
                label = { Text("Páginas") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = erroPaginas != null,
                supportingText = { if (erroPaginas != null) Text(erroPaginas) },
                modifier = Modifier.fillMaxWidth(),
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onSalvarClick,
            ) {
                Text(text = "Salvar")
            }
        }
    }
}

@Preview
@Composable
private fun LivroFormScreenPreview() {
    EstanteDeLivrosTheme {
        LivroFormScreen("teste", "autor teste", "45", null, null, null)
    }
}
