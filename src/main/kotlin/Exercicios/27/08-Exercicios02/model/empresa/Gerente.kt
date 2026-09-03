class Gerente : Funcionario() {
    var percentualAumento: Double = 0.20 // 20%


    override fun aumento(){
        salario += salario * percentualAumento
        println("Aumento de ${percentualAumento * 100}% aplicado. Novo salário: ${salario}R$")
    }
}