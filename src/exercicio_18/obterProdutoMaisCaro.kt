package exercicio_18

fun obterProdutoMaisCaro(produtos:Array<Produto>):Produto{
    var produtoMaisCaro = produtos[0]

    for (produto in produtos) {
        if (produto.preco > produtoMaisCaro.preco) produtoMaisCaro = produto
    }
    return produtoMaisCaro
}