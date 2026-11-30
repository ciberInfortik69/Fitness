package cib.erpipa.fitness.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cib.erpipa.fitness.data.WeightTracking
import cib.erpipa.fitness.ui.theme.FitnessTheme


@Composable
fun WeightTrackingItem(item: WeightTracking) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Formateamos el timestamp (Long) a "dd/MM/yyyy" usando la función formatDate
        Text(formatDate(item.data))

        Text("${item.pes} Kg")
    }

}


@Preview
@Composable
fun WeightTrackingItemPreview(){
    val data = System.currentTimeMillis()
    val pes = 70.5
    val item = WeightTracking(pes, data)

    FitnessTheme{
        WeightTrackingItem(item)
    }

}
