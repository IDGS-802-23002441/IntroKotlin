/*
Una batería comienza con 0% de carga. Un cargador añade 15% cada minuto.
Se debe detener el ciclo cuando la varga llegue o supere el 100
*/


fun main(){
    var bat = 0
    var car = 15
    do{
        bat += car
        println(bat)
    }while(bat<100)
}