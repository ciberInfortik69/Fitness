package cib.erpipa.fitness.ui.screen

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import cib.erpipa.fitness.data.WeightTracking
import cib.erpipa.fitness.ui.component.WeightTrackingItem
import cib.erpipa.fitness.ui.component.formatDate
import cib.erpipa.fitness.utils.CalculadoraIMC


@Composable
fun WeightTrackinScreen(peso: Double, pesoObjetivo: Double, altura: Int) {

    val TAG = "WeightTrackinScreen"

    val imc = CalculadoraIMC.calcularIMC(peso, altura)

    // Lista observable usando mutableStateListOf
    val listPes = remember { mutableStateListOf<WeightTracking>() }

    // Mantenemos el peso actual como Double (inicializado con el peso recibido)
    var _pesActual by remember { mutableStateOf(peso) }

    // Usamos un String para el campo de texto y evitar cierres forzosos al escribir o borrar
    var pesoText by remember { mutableStateOf("") }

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
                    Text("$_pesActual Kg")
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

        // OutlinedTextField conectado al estado de texto `pesoText`
        OutlinedTextField(
            label = { Text(text = "Nuevo Peso (kg)")},
            value = pesoText,
            onValueChange = { pesoText = it },
            modifier = Modifier.padding(8.dp).fillMaxWidth()
        )

        Button(
            onClick = {
            // Convertimos de forma segura a Double usando toDoubleOrNull() para evitar crasheos
            val nuevoPesoDouble = pesoText.toDoubleOrNull()
            if (nuevoPesoDouble != null) {

                _pesActual = nuevoPesoDouble

                val data = System.currentTimeMillis()

                val pesNou = _pesActual

                listPes.add(WeightTracking(pesNou, data))

                Log.i(TAG, "Array de pesos: $listPes")

                pesoText = "" // Limpiamos el campo de texto tras guardar

            }
        },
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

        LazyColumn(){
            items(listPes,
                key = { weightTracking -> weightTracking.data}){
                weightTracking -> WeightTrackingItem(weightTracking)
            }
        }

    }
}


@Preview(showBackground = true)
@Composable
fun TrackingScreenPreview(){
    WeightTrackinScreen(70.5, 80.0, 170)
}
