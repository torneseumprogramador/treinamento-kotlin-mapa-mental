fun main() {
    println("---- tratamento de erros ----")


    val texto = "123xxx"
    // val texto = "123"
    try {
        // throw MinhaException("Erro de teste") // lança a exceção
        val numero = texto.toInt()
        println("Número: $numero")
    } catch (e: NumberFormatException) {
        println("Número inválido - exceção: ${e::class.simpleName}")
    } catch (e: MinhaException) {
        println("MinhaException - exceção: ${e::class.simpleName}")
    } catch (e: Exception) {
        println("Número inválido - exceção genérica: ${e::class.simpleName}")
    } finally {
        println("tentativa encerrada") // roda sempre, com ou sem erro
    }

    val numero2: Int? = try {
        texto.toInt()
    } catch (e: NumberFormatException) {
        null
    }
    println("Número 2: $numero2")

    println("---- verificação de erros ----")
    cadastrar("Produto 1", 10.0)
    baixarEstoque(10, 5)
    // impossivel()


    println("---- captura de erros ----")
    val n: Int = runCatching { texto.toInt() }.getOrElse { 0 } // captura o erro e retorna o valor padrão
    println("Número padrao: $n")


    println("---- captura de erros com StackTrace ----")
    try {
        texto.toInt()
    } catch (e: NumberFormatException) {
        println("StackTrace: ${e.stackTraceToString()}")
    }
}

fun cadastrar(nome: String, preco: Double) {
    require(nome.isNotBlank()) { "nome vazio" }   // senão IllegalArgumentException
    require(preco > 0) { "preço inválido" }
}

fun baixarEstoque(estoque: Int, qtd: Int) {
    check(qtd <= estoque) { "sem estoque" }       // senão IllegalStateException
}

fun impossivel(): Nothing = error("não deveria chegar aqui")

class MinhaException(message: String) : Exception(message)