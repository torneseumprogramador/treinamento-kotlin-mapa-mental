# Exercício 2 — Leitura com catch específico

**Arquivo sugerido:** `02-try-catch-finally.kt`  
**Tema:** [[Tratamento de Erros]] — `try`, `catch`, `finally`, ordem do mais específico

## Cenário

O caixa lê um texto e tenta converter em número. `"123xxx"` não é número. Um texto vazio é outra falha, tratada pelo `catch` genérico. O aviso de fim aparece nas duas situações.

## O que fazer

1. Crie a função. O `catch` de `NumberFormatException` vem **antes** do `catch` de `Exception`.

```kotlin
fun ler(texto: String) {
    try {
        if (texto.isEmpty()) throw IllegalStateException("texto vazio")
        val numero = texto.toInt()
        println("Número: $numero")
    } catch (e: NumberFormatException) {
        println("Específica: ${e::class.simpleName}")
    } catch (e: Exception) {
        println("Genérica: ${e::class.simpleName}")
    } finally {
        println("tentativa encerrada")
    }
}
```

2. Chame `ler("123")`, `ler("123xxx")` e `ler("")`, nessa ordem.

3. **Teste de erro (comentado):** inverta os dois `catch`, com `Exception` primeiro. Explique no comentário por que o de `NumberFormatException` fica inalcançável.

4. Guarde uma conversão que pode falhar numa `val`. Use o `try` como expressão:

```kotlin
val numero2: Int? = try {
    "123xxx".toInt()
} catch (e: NumberFormatException) {
    null
}
```

   Imprima `numero2`.

### Saída esperada (exemplo)

```
Número: 123
tentativa encerrada
Específica: NumberFormatException
tentativa encerrada
Genérica: IllegalStateException
tentativa encerrada
Número 2: null
```

## Conceitos cobrados

- `try` / `catch` / `finally`
- `finally` roda com sucesso e com erro
- `catch` específico antes do genérico
- `e::class.simpleName` mostra a classe que caiu
- `try` como expressão devolve o número ou `null`

## Como rodar

```bash
cd Codigos/tratamento-de-erros
sh exec.sh exercicios/02-try-catch-finally.kt
```
