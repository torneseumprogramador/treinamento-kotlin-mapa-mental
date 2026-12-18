# Exercício 4 — Caixa de operações

**Arquivo sugerido:** `04-caixa-operacoes.kt`  
**Tema:** [[Tratamento de Erros]] — `throw`, `catch` específico e genérico, `finally`

## Cenário

O caixa recebe três textos seguidos. Cada um deveria ser um valor positivo. Um texto ilegível e um valor negativo não podem derrubar o programa: o caixa registra o erro e segue para o próximo. Toda tentativa, certa ou errada, fecha com uma linha de separação.

## O que fazer

1. Reuse a ideia da exceção própria:

```kotlin
class ValorInvalidoException(message: String) : Exception(message)
```

2. Percorra esta lista com `for`:

```kotlin
val operacoes = listOf("10", "abc", "-5")
```

3. Cada item entra neste bloco. Mantenha a ordem dos `catch`: primeiro a classe própria, depois `NumberFormatException`.

```kotlin
try {
    val valor = operacao.toInt()
    if (valor <= 0) throw ValorInvalidoException("valor precisa ser positivo")
    println("Registrado: $valor")
} catch (e: ValorInvalidoException) {
    println("Regra: ${e.message}")
} catch (e: NumberFormatException) {
    println("Formato: ${e::class.simpleName}")
} finally {
    println("---")
}
```

4. `"10"` converte e passa na regra. `"abc"` quebra no `toInt()` e cai no `catch` de formato. `"-5"` converte, o `if` lança `ValorInvalidoException` e cai no `catch` da regra.

5. Num comentário, diga por que o `finally` imprime `"---"` também na operação que deu certo.

### Saída esperada (exemplo)

```
Registrado: 10
---
Formato: NumberFormatException
---
Regra: valor precisa ser positivo
---
```

## Conceitos cobrados

- `throw` de uma exceção própria quando a regra de negócio quebra
- `toInt()` lança `NumberFormatException` sem você chamar `throw`
- `catch` específico trata cada caso e o `for` continua
- `finally` roda no sucesso e nos dois erros

## Como rodar

```bash
cd Codigos/tratamento-de-erros
sh exec.sh exercicios/04-caixa-operacoes.kt
```
