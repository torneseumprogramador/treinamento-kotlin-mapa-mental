fun main() {
    println("--------------[ mutable e imutable ]--------------")
    val imutavel = listOf(1, 2, 3)           // List (read-only)
    // imutavel.add(4) // Erro de compilação
    println("imutavel: $imutavel")

    val mutavel = mutableListOf(1, 2, 3)     // MutableList
    mutavel.add(4)
    println("mutavel: $mutavel")


    println("--------------[ LIST ]--------------")
    val frutas = listOf("maçã", "banana", "uva")
    println("primeira fruta: ${frutas[0]}")
    println("primeira fruta: ${frutas.first()}")
    println("última fruta: ${frutas.last()}")
    println("tamanho da lista de frutas: ${frutas.size}")

    

    println("--------------[ SET ]--------------")
    val ids = setOf(1, 2, 2, 3) // {1, 2, 3}, mesmo repetindo, o set remove os duplicados
    println("ids: $ids")
    println("tamanho do set de ids: ${ids.size}")
    println("primeiro id: ${ids.first()}")
    println("último id: ${ids.last()}")
    println("ids contém o número 2: ${ids.contains(2)}")
    println("ids contém o número 4: ${ids.contains(4)}")
    println("ids contém o número 1: ${ids.contains(1)}")
    println("ids contém o número 3: ${ids.contains(3)}")
    println("ids contém o número 5: ${ids.contains(5)}")

    println("--------------[ MAP ]--------------")
    val map = mapOf(
        "nome" to "João",
        "idade" to 20,
        "cidade" to "São Paulo"
    )
    println("map: $map")
    println("tamanho do map: ${map.size}")
    println("nome: ${map["nome"]}")
    println("idade: ${map["idade"]}")
    println("cidade: ${map["cidade"]}")
    println("map contém a chave 'nome': ${map.containsKey("nome")}")
    println("map contém a chave 'email': ${map.containsKey("email")}")
    println("map contém a chave 'idade': ${map.containsKey("idade")}")
    println("map contém a chave 'cidade': ${map.containsKey("cidade")}")
    // map["endereço"] = "Rua das Flores, 123" // da erro de compilação, pois o map é imutável
    // println("map com chave adicionada: $map")

    // adicionando uma chave e valor ao map
    val map2 = map.toMutableMap()
    println("map2: $map2")
    map2["email"] = "joao@gmail.com"
    println("map2 com chave adicionada: $map2")

    println("--------------[ for keys ]--------------")
    for (key in map2.keys) {
        println("chave: $key")
    }
    println("--------------[ for values ]--------------")
    for (value in map2.values) {
        println("valor: $value")
    }
    println("--------------[ for chave e valor ]--------------")
    for ((key, value) in map2) {
        println("chave: $key, valor: $value")
    }

    println("--------------[ funcões para programacao funcional ]--------------")

    val nums = listOf(1, 2, 3, 4, 5, 6)

    println("nums.filter { it % 2 == 0 }: ${nums.filter { it % 2 == 0 }}")     // [2, 4, 6]
    println("nums.map { it * 10 }: ${nums.map { it * 10 }}")                   // [10, 20, 30, 40, 50, 60]
    println("nums.find { it > 3 }: ${nums.find { it > 3 }}")                   // 4 o primeiro elemento maior
    println("nums.any { it > 5 }: ${nums.any { it > 5 }}")                     // true
    println("nums.all { it > 0 }: ${nums.all { it > 0 }}")                     // true
    println("nums.count { it % 2 == 0 }: ${nums.count { it % 2 == 0 }}")       // 3 quantidade de elementos pares
    println("nums.sum(): ${nums.sum()}")                                       // 21
    println("nums.sortedDescending(): ${nums.sortedDescending()}")             // [6, 5, 4, 3, 2, 1]
    println("nums.groupBy { it % 2 }: ${nums.groupBy { it % 2 }}")             // 0 -> pares, 1 -> ímpares
    println("nums.take(3): ${nums.take(3)}")                                   // [1, 2, 3] os primeiros 3 elementos
    println("nums.drop(3): ${nums.drop(3)}")  
    
    
    println("--------------[ flatMap ]--------------")  
    val palavras = listOf("oi", "kotlin")
    palavras.flatMap { it.toList() }  // [o, i, k, o, t, l, i, n] // retorna uma lista de caracteres
    println("palavras.flatMap { it.toList() }: ${palavras.flatMap { it.toList() }}")

    println("--------------[ associateWith ]--------------")  
    val mapa = listOf("a", "bb", "ccxc").associateWith { it.length } // Map: cada item vira a chave e o lambda vira o valor → {a=1, bb=2, ccc=3} 
    println("mapa: $mapa")




    println("--------------[ Sequences (lazy) ]--------------")  

    // prepara a sequência para ser processada onde irá ser executado no momento da execução do toList()
    val sequencia = nums.asSequence()
        .filter {
            println("selecionando $it -> ${if (it % 2 == 0) "fica" else "sai"}")
            it % 2 == 0
        }
        .map {
            println("executando $it * $it = ${it * it}")
            it * it
        }

    println("sequência preparada, nada foi executado ainda")

    //vamos executar o código acima
    val resultado = sequencia.toList() // o codigo acima foi executado aqui
    println("sequencia: $resultado")

}