package com.dragony.alisverislistesi

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.dragony.alisverislistesi.data.Settings

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val lang = Settings.language(this)
        if (lang.isNotBlank() && AppCompatDelegate.getApplicationLocales().isEmpty) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(lang))
        }
        ThemeHelper.applyNightMode(this)
    }
}
