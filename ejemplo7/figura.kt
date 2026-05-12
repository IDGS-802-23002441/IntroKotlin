/*
Crear un programa que permita calcular el área de 4 figuras,
mostrara un mený para elegir la figura a calcular el área, pedirá
los valores necesarios y mostrara el resultado, a continuación,
mostrara nuevamente el menú termina al elegir opción 5,
cada figura debe estar separada en una fun diferente
*/

import kotlin.math.pow

fun mostrarMayor(v1: Int, v2: Int, v3: Int){
    print("Mayor:")
    if (v1 > v2 && v1 > v3)
        print(v1)
    else
        if (v2 > v3)
            print(v2)
        else
            print(v3)
}

fun retornarMayor2(v2: Int, v2: Int): Int{
    if (v1 > v2)
        return v1
    else
        return v2
}

fun limpiarPantalla(){
    ProcessBuilder("cmd", "/c","cls")
        .inheritIO()
        .start()
        .waitFor()
}

fun main(){
    limpiarPantalla()
    print("Ingrese primer valor:")
    val valor1 = readln().toInt()
    print("Ingrese segundo valor:")
    val valor2 = readln().toInt()
    print("Ingrese tercer valor:")
    val valor3 = readln().toInt()

    println(String.format("%.2f",3.141698))
    
    mostrarMayor(valor1, valor2, valor3)
}