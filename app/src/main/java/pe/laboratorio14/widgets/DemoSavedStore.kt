package pe.laboratorio14.widgets

import android.content.Context

/** Datos locales de ejemplo para el laboratorio; no están conectados a TuEmpuje. */
class DemoSavedStore(context: Context) {
    private val preferences = context.getSharedPreferences("saved_demo", Context.MODE_PRIVATE)

    fun isSaved(): Boolean = preferences.getBoolean("bookshop_saved", true)

    fun setSaved(saved: Boolean) {
        preferences.edit().putBoolean("bookshop_saved", saved).apply()
    }
}
