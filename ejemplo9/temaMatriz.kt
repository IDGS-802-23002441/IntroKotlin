/*

---suma de dos matrices 3x3 en kotlin---
Crear un programa que permita al usuario ingresar por teclado los valores de
dos matrices de tamaño 3x3 y posteriormente realiza la suma de ambas matrices,
mostrando el resultado en pantalla.

---explicacion del programa---
Se crean tres matrices:
o matriz 1 para almacenar la primera matriz.
o matriz2 para almacenar la segunda matriz.
o resultado para guardar la suma
*/

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val tamaño = 3
    
    // Inicialización de las tres matrices
    val matriz1 = Array(tamaño) { IntArray(tamaño) }
    val matriz2 = Array(tamaño) { IntArray(tamaño) }
    val resultado = Array(tamaño) { IntArray(tamaño) }

    println("--- Ingreso de datos para la Matriz 1 ---")
    for (i in matriz1.indices) {
        for (j in matriz1[i].indices) {
            print("Matriz1[$i][$j]: ")
            matriz1[i][j] = scanner.nextInt()
        }
    }

    println("\n--- Ingreso de datos para la Matriz 2 ---")
    for (i in matriz2.indices) {
        for (j in matriz2[i].indices) {
            print("Matriz2[$i][$j]: ")
            matriz2[i][j] = scanner.nextInt()
        }
    }

    // Lógica de suma
    for (i in resultado.indices) {
        for (j in resultado[i].indices) {
            resultado[i][j] = matriz1[i][j] + matriz2[i][j]
        }
    }

    // Impresión del resultado
    println("\n--- Matriz Resultado de la Suma ---")
    for (i in resultado.indices) {
        for (j in resultado[i].indices) {
            print("${resultado[i][j]}\t")
        }
        println() // Salto de línea por fila
    }
}