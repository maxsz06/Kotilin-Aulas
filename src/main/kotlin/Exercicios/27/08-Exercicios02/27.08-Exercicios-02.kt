package Exercicios.`27`.`08-Exercicios02`

import Exercicios.`27`.`08-Exercicios02`.model.*
import Gerente


fun contagem(){
    var i = 0

    while (i <100){
        if (i % 3 === 0 && i % 5 === 0) {
            println("BatataQuente")
        }else if(i % 3 === 0){
            println("Batata")
        }else if (i % 5 === 0){
            println("Quente")
        }else{
            println(i)
        }

        i++
    }
}

fun listaImpares() {
    val numeros = (1..100).toList()
    val impares = numeros.filter { numero -> numero % 2 == 1 }
    println(impares)
}

fun listaDeCompras(){
    val precos = arrayOf(19.90, 45.00, 12.50, 8.30)
    val total = precos.sum()

    println("%05.2f".format(total))
}

fun calcularMaioresIdade(){
    val idades = arrayOf(19, 45, 12, 8 , 34 , 24 , 22 , 23 , 53)

    val result  = idades
        .filter { it > 18 }
        .average()

    println("Média: %.0f".format(result))
}

fun calcularFatorial() {
    val numeros = 5
    var result = 1

    for (numero in 1..numeros) {
        result *= numero
    }

    println(result)
}

fun exibirPessoa(){
        val pessoa = Pessoa()

    pessoa.cidade = "São Paulo"
    pessoa.idade = 25
    pessoa.nome = "Maria"

    println("${pessoa.nome} tem ${pessoa.idade} anos de idade e  mora em ${pessoa.cidade}")
}

fun exibirProdutoMaisCaro(){
    val produto = Objeto()

    val produto1 = Produto1()
    produto1.nome = "Bateria"
    produto1.preco = 20.0

    val produto2 = Produto2()
    produto2.nome = "Caneta"
    produto2.preco = 130.50

    val produto3 = Produto3()
    produto3.nome = "Mochila"
    produto3.preco = 90.25

    val maisCaro = listOf(produto1,produto2,produto3).maxByOrNull {it.preco}

    println("O produto mais caro é ${maisCaro?.nome} e o preço dele é ${maisCaro?.preco} ")
}

fun contaBancaria(){
    val conta = ContaBancaria()
    conta.nomeTitular = "Maxwillian"

    conta.sacarValor(50.5)
}

fun acrecimoGerente(){
    val gerente = Gerente()
    gerente.nomeFuncionario = "Maxwillian"

    gerente.aumento()
}

