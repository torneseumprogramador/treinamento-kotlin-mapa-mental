// sealed class — hierarquia fechada + when exaustivo

sealed class Resultado
data class Sucesso(val dado: String) : Resultado()
data class Erro(val motivo: String) : Resultado()

// sem `else`: o compilador sabe que só existem Sucesso e Erro
fun tratar(r: Resultado) = when (r) {
    is Sucesso -> "OK: ${r.dado}"     // smart cast: r já é Sucesso
    is Erro -> "Falhou: ${r.motivo}"  // smart cast: r já é Erro
}

// Exemplo prático: estados de uma tela
sealed class TelaEstado
object Carregando : TelaEstado()
data class Pronto(val itens: List<String>) : TelaEstado()
data class Falhou(val mensagem: String) : TelaEstado()

fun mostrar(e: TelaEstado) = when (e) {
    Carregando -> "Carregando..."
    is Pronto -> "Itens: ${e.itens}"
    is Falhou -> "Erro: ${e.mensagem}"
}

fun main() {
    println(tratar(Sucesso("dados salvos")))
    println(tratar(Erro("sem conexão")))

    println("---")
    println(mostrar(Carregando))
    println(mostrar(Pronto(listOf("Café", "Pão"))))
    println(mostrar(Falhou("timeout")))

    // val r = Resultado()  // erro: sealed class não pode ser instanciada direto
}
