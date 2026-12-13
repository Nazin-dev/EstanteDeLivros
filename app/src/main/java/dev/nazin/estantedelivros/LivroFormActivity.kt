package dev.nazin.estantedelivros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import dev.nazin.estantedelivros.ui.screen.LivroFormScreen
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme
import dev.nazin.estantedelivros.ui.viewmodel.LivroFormScreenViewModel

class LivroFormActivity : ComponentActivity() {
    private val viewModel by viewModels<LivroFormScreenViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EstanteDeLivrosTheme {
                LivroFormScreen(
                    viewModel = viewModel,
                    onVoltarClick = { finish() },
                    onSalvo = { finish() },
                )
            }
        }
    }
}
