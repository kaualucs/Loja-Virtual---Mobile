# Loja Virtual

Simulação simples de uma loja virtual em Kotlin, feita para a disciplina de Engenharia de Software. O programa modela produtos, clientes, carrinho de compras e o fluxo de finalização de uma compra, tudo executado via `println` no console.

## Funcionalidades

- Cadastro de produtos com nome, preço e estoque
- Cadastro de clientes com saldo
- Adição e remoção de produtos no carrinho de compras
- Validação de estoque insuficiente e quantidade inválida
- Cálculo automático do total do carrinho
- Finalização de compra com verificação de saldo e baixa de estoque

## Estrutura

- [`src/Main.kt`](src/Main.kt) — contém todas as classes do projeto:
  - `Produto` — representa um item da loja
  - `Cliente` — representa um comprador e seu saldo
  - `ItemCarrinho` / `CarrinhoDeCompras` — gerenciam os itens selecionados para compra
  - `Loja` — lista produtos e processa a finalização da compra
  - `main()` — demonstra o fluxo completo: listar produtos, montar carrinho, finalizar compra e simular uma compra com saldo insuficiente

## Como executar

Requer o [Kotlin](https://kotlinlang.org/docs/command-line.html) instalado.

```bash
kotlinc src/Main.kt -include-runtime -d LojaVirtual.jar
java -jar LojaVirtual.jar
```

Ou rode diretamente com o compilador Kotlin:

```bash
kotlinc -script src/Main.kt
```
