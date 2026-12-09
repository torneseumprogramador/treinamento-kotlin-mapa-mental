fun main() {
    var nome: String = "Ana"
    //nome = null  // erro

    var apelido: String? = "A"
    // apelido = null  // ok

    val tamanho = apelido?.length ?: 0 // Int — 0 se apelido for null
    // val tamanho = apelido?.length // retona o valor null se apelido for null
    // val tamanho = apelido!!.length // estora erro se apelido for null


    fun processar(texto: String?) {
        val t = requireNotNull(texto) { "texto obrigatório" } // estora erro se texto for null com a mensagem "texto obrigatório"
        println("requireNotNull: ${t.uppercase()}")
    }

    processar(apelido)

    // let é um método que permite executar um bloco de código se o valor não for null
    apelido?.let {
        println("Apelido: $it")
        println("Tamanho: ${it.length}")
    }

    println(tamanho)

    println(nome)
    println(apelido)
}