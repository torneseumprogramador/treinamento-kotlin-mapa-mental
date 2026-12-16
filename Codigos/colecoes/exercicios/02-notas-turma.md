# Exercício 2 — Notas da turma

**Arquivo sugerido:** `02-notas-turma.kt`  
**Tema:** [[Collections]] — `filter`, `map`, `find`, `any`, `all`, `count`, `sum`, `sortedDescending`, `take`, `drop`

## Cenário

A professora tem a lista de notas de uma prova. A aprovação é nota maior ou igual a `7.0`. Ela quer recortes dessa lista sem usar `for`.

## O que fazer

1. Use esta lista, nesta ordem:

```kotlin
val notas = listOf(8.0, 4.5, 9.0, 6.0, 10.0, 3.0, 7.5)
```

2. Imprima cada resultado abaixo, no formato `rótulo: valor` (como no `println` da aula):

   - `filter` — notas `>= 7.0`
   - `map` — cada nota vira o texto `"8.0: aprovado"` ou `"4.5: reprovado"` (use `if` dentro da lambda)
   - `find` — a primeira nota `> 9.0`
   - `any` — existe alguma nota `< 5.0`?
   - `all` — todas as notas são `> 0.0`?
   - `count` — quantas notas são `>= 7.0`
   - `sum` — soma de todas as notas
   - `sortedDescending` — da maior para a menor
   - `take(3)` em cima da lista já ordenada — as três maiores
   - `drop(4)` em cima da lista já ordenada — o que sobra depois das quatro primeiras

3. Guarde a lista ordenada numa `val` e use essa mesma `val` no `take` e no `drop`. Não ordene duas vezes.

### Saída esperada (exemplo)

```
Aprovados: [8.0, 9.0, 10.0, 7.5]
Situação: [8.0: aprovado, 4.5: reprovado, 9.0: aprovado, 6.0: reprovado, 10.0: aprovado, 3.0: reprovado, 7.5: aprovado]
Primeira acima de 9: 10.0
Tem nota abaixo de 5: true
Todas positivas: true
Quantidade de aprovados: 4
Soma: 48.0
Da maior para a menor: [10.0, 9.0, 8.0, 7.5, 6.0, 4.5, 3.0]
Três maiores: [10.0, 9.0, 8.0]
Depois das quatro primeiras: [6.0, 4.5, 3.0]
```

## Conceitos cobrados

- `filter` escolhe
- `map` transforma cada item
- `find` devolve o primeiro que passar (ou `null`)
- `any` / `all` / `count`
- `sum`
- `sortedDescending` devolve outra lista; a original não muda
- `take` fica com o começo; `drop` descarta o começo

## Como rodar

```bash
cd Codigos/colecoes
sh exec.sh exercicios/02-notas-turma.kt
```
