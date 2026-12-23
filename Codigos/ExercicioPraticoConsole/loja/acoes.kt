package loja

import data.Produtos
import models.Categoria
import tela.AMARELO
import tela.VERDE
import tela.VERMELHO
import tela.colorir
import tela.imprimirOpcao
import tela.imprimirPrompt
import tela.imprimirTitulo
import tela.limparTela
import tela.menu
import tela.mostrarEPausar

fun cadastrar() {
    imprimirTitulo("Cadastrar produto")
    println()
    try {
        imprimirPrompt("Nome: ")
        val nome = readlnOrNull()?.trim().orEmpty()
        require(nome.isNotBlank()) { "nome vazio" }

        println(colorir("Categoria:", AMARELO, negrito = true))
        imprimirOpcao(1, "ALIMENTO")
        imprimirOpcao(2, "LIMPEZA")
        imprimirOpcao(3, "OUTROS")
        imprimirPrompt("Escolha: ")
        val categoria = when (readlnOrNull()?.trim()) {
            "1" -> Categoria.ALIMENTO
            "2" -> Categoria.LIMPEZA
            "3" -> Categoria.OUTROS
            else -> throw IllegalArgumentException("categoria inválida")
        }

        imprimirPrompt("Preço: ")
        val textoPreco = readlnOrNull()?.trim().orEmpty()
        val preco = try {
            textoPreco.toDouble()
        } catch (e: NumberFormatException) {
            throw IllegalArgumentException("'$textoPreco' não é um número")
        }
        require(preco > 0) { "preço inválido" }

        imprimirPrompt("Estoque: ")
        val textoEstoque = readlnOrNull()?.trim().orEmpty()
        val estoque = try {
            textoEstoque.toInt()
        } catch (e: NumberFormatException) {
            throw IllegalArgumentException("'$textoEstoque' não é um inteiro")
        }
        require(estoque >= 0) { "estoque inválido" }

        val produto = Produtos.adicionar(nome, categoria, preco, estoque)
        println()
        println(colorir("Produto cadastrado: #${produto.id} ${produto.nome}", VERDE, negrito = true))
        voltarAoMenu()
    } catch (e: IllegalArgumentException) {
        mostrarEPausar(colorir("Erro: ${e.message}", VERMELHO, negrito = true), 2000)
        perguntarDepoisDoErro()
    }
}

fun perguntarDepoisDoErro() {
    println()
    imprimirOpcao(1, "Refazer cadastro")
    imprimirOpcao(0, "Voltar ao menu", VERMELHO)
    imprimirPrompt("Escolha: ")
    when (readlnOrNull()?.trim()) {
        "1" -> {
            limparTela()
            cadastrar()
        }
        "0" -> {
            limparTela()
            menu()
        }
        else -> {
            println(colorir("Opção inválida", VERMELHO, negrito = true))
            perguntarDepoisDoErro()
        }
    }
}
fun listar() {
    imprimirTitulo("Listar produtos")
    println()
    val produtos = Produtos.todos()
    if (produtos.isEmpty()) {
        println(colorir("Nenhum produto cadastrado.", AMARELO, negrito = true))
    } else {
        imprimirTabela(produtos)
    }
    voltarAoMenu()
}

fun imprimirTabela(produtos: List<models.Produto>) {
    val larguraId = maxOf(2, produtos.maxOf { it.id.toString().length })
    val larguraNome = maxOf(4, produtos.maxOf { it.nome.length })
    val larguraCategoria = maxOf(9, produtos.maxOf { it.categoria.name.length })
    val larguraPreco = maxOf(5, produtos.maxOf { "%.2f".format(it.preco).length })
    val larguraEstoque = maxOf(7, produtos.maxOf { it.estoque.toString().length })
    val larguras = listOf(larguraId, larguraNome, larguraCategoria, larguraPreco, larguraEstoque)

    println(colorir(borda("╔", "╤", "╗", larguras), tela.CIANO))
    println(linhaColorida(listOf("id", "nome", "categoria", "preço", "estoque"), larguras, AMARELO))
    println(colorir(borda("╠", "╪", "╣", larguras), tela.CIANO))
    for (produto in produtos) {
        val corEstoque = if (produto.estoque == 0) VERMELHO else VERDE
        println(
            colorir("║", tela.CIANO) +
                celula(produto.id.toString(), larguraId, AMARELO, direita = true) +
                colorir("│", tela.CIANO) +
                celula(produto.nome, larguraNome, VERDE) +
                colorir("│", tela.CIANO) +
                celula(produto.categoria.name, larguraCategoria, tela.CIANO) +
                colorir("│", tela.CIANO) +
                celula("%.2f".format(produto.preco), larguraPreco, VERDE, direita = true) +
                colorir("│", tela.CIANO) +
                celula(produto.estoque.toString(), larguraEstoque, corEstoque, direita = true) +
                colorir("║", tela.CIANO)
        )
    }
    println(colorir(borda("╚", "╧", "╝", larguras), tela.CIANO))
}

fun linhaColorida(valores: List<String>, larguras: List<Int>, cor: String): String {
    val celulas = valores.mapIndexed { indice, valor ->
        celula(valor, larguras[indice], cor, direita = false)
    }
    return colorir("║", tela.CIANO) + celulas.joinToString(colorir("│", tela.CIANO)) + colorir("║", tela.CIANO)
}

fun celula(texto: String, largura: Int, cor: String, direita: Boolean = false): String {
    val preenchido = if (direita) texto.padStart(largura) else texto.padEnd(largura)
    return " ${colorir(preenchido, cor, negrito = true)} "
}

fun borda(esquerda: String, meio: String, direita: String, larguras: List<Int>): String {
    return esquerda + larguras.joinToString(meio) { "═".repeat(it + 2) } + direita
}

fun voltarAoMenu() {
    println()
    imprimirPrompt("Enter para voltar ao menu: ")
    readlnOrNull()
    limparTela()
    menu()
}
fun buscar() { }
fun vender() { }
fun relatorio() { }
