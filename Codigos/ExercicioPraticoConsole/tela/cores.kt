package tela

const val RESET = "\u001B[0m"
const val NEGRITO = "\u001B[1m"
const val CIANO = "\u001B[36m"
const val AMARELO = "\u001B[33m"
const val VERDE = "\u001B[32m"
const val VERMELHO = "\u001B[31m"

fun colorir(texto: String, cor: String, negrito: Boolean = false): String {
    val estilo = if (negrito) NEGRITO else ""
    return "$estilo$cor$texto$RESET"
}

fun limparTela() {
    print("\u001B[H\u001B[2J")
    System.out.flush()
}

fun mostrarEPausar(texto: String, esperaMs: Long) {
    limparTela()
    println(texto)
    Thread.sleep(esperaMs)
    limparTela()
}
