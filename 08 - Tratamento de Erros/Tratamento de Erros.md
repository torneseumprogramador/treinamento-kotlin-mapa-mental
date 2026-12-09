---
tags:
  - kotlin
  - erros
---

# Tratamento de Erros

← Voltar para [[00 - Kotlin MOC]] | Relacionado: [[Null Safety]] · [[Funções]] · [[Condicionais]]

## Ideia central

`null` responde "não tenho o valor". Exceção responde "esta operação não pode continuar".

Use exceção quando uma regra foi quebrada: preço negativo, estoque insuficiente, texto que não é número. O programa pode **capturar** o erro, avisar, e seguir.

## `throw`

Interrompe a função na hora. Nada depois do `throw` executa.

```kotlin
fun metade(n: Int): Int {
    if (n < 0) throw IllegalArgumentException("n negativo")
    return n / 2
}
```

| Tipo | Quando usar |
|------|-------------|
| `IllegalArgumentException` | argumento inválido (preço negativo, nome vazio) |
| `IllegalStateException` | o objeto não está em estado válido para a ação (sem estoque) |
| `NumberFormatException` | `"abc".toInt()` — o Kotlin já lança esta |

## `try` / `catch` / `finally`

```kotlin
fun lerInteiro(texto: String): Int {
    try {
        return texto.toInt()
    } catch (e: NumberFormatException) {
        println("Número inválido")
        return 0
    } finally {
        println("tentativa encerrada") // roda sempre, com ou sem erro
    }
}
```

- `try` — código que pode falhar
- `catch` — o que fazer se aquela exceção aparecer. `e.message` é o texto
- `finally` — roda nos dois caminhos (deu certo ou falhou)

Vários `catch`: o **mais específico vem primeiro**. `SemEstoqueException` herda de `IllegalStateException`, então o filho fica acima do pai. Se o pai vier antes, o filho nunca é alcançado.

```kotlin
try {
    vender()
} catch (e: SemEstoqueException) {
    println("Estoque: ${e.message}")
} catch (e: IllegalStateException) {
    println("Estado: ${e.message}")
}
```

`try` também é expressão:

```kotlin
val n: Int? = try {
    texto.toInt()
} catch (e: NumberFormatException) {
    null
}
```

## `require`, `check`, `error`

Atalhos para lançar exceção com a condição invertida ("exija que isto seja verdade"):

```kotlin
fun cadastrar(nome: String, preco: Double) {
    require(nome.isNotBlank()) { "nome vazio" }   // senão IllegalArgumentException
    require(preco > 0) { "preço inválido" }
}

fun baixarEstoque(estoque: Int, qtd: Int) {
    check(qtd <= estoque) { "sem estoque" }       // senão IllegalStateException
}

fun impossivel(): Nothing = error("não deveria chegar aqui")
```

`requireNotNull` é o `require` para valor nulo. Está em [[Null Safety]].

`error` e `throw` devolvem o tipo `Nothing`: a função não retorna.

## Exceção própria

Uma classe que herda de uma exceção existente. O `catch` pode distinguir esse caso dos outros.

```kotlin
class SemEstoqueException(mensagem: String) : IllegalStateException(mensagem)

fun vender(estoque: Int, qtd: Int) {
    if (estoque < qtd) throw SemEstoqueException("quantidade maior que o estoque")
}
```

## `runCatching`

Guarda o sucesso ou a falha num valor, em vez de cair no `catch`:

```kotlin
val n: Int = runCatching { texto.toInt() }.getOrElse { 0 }
```

`onSuccess` e `onFailure` tratam os dois lados. No exercício do console, `try/catch` é o caminho pedido. `runCatching` é a alternativa.

## O que evitar

- `catch (e: Exception)` mudo, sem mensagem: o erro some e o bug fica invisível
- `!!` no lugar de tratamento: isso estoura `NullPointerException`, não explica a regra
- exceção para o fluxo do menu (`1` listar, `0` sair). Isso é `when`

## Mapa mental

```
Tratamento de Erros
├── throw
├── try / catch / finally
├── require → argumento inválido
├── check   → estado inválido
├── exceção própria
└── runCatching
```

## Exercício

O sistema de console usa este tema junto com os anteriores: [[Loja da esquina]].

## Próximos

- [[Loja da esquina]]
- [[Extension Functions]]
