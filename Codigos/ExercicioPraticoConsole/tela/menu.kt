package tela

import loja.buscar
import loja.cadastrar
import loja.listar
import loja.relatorio
import loja.vender

fun imprimirTitulo(texto: String) {
    val largura = 26
    val borda = "═".repeat(largura)
    val espaco = largura - texto.length
    val esquerda = espaco / 2
    val direita = espaco - esquerda
    println(colorir("╔$borda╗", CIANO, negrito = true))
    println(colorir("║${" ".repeat(esquerda)}$texto${" ".repeat(direita)}║", CIANO, negrito = true))
    println(colorir("╚$borda╝", CIANO, negrito = true))
}

fun imprimirOpcao(numero: Int, rotulo: String, cor: String = AMARELO) {
    println("${colorir("  $numero)", cor)}  $rotulo")
}

fun imprimirPrompt(texto: String) {
    print(colorir(texto, VERDE, negrito = true))
}

fun menu() {
    limparTela()
    imprimirTitulo("Loja da esquina")
    imprimirOpcao(1, "Cadastrar produto")
    imprimirOpcao(2, "Listar")
    imprimirOpcao(3, "Buscar")
    imprimirOpcao(4, "Vender")
    imprimirOpcao(5, "Relatório")
    imprimirOpcao(0, "Sair", VERMELHO)
    imprimirPrompt(" Digite uma opção: ")

    val opcao = readlnOrNull()?.toInt()
    if (opcao == null) {
        println("Opção inválida")
        return
    }
    when (opcao) {
        1 -> { limparTela(); cadastrar() }
        2 -> { limparTela(); listar() }
        3 -> { limparTela(); buscar() }
        4 -> { limparTela(); vender() }
        5 -> { limparTela(); relatorio() }
    }
}
