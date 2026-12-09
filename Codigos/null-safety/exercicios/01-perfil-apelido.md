# Exercício 1 — Perfil com apelido

**Arquivo sugerido:** `01-perfil-apelido.kt`  
**Tema:** [[Null Safety]] — `String` vs `String?`, safe call `?.`, Elvis `?:`

## Cenário

App de perfil. O nome é obrigatório. Apelido e e-mail podem faltar, e a tela precisa mostrar um texto mesmo assim.

## O que fazer

1. No `main`, declare:

```kotlin
val nome: String = "Ana"
var apelido: String? = "Aninha"
var email: String? = "  ANA@MAIL.COM  "
```

2. Crie (use Elvis `?:`, sem `if`):

```kotlin
fun rotuloApelido(apelido: String?): String
```

   - com texto → devolve o próprio apelido
   - `null` → `"sem apelido"`

3. Crie:

```kotlin
fun tamanhoApelido(apelido: String?): Int
```

   - `apelido?.length ?: 0`

4. Crie:

```kotlin
fun emailNormalizado(email: String?): String
```

   - encadeie `?.trim()?.lowercase()`
   - se o encadeamento der null → `"sem e-mail"`

5. No `main`:
   - imprima nome, rótulo e tamanho com o apelido preenchido
   - faça `apelido = null` e imprima de novo
   - imprima o e-mail normalizado
   - faça `email = null` e imprima de novo

6. **Teste de erro (comentado):** `nome = null`. Explique por que `String` (sem `?`) não aceita null. `nome` é `val`; se quiser, comente a tentativa numa `var` à parte só para o comentário ficar claro.

### Saída esperada (exemplo)

```
Nome: Ana
Apelido: Aninha (6 letras)
--- Sem apelido ---
Apelido: sem apelido (0 letras)
E-mail: ana@mail.com
--- Sem e-mail ---
E-mail: sem e-mail
```

## Conceitos cobrados

- tipo não anulável vs tipo com `?`
- safe call `?.`
- Elvis `?:`
- encadear safe calls (`?.trim()?.lowercase()`)

## Não use ainda

`if` para tratar null, `let`, `!!`, `requireNotNull` (exercícios seguintes).

## Como rodar

```bash
cd Codigos/null-safety
./exec.sh exercicios/01-perfil-apelido.kt
```
