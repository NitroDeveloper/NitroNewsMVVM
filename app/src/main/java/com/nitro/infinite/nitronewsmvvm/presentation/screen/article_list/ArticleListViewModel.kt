package com.nitro.infinite.nitronewsmvvm.presentation.screen.article_list

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nitro.infinite.nitronewsmvvm.domain.usecase.GetRemoteArticles
import com.nitro.infinite.nitronewsmvvm.presentation.common.UiState
import com.skydoves.sandwich.message
import com.skydoves.sandwich.onFailure
import com.skydoves.sandwich.onSuccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArticleListViewModel @Inject constructor(
    private val getNewsUseCase: GetRemoteArticles
) : ViewModel() {

    private val _state = MutableStateFlow(ArticleListState())
    val state = _state.asStateFlow()

    init {
        getAllArticles()
    }

    fun getAllArticles() {
        viewModelScope.launch {
            _state.update { it.copy(status = UiState.Loading) }
            getNewsUseCase.invoke()
                .onSuccess {
                    _state.update {
                        it.copy(
                            status = UiState.Success,
                            articles = data.articles,
                            filteredArticles = data.articles,
                        )
                    }
                    Log.d(TAG, "onSuccess: articles size ${data.articles.size}")
                }
                .onFailure {
                    _state.update {
                        it.copy(
                            status = UiState.Error(message())
                        )
                    }
                    Log.d(TAG, "onFailure: ${message()}")
                }
        }
    }

    fun onSearchTextChange(text: String) {
        _state.update {
            it.copy(
                searchText = text,
                filteredArticles = it.articles.filter { article ->
                    article.title?.contains(text, ignoreCase = true) == true
                }
            )
        }
    }

    fun onRefreshData() {
        getAllArticles()
    }

    companion object {
        const val TAG = "ArticleListViewModel"
    }
}