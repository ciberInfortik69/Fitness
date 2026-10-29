package cib.erpipa.fitness.ui.screen

import android.R.attr.fontWeight
import android.icu.util.Calendar
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import cib.erpipa.fitness.R
import org.intellij.lang.annotations.JdkConstants


@Composable
fun ProfileScreen (
    nom: String,
    email: String,
    dataNacimiento: String,
    genero: String,
    peso: Double,
    altura: Int,
    objetivo: String,
    OnEditar: () -> Unit
)
{
    Column(
        modifier = Modifier
            .fillMaxWidth()
       // horizontalAlignment = Alignment.CenterHorizontally
    ) {// caixa de foto y nombre
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Image(painter = painterResource(id= android.R.drawable.ic_menu_myplaces), contentDescription = null,
                    modifier = Modifier.size(54.dp).padding(5.dp)
                        .clip(CircleShape)
                        .background(Color.Blue)
            )
            Text(nom,
                    modifier = Modifier.padding(5.dp), fontWeight = FontWeight.Bold
                )
            Text(email,
                    modifier = Modifier.padding(5.dp),
                )
        }

        Spacer(Modifier.padding(6.dp))

        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ){
                // datos Caja :D
                Column(Modifier.padding(6.dp)) {
                    Text("Edad:")
                    val anyos: Int = try {
                        val birthYear = dataNacimiento.split("/")[2].toInt()
                        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
                        currentYear - birthYear
                    } catch (_: Exception) {
                        0
                    }
                    Text(anyos.toString(), fontWeight = FontWeight.Bold)
                }
                Column(Modifier.padding(6.dp)) {
                    Text("Genero:")
                    Text(genero, fontWeight = FontWeight.Bold)
                }
                Column(Modifier.padding(6.dp)) {
                    Text("Altura:")
                    Text("$altura cm", fontWeight = FontWeight.Bold)
                }
                Column(Modifier.padding(6.dp)) {
                    Text("Peso:")
                    Text("$peso Kg", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(Modifier.padding(6.dp))

        Card(
            modifier = Modifier
                .padding(6.dp)
                .fillMaxWidth()
                .padding(horizontal = 26.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Objetivo:")
                Text(objetivo, fontWeight = FontWeight.Bold)
            }
        }
    }

    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.End) {
        Image(painter = painterResource(id= android.R.drawable.ic_menu_edit),
            contentDescription = null,
            modifier = Modifier
                .size(54.dp).clickable(onClick = OnEditar)

        )
    }

}
