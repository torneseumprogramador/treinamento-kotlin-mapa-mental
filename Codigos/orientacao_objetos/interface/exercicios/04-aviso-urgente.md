# Exercício 4 — Aviso urgente

**Arquivo sugerido:** `04-aviso-urgente.kt`  
**Tema:** [[Interfaces]] — conflito de método padrão, `super<Interface>`, interface vs `abstract class`

## Cenário

Um aviso urgente sai por e-mail e por SMS. Os dois canais têm um `enviar` com texto padrão, e os dois usam o **mesmo nome**. A classe que junta os canais precisa escolher o que chamar.

Na segunda parte, uma conta corrente guarda saldo e movimentos (estado) e também registra auditoria (comportamento). Estado fica na classe abstrata; auditoria fica na interface.

## Parte A — conflito

1. Crie os dois canais:

```kotlin
interface PorEmail {
    fun enviar(msg: String) = println("Email: $msg")
}

interface PorSms {
    fun enviar(msg: String) = println("SMS: $msg")
}
```

2. Crie `AvisoUrgente`, implementando as duas. Sobrescreva `enviar` e chame **os dois** padrões:

```kotlin
class AvisoUrgente : PorEmail, PorSms {
    override fun enviar(msg: String) {
        super<PorEmail>.enviar(msg)
        super<PorSms>.enviar(msg)
    }
}
```

3. No `main`, chame `enviar("banco fechado")`.

4. **Teste de erro (comentado):** mostre a classe **sem** o `override` de `enviar` e escreva qual conflito o compilador aponta.

## Parte B — estado vs contrato

1. A conta precisa de construtor e de uma lista que **guarda** os movimentos. Isso não cabe numa interface. Use classe abstrata:

```kotlin
abstract class Conta(val titular: String) {
    protected val movimentos = mutableListOf<String>()
    abstract fun sacar(valor: Double)
    fun extrato(): String = movimentos.joinToString(" | ")
}
```

2. A auditoria é só comportamento, com corpo padrão:

```kotlin
interface Auditavel {
    fun auditar(msg: String) = println("AUDIT: $msg")
}
```

3. `ContaCorrente` herda `Conta` e implementa `Auditavel`:

```kotlin
class ContaCorrente(titular: String, private var saldo: Double) : Conta(titular), Auditavel
```

   - `sacar`: se `valor > saldo`, só audita `"$titular: saque recusado"` e **não** mexe no saldo
   - senão, diminui o saldo, adiciona `"saque R$ $valor"` em `movimentos` e audita `"$titular sacou R$ $valor"`

4. No `main`:
   - crie `ContaCorrente("Lia", 100.0)`
   - saque `30.0` (passa) e `500.0` (recusado)
   - imprima `extrato()`

5. **Teste de erro (comentado):** tente colocar o estado na interface e anote o erro:

```kotlin
// interface ComEstado {
//     val movimentos = mutableListOf<String>()
// }
```

### Saída esperada (exemplo)

```
Email: banco fechado
SMS: banco fechado
AUDIT: Lia sacou R$ 30.0
AUDIT: Lia: saque recusado
saque R$ 30.0
```

## Conceitos cobrados

- duas interfaces com o mesmo método: a classe **precisa** sobrescrever
- `super<PorEmail>` escolhe qual corpo padrão chamar
- `abstract class` quando há construtor e estado compartilhado
- `interface` quando é só contrato ou comportamento
- as duas coisas juntas na mesma classe (`: Conta(...), Auditavel`)

## Como rodar

```bash
cd Codigos/orientacao_objetos/interface
sh exec.sh exercicios/04-aviso-urgente.kt
```
