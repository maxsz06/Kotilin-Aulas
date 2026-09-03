package Exercicios.`27`.`08-Exercicios02`.model

open class ContaBancaria {
    var nomeTitular: String = ""
    private var saldo: Double = 100.0


    fun consultarSaldo(): Double {
        println("Saldo Atual na conta de ${nomeTitular} com o saldo atualizado de ${saldo}R$")
        return saldo
    }

    fun depositar(valor: Double): Double {
        saldo += valor
        println("Deposito realizado na conta de ${nomeTitular} no valor de ${valor}R$, com o saldo atualizado de ${saldo}R$")
        return saldo
    }

    fun sacarValor(valor: Double): Double {
        saldo -= valor
        println("Saque realizado na conta de ${nomeTitular} no valor de ${valor}R$, com o saldo atualizado de ${saldo}R$")
        return saldo
    }

}