# Exercícios — Interfaces

Base: [[Interfaces]]

Cada exercício tem seu **arquivo `.md`** com o enunciado completo.

| # | Arquivo | Tema |
|---|---------|------|
| 1 | [01-acesso-sistema.md](01-acesso-sistema.md) | contrato, `override`, interface não instancia |
| 2 | [02-registro-eventos.md](02-registro-eventos.md) | método com corpo padrão |
| 3 | [03-animais-parque.md](03-animais-parque.md) | propriedade na interface, várias interfaces |
| 4 | [04-aviso-urgente.md](04-aviso-urgente.md) | conflito de método padrão, interface vs `abstract class` |

## Como entregar

1. Leia o `.md` do exercício.
2. Crie o `.kt` com o mesmo nome **nesta pasta** (`exercicios/`).
3. Rode a partir da pasta `interface`:

```bash
cd Codigos/orientacao_objetos/interface
sh exec.sh exercicios/01-acesso-sistema.kt
```

## Ordem sugerida

`01` → `02` → `03` → `04` (do contrato simples até várias interfaces no mesmo tipo).

## Revisão rápida antes de começar

- `interface` é um contrato: quem implementa **precisa** cumprir o que não tem corpo
- Interface **não** é instanciada (`Logger()` não compila)
- Método com corpo na interface é opcional sobrescrever
- Propriedade na interface **não** tem campo: a classe fornece o valor (`override val`)
- Uma classe herda **uma** superclasse e pode implementar **várias** interfaces
- Se duas interfaces trazem o mesmo método com corpo, a classe resolve com `override` e pode chamar `super<NomeDaInterface>.metodo()`
