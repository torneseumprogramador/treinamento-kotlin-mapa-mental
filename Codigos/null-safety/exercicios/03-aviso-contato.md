# Exercício 3 — Aviso só com contato

**Arquivo sugerido:** `03-aviso-contato.kt`  
**Tema:** [[Null Safety]] — `?.let`

## Cenário

O sistema avisa o cliente quando o pedido sai. Sem e-mail, o aviso não acontece: não imprime linha e não quebra.

## O que fazer

1. Crie. O `println` fica **dentro** do `let`:

```kotlin
fun avisar(email: String?, mensagem: String) {
    email?.let {
        println("Para $it: $mensagem")
    }
}
```

2. No `main`, percorra a lista e chame `avisar` para cada item. O `null` não gera linha:

```kotlin
val emails = listOf("ana@mail.com", null, "joao@mail.com")
```

   Mensagem: `"seu pedido saiu"`.

3. Crie. O `let` devolve o texto quando há número; complete o null com Elvis:

```kotlin
fun resumoTelefone(telefone: String?): String
```

   - com número → `"SMS para 11999990000"`
   - `null` → `"sem telefone"`

```kotlin
telefone?.let { "SMS para $it" } ?: "sem telefone"
```

4. No `main`, chame `resumoTelefone` com `"11999990000"` e com `null`.

5. No comentário, responda: por que o bloco do `let` não roda quando o e-mail é null?

### Saída esperada (exemplo)

```
Para ana@mail.com: seu pedido saiu
Para joao@mail.com: seu pedido saiu
--- Telefone ---
SMS para 11999990000
sem telefone
```

## Conceitos cobrados

- `?.let { }` só executa com valor não-nulo
- `it` é esse valor, já como tipo não anulável
- o `let` devolve o que o bloco retorna (`String?` se o receptor for null)
- Elvis depois do `let` para um texto padrão

## Não use ainda

`!!`, `requireNotNull`, `checkNotNull`.

## Como rodar

```bash
cd Codigos/null-safety
./exec.sh exercicios/03-aviso-contato.kt
```
