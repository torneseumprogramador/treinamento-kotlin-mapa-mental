# Exercício 1 — Saque e hierarquia

**Arquivo sugerido:** `01-hierarquia-throw.kt`  
**Tema:** [[Tratamento de Erros]] — `throw`, `IllegalArgumentException`, `IllegalStateException`, `Exception`

## Cenário

Um caixa aceita saque. Valor negativo é argumento inválido. Valor maior que o saldo é estado inválido: a conta não tem fundos para aquela operação.

## O que fazer

1. Crie a função. Os dois `throw` interrompem a função na hora. O `return` só roda se nenhuma regra quebrar.

```kotlin
fun sacar(valor: Double, saldo: Double): Double {
    if (valor < 0) throw IllegalArgumentException("valor negativo")
    if (valor > saldo) throw IllegalStateException("saldo insuficiente")
    return saldo - valor
}
```

2. No `main`, chame `sacar(50.0, 100.0)` e imprima o saldo que sobrou.

3. Chame `sacar(-10.0, 100.0)` dentro de um `try`. Capture `IllegalArgumentException` e imprima o nome da classe e a mensagem:

```kotlin
println("${e::class.simpleName}: ${e.message}")
```

4. Chame `sacar(200.0, 100.0)` em outro `try`. Capture `IllegalStateException` e imprima do mesmo jeito.

5. **Teste de erro (comentado):** escreva um `try` com `catch (e: Exception)` antes de `catch (e: IllegalArgumentException)`. Deixe comentado e explique por que o segundo `catch` não compila.

6. Num comentário, nomeie o pai dessas duas classes (`Exception`) e o tipo que fica acima de `Exception` e de `Error` (`Throwable`).

### Saída esperada (exemplo)

```
Saldo: 50.0
IllegalArgumentException: valor negativo
IllegalStateException: saldo insuficiente
```

## Conceitos cobrados

- `throw` cria a exceção e corta o resto da função
- `IllegalArgumentException` para argumento inválido
- `IllegalStateException` para estado inválido
- `Exception` é a classe pai das duas
- o `catch` do pai na frente deixa o `catch` do filho inalcançável

## Como rodar

```bash
cd Codigos/tratamento-de-erros
sh exec.sh exercicios/01-hierarquia-throw.kt
```
