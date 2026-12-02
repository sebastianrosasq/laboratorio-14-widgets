package pe.laboratorio14.widgets

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.action.actionStartActivity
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
        provideContent { GlanceTheme { WidgetContent(context) } }
    }
}

@Composable
private fun WidgetContent(context: Context) {
    Column(
        modifier = GlanceModifier.fillMaxSize().background(GlanceTheme.colors.background),
        verticalAlignment = Alignment.Vertical.Top,
        horizontalAlignment = Alignment.Horizontal.CenterHorizontally,
    ) {
        Text("¿A dónde quieres dirigirte?", modifier = GlanceModifier.padding(12.dp))
        Row(horizontalAlignment = Alignment.Horizontal.CenterHorizontally) {
            Button("Página principal", onClick = actionStartActivity(
                Intent(context, MainActivity::class.java).setAction("pe.laboratorio14.widgets.HOME")
            ))
            Button("Otra vista", onClick = actionStartActivity(
                Intent(context, DetailsActivity::class.java).setAction("pe.laboratorio14.widgets.DETAILS")
            ))
        }
    }
}
