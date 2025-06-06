package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nitro.infinite.nitronewsmvvm.domain.usecase.GetLocalBookmark
import com.nitro.infinite.nitronewsmvvm.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class BookmarkViewModel @Inject constructor(
    private val getLocalBookmarkUseCase: GetLocalBookmark
) : ViewModel() {

    private val _state = MutableStateFlow(BookmarkState())
    val state = _state.asStateFlow()

    init {
        getLocalBookmarks()
    }

    fun getLocalBookmarks() {
        _state.update { it.copy(status = UiState.Loading) }

        getLocalBookmarkUseCase().onEach {
            _state.value = _state.value.copy(articles = it)

            if(it.isNotEmpty()){
                _state.value = _state.value.copy(status = UiState.Success)
            }else{
                _state.value = _state.value.copy(status = UiState.Error(""))
            }

            Log.d(TAG, "size: " + it.size.toString())
        }.launchIn(viewModelScope)
    }

    companion object {
        const val TAG = "BookmarkViewModel"
    }
}