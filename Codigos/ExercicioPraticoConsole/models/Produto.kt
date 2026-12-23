package models

data class Produto(
    val id: Int,
    val nome: String,
    val categoria: Categoria,
    val preco: Double,
    var estoque: Int
)
