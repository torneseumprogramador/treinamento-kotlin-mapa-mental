# Exercícios — Null Safety

Base: [[Null Safety]]

Cada exercício tem seu **arquivo `.md`** com o enunciado completo.

| # | Arquivo | Tema |
|---|---------|------|
| 1 | [01-perfil-apelido.md](01-perfil-apelido.md) | `String` vs `String?`, `?.`, `?:` |
| 2 | [02-complemento-entrega.md](02-complemento-entrega.md) | smart cast, cópia local de `var` |
| 3 | [03-aviso-contato.md](03-aviso-contato.md) | `?.let` |
| 4 | [04-cupom-pedido.md](04-cupom-pedido.md) | `requireNotNull`, `checkNotNull`, `!!` |

## Como entregar

1. Leia o `.md` do exercício.
2. Crie o `.kt` com o mesmo nome **nesta pasta** (`exercicios/`).
3. Rode a partir da pasta `null-safety`:

```bash
cd Codigos/null-safety
./exec.sh exercicios/01-perfil-apelido.kt
```

## Ordem sugerida

`01` → `02` → `03` → `04` (do tipo anulável até a falha explícita).

## Revisão rápida antes de começar

- `String` nunca é null; `String?` pode ser null
- `?.` chama o membro só se o valor não for null; senão o resultado é null
- `?:` troca null por um valor padrão
- Dentro de `if (x != null)`, o compilador trata `x` como não-nulo (smart cast) — vale para `val`, não para `var` que pode mudar
- `?.let { }` executa o bloco só quando o valor não é null
- `!!` força o valor e pode lançar `NullPointerException`; prefira `requireNotNull` / `checkNotNull` quando a ausência é um erro
