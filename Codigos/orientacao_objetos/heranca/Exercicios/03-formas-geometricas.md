# Exercício 3 — Formas geométricas

**Arquivo sugerido:** `03-formas-geometricas.kt`  
**Tema:** [[Herança]] — `abstract class`, `abstract fun`, método concreto na classe abstrata

## Cenário

Um software de desenho precisa calcular área e perímetro de várias formas. Não faz sentido existir uma "forma genérica": só formas concretas.

## O que fazer

1. Crie a classe abstrata:

```kotlin
abstract class Forma(val nome: String) {
    abstract fun area(): Double
    abstract fun perimetro(): Double

    fun descrever() =
        "$nome → área = ${"%.2f".format(area())} | perímetro = ${"%.2f".format(perimetro())}"
}
```

2. Implemente três formas:
   - `Circulo(val raio: Double)` → nome `"Círculo"`, área `π·r²`, perímetro `2·π·r`
   - `Retangulo(val largura: Double, val altura: Double)` → nome `"Retângulo"`, área `l·a`, perímetro `2·(l+a)`
   - `Quadrado(lado: Double)` → **herdando de `Retangulo`** (então `Retangulo` precisa ser `open`), com nome `"Quadrado"`

   > Dica: para o `Quadrado` ter nome próprio, deixe o `Retangulo` receber o nome com valor padrão:
   >
   > ```kotlin
   > open class Retangulo(val largura: Double, val altura: Double, nome: String = "Retângulo") : Forma(nome)
   > class Quadrado(lado: Double) : Retangulo(lado, lado, "Quadrado")
   > ```

3. No `main`:
   - crie uma lista `List<Forma>` com um círculo, um retângulo e um quadrado
   - percorra a lista e imprima `descrever()` de cada uma
   - calcule a **maior área** da lista (com `maxByOrNull { it.area() }` ou com um `for`) e mostre o nome da forma vencedora

4. **Teste de erro (comentado):** deixe comentada a linha `val f = Forma("genérica")` e explique no comentário por que não compila.

### Saída esperada (exemplo)

```
Círculo → área = 78.54 | perímetro = 31.42
Retângulo → área = 24.00 | perímetro = 20.00
Quadrado → área = 25.00 | perímetro = 20.00
Maior área: Quadrado
```

## Conceitos cobrados

- `abstract class` (não instanciável)
- `abstract fun` (obrigatório implementar com `override`)
- função concreta que usa função abstrata (`descrever()`)
- herança em mais de um nível (`Forma` → `Retangulo` → `Quadrado`)

## Como rodar

```bash
cd Codigos/orientacao_objetos/heranca
sh exec.sh Exercicios/03-formas-geometricas.kt
```
