package AulasTeoricas

fun filter(){
    val numeros = (1 .. 10).toList()
    val pares = numeros.filter { numero ->
        numero % 2 == 0
    }
    println(pares)
}

fun filterReduzido1(){
    val numeros = (1 .. 10).toList()
    val pares = numeros.filter { it % 2 == 0 }
    println(pares)
}

fun map(){
    val numeros = (1 .. 10).toList()
    val dobro = numeros.map { numero -> numero * 2 }
    println(dobro)
}

fun reduce(){
    val numeros = (1 .. 5).toList()

    val soma = numeros.reduce(){acumulador,numero->
        acumulador + numero
    }
    println(soma)
}

// Funções de encadeamento de operações

fun encadeamentoDeOperacoes() {
    val numeros = (1..5).toList()

    val result = numeros
        .filter { it % 2 == 0 }
        .map { it * 2 }
        .reduce { acc, n -> acc + n }
    println(result)
}