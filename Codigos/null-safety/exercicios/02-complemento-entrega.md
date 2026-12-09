# Exercício 2 — Complemento da entrega

**Arquivo sugerido:** `02-complemento-entrega.kt`  
**Tema:** [[Null Safety]] — smart cast, `val` local no lugar de `var`

## Cenário

Entrega de pedido. Complemento e ponto de referência são opcionais. Quando o texto existe, o código usa a `String` direto, sem `?.`.

## O que fazer

1. Crie. Dentro do `if`, use `.length` **sem** `?.` (o smart cast já promove o tipo):

```kotlin
fun descreverComplemento(complemento: String?): String
```

   - com texto → `"Complemento: Apto 12 (7 caracteres)"`
   - `null` → `"Sem complemento"`

2. Crie do mesmo jeito, com smart cast. No ramo não-nulo, chame `.uppercase()`:

```kotlin
fun descreverReferencia(referencia: String?): String
```

   - com texto → `"Referência: PORTÃO AZUL"` (a partir de `"portão azul"`)
   - `null` → `"Sem referência"`

3. Crie uma classe com propriedade **mutável**:

```kotlin
class Entrega {
    var complemento: String? = "Apto 12"
}
```

4. No `main`:
   - chame `descreverComplemento` com `"Apto 12"` e com `null`
   - chame `descreverReferencia` com `"portão azul"` e com `null`
   - copie `entrega.complemento` para um `val` local e, no `if (local != null)`, imprima `local.length`

5. **Teste de erro (comentado):** dentro de `if (entrega.complemento != null)`, use `entrega.complemento.length` direto. Explique por que não compila: `var` pode mudar entre a checagem e o uso, então o smart cast não vale. A cópia em `val` resolve.

### Saída esperada (exemplo)

```
Complemento: Apto 12 (7 caracteres)
Sem complemento
Referência: PORTÃO AZUL
Sem referência
--- Cópia local ---
7
```

## Conceitos cobrados

- smart cast depois de `!= null`
- `?.` não é necessário dentro desse `if`
- smart cast em `val` local
- `var` de propriedade não recebe smart cast

## Não use ainda

`let`, `!!`, `requireNotNull`, `checkNotNull`.

## Como rodar

```bash
cd Codigos/null-safety
./exec.sh exercicios/02-complemento-entrega.kt
```
