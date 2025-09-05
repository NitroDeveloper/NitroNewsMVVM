package com.nitro.infinite.nitronewsmvvm.presentation.screen.profile

import com.nitro.infinite.nitronewsmvvm.domain.model.Profile

sealed class ProfileEvent {
    data class UpsertProfile(val profile: Profile) : ProfileEvent()
    data class UpdateImageProfile(val imageUri: String) : ProfileEvent()
}