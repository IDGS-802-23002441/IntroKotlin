fun main(){
    val alturas = FloatArray(5)
    var suma = 0f
    
    for(i in 0..alturas.size-1){
        print("Ingrese la altura:")
        alturas[i] = readln().toFloat()
        suma += alturas[i]
    }
    
    val promedio = suma / alturas.size
    println("Altura promedio: $promedio")
    
    var altos = 0
    var bajos = 0 // Corregido: 'var' en lugar de 'val' para permitir el incremento
    
    for(i in 0..alturas.size-1) { // Añadida llave de apertura del for
        if(alturas[i] > promedio){
            altos++
        } else { // Corregido: Estructura del if-else cerrada y alineada correctamente
            bajos++
        }
    }
    
    println("cantidad de personas mas altas que el promeido: $altos")
    println("cantidad de personas mas bajas que el promedio: $bajos")
}