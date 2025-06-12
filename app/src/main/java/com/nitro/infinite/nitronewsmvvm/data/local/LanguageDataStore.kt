package com.nitro.infinite.nitronewsmvvm.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.nitro.infinite.nitronewsmvvm.domain.model.Language
import kotlinx.coroutines.flow.first

class LanguageDataStore(private val context: Context) {
    private val Context.dataStore by preferencesDataStore(name = "settings")

    suspend fun saveLanguage(language: Language) {
        context.dataStore.edit { preferences ->
            preferences[LANGUAGE_KEY] = language.code
        }
    }

    suspend fun getLanguage(): Language {
        val preferences = context.dataStore.data.first()
        val code = preferences[LANGUAGE_KEY] ?: Language.ENGLISH.code
        return Language.entries.first { it.code == code }
    }

    companion object {
        private val LANGUAGE_KEY = stringPreferencesKey("language")
    }
}