package cib.erpipa.fitness

import cib.erpipa.fitness.utils.CalculadoraIMC
import org.junit.Test
import org.junit.Assert.*

// Fecha: 2026-10-29
class CalculadoraIMCUnitTest {

    @Test
    fun testCalcularIMC() {
        val peso = 70.0
        val altura = 170
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC2() {
        val peso = 10.0
        val altura = 170
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(3.46, imc, 0.01)
    }

    @Test
    fun testBajoPeso() {
        val imc = CalculadoraIMC.calcularIMC(45.0, 175)
        assertEquals(14.69, imc, 0.01)
    }

    @Test
    fun testSobrepeso() {
        val imc = CalculadoraIMC.calcularIMC(90.0, 170)
        assertEquals(31.14, imc, 0.01)
    }

    @Test
    fun testPesoNegativoOInvalidos() {
        assertEquals(0.0, CalculadoraIMC.calcularIMC(-70.0, 170), 0.01)
        assertEquals(0.0, CalculadoraIMC.calcularIMC(70.0, -170), 0.01)
    }
}
