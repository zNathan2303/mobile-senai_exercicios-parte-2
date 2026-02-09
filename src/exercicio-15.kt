fun calcularMediaDosMaioresDeIdade(idades: List<Int>): Double {
    val maioresDeIdade = idades.filter {it >= 18}
    return (maioresDeIdade.reduce { acc, idade -> acc + idade } / maioresDeIdade.count()).toDouble()
}
