package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nitro.infinite.nitronewsmvvm.domain.model.Article
import com.nitro.infinite.nitronewsmvvm.domain.usecase.DeleteLocalBookmarkUseCase
import com.nitro.infinite.nitronewsmvvm.domain.usecase.GetLocalBookmarkByIdUseCase
import com.nitro.infinite.nitronewsmvvm.domain.usecase.UpsertLocalBookmarkUseCase
import com.nitro.infinite.nitronewsmvvm.presentation.components.UIComponent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getLocalBookmarkByIdUseCase: GetLocalBookmarkByIdUseCase,
    private val upsertLocalBookmarkUseCase: UpsertLocalBookmarkUseCase,
    private val deleteLocalBookmarkUseCase: DeleteLocalBookmarkUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ArticleDetailState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<UIComponent>()
    val effect = _effect.asSharedFlow()

    fun checkIfBookmarked(url: String) {
        viewModelScope.launch {
            val article = getLocalBookmarkByIdUseCase(url)
            _state.update { it.copy(isBookmarked = article != null) }
        }
    }

    fun onEvent(event: DetailsEvent) {
        viewModelScope.launch {
            when (event) {
                is DetailsEvent.UpsertDeleteBookmark -> {
                    viewModelScope.launch {
                        val article = getLocalBookmarkByIdUseCase(url = event.article.url)
                        if (article == null) {
                            upsertArticle(article = event.article)
                        } else {
                            deleteArticle(article = event.article)
                        }
                    }
                }

                is DetailsEvent.OnOpenBrowser -> {
                    _effect.emit(
                        UIComponent.Dialog(
                            title = event.title,
                            message = event.desc,
                            submitText = event.submitText,
                            dismissText = event.dismissText,
                            onConfirm = {
                                viewModelScope.launch {
                                    _effect.emit(UIComponent.OpenBrowser(event.url))
                                }
                            }
                        )
                    )
                }
            }
        }
    }

    private suspend fun upsertArticle(article: Article) {
        upsertLocalBookmarkUseCase(article)
        _state.update { it.copy(isBookmarked = true) }
        _effect.emit(UIComponent.Toast("Article Inserted"))
    }

    private suspend fun deleteArticle(article: Article) {
        deleteLocalBookmarkUseCase(article)
        _state.update { it.copy(isBookmarked = false) }
        _effect.emit(UIComponent.Toast("Article Deleted"))
    }

}