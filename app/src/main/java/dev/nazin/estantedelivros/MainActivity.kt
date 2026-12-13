package dev.nazin.estantedelivros

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import dev.nazin.estantedelivros.ui.screen.EstanteScreen
import dev.nazin.estantedelivros.ui.theme.EstanteDeLivrosTheme
import dev.nazin.estantedelivros.ui.viewmodel.EstanteScreenViewModel

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<EstanteScreenViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EstanteDeLivrosTheme {
                EstanteScreen(
                    viewModel = viewModel,
                    onAdicionarClick = {
                        startActivity(Intent(this, LivroFormActivity::class.java))
                    },
                )
            }
        }
    }
}
