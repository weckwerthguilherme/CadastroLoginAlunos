package br.guilherme.cadastrologinalunos.model

interface ProdutoDao {
    fun adicionarProduto(produto: Produto)
    fun listarProdutos(): MutableList<Produto>
}