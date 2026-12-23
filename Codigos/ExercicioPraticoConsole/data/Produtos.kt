package data

import models.Categoria
import models.Produto

object Produtos {
    private val itens = mutableListOf<Produto>()
    private var proximoId = 1

    fun todos(): List<Produto> = itens.toList()

    fun adicionar(nome: String, categoria: Categoria, preco: Double, estoque: Int): Produto {
        val produto = Produto(proximoId, nome, categoria, preco, estoque)
        proximoId++
        itens.add(produto)
        return produto
    }
}
