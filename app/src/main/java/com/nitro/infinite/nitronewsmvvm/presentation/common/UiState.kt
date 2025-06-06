package com.nitro.infinite.nitronewsmvvm.presentation.common

sealed class UiState {
    object Loading : UiState()
    object Success : UiState()
    data class Error(val message: String) : UiState()
}