fun calcularFatorial(numero: Int): Int {
    var fatorial = numero
    for (i in (numero - 1) downTo 1) {
        fatorial *= i
    }
    return fatorial
}