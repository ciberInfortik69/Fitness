package cib.erpipa.fitness.ui.screen

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cib.erpipa.fitness.ui.component.MenuDesplegable
import cib.erpipa.fitness.ui.component.fechaPicker


@Composable
fun EditProfileScreen(
    nom: String,
    email: String,
    dataNacimiento: String,
    genero: String,
    peso: Double,
    altura: Int,
    objetivo: String,
    onGuardar: (String, String, String, String, Double, Int, String) -> Unit
) {

    var nomNou by rememberSaveable { mutableStateOf(nom) }
    var emailNou by rememberSaveable { mutableStateOf(email) }
    var dataNou by rememberSaveable { mutableStateOf(dataNacimiento) }
    var generoNou by rememberSaveable { mutableStateOf(genero) }
    var pesoNou by rememberSaveable { mutableStateOf(peso.toString()) }
    var alturaNou by rememberSaveable { mutableStateOf(altura.toString()) }
    var objetivoNou by rememberSaveable { mutableStateOf(objetivo) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painter = painterResource(id= R.drawable.ic_menu_myplaces),
                contentDescription = null,
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(Color.Blue)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Button(onClick = {}) { Text("Cambiar foto") }
                Button(onClick = {}) { Text("Eliminar foto") }
            }
        }

        Text("Datos Personales", modifier = Modifier.padding(horizontal = 26.dp))

        OutlinedTextField(
            value = nomNou,
            onValueChange = { nomNou = it },
            label = { Text("Nombre completo")},
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp)
        )
        OutlinedTextField(
            value = emailNou,
            onValueChange = { emailNou = it },
            label = { Text("Email")},
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp)
        )

        // Fecha
        fechaPicker(
            label = "Fecha de nacimiento",
            selectedDate = dataNou,
            onDateSelected = { dataNou = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp)
        )

        // Genero
        MenuDesplegable(
            label = "Genero",
            opcions = listOf("Hombre", "Mujer" , "Prefiero no decirlo"),
            valorSeleccionat = generoNou,
            onValorSeleccionat = { generoNou = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp)
        )

        Text("Datos Fisicos", modifier = Modifier.padding(horizontal = 26.dp))

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = pesoNou,
                onValueChange = { pesoNou = it },
                label = { Text("Peso")},
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = alturaNou,
                onValueChange = { alturaNou = it },
                label = { Text("Altura")},
                modifier = Modifier.weight(1f)
            )
        }

        MenuDesplegable(
            label = "Objetivo",
            opcions = listOf("Ganar musculo", "Perder peso"),
            valorSeleccionat = objetivoNou,
            onValorSeleccionat = { objetivoNou = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp)
        )

        Spacer(Modifier.size(8.dp))

        Button(
            onClick = {
                onGuardar(
                    nomNou,
                    emailNou,
                    dataNou,
                    generoNou,
                    pesoNou.toDoubleOrNull() ?: 0.0,
                    alturaNou.toIntOrNull() ?: 0,
                    objetivoNou
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 26.dp)
        ) {
            Text("Guardar")
        }

        Spacer(Modifier.size(16.dp))
    }
}
