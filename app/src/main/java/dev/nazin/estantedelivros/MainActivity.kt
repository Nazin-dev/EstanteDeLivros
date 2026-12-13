package dev.nazin.estantedelivros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fitInside
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import dev.nazin.estantedelivros.model.Livro
import dev.nazin.estantedelivros.ui.component.LivroCard
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EstanteDeLivrosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LivroCard(
                        modifier = Modifier.padding(innerPadding),
                        livro = Livro(1, "Dom Casmurro", "Machado de Assis", 256)
                    )
                }
            }
        }
    }
}
