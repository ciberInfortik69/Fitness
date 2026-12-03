package cib.erpipa.fitness

import cib.erpipa.fitness.utils.CalculadoraIMC
import org.junit.Test
import org.junit.Assert.*

// Fecha: 2026-10-29
class CalculadoraIMCUnitTest {

    @Test
    fun calcularIMC_pes80Alcada200_retorna20() {
        // Arrange: prepara les dades
        val pes = 80.0
        val alcada = 200

        // Act: executa la funció
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert: comprova el resultat
        assertEquals(20.0, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_ValorsStandard() {
        val peso = 70.0
        val altura = 170
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaBaixa() {
        // Alçada baixa (ej. 140 cm) con peso normal (55.0 kg)
        val peso = 55.0
        val altura = 140
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(28.06, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaAlta() {
        // Alçada alta (ej. 200 cm) con peso de 80.0 kg
        val peso = 80.0
        val altura = 200
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(20.0, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_PesVariat() {
        // Peso variado (ej. 65.0 kg, 175 cm)
        val peso = 65.0
        val altura = 175
        val imc = CalculadoraIMC.calcularIMC(peso, altura)
        assertEquals(21.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_PesZero() {
        // Peso igual a cero
        assertEquals(0.0, CalculadoraIMC.calcularIMC(0.0, 170), 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaZeroOInvalida(){
        // Alçada cero o negativa
        assertEquals(0.0, CalculadoraIMC.calcularIMC(70.0, 0), 0.01)
        assertEquals(0.0, CalculadoraIMC.calcularIMC(70.0, -10), 0.01)
    }

    @Test
    fun testCalcularIMC_PesNegatiu(){
        // Peso negativo
        assertEquals(0.0, CalculadoraIMC.calcularIMC(-70.0, 170), 0.01)
    }

}
