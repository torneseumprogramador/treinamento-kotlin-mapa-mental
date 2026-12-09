# Exercício 4 — Cupom do pedido

**Arquivo sugerido:** `04-cupom-pedido.kt`  
**Tema:** [[Null Safety]] — `requireNotNull`, `checkNotNull`, e por que evitar `!!`

## Cenário

No checkout, o cupom precisa existir para ser aplicado. A quantidade em estoque também precisa estar preenchida antes de confirmar. Se faltar, o programa falha com uma mensagem clara.

## O que fazer

1. Crie. `requireNotNull` tira o `?` e deixa o restante do código usar `String`:

```kotlin
fun aplicarCupom(codigo: String?): String {
    val cupom = requireNotNull(codigo) { "cupom obrigatório" }
    return cupom.trim().uppercase()
}
```

2. Crie. Aqui a falta de valor é estado inválido do checkout, não um argumento "errado" do chamador:

```kotlin
fun confirmarEstoque(quantidade: Int?): Int {
    val qtd = checkNotNull(quantidade) { "estoque não informado" }
    return qtd
}
```

3. No `main`, rode só os casos válidos:
   - `aplicarCupom("  desc10 ")` → imprima `Cupom: DESC10`
   - `confirmarEstoque(3)` → imprima `Estoque: 3`

4. **Teste de erro (comentado):** `aplicarCupom(null)`. Anote que lança `IllegalArgumentException` com a mensagem `"cupom obrigatório"`. Não deixe essa chamada ativa — ela encerra o programa.

5. **Teste de erro (comentado):** `confirmarEstoque(null)`. Anote que lança `IllegalStateException` com `"estoque não informado"`.

6. **Teste de erro (comentado):** a versão com assertion:

```kotlin
// val cupom = codigo!!.trim()
```

   Explique a diferença: `!!` lança `NullPointerException` sem a sua mensagem. `requireNotNull` e `checkNotNull` deixam o motivo explícito.

7. No comentário, responda em uma linha cada:
   - quando usar `requireNotNull`
   - quando usar `checkNotNull`

### Saída esperada (exemplo)

```
Cupom: DESC10
Estoque: 3
```

## Conceitos cobrados

- `requireNotNull` → `IllegalArgumentException` (argumento obrigatório ausente)
- `checkNotNull` → `IllegalStateException` (estado atual inválido)
- depois da chamada, o tipo deixa de ser anulável
- `!!` existe, mas não explica o erro

## Como rodar

```bash
cd Codigos/null-safety
./exec.sh exercicios/04-cupom-pedido.kt
```
