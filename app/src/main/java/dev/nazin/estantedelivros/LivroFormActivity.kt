package dev.nazin.estantedelivros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dev.nazin.estantedelivros.ui.screen.LivroFormScreen
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme

class LivroFormActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EstanteDeLivrosTheme {
                LivroFormScreen(onVoltarClick = { finish() })
            }
        }
    }
}
