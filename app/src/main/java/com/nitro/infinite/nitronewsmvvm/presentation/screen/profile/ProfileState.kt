package com.nitro.infinite.nitronewsmvvm.presentation.screen.profile

import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import com.nitro.infinite.nitronewsmvvm.presentation.components.UiState

data class ProfileState(
    val status: UiState = UiState.Loading,
    val profile: Profile? = null
)
