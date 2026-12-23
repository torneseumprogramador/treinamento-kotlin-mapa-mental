---
tags:
  - kotlin
  - exercicio
---

# Loja da esquina

← Voltar para [[00 - Kotlin MOC]] | Relacionado: [[Tratamento de Erros]] · [[Collections]] · [[Null Safety]]

Sistema de console de uma loja. Um menu fica aberto até a opção sair. Cada tema da trilha aparece em alguma parte.

Crie o arquivo `Codigos/sistema-loja/loja.kt`.

## Onde entra cada tema

| Tema | Onde |
|------|------|
| Variáveis, tipos, operadores, template | preço, estoque, `"R$ $preco"`, `estoque -= qtd` |
| `if` | lista vazia, busca sem resultado |
| `when` | menu e `Resultado` |
| `while` / `for` | menu; listagem |
| Funções | leituras e ações da loja |
| Lambda | `filter`, `map`, `maxByOrNull`, `sumOf`, `groupBy` |
| Classe | `Loja` |
| `data class` | `Produto` |
| `enum` | `Categoria` |
| `sealed` | `Resultado` |
| Interface com método padrão | `Vendavel.subtotal` |
| Null safety | `readLine()`, `toIntOrNull()`, `find` |
| Collections | `mutableListOf`, relatório |
| Erros | `require`, `check`, `SemEstoqueException`, `try/catch/finally` |

## Parte A — modelo

```kotlin
enum class Categoria { ALIMENTO, LIMPEZA, OUTROS }

interface Vendavel {
    val preco: Double
    fun subtotal(qtd: Int): Double = preco * qtd
}

data class Produto(
    val id: Int,
    val nome: String,
    val categoria: Categoria,
    override val preco: Double,
    var estoque: Int
) : Vendavel

sealed class Resultado {
    data class Ok(val mensagem: String) : Resultado()
    data class Falha(val mensagem: String) : Resultado()
}

class SemEstoqueException(mensagem: String) : IllegalStateException(mensagem)
```

`estoque` é `var` porque a venda altera a quantidade. O restante do produto não muda.

`mostrar` trata os dois casos, sem `else`:

```kotlin
fun mostrar(r: Resultado) {
    when (r) {
        is Resultado.Ok -> println(r.mensagem)
        is Resultado.Falha -> println("Erro: ${r.mensagem}")
    }
}
```

## Parte B — leitura do teclado

`readLine()` devolve `String?`.

```kotlin
fun lerTexto(rotulo: String): String {
    print("$rotulo: ")
    val texto = readLine()?.trim() ?: error("entrada encerrada")
    require(texto.isNotBlank()) { "texto vazio" }
    return texto
}

fun lerOpcao(): Int? {
    print("Opção: ")
    return readLine()?.trim()?.toIntOrNull()
}
```

O preço usa `try/catch`, para este tema aparecer de propósito:

```kotlin
fun lerDouble(rotulo: String): Double {
    print("$rotulo: ")
    val texto = readLine()?.trim() ?: error("entrada encerrada")
    return try {
        texto.toDouble()
    } catch (e: NumberFormatException) {
        throw IllegalArgumentException("'$texto' não é um número")
    }
}
```

A categoria vem do enum. `valueOf` lança `IllegalArgumentException` se o texto não for `ALIMENTO`, `LIMPEZA` ou `OUTROS`:

```kotlin
fun lerCategoria(): Categoria {
    val texto = lerTexto("Categoria (ALIMENTO, LIMPEZA, OUTROS)")
    return Categoria.valueOf(texto.uppercase())
}
```

`lerInteiro` pode converter com `toInt()` dentro de `try/catch`, no mesmo estilo de `lerDouble`. Quantidade e id passam por ela.

## Parte C — a loja

```kotlin
class Loja {
    private val produtos = mutableListOf<Produto>()
    private var proximoId = 1

    fun carregarExemplos() { /* três produtos abaixo */ }
    fun cadastrar(nome: String, categoria: Categoria, preco: Double, estoque: Int): Resultado
    fun listar(): String
    fun buscar(termo: String): List<Produto>
    fun vender(id: Int, qtd: Int): Resultado
    fun relatorio(): String
}
```

Exemplos carregados antes do menu. O próximo id depois deles é `4`.

| id  | nome  | categoria | preço | estoque |
| --- | ----- | --------- | ----- | ------- |
| 1   | Arroz | ALIMENTO  | 25.0  | 10      |
| 2   | Sabão | LIMPEZA   | 8.0   | 2       |
| 3   | Café  | ALIMENTO  | 18.0  | 0       |

`cadastrar`:

- `require(nome.isNotBlank())`
- `require(preco > 0) { "preço inválido" }`
- `require(estoque >= 0) { "estoque inválido" }`
- adiciona o produto e devolve `Resultado.Ok` com o id novo

`listar`: se a lista está vazia, devolve `"Nenhum produto"`. Senão, uma linha por produto:

```
#1 Arroz [ALIMENTO] R$ 25.0 | estoque 10
```

`buscar`: `filter` pelo nome, ignorando maiúsculas (`contains`). Devolve a lista (vazia se ninguém casar). Quem imprime é o menu.

`vender`:

- `check(produtos.isNotEmpty()) { "loja sem produtos" }` — a loja precisa ter sido carregada
- `produtos.find { it.id == id }`. Se for `null`, `throw IllegalArgumentException("produto não encontrado")`
- `require(qtd > 0) { "quantidade inválida" }`
- se `estoque < qtd`, `throw SemEstoqueException("$nome sem estoque")`
- senão `estoque -= qtd` e `Resultado.Ok` com o subtotal (`produto.subtotal(qtd)`)

`relatorio` devolve um texto com:

- quantidade de itens (`size`)
- valor em estoque: `sumOf { it.preco * it.estoque }`
- mais caro: `maxByOrNull { it.preco }` (se a lista estiver vazia, `"nenhum"`)
- estoque baixo (`<= 2`): `filter` + `map` do nome, unidos por `", "`
- contagem por categoria: `groupBy { it.categoria }`

## Parte D — menu

`while (true)` até a opção `0`.

```
=== Loja da esquina ===
1) Cadastrar produto
2) Listar
3) Buscar
4) Vender
5) Relatório
0) Sair
```

Cada opção roda dentro de:

```kotlin
try {
    // chama a função da opção
} catch (e: SemEstoqueException) {
    mostrar(Resultado.Falha(e.message ?: "sem estoque"))
} catch (e: IllegalStateException) {
    mostrar(Resultado.Falha(e.message ?: "operação inválida"))
} catch (e: IllegalArgumentException) {
    mostrar(Resultado.Falha(e.message ?: "entrada inválida"))
} finally {
    println()
}
```

A ordem importa. `SemEstoqueException` é filha de `IllegalStateException`: se o pai vier primeiro, o `catch` do filho nunca roda. `IllegalArgumentException` pega preço inválido, nome vazio, categoria desconhecida, quantidade inválida e produto inexistente.

Opção que não é número (`lerOpcao()` devolve `null`): imprima `"Opção inválida"` e volte ao menu, sem exceção.

`0` imprime `"Até logo"` e dá `break`.

Número fora de 0–5: `"Opção inválida"`.

## Roteiro para testar

1. Listar — os três exemplos aparecem.
2. Vender o Café (id `3`, quantidade `1`) — `Erro: Café sem estoque`, e o menu continua.
3. Vender o Sabão (id `2`, quantidade `1`) — `Venda ok: Sabão x1 = R$ 8.0`. Estoque do Sabão fica `1`.
4. Buscar `roz` — acha o Arroz.
5. Buscar `xyz` — `"Nenhum produto encontrado"`.
6. Cadastrar com preço `abc` — `"Erro: 'abc' não é um número"`.
7. Relatório — valor em estoque `R$ 258.0` se só a venda do Sabão aconteceu (`25*10 + 8*1 + 18*0`).
8. Sair.

Relatório com os exemplos intactos, antes de qualquer venda:

```
Itens: 3
Valor em estoque: R$ 266.0
Mais caro: Arroz
Estoque baixo: Sabão, Café
ALIMENTO: 2
LIMPEZA: 1
```

## Como rodar

```bash
cd Codigos/sistema-loja
sh exec.sh
```
