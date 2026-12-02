# Exercício 2 — Folha de funcionários

**Arquivo sugerido:** `02-funcionarios.kt`  
**Tema:** [[Herança]] — construtor da superclasse, propriedade extra na subclasse, `super`

## Cenário

Uma empresa calcula o salário final de cada funcionário. Todo funcionário tem nome e salário base. Gerentes e desenvolvedores recebem bônus diferentes.

## O que fazer

1. Crie a superclasse:

```kotlin
open class Funcionario(val nome: String, val salarioBase: Double) {
    open fun salarioFinal(): Double = salarioBase

    open fun apresentar() {
        println("Funcionário: $nome | Salário: R$ ${salarioFinal()}")
    }
}
```

2. Crie `Gerente`, que **recebe uma propriedade extra** e repassa nome e salário ao construtor da superclasse:

```kotlin
class Gerente(nome: String, salarioBase: Double, val equipe: Int) : Funcionario(nome, salarioBase)
```

   - `salarioFinal()` = `salarioBase + 500.0 * equipe` (bônus por pessoa na equipe)
   - `apresentar()` deve **chamar `super.apresentar()`** e depois imprimir `"Lidera uma equipe de X pessoas"`

3. Crie `Desenvolvedor`:

```kotlin
class Desenvolvedor(nome: String, salarioBase: Double, val linguagem: String) : Funcionario(nome, salarioBase)
```

   - `salarioFinal()` = `salarioBase * 1.20` (20% de bônus)
   - `apresentar()` deve **chamar `super.apresentar()`** e depois imprimir `"Linguagem principal: X"`

4. No `main`:
   - crie 1 `Funcionario`, 1 `Gerente` e 1 `Desenvolvedor`
   - coloque todos em uma `List<Funcionario>` e chame `apresentar()` de cada um
   - calcule e imprima o **total da folha** somando `salarioFinal()` de todos (pode usar `for` + `var`, ou `sumOf`)

### Saída esperada (exemplo)

```
Funcionário: Lia | Salário: R$ 3000.0
Funcionário: Bruno | Salário: R$ 9500.0
Lidera uma equipe de 4 pessoas
Funcionário: Carla | Salário: R$ 7200.0
Linguagem principal: Kotlin
Total da folha: R$ 19700.0
```

## Conceitos cobrados

- construtor da superclasse (`: Funcionario(nome, salarioBase)`)
- `val` extra na subclasse
- `override` + `super.metodo()`
- polimorfismo (lista da superclasse, comportamento da subclasse)

## Como rodar

```bash
cd Codigos/orientacao_objetos/heranca
sh exec.sh Exercicios/02-funcionarios.kt
```
