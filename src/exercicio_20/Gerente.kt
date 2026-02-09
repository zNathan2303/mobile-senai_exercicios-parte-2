package exercicio_20

class Gerente(
    nome: String,
    salario: Double
): Funcionario(
    nome,
    salario
) {
    override fun obterSalario(): Double {
        return salario * 1.2
    }
}