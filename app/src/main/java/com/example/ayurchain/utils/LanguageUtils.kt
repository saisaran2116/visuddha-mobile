package com.example.ayurchain.utils

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.*

object LanguageUtils {
    const val ENGLISH = "en"
    const val HINDI = "hi"
    
    fun setAppLanguage(context: Context, languageCode: String) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        
        context.resources.updateConfiguration(config, context.resources.displayMetrics)
    }
    
    fun getCurrentLanguage(context: Context): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            context.resources.configuration.locales[0].language
        } else {
            @Suppress("DEPRECATION")
            context.resources.configuration.locale.language
        }
    }
    
    fun getLanguageDisplayName(languageCode: String): String {
        return when (languageCode) {
            ENGLISH -> "English"
            HINDI -> "हिंदी"
            else -> "English"
        }
    }
}
