import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.antonio.blanca_duarte_antonio_aplicaciones.activities.WebViewActivity

@Composable
fun Ejercicio1Screen() {
    var urlText by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = urlText,
            onValueChange = { urlText = it },
            label = { Text("Introduce una URL") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                abrirNavegadorExterno(context, urlText)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Abrir en Navegador Externo")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                abrirActividadWebView(context, urlText)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Abrir en WebView (Nueva ventana)")
        }
    }
}

fun abrirNavegadorExterno(context: Context, url: String) {
    val finalUrl = if (!url.startsWith("http")) "https://$url" else url

    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(finalUrl))
    context.startActivity(intent)
}

fun abrirActividadWebView(context: Context, url: String) {
    val finalUrl = if (!url.startsWith("http")) "https://$url" else url

    val intent = Intent(context, WebViewActivity::class.java)
    intent.putExtra("url_website", finalUrl)
    context.startActivity(intent)
}