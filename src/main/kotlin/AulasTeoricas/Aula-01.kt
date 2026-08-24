package AulasTeoricas

// Este é um comentário
/**
 * Este é outro comentário em bloco
 */

// ===================== TIPOS DE DADOS =====================

fun tipoDeDados() {
    // String
    val texto: String = "Bom dia, pessoal"
    println(texto)
    println(texto.length)
    println(texto.toUpperCase())
    println(texto.contains("pessoal"))
}

fun interpolacao() {
    val nome: String = "João"
    val idade = 25
    println("Bom dia $nome! logo logo você fará ${idade + 1}® anos!")
}

fun textoEmBloco() {
    val texto = """
        Texto escrito 
        em várias linhas
         para teste
    """
    println(texto)
}

fun char() {
    val letra: Char = 'j'
    println(letra)
}

fun boolean() {
    val bloqueado: Boolean = false
    println(bloqueado)
}

fun tipoInteiros() {
    val idade: Int = 27

    // Long
    val populacao: Long = 7000000000L               // o "L" avisa que é um número longo
    val populacaoUnderline: Long = 7_000_000_000L    // o "_" não é exibido, só facilita a leitura

    val peso: Float = 0.13153F
    val altura: Double = 0.352152525235235

    val x: Int = 10
    val y: Double = 2.5
    val resultado = x * y
    println(resultado)
}

// ===================== OPERADORES =====================

fun aritimeticos() {
    val a = 10
    val b = 3

    println(a + b)
    println(a - b)
    println(a * b)
    println(a / b)
    println(a * b)
}

// ===================== FUNÇÕES =====================

fun mandaSalve(nome: String = "mano") {
    println("Salve $nome!")
}

fun mensagemParabens(nome: String, idade: Int) {
    println("Parabens $nome pelos $idade anos de vida!")
}

fun soma1(a: Int, b: Int): Int {
    return a + b
}

fun soma2(a: Int, b: Int) = a + b

val soma3: (Int, Int) -> Int = { a, b -> a + b }

// ===================== ESTRUTURAS CONDICIONAIS (IF) =====================

fun vereficar() {
    val idade = 19

    if (idade >= 18) {
        println("Maior de Idade")
    } else {
        println("Menor de Idade")
    }
}

fun vereficar2() {
    val idade = 20

    /* val status = if(idade>=18){
        "Maior de Idade"+
        println("Teste")
    }else{
        "Menor de idade"
    }
    println(status)
    */

    print(if (idade >= 18) "Maior" else "Menor")
}

// ===================== ESTRUTURAS CONDICIONAIS (WHEN) =====================

fun estruturaWhile() {
    val dia = 5
    when (dia) {
        1 -> println("Domingo")
        2 -> println("Segunda")
        3 -> println("Terça")
        else -> println("Dia inválido")
    }

    val nota = 0
    when (nota) {
        9, 10 -> println("Exelente")
        7, 8 -> println("Bom")
        6 -> println("Regular")
        else -> println("Reprovado")
    }
}

fun estruturaWhile2() {
    val dia = 3

    val nomeDia = when (dia) {
        1 -> println("Domingo")
        2 -> println("Segunda")
        3 -> println("Terça")
        else -> println("Outro dia")
    }

    val nota = 4
    when {
        nota >= 9 -> println("Exelente")
        nota >= 6 -> println("Regular")
        else -> println("Reprovado")
    }
}

// ===================== NULL SAFETY =====================

fun testeNull() {
    //var nome:String = "joao"
    // nome = null // valor inválido pois o tipo de classe não recebe nulo
    var nome: String? = "joao"
    nome = null

    if (nome != null) {
        println(nome.length)
    }

    println(nome?.length)
}

// ===================== MAIN =====================

fun arrays(){
    var numeros = arrayOf(1,2,2)

    //print(numeros[0]) // 1

    numeros[1] = 50
    println(numeros[1])

    // numeros[2] = "Joao" // type mismatch
    // println(numeros[3]) // não funciona (index out of bounds)

    var frutas = listOf("Banana","Maçã","Laranja")
    println(frutas[0])
    // frutas.add("Limão")n // Não funcona
    // frutas.remove(2) // não funciona

    println(frutas.size)
    println(frutas.first())
    println(frutas.last())
    println(frutas.contains("Maçã"))

    var carros = mutableListOf("Corsa","Celta")
    println(carros.size)
    println(carros.last())
    println(carros.add("Fusca"))
    println(carros.last())

    val cores = setOf("Azul","Verde","Azul")
    println(cores)
    //cores.add("Amarelo") //Não Funciona
    //cores.remove("Verde") //Não Funciona

    val cores2 = mutableListOf("Azul","Verde","Azul")
    cores2.add("Amarelo")
    cores2.add("Azul")
    cores2.remove("Verde")
    println(cores)

    val pessoas = mapOf(
        "Joao" to 25,
        "Maria" to 26
    )

    println(pessoas["Joao"]) //25
    println(pessoas["Pedro"]) // null
    // pessoas["Maria"] = 27 // Não funciona

    val produtos = mutableMapOf(
        "pc" to "computador",
        "cl" to "celular"
    )

    println(produtos["pc"])
    produtos["ms"]= "mouse"
    produtos.remove("pc")
    println(produtos)



}

fun estruturaDeRep(){
    var i = 0 // serve como contador
    while (i < 10){

        i++
    }

    for ( i in 1 .. 5){
        println(i)
    }

    val carros = listOf("corsa","celta","fusca")
    for (carro in carros){
        println(carro)
    }

    for (indice in carros.indices){
        println(indice)
    }

    for ((indice,carro) in carros.withIndex()){
        println("0 $carro está na posição $indice")
    }

    val idade = 15

    when (idade){
        in 0 .. 12 -> println("criança")
        in 13 .. 17 -> println("Adolecente")
        in 18 .. 59 -> println("Adulto")
        else -> println("Todos")
    }
}