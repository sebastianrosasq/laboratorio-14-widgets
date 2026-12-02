package pe.laboratorio14.widgets

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text

class SimpleWidgetContent : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent { GlanceTheme { WidgetContent() } }
    }
}

@Composable
private fun WidgetContent() {
    Column(
        modifier = GlanceModifier.fillMaxSize().background(GlanceTheme.colors.background),
        verticalAlignment = Alignment.Vertical.Top,
        horizontalAlignment = Alignment.Horizontal.CenterHorizontally,
    ) {
        Text("¿A dónde quieres dirigirte?", modifier = GlanceModifier.padding(12.dp))
        Row(horizontalAlignment = Alignment.Horizontal.CenterHorizontally) {
            Button("Página principal", onClick = actionStartActivity<MainActivity>())
            Button("Otra vista", onClick = actionStartActivity<DetailsActivity>())
        }
    }
}
