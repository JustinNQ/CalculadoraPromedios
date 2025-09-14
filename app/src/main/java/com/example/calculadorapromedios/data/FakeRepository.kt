package com.example.calculadorapromedios.data

class FakeRepository {
    fun guardarPromedio(promedio: Double): String {
        return "Promedio guardado correctamente: ${String.format("%.2f", promedio)}"
    }
}
