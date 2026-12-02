# Exercício 4 — Resultado de pagamento

**Arquivo sugerido:** `04-pagamento-sealed.kt`  
**Tema:** [[Herança]] — `sealed class`, `data class`, `object`, `when` exaustivo

## Cenário

Uma loja processa pagamentos. O resultado pode ser: aprovado (com código de transação), recusado (com motivo) ou pendente (aguardando banco, sem dados extras). O código que mostra a mensagem ao cliente **precisa tratar todos os casos**.

## O que fazer

1. Crie a hierarquia fechada:

```kotlin
sealed class Pagamento
data class Aprovado(val codigo: String, val valor: Double) : Pagamento()
data class Recusado(val motivo: String) : Pagamento()
object Pendente : Pagamento()
```

2. Crie a função que transforma o resultado em mensagem, **sem `else`**:

```kotlin
fun mensagem(p: Pagamento): String = when (p) {
    // trate Aprovado, Recusado e Pendente
}
```

   - `Aprovado` → `"Pagamento aprovado! Código X, valor R$ Y"`
   - `Recusado` → `"Pagamento recusado: motivo"`
   - `Pendente` → `"Aguardando confirmação do banco..."`

3. Crie uma função que **simula** o processamento:

```kotlin
fun processar(valor: Double, saldo: Double): Pagamento
```

   Regras:
   - `valor <= 0` → `Recusado("Valor inválido")`
   - `valor > saldo` → `Recusado("Saldo insuficiente")`
   - `valor > 1000` → `Pendente` (precisa de análise)
   - senão → `Aprovado("TX-" + valor.toInt(), valor)`

4. No `main`, teste **pelo menos 4 cenários** (um para cada caminho) e imprima `mensagem(...)`.

5. **Extensão (obrigatória):** adicione um novo caso:

```kotlin
data class Estornado(val codigo: String) : Pagamento()
```

   Observe que `mensagem()` **deixa de compilar** até você tratar o novo caso. Trate-o (`"Pagamento estornado: código X"`) e comente no código o que o compilador avisou.

### Saída esperada (exemplo)

```
Pagamento aprovado! Código TX-250, valor R$ 250.0
Pagamento recusado: Saldo insuficiente
Aguardando confirmação do banco...
Pagamento recusado: Valor inválido
Pagamento estornado: código TX-250
```

## Conceitos cobrados

- `sealed class` + subclasses no mesmo arquivo
- `data class` (casos com dados) vs `object` (caso sem dados)
- `when` exaustivo **sem `else`**
- smart cast (`is Aprovado -> p.codigo`)
- benefício da hierarquia fechada ao evoluir o código

## Como rodar

```bash
cd Codigos/orientacao_objetos/heranca
sh exec.sh Exercicios/04-pagamento-sealed.kt
```
