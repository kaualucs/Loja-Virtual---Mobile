import java.util.Locale

class Produto(
    val id: Int,
    val nome: String,
    val preco: Double,
    var estoque: Int
) {
    fun exibirDetalhes() {
        println("[$id] $nome - R$ ${"%.2f".format(Locale.US, preco)} (estoque: $estoque)")
    }
}

class Cliente(
    val id: Int,
    val nome: String,
    var saldo: Double
) {
    fun adicionarSaldo(valor: Double) {
        saldo += valor
        println("Saldo de $nome atualizado. Novo saldo: R$ ${"%.2f".format(Locale.US, saldo)}")
    }
}

class ItemCarrinho(val produto: Produto, var quantidade: Int)

class CarrinhoDeCompras {
    private val itens = mutableListOf<ItemCarrinho>()

    fun adicionarProduto(produto: Produto, quantidade: Int) {
        if (quantidade <= 0) {
            println("Quantidade inválida para ${produto.nome}.")
            return
        }
        if (quantidade > produto.estoque) {
            println("Estoque insuficiente de ${produto.nome}. Disponível: ${produto.estoque}")
            return
        }
        val item = itens.find { it.produto.id == produto.id }
        if (item != null) {
            item.quantidade += quantidade
        } else {
            itens.add(ItemCarrinho(produto, quantidade))
        }
        println("${produto.nome} (x$quantidade) adicionado ao carrinho.")
    }

    fun removerProduto(produto: Produto) {
        if (itens.removeIf { it.produto.id == produto.id }) {
            println("${produto.nome} removido do carrinho.")
        } else {
            println("${produto.nome} não está no carrinho.")
        }
    }

    fun exibirCarrinho() {
        if (itens.isEmpty()) {
            println("Carrinho vazio.")
            return
        }
        println("--- Carrinho ---")
        itens.forEach {
            val subtotal = it.produto.preco * it.quantidade
            println("${it.produto.nome} x${it.quantidade} = R$ ${"%.2f".format(Locale.US, subtotal)}")
        }
        println("Total: R$ ${"%.2f".format(Locale.US, calcularTotal())}")
    }

    fun calcularTotal(): Double = itens.sumOf { it.produto.preco * it.quantidade }

    fun itensComprados(): List<ItemCarrinho> = itens

    fun limpar() = itens.clear()
}

class Loja(private val produtos: MutableList<Produto>) {

    fun listarProdutos() {
        println("=== Produtos da Loja ===")
        produtos.forEach { it.exibirDetalhes() }
    }

    fun finalizarCompra(cliente: Cliente, carrinho: CarrinhoDeCompras) {
        if (carrinho.itensComprados().isEmpty()) {
            println("Carrinho vazio. Compra cancelada.")
            return
        }

        val total = carrinho.calcularTotal()
        if (cliente.saldo < total) {
            println("Saldo insuficiente para ${cliente.nome}. Compra cancelada.")
            return
        }


        carrinho.itensComprados().forEach { it.produto.estoque -= 1 }

        cliente.saldo -= total
        println("Compra de ${cliente.nome} finalizada com sucesso! Total: R$ ${"%.2f".format(Locale.US, total)}")
        println("Saldo restante: R$ ${"%.2f".format(Locale.US, cliente.saldo)}")
        carrinho.limpar()
    }
}

fun main() {
    val produtos = mutableListOf(
        Produto(1, "Teclado Mecânico", 250.0, 10),
        Produto(2, "Mouse Gamer", 120.0, 5),
        Produto(3, "Monitor 24\"", 899.90, 3)
    )
    val loja = Loja(produtos)
    val cliente = Cliente(1, "Kauã", 500.0)

    loja.listarProdutos()

    val carrinho = CarrinhoDeCompras()
    carrinho.adicionarProduto(produtos[0], 1)
    carrinho.adicionarProduto(produtos[1], 2)
    carrinho.exibirCarrinho()

    loja.finalizarCompra(cliente, carrinho)

    println()
    println("Tentando comprar um produto acima do saldo disponível:")
    carrinho.adicionarProduto(produtos[2], 1)
    loja.finalizarCompra(cliente, carrinho)

    loja.listarProdutos()
}
