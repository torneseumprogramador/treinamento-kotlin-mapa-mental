---
tags:
  - kotlin
  - oop
---

# Interfaces

← Voltar para [[00 - Kotlin MOC]] | Relacionado: [[Herança]] · [[Classes e Objetos]]

## Declaração

```kotlin
interface Autenticavel {
    fun login(senha: String): Boolean
}
```

## Implementação

```kotlin
class Admin(val nome: String) : Autenticavel {
    override fun login(senha: String) = senha == "123"
}
```

## Métodos com corpo padrão

```kotlin
interface Logger {
    fun log(msg: String) {
        println(msg)
    }
}
```

A função abaixo recebe a **interface** como tipo. Dentro dela, `log` é a função padrão — a menos que a classe tenha feito `override`.

```kotlin
class LoggerSimples : Logger          // fica com o log padrão

class ConsoleLogger : Logger {
    override fun log(msg: String) = println("Console: $msg")
}

fun registrar(logger: Logger, msg: String) {
    logger.log(msg)
}

fun main() {
    registrar(LoggerSimples(), "pedido criado")   // pedido criado
    registrar(ConsoleLogger(), "pedido pago")     // Console: pedido pago
}
```

## Propriedades em interface

```kotlin
interface Nomeado {
    val nome: String  // precisa ser implementada (sem campo por padrão)
}
```

## Múltiplas interfaces

```kotlin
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
```

## Conflito de métodos padrão

Se duas interfaces têm o mesmo método, a classe deve resolver:

```kotlin
interface A {
    fun ok() = println("A")
}
interface B {
    fun ok() = println("B")
}

class C : A, B {
    override fun ok() {
        super<A>.ok()
    }
}
```

## Interface vs abstract class

- Precisa de estado/construtor compartilhado? → `abstract class`
- Só contrato / comportamento? → `interface`
- Várias capacidades? → várias `interface`s

## Exercícios

Enunciados em `Codigos/orientacao_objetos/interface/exercicios/`:

1. Acesso ao sistema — contrato + `override`
2. Registro de eventos — método com corpo padrão
3. Animais do parque — propriedade na interface + várias interfaces
4. Aviso urgente — conflito de método padrão e interface vs `abstract class`

## Relacionados

- [[Herança]]
- [[Data Classes]]
 