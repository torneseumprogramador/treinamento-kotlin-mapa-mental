# Exercício 1 — Banca da feira

**Arquivo sugerido:** `01-feira.kt`  
**Tema:** [[Collections]] — `List`, `Set`, `Map`, imutável e mutável

## Cenário

Uma banca anota as frutas em exposição, os códigos dos caixotes e o preço de cada fruta. Parte dessas anotações não pode ser alterada. O carrinho do cliente e uma cópia da tabela de preços podem.

## O que fazer

1. Crie a vitrine, somente leitura:

```kotlin
val frutas = listOf("maçã", "banana", "uva")
```

2. Imprima a primeira fruta com `[0]` e de novo com `first()`, a última com `last()` e o tamanho com `size`.

3. **Teste de erro (comentado):** tente `frutas.add("pera")` e deixe comentado, com uma linha dizendo por que não compila.

4. Crie o carrinho mutável, começando só com `"maçã"`, e use `add` para incluir `"banana"` e `"uva"`. Imprima o carrinho.

5. Crie os códigos dos caixotes. O `20` aparece duas vezes de propósito:

```kotlin
val codigos = setOf(10, 20, 20, 30)
```

   Imprima o set, o `size`, se contém `20` e se contém `40`.

6. Crie a tabela de preços imutável:

```kotlin
val precos = mapOf(
    "maçã" to 4.5,
    "banana" to 3.0,
    "uva" to 6.0
)
```

   Imprima o preço da maçã (`precos["maçã"]`), o preço de uma fruta que não existe (`precos["pera"]`) e o resultado de `containsKey("uva")` e de `containsKey("pera")`.

7. **Teste de erro (comentado):** tente `precos["pera"] = 5.0` e explique no comentário por que não compila.

8. Copie a tabela com `toMutableMap()`, guarde em `precosAtualizados` e adicione `"pera" to 5.0`. Imprima as duas tabelas (a original segue sem a pera).

9. Percorra `precosAtualizados` de três jeitos:
   - `for (fruta in precosAtualizados.keys)`
   - `for (preco in precosAtualizados.values)`
   - `for ((fruta, preco) in precosAtualizados)`

### Saída esperada (exemplo)

```
maçã
maçã
uva
3
Carrinho: [maçã, banana, uva]
Códigos: [10, 20, 30]
Tamanho: 3
Contém 20: true
Contém 40: false
Maçã: 4.5
Pera: null
Tem uva: true
Tem pera: false
Original: {maçã=4.5, banana=3.0, uva=6.0}
Atualizada: {maçã=4.5, banana=3.0, uva=6.0, pera=5.0}
chave: maçã
chave: banana
chave: uva
chave: pera
valor: 4.5
valor: 3.0
valor: 6.0
valor: 5.0
maçã = 4.5
banana = 3.0
uva = 6.0
pera = 5.0
```

## Conceitos cobrados

- `listOf` (read-only) e `mutableListOf`
- `first`, `last`, `size`, acesso por índice
- `setOf` descarta duplicata
- `contains` e `containsKey`
- `mapOf` não aceita atribuição nova
- `toMutableMap()` copia e aí permite incluir chave
- `for` em `keys`, `values` e no par chave/valor

## Como rodar

```bash
cd Codigos/colecoes
sh exec.sh exercicios/01-feira.kt
```
