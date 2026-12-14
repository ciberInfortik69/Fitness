package cib.erpipa.fitness

import cib.erpipa.fitness.utils.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCUnitTest {

    @Test
    fun testCalcularIMC_pesoYAlturaNormales_retornaIMCCorrecto() {
        val peso = 70.0
        val altura = 170
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_bajoPeso_retornaIMCCorrecto() {
        val peso = 45.0
        val altura = 175
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(14.69, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_pesoNormal_retornaIMCCorrecto() {
        val peso = 68.0
        val altura = 175
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(22.20, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_sobrepeso_retornaIMCCorrecto() {
        val peso = 80.0
        val altura = 175
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(26.12, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_obesidad_retornaIMCCorrecto() {
        val peso = 100.0
        val altura = 170
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(34.60, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_alturaCero_retornaCero() {
        val imc = CalculadoraIMC.calcularIMC(70.0, 0)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun testCalcularIMC_pesoCero_retornaCero() {
        val imc = CalculadoraIMC.calcularIMC(0.0, 170)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun testCalcularIMC_pesoOAlturaNegativos_retornaCero() {
        assertEquals(0.0, CalculadoraIMC.calcularIMC(-70.0, 170), 0.0)
        assertEquals(0.0, CalculadoraIMC.calcularIMC(70.0, -170), 0.0)
        assertEquals(0.0, CalculadoraIMC.calcularIMC(-70.0, -170), 0.0)
    }

    @Test
    fun testCalcularIMC_redondeoDosDecimales() {
        val imc = CalculadoraIMC.calcularIMC(70.5, 170)
        assertEquals(24.39, imc, 0.001)
    }
}
