package com.nitro.infinite.nitronewsmvvm.presentation.screen.language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nitro.infinite.nitronewsmvvm.domain.model.Language
import com.nitro.infinite.nitronewsmvvm.domain.usecase.GetCurrentLanguageUseCase
import com.nitro.infinite.nitronewsmvvm.domain.usecase.SetLanguageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor(
    private val getCurrentLanguageUseCase: GetCurrentLanguageUseCase,
    private val setLanguageUseCase: SetLanguageUseCase
) : ViewModel() {

    private val _language = MutableStateFlow(Language.ENGLISH)
    val language = _language.asStateFlow()

    init {
        viewModelScope.launch {
            _language.value = getCurrentLanguageUseCase()
        }
    }

    fun setLanguage(language: Language) {
        viewModelScope.launch {
            setLanguageUseCase(language)
            _language.value = language
        }
    }
}
