# Exercício 1 — Acesso ao sistema

**Arquivo sugerido:** `01-acesso-sistema.kt`  
**Tema:** [[Interfaces]] — declaração, implementação, `override` obrigatório

## Cenário

Um sistema tem dois tipos de usuário. Os dois entram com senha, mas cada um valida de um jeito. O código que libera o acesso só precisa saber que o usuário é autenticável.

## O que fazer

1. Crie o contrato:

```kotlin
interface Autenticavel {
    fun login(senha: String): Boolean
}
```

2. Crie duas classes:
   - `Admin(val nome: String)` → `login` retorna `true` só se a senha for `"admin123"`
   - `Cliente(val nome: String)` → `login` retorna `true` só se a senha for `"cliente123"`

3. Crie uma função que **não conhece** a classe concreta, só o contrato:

```kotlin
fun entrar(quem: String, usuario: Autenticavel, senha: String) {
    // se login der true → "$quem: acesso liberado"
    // senão → "$quem: senha incorreta"
}
```

4. No `main`:
   - crie um `Admin("Ana")` e um `Cliente("João")`
   - chame `entrar` com a senha certa e com uma senha errada para cada um
   - guarde os dois em `listOf<Autenticavel>(...)` e, no `for`, imprima o resultado de `login("admin123")` (só o admin passa)

5. **Teste de erro (comentado):** deixe comentada a linha `val a = Autenticavel()` e explique por que não compila.

6. **Teste de erro (comentado):** declare `class Visitante : Autenticavel` sem `override` de `login` e explique o erro.

### Saída esperada (exemplo)

```
Ana: acesso liberado
Ana: senha incorreta
João: senha incorreta
João: acesso liberado
--- Lista (senha admin123) ---
true
false
```

## Conceitos cobrados

- `interface` como contrato
- `override` obrigatório quando o método não tem corpo
- função que recebe a interface (vale para qualquer implementação)
- interface não pode ser instanciada

## Como rodar

```bash
cd Codigos/orientacao_objetos/interface
sh exec.sh exercicios/01-acesso-sistema.kt
```
