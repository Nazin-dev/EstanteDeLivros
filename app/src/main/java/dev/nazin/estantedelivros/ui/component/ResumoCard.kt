package dev.nazin.estantedelivros.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme

@Composable
fun ResumoCard(
    lidos: Int,
    total: Int,
    paginasLidas: Int,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors =
            CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
            ),
    ) {
        Text(
            text = "$lidos de $total livros lidos · $paginasLidas páginas",
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview
@Composable
private fun ResumoCardPreview() {
    EstanteDeLivrosTheme {
        ResumoCard(lidos = 2, total = 5, paginasLidas = 640)
    }
}
