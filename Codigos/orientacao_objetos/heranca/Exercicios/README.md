# Exercícios — Herança

Base: [[Herança]]

Cada exercício tem seu **arquivo `.md`** com o enunciado completo.

| # | Arquivo | Tema |
|---|---------|------|
| 1 | [01-veiculos.md](01-veiculos.md) | `open`, `override`, final por padrão |
| 2 | [02-funcionarios.md](02-funcionarios.md) | construtor da superclasse, `super` |
| 3 | [03-formas-geometricas.md](03-formas-geometricas.md) | `abstract class` / `abstract fun` |
| 4 | [04-pagamento-sealed.md](04-pagamento-sealed.md) | `sealed class`, `when` exaustivo |

## Como entregar

1. Leia o `.md` do exercício.
2. Crie o `.kt` com o mesmo nome **nesta pasta** (`Exercicios/`).
3. Rode a partir da pasta `heranca`:

```bash
cd Codigos/orientacao_objetos/heranca
sh exec.sh Exercicios/01-veiculos.kt
```

## Ordem sugerida

`01` → `02` → `03` → `04` (da herança básica até hierarquias fechadas).

## Revisão rápida antes de começar

- Classes e métodos são **final por padrão** → precisa de `open` para herdar/sobrescrever
- `abstract` = sem implementação, não pode ser instanciada
- `sealed` = filhos fixos, ideal para `when` sem `else`
- `super.metodo()` chama a versão da superclasse
