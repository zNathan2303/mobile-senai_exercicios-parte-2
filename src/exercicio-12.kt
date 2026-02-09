fun contarDe1A100() {
    for (numero in 1..100) {
        when {
            numero % 3 == 0 && numero % 5 == 0 -> println("$numero - BatataQuente")
            numero % 3 == 0 -> println("$numero - Batata")
            numero % 5 == 0 -> println("$numero - Quente")
            else -> println("$numero")
        }
    }
}