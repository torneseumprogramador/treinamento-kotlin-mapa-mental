# Exercício 4 — Sequência preguiçosa

**Arquivo sugerido:** `04-sequencia-preguicosa.kt`  
**Tema:** [[Collections]] — `asSequence`, `filter`, `map`, `take`, `toList`

## Cenário

Há uma fila de números. Você quer o quadrado dos pares, mas a conta só deve acontecer quando alguém pede a lista. Na segunda parte, dois resultados já bastam: o resto da fila não deve nem ser visitado.

## O que fazer

1. Parta desta lista:

```kotlin
val numeros = listOf(1, 2, 3, 4, 5, 6, 7, 8)
```

2. Monte a sequência **sem** chamar `toList()` ainda:

```kotlin
val sequencia = numeros.asSequence()
    .filter {
        println("selecionando $it")
        it % 2 == 0
    }
    .map {
        println("quadrado de $it")
        it * it
    }
```

3. Imprima `"sequência preparada"` **antes** de executar. Nesse momento nenhum `"selecionando"` pode ter aparecido.

4. Execute com `toList()`, guarde o retorno e imprima a lista. Os pares viram `4`, `16`, `36` e `64`.

5. Segunda parte. Monte de novo a sequência (pode ser outra `val`) com os mesmos `println` dentro de `filter` e `map`, acrescente `take(2)` e só então `toList()`. Imprima `"pedindo só 2"` antes do `toList()`.

   `take(2)` pede dois quadrados. A visita para no `4`: o `5`, o `6`, o `7` e o `8` não entram nos `println`.

6. Num comentário, responda: por que o `println` de dentro do `filter` espera o `toList()`, e o que uma `List` comum faria de diferente se o `filter` e o `map` fossem chamados direto nela?

### Saída esperada (exemplo)

```
sequência preparada
selecionando 1
selecionando 2
quadrado de 2
selecionando 3
selecionando 4
quadrado de 4
selecionando 5
selecionando 6
quadrado de 6
selecionando 7
selecionando 8
quadrado de 8
Quadrados: [4, 16, 36, 64]
pedindo só 2
selecionando 1
selecionando 2
quadrado de 2
selecionando 3
selecionando 4
quadrado de 4
Dois primeiros: [4, 16]
```

## Conceitos cobrados

- `asSequence()` deixa `filter` e `map` preparados
- a execução começa no `toList()`
- cada item passa pelo filtro e, se ficar, segue para o `map` antes do próximo
- `take` numa sequência interrompe quando já tem o que pediu

## Como rodar

```bash
cd Codigos/colecoes
sh exec.sh exercicios/04-sequencia-preguicosa.kt
```
