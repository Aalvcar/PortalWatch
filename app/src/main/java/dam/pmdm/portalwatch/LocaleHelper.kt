package dam.pmdm.portalwatch

import android.content.Context
import java.util.Locale

object LocaleHelper {

    fun applyLocale(context: Context) {
        val prefs = context.getSharedPreferences("settings", 0)
        val lang = prefs.getString("language", "es") ?: "es"

        val locale = Locale(lang)
        Locale.setDefault(locale)

        val config = context.resources.configuration
        config.setLocale(locale)

        context.resources.updateConfiguration(
            config,
            context.resources.displayMetrics
        )
    }
}
