/*
Un controlador PLC bloquea el acceso tras 3 intentos
fallidos de ingresar una clave de seguridad
*/

fun main(){
    val clave = 123
    val x = 0
    do{
        println("ingrese la clave de seguridad")
        var iclave = readln().toInt()
    }while(iclave != clave)
    
}