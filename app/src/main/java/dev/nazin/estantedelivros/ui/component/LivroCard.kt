package dev.nazin.estantedelivros.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.nazin.estantedelivros.model.Livro
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme

@Composable
fun LivroCard(
    livro: Livro,
    modifier: Modifier = Modifier,
    onLidoChange: (Boolean) -> Unit = {},
    onExcluirClick: () -> Unit = {},
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = livro.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = livro.autor,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = "${livro.paginas} paginas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Checkbox(
                checked = livro.lido,
                onCheckedChange = onLidoChange,
            )
            IconButton(onClick = onExcluirClick) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Excluir Livro",
                )
            }
        }
    }
}

@Preview
@Composable
private fun LivroCardPreview() {
    EstanteDeLivrosTheme {
        LivroCard(livro = Livro(1, "Dom Casmurro", "Machado de Assis", 256))
    }
}
