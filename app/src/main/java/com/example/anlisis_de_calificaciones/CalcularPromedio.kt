package com.example.anlisis_de_calificaciones

class CalcularPromedio {
    private val calificaciones = mutableListOf<Float>()

    fun agregarCalificacion(calificacion: Float) {
        calificaciones.add(calificacion)
    }
    fun calcularPromedio(): Float {
        return if (calificaciones.isNotEmpty()) {
            calificaciones.average().toFloat()
        } else {
            0.0f
        }
    }
    fun contarAprobadas(): Int {
        return calificaciones.count { it >= 7.0f }
    }
    fun contarReprobadas(): Int {
        return calificaciones.count { it < 7.0f }
    }

    fun obtenerCalificacionMaxima(): Float {
        return calificaciones.maxOrNull() ?: 0.0f
    }

    fun obtenerCalificacionMinima(): Float {
        return calificaciones.minOrNull() ?: 0.0f
    }
    fun tieneCalificaciones(): Boolean {
        return calificaciones.isNotEmpty()
    }
}