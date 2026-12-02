---
tags:
  - kotlin
  - oop
---

# Herança

← Voltar para [[00 - Kotlin MOC]] | Relacionado: [[Classes e Objetos]] · [[Interfaces]]

## open (importante!)

Em Kotlin, classes e métodos são **final por padrão**. Para herdar, use `open`:

```kotlin
open class Animal(val nome: String) {
    open fun falar() = println("...")
}

class Cachorro(nome: String) : Animal(nome) {
    override fun falar() = println("Au au")
}
```

## Construtor da superclasse

```kotlin
class Cachorro(nome: String, val raca: String) : Animal(nome)
```

## abstract

```kotlin
abstract class Forma {
    abstract fun area(): Double

    fun descrever() = "Área = ${area()}"
}

class Circulo(val r: Double) : Forma() {
    override fun area() = Math.PI * r * r
}
```

## sealed class

Hierarquia **fechada**: todas as subclasses são conhecidas pelo compilador. Ótima com [[When]]:

```kotlin
sealed class Resultado
data class Sucesso(val dado: String) : Resultado()
data class Erro(val motivo: String) : Resultado()

fun tratar(r: Resultado) = when (r) {
    is Sucesso -> r.dado
    is Erro -> r.motivo
    // else desnecessário se todos os casos estão cobertos
}
```

### Entendendo linha a linha

| Trecho                                               | O que significa                                                                                                      |
| ---------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------- |
| `sealed class Resultado`                             | Tipo "pai" com um conjunto **fixo** de filhos. Não dá para instanciar `Resultado()` direto (é abstrata por natureza) |
| `data class Sucesso(val dado: String) : Resultado()` | Um dos casos possíveis; carrega o dado de sucesso                                                                    |
| `data class Erro(val motivo: String) : Resultado()`  | Outro caso possível; carrega o motivo da falha                                                                       |
| `when (r)`                                           | Decide o que fazer conforme o tipo real de `r`                                                                       |
| `is Sucesso -> r.dado`                               | Se for `Sucesso`, o **smart cast** já trata `r` como `Sucesso` e libera `r.dado`                                     |
| sem `else`                                           | O compilador sabe que só existem `Sucesso` e `Erro`, então o `when` está completo                                    |

### Por que "sealed" (selada)?

As subclasses só podem ser declaradas **no mesmo pacote/módulo** da classe selada. Ninguém de fora cria um terceiro tipo. Por isso o `when` consegue ser **exaustivo**.

```kotlin
// Se alguém adicionar um novo caso:
data class Carregando(val progresso: Int) : Resultado()

// o `when` de tratar() deixa de compilar até você tratar o novo caso
```

Isso é uma vantagem: o compilador avisa **todos os lugares** que precisam ser atualizados.

### Comparação com `open` e `enum`

| | `open class` | `enum class` | `sealed class` |
|--|--------------|--------------|----------------|
| Subclasses | Qualquer um pode criar | Valores fixos, sem dados diferentes por caso | Fixas, **cada uma com seus próprios dados** |
| `when` exaustivo | Não (precisa `else`) | Sim | Sim |
| Uso típico | Herança livre | Lista de opções (`ATIVO`, `INATIVO`) | Estados/resultados com dados |

### Exemplo prático: estados de uma tela

```kotlin
sealed class TelaEstado
object Carregando : TelaEstado()
data class Pronto(val itens: List<String>) : TelaEstado()
data class Falhou(val mensagem: String) : TelaEstado()

fun mostrar(e: TelaEstado) = when (e) {
    Carregando -> "Carregando..."
    is Pronto -> "Itens: ${e.itens}"
    is Falhou -> "Erro: ${e.mensagem}"
}
```

Repare: `Carregando` não carrega dados, então é `object` (não precisa de `is`). Os outros têm dados, então são `data class` (usam `is`).

Código para rodar: `Codigos/orientacao_objetos/heranca/sealed.kt`

## super

```kotlin
override fun falar() {
    super.falar()
    println("Au au")
}
```

## Diferença mental: herança vs interface

| | Classe (`open`/`abstract`) | [[Interfaces]] |
|--|----------------------------|----------------|
| Estado | Pode ter propriedades com estado | Por padrão sem estado (com exceções) |
| Construtor | Sim | Não |
| Múltipla | Uma só superclasse | Várias interfaces |

## Exercícios

Enunciados em `Codigos/orientacao_objetos/heranca/Exercicios/`:

1. Frota de veículos — `open` + `override`  
2. Folha de funcionários — construtor da superclasse + `super`  
3. Formas geométricas — `abstract`  
4. Resultado de pagamento — `sealed` + `when`

## Boas práticas

1. Prefira composição a herança profunda
2. Use `sealed` para modelar estados/resultados
3. Só abra (`open`) o que realmente precisa ser estendido
