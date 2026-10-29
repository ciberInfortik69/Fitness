package cib.erpipa.fitness.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import cib.erpipa.fitness.utils.CalculadoraIMC


@Composable
fun WeightTrackinScreen(peso: Double, pesoObjetivo: Double, altura: Int) {

    val imc = CalculadoraIMC.calcularIMC(peso, altura)

    var listPes = mutableListOf<Double>()

    var pesNou: Double by remember { mutableStateOf(0.0) }

    var _pesActual: Double by remember { mutableStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Peso Actual")
                    Text("$peso Kg")
                }
            }

            Card(
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Peso Objetivo")
                    Text("$pesoObjetivo Kg")
                }
            }

            Card(
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("IMC")
                    Text("$imc")
                }
            }
        }

        Spacer(Modifier.padding(6.dp))

        Text(
            text = "Registar nuevo peso",
            Modifier.padding(top = 16.dp, bottom = 8.dp)
        )

        OutlinedTextField(
            label = { Text(text = "Nuevo Peso(kg)")},
            onValueChange = { _pesActual = it.toDouble() },
            value = _pesActual.toString(),
            modifier = Modifier.padding(8.dp).fillMaxWidth()
            )

        Button(onClick = {},
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text(text = "Guardar Peso")
        }

        Text(
            text = "Evolucion",
            Modifier.padding(top = 16.dp)
        )

        Card(
            modifier = Modifier.padding(8.dp)
        ) {
            Box(modifier = Modifier.fillMaxWidth().height(150.dp))
        }

        Text(
            text = "Ultimos Registros",
            Modifier.padding(top = 16.dp)
        )

    }
}


@Preview(showBackground = true)
@Composable
fun TrackingScreenPreview(){
    WeightTrackinScreen(70.5, 80.0, 170)
}