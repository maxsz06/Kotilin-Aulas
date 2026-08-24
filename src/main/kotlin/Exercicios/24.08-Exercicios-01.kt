package Exercicios

fun iniciarExercicios(){
    parOuImpar()
}

fun parOuImpar() {
    val numero = 50
    var i = 0

    while (i < numero) {
        println(if (i % 2 == 0) " $i Par" else "$i Impar")
        i++
    }
}

fun variavelNumerica(){
    val numero = 0

    if (numero > 0){
        println("Positivo")
    }else if(numero < 0){
        println("Negativo")
    }else{
        println("Zero")
    }
}

fun variavelCrianca(){
    val crianca = 79

    when(crianca){
        in 0 .. 12 -> println("criança")
        in 13 .. 17 -> println("Adolecente")
        in 18 .. 59 -> println("Adulto")
        else -> println("Idoso")
    }
}

fun valTabuada (){
    var i = 1
    val numero = 5

    while (i <= 10){
        val resultado = numero * i
        println("O resultado de $numero * $i é $resultado")
        i++
    }
}

fun somarNumeroArrys(){
    var numeros = arrayOf(5,5,5,5,5,5,5,5,5,5)
    val total = numeros.sum()
    println(total)
}

fun encontrarNumeroMaiorArray() {
    val numeros = arrayOf(5, 67, 345, 53, 24, 77, 63, 42, 54, 75)

    var maior = numeros[0]

    for (numero in numeros) {
        if (numero > maior) {
            maior = numero
        }
    }

    println("O maior número é $maior")
}

fun contagemRegrassiva(){

    val numero = 10
    var i = 0
    while (i < numero){
        var contagem = numero - i
        println(contagem)
        i++
    }
    println("Finalizado")
}

fun calculoNumPares() {
    val numeros = (1..10).toList()
    val pares = numeros.filter { numero ->
        numero % 2 == 0
    }
    println(pares.sum())
}

fun dobroNumero(numero: Int) {
    println(numero * 2)
}

fun calcularMedia(){
    val nota3 = 10
    val nota2 = 5.7
    val nota1 = 2.2
    var media = nota1+nota2+nota3/3

    println(media)
}

fun converterTemperatura(){
    val celcius:Float = 34.5f
    val formulaFahrenheit = (celcius * 9/5) + 32
    println(formulaFahrenheit)
}
