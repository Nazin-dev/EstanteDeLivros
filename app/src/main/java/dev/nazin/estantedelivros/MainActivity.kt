package dev.nazin.estantedelivros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dev.nazin.estantedelivros.ui.screen.EstanteScreen
import dev.nazin.estantedelivros.ui.screen.livrosExemplo
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EstanteDeLivrosTheme {
                EstanteScreen(livrosExemplo)
            }
        }
    }
}
