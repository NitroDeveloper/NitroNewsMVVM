package com.nitro.infinite.nitronewsmvvm.presentation.screen.profile

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nitro.infinite.nitronewsmvvm.domain.model.Profile
import com.nitro.infinite.nitronewsmvvm.domain.usecase.GetLocalProfileUseCase
import com.nitro.infinite.nitronewsmvvm.domain.usecase.UpdateImageProfileUseCase
import com.nitro.infinite.nitronewsmvvm.domain.usecase.UpsertLocalProfileUseCase
import com.nitro.infinite.nitronewsmvvm.presentation.components.UIComponent
import com.nitro.infinite.nitronewsmvvm.presentation.components.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getLocalProfileUseCase: GetLocalProfileUseCase,
    private val upsertLocalProfileUseCase: UpsertLocalProfileUseCase,
    private val updateImageProfileUseCase: UpdateImageProfileUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<UIComponent>()
    val effect = _effect.asSharedFlow()

    init {
        getLocalProfile()
    }

    fun onEvent(event: ProfileEvent) {
        viewModelScope.launch {
            when (event) {
                is ProfileEvent.UpsertProfile -> {
                    viewModelScope.launch {
                        upsertProfileToLocal(profile = event.profile)
                    }
                }

                is ProfileEvent.UpdateImageProfile -> {
                    viewModelScope.launch {
                        updateImageProfileToLocal(imageUri = event.imageUri)
                    }
                }
            }
        }
    }

    fun getLocalProfile() {
        _state.update { it.copy(status = UiState.Loading) }

        getLocalProfileUseCase()
            .onEach { profile ->
                profile?.let {
                    _state.update {
                        it.copy(
                            profile = profile,
                            status = UiState.Success
                        )
                    }
                    Log.d(
                        TAG,
                        "Profile loaded: ${profile.firstName} ${profile.lastName} ${profile.birthday}"
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    private suspend fun upsertProfileToLocal(profile: Profile) {
        upsertLocalProfileUseCase(profile)
        _effect.emit(UIComponent.Toast("Profile Updated"))
    }

    private suspend fun updateImageProfileToLocal(imageUri: String) {
        state.value.profile
            ?.let { updateImageProfileUseCase(imageUri) }
            ?: upsertLocalProfileUseCase(
                Profile(
                    id = 0,
                    imageUri = imageUri,
                    firstName = null,
                    lastName = null,
                    birthday = null
                )
            )
        _effect.emit(UIComponent.Toast("Profile Image Updated"))
    }

    companion object {
        const val TAG = "ProfileViewModel"
    }
}