# Exercício 1 — Frota de veículos

**Arquivo sugerido:** `01-veiculos.kt`  
**Tema:** [[Herança]] — `open`, `override`, método `final` por padrão

## Cenário

Uma locadora tem vários tipos de veículo. Todos têm placa e podem "buzinar", mas cada tipo faz um som diferente.

## O que fazer

1. Crie a superclasse **aberta**:

```kotlin
open class Veiculo(val placa: String) {
    open fun buzinar() = println("Biii... ($placa)")
    fun ligar() = println("Veículo $placa ligado")   // NÃO é open
}
```

2. Crie duas subclasses:
   - `Carro` → `buzinar()` imprime `"Beep beep ($placa)"`
   - `Moto` → `buzinar()` imprime `"Fon fon ($placa)"`

3. No `main`:
   - crie um `Veiculo`, um `Carro` e uma `Moto` (placas diferentes)
   - chame `ligar()` e `buzinar()` em cada um
   - guarde os três em uma lista `listOf<Veiculo>(...)` e percorra com `for`, chamando `buzinar()` (cada objeto responde do seu jeito)

4. **Teste de erro (comentado):** tente sobrescrever `ligar()` em `Carro` e deixe **comentado**, com uma linha explicando por que não compila.

5. **Teste de erro (comentado):** tire o `open` de `Veiculo` e anote em comentário o erro que apareceria em `class Carro : Veiculo(...)`.

### Saída esperada (exemplo)

```
Veículo AAA-1111 ligado
Biii... (AAA-1111)
Veículo BBB-2222 ligado
Beep beep (BBB-2222)
...
--- Frota ---
Biii... (AAA-1111)
Beep beep (BBB-2222)
Fon fon (CCC-3333)
```

## Conceitos cobrados

- classes e métodos **final por padrão**
- `open class` / `open fun`
- `override`
- uma lista de `Veiculo` aceitando subclasses

## Como rodar

```bash
cd Codigos/orientacao_objetos/heranca
sh exec.sh Exercicios/01-veiculos.kt
```
