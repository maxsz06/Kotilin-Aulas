open class Funcionario {

    var nomeFuncionario: String = ""
    protected var salario: Double = 10000.0

    open fun aumento() {
        println("Este funcionário não possui aumento definido.")
    }
}