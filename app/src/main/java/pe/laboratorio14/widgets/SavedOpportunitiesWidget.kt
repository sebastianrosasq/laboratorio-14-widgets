package pe.laboratorio14.widgets

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.color.ColorProvider
import androidx.glance.currentState

val savedExampleKey = booleanPreferencesKey("saved_example")

private fun widgetColor(color: Color) = ColorProvider(day = color, night = color)

class SavedOpportunitiesWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val saved = DemoSavedStore(context).isSaved()
        provideContent {
            val preferences = currentState<Preferences>()
            SavedWidgetContent(preferences[savedExampleKey] ?: saved)
        }
    }
}

@Composable
private fun SavedWidgetContent(saved: Boolean) {
    Column(
        modifier = GlanceModifier.fillMaxSize()
            .background(widgetColor(Color(0xFF12352F)))
            .padding(16.dp),
        verticalAlignment = Alignment.Vertical.CenterVertically,
        horizontalAlignment = Alignment.Horizontal.Start,
    ) {
        Text(
            "TUEMPUJE · GUARDADAS",
            style = TextStyle(
                color = widgetColor(Color(0xFF8AD5C9)),
                fontWeight = FontWeight.Bold,
            ),
        )
        Text(
            if (saved) "Apoyo en librería · Arequipa" else "Sin oportunidades guardadas",
            style = TextStyle(color = widgetColor(Color.White)),
            maxLines = 2,
        )
        Text(
            "Ejemplo de laboratorio",
            style = TextStyle(color = widgetColor(Color(0xFFB7D9D1))),
        )
        Button("Ver guardadas", onClick = actionStartActivity<SavedActivity>())
    }
}

class SavedOpportunitiesWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = SavedOpportunitiesWidget()
}
