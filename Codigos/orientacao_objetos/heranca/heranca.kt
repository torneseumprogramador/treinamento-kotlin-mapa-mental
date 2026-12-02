open class Animal(val nome: String = "Animal") {
    open fun falar() = println("...${nome}")
    fun dormir() = println("ZZZzzz... ${nome}")
}

// Aceita null; nesse caso a classe base usa o próprio padrão ("Animal")
class Cachorro(nome: String? = null) : Animal(nome ?: "Animal") {
    override fun falar() {
        println("Au au ${nome}")
        super.falar()
    }
    //override fun dormir() = println("ZZZzzz... ${nome} está dormindo") // não pode ser sobrescrito pois é final na classe Animal
}

abstract class Forma {
    abstract fun area(): Double

    fun descrever() = "Área = ${area()}"
}

class Circulo(val r: Double) : Forma() {
    override fun area() = Math.PI * r * r
}

sealed class Resultado
data class Sucesso(val dado: String) : Resultado()
data class Erro(val motivo: String) : Resultado()

fun main() {
    // val animal = Animal("Rex")
    // animal.falar()
    // animal.dormir()

    // val cachorro = Cachorro()          // null → assume "Animal"
    // cachorro.falar()
    // cachorro.dormir()

    val rex = Cachorro("Max")          // nome informado
    rex.falar()
    rex.dormir()

    // val circulo = Circulo(10.0)
    // println(circulo.descrever())


    // fun tratar(r: Resultado) = when (r) {
    //     is Sucesso ->"Sucesso: ${r.dado}"
    //     is Erro -> "Erro: ${r.motivo}"
    //     // else desnecessário se todos os casos estão cobertos
    // }

    // val r = Sucesso("Dado de sucesso")
    // println(tratar(r))

    // val e = Erro("Erro de exemplo")
    // println(tratar(e))
}
