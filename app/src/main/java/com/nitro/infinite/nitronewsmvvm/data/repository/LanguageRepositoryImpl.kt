package com.nitro.infinite.nitronewsmvvm.data.repository

import com.nitro.infinite.nitronewsmvvm.data.local.LanguageDataStore
import com.nitro.infinite.nitronewsmvvm.domain.model.Language
import com.nitro.infinite.nitronewsmvvm.domain.repository.LanguageRepository

class LanguageRepositoryImpl(
    private val dataStore: LanguageDataStore
) : LanguageRepository {
    override suspend fun getCurrentLanguage(): Language = dataStore.getLanguage()
    override suspend fun setLanguage(language: Language) = dataStore.saveLanguage(language)
}