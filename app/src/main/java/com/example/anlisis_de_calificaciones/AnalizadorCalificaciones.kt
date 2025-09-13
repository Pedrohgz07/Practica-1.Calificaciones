package com.example.anlisis_de_calificaciones

fun main() {

    val analizador = CalcularPromedio()

    println("\nPor favor, ingresa 7 calificaciones:")

    for (i in 1..7) {
        var calificacionValida = false

        while (!calificacionValida) {
            try {
                print("Calificacion $i: ")
                val calificacion = readln().toFloat()

                if (calificacion in 0.0f..10.0f) {
                    analizador.agregarCalificacion(calificacion)
                    calificacionValida = true
                } else {
                    println(" Error. La calificación debe estar entre 0 y 10. Intenta nuevamente.")
                }
            } catch (e: NumberFormatException) {
                println(" Error. Por favor ingresa un número válido. Intenta nuevamente.")
            }
        }
    }
    if (analizador.tieneCalificaciones()) {
        println("Promedio final: ${"%.2f".format(analizador.calcularPromedio())}")
        println("Materias aprobadas: ${analizador.contarAprobadas()}")
        println("Materias reprobadas: ${analizador.contarReprobadas()}")
        println("Calificacion mas alta: ${analizador.obtenerCalificacionMaxima()}")
        println("Calificacion mas baja: ${analizador.obtenerCalificacionMinima()}")
    } else {
        println("No se ingresaron calificaciones para analizar.")
    }

}