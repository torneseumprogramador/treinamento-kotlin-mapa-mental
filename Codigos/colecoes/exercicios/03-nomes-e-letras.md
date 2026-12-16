# Exercício 3 — Nomes e letras

**Arquivo sugerido:** `03-nomes-e-letras.kt`  
**Tema:** [[Collections]] — `groupBy`, `flatMap`, `associateWith`

## Cenário

A secretaria agrupa alunos pela inicial do nome, desmonta uma palavra em letras e monta um mapa de nome para quantidade de letras.

## O que fazer

1. Agrupe pela primeira letra:

```kotlin
val nomes = listOf("ana", "bia", "bruno", "caio")
```

   Use `groupBy { it.first() }`. Imprima o mapa. A chave `'a'` fica com quem começa com a, e o mesmo para `'b'` e `'c'`.

2. Conte quantos nomes há em cada grupo sem montar o mapa na mão. Percorra o resultado do `groupBy` com `for ((letra, grupo) in ...)` e imprima a letra e `grupo.size`.

3. Desmonte as palavras em letras:

```kotlin
val palavras = listOf("sol", "mar")
```

   `flatMap { it.toList() }` junta as letras numa lista só. Imprima essa lista.

   **Pergunta no comentário:** o que sairia se fosse `map { it.toList() }` no lugar de `flatMap`? Escreva o resultado que você espera, sem precisar imprimir.

4. Monte o mapa de tamanhos:

```kotlin
val mapa = listOf("sol", "mar", "lua").associateWith { it.length }
```

   A palavra é a chave. O tamanho é o valor. Imprima o mapa e, em seguida, só o valor de `"mar"` (`mapa["mar"]`).

### Saída esperada (exemplo)

```
Por inicial: {a=[ana], b=[bia, bruno], c=[caio]}
a: 1
b: 2
c: 1
Letras: [s, o, l, m, a, r]
Tamanhos: {sol=3, mar=3, lua=3}
mar: 3
```

## Conceitos cobrados

- `groupBy` devolve um `Map` de chave para lista
- `for` no par do mapa
- `flatMap` achata várias listas em uma
- `map` no mesmo caso deixaria uma lista de listas
- `associateWith` usa cada item como chave e o lambda como valor

## Como rodar

```bash
cd Codigos/colecoes
sh exec.sh exercicios/03-nomes-e-letras.kt
```
