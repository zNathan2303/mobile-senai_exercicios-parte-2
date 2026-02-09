package exercicio_17

class Pessoa(
    val nome: String,
    val idade: Int,
    val cidade: String,
) {
    override fun toString(): String {
        return "$nome tem $idade anos e mora em $cidade."
    }
}