package pe.laboratorio14.widgets

import android.os.Bundle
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class SavedActivity : ComponentActivity() {
    private val scope = MainScope()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        val store = DemoSavedStore(applicationContext)
        setContent {
            var saved by remember { mutableStateOf(store.isSaved()) }
            MaterialTheme {
                Column(Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Oportunidades guardadas", style = MaterialTheme.typography.headlineMedium)
                    Text("Ejemplo local inspirado en TuEmpuje; no usa datos de una cuenta.")
                    Text(if (saved) "Apoyo en librería · Arequipa" else "No tienes oportunidades de ejemplo guardadas.")
                    Button(onClick = {
                        saved = !saved
                        store.setSaved(saved)
                        val currentValue = saved
                        scope.launch {
                            val widget = SavedOpportunitiesWidget()
                            val ids = GlanceAppWidgetManager(applicationContext).getGlanceIds(SavedOpportunitiesWidget::class.java)
                            ids.forEach { id ->
                                updateAppWidgetState(applicationContext, id) { it[savedExampleKey] = currentValue }
                                widget.update(applicationContext, id)
                            }
                        }
                    }) { Text(if (saved) "Quitar de guardadas" else "Guardar ejemplo") }
                    Button(onClick = ::finish) { Text("Volver") }
                }
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}
