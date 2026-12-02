package pe.laboratorio14.widgets

import android.os.Bundle
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent { MaterialTheme { HomeScreen { startActivity(Intent(this, SavedActivity::class.java)) } } }
    }
}

@Composable
private fun HomeScreen(onSaved: () -> Unit) {
    Column(Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Laboratorio 14", style = MaterialTheme.typography.headlineMedium)
        Text("Widgets con Jetpack Glance", style = MaterialTheme.typography.titleMedium)
        Text("Añade el widget guiado o el de oportunidades guardadas desde la pantalla de inicio.")
        Text("El widget de oportunidades utiliza información de ejemplo guardada en este dispositivo.")
        Button(onClick = onSaved) { Text("Abrir ejemplo de guardadas") }
    }
}
