# Exercício 2 — Registro de eventos

**Arquivo sugerido:** `02-registro-eventos.kt`  
**Tema:** [[Interfaces]] — método com corpo padrão, `override` opcional

## Cenário

Um pedido avisa o que aconteceu ("criado", "pago"). O aviso padrão só imprime o texto. Um logger de console coloca um prefixo. Quem chama `info` não precisa saber qual dos dois está por trás.

## O que fazer

1. Crie a interface com **corpo padrão** em `log` e um segundo método que **usa** esse `log`:

```kotlin
interface Logger {
    fun log(msg: String) {
        println(msg)
    }

    fun info(msg: String) = log("INFO: $msg")
}
```

2. Crie duas implementações:
   - `LoggerSimples` → **não** sobrescreve nada (fica com o `log` da interface)
   - `ConsoleLogger` → sobrescreve só `log`, imprimindo `"Console: $msg"`

3. No `main`:
   - chame `info("pedido criado")` no `LoggerSimples`
   - chame `info("pedido pago")` no `ConsoleLogger`
   - guarde os dois em `listOf<Logger>(...)` e chame `info("pedido enviado")` em cada um

4. **Teste de erro (comentado):** `val logger = Logger()` e o motivo de não compilar.

5. No comentário, responda: por que o prefixo `"Console: "` aparece mesmo você tendo chamado `info`, e não `log`?

### Saída esperada (exemplo)

```
INFO: pedido criado
Console: INFO: pedido pago
--- Lista ---
INFO: pedido enviado
Console: INFO: pedido enviado
```

## Conceitos cobrados

- método com corpo na interface (sobrescrever é opcional)
- método padrão que chama outro método da mesma interface
- `override` em `log` muda também quem usa `log` (`info`)
- lista da interface, comportamento da implementação

## Como rodar

```bash
cd Codigos/orientacao_objetos/interface
sh exec.sh exercicios/02-registro-eventos.kt
```
