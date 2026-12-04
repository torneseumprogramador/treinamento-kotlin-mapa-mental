interface Autenticavel {
    fun login(senha: String): Boolean
}

class Admin(val nome: String) : Autenticavel {
    override fun login(senha: String) = senha == "123" // é obrigatório
    fun login2(senha: String) = senha == "123" // não é obrigatório
}


interface Logger {
    fun log(msg: String) {
        println(msg)
    }
}

class ConsoleLogger : Logger {
    override fun log(msg: String) {
        println("Console: $msg")
    }
}

interface Nomeado {
    val nome: String  // precisa ser implementada (sem campo por padrão)
}

class Usuario(override val nome: String) : Nomeado // class não tem toString por padrão, mostra o nome da classe mais endereço de memória, exemplo: Usuario@1234567890
data class Usuario2(override val nome: String) : Nomeado // data class tem toString por padrão, mostra o nome da classe mais as propriedades, exemplo: Usuario2(nome=João)


interface Voador {
    fun voar()
}

interface Nadador {
    fun nadar()
}

class Pato : Voador, Nadador {
    override fun voar() = println("Voando")
    override fun nadar() = println("Nadando")
}


interface A {
    fun ok() = println("A")
}
interface B {
    fun ok() = println("B")
}

class C : A, B {
    override fun ok() {
        //super<B>.ok()
        println("C")
    }
}

fun main() {
    // val logger = Logger() //não é possível instanciar uma interface
    // val logger = ConsoleLogger() // é possível instanciar uma interface
    // logger.log("Hello, World!")

    // val usuario = Usuario("João")
    // val usuario2 = Usuario2("João")
    // println(usuario)
    // println(usuario2)

    // val pato = Pato()
    // pato.voar()
    // pato.nadar()

    // val c = C()
    // c.ok()
}