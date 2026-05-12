
/*
Un programa solicita al usuario ingresar el diámetro de una tubería.
No se permiten valores negativos o cero.
El programa deve pedir el dato repetidamente haste que el usuario ingrese un valor válido.
*/

fun main(){
    var dm = 0
    do{
        println("Ingresa el valor del diámetro")
        var dm = readln().toInt()
    }while(dm <= 0)
}