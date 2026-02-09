fun calcularTotal(precos: List<Double>): Double {
    return precos.reduce {acc, preco -> acc + preco }
}