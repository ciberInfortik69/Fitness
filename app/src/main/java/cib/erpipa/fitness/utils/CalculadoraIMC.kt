package cib.erpipa.fitness.utils

import kotlin.math.round

class CalculadoraIMC {

    companion object {
        /**
         * Calcula el IMC (Índice de Masa Corporal)
         * Fecha: 2026-10-29
         */
        fun calcularIMC(peso: Double, altura: Int): Double {
            if (altura <= 0 || peso <= 0) return 0.0
            val alturaMetros = altura.toDouble() / 100
            val imc = peso / (alturaMetros * alturaMetros)
            return round(imc * 100) / 100
        }
    }
}
