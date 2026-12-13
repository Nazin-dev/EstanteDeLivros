package dev.nazin.estantedelivros.model

data class Livro(
    val id: Int,
    val titulo: String,
    val autor: String,
    val paginas: Int,
    val lido: Boolean = false,
)
