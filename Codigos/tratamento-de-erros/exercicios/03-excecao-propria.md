# Exercício 3 — Senha incorreta

**Arquivo sugerido:** `03-excecao-propria.kt`  
**Tema:** [[Tratamento de Erros]] — classe de exceção própria, `catch` do filho antes do pai

## Cenário

A entrada do gerente só aceita a senha `"1234"`. Senha errada não é um `NumberFormatException`: é uma regra sua, com classe própria. O `catch` dessa classe precisa aparecer antes do `catch` de `Exception`, senão o pai captura tudo.

## O que fazer

1. Declare a exceção herdando de `Exception`, como na aula:

```kotlin
class SenhaIncorretaException(message: String) : Exception(message)
```

2. Crie a função:

```kotlin
fun entrar(senha: String) {
    if (senha != "1234") throw SenhaIncorretaException("senha incorreta")
    println("Acesso liberado")
}
```

3. No `main`, chame `entrar("0000")` dentro de um `try` com dois `catch`, nesta ordem:

   - `SenhaIncorretaException` imprime `"Própria: ${e::class.simpleName} - ${e.message}"`
   - `Exception` imprime `"Genérica: ${e::class.simpleName}"`

4. Chame `entrar("1234")` no mesmo formato de `try`. A senha certa não entra em `catch` nenhum.

5. **Teste de erro (comentado):** troque a ordem dos `catch` (`Exception` primeiro). Anote que `SenhaIncorretaException` deixa de compilar porque o pai já capturou o filho.

### Saída esperada (exemplo)

```
Própria: SenhaIncorretaException - senha incorreta
Acesso liberado
```

O `finally` não entra neste exercício.

## Conceitos cobrados

- `class ... : Exception(message)` cria um tipo seu
- `throw` dessa classe no meio da função
- o `catch` do filho vem antes do `catch` de `Exception`
- senha certa segue o fluxo normal, sem passar no `catch`

## Como rodar

```bash
cd Codigos/tratamento-de-erros
sh exec.sh exercicios/03-excecao-propria.kt
```
