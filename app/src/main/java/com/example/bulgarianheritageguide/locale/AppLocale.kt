package com.example.bulgarianheritageguide.locale

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.example.bulgarianheritageguide.HeritageApplication
import java.util.Locale

object AppLocale {
    private const val PREFS = "heritage_prefs"
    private const val KEY_LOCALE = "app_locale_tag"

    const val TAG_BG = "bg"
    const val TAG_EN = "en"

    fun applyPersistedLocales(app: Application) {
        val tag = app.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_LOCALE, TAG_BG) ?: TAG_BG
        applyTag(tag)
    }

    fun currentTag(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_LOCALE, TAG_BG) ?: TAG_BG

    /**
     * Context whose [Configuration] matches persisted app locale.
     * Use for [Context.getString] right after [setLocale] when the activity may not yet apply overrides.
     */
    fun contextMatchingPersistedLocale(base: Context): Context {
        val tag = currentTag(base)
        val locale = Locale.forLanguageTag(if (tag == TAG_EN) "en" else "bg")
        val configuration = Configuration(base.resources.configuration)
        configuration.setLocale(locale)
        return base.createConfigurationContext(configuration)
    }

    fun setLocale(context: Context, languageTag: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LOCALE, languageTag)
            .apply()
        applyTag(languageTag)
        (context.applicationContext as? HeritageApplication)?.bumpLocaleRevision()
    }

    private fun applyTag(tag: String) {
        val locales = when (tag) {
            TAG_EN -> LocaleListCompat.forLanguageTags("en")
            else -> LocaleListCompat.forLanguageTags("bg")
        }
        AppCompatDelegate.setApplicationLocales(locales)
    }
}
