package exercicio_19

class ContaBancaria(
    val nomeTitular: String,
    private var saldo: Double
) {

    fun depositar(valor: Double) {
        saldo += valor
    }

    fun sacar(valor: Double) {
        if (valor <= saldo)
            saldo -= valor
        else
            println("Saldo Insuficiente")
    }

    fun consultarSaldo(): Double {
        return saldo
    }
}