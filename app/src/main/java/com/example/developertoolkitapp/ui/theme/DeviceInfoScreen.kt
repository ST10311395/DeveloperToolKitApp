import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DeviceInfoScreen(
    onNavigateToNotes: () -> Unit
)
{
    val androidVersion = Build.VERSION.RELEASE
    val sdkLevel = Build.VERSION.SDK_INT
    val deviceModel = Build.MODEL
    val manufacturer = Build.MANUFACTURER

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Column {

            Text(
                text = "Device Information",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    InfoRow("Android Version", androidVersion)
                    InfoRow("SDK Level", sdkLevel.toString())
                    InfoRow("Device Model", "$manufacturer $deviceModel")
                }
            }
        }

        Button(
            onClick = onNavigateToNotes,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Go to Notes")
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
