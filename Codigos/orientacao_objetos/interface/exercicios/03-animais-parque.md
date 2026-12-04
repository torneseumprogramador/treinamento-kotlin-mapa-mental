# Exercício 3 — Animais do parque

**Arquivo sugerido:** `03-animais-parque.kt`  
**Tema:** [[Interfaces]] — propriedade na interface, várias interfaces na mesma classe

## Cenário

Um parque tem animais com nome. Alguns voam, alguns nadam, o pato faz os dois. Cada função do parque pede só a capacidade que precisa.

## O que fazer

1. Crie as interfaces. `nome` **não tem valor padrão**: cada classe entrega o seu. `apresentacao` tem getter pronto e usa `nome`:

```kotlin
interface Nomeado {
    val nome: String
    val apresentacao: String
        get() = "Eu sou $nome"
}

interface Voador {
    fun voar()
}

interface Nadador {
    fun nadar()
}
```

2. Crie três classes. O nome entra pelo construtor com `override val`:
   - `Pato` → `Nomeado`, `Voador`, `Nadador`
     - `voar()` imprime `"$nome está voando"`
     - `nadar()` imprime `"$nome está nadando"`
   - `Peixe` → `Nomeado`, `Nadador` (só nada)
   - `Aguia` → `Nomeado`, `Voador` (só voa)

3. Crie funções que recebem **uma** capacidade:

```kotlin
fun apresentar(animal: Nomeado) = println(animal.apresentacao)
fun soltarNoAr(animal: Voador) = animal.voar()
fun soltarNaAgua(animal: Nadador) = animal.nadar()
```

4. No `main`, com `Pato("Donald")`, `Peixe("Nemo")` e `Aguia("Eddy")`:
   - apresente os três
   - solte no ar quem voa (pato e águia)
   - solte na água quem nada (pato e peixe)

5. **Teste de erro (comentado):** passe o peixe para `soltarNoAr` e explique por que não compila.

### Saída esperada (exemplo)

```
Eu sou Donald
Eu sou Nemo
Eu sou Eddy
Donald está voando
Eddy está voando
Donald está nadando
Nemo está nadando
```

## Conceitos cobrados

- `val` na interface sem campo: a classe implementa com `override val`
- propriedade com getter padrão (`apresentacao`), que lê a propriedade abstrata
- uma classe implementando várias interfaces
- função que aceita só a interface necessária

## Como rodar

```bash
cd Codigos/orientacao_objetos/interface
sh exec.sh exercicios/03-animais-parque.kt
```
