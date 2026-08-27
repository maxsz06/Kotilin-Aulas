package Exercicios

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