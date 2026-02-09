package exercicio_20

open class Funcionario (
    var nome: String,
    protected var salario : Double
) {

    open fun obterSalario(): Double {
        return salario
    }
}