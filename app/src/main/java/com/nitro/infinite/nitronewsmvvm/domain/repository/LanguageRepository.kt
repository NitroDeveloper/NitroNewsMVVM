package com.nitro.infinite.nitronewsmvvm.domain.repository

import com.nitro.infinite.nitronewsmvvm.domain.model.Language

interface LanguageRepository {
    suspend fun getCurrentLanguage(): Language
    suspend fun setLanguage(language: Language)
}