package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_bookmark

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nitro.infinite.nitronewsmvvm.domain.usecase.GetLocalBookmarksUseCase
import com.nitro.infinite.nitronewsmvvm.presentation.components.UiState
import com.nitro.infinite.nitronewsmvvm.presentation.components.UIComponent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class BookmarkViewModel @Inject constructor(
    private val getLocalBookmarkUseCase: GetLocalBookmarksUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(BookmarkState())
    val state = _state.asStateFlow()

    private val _sideEffect = MutableSharedFlow<UIComponent>()
    val sideEffect = _sideEffect.asSharedFlow()

    init {
        getLocalBookmarks()
    }


    fun getLocalBookmarks() {
        _state.update { it.copy(status = UiState.Loading) }

        getLocalBookmarkUseCase()
            .onEach { articles ->
                _state.update {
                    it.copy(
                        articles = articles,
                        status = UiState.Success
                    )
                }
                Log.d(TAG, "Bookmarks loaded: ${articles.size}")
            }
            .launchIn(viewModelScope)
    }

    companion object {
        const val TAG = "BookmarkViewModel"
    }
}