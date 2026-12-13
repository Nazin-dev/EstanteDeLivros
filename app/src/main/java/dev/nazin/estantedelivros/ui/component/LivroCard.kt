package dev.nazin.estantedelivros.ui.component

import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.nazin.estantedelivros.model.Livro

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
                    style =
                        TextStyle(
                            color = Color.Black,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                )
                Text(
                    text = livro.autor,
                    style =
                        TextStyle(
                            color = Color.Gray,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                        ),
                )
                Text(
                    text = livro.paginas.toString() + " paginas",
                    style =
                        TextStyle(
                            color = Color.Gray,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                        ),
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
    LivroCard(livro = Livro(1, "Dom Casmurro", "Machado de Assis", 256))
}
