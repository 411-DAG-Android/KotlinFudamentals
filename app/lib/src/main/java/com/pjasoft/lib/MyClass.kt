package com.pjasoft.lib

import com.sun.jdi.IntegerValue

fun main() {
    //crea un eprograma que tenga un precio de comida y un pocentaje de propina
    // e imprimir cuanto es el total a pagar

    println("hola mundo")

    //1
    val price: Double = 150.0
    val perentage: Double = 0.10
    val tip: Double = price * perentage
    val total: Double = price + tip

    println("el costo de la comida es: $$total")

    //2

    //el portero de la discoteca verifica que una persoan pueda entrar
    //en la disco solo si es mayor de edad


    for(i in 1 .. 10){
        println(i)
    }

    for(i in 10 downTo   1){
        println(i)
    }

    for(i in 100 downTo   0 step 10){
        println(i)
    }

    val input = readlnOrNull()
    val age = input?.toIntOrNull()
   when(age){
       null -> println("ingresa un numero valido, mediocre")
       in 18 .. Integer.MAX_VALUE -> println("entrale")
       else -> println("no puedes pasar")
   }

    var counter : Int = 12
    while (counter<20){
        println("el contador es menos que 20")
        counter++
    }


    do{
        println("el contador vale menos que 30")
        counter++
    }
        while (counter<30)

    val input1 = readlnOrNull()
    val num = input1?.toIntOrNull()
    num
}

//xojjhhj