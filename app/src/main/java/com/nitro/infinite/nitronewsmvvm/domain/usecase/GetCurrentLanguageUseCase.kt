package com.nitro.infinite.nitronewsmvvm.domain.usecase

import com.nitro.infinite.nitronewsmvvm.domain.model.Language
import com.nitro.infinite.nitronewsmvvm.domain.repository.LanguageRepository
import javax.inject.Inject

class GetCurrentLanguageUseCase @Inject constructor(
    private val repository: LanguageRepository
) {
    suspend operator fun invoke(): Language = repository.getCurrentLanguage()
}